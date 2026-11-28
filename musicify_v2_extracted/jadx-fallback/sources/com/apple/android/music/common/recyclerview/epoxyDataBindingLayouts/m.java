package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements androidx.lifecycle.InterfaceC2910h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.MediatorLiveData<java.lang.Integer> f41761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.d0 f41762b;

    public m(androidx.lifecycle.MediatorLiveData r1, androidx.lifecycle.d0 r2) {
            r0 = this;
            r0.<init>()
            r0.f41761a = r1
            r0.f41762b = r2
            return
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onDestroy(androidx.lifecycle.C r1) {
            r0 = this;
            androidx.lifecycle.u r1 = r1.getLifecycle()
            r1.d(r0)
            androidx.lifecycle.d0 r1 = r0.f41762b
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.common.MainActivityViewModel r1 = (com.apple.android.music.common.MainActivityViewModel) r1
            androidx.lifecycle.MutableLiveData r1 = r1.getLiveStatusBarHeight()
            androidx.lifecycle.MediatorLiveData<java.lang.Integer> r0 = r0.f41761a
            r0.removeSource(r1)
            return
    }
}
