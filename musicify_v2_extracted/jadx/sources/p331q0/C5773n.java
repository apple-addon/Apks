package p331q0;

import Aa.g;
import C4.f;
import H0.h;
import I.C1231c;
import I.C1253n;
import I.i1;
import J3.C1344j;
import M0.q;
import O0.i;
import Q.d;
import Q.j;
import Q.k;
import Q.m;
import R6.b;
import S.R0;
import V0.C2558y;
import V0.f0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p200j8.C5101j;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p447w1.v;
import p506z0.C6994q;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: renamed from: q0.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5773n {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final a aVar, final i iVar, final b bVar, final f0 f0Var, final C5794y c5794y, final R0 r10, h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        final h hVar2;
        C6994q c6994q;
        C1231c c1231c;
        int i11;
        C1253n c1253n;
        C6994q c6994qI = interfaceC6988n.i(-1084573925);
        int i12 = (c6994qI.O(r10) ? 67108864 : 33554432) | i10 | (c6994qI.C(aVar) ? 4 : 2) | (c6994qI.O(iVar) ? 32 : 16) | (c6994qI.c(true) ? 256 : 128) | (c6994qI.O(null) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(bVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(f0Var) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.O(null) ? 1048576 : 524288) | (c6994qI.O(c5794y) ? 8388608 : 4194304);
        if (c6994qI.s(i12 & 1, (306783379 & i12) != 306783378)) {
            c6994qI.z0();
            int i13 = i10 & 1;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (i13 != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            c6994qI.P(497721888);
            Object objA = c6994qI.A();
            if (objA == c0912a) {
                objA = C1344j.c(c6994qI);
            }
            k kVar = (k) objA;
            c6994qI.Y(false);
            int i14 = i12 >> 6;
            c5794y.getClass();
            c6994qI.P(-2133647540);
            final InterfaceC7000t0 interfaceC7000t0J = f.j(new C2558y(c5794y.f69340b), c6994qI);
            c6994qI.J();
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new g(7);
                c6994qI.t(objA2);
            }
            i iVarB = v.b(iVar, false, (l) objA2);
            c6994qI.P(-655254499);
            InterfaceC7000t0 interfaceC7000t0J2 = f.j(new C2558y(c5794y.f69339a), c6994qI);
            c6994qI.J();
            long j10 = ((C2558y) interfaceC7000t0J2.getValue()).f23313a;
            long jB = C2558y.b(((C2558y) interfaceC7000t0J.getValue()).f23313a, 1.0f);
            if (bVar == null) {
                c6994qI.P(498128545);
                c6994qI.Y(false);
                kVar = kVar;
                i11 = i14;
                c1253n = null;
            } else {
                c6994qI.P(1401541984);
                c6994qI.P(-1588756907);
                Object objA3 = c6994qI.A();
                if (objA3 == c0912a) {
                    objA3 = new q();
                    c6994qI.t(objA3);
                }
                q qVar = (q) objA3;
                boolean zO = c6994qI.O(kVar);
                Object objA4 = c6994qI.A();
                if (zO || objA4 == c0912a) {
                    objA4 = new C5796z(kVar, qVar, null);
                    c6994qI.t(objA4);
                }
                V.g(kVar, (p) objA4, c6994qI);
                j jVar = (j) p042bi.v.m0(qVar);
                if (!(jVar instanceof m.b) && !(jVar instanceof Q.g)) {
                    boolean z10 = jVar instanceof d;
                }
                Object objA5 = c6994qI.A();
                if (objA5 == c0912a) {
                    objA5 = new C1231c(new O1.f(0.0f), i1.f6770c, null, 12);
                    c6994qI.t(objA5);
                }
                C1231c c1231c2 = (C1231c) objA5;
                O1.f fVar = new O1.f(0.0f);
                boolean zC = ((((i14 & 896) ^ BR.showDescription) > 256 && c6994qI.O(bVar)) || (i14 & BR.showDescription) == 256) | ((((i14 & 14) ^ 6) > 4 && c6994qI.c(true)) || (i14 & 6) == 4) | c6994qI.C(c1231c2) | c6994qI.d(0.0f) | c6994qI.C(jVar);
                Object objA6 = c6994qI.A();
                if (zC || objA6 == c0912a) {
                    c1231c = c1231c2;
                    i11 = i14;
                    A a10 = new A(c1231c, 0.0f, bVar, jVar, null);
                    c6994qI.t(a10);
                    objA6 = a10;
                } else {
                    c1231c = c1231c2;
                    i11 = i14;
                }
                V.g(fVar, (p) objA6, c6994qI);
                c1253n = c1231c.f6717c;
                c6994qI.J();
                c6994qI.Y(false);
            }
            hVar2 = hVar;
            c6994q = c6994qI;
            c1.b(aVar, iVarB, true, f0Var, j10, jB, c1253n != null ? ((O1.f) c1253n.f6803b.getValue()).f14397a : 0, kVar, H0.i.c(-20345758, true, new p() { // from class: q0.l
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        F.a(C5790w.f69320a.b(Float.valueOf(C2558y.d(((C2558y) interfaceC7000t0J.getValue()).f23313a))), H0.i.c(-869936862, true, new C5101j(r10, hVar2), interfaceC6988n2), interfaceC6988n2, 56);
                    } else {
                        interfaceC6988n2.I();
                    }
                    return Unit.f62964a;
                }
            }, c6994qI), c6994q, (i12 & 14) | C.ENCODING_PCM_32BIT | (i12 & 896) | (i11 & 7168) | (3670016 & i12), 0);
        } else {
            hVar2 = hVar;
            c6994q = c6994qI;
            c6994q.I();
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final h hVar3 = hVar2;
            s0A0.f85921d = new p(iVar, bVar, f0Var, c5794y, r10, hVar3, i10) { // from class: q0.m

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f69221b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ f0 f69222c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ C5794y f69223d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ R0 f69224e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ h f69225f;

                {
                    this.f69222c = f0Var;
                    this.f69223d = c5794y;
                    this.f69224e = r10;
                    this.f69225f = hVar3;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(805306369);
                    C5794y c5794y2 = this.f69223d;
                    h hVar4 = this.f69225f;
                    C5773n.a(this.f69220a, this.f69221b, null, this.f69222c, c5794y2, this.f69224e, hVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
