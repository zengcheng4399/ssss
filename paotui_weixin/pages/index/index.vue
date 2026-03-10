<template>
	<view style="padding: 20rpx">
		<view style="margin-bottom: 20rpx">
			<swiper circular autoplay :interval="3000" duration="500" indicator-dots style="height: 320rpx;"
			indicator-color="rgba(255,255,255,0.6)" indicator-active-color="#006eff">
			<swiper-item v-for="item in imgs" :key="item">
				<image :src="item" alt="" style="width: 100%; height: 350rpx;"/>
			</swiper-item>
			</swiper>
		</view>
		<view style="margin-bottom: 20rpx;">
			<uni-notice-bar v-if="content" show-icon single :text="content"/>
		</view>
		<!-- 跑腿分类 -->
		<view style="display: flex; margin-bottom: 20rpx;" class="box">
		    <view class="cartegory-item" @click="goPreOrder('代拿快递')">
		        <image src="../../static/home_img/package.png" style="width: 50%;" mode="widthFix"></image>
		        <view style="flex: 1;">代拿快递</view>
		    </view>
		    <view class="cartegory-item" @click="goPreOrder('代取餐品')">
		        <image src="../../static/home_img/food.png" style="width: 50%;" mode="widthFix"></image>
		        <view style="flex: 1;">代取餐品</view>
		    </view>
		    <view class="cartegory-item" @click="goPreOrder('代买零食')">
		        <image src="../../static/home_img/drink.png" style="width: 50%;" mode="widthFix"></image>
		        <view style="flex: 1;">代买零食</view>
		    </view>
		    <view class="cartegory-item" @click="goPreOrder('代送鲜花')">
		        <image src="../../static/home_img/flower.png" style="width: 50%;" mode="widthFix"></image>
		        <view style="flex: 1;">代送鲜花</view>
		    </view>
		</view>
		<!-- 跑腿订单列表 -->
		<view class="box" style="color: #006eff; font-weight: bold; margin-bottom: 10rpx;">跑腿订单</view>
		<view>
		    <view v-for="item in orderList" :key="item.id" class="box" style="margin-bottom: 10rpx;" @click="goDetail(item.id)">
		        <view style="display: flex; align-items: center; margin-bottom: 20rpx;">
		            <view style="flex: 1;">
		                <uni-tag text="餐品" size="small" type="success" v-if="item.type === '代取餐品'"></uni-tag>
		                <uni-tag text="快递" size="small" type="primary" v-if="item.type === '代拿快递'"></uni-tag> 
		                <uni-tag text="零食" size="small" type="warning" v-if="item.type === '代买零食'"></uni-tag> 
		                <uni-tag text="鲜花" size="small" type="error" v-if="item.type === '代送鲜花'"></uni-tag> 
		                <text style="margin-left: 10rpx;">{{ item.name }}</text>
		            </view>
		            <view style="flex: 1; text-align: right;">
		                <text style="color: #888;">跑腿费</text>
		                <text style="color: red; font-size: 34rpx;">￥{{ item.price }}</text>
		            </view>
		        </view>
		            
		        <view style="display: flex; align-items: center;">
		            <view style="flex: 1;">
		                <text style="margin-right: 10rpx;">已下单{{ item.range }}分钟</text>
		                <text style="color: orange;">待接单</text>
		            </view>
		            <view style="flex: 1; text-align: right;">
		                <uni-tag text="接单" type="primary" size="small" @click.native.stop="accept(item)"></uni-tag>
		            </view>
		        </view>
		    </view>
		</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				imgs:[
					require('../../static/home_img/banner1.png'),
					require('../../static/home_img/banner2.png')
					],
				content:'',
				noticeList:[],
				inter:null,
				orderList:[],
			}
		},
		onShow() {
			// 检查用户是否已登录
			const user = uni.getStorageSync('xm-user');
			if (user?.token) {
				this.loadNotice()
				this.load()
			}
		},
		onHide(){
			clearInterval(this.inter)
			this.inter=null
			

		},
		methods:{
			load(){
				this.$request.get('/orders/selectAll',{
					status:'待接单'
				}).then(res=>{
					this.orderList=res.data|| []
				})
			},
			goPreOrder(type) {
				let orderStore = uni.getStorageSync('orderStore') || {}  // 先获取缓存的数据
				orderStore.type = type   // 设置订单的类型
				uni.setStorageSync('orderStore', orderStore)
				uni.navigateTo({
					url: '/pages/preOrder/preOrder'
				})
			},
			goDetail(orderId) {
				// 跳转到订单详情页面（该页面尚未创建）
				uni.navigateTo({
					url:'/pages/detail/detail?orderId='+orderId
				})
			},
			loadNotice(){
				this.$request.get('/notice/selectAll').then(res=>{
					this.noticeList=res.data || []
					let i=0
					this.content =this.noticeList.length ? this.noticeList[i].content :''
					
					if(this.noticeList.length>1){
						this.inter=setInterval(()=>{
							i++
							if(i===this.noticeList.length){
								i=0
							}
							this.content=this.noticeList[i].content
						},5000)
					}
				})
			}
		}
	}
</script>

<style>
	.cartegory-item{
		flex: 1;
		display: flex;
		justify-content: space-between;
		align-items: center;
		flex-direction: column;
		grid-gap: 20rpx;
	}
</style>
