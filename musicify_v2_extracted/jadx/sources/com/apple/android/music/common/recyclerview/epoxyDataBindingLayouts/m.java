package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2910h;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.d0;
import com.apple.android.music.common.MainActivityViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements InterfaceC2910h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediatorLiveData<Integer> f41761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f41762b;

    public m(MediatorLiveData mediatorLiveData, d0 d0Var) {
        this.f41761a = mediatorLiveData;
        this.f41762b = d0Var;
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onDestroy(C c10) {
        c10.getLifecycle().d(this);
        this.f41761a.removeSource(((MainActivityViewModel) this.f41762b.getValue()).getLiveStatusBarHeight());
    }
}
