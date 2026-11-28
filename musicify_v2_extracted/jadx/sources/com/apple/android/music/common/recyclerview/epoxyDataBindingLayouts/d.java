package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.d0;
import com.apple.android.music.common.MainActivityViewModel;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.player2.FullScreenVideoViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p202ja.Y;
import p446w0.C6461n4;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f41749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41750c;

    public /* synthetic */ d(Object obj, int i10, Object obj2) {
        this.f41748a = i10;
        this.f41749b = obj;
        this.f41750c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f41748a) {
            case 0:
                Integer num = (Integer) obj;
                d0 d0Var = (d0) this.f41750c;
                Integer value = ((MainActivityViewModel) d0Var.getValue()).getLiveNavBarHeight().getValue();
                int iIntValue = value != null ? value.intValue() : 0;
                Integer value2 = ((MainActivityViewModel) d0Var.getValue()).getLiveNavTabsHeight().getValue();
                int iIntValue2 = value2 != null ? value2.intValue() : 0;
                kotlin.jvm.internal.l.d(num);
                ExtensionsKt.x((MediatorLiveData) this.f41749b, Integer.valueOf(num.intValue() + iIntValue + iIntValue2));
                break;
            case 1:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                ((InterfaceC7000t0) this.f41750c).setValue(bool);
                LibrarySections librarySections = (LibrarySections) this.f41749b;
                librarySections.setEnabled(zBooleanValue);
                if (librarySections == LibrarySections.DOWNLOADED) {
                    Y.s();
                }
                break;
            default:
                if (!((C6461n4) this.f41749b).d()) {
                    ((FullScreenVideoViewModel) this.f41750c).setShowBottomSheet(false);
                }
                break;
        }
        return Unit.f62964a;
    }
}
