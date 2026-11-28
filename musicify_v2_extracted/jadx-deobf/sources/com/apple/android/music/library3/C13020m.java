package com.apple.android.music.library3;

import java.util.List;
import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13020m implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ LibraryComposeContentFragment f45958a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f45959b;

    public C13020m(LibraryComposeContentFragment libraryComposeContentFragment, InterfaceC25623t0 interfaceC25623t0) {
        this.f45958a = libraryComposeContentFragment;
        this.f45959b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            int i10 = LibraryComposeContentFragment.f45610U;
            this.f45958a.m16651v1((List) this.f45959b.getValue(), interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
