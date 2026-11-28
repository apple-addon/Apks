package p446w0;

import O0.i;
import S.C2062f1;
import S.C2076l;
import U0.f;
import V0.C2541g;
import V0.C2558y;
import V0.C2559z;
import V0.r;
import Z0.a;
import Z0.c;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p025b1.d;
import p252m1.InterfaceC5453k;
import p308oi.l;
import p308oi.p;
import p312p1.G0;
import p447w1.v;
import p486y0.N;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f78543a = C2062f1.n(i.a.f14365a, N.f84309d);

    public static final void a(final C2541g c2541g, i iVar, long j10, InterfaceC6988n interfaceC6988n, final int i10) {
        final long j11;
        final i iVar2;
        C6994q c6994qI = interfaceC6988n.i(-1092052280);
        int i11 = (c6994qI.C(c2541g) ? 4 : 2) | i10 | (c6994qI.O(iVar) ? 256 : 128);
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.f(j10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if (c6994qI.s(i11 & 1, (i11 & 1171) != 1170)) {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
            }
            c6994qI.Z();
            boolean zO = c6994qI.O(c2541g);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new a(c2541g);
                c6994qI.t(objA);
            }
            b((a) objA, null, iVar, j10, c6994qI, i11 & 8176, 0);
            iVar2 = iVar;
            j11 = j10;
        } else {
            j11 = j10;
            iVar2 = iVar;
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.P1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    R1.a(c2541g, iVar2, j11, (InterfaceC6988n) obj, o.m(i10 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0089  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x0112  */
    /* JADX WARN: Code duplicated, block: B:88:0x0134  */
    /* JADX WARN: Code duplicated, block: B:90:0x014f  */
    /* JADX WARN: Code duplicated, block: B:93:0x0158  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public static final void b(final c cVar, final String str, i iVar, final long j10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        i iVar2;
        boolean z10;
        S0 s0A0;
        int i13;
        i iVar3;
        boolean z11;
        Object rVar;
        i iVarB;
        long jH;
        boolean z12;
        Object objA;
        int i14;
        C6994q c6994qI = interfaceC6988n.i(-2142239481);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(cVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(str) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                if (c6994qI.f(j10)) {
                    i14 = 2048;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            if ((i12 & 1171) != 1170) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i12 & 1, z10)) {
                c6994qI.z0();
                i13 = i10 & 1;
                iVar3 = i.a.f14365a;
                if (i13 == 0 && !c6994qI.g0()) {
                    c6994qI.I();
                } else if (i15 != 0) {
                    iVar2 = iVar3;
                }
                i iVar4 = iVar2;
                c6994qI.Z();
                z11 = (((i12 & 7168) ^ 3072) <= 2048 && c6994qI.f(j10)) || (i12 & 3072) == 2048;
                Object objA2 = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (!z11 || objA2 == c0912a) {
                    if (C2558y.c(j10, C2558y.f23311i)) {
                        rVar = null;
                    } else {
                        rVar = new r(j10, 5);
                    }
                    c6994qI.t(rVar);
                } else {
                    rVar = objA2;
                }
                C2559z c2559z = (C2559z) rVar;
                if (str != null) {
                    c6994qI.P(-536990979);
                    if ((i12 & 112) == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objA = c6994qI.A();
                    if (z12 || objA == c0912a) {
                        objA = new L0(str, 1);
                        c6994qI.t(objA);
                    }
                    iVarB = v.b(iVar3, false, (l) objA);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(-536832197);
                    c6994qI.Y(false);
                    iVarB = iVar3;
                }
                G0.a aVar = G0.f67799a;
                if (f.a(cVar.h(), 9205357640488583168L)) {
                    iVar3 = f78543a;
                } else {
                    jH = cVar.h();
                    if (Float.isInfinite(Float.intBitsToFloat((int) (jH >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (jH & 4294967295L)))) {
                        iVar3 = f78543a;
                    }
                }
                C2076l.a(S0.r.a(iVar4.d1(iVar3), cVar, null, InterfaceC5453k.a.f64980b, 0.0f, c2559z, 22).d1(iVarB), c6994qI, 0);
                iVar2 = iVar4;
            } else {
                c6994qI.I();
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                final i iVar5 = iVar2;
                s0A0.f85921d = new p() { // from class: w0.Q1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        long j11 = j10;
                        R1.b(cVar, str, iVar5, j11, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        iVar2 = iVar;
        if ((i10 & 3072) == 0) {
            if (c6994qI.f(j10)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i12 |= i14;
        }
        if ((i12 & 1171) != 1170) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i12 & 1, z10)) {
            c6994qI.z0();
            i13 = i10 & 1;
            iVar3 = i.a.f14365a;
            if (i13 == 0) {
                if (i15 != 0) {
                    iVar2 = iVar3;
                }
            } else if (i15 != 0) {
                iVar2 = iVar3;
            }
            i iVar6 = iVar2;
            c6994qI.Z();
            if (((i12 & 7168) ^ 3072) <= 2048) {
            }
            Object objA3 = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            if (z11) {
                if (C2558y.c(j10, C2558y.f23311i)) {
                    rVar = null;
                } else {
                    rVar = new r(j10, 5);
                }
                c6994qI.t(rVar);
            } else {
                if (C2558y.c(j10, C2558y.f23311i)) {
                    rVar = null;
                } else {
                    rVar = new r(j10, 5);
                }
                c6994qI.t(rVar);
            }
            C2559z c2559z2 = (C2559z) rVar;
            if (str != null) {
                c6994qI.P(-536990979);
                if ((i12 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objA = c6994qI.A();
                if (z12) {
                    objA = new L0(str, 1);
                    c6994qI.t(objA);
                } else {
                    objA = new L0(str, 1);
                    c6994qI.t(objA);
                }
                iVarB = v.b(iVar3, false, (l) objA);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-536832197);
                c6994qI.Y(false);
                iVarB = iVar3;
            }
            G0.a aVar2 = G0.f67799a;
            if (f.a(cVar.h(), 9205357640488583168L)) {
                jH = cVar.h();
                if (Float.isInfinite(Float.intBitsToFloat((int) (jH >> 32)))) {
                    iVar3 = f78543a;
                }
            } else {
                iVar3 = f78543a;
            }
            C2076l.a(S0.r.a(iVar6.d1(iVar3), cVar, null, InterfaceC5453k.a.f64980b, 0.0f, c2559z2, 22).d1(iVarB), c6994qI, 0);
            iVar2 = iVar6;
        } else {
            c6994qI.I();
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final i iVar7 = iVar2;
            s0A0.f85921d = new p() { // from class: w0.Q1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    long j11 = j10;
                    R1.b(cVar, str, iVar7, j11, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0050  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:35:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x006b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0074  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0090  */
    /* JADX WARN: Code duplicated, block: B:57:0x0093  */
    /* JADX WARN: Code duplicated, block: B:60:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public static final void c(final d dVar, final String str, i iVar, long j10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        i iVar2;
        long j11;
        boolean z10;
        final long j12;
        final i iVar3;
        S0 s0A0;
        i iVar4;
        i iVar5;
        long j13;
        C6994q c6994qI = interfaceC6988n.i(-126890956);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(dVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(str) ? 32 : 16;
        }
        int i13 = i11 & 4;
        if (i13 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                iVar2 = iVar;
                i12 |= c6994qI.O(iVar2) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                if ((i11 & 8) == 0) {
                    j11 = j10;
                    int i14 = c6994qI.f(j11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
                    i12 |= i14;
                } else {
                    j11 = j10;
                }
                i12 |= i14;
            } else {
                j11 = j10;
            }
            if ((i12 & 1171) != 1170) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i12 & 1, z10)) {
                c6994qI.z0();
                if ((i10 & 1) != 0 || c6994qI.g0()) {
                    if (i13 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        iVar5 = iVar4;
                        j13 = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                    } else {
                        iVar5 = iVar4;
                    }
                    c6994qI.Z();
                    b(p025b1.o.b(dVar, c6994qI), str, iVar5, j13, c6994qI, (i12 & 112) | 8 | (i12 & 896) | (i12 & 7168), 0);
                    iVar3 = iVar5;
                    j12 = j13;
                } else {
                    c6994qI.I();
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    iVar5 = iVar2;
                }
                j13 = j11;
                c6994qI.Z();
                b(p025b1.o.b(dVar, c6994qI), str, iVar5, j13, c6994qI, (i12 & 112) | 8 | (i12 & 896) | (i12 & 7168), 0);
                iVar3 = iVar5;
                j12 = j13;
            } else {
                c6994qI.I();
                j12 = j11;
                iVar3 = iVar2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.O1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        long j14 = j12;
                        R1.c(dVar, str, iVar3, j14, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        iVar2 = iVar;
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                j11 = j10;
                if (c6994qI.f(j11)) {
                }
                i12 |= i14;
            } else {
                j11 = j10;
            }
            i12 |= i14;
        } else {
            j11 = j10;
        }
        if ((i12 & 1171) != 1170) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i12 & 1, z10)) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i13 != 0) {
                    iVar4 = i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    iVar5 = iVar4;
                    j13 = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                } else {
                    iVar5 = iVar4;
                    j13 = j11;
                }
            } else {
                if (i13 != 0) {
                    iVar4 = i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    iVar5 = iVar4;
                    j13 = ((C2558y) c6994qI.y(C6519w0.f79895a)).f23313a;
                } else {
                    iVar5 = iVar4;
                    j13 = j11;
                }
            }
            c6994qI.Z();
            b(p025b1.o.b(dVar, c6994qI), str, iVar5, j13, c6994qI, (i12 & 112) | 8 | (i12 & 896) | (i12 & 7168), 0);
            iVar3 = iVar5;
            j12 = j13;
        } else {
            c6994qI.I();
            j12 = j11;
            iVar3 = iVar2;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.O1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    long j14 = j12;
                    R1.c(dVar, str, iVar3, j14, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
