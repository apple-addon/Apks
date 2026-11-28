package p221k8;

import N8.q;
import O0.i;
import Rb.n;
import S.A;
import S.O0;
import U.C2403c;
import U.L;
import Ua.C2457h;
import Ua.C2458i;
import V0.C2558y;
import Y9.g;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.a;
import p308oi.p;
import p425ui.f;
import p446w0.C6416h1;
import p446w0.C6464o0;
import p446w0.C6472p1;
import p446w0.C6478q0;
import p446w0.F0;
import p446w0.G0;
import p446w0.Y2;
import p486y0.C6894n;
import p486y0.C6896p;
import p486y0.EnumC6893m;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: renamed from: k8.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5180d0 {
    public static final void a(final A a10, final InterfaceC7000t0 interfaceC7000t0, final C6472p1 c6472p1, final L listState, InterfaceC6988n interfaceC6988n, final int i10) {
        l.g(a10, "<this>");
        l.g(listState, "listState");
        C6994q c6994qI = interfaceC6988n.i(149789676);
        int i11 = i10 | (c6994qI.O(a10) ? 4 : 2) | (c6994qI.O(c6472p1) ? 256 : 128) | (c6994qI.O(listState) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            i iVarB = ExtensionsKt.b(a10.a(1.0f, true), "concert_hub_date_bottom_sheet_body", c6994qI);
            c6994qI.P(-1989664729);
            boolean z10 = (i11 & 896) == 256;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new g(interfaceC7000t0, 6, c6472p1);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C2403c.a(iVarB, listState, null, null, null, null, false, null, (p308oi.l) objA, c6994qI, (i11 >> 6) & 112, 508);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(interfaceC7000t0, c6472p1, listState, i10) { // from class: k8.Y

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ InterfaceC7000t0 f62276b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C6472p1 f62277c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ L f62278d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(49);
                    InterfaceC7000t0 interfaceC7000t1 = this.f62276b;
                    C6472p1 c6472p2 = this.f62277c;
                    L l = this.f62278d;
                    C5180d0.a(this.f62275a, interfaceC7000t1, c6472p2, l, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(InterfaceC7000t0 interfaceC7000t0, C6472p1 c6472p1, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(-1997982679);
        if ((((c6994qI.O(interfaceC7000t0) ? 4 : 2) | i10 | (c6994qI.O(c6472p1) ? 32 : 16)) & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C5239x0.a(O0.j(i.a.f14365a, 0.0f, 0.0f, 0.0f, C5183e0.f62348a, 7), H0.i.c(-1581909565, true, new C5177c0(interfaceC7000t0, c6472p1, (q) c6994qI.y(n.f17014i), (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b)), c6994qI), c6994qI, 54);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2457h(i10, 2, interfaceC7000t0, c6472p1);
        }
    }

    public static final void c(i iVar, C6472p1 c6472p1, InterfaceC6988n interfaceC6988n, int i10) {
        i iVar2 = iVar;
        C6472p1 c6472p2 = c6472p1;
        C6994q c6994qI = interfaceC6988n.i(20006797);
        int i11 = (c6994qI.O(iVar2) ? 4 : 2) | i10 | (c6994qI.O(c6472p2) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            f fVar = G0.f78193a;
            long j10 = C2558y.f23310h;
            E1 e10 = n.f17009d;
            long j11 = ((a) c6994qI.y(e10)).f35667z;
            long j12 = C2558y.f23305c;
            long j13 = ((a) c6994qI.y(e10)).f35667z;
            long j14 = ((a) c6994qI.y(e10)).f35623J;
            long j15 = ((a) c6994qI.y(e10)).f35623J;
            long j16 = ((a) c6994qI.y(e10)).f35623J;
            long j17 = ((a) c6994qI.y(e10)).f35623J;
            long j18 = ((a) c6994qI.y(e10)).f35667z;
            long j19 = C2558y.f23307e;
            long j20 = ((a) c6994qI.y(e10)).f35623J;
            long j21 = C2558y.f23311i;
            C6464o0 c6464o0 = (C6464o0) c6994qI.y(C6478q0.f79637a);
            F0 f10 = c6464o0.f79520e0;
            if (f10 == null) {
                c6994qI.P(642416503);
                long jD = C6478q0.d(c6464o0, C6894n.f84643a);
                long jD2 = C6478q0.d(c6464o0, C6894n.f84656o);
                long jD3 = C6478q0.d(c6464o0, C6894n.f84655n);
                long jD4 = C6478q0.d(c6464o0, C6894n.w);
                long jD5 = C6478q0.d(c6464o0, C6894n.f84662u);
                EnumC6893m enumC6893m = C6894n.f84642A;
                long jD6 = C6478q0.d(c6464o0, enumC6893m);
                long jB = C2558y.b(C6478q0.d(c6464o0, enumC6893m), 0.38f);
                EnumC6893m enumC6893m2 = C6894n.l;
                long jD7 = C6478q0.d(c6464o0, enumC6893m2);
                EnumC6893m enumC6893m3 = C6894n.f84666z;
                long jD8 = C6478q0.d(c6464o0, enumC6893m3);
                long jB2 = C2558y.b(C6478q0.d(c6464o0, enumC6893m3), 0.38f);
                EnumC6893m enumC6893m4 = C6894n.f84665y;
                long jD9 = C6478q0.d(c6464o0, enumC6893m4);
                long jB3 = C2558y.b(C6478q0.d(c6464o0, enumC6893m4), 0.38f);
                EnumC6893m enumC6893m5 = C6894n.f84654m;
                long jD10 = C6478q0.d(c6464o0, enumC6893m5);
                long jB4 = C2558y.b(C6478q0.d(c6464o0, enumC6893m5), 0.38f);
                EnumC6893m enumC6893m6 = C6894n.f84650h;
                long jD11 = C6478q0.d(c6464o0, enumC6893m6);
                long jB5 = C2558y.b(C6478q0.d(c6464o0, enumC6893m6), 0.38f);
                EnumC6893m enumC6893m7 = C6894n.f84649g;
                long jD12 = C6478q0.d(c6464o0, enumC6893m7);
                long jB6 = C2558y.b(C6478q0.d(c6464o0, enumC6893m7), 0.38f);
                long jD13 = C6478q0.d(c6464o0, enumC6893m2);
                long jD14 = C6478q0.d(c6464o0, C6894n.f84652j);
                long jD15 = C6478q0.d(c6464o0, C6894n.f84659r);
                long jD16 = C6478q0.d(c6464o0, C6894n.f84658q);
                long jD17 = C6478q0.d(c6464o0, C6896p.f84676a);
                Y2 y10 = Y2.f78795a;
                f10 = new F0(jD, jD2, jD3, jD4, jD5, c6464o0.f79540s, jD6, jB, jD7, jD8, jB2, jD9, jB3, jD10, jB4, jD11, jB5, jD12, jB6, jD13, jD14, jD16, jD15, jD17, Y2.d(c6464o0, c6994qI));
                c6464o0.f79520e0 = f10;
                c6994qI.J();
            } else {
                c6994qI.P(642290457);
                c6994qI.J();
            }
            if (j10 == 16) {
                j10 = f10.f78134a;
            }
            long j22 = j10;
            long j23 = j21 != 16 ? j21 : f10.f78135b;
            long j24 = j21 != 16 ? j21 : f10.f78136c;
            long j25 = j12 != 16 ? j12 : f10.f78137d;
            if (j13 == 16) {
                j13 = f10.f78138e;
            }
            long j26 = j13;
            long j27 = j21 != 16 ? j21 : f10.f78139f;
            long j28 = j21 != 16 ? j21 : f10.f78140g;
            long j29 = j21 != 16 ? j21 : f10.f78141h;
            long j30 = j14 != 16 ? j14 : f10.f78142i;
            long j31 = j21 != 16 ? j21 : f10.f78143j;
            long j32 = j21 != 16 ? j21 : f10.f78144k;
            long j33 = j15 != 16 ? j15 : f10.l;
            long j34 = j21 != 16 ? j21 : f10.f78145m;
            if (j11 == 16) {
                j11 = f10.f78146n;
            }
            long j35 = j11;
            if (j12 == 16) {
                j12 = f10.f78147o;
            }
            iVar2 = iVar;
            c6472p2 = c6472p1;
            C6416h1.a(c6472p2, iVar2, null, new F0(j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j12, j19 != 16 ? j19 : f10.f78148p, j21 != 16 ? j21 : f10.f78149q, j20 != 16 ? j20 : f10.f78150r, j21 != 16 ? j21 : f10.f78151s, j17 != 16 ? j17 : f10.f78152t, j16 != 16 ? j16 : f10.f78153u, j21 != 16 ? j21 : f10.f78154v, j18 != 16 ? j18 : f10.w, j21 != 16 ? j21 : f10.f78155x, f10.f78156y), null, null, false, null, c6994qI, ((i11 >> 3) & 14) | 1794048 | ((i11 << 3) & 112));
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C2458i(i10, 1, iVar2, c6472p2);
        }
    }
}
