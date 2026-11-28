package com.apple.android.music.room;

import kotlin.Unit;
import p368Rb.C5068n;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22751z4;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.room.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14579i implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC22751z4 f49998a;

    public C14579i(AbstractC22751z4 abstractC22751z4) {
        this.f49998a = abstractC22751z4;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C25520F.m31681a(C5068n.f17222a.mo31680b(this.f49998a.f75732X), C14576f.f49990a, interfaceC25604n2, 56);
        }
        return Unit.f64582a;
    }
}
