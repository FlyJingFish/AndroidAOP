package com.flyjingfish.androidaop

import android.Manifest
import android.os.Bundle
import android.util.Log
import androidx.lifecycle.Lifecycle
import com.flyjingfish.android_aop_core.annotations.DoubleClick
import com.flyjingfish.android_aop_core.annotations.OnLifecycle
import com.flyjingfish.android_aop_core.annotations.Permission
import com.flyjingfish.android_aop_core.annotations.SingleClick
import com.flyjingfish.androidaop.databinding.ActivityThirdBinding
import com.flyjingfish.androidaop.test.TestReturn
import com.flyjingfish.test_lib.BaseActivity
import com.flyjingfish.test_lib.TestSuspend
import com.flyjingfish.test_lib.annotation.MyAnno3
import com.flyjingfish.test_lib.annotation.MyAnno4
import com.flyjingfish.test_lib.annotation.MyAnno5
import com.flyjingfish.test_lib.replace.ReplaceLog
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.lang.Thread.sleep

class ThirdActivity : BaseActivity()  {
    companion object{
        fun start(activity: MainActivity,listener:OnPhotoSelectListener?){
            start(activity,1,listener)
        }
        @SingleClick(5000)
        fun start(activity: MainActivity,maxSelect :Int,listener:OnPhotoSelectListener?){
            listener?.onBack()
        }
    }
    interface OnPhotoSelectListener {
        fun onBack()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityThirdBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ReplaceLog.LOG_MAP.setLength(0)
        binding.btnInner0.setOnClickListener {
            test0()
        }
        binding.btnInner1.setOnClickListener {
            test1()
        }
        binding.btnInner2.setOnClickListener {
            test2()
        }
        binding.btnInner3.setOnClickListener {
            test3()
        }

        binding.btnInner4.setOnClickListener {
            test4()
        }
        binding.btnInner5.setOnClickListener {
            test5()
        }
        binding.btnInner6.setOnClickListener {
            test6()
        }
        binding.btnInner7.setOnClickListener {
            test7()
        }

        binding.btnSingleClick.setOnClickListener {
            GlobalScope.launch {
                val result = onSingleClick()
                Log.e("SuspendReturn","=====onSingleClick=====$result")
            }

        }
        binding.btnDoubleClick.setOnClickListener {
            GlobalScope.launch {
                val result = onDoubleClick()
                Log.e("SuspendReturn","=====onDoubleClick=====$result")
            }
        }
        binding.btnPermission.setOnClickListener {
            GlobalScope.launch {
                val result = onPermission()
                Log.e("SuspendReturn","=====onPermission=====$result,${result.size}")
            }
        }
        binding.btnOnLifecycle.setOnClickListener {
            GlobalScope.launch {
                val result = onLifecycle()
                Log.e("SuspendReturn","=====onLifecycle=====${result}")
            }
        }
    }
    fun test0(){
        //间接调用 suspend 中包含切换一个线程的 函数
        GlobalScope.launch {
            val arg1 = getData1(1)
//            getDataArray(1)
            Log.e("MyAnnoCut","=====test0=====$arg1")
        }
    }
    fun test1(){
        //直接调用 suspend 中包含切换线程的 函数
        GlobalScope.launch {
            val arg1 = getData2(1,3)
            Log.e("MyAnnoCut","=====test1=====$arg1")
        }
    }

    fun test2(){
        //直接调用 suspend 中包含多个切换线程的 函数
        GlobalScope.launch {
            val arg1 = getData3(1,3)
            Log.e("MyAnnoCut","=====test2=====$arg1")
        }
    }

    fun test3(){
        //间接调用 suspend 中包含切换多个线程的 函数
        GlobalScope.launch {
            val arg1 = getData11(1)
            Log.e("MyAnnoCut","=====test3=====$arg1")
        }
    }


    fun test4(){
        //间接调用 suspend 中包含切换一个线程的 函数
        GlobalScope.launch {
            val arg1 = TestSuspend.getData1(1)
            Log.e("MyAnnoCut","=====test4=====$arg1")
        }
    }
    fun test5(){
        //直接调用 suspend 中包含切换线程的 函数
        GlobalScope.launch {
            val arg1 = TestSuspend.getData2(1,3)
            Log.e("MyAnnoCut","=====test5=====$arg1")
        }
    }

    fun test6(){
        //直接调用 suspend 中包含多个切换线程的 函数
        GlobalScope.launch {
            val arg1 = TestSuspend.getData3(1,3)
            Log.e("MyAnnoCut","=====test6=====$arg1")
        }
    }

    fun test7(){
        //间接调用 suspend 中包含切换多个线程的 函数
        GlobalScope.launch {
            val arg1 = TestSuspend.getData11(1)
            Log.e("MyAnnoCut","=====test7=====$arg1")
        }
    }

    @MyAnno3
    suspend fun getDataArray(num:Int) :Array<Int>{
        return withContext(Dispatchers.IO) {
            Log.e("MyAnnoCut","=====getDataArray=====2")
            arrayOf(num)
        }
    }

    @MyAnno3
    suspend fun getDataArray111(num:Int) :Array<Array<Int>>{
        return withContext(Dispatchers.IO) {
            Log.e("MyAnnoCut","=====getDataArray=====2")
            arrayOf(arrayOf(num))
        }
    }

    @MyAnno3
    @MyAnno4
    @MyAnno5
    suspend fun getData1(num:Int) :Int{
        return getData2(num)
    }

    suspend fun getData2(num:Int) :Int{
        return withContext(Dispatchers.IO) {
            Log.e("MyAnnoCut","=====getData2=====2")
            num
        }
    }

    @MyAnno3
    @MyAnno4
    @MyAnno5
    suspend fun getData11(num:Int) :Int{
        return getData22(num)
    }

    suspend fun getData22(num:Int) :Int{
        withContext(Dispatchers.IO) {
            Log.e("MyAnnoCut","=====getData22=====1")
        }
        withContext(Dispatchers.IO) {
            Log.e("MyAnnoCut","=====getData22=====11")
        }
        return withContext(Dispatchers.IO) {
            Log.e("MyAnnoCut","=====getData2=====2")
            num
        }
    }

    @MyAnno3
    @MyAnno4
    @MyAnno5
    suspend fun getData2(num:Int,num2:Int) :Int{
        return withContext(Dispatchers.IO) {
            Log.e("MyAnnoCut","=====getData22=====2")
            num + num2
        }
    }

    @MyAnno3
    @MyAnno4
    @MyAnno5
    suspend fun getData3(num:Int,num2:Int) :Int{
        withContext(Dispatchers.IO) {
            Log.e("MyAnnoCut","=====getData22=====1")
        }
        withContext(Dispatchers.IO) {
            Log.e("MyAnnoCut","=====getData22=====11")
        }
        return withContext(Dispatchers.IO) {
            Log.e("MyAnnoCut","=====getData22=====2")
            num + num2
        }
    }


    @SingleClick(5000)
    suspend fun onSingleClick():ClickType?{
        return withContext(Dispatchers.IO) {
            sleep(2000)
            ClickType.SINGLE
        }
    }

    @DoubleClick(300)
    suspend fun onDoubleClick():ClickType?{
        return withContext(Dispatchers.IO) {
            sleep(2000)
            ClickType.DOUBLE
        }
    }

    @OnLifecycle(Lifecycle.Event.ON_STOP)
    suspend fun onLifecycle():Int{
        return withContext(Dispatchers.IO) {
            sleep(2000)
            200
        }
    }

    @Permission(Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE)
    suspend fun onPermission():List<Int>{
        return withContext(Dispatchers.Main) {
            listOf(1,2)
        }
    }

    @Permission(Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE)
    suspend fun onPermission2(){
        return withContext(Dispatchers.Main) {
            listOf(1,2)
        }
    }

    suspend fun onPermission3():Array<List<Any>>{
        return withContext(Dispatchers.Main) {
            arrayOf(listOf(1,2))
        }
    }

    @MyAnno3
    suspend fun getDataArray222(num:IntArray) :IntArray{
        return withContext(Dispatchers.IO) {
            num
        }
    }
    @OnLifecycle(Lifecycle.Event.ON_STOP)
    suspend fun onLifecycle2():Int?{
        return withContext(Dispatchers.IO) {
            sleep(2000)
            200
        }
    }

    @OnLifecycle(Lifecycle.Event.ON_STOP)
    fun onLifecycle3():Int?{
        return 200
    }

    @MyAnno3
    suspend fun getDataArra333(num:IntArray) :IntArray?{
        return withContext(Dispatchers.IO) {
            num
        }
    }
    @MyAnno3
    fun getDataArra334(num:IntArray) :IntArray?{
        return num
    }

    @MyAnno3
    suspend fun getDataArra335(num:IntArray) :Array<Int?>?{
        return null
    }
    @MyAnno3
    fun getDataArra336(num:IntArray) :Array<Int?>?{
        return null
    }
    @Permission(Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE)
    fun onPermission4(){
    }
    @MyAnno3
    fun getNothing2(num:IntArray) :Nothing?{
        return null
    }
    @MyAnno3
    suspend fun getNothing(num:IntArray) :Nothing?{
        return withContext(Dispatchers.IO) {
            null
        }
    }
    @MyAnno3
    fun getNothing22(num:Nothing) :Nothing{
        return num
    }
    @MyAnno3
    suspend fun getNothing222(num:Nothing) :Nothing{
        return withContext(Dispatchers.IO) {
            num
        }
    }
    @MyAnno3
    suspend fun getUnit(num:Unit) :Unit{
        return withContext(Dispatchers.IO) {
            num
        }
    }

    @MyAnno3
    fun getUnit2(num:Unit) :Unit{
        return num
    }

    @MyAnno3
    suspend fun getUnitArray(num:Array<Unit>) :Array<Unit>{
        return withContext(Dispatchers.IO) {
            num
        }
    }
    @MyAnno3
    fun getUnitArray2(num:Array<Unit>?) :Array<Unit>?{
        return num
    }
    @MyAnno3
    suspend fun getUnitArray1(num:Array<Unit?>) :Array<Unit?>{
        return withContext(Dispatchers.IO) {
            num
        }
    }
    @MyAnno3
    fun getUnitArray22(num:Array<Unit?>?) :Array<Unit?>?{
        return num
    }
    @MyAnno3
    suspend fun getThrowable(num:IntArray) :Throwable?{
        return withContext(Dispatchers.IO) {
            null
        }
    }
    @MyAnno3
    suspend fun getException(num:IntArray) :Exception?{
        return withContext(Dispatchers.IO) {
            null
        }
    }
    @MyAnno3
    suspend fun getNullPointerException(num:IntArray) :NullPointerException?{
        return withContext(Dispatchers.IO) {
            null
        }
    }
    @MyAnno3
    suspend fun getSome(num:IntArray) :Some{
        return withContext(Dispatchers.IO) {
            Some.Lala
        }
    }

    @MyAnno3
    suspend fun getTestReturn() : TestReturn {
        return withContext(Dispatchers.IO) {
            TestReturn()
        }
    }

    enum class Some{
        Lala
    }

    @MyAnno3
    suspend fun getMyInt(num:IntArray) :MyInt?{
        return withContext(Dispatchers.IO) {
            1
        }
    }

    @MyAnno3
    suspend fun getMySome(num:IntArray) :MySome{
        return withContext(Dispatchers.IO) {
            Some.Lala
        }
    }

    @MyAnno3
    suspend fun getMy3(num:IntArray) :My3{
        return withContext(Dispatchers.IO) {
            this@ThirdActivity
        }
    }
}
typealias MyInt = Int
typealias MySome = ThirdActivity.Some
typealias My3 = ThirdActivity