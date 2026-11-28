package com.apple.android.music.listennow;

import kotlin.Unit;
import p338q8.L4;
import p506z0.InterfaceC6988n;
import p506z0.P0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListenNowFragment f45181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L4 f45182b;

    public M(ListenNowFragment listenNowFragment, L4 l10) {
        this.f45181a = listenNowFragment;
        this.f45182b = l10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p506z0.F.b(new P0[]{Rb.n.f17014i.b(this.f45181a), Rb.n.f17006a.b(this.f45182b.f70415X)}, C3751a.f45214a, interfaceC6988n2, 56);
        }
        return Unit.f62964a;
    }
}
