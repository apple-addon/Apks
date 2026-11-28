package com.apple.android.music.collection2.fragment;

import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.collection2.fragment.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11211u implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f40990a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f40991b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25665X f40992c;

    public C11211u(String str, long j10, C25665X c25665x) {
        this.f40990a = str;
        this.f40991b = j10;
        this.f40992c = c25665x;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C23995S5.m30325b(this.f40990a, null, this.f40991b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f40992c, interfaceC25604n2, 0, 0, 131066);
        }
        return Unit.f64582a;
    }
}
