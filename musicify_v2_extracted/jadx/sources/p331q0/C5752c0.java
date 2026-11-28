package p331q0;

import H0.h;
import I.C1253n;
import J3.C1344j;
import K.C1523a0;
import O0.i;
import O1.f;
import Q.k;
import S.C2062f1;
import V0.C2558y;
import X2.y;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p003a0.e;
import p003a0.g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p447w1.v;
import p506z0.C6994q;
import p506z0.F;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: renamed from: q0.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5752c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f69106a = 56;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f69107b = 48;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f69108c = 20;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final a aVar, i.a aVar2, p003a0.a aVar3, long j10, long j11, F f10, InterfaceC6988n interfaceC6988n, final int i10) {
        final i.a aVar4;
        final p003a0.a aVar5;
        final long j12;
        final long j13;
        final F f11;
        long j14;
        long jA;
        int i11;
        i.a aVar6;
        F f12;
        C6994q c6994qI = interfaceC6988n.i(-1506973027);
        int i12 = i10 | (c6994qI.C(aVar) ? 32 : 16) | 38366592;
        if (c6994qI.s(i12 & 1, (38347923 & i12) != 38347922)) {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                i.a aVar7 = i.a.f14365a;
                g gVar = ((C0) c6994qI.y(D0.f68940a)).f68934a;
                e eVar = new e(50);
                gVar.getClass();
                g gVar2 = new g(eVar, eVar, eVar, eVar);
                j14 = ((C2558y) ((C5775o) c6994qI.y(C5777p.f69253a)).f69241c.getValue()).f23313a;
                jA = C5777p.a(j14, c6994qI);
                float f13 = 6;
                float f14 = 12;
                float f15 = 8;
                float f16 = 8;
                boolean zD = c6994qI.d(f13) | c6994qI.d(f14) | c6994qI.d(f15) | c6994qI.d(f16);
                Object objA = c6994qI.A();
                if (zD || objA == InterfaceC6988n.a.f86081a) {
                    objA = new F(f13, f14, f15, f16);
                    c6994qI.t(objA);
                }
                i11 = i12 & (-268369921);
                aVar6 = aVar7;
                f12 = (F) objA;
                aVar5 = gVar2;
            } else {
                c6994qI.I();
                aVar5 = aVar3;
                j14 = j10;
                jA = j11;
                f12 = f10;
                i11 = i12 & (-268369921);
                aVar6 = aVar2;
            }
            c6994qI.Z();
            float f17 = f69107b;
            long j15 = jA;
            f11 = f12;
            j12 = j14;
            j13 = j15;
            b(aVar, C2062f1.r(aVar6, f17, f17, 0.0f, 12), aVar5, j12, j13, f11, H0.i.c(-555697957, true, new y(3), c6994qI), c6994qI, ((i11 >> 3) & 14) | 12583296);
            aVar4 = aVar6;
        } else {
            c6994qI.I();
            aVar4 = aVar2;
            aVar5 = aVar3;
            j12 = j10;
            j13 = j11;
            f11 = f10;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(aVar4, aVar5, j12, j13, f11, i10) { // from class: q0.Y

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i.a f69059b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p003a0.a f69060c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ long f69061d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ long f69062e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ F f69063f;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(7);
                    long j16 = this.f69062e;
                    F f18 = this.f69063f;
                    C5752c0.a(this.f69058a, this.f69059b, this.f69060c, this.f69061d, j16, f18, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final a aVar, final i iVar, final p003a0.a aVar2, final long j10, final long j11, final F f10, final h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994qI = interfaceC6988n.i(-482679837);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(aVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(null) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(aVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.f(j10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.f(j11) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.O(f10) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.C(hVar) ? 8388608 : 4194304;
        }
        if (c6994qI.s(i11 & 1, (4793491 & i11) != 4793490)) {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            c6994qI.P(36032728);
            Object objA = c6994qI.A();
            if (objA == c0912a) {
                objA = C1344j.c(c6994qI);
            }
            k kVar = (k) objA;
            c6994qI.Y(false);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new C1523a0(10);
                c6994qI.t(objA2);
            }
            i iVarB = v.b(iVar, false, (l) objA2);
            int i12 = (i11 >> 15) & 112;
            f10.getClass();
            c6994qI.P(-478475335);
            int i13 = (i12 & 14) ^ 6;
            boolean z10 = (i13 > 4 && c6994qI.O(kVar)) || (i12 & 6) == 4;
            Object objA3 = c6994qI.A();
            boolean z11 = z10;
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            if (z11 || objA3 == c0912a2) {
                objA3 = new X(f10.f68948a, f10.f68949b, f10.f68950c, f10.f68951d);
                c6994qI.t(objA3);
            }
            X x10 = (X) objA3;
            boolean zC = c6994qI.C(x10) | ((((i12 & 112) ^ 48) > 32 && c6994qI.O(f10)) || (i12 & 48) == 32);
            Object objA4 = c6994qI.A();
            if (zC || objA4 == c0912a2) {
                objA4 = new C(x10, f10, null);
                c6994qI.t(objA4);
            }
            V.g(f10, (p) objA4, c6994qI);
            boolean zC2 = ((i13 > 4 && c6994qI.O(kVar)) || (i12 & 6) == 4) | c6994qI.C(x10);
            Object objA5 = c6994qI.A();
            if (zC2 || objA5 == c0912a2) {
                objA5 = new E(kVar, x10, null);
                c6994qI.t(objA5);
            }
            V.g(kVar, (p) objA5, c6994qI);
            C1253n<f, V> c1253n = x10.f69049e.f6717c;
            c6994qI.J();
            c1.b(aVar, iVarB, false, aVar2, j10, j11, ((f) c1253n.f6803b.getValue()).f14397a, kVar, H0.i.c(-1823447062, true, new p() { // from class: q0.Z
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        F.a(C5790w.f69320a.b(Float.valueOf(C2558y.d(j11))), H0.i.c(-1072292694, true, new C5750b0((Object) hVar, 0), interfaceC6988n2), interfaceC6988n2, 56);
                    } else {
                        interfaceC6988n2.I();
                    }
                    return Unit.f62964a;
                }
            }, c6994qI), c6994qI, (i11 & 14) | C.ENCODING_PCM_32BIT | (i11 & 7168) | (57344 & i11) | (458752 & i11), 68);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: q0.a0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar2 = hVar;
                    C5752c0.b(aVar, iVar, aVar2, j10, j11, f10, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
