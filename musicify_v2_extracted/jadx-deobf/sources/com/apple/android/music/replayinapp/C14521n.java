package com.apple.android.music.replayinapp;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p930wa.InterfaceC24556B0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14521n implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC14525r f49889a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC24556B0 f49890b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<InterfaceC24556B0, Unit> f49891c;

    /* JADX WARN: Multi-variable type inference failed */
    public C14521n(InterfaceC14525r interfaceC14525r, InterfaceC24556B0 interfaceC24556B0, InterfaceC21233l<? super InterfaceC24556B0, Unit> interfaceC21233l) {
        this.f49889a = interfaceC14525r;
        this.f49890b = interfaceC24556B0;
        this.f49891c = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C14523p.m18818a((InterfaceC14525r.c) this.f49889a, this.f49890b, this.f49891c, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
