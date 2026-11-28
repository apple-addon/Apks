package com.apple.android.music.ui.modal;

import Ck.C1036v;
import I.C1231c;
import I.C1235e;
import Sb.C2289t4;
import kotlin.Unit;
import p312p1.C5675o0;
import p312p1.InterfaceC5645a1;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class X0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f50822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f50823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f50824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f50825d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f50826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f50827f;

    static {
        float f10 = 10;
        f50822a = f10;
        float f11 = 16;
        f50823b = f11;
        f50824c = f11;
        f50826e = f11;
        f50827f = f10;
    }

    public static final void a(final String title, final p308oi.l onPinEntered, final p308oi.a onDismissRequest, O0.i.a aVar, final String str, final boolean z10, final int i10, InterfaceC6988n interfaceC6988n, final int i11) {
        H0.h hVarC;
        boolean z11;
        C6994q c6994q;
        final O0.i.a aVar2;
        kotlin.jvm.internal.l.g(title, "title");
        kotlin.jvm.internal.l.g(onPinEntered, "onPinEntered");
        kotlin.jvm.internal.l.g(onDismissRequest, "onDismissRequest");
        C6994q c6994qI = interfaceC6988n.i(1466511095);
        int i12 = i11 | (c6994qI.O(title) ? 4 : 2) | (c6994qI.C(onPinEntered) ? 32 : 16) | (c6994qI.C(onDismissRequest) ? 256 : 128) | 3072 | (c6994qI.O(str) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.c(z10) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.e(i10) ? 1048576 : 524288);
        if ((599187 & i12) == 599186 && c6994qI.j()) {
            c6994qI.I();
            aVar2 = aVar;
            c6994q = c6994qI;
        } else {
            O0.i.a aVar3 = O0.i.a.f14365a;
            c6994qI.P(-1682494952);
            boolean z12 = (3670016 & i12) == 1048576;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z12 || objA == c0912a) {
                objA = C4.f.h("");
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            Object objD = J3.C.d(-1682492696, c6994qI, false);
            if (objD == c0912a) {
                objD = new T0.A();
                c6994qI.t(objD);
            }
            T0.A a10 = (T0.A) objD;
            c6994qI.Y(false);
            InterfaceC5645a1 interfaceC5645a1 = (InterfaceC5645a1) c6994qI.y(C5675o0.f67973p);
            c6994qI.P(-1682488826);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = C1235e.a(0.0f);
                c6994qI.t(objA2);
            }
            C1231c c1231c = (C1231c) objA2;
            c6994qI.Y(false);
            float fA1 = ((O1.c) c6994qI.y(C5675o0.f67966h)).A1(f50822a);
            Unit unit = Unit.f62964a;
            c6994qI.P(-1682473765);
            boolean zO = c6994qI.O(interfaceC5645a1);
            Object objA3 = c6994qI.A();
            if (zO || objA3 == c0912a) {
                objA3 = new R0(a10, interfaceC5645a1, null);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            p506z0.V.g(unit, (p308oi.p) objA3, c6994qI);
            c6994qI.P(-1682464701);
            boolean zO2 = c6994qI.O(interfaceC5645a1);
            Object objA4 = c6994qI.A();
            if (zO2 || objA4 == c0912a) {
                objA4 = new C1036v(interfaceC5645a1, 6);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            p506z0.V.c(unit, (p308oi.l) objA4, c6994qI);
            Integer numValueOf = Integer.valueOf(i10);
            c6994qI.P(-1682461460);
            boolean zC = ((458752 & i12) == 131072) | c6994qI.C(c1231c) | c6994qI.d(fA1);
            Object objA5 = c6994qI.A();
            if (zC || objA5 == c0912a) {
                hVarC = null;
                objA5 = new S0(z10, c1231c, fA1, null);
                c6994qI.t(objA5);
            } else {
                hVarC = null;
            }
            c6994qI.Y(false);
            p506z0.V.g(numValueOf, (p308oi.p) objA5, c6994qI);
            c6994qI.P(-1682447139);
            if (str == null) {
                z11 = true;
            } else {
                z11 = true;
                hVarC = H0.i.c(-36639175, true, new V0(str, z10), c6994qI);
            }
            H0.h hVar = hVarC;
            c6994qI.Y(false);
            c6994q = c6994qI;
            C4116p.b(onDismissRequest, aVar3, new S1.H(5, false, false), H0.i.c(1114908893, z11, new C2289t4(title, 1), c6994qI), hVar, H0.i.c(-1064860405, z11, new T0(onDismissRequest, interfaceC7000t0, onPinEntered, a10, title, c1231c, interfaceC5645a1), c6994qI), c6994q, ((i12 >> 6) & 14) | 200112, 0);
            aVar2 = aVar3;
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(title, onPinEntered, onDismissRequest, aVar2, str, z10, i10, i11) { // from class: com.apple.android.music.ui.modal.P0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f50754a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f50755b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f50756c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ O0.i.a f50757d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f50758e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f50759f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ int f50760g;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    boolean z13 = this.f50759f;
                    int i13 = this.f50760g;
                    X0.a(this.f50754a, this.f50755b, this.f50756c, this.f50757d, this.f50758e, z13, i13, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final O0.i iVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        C6994q c6994qI = interfaceC6988n.i(366214278);
        if ((((c6994qI.e(i10) ? 4 : 2) | i11 | (c6994qI.O(iVar) ? 32 : 16)) & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            p506z0.F.a(C5675o0.f67971n.b(O1.n.Ltr), H0.i.c(480907206, true, new W0(iVar, i10), c6994qI), c6994qI, 56);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(i10, i11, iVar) { // from class: com.apple.android.music.ui.modal.Q0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f50763a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ O0.i f50764b;

                {
                    this.f50764b = iVar;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    int i12 = this.f50763a;
                    X0.b(this.f50764b, (InterfaceC6988n) obj, i12, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
