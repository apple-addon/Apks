package com.apple.android.music.collection2.fragment;

import kotlin.Unit;
import p112F3.C1255m;
import p389Sb.C5928P0;
import p763m7.C20585d;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11209s implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20585d.a f40986a;

    public C11209s(C20585d.a aVar) {
        this.f40986a = aVar;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C5928P0.m8353a(null, C1255m.m2189c(this.f40986a.f66788b), interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
