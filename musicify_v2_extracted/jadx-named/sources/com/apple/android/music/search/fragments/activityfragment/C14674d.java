package com.apple.android.music.search.fragments.activityfragment;

import kotlin.Unit;
import p368Rb.C5068n;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC21891B4;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.activityfragment.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14674d implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC21891B4 f50225a;

    public C14674d(AbstractC21891B4 abstractC21891B4) {
        this.f50225a = abstractC21891B4;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C25520F.m31681a(C5068n.f17222a.mo31680b(this.f50225a.f71306X), C14671a.f50221a, interfaceC25604n2, 56);
        }
        return Unit.f64582a;
    }
}
