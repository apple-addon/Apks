package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements androidx.lifecycle.InterfaceC2910h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.MediatorLiveData<java.lang.Integer> f41756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.d0 f41757b;

    public i(androidx.lifecycle.MediatorLiveData r1, androidx.lifecycle.d0 r2) {
            r0 = this;
            r0.<init>()
            r0.f41756a = r1
            r0.f41757b = r2
            return
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onDestroy(androidx.lifecycle.C r2) {
            r1 = this;
            androidx.lifecycle.u r2 = r2.getLifecycle()
            r2.d(r1)
            androidx.lifecycle.d0 r2 = r1.f41757b
            java.lang.Object r0 = r2.getValue()
            com.apple.android.music.common.MainActivityViewModel r0 = (com.apple.android.music.common.MainActivityViewModel) r0
            androidx.lifecycle.MutableLiveData r0 = r0.getLiveNavBarHeight()
            androidx.lifecycle.MediatorLiveData<java.lang.Integer> r1 = r1.f41756a
            r1.removeSource(r0)
            java.lang.Object r0 = r2.getValue()
            com.apple.android.music.common.MainActivityViewModel r0 = (com.apple.android.music.common.MainActivityViewModel) r0
            androidx.lifecycle.MutableLiveData r0 = r0.getLiveNavTabsHeight()
            r1.removeSource(r0)
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.common.MainActivityViewModel r2 = (com.apple.android.music.common.MainActivityViewModel) r2
            androidx.lifecycle.MutableLiveData r2 = r2.getLiveMiniPlayerHeight()
            r1.removeSource(r2)
            return
    }
}
