package com.apple.android.music.common.fragment;

import kotlin.Unit;
import p116F7.C1333p;
import p298O4.C4351H;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.common.fragment.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11900r implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MusicContentFragment f42781a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4351H f42782b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1333p f42783c;

    public C11900r(MusicContentFragment musicContentFragment, C4351H c4351h, C1333p c1333p) {
        this.f42781a = musicContentFragment;
        this.f42782b = c4351h;
        this.f42783c = c1333p;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            this.f42781a.m16022h1(this.f42782b, this.f42783c, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
