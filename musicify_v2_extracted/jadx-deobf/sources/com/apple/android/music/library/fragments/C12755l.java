package com.apple.android.music.library.fragments;

import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p151H0.C1853i;
import p568bc.C9920e;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12755l implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BlurTarget f45248a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LibraryDetailsPageFragment f45249b;

    public C12755l(BlurTarget blurTarget, LibraryDetailsPageFragment libraryDetailsPageFragment) {
        this.f45248a = blurTarget;
        this.f45249b = libraryDetailsPageFragment;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C9920e.m14195b(false, C1853i.m3073c(1797585206, true, new C12754k(this.f45248a, this.f45249b), interfaceC25604n2), interfaceC25604n2, 48, 1);
        }
        return Unit.f64582a;
    }
}
