package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import androidx.lifecycle.C9163d0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9170h;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.common.MainActivityViewModel;

/* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11942i implements InterfaceC9170h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediatorLiveData<Integer> f42950a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9163d0 f42951b;

    public C11942i(MediatorLiveData mediatorLiveData, C9163d0 c9163d0) {
        this.f42950a = mediatorLiveData;
        this.f42951b = c9163d0;
    }

    @Override // androidx.lifecycle.InterfaceC9170h
    public final void onDestroy(InterfaceC9131C interfaceC9131C) {
        interfaceC9131C.getLifecycle().mo12772d(this);
        C9163d0 c9163d0 = this.f42951b;
        MutableLiveData<Integer> liveNavBarHeight = ((MainActivityViewModel) c9163d0.getValue()).getLiveNavBarHeight();
        MediatorLiveData<Integer> mediatorLiveData = this.f42950a;
        mediatorLiveData.removeSource(liveNavBarHeight);
        mediatorLiveData.removeSource(((MainActivityViewModel) c9163d0.getValue()).getLiveNavTabsHeight());
        mediatorLiveData.removeSource(((MainActivityViewModel) c9163d0.getValue()).getLiveMiniPlayerHeight());
    }
}
