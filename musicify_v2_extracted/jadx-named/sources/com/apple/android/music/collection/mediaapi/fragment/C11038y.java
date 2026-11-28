package com.apple.android.music.collection.mediaapi.fragment;

import kotlin.Unit;
import p368Rb.C5068n;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22095N4;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11038y implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC22095N4 f40507a;

    public C11038y(AbstractC22095N4 abstractC22095N4) {
        this.f40507a = abstractC22095N4;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C25520F.m31681a(C5068n.f17222a.mo31680b(this.f40507a.f72331X), C10817G.f39900a, interfaceC25604n2, 56);
        }
        return Unit.f64582a;
    }
}
