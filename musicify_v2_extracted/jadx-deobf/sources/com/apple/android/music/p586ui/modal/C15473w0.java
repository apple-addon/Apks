package com.apple.android.music.p586ui.modal;

import com.apple.android.music.model.FcKind;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5584e;
import p377S.InterfaceC5512A;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p424U5.C6628L;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15473w0 implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1852h f52422a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f52423b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5559T0 f52424c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<InterfaceC6502E, Unit> f52425d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21233l<InterfaceC6502E, Unit> f52426e;

    public C15473w0(C1852h c1852h, float f10, C5559T0 c5559t0, InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2) {
        this.f52422a = c1852h;
        this.f52423b = f10;
        this.f52424c = c5559t0;
        this.f52425d = interfaceC21233l;
        this.f52426e = interfaceC21233l2;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A ModalBottomSheet = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(ModalBottomSheet, "$this$ModalBottomSheet");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            this.f52422a.invoke(interfaceC25604n2, 0);
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(InterfaceC4280i.a.f14547a, 0.0f, 0.0f, 0.0f, C15375H.f52053a, 7);
            C5584e.k kVar = C5584e.f18972a;
            C5584e.j jVarM8186g = C5584e.m8186g(this.f52423b);
            C6509L c6509lM8762a = C6512O.m8762a(0, interfaceC25604n2, 3);
            interfaceC25604n2.mo31810P(-54210796);
            InterfaceC21233l<InterfaceC6502E, Unit> interfaceC21233l = this.f52425d;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l);
            InterfaceC21233l<InterfaceC6502E, Unit> interfaceC21233l2 = this.f52426e;
            boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(interfaceC21233l2);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C6628L(interfaceC21233l, 2, interfaceC21233l2);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C6517c.m8768a(interfaceC4280iM8152j, c6509lM8762a, this.f52424c, jVarM8186g, null, null, false, null, (InterfaceC21233l) objMo31795A, interfaceC25604n2, 6, FcKind.MULTIPLY_RADIO_LIST);
        }
        return Unit.f64582a;
    }
}
