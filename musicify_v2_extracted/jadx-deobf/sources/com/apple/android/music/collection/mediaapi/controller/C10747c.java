package com.apple.android.music.collection.mediaapi.controller;

import kotlin.Unit;
import p776n7.C20765a;
import p803oi.InterfaceC21237p;
import p808p1.AbstractC21428a;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10747c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20765a.a f39751a;

    public C10747c(C20765a.a aVar) {
        this.f39751a = aVar;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C20765a.a aVar = this.f39751a;
            int i10 = AbstractC21428a.f69558j;
            aVar.f67427h.mo8275a(interfaceC25604n2, 8);
        }
        return Unit.f64582a;
    }
}
