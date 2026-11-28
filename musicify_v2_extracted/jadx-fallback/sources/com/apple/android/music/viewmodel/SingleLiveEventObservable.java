package com.apple.android.music.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class SingleLiveEventObservable<T> extends androidx.lifecycle.MutableLiveData<T> {
    protected final T EMPTY_INSTANCE;


    public SingleLiveEventObservable() {
            r2 = this;
            r2.<init>()
            java.lang.Class r0 = r2.getClass()
            java.lang.reflect.Type r0 = r0.getGenericSuperclass()
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            java.lang.reflect.Type[] r0 = r0.getActualTypeArguments()
            r1 = 0
            r0 = r0[r1]
            boolean r1 = r0 instanceof java.lang.Class
            if (r1 == 0) goto L28
            java.lang.Class r0 = (java.lang.Class) r0
            java.lang.Object r0 = r0.newInstance()     // Catch: java.lang.Exception -> L21
            r2.EMPTY_INSTANCE = r0     // Catch: java.lang.Exception -> L21
            goto L2f
        L21:
            r2 = move-exception
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r2)
            throw r0
        L28:
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.EMPTY_INSTANCE = r0
        L2f:
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            android.os.Looper r1 = android.os.Looper.myLooper()
            if (r0 != r1) goto L3f
            T r0 = r2.EMPTY_INSTANCE
            r2.setValue(r0)
            return
        L3f:
            T r0 = r2.EMPTY_INSTANCE
            r2.postValue(r0)
            return
    }

    public void call() {
            r1 = this;
            r0 = 0
            r1.setValue(r0)
            return
    }

    @Override // androidx.lifecycle.H
    public void observe(androidx.lifecycle.C r2, androidx.lifecycle.K<? super T> r3) {
            r1 = this;
            com.apple.android.music.viewmodel.SingleLiveEventObservable$1 r0 = new com.apple.android.music.viewmodel.SingleLiveEventObservable$1
            r0.<init>(r1, r3)
            super.observe(r2, r0)
            return
    }

    public void postEvent(T r3) {
            r2 = this;
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            android.os.Looper r1 = android.os.Looper.myLooper()
            if (r0 != r1) goto Le
            r2.setValue(r3)
            return
        Le:
            r2.postValue(r3)
            return
    }

    public void postFromBackgroundEvent(T r1) {
            r0 = this;
            r0.postValue(r1)
            return
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.H
    public void setValue(T r1) {
            r0 = this;
            super.setValue(r1)
            return
    }
}
