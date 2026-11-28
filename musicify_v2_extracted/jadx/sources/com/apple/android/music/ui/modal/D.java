package com.apple.android.music.ui.modal;

import J3.C1366x;
import S.C2047a1;
import S.C2054d;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import V0.C2558y;
import W.C2655n;
import com.apple.android.music.playback.BR;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p446w0.C6461n4;
import p446w0.N2;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.A, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b1 f50664a;

        public a(b1 b1Var) {
            this.f50664a = b1Var;
        }

        @Override // p308oi.q
        public final Unit invoke(S.A a10, InterfaceC6988n interfaceC6988n, Integer num) {
            S.A Card = a10;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(Card, "$this$Card");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                X x10 = this.f50664a.f50852a;
                if (x10 != null) {
                    ContextMenuImageKt.a(x10, interfaceC6988n2, 0);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final O0.i iVar, final List menuItems, final C4134y0 c4134y0, final b1 b1Var, final List list, final boolean z10, float f10, S.T0 t9, final p308oi.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        final S.T0 t10;
        final float f11;
        kotlin.jvm.internal.l.g(menuItems, "menuItems");
        C6994q c6994qI = interfaceC6988n.i(-1595334130);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.C(menuItems) ? 32 : 16) | (c6994qI.C(c4134y0) ? 256 : 128) | (c6994qI.C(b1Var) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(list) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.c(z10) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) | 14155776 | (c6994qI.C(aVar) ? 67108864 : 33554432);
        if ((38347923 & i11) == 38347922 && c6994qI.j()) {
            c6994qI.I();
            f11 = f10;
            t10 = t9;
            c6994q = c6994qI;
        } else {
            float f12 = 0;
            float f13 = 0;
            S.T0 t11 = new S.T0(f13, f13, f13, f13);
            Object[] objArr = new Object[0];
            c6994qI.P(-381889573);
            boolean z11 = (458752 & i11) == 131072;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z11 || objA == c0912a) {
                objA = new p308oi.a() { // from class: com.apple.android.music.ui.modal.A
                    @Override // p308oi.a
                    public final Object invoke() {
                        return C4.f.h(Boolean.valueOf(z10));
                    }
                };
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C6461n4 c6461n4F = N2.f(((Boolean) ((InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, c6994qI, 0)).getValue()).booleanValue(), c6994qI, 0, 2);
            c6994qI.P(-381866173);
            boolean z12 = (234881024 & i11) == 67108864;
            Object objA2 = c6994qI.A();
            if (z12 || objA2 == c0912a) {
                objA2 = new p033b9.a0(1, aVar);
                c6994qI.t(objA2);
            }
            p308oi.a aVar2 = (p308oi.a) objA2;
            c6994qI.Y(false);
            c6994qI.P(-381877813);
            boolean zC = c6994qI.C(c4134y0);
            Object objA3 = c6994qI.A();
            if (zC || objA3 == c0912a) {
                objA3 = new C2655n(c4134y0, 9);
                c6994qI.t(objA3);
            }
            p308oi.l lVar = (p308oi.l) objA3;
            c6994qI.Y(false);
            c6994qI.P(-381871087);
            boolean zC2 = c6994qI.C(menuItems);
            Object objA4 = c6994qI.A();
            if (zC2 || objA4 == c0912a) {
                objA4 = new Ck.i0(menuItems, 5);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            C4132x0.a(iVar, t11, f12, 0L, 0L, 0.0f, c6461n4F, aVar2, lVar, (p308oi.l) objA4, H0.i.c(-2098752298, true, new C(b1Var, list), c6994qI), c6994q, (i11 & 14) | BR.textColorOverride, 56);
            t10 = t11;
            f11 = f12;
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(menuItems, c4134y0, b1Var, list, z10, f11, t10, aVar, i10) { // from class: com.apple.android.music.ui.modal.B

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ List f50650b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C4134y0 f50651c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ b1 f50652d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ List f50653e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ boolean f50654f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ float f50655g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ S.T0 f50656h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f50657j;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    S.T0 t12 = this.f50656h;
                    p308oi.a aVar3 = this.f50657j;
                    D.a(this.f50649a, this.f50650b, this.f50651c, this.f50652d, this.f50653e, this.f50654f, this.f50655g, t12, aVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(O0.i iVar, b1 b1Var, InterfaceC6988n interfaceC6988n, int i10) {
        String str;
        int i11 = 1;
        C6994q c6994qI = interfaceC6988n.i(1548018383);
        if ((((c6994qI.O(iVar) ? 4 : 2) | i10 | (c6994qI.C(b1Var) ? 32 : 16)) & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i iVarE = C2062f1.e(iVar, 1.0f);
            c6994qI.P(1620368502);
            boolean zC = c6994qI.C(b1Var);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new N5.P(b1Var, 9);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarC = K.U.c(iVarE, false, null, null, (p308oi.a) objA, 15);
            C2057e.k kVar = C2057e.f18731a;
            C2047a1 c2047a1A = S.Y0.a(C2057e.g(H.f50684e), O0.c.a.f14349k, c6994qI, 54);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC2 = O0.h.c(iVarC, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2047a1A, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC2, dVar, c6994qI);
            long j10 = C2558y.f23310h;
            p446w0.T.a(null, ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35682g, new p446w0.N(j10, j10, j10, j10), null, null, H0.i.c(-1394403527, true, new a(b1Var), c6994qI), c6994qI, 196608, 25);
            O0.i iVarF = C2062f1.f(O0.i.a.f14365a, H.f50683d);
            C2103z c2103zA = C2099x.a(new C2057e.j(4, false, new C2054d(0, (byte) 0)), O0.c.a.f14350m, c6994qI, 6);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T2 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(iVarF, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, cVar, c6994qI);
            H1.c(j0T2, eVar, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC3, dVar, c6994qI);
            c6994qI.P(-1881893661);
            C4091c0 c4091c0 = b1Var.f50853b;
            if (c4091c0 != null) {
                C4089b0.a(c4091c0, c6994qI, 0);
            }
            c6994qI.Y(false);
            c6994qI.P(-1881888508);
            C4091c0 c4091c1 = b1Var.f50855d;
            if (c4091c1 != null && (str = c4091c1.f50868b) != null && str.length() != 0) {
                C4089b0.a(c4091c1, c6994qI, 0);
            }
            i11 = 1;
            F9.k.g(c6994qI, false, true, true);
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.android.music.player2.O(i10, i11, iVar, b1Var);
        }
    }

    public static final void c(X imageState, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(imageState, "imageState");
        C6994q c6994qI = interfaceC6988n.i(927778457);
        if ((((c6994qI.C(imageState) ? 4 : 2) | i10) & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
        } else {
            File file = imageState.f50811c;
            if (file != null) {
                O0.i.a aVar = O0.i.a.f14365a;
                O0.i iVarF = C2062f1.f(C2062f1.e(aVar, 1.0f), H.f50692n);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                p506z0.J0 j0T = c6994qI.T();
                O0.i iVarC = O0.h.c(iVarF, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                K.A0.a(Y5.s.a(file, c6994qI), null, S.O0.f(aVar, H.f50693o), null, null, 0.0f, null, c6994qI, BR.textColorOverride, 120);
                c6994qI.Y(true);
            }
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p009a7.b(imageState, i10);
        }
    }
}
