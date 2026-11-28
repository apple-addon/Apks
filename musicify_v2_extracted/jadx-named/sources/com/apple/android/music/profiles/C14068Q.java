package com.apple.android.music.profiles;

import kotlin.Unit;
import p032Ba.C0280C;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.profiles.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C14068Q implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C14042D f48954a;

    public C14068Q(C14042D c14042d) {
        this.f48954a = c14042d;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C0280C.f970a.m527a(null, this.f48954a.f48879f, null, null, interfaceC25604n2, 24576, 13);
        }
        return Unit.f64582a;
    }
}
