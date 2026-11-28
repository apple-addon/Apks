package com.apple.android.music.room;

import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p151H0.C1853i;
import p568bc.C9920e;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.room.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14582l implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BlurTarget f50001a;

    public C14582l(BlurTarget blurTarget) {
        this.f50001a = blurTarget;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C9920e.m14195b(false, C1853i.m3073c(-611519821, true, new C14581k(this.f50001a), interfaceC25604n2), interfaceC25604n2, 48, 1);
        }
        return Unit.f64582a;
    }
}
