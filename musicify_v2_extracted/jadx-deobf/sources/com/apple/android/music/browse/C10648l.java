package com.apple.android.music.browse;

import com.apple.android.music.library.fragments.C12751h;
import kotlin.Unit;
import p803oi.InterfaceC21233l;
import p920w0.C24154n4;

/* JADX INFO: renamed from: com.apple.android.music.browse.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10648l implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f39547a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24154n4 f39548b;

    public /* synthetic */ C10648l(C24154n4 c24154n4, int i10) {
        this.f39547a = i10;
        this.f39548b = c24154n4;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C24154n4 c24154n4 = this.f39548b;
        switch (this.f39547a) {
            case 0:
                if (!c24154n4.m30410d()) {
                    C10649m c10649m = C10649m.f39549a;
                    C10649m.f39550b.setValue(Boolean.FALSE);
                }
                break;
            default:
                if (!c24154n4.m30410d()) {
                    C12751h c12751h = C12751h.f45237a;
                    C12751h.f45238b.setValue(null);
                }
                break;
        }
        return Unit.f64582a;
    }
}
