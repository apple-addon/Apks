package com.apple.android.music.replayinapp;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21238q;
import p930wa.C24644y0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14518k implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC14508b f49877a;

    public C14518k(InterfaceC14508b interfaceC14508b) {
        this.f49877a = interfaceC14508b;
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
            C24644y0.m30679a(0, null, ((InterfaceC14508b.a) this.f49877a).f49856a, interfaceC25604n2);
        }
        return Unit.f64582a;
    }
}
