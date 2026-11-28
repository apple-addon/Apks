package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import androidx.lifecycle.C;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.d0;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.G;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EpoxyAppInsetsKt {
    public static final MediatorLiveData a(MainActivity mainActivity, C c10, final boolean z10, final boolean z11) {
        final d0 d0Var = new d0(G.f62970a.b(MainActivityViewModel.class), new g(mainActivity), new f(mainActivity), new h(mainActivity));
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(((MainActivityViewModel) d0Var.getValue()).getLiveNavBarHeight(), new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.c
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                Integer value;
                Integer value2;
                int iIntValue = ((Integer) obj).intValue();
                d0 d0Var2 = d0Var;
                int iIntValue2 = 0;
                int iIntValue3 = iIntValue + ((!z10 || (value2 = ((MainActivityViewModel) d0Var2.getValue()).getLiveNavTabsHeight().getValue()) == null) ? 0 : value2.intValue());
                if (z11 && (value = ((MainActivityViewModel) d0Var2.getValue()).getLiveMiniPlayerHeight().getValue()) != null) {
                    iIntValue2 = value.intValue();
                }
                ExtensionsKt.x(mediatorLiveData, Integer.valueOf(iIntValue3 + iIntValue2));
                return Unit.f62964a;
            }
        }));
        if (z10) {
            mediatorLiveData.addSource(((MainActivityViewModel) d0Var.getValue()).getLiveNavTabsHeight(), new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new Y9.g(mediatorLiveData, 3, d0Var)));
        }
        if (z11) {
            mediatorLiveData.addSource(((MainActivityViewModel) d0Var.getValue()).getLiveMiniPlayerHeight(), new EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0(new d(mediatorLiveData, 0, d0Var)));
        }
        c10.getLifecycle().a(new i(mediatorLiveData, d0Var));
        return mediatorLiveData;
    }
}
