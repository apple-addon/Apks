package com.apple.android.music.library3;

import com.apple.android.music.collection.mediaapi.fragment.C10938U0;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p295O1.InterfaceC4289c;
import p343Q7.C4746e;
import p377S.C5589f1;
import p377S.InterfaceC5512A;
import p420U1.C6552F;
import p420U1.C6569n;
import p420U1.C6572q;
import p424U5.C6663x;
import p757m1.C20480L;
import p757m1.InterfaceC20508a0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p921w1.C24281v;
import p984z0.C25512C0;
import p984z0.C25629v0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.u0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13037u0 implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6663x f46018a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4746e f46019b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10938U0 f46020c;

    public C13037u0(C6663x c6663x, C4746e c4746e, C10938U0 c10938u0) {
        this.f46018a = c6663x;
        this.f46019b = c4746e;
        this.f46020c = c10938u0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A Card = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(Card, "$this$Card");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5589f1.m8211v(InterfaceC4280i.a.f14547a, null, 3), 1.0f);
            interfaceC25604n2.mo31810P(-1003410150);
            interfaceC25604n2.mo31810P(212064437);
            interfaceC25604n2.mo31804J();
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n2.mo31835y(C21471o0.f69651h);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C6552F(interfaceC4289c);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            C6552F c6552f = (C6552F) objMo31795A;
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C6569n();
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            C6569n c6569n = (C6569n) objMo31795A2;
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = C0558f.m1093h(Boolean.FALSE);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A3;
            Object objMo31795A4 = interfaceC25604n2.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = new C6572q(c6569n);
                interfaceC25604n2.mo31830t(objMo31795A4);
            }
            C6572q c6572q = (C6572q) objMo31795A4;
            Object objMo31795A5 = interfaceC25604n2.mo31795A();
            if (objMo31795A5 == c26305a) {
                C25512C0 c25512c0 = new C25512C0(Unit.f64582a, C25629v0.f88111a);
                interfaceC25604n2.mo31830t(c25512c0);
                objMo31795A5 = c25512c0;
            }
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A5;
            boolean zMo31797C = interfaceC25604n2.mo31797C(c6552f) | interfaceC25604n2.mo31815e(C13449BR.isSwipingActionSupported);
            Object objMo31795A6 = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A6 == c26305a) {
                objMo31795A6 = new C13029q0(interfaceC25623t1, c6552f, c6572q, interfaceC25623t0);
                interfaceC25604n2.mo31830t(objMo31795A6);
            }
            InterfaceC20508a0 interfaceC20508a0 = (InterfaceC20508a0) objMo31795A6;
            Object objMo31795A7 = interfaceC25604n2.mo31795A();
            if (objMo31795A7 == c26305a) {
                objMo31795A7 = new C13031r0(interfaceC25623t0, c6572q);
                interfaceC25604n2.mo31830t(objMo31795A7);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A7;
            boolean zMo31797C2 = interfaceC25604n2.mo31797C(c6552f);
            Object objMo31795A8 = interfaceC25604n2.mo31795A();
            if (zMo31797C2 || objMo31795A8 == c26305a) {
                objMo31795A8 = new C13033s0(c6552f);
                interfaceC25604n2.mo31830t(objMo31795A8);
            }
            C20480L.m27024a(C24281v.m30493b(interfaceC4280iM8194e, false, (InterfaceC21233l) objMo31795A8), C1853i.m3073c(1200550679, true, new C13035t0(interfaceC25623t1, c6569n, interfaceC21222a, this.f46018a, this.f46019b, this.f46020c), interfaceC25604n2), interfaceC20508a0, interfaceC25604n2, 48);
            interfaceC25604n2.mo31804J();
        }
        return Unit.f64582a;
    }
}
