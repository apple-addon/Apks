package com.apple.android.music.replayinapp;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21238q;
import p930wa.C24644y0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14517j implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC14508b f49876a;

    public C14517j(InterfaceC14508b interfaceC14508b) {
        this.f49876a = interfaceC14508b;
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
            C24644y0.m30680b(null, ((InterfaceC14508b.b) this.f49876a).f49857a, interfaceC25604n2, C13449BR.showDescription);
        }
        return Unit.f64582a;
    }
}
