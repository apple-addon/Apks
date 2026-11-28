package com.apple.android.music.room;

import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p308oi.p;
import p506z0.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BlurTarget f48639a;

    public k(BlurTarget blurTarget) {
        this.f48639a = blurTarget;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            F.a(Rb.n.f17006a.b(this.f48639a), g.f48631a, interfaceC6988n2, 56);
        }
        return Unit.f62964a;
    }
}
