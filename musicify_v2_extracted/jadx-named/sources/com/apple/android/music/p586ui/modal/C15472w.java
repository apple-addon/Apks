package com.apple.android.music.p586ui.modal;

import android.content.Context;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p151H0.C1853i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23941L;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15472w implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f52418a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f52419b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21222a<Unit> f52420c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f52421d;

    public C15472w(boolean z10, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, Context context) {
        this.f52418a = z10;
        this.f52419b = interfaceC21222a;
        this.f52420c = interfaceC21222a2;
        this.f52421d = context;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else if (this.f52418a) {
            interfaceC25604n2.mo31810P(-1727986173);
            final InterfaceC21222a<Unit> interfaceC21222a = this.f52419b;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21222a);
            final InterfaceC21222a<Unit> interfaceC21222a2 = this.f52420c;
            boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(interfaceC21222a2);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21222a() { // from class: com.apple.android.music.ui.modal.u
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC21222a.invoke();
                        interfaceC21222a2.invoke();
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C23941L.m30294c((InterfaceC21222a) objMo31795A, null, false, null, null, null, C1853i.m3073c(1577908040, true, new C15470v(this.f52421d), interfaceC25604n2), interfaceC25604n2, C16311C.ENCODING_PCM_32BIT, 510);
        }
        return Unit.f64582a;
    }
}
