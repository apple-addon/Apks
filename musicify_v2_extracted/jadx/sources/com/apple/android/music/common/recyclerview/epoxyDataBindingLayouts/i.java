package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import androidx.lifecycle.C;
import androidx.lifecycle.InterfaceC2910h;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.d0;
import com.apple.android.music.common.MainActivityViewModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i implements InterfaceC2910h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediatorLiveData<Integer> f41756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f41757b;

    public i(MediatorLiveData mediatorLiveData, d0 d0Var) {
        this.f41756a = mediatorLiveData;
        this.f41757b = d0Var;
    }

    @Override // androidx.lifecycle.InterfaceC2910h
    public final void onDestroy(C c10) {
        c10.getLifecycle().d(this);
        d0 d0Var = this.f41757b;
        MutableLiveData<Integer> liveNavBarHeight = ((MainActivityViewModel) d0Var.getValue()).getLiveNavBarHeight();
        MediatorLiveData<Integer> mediatorLiveData = this.f41756a;
        mediatorLiveData.removeSource(liveNavBarHeight);
        mediatorLiveData.removeSource(((MainActivityViewModel) d0Var.getValue()).getLiveNavTabsHeight());
        mediatorLiveData.removeSource(((MainActivityViewModel) d0Var.getValue()).getLiveMiniPlayerHeight());
    }
}
