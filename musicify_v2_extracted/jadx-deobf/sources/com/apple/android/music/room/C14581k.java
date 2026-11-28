package com.apple.android.music.room;

import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p368Rb.C5068n;
import p803oi.InterfaceC21237p;
import p984z0.C25520F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.room.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14581k implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BlurTarget f50000a;

    public C14581k(BlurTarget blurTarget) {
        this.f50000a = blurTarget;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C25520F.m31681a(C5068n.f17222a.mo31680b(this.f50000a), C14577g.f49992a, interfaceC25604n2, 56);
        }
        return Unit.f64582a;
    }
}
