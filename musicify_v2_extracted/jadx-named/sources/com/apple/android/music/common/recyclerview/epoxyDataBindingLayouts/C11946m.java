package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import androidx.lifecycle.C9163d0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9170h;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.common.MainActivityViewModel;

/* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11946m implements InterfaceC9170h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediatorLiveData<Integer> f42955a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9163d0 f42956b;

    public C11946m(MediatorLiveData mediatorLiveData, C9163d0 c9163d0) {
        this.f42955a = mediatorLiveData;
        this.f42956b = c9163d0;
    }

    @Override // androidx.lifecycle.InterfaceC9170h
    public final void onDestroy(InterfaceC9131C interfaceC9131C) {
        interfaceC9131C.getLifecycle().mo12772d(this);
        this.f42955a.removeSource(((MainActivityViewModel) this.f42956b.getValue()).getLiveStatusBarHeight());
    }
}
