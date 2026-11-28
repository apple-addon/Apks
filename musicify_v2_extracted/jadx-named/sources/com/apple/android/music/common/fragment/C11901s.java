package com.apple.android.music.common.fragment;

import kotlin.Unit;
import p116F7.C1333p;
import p151H0.C1853i;
import p298O4.C4351H;
import p568bc.C9920e;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11901s implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MusicContentFragment f42784a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4351H f42785b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1333p f42786c;

    public C11901s(MusicContentFragment musicContentFragment, C4351H c4351h, C1333p c1333p) {
        this.f42784a = musicContentFragment;
        this.f42785b = c4351h;
        this.f42786c = c1333p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C9920e.m14195b(false, C1853i.m3073c(-854913987, true, new C11900r(this.f42784a, this.f42785b, this.f42786c), interfaceC25604n2), interfaceC25604n2, 48, 1);
        }
        return Unit.f64582a;
    }
}
