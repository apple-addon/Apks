package com.apple.android.music.icloud2.fragment;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p151H0.C1852h;
import p377S.InterfaceC5512A;
import p548a9.C8462s;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.icloud2.fragment.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12520d implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1852h f44667a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f44668b;

    public C12520d(C1852h c1852h, C1852h c1852h2) {
        this.f44667a = c1852h;
        this.f44668b = c1852h2;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A PreferenceCard = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(PreferenceCard, "$this$PreferenceCard");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            boolean zShouldSwapNameOrder = C0767v.m1394e().m26791a().shouldSwapNameOrder();
            C1852h c1852h = this.f44668b;
            C1852h c1852h2 = this.f44667a;
            if (zShouldSwapNameOrder) {
                interfaceC25604n2.mo31810P(-797608091);
                c1852h2.invoke(interfaceC25604n2, 6);
                C8462s.m10970b(interfaceC25604n2, 0);
                c1852h.invoke(interfaceC25604n2, 6);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-797467227);
                c1852h.invoke(interfaceC25604n2, 6);
                C8462s.m10970b(interfaceC25604n2, 0);
                c1852h2.invoke(interfaceC25604n2, 6);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
