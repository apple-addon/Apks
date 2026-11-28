package com.apple.android.music.collection2.fragment;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p029B7.C0258c;
import p029B7.C0261f;
import p151H0.C1852h;
import p377S.InterfaceC5512A;
import p803oi.InterfaceC21238q;
import p912v7.C23680E;
import p912v7.C23681F;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11206p implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23681F f40971a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0258c f40972b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0261f f40973c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1852h f40974d;

    public C11206p(C23681F c23681f, C0258c c0258c, C0261f c0261f, C1852h c1852h) {
        this.f40971a = c23681f;
        this.f40972b = c0258c;
        this.f40973c = c0261f;
        this.f40974d = c1852h;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A CollectionHeader = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(CollectionHeader, "$this$CollectionHeader");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23680E.m30049d(this.f40971a, this.f40972b, this.f40973c, this.f40974d, interfaceC25604n2, 3120);
        }
        return Unit.f64582a;
    }
}
