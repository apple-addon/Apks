package com.apple.android.music.collection.mediaapi.fragment;

import kotlin.Unit;
import p338q8.N4;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3335y implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N4 f39329a;

    public C3335y(N4 n10) {
        this.f39329a = n10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p506z0.F.a(Rb.n.f17006a.b(this.f39329a.f70623X), G.f38729a, interfaceC6988n2, 56);
        }
        return Unit.f62964a;
    }
}
