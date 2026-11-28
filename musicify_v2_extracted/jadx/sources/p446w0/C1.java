package p446w0;

import H1.n;
import O0.i;
import S.C2062f1;
import X0.e;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p308oi.l;
import p308oi.p;
import p486y0.C6896p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1 {
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0095  */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static final void a(i iVar, float f10, long j10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        i iVar2;
        int i12;
        final float f11;
        final long jE;
        boolean z10;
        final i iVar3;
        final float f12;
        final long j11;
        S0 s0A0;
        i iVar4;
        boolean z11;
        boolean z12;
        Object objA;
        int i13;
        C6994q c6994qI = interfaceC6988n.i(75144485);
        boolean z13 = true;
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
            iVar2 = iVar;
        } else if ((i10 & 6) == 0) {
            iVar2 = iVar;
            i12 = (c6994qI.O(iVar2) ? 4 : 2) | i10;
        } else {
            iVar2 = iVar;
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 == 0) {
            if ((i10 & 48) == 0) {
                f11 = f10;
                i12 |= c6994qI.d(f11) ? 32 : 16;
            }
            if ((i10 & BR.showDescription) == 0) {
                jE = j10;
                if ((i11 & 4) == 0 || !c6994qI.f(jE)) {
                    i13 = 128;
                } else {
                    i13 = 256;
                }
                i12 |= i13;
            } else {
                jE = j10;
            }
            if ((i12 & BR.forceLyricsButtonEnabled) != 146) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c6994qI.s(i12 & 1, z10)) {
                c6994qI.z0();
                if ((i10 & 1) != 0 || c6994qI.g0()) {
                    if (i14 != 0) {
                        iVar4 = i.a.f14365a;
                    } else {
                        iVar4 = iVar2;
                    }
                    if (i15 != 0) {
                        f11 = C6541z1.f80028a;
                    }
                    if ((i11 & 4) != 0) {
                        float f13 = C6541z1.f80028a;
                        i12 &= -897;
                        jE = C6478q0.e(C6896p.f84676a, c6994qI);
                    }
                } else {
                    c6994qI.I();
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    iVar4 = iVar2;
                }
                c6994qI.Z();
                i iVarF = C2062f1.f(C2062f1.e(iVar4, 1.0f), f11);
                if ((i12 & 112) == 32) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((((i12 & 896) ^ BR.showDescription) > 256 || !c6994qI.f(jE)) && (i12 & BR.showDescription) != 256) {
                }
                z12 = z11 | z13;
                objA = c6994qI.A();
                if (z12 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new l() { // from class: w0.A1
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            e eVar = (e) obj;
                            float f14 = f11;
                            float fA1 = eVar.A1(f14);
                            float f15 = 2;
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(eVar.A1(f14) / f15)) & 4294967295L);
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.c() >> 32));
                            eVar.M(jE, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(eVar.A1(f14) / f15)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), fA1, (480 & 16) != 0 ? 0 : 0);
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA);
                }
                n.c(iVarF, (l) objA, c6994qI, 0);
                iVar3 = iVar4;
            } else {
                c6994qI.I();
                iVar3 = iVar2;
            }
            f12 = f11;
            j11 = jE;
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.B1
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        long j12 = j11;
                        C1.a(iVar3, f12, j12, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        f11 = f10;
        if ((i10 & BR.showDescription) == 0) {
            jE = j10;
            if ((i11 & 4) == 0) {
                i13 = 128;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        } else {
            jE = j10;
        }
        if ((i12 & BR.forceLyricsButtonEnabled) != 146) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c6994qI.s(i12 & 1, z10)) {
            c6994qI.z0();
            if ((i10 & 1) != 0) {
                if (i14 != 0) {
                    iVar4 = i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                if (i15 != 0) {
                    f11 = C6541z1.f80028a;
                }
                if ((i11 & 4) != 0) {
                    float f14 = C6541z1.f80028a;
                    i12 &= -897;
                    jE = C6478q0.e(C6896p.f84676a, c6994qI);
                }
            } else {
                if (i14 != 0) {
                    iVar4 = i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                if (i15 != 0) {
                    f11 = C6541z1.f80028a;
                }
                if ((i11 & 4) != 0) {
                    float f15 = C6541z1.f80028a;
                    i12 &= -897;
                    jE = C6478q0.e(C6896p.f84676a, c6994qI);
                }
            }
            c6994qI.Z();
            i iVarF2 = C2062f1.f(C2062f1.e(iVar4, 1.0f), f11);
            if ((i12 & 112) == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            z13 = ((i12 & 896) ^ BR.showDescription) > 256 ? false : false;
            z12 = z11 | z13;
            objA = c6994qI.A();
            if (z12) {
                objA = new l() { // from class: w0.A1
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        e eVar = (e) obj;
                        float f16 = f11;
                        float fA1 = eVar.A1(f16);
                        float f17 = 2;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(eVar.A1(f16) / f17)) & 4294967295L);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.c() >> 32));
                        eVar.M(jE, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(eVar.A1(f16) / f17)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), fA1, (480 & 16) != 0 ? 0 : 0);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA);
            } else {
                objA = new l() { // from class: w0.A1
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        e eVar = (e) obj;
                        float f16 = f11;
                        float fA1 = eVar.A1(f16);
                        float f17 = 2;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(eVar.A1(f16) / f17)) & 4294967295L);
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (eVar.c() >> 32));
                        eVar.M(jE, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(eVar.A1(f16) / f17)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32), fA1, (480 & 16) != 0 ? 0 : 0);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA);
            }
            n.c(iVarF2, (l) objA, c6994qI, 0);
            iVar3 = iVar4;
        } else {
            c6994qI.I();
            iVar3 = iVar2;
        }
        f12 = f11;
        j11 = jE;
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.B1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    long j12 = j11;
                    C1.a(iVar3, f12, j12, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
