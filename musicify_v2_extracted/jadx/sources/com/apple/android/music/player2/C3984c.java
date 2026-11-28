package com.apple.android.music.player2;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: com.apple.android.music.player2.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3984c implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FullScreenVideoActivity f47376a;

    public C3984c(FullScreenVideoActivity fullScreenVideoActivity) {
        this.f47376a = fullScreenVideoActivity;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(-838425546);
            FullScreenVideoActivity fullScreenVideoActivity = this.f47376a;
            boolean zC = interfaceC6988n2.C(fullScreenVideoActivity);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new Ba.J(fullScreenVideoActivity, 5);
                interfaceC6988n2.t(objA);
            }
            p308oi.a aVar = (p308oi.a) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-838405404);
            boolean zC2 = interfaceC6988n2.C(fullScreenVideoActivity);
            Object objA2 = interfaceC6988n2.A();
            if (zC2 || objA2 == c0912a) {
                objA2 = new Ba.K(fullScreenVideoActivity, 3);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            Y.a(aVar, (p308oi.a) objA2, interfaceC6988n2, 0);
            C4004v.b(interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
