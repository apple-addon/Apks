package com.apple.android.music.listennow;

import kotlin.Unit;
import p368Rb.C5068n;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22061L4;
import p984z0.C25520F;
import p984z0.C25545P0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.listennow.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13167M implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ListenNowFragment f46415a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC22061L4 f46416b;

    public C13167M(ListenNowFragment listenNowFragment, AbstractC22061L4 abstractC22061L4) {
        this.f46415a = listenNowFragment;
        this.f46416b = abstractC22061L4;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C25520F.m31682b(new C25545P0[]{C5068n.f17230i.mo31680b(this.f46415a), C5068n.f17222a.mo31680b(this.f46416b.f72123X)}, C13180a.f46448a, interfaceC25604n2, 56);
        }
        return Unit.f64582a;
    }
}
