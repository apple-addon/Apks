package com.apple.android.music.library3;

import com.apple.android.music.library2.C12851a;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p116F7.C1320c;
import p170I.C2042A0;
import p437V.InterfaceC6950v;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library3.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12945P0 implements InterfaceC21238q<InterfaceC6950v, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C12851a f45731a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1320c f45732b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2042A0 f45733c;

    public C12945P0(C1320c c1320c, C2042A0 c2042a0, C12851a c12851a) {
        this.f45731a = c12851a;
        this.f45732b = c1320c;
        this.f45733c = c2042a0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6950v interfaceC6950v, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6950v item = interfaceC6950v;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C13039v0.m16774c(this.f45731a, this.f45732b, this.f45733c, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
