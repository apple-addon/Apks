package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import androidx.lifecycle.C9163d0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import p507Y9.C7956g;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EpoxyAppInsetsKt {
    /* JADX INFO: renamed from: a */
    public static final MediatorLiveData m16093a(MainActivity mainActivity, InterfaceC9131C interfaceC9131C, final boolean z10, final boolean z11) {
        final C9163d0 c9163d0 = new C9163d0(C19965G.f64588a.mo26494b(MainActivityViewModel.class), new C11940g(mainActivity), new C11939f(mainActivity), new C11941h(mainActivity));
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(((MainActivityViewModel) c9163d0.getValue()).getLiveNavBarHeight(), new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new InterfaceC21233l() { // from class: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.c
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                Integer value;
                Integer value2;
                int iIntValue = ((Integer) obj).intValue();
                C9163d0 c9163d1 = c9163d0;
                int iIntValue2 = 0;
                int iIntValue3 = iIntValue + ((!z10 || (value2 = ((MainActivityViewModel) c9163d1.getValue()).getLiveNavTabsHeight().getValue()) == null) ? 0 : value2.intValue());
                if (z11 && (value = ((MainActivityViewModel) c9163d1.getValue()).getLiveMiniPlayerHeight().getValue()) != null) {
                    iIntValue2 = value.intValue();
                }
                ExtensionsKt.m19318x(mediatorLiveData, Integer.valueOf(iIntValue3 + iIntValue2));
                return Unit.f64582a;
            }
        }));
        if (z10) {
            mediatorLiveData.addSource(((MainActivityViewModel) c9163d0.getValue()).getLiveNavTabsHeight(), new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new C7956g(mediatorLiveData, 3, c9163d0)));
        }
        if (z11) {
            mediatorLiveData.addSource(((MainActivityViewModel) c9163d0.getValue()).getLiveMiniPlayerHeight(), new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new C11937d(mediatorLiveData, 0, c9163d0)));
        }
        interfaceC9131C.getLifecycle().mo12769a(new C11942i(mediatorLiveData, c9163d0));
        return mediatorLiveData;
    }
}
