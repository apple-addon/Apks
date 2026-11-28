package com.apple.android.music.room;

import eightbitlab.com.blurview.BlurTarget;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BlurTarget f48640a;

    public l(BlurTarget blurTarget) {
        this.f48640a = blurTarget;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            p036bc.e.b(false, H0.i.c(-611519821, true, new k(this.f48640a), interfaceC6988n2), interfaceC6988n2, 48, 1);
        }
        return Unit.f62964a;
    }
}
