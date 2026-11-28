package p446w0;

import C4.f;
import H0.h;
import K.M;
import O0.i;
import V0.f0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import p308oi.p;
import p486y0.C6898s;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T {
    /* JADX WARN: Code duplicated, block: B:100:0x0120  */
    /* JADX WARN: Code duplicated, block: B:101:0x0128  */
    /* JADX WARN: Code duplicated, block: B:104:0x014a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0194  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00be  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:94:0x0100  */
    /* JADX WARN: Code duplicated, block: B:95:0x010f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0114  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(i iVar, f0 f0Var, N n10, P p8, M m10, final h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        i iVar2;
        int i12;
        f0 f0Var2;
        N n11;
        P pB;
        M m11;
        boolean z10;
        C6994q c6994q;
        final i iVar3;
        final f0 f0Var3;
        final N n12;
        final P p10;
        final M m12;
        S0 s0A0;
        i iVar4;
        f0 f0VarB;
        N nC;
        i iVar5;
        P p11;
        f0 f0Var4;
        M m13;
        InterfaceC6988n.a.C0912a c0912a;
        Object objA;
        int i13;
        C6994q c6994qI = interfaceC6988n.i(1359693790);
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
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                f0Var2 = f0Var;
                int i15 = c6994qI.O(f0Var2) ? 32 : 16;
                i12 |= i15;
            } else {
                f0Var2 = f0Var;
            }
            i12 |= i15;
        } else {
            f0Var2 = f0Var;
        }
        if ((i10 & BR.showDescription) == 0) {
            if ((i11 & 4) == 0) {
                n11 = n10;
                int i16 = c6994qI.O(n11) ? 256 : 128;
                i12 |= i16;
            } else {
                n11 = n10;
            }
            i12 |= i16;
        } else {
            n11 = n10;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                pB = p8;
                int i17 = c6994qI.O(pB) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
                i12 |= i17;
            } else {
                pB = p8;
            }
            i12 |= i17;
        } else {
            pB = p8;
        }
        int i18 = i11 & 16;
        if (i18 == 0) {
            if ((i10 & 24576) == 0) {
                m11 = m10;
                i12 |= c6994qI.O(m11) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
            }
            if ((196608 & i10) == 0) {
                if (c6994qI.C(hVar)) {
                    i13 = 131072;
                } else {
                    i13 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i13;
            }
            if ((74899 & i12) != 74898) {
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
                    if ((i11 & 2) != 0) {
                        f0VarB = C6391d4.b(C6898s.f84696c, c6994qI);
                        i12 &= -113;
                    } else {
                        f0VarB = f0Var2;
                    }
                    if ((i11 & 4) != 0) {
                        nC = O.c((C6464o0) c6994qI.y(C6478q0.f79637a));
                        i12 &= -897;
                    } else {
                        nC = n11;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                        pB = O.b(0.0f, 63);
                    }
                    if (i18 != 0) {
                        P p12 = pB;
                        iVar5 = iVar4;
                        p11 = p12;
                        f0Var4 = f0VarB;
                        m13 = null;
                    } else {
                        P p13 = pB;
                        iVar5 = iVar4;
                        p11 = p13;
                        f0Var4 = f0VarB;
                        m13 = m11;
                    }
                } else {
                    c6994qI.I();
                    if ((i11 & 2) != 0) {
                        i12 &= -113;
                    }
                    if ((i11 & 4) != 0) {
                        i12 &= -897;
                    }
                    if ((i11 & 8) != 0) {
                        i12 &= -7169;
                    }
                    f0Var4 = f0Var2;
                    nC = n11;
                    p11 = pB;
                    m13 = m11;
                    iVar5 = iVar2;
                }
                c6994qI.Z();
                long j10 = nC.f78419a;
                p11.getClass();
                c6994qI.P(-1763481333);
                c0912a = InterfaceC6988n.a.f86081a;
                c6994qI.P(167751211);
                objA = c6994qI.A();
                if (objA == c0912a) {
                    objA = f.h(new O1.f(p11.f78454a));
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                c6994qI.Y(false);
                c6994q = c6994qI;
                C6455m5.a(iVar5, f0Var4, j10, nC.f78420b, 0.0f, ((O1.f) ((InterfaceC7000t0) objA).getValue()).f14397a, m13, H0.i.c(-97109725, true, new S(hVar), c6994qI), c6994q, (i12 & 14) | 12582912 | (i12 & 112) | ((i12 << 6) & 3670016), 16);
                n12 = nC;
                f0Var3 = f0Var4;
                m12 = m13;
                p10 = p11;
                iVar3 = iVar5;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                iVar3 = iVar2;
                f0Var3 = f0Var2;
                n12 = n11;
                p10 = pB;
                m12 = m11;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: w0.Q
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        h hVar2 = hVar;
                        T.a(iVar3, f0Var3, n12, p10, m12, hVar2, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 24576;
        m11 = m10;
        if ((196608 & i10) == 0) {
            if (c6994qI.C(hVar)) {
                i13 = 131072;
            } else {
                i13 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i12 |= i13;
        }
        if ((74899 & i12) != 74898) {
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
                if ((i11 & 2) != 0) {
                    f0VarB = C6391d4.b(C6898s.f84696c, c6994qI);
                    i12 &= -113;
                } else {
                    f0VarB = f0Var2;
                }
                if ((i11 & 4) != 0) {
                    nC = O.c((C6464o0) c6994qI.y(C6478q0.f79637a));
                    i12 &= -897;
                } else {
                    nC = n11;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    pB = O.b(0.0f, 63);
                }
                if (i18 != 0) {
                    P p14 = pB;
                    iVar5 = iVar4;
                    p11 = p14;
                    f0Var4 = f0VarB;
                    m13 = null;
                } else {
                    P p15 = pB;
                    iVar5 = iVar4;
                    p11 = p15;
                    f0Var4 = f0VarB;
                    m13 = m11;
                }
            } else {
                if (i14 != 0) {
                    iVar4 = i.a.f14365a;
                } else {
                    iVar4 = iVar2;
                }
                if ((i11 & 2) != 0) {
                    f0VarB = C6391d4.b(C6898s.f84696c, c6994qI);
                    i12 &= -113;
                } else {
                    f0VarB = f0Var2;
                }
                if ((i11 & 4) != 0) {
                    nC = O.c((C6464o0) c6994qI.y(C6478q0.f79637a));
                    i12 &= -897;
                } else {
                    nC = n11;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                    pB = O.b(0.0f, 63);
                }
                if (i18 != 0) {
                    P p16 = pB;
                    iVar5 = iVar4;
                    p11 = p16;
                    f0Var4 = f0VarB;
                    m13 = null;
                } else {
                    P p17 = pB;
                    iVar5 = iVar4;
                    p11 = p17;
                    f0Var4 = f0VarB;
                    m13 = m11;
                }
            }
            c6994qI.Z();
            long j11 = nC.f78419a;
            p11.getClass();
            c6994qI.P(-1763481333);
            c0912a = InterfaceC6988n.a.f86081a;
            c6994qI.P(167751211);
            objA = c6994qI.A();
            if (objA == c0912a) {
                objA = f.h(new O1.f(p11.f78454a));
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            c6994qI.Y(false);
            c6994q = c6994qI;
            C6455m5.a(iVar5, f0Var4, j11, nC.f78420b, 0.0f, ((O1.f) ((InterfaceC7000t0) objA).getValue()).f14397a, m13, H0.i.c(-97109725, true, new S(hVar), c6994qI), c6994q, (i12 & 14) | 12582912 | (i12 & 112) | ((i12 << 6) & 3670016), 16);
            n12 = nC;
            f0Var3 = f0Var4;
            m12 = m13;
            p10 = p11;
            iVar3 = iVar5;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            iVar3 = iVar2;
            f0Var3 = f0Var2;
            n12 = n11;
            p10 = pB;
            m12 = m11;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.Q
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    h hVar2 = hVar;
                    T.a(iVar3, f0Var3, n12, p10, m12, hVar2, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }
}
