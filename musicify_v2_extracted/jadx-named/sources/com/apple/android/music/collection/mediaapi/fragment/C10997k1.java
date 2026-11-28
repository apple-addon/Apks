package com.apple.android.music.collection.mediaapi.fragment;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.C1793c;
import p150H.InterfaceC1775U;
import p151H0.C1853i;
import p388Sa.C5782T;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10997k1 implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f40386a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25516D1<Boolean> f40387b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0 f40388c;

    public C10997k1(InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25516D1 interfaceC25516D1) {
        this.f40386a = interfaceC25623t0;
        this.f40387b = interfaceC25516D1;
        this.f40388c = interfaceC25623t1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC1775U AnimatedVisibility = interfaceC1775U;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        num.intValue();
        C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
        HashMap<String, String> map = PlaylistEditFragment.f40032e;
        InterfaceC25623t0 interfaceC25623t0 = this.f40386a;
        String str = (String) interfaceC25623t0.getValue();
        interfaceC25604n2.mo31810P(-1713177753);
        Object objMo31795A = interfaceC25604n2.mo31795A();
        if (objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = new C5782T(5);
            interfaceC25604n2.mo31830t(objMo31795A);
        }
        interfaceC25604n2.mo31804J();
        C1793c.m3028b(str, null, (InterfaceC21233l) objMo31795A, null, null, null, C1853i.m3073c(-1364444612, true, new C10993j1(this.f40388c, interfaceC25623t0, this.f40387b), interfaceC25604n2), interfaceC25604n2, 1573248, 58);
        return Unit.f64582a;
    }
}
