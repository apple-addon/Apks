package com.apple.android.music.player2;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4292f;
import p368Rb.C5068n;
import p389Sb.C6070i3;
import p438V0.C7017y;
import p568bc.C9916a;
import p803oi.InterfaceC21238q;
import p920w0.C23953M4;
import p920w0.C24233y4;
import p984z0.C25519E1;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13956b0 implements InterfaceC21238q<C23953M4, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f48659a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25516D1<C4292f> f48660b;

    public C13956b0(boolean z10, InterfaceC25516D1<C4292f> interfaceC25516D1) {
        this.f48659a = z10;
        this.f48660b = interfaceC25516D1;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(C23953M4 c23953m4, InterfaceC25604n interfaceC25604n, Integer num) {
        C23953M4 sliderState = c23953m4;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(sliderState, "sliderState");
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? interfaceC25604n2.mo31809O(sliderState) : interfaceC25604n2.mo31797C(sliderState) ? 4 : 2;
        }
        int i10 = iIntValue;
        if ((i10 & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            float f10 = this.f48660b.getValue().f14580a;
            C24233y4 c24233y4 = C24233y4.f81821a;
            long j10 = C7017y.f23611h;
            C25519E1 c25519e1 = C5068n.f17225d;
            C6070i3.m8409a(f10, sliderState, null, C24233y4.m30449e(j10, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36216z, 0L, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36161A, 0L, j10, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36163C, 0L, ((C9916a) interfaceC25604n2.mo31835y(c25519e1)).f36165E, 0L, interfaceC25604n2, 660), this.f48659a, interfaceC25604n2, 64 | ((i10 << 3) & 112));
        }
        return Unit.f64582a;
    }
}
