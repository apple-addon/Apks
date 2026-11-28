package com.apple.android.music.ui.modal;

import K.C1565w;
import S.C2062f1;
import V0.C2558y;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p1 {
    public static final void a(final String str, final String str2, final String str3, final String str4, int i10, final p308oi.a onDismissRequest, final p308oi.l onConfirm, InterfaceC6988n interfaceC6988n, final int i11) {
        final int i12;
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        kotlin.jvm.internal.l.g(onConfirm, "onConfirm");
        C6994q c6994qI = interfaceC6988n.i(-1651244322);
        int i13 = i11 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.O(str2) ? 32 : 16) | (c6994qI.O(str3) ? 256 : 128) | (c6994qI.O(str4) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | 1794048 | (c6994qI.C(onDismissRequest) ? 8388608 : 4194304) | (c6994qI.C(onConfirm) ? 67108864 : 33554432);
        if ((38347923 & i13) == 38347922 && c6994qI.j()) {
            c6994qI.I();
            i12 = i10;
        } else {
            c6994qI.P(-1134941846);
            boolean z10 = (i13 & 896) == 256;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = C4.f.h(str3);
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            O0.i iVarE = C2062f1.e(O0.i.a.f14365a, 0.9f);
            E1 e10 = Rb.n.f17011f;
            C4116p.a(onDismissRequest, H0.i.c(1803230982, true, new l1(onConfirm, 0, interfaceC7000t0), c6994qI), C1565w.b(Kf.f.f(iVarE, ((p036bc.f) c6994qI.y(e10)).f35685j), C2558y.f23310h, ((p036bc.f) c6994qI.y(e10)).f35685j), H0.i.c(-967973692, true, new com.apple.android.music.social.fragments.f(1, onDismissRequest), c6994qI), H0.i.c(-206092381, true, new C4131x(str, 1), c6994qI), H0.i.c(555788930, true, new o1(str2, str4, interfaceC7000t0), c6994qI), c6994qI, 224304 | ((i13 >> 21) & 14), 0);
            i12 = 1;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, str2, str3, str4, i12, onDismissRequest, onConfirm, i11) { // from class: com.apple.android.music.ui.modal.j1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f50926a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f50927b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f50928c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f50929d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f50930e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f50931f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f50932g;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    String str5 = this.f50928c;
                    p308oi.a aVar = this.f50931f;
                    p308oi.l lVar = this.f50932g;
                    p1.a(this.f50926a, this.f50927b, str5, this.f50929d, this.f50930e, aVar, lVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
