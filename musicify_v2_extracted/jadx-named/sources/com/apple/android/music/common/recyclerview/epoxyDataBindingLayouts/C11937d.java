package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import androidx.lifecycle.C9163d0;
import androidx.lifecycle.MediatorLiveData;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.player2.FullScreenVideoViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p712ja.C19412Y;
import p803oi.InterfaceC21233l;
import p920w0.C24154n4;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11937d implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42942a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f42943b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f42944c;

    public /* synthetic */ C11937d(Object obj, int i10, Object obj2) {
        this.f42942a = i10;
        this.f42943b = obj;
        this.f42944c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f42942a) {
            case 0:
                Integer num = (Integer) obj;
                C9163d0 c9163d0 = (C9163d0) this.f42944c;
                Integer value = ((MainActivityViewModel) c9163d0.getValue()).getLiveNavBarHeight().getValue();
                int iIntValue = value != null ? value.intValue() : 0;
                Integer value2 = ((MainActivityViewModel) c9163d0.getValue()).getLiveNavTabsHeight().getValue();
                int iIntValue2 = value2 != null ? value2.intValue() : 0;
                C19981l.m26522d(num);
                ExtensionsKt.m19318x((MediatorLiveData) this.f42943b, Integer.valueOf(num.intValue() + iIntValue + iIntValue2));
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                ((InterfaceC25623t0) this.f42944c).setValue(bool);
                LibrarySections librarySections = (LibrarySections) this.f42943b;
                librarySections.setEnabled(zBooleanValue);
                if (librarySections == LibrarySections.DOWNLOADED) {
                    C19412Y.m25749s();
                }
                break;
            default:
                if (!((C24154n4) this.f42943b).m30410d()) {
                    ((FullScreenVideoViewModel) this.f42944c).setShowBottomSheet(false);
                }
                break;
        }
        return Unit.f64582a;
    }
}
