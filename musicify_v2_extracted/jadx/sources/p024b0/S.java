package p024b0;

import C3.C0984b;
import Ck.e0;
import D1.c;
import D1.f;
import Fj.m;
import I.Q;
import K.H;
import L0.d;
import L0.u;
import M0.C1640b;
import M0.g;
import O.C1760l;
import O0.h;
import O0.i;
import O1.n;
import O4.z;
import Q9.k;
import X8.C2735t;
import android.os.Trace;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Pair;
import kotlin.Unit;
import p042bi.x;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p311p0.A0;
import p311p0.B0;
import p311p0.C5617a0;
import p311p0.Z;
import p312p1.C5675o0;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p507z1.A;
import p507z1.C7015c;
import p507z1.C7017e;
import p507z1.N;
import p507z1.X;
import p507z1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final C7015c c7015c, final i iVar, final X x10, final l lVar, final int i10, final boolean z10, final int i11, final int i12, final Map map, InterfaceC6988n interfaceC6988n, final int i13, final int i14) {
        int i15;
        X x11;
        l lVar2;
        int i16;
        p290o0.i iVar2;
        boolean z11;
        boolean z12;
        int i17 = 0;
        C6994q c6994qI = interfaceC6988n.i(-1343466571);
        if ((i13 & 6) == 0) {
            i15 = (c6994qI.O(c7015c) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        if ((i13 & 48) == 0) {
            i15 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i13 & BR.showDescription) == 0) {
            x11 = x10;
            i15 |= c6994qI.O(x11) ? 256 : 128;
        } else {
            x11 = x10;
        }
        if ((i13 & 3072) == 0) {
            lVar2 = lVar;
            i15 |= c6994qI.C(lVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            lVar2 = lVar;
        }
        if ((i13 & 24576) == 0) {
            i15 |= c6994qI.e(i10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i13) == 0) {
            i15 |= c6994qI.c(z10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i13 & 1572864) == 0) {
            i15 |= c6994qI.e(i11) ? 1048576 : 524288;
        }
        if ((i13 & 12582912) == 0) {
            i15 |= c6994qI.e(i12) ? 8388608 : 4194304;
        }
        if ((i13 & 100663296) == 0) {
            i15 |= c6994qI.C(map) ? 67108864 : 33554432;
        }
        int i18 = i15 | C.ENCODING_PCM_32BIT;
        if ((i14 & 6) == 0) {
            i16 = i14 | ((i14 & 8) == 0 ? c6994qI.O(null) : c6994qI.C(null) ? 4 : 2);
        } else {
            i16 = i14;
        }
        int i19 = 1;
        if (c6994qI.s(i18 & 1, ((i18 & 306783379) == 306783378 && (i16 & 3) == 2) ? false : true)) {
            I0.a(i12, i11);
            Z z13 = (Z) c6994qI.y(C5617a0.f67574a);
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z13 != null) {
                c6994qI.P(1588268245);
                long j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                Object[] objArr = {z13};
                u uVar = new u(new P(z13, i17), new k(3));
                boolean zC = c6994qI.C(z13);
                Object objA = c6994qI.A();
                if (zC || objA == c0912a) {
                    objA = new C2735t(z13, i19);
                    c6994qI.t(objA);
                }
                long jLongValue = ((Number) d.b(objArr, uVar, (a) objA, c6994qI, 0)).longValue();
                boolean zF = c6994qI.f(jLongValue) | c6994qI.O(z13) | c6994qI.f(j10);
                Object objA2 = c6994qI.A();
                if (zF || objA2 == c0912a) {
                    objA2 = new p290o0.i(jLongValue, z13, j10);
                    c6994qI.t(objA2);
                }
                c6994qI.Y(false);
                iVar2 = (p290o0.i) objA2;
            } else {
                c6994qI.P(1588759409);
                c6994qI.Y(false);
                iVar2 = null;
            }
            Pair<List<C7015c.d<A>>, List<C7015c.d<q<String, InterfaceC6988n, Integer, Unit>>>> pair = C3007h.f34519a;
            int length = c7015c.f86347b.length();
            List<C7015c.d<? extends C7015c.a>> list = c7015c.f86346a;
            if (list == null) {
                z11 = true;
                z12 = false;
                break;
            }
            int size = list.size();
            int i20 = 0;
            while (true) {
                if (i20 >= size) {
                    z11 = true;
                    z12 = false;
                    break;
                }
                C7015c.d<? extends C7015c.a> dVar = list.get(i20);
                if ((dVar.f86357a instanceof N) && "androidx.compose.foundation.text.inlineContent".equals(dVar.f86360d) && C7017e.b(0, length, dVar.f86358b, dVar.f86359c)) {
                    z12 = true;
                    z11 = true;
                    break;
                }
                i20++;
            }
            boolean zO = c.o(c7015c);
            f.a aVar = (f.a) c6994qI.y(C5675o0.f67969k);
            if (z12 || zO) {
                boolean z14 = z11;
                p290o0.i iVar3 = iVar2;
                c6994qI.P(1590022070);
                if ((i18 & 14) != 4) {
                    z14 = false;
                }
                Object objA3 = c6994qI.A();
                if (z14 || objA3 == c0912a) {
                    objA3 = C4.f.h(c7015c);
                    c6994qI.t(objA3);
                }
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA3;
                C7015c c7015c2 = (C7015c) interfaceC7000t0.getValue();
                boolean zO2 = c6994qI.O(interfaceC7000t0);
                Object objA4 = c6994qI.A();
                if (zO2 || objA4 == c0912a) {
                    objA4 = new N(interfaceC7000t0, 0);
                    c6994qI.t(objA4);
                }
                int i21 = i18 << 6;
                c(iVar, c7015c2, lVar, z12, map, x10, i10, z10, i11, i12, aVar, iVar3, (l) objA4, c6994qI, ((i18 >> 3) & 910) | ((i18 >> 12) & 57344) | ((i18 << 9) & 458752) | (3670016 & i21) | (29360128 & i21) | (234881024 & i21) | (i21 & 1879048192), ((i18 >> 21) & 896) | ((i16 << 12) & 57344));
                c6994qI = c6994qI;
                c6994qI.Y(false);
            } else {
                c6994qI.P(1589006262);
                V.a(c7015c, x11, aVar, null, c6994qI, (i18 & 14) | 3072 | ((i18 >> 3) & 112));
                boolean z15 = z11;
                i iVarE = e(iVar, c7015c, x10, lVar2, i10, z10, i11, i12, aVar, null, null, iVar2, null, null);
                E0 e10 = E0.f34195a;
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                i iVarC = h.c(iVarE, c6994qI);
                J0 j0T = c6994qI.T();
                InterfaceC5563g.f66765I.getClass();
                E.a aVar2 = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(e10, InterfaceC5563g.a.f66771f, c6994qI);
                H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
                H1.b(c6994qI, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
                H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                c6994qI.Y(z15);
                c6994qI.Y(false);
                c6994qI = c6994qI;
            }
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: b0.O
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i13 | 1);
                    int iM2 = o.m(i14);
                    int i22 = i12;
                    Map map2 = map;
                    S.a(c7015c, iVar, x10, lVar, i10, z10, i11, i22, map2, (InterfaceC6988n) obj, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0120  */
    /* JADX WARN: Code duplicated, block: B:101:0x0122  */
    /* JADX WARN: Code duplicated, block: B:104:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x012d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0130  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:110:0x0137  */
    /* JADX WARN: Code duplicated, block: B:111:0x0139  */
    /* JADX WARN: Code duplicated, block: B:114:0x013e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0140  */
    /* JADX WARN: Code duplicated, block: B:117:0x0143  */
    /* JADX WARN: Code duplicated, block: B:118:0x0145  */
    /* JADX WARN: Code duplicated, block: B:121:0x0156  */
    /* JADX WARN: Code duplicated, block: B:123:0x0189 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x018b  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:130:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:133:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:139:0x022a A[Catch: RejectedExecutionException -> 0x0275, TryCatch #0 {RejectedExecutionException -> 0x0275, blocks: (B:137:0x0224, B:143:0x0231, B:145:0x0243, B:151:0x0250, B:155:0x0270, B:154:0x0263, B:147:0x0249, B:139:0x022a), top: B:174:0x0224 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x022e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0230  */
    /* JADX WARN: Code duplicated, block: B:154:0x0263 A[Catch: RejectedExecutionException -> 0x0275, TryCatch #0 {RejectedExecutionException -> 0x0275, blocks: (B:137:0x0224, B:143:0x0231, B:145:0x0243, B:151:0x0250, B:155:0x0270, B:154:0x0263, B:147:0x0249, B:139:0x022a), top: B:174:0x0224 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x027a  */
    /* JADX WARN: Code duplicated, block: B:160:0x0284 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:165:0x0301  */
    /* JADX WARN: Code duplicated, block: B:166:0x0305  */
    /* JADX WARN: Code duplicated, block: B:168:0x032f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0340  */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x0102  */
    /* JADX WARN: Code duplicated, block: B:93:0x0107  */
    /* JADX WARN: Code duplicated, block: B:95:0x010d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0110  */
    public static final void b(final String str, final i iVar, final X x10, l lVar, int i10, boolean z10, final int i11, int i12, V0.C c10, InterfaceC6988n interfaceC6988n, final int i13, final int i14) {
        int i15;
        l lVar2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        boolean zC;
        int i27;
        boolean z11;
        C6994q c6994q;
        final boolean z12;
        final V0.C c11;
        final int i28;
        final l lVar3;
        final int i29;
        S0 s0A0;
        l lVar4;
        boolean z13;
        boolean z14;
        int i30;
        V0.C c12;
        Z z15;
        p290o0.i iVar2;
        Executor executor;
        boolean z16;
        boolean z17;
        int i31;
        int i32;
        l lVar5;
        i iVarE;
        V0.C c13;
        E.a aVar;
        boolean z18;
        boolean zE;
        Object objA;
        long j10;
        boolean zC2;
        Object objA2;
        long jLongValue;
        boolean zF;
        Object objA3;
        int i33;
        C6994q c6994qI = interfaceC6988n.i(-1040751001);
        if ((i13 & 6) == 0) {
            i15 = (c6994qI.O(str) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        if ((i13 & 48) == 0) {
            i15 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i13 & BR.showDescription) == 0) {
            i15 |= c6994qI.O(x10) ? 256 : 128;
        }
        int i34 = i14 & 8;
        if (i34 == 0) {
            if ((i13 & 3072) == 0) {
                lVar2 = lVar;
                i15 |= c6994qI.C(lVar2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            i16 = i14 & 16;
            if (i16 != 0) {
                if ((i13 & 24576) == 0) {
                    i17 = i10;
                    if (c6994qI.e(i17)) {
                        i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i15 |= i18;
                }
                i19 = i14 & 32;
                if (i19 != 0) {
                    if ((196608 & i13) == 0) {
                        if (c6994qI.c(z10)) {
                            i20 = 131072;
                        } else {
                            i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i15 |= i20;
                    }
                    if ((i13 & 1572864) == 0) {
                        if (c6994qI.e(i11)) {
                            i33 = 1048576;
                        } else {
                            i33 = 524288;
                        }
                        i15 |= i33;
                    }
                    i21 = i14 & 128;
                    if (i21 != 0) {
                        i15 |= 12582912;
                        i22 = i12;
                    } else {
                        i22 = i12;
                        if ((i13 & 12582912) == 0) {
                            if (c6994qI.e(i22)) {
                                i23 = 8388608;
                            } else {
                                i23 = 4194304;
                            }
                            i15 |= i23;
                        }
                    }
                    i24 = i15;
                    i25 = i14 & 256;
                    if (i25 != 0) {
                        if ((i13 & 100663296) == 0) {
                            if (c6994qI.C(c10)) {
                                i26 = 67108864;
                            } else {
                                i26 = 33554432;
                            }
                            i24 |= i26;
                        }
                        if ((i14 & 512) != 0) {
                            i24 |= C.ENCODING_PCM_32BIT;
                        } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                            if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                                zC = c6994qI.O(null);
                            } else {
                                zC = c6994qI.C(null);
                            }
                            if (zC) {
                                i27 = 536870912;
                            } else {
                                i27 = 268435456;
                            }
                            i24 |= i27;
                        }
                        if ((i24 & 306783379) != 306783378) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (c6994qI.s(i24 & 1, z11)) {
                            if (i34 != 0) {
                                lVar4 = null;
                            } else {
                                lVar4 = lVar2;
                            }
                            if (i16 != 0) {
                                i17 = 1;
                            }
                            if (i19 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            z14 = z13;
                            if (i21 != 0) {
                                i30 = 1;
                            } else {
                                i30 = i22;
                            }
                            if (i25 != 0) {
                                c12 = null;
                            } else {
                                c12 = c10;
                            }
                            I0.a(i30, i11);
                            z15 = (Z) c6994qI.y(C5617a0.f67574a);
                            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                            if (z15 != null) {
                                c6994qI.P(356423075);
                                j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                                Object[] objArr = {z15};
                                u uVar = new u(new P(z15, 0), new k(3));
                                zC2 = c6994qI.C(z15);
                                objA2 = c6994qI.A();
                                if (zC2 || objA2 == c0912a) {
                                    objA2 = new C1760l(z15, 3);
                                    c6994qI.t(objA2);
                                }
                                jLongValue = ((Number) d.b(objArr, uVar, (a) objA2, c6994qI, 0)).longValue();
                                zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                                objA3 = c6994qI.A();
                                if (zF || objA3 == c0912a) {
                                    objA3 = new p290o0.i(jLongValue, z15, j10);
                                    c6994qI.t(objA3);
                                }
                                c6994qI.Y(false);
                                iVar2 = (p290o0.i) objA3;
                            } else {
                                c6994qI.P(356914239);
                                c6994qI.Y(false);
                                iVar2 = null;
                            }
                            final f.a aVar2 = (f.a) c6994qI.y(C5675o0.f67969k);
                            int i35 = (i24 & 14) | ((i24 >> 3) & 112);
                            executor = (Executor) c6994qI.y(V.f34415a);
                            if (executor == null && V.b(str.length())) {
                                c6994qI.P(1254274527);
                                final n nVar = (n) c6994qI.y(C5675o0.f67971n);
                                final O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
                                if (((i35 & 112) ^ 48) > 32) {
                                    try {
                                        if (c6994qI.O(x10)) {
                                            z18 = true;
                                        } else if ((i35 & 48) == 32) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                        zE = ((((i35 & 14) ^ 6) <= 4 && c6994qI.O(str)) || (i35 & 6) == 4) | z18 | c6994qI.e(nVar.ordinal()) | c6994qI.O(cVar) | c6994qI.C(aVar2);
                                        objA = c6994qI.A();
                                        if (zE || objA == c0912a) {
                                            Runnable runnable = new Runnable() { // from class: b0.U
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    C1640b c1640bC;
                                                    X x11 = x10;
                                                    n nVar2 = nVar;
                                                    String str2 = str;
                                                    O1.c cVar2 = cVar;
                                                    f.a aVar3 = aVar2;
                                                    Trace.beginSection("BackgroundTextMeasurement");
                                                    try {
                                                        g gVarJ = M0.n.j();
                                                        C1640b c1640b = gVarJ instanceof C1640b ? (C1640b) gVarJ : null;
                                                        if (c1640b == null || (c1640bC = c1640b.C(null, null)) == null) {
                                                            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                                                        }
                                                        try {
                                                            g gVarJ2 = c1640bC.j();
                                                            try {
                                                                X xA = Y.a(x11, nVar2);
                                                                x xVar = x.f36258a;
                                                                new H1.d(str2, xA, xVar, xVar, aVar3, cVar2).b();
                                                                Unit unit = Unit.f62964a;
                                                                g.q(gVarJ2);
                                                                c1640bC.w().a();
                                                                c1640bC.c();
                                                                Trace.endSection();
                                                            } catch (Throwable th2) {
                                                                g.q(gVarJ2);
                                                                throw th2;
                                                            }
                                                        } catch (Throwable th3) {
                                                            try {
                                                                throw th3;
                                                            } catch (Throwable th4) {
                                                                c1640bC.c();
                                                                throw th4;
                                                            }
                                                        }
                                                    } catch (Throwable th5) {
                                                        Trace.endSection();
                                                        throw th5;
                                                    }
                                                }
                                            };
                                            c6994qI.t(runnable);
                                            objA = runnable;
                                        }
                                        executor.execute((Runnable) objA);
                                    } catch (RejectedExecutionException unused) {
                                    }
                                    z16 = false;
                                } else {
                                    if ((i35 & 48) == 32) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    zE = ((((i35 & 14) ^ 6) <= 4 && c6994qI.O(str)) || (i35 & 6) == 4) | z18 | c6994qI.e(nVar.ordinal()) | c6994qI.O(cVar) | c6994qI.C(aVar2);
                                    objA = c6994qI.A();
                                    if (zE) {
                                        Runnable runnable2 = new Runnable() { // from class: b0.U
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                C1640b c1640bC;
                                                X x11 = x10;
                                                n nVar2 = nVar;
                                                String str2 = str;
                                                O1.c cVar2 = cVar;
                                                f.a aVar3 = aVar2;
                                                Trace.beginSection("BackgroundTextMeasurement");
                                                try {
                                                    g gVarJ = M0.n.j();
                                                    C1640b c1640b = gVarJ instanceof C1640b ? (C1640b) gVarJ : null;
                                                    if (c1640b == null || (c1640bC = c1640b.C(null, null)) == null) {
                                                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                                                    }
                                                    try {
                                                        g gVarJ2 = c1640bC.j();
                                                        try {
                                                            X xA = Y.a(x11, nVar2);
                                                            x xVar = x.f36258a;
                                                            new H1.d(str2, xA, xVar, xVar, aVar3, cVar2).b();
                                                            Unit unit = Unit.f62964a;
                                                            g.q(gVarJ2);
                                                            c1640bC.w().a();
                                                            c1640bC.c();
                                                            Trace.endSection();
                                                        } catch (Throwable th2) {
                                                            g.q(gVarJ2);
                                                            throw th2;
                                                        }
                                                    } catch (Throwable th3) {
                                                        try {
                                                            throw th3;
                                                        } catch (Throwable th4) {
                                                            c1640bC.c();
                                                            throw th4;
                                                        }
                                                    }
                                                } catch (Throwable th5) {
                                                    Trace.endSection();
                                                    throw th5;
                                                }
                                            }
                                        };
                                        c6994qI.t(runnable2);
                                        objA = runnable2;
                                    } else {
                                        Runnable runnable3 = new Runnable() { // from class: b0.U
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                C1640b c1640bC;
                                                X x11 = x10;
                                                n nVar2 = nVar;
                                                String str2 = str;
                                                O1.c cVar2 = cVar;
                                                f.a aVar3 = aVar2;
                                                Trace.beginSection("BackgroundTextMeasurement");
                                                try {
                                                    g gVarJ = M0.n.j();
                                                    C1640b c1640b = gVarJ instanceof C1640b ? (C1640b) gVarJ : null;
                                                    if (c1640b == null || (c1640bC = c1640b.C(null, null)) == null) {
                                                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                                                    }
                                                    try {
                                                        g gVarJ2 = c1640bC.j();
                                                        try {
                                                            X xA = Y.a(x11, nVar2);
                                                            x xVar = x.f36258a;
                                                            new H1.d(str2, xA, xVar, xVar, aVar3, cVar2).b();
                                                            Unit unit = Unit.f62964a;
                                                            g.q(gVarJ2);
                                                            c1640bC.w().a();
                                                            c1640bC.c();
                                                            Trace.endSection();
                                                        } catch (Throwable th2) {
                                                            g.q(gVarJ2);
                                                            throw th2;
                                                        }
                                                    } catch (Throwable th3) {
                                                        try {
                                                            throw th3;
                                                        } catch (Throwable th4) {
                                                            c1640bC.c();
                                                            throw th4;
                                                        }
                                                    }
                                                } catch (Throwable th5) {
                                                    Trace.endSection();
                                                    throw th5;
                                                }
                                            }
                                        };
                                        c6994qI.t(runnable3);
                                        objA = runnable3;
                                    }
                                    executor.execute((Runnable) objA);
                                    z16 = false;
                                }
                            } else {
                                z16 = false;
                                c6994qI.P(1250991751);
                            }
                            c6994qI.Y(z16);
                            if (iVar2 == null || lVar4 != null) {
                                z17 = z14;
                                i31 = i17;
                                V0.C c14 = c12;
                                i32 = i30;
                                c6994qI.P(357232113);
                                c6994q = c6994qI;
                                lVar5 = lVar4;
                                iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c14, null);
                                c13 = c14;
                                c6994q.Y(z16);
                            } else {
                                c6994qI.P(357875859);
                                c6994qI.Y(z16);
                                i31 = i17;
                                c13 = c12;
                                i32 = i30;
                                z17 = z14;
                                iVarE = iVar.d1(new p290o0.p(str, x10, aVar2, i31, z17, i11, i32, c13));
                                c6994q = c6994qI;
                                lVar5 = lVar4;
                            }
                            E0 e10 = E0.f34195a;
                            int iHashCode = Long.hashCode(c6994q.f86140T);
                            i iVarC = h.c(iVarE, c6994q);
                            J0 j0T = c6994q.T();
                            InterfaceC5563g.f66765I.getClass();
                            aVar = InterfaceC5563g.a.f66767b;
                            c6994q.G();
                            if (c6994q.f86139S) {
                                c6994q.H(aVar);
                            } else {
                                c6994q.r();
                            }
                            H1.c(e10, InterfaceC5563g.a.f66771f, c6994q);
                            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994q);
                            H1.b(c6994q, InterfaceC5563g.a.f66773h);
                            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994q);
                            H1.a(c6994q, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                            c6994q.Y(true);
                            z12 = z17;
                            c11 = c13;
                            i29 = i31;
                            i28 = i32;
                            lVar3 = lVar5;
                        } else {
                            c6994q = c6994qI;
                            c6994q.I();
                            z12 = z10;
                            c11 = c10;
                            i28 = i22;
                            lVar3 = lVar2;
                            i29 = i17;
                        }
                        s0A0 = c6994q.a0();
                        if (s0A0 != null) {
                            s0A0.f85921d = new p() { // from class: b0.M
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = o.m(i13 | 1);
                                    V0.C c15 = c11;
                                    S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c15, (InterfaceC6988n) obj, iM, i14);
                                    return Unit.f62964a;
                                }
                            };
                        }
                    }
                    i24 |= 100663296;
                    if ((i14 & 512) != 0) {
                        i24 |= C.ENCODING_PCM_32BIT;
                    } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                        if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                            zC = c6994qI.O(null);
                        } else {
                            zC = c6994qI.C(null);
                        }
                        if (zC) {
                            i27 = 536870912;
                        } else {
                            i27 = 268435456;
                        }
                        i24 |= i27;
                    }
                    if ((i24 & 306783379) != 306783378) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (c6994qI.s(i24 & 1, z11)) {
                        if (i34 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i19 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        z14 = z13;
                        if (i21 != 0) {
                            i30 = 1;
                        } else {
                            i30 = i22;
                        }
                        if (i25 != 0) {
                            c12 = null;
                        } else {
                            c12 = c10;
                        }
                        I0.a(i30, i11);
                        z15 = (Z) c6994qI.y(C5617a0.f67574a);
                        InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
                        if (z15 != null) {
                            c6994qI.P(356423075);
                            j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                            Object[] objArr2 = {z15};
                            u uVar2 = new u(new P(z15, 0), new k(3));
                            zC2 = c6994qI.C(z15);
                            objA2 = c6994qI.A();
                            if (zC2) {
                                objA2 = new C1760l(z15, 3);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new C1760l(z15, 3);
                                c6994qI.t(objA2);
                            }
                            jLongValue = ((Number) d.b(objArr2, uVar2, (a) objA2, c6994qI, 0)).longValue();
                            zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                            objA3 = c6994qI.A();
                            if (zF) {
                                objA3 = new p290o0.i(jLongValue, z15, j10);
                                c6994qI.t(objA3);
                            } else {
                                objA3 = new p290o0.i(jLongValue, z15, j10);
                                c6994qI.t(objA3);
                            }
                            c6994qI.Y(false);
                            iVar2 = (p290o0.i) objA3;
                        } else {
                            c6994qI.P(356914239);
                            c6994qI.Y(false);
                            iVar2 = null;
                        }
                        final f.a aVar3 = (f.a) c6994qI.y(C5675o0.f67969k);
                        int i36 = (i24 & 14) | ((i24 >> 3) & 112);
                        executor = (Executor) c6994qI.y(V.f34415a);
                        if (executor == null) {
                            z16 = false;
                            c6994qI.P(1250991751);
                        } else {
                            z16 = false;
                            c6994qI.P(1250991751);
                        }
                        c6994qI.Y(z16);
                        if (iVar2 == null) {
                            z17 = z14;
                            i31 = i17;
                            V0.C c15 = c12;
                            i32 = i30;
                            c6994qI.P(357232113);
                            c6994q = c6994qI;
                            lVar5 = lVar4;
                            iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c15, null);
                            c13 = c15;
                            c6994q.Y(z16);
                        } else {
                            z17 = z14;
                            i31 = i17;
                            V0.C c16 = c12;
                            i32 = i30;
                            c6994qI.P(357232113);
                            c6994q = c6994qI;
                            lVar5 = lVar4;
                            iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c16, null);
                            c13 = c16;
                            c6994q.Y(z16);
                        }
                        E0 e11 = E0.f34195a;
                        int iHashCode2 = Long.hashCode(c6994q.f86140T);
                        i iVarC2 = h.c(iVarE, c6994q);
                        J0 j0T2 = c6994q.T();
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994q.G();
                        if (c6994q.f86139S) {
                            c6994q.H(aVar);
                        } else {
                            c6994q.r();
                        }
                        H1.c(e11, InterfaceC5563g.a.f66771f, c6994q);
                        H1.c(j0T2, InterfaceC5563g.a.f66770e, c6994q);
                        H1.b(c6994q, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC2, InterfaceC5563g.a.f66769d, c6994q);
                        H1.a(c6994q, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                        c6994q.Y(true);
                        z12 = z17;
                        c11 = c13;
                        i29 = i31;
                        i28 = i32;
                        lVar3 = lVar5;
                    } else {
                        c6994q = c6994qI;
                        c6994q.I();
                        z12 = z10;
                        c11 = c10;
                        i28 = i22;
                        lVar3 = lVar2;
                        i29 = i17;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: b0.M
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                V0.C c17 = c11;
                                S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c17, (InterfaceC6988n) obj, iM, i14);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i15 |= 196608;
                if ((i13 & 1572864) == 0) {
                    if (c6994qI.e(i11)) {
                        i33 = 1048576;
                    } else {
                        i33 = 524288;
                    }
                    i15 |= i33;
                }
                i21 = i14 & 128;
                if (i21 != 0) {
                    i15 |= 12582912;
                    i22 = i12;
                } else {
                    i22 = i12;
                    if ((i13 & 12582912) == 0) {
                        if (c6994qI.e(i22)) {
                            i23 = 8388608;
                        } else {
                            i23 = 4194304;
                        }
                        i15 |= i23;
                    }
                }
                i24 = i15;
                i25 = i14 & 256;
                if (i25 != 0) {
                    if ((i13 & 100663296) == 0) {
                        if (c6994qI.C(c10)) {
                            i26 = 67108864;
                        } else {
                            i26 = 33554432;
                        }
                        i24 |= i26;
                    }
                    if ((i14 & 512) != 0) {
                        i24 |= C.ENCODING_PCM_32BIT;
                    } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                        if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                            zC = c6994qI.O(null);
                        } else {
                            zC = c6994qI.C(null);
                        }
                        if (zC) {
                            i27 = 536870912;
                        } else {
                            i27 = 268435456;
                        }
                        i24 |= i27;
                    }
                    if ((i24 & 306783379) != 306783378) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (c6994qI.s(i24 & 1, z11)) {
                        if (i34 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i19 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        z14 = z13;
                        if (i21 != 0) {
                            i30 = 1;
                        } else {
                            i30 = i22;
                        }
                        if (i25 != 0) {
                            c12 = null;
                        } else {
                            c12 = c10;
                        }
                        I0.a(i30, i11);
                        z15 = (Z) c6994qI.y(C5617a0.f67574a);
                        InterfaceC6988n.a.C0912a c0912a3 = InterfaceC6988n.a.f86081a;
                        if (z15 != null) {
                            c6994qI.P(356423075);
                            j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                            Object[] objArr3 = {z15};
                            u uVar3 = new u(new P(z15, 0), new k(3));
                            zC2 = c6994qI.C(z15);
                            objA2 = c6994qI.A();
                            if (zC2) {
                                objA2 = new C1760l(z15, 3);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new C1760l(z15, 3);
                                c6994qI.t(objA2);
                            }
                            jLongValue = ((Number) d.b(objArr3, uVar3, (a) objA2, c6994qI, 0)).longValue();
                            zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                            objA3 = c6994qI.A();
                            if (zF) {
                                objA3 = new p290o0.i(jLongValue, z15, j10);
                                c6994qI.t(objA3);
                            } else {
                                objA3 = new p290o0.i(jLongValue, z15, j10);
                                c6994qI.t(objA3);
                            }
                            c6994qI.Y(false);
                            iVar2 = (p290o0.i) objA3;
                        } else {
                            c6994qI.P(356914239);
                            c6994qI.Y(false);
                            iVar2 = null;
                        }
                        final f.a aVar4 = (f.a) c6994qI.y(C5675o0.f67969k);
                        int i37 = (i24 & 14) | ((i24 >> 3) & 112);
                        executor = (Executor) c6994qI.y(V.f34415a);
                        if (executor == null) {
                            z16 = false;
                            c6994qI.P(1250991751);
                        } else {
                            z16 = false;
                            c6994qI.P(1250991751);
                        }
                        c6994qI.Y(z16);
                        if (iVar2 == null) {
                            z17 = z14;
                            i31 = i17;
                            V0.C c17 = c12;
                            i32 = i30;
                            c6994qI.P(357232113);
                            c6994q = c6994qI;
                            lVar5 = lVar4;
                            iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c17, null);
                            c13 = c17;
                            c6994q.Y(z16);
                        } else {
                            z17 = z14;
                            i31 = i17;
                            V0.C c18 = c12;
                            i32 = i30;
                            c6994qI.P(357232113);
                            c6994q = c6994qI;
                            lVar5 = lVar4;
                            iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c18, null);
                            c13 = c18;
                            c6994q.Y(z16);
                        }
                        E0 e12 = E0.f34195a;
                        int iHashCode3 = Long.hashCode(c6994q.f86140T);
                        i iVarC3 = h.c(iVarE, c6994q);
                        J0 j0T3 = c6994q.T();
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994q.G();
                        if (c6994q.f86139S) {
                            c6994q.H(aVar);
                        } else {
                            c6994q.r();
                        }
                        H1.c(e12, InterfaceC5563g.a.f66771f, c6994q);
                        H1.c(j0T3, InterfaceC5563g.a.f66770e, c6994q);
                        H1.b(c6994q, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC3, InterfaceC5563g.a.f66769d, c6994q);
                        H1.a(c6994q, Integer.valueOf(iHashCode3), InterfaceC5563g.a.f66772g);
                        c6994q.Y(true);
                        z12 = z17;
                        c11 = c13;
                        i29 = i31;
                        i28 = i32;
                        lVar3 = lVar5;
                    } else {
                        c6994q = c6994qI;
                        c6994q.I();
                        z12 = z10;
                        c11 = c10;
                        i28 = i22;
                        lVar3 = lVar2;
                        i29 = i17;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: b0.M
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                V0.C c19 = c11;
                                S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c19, (InterfaceC6988n) obj, iM, i14);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i24 |= 100663296;
                if ((i14 & 512) != 0) {
                    i24 |= C.ENCODING_PCM_32BIT;
                } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                    if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                        zC = c6994qI.O(null);
                    } else {
                        zC = c6994qI.C(null);
                    }
                    if (zC) {
                        i27 = 536870912;
                    } else {
                        i27 = 268435456;
                    }
                    i24 |= i27;
                }
                if ((i24 & 306783379) != 306783378) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c6994qI.s(i24 & 1, z11)) {
                    if (i34 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i19 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    z14 = z13;
                    if (i21 != 0) {
                        i30 = 1;
                    } else {
                        i30 = i22;
                    }
                    if (i25 != 0) {
                        c12 = null;
                    } else {
                        c12 = c10;
                    }
                    I0.a(i30, i11);
                    z15 = (Z) c6994qI.y(C5617a0.f67574a);
                    InterfaceC6988n.a.C0912a c0912a4 = InterfaceC6988n.a.f86081a;
                    if (z15 != null) {
                        c6994qI.P(356423075);
                        j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                        Object[] objArr4 = {z15};
                        u uVar4 = new u(new P(z15, 0), new k(3));
                        zC2 = c6994qI.C(z15);
                        objA2 = c6994qI.A();
                        if (zC2) {
                            objA2 = new C1760l(z15, 3);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1760l(z15, 3);
                            c6994qI.t(objA2);
                        }
                        jLongValue = ((Number) d.b(objArr4, uVar4, (a) objA2, c6994qI, 0)).longValue();
                        zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                        objA3 = c6994qI.A();
                        if (zF) {
                            objA3 = new p290o0.i(jLongValue, z15, j10);
                            c6994qI.t(objA3);
                        } else {
                            objA3 = new p290o0.i(jLongValue, z15, j10);
                            c6994qI.t(objA3);
                        }
                        c6994qI.Y(false);
                        iVar2 = (p290o0.i) objA3;
                    } else {
                        c6994qI.P(356914239);
                        c6994qI.Y(false);
                        iVar2 = null;
                    }
                    final f.a aVar5 = (f.a) c6994qI.y(C5675o0.f67969k);
                    int i38 = (i24 & 14) | ((i24 >> 3) & 112);
                    executor = (Executor) c6994qI.y(V.f34415a);
                    if (executor == null) {
                        z16 = false;
                        c6994qI.P(1250991751);
                    } else {
                        z16 = false;
                        c6994qI.P(1250991751);
                    }
                    c6994qI.Y(z16);
                    if (iVar2 == null) {
                        z17 = z14;
                        i31 = i17;
                        V0.C c19 = c12;
                        i32 = i30;
                        c6994qI.P(357232113);
                        c6994q = c6994qI;
                        lVar5 = lVar4;
                        iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c19, null);
                        c13 = c19;
                        c6994q.Y(z16);
                    } else {
                        z17 = z14;
                        i31 = i17;
                        V0.C c110 = c12;
                        i32 = i30;
                        c6994qI.P(357232113);
                        c6994q = c6994qI;
                        lVar5 = lVar4;
                        iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c110, null);
                        c13 = c110;
                        c6994q.Y(z16);
                    }
                    E0 e13 = E0.f34195a;
                    int iHashCode4 = Long.hashCode(c6994q.f86140T);
                    i iVarC4 = h.c(iVarE, c6994q);
                    J0 j0T4 = c6994q.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994q.G();
                    if (c6994q.f86139S) {
                        c6994q.H(aVar);
                    } else {
                        c6994q.r();
                    }
                    H1.c(e13, InterfaceC5563g.a.f66771f, c6994q);
                    H1.c(j0T4, InterfaceC5563g.a.f66770e, c6994q);
                    H1.b(c6994q, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC4, InterfaceC5563g.a.f66769d, c6994q);
                    H1.a(c6994q, Integer.valueOf(iHashCode4), InterfaceC5563g.a.f66772g);
                    c6994q.Y(true);
                    z12 = z17;
                    c11 = c13;
                    i29 = i31;
                    i28 = i32;
                    lVar3 = lVar5;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    z12 = z10;
                    c11 = c10;
                    i28 = i22;
                    lVar3 = lVar2;
                    i29 = i17;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: b0.M
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            V0.C c111 = c11;
                            S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c111, (InterfaceC6988n) obj, iM, i14);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i15 |= 24576;
            i17 = i10;
            i19 = i14 & 32;
            if (i19 != 0) {
                if ((196608 & i13) == 0) {
                    if (c6994qI.c(z10)) {
                        i20 = 131072;
                    } else {
                        i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i15 |= i20;
                }
                if ((i13 & 1572864) == 0) {
                    if (c6994qI.e(i11)) {
                        i33 = 1048576;
                    } else {
                        i33 = 524288;
                    }
                    i15 |= i33;
                }
                i21 = i14 & 128;
                if (i21 != 0) {
                    i15 |= 12582912;
                    i22 = i12;
                } else {
                    i22 = i12;
                    if ((i13 & 12582912) == 0) {
                        if (c6994qI.e(i22)) {
                            i23 = 8388608;
                        } else {
                            i23 = 4194304;
                        }
                        i15 |= i23;
                    }
                }
                i24 = i15;
                i25 = i14 & 256;
                if (i25 != 0) {
                    if ((i13 & 100663296) == 0) {
                        if (c6994qI.C(c10)) {
                            i26 = 67108864;
                        } else {
                            i26 = 33554432;
                        }
                        i24 |= i26;
                    }
                    if ((i14 & 512) != 0) {
                        i24 |= C.ENCODING_PCM_32BIT;
                    } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                        if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                            zC = c6994qI.O(null);
                        } else {
                            zC = c6994qI.C(null);
                        }
                        if (zC) {
                            i27 = 536870912;
                        } else {
                            i27 = 268435456;
                        }
                        i24 |= i27;
                    }
                    if ((i24 & 306783379) != 306783378) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (c6994qI.s(i24 & 1, z11)) {
                        if (i34 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i19 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        z14 = z13;
                        if (i21 != 0) {
                            i30 = 1;
                        } else {
                            i30 = i22;
                        }
                        if (i25 != 0) {
                            c12 = null;
                        } else {
                            c12 = c10;
                        }
                        I0.a(i30, i11);
                        z15 = (Z) c6994qI.y(C5617a0.f67574a);
                        InterfaceC6988n.a.C0912a c0912a5 = InterfaceC6988n.a.f86081a;
                        if (z15 != null) {
                            c6994qI.P(356423075);
                            j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                            Object[] objArr5 = {z15};
                            u uVar5 = new u(new P(z15, 0), new k(3));
                            zC2 = c6994qI.C(z15);
                            objA2 = c6994qI.A();
                            if (zC2) {
                                objA2 = new C1760l(z15, 3);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new C1760l(z15, 3);
                                c6994qI.t(objA2);
                            }
                            jLongValue = ((Number) d.b(objArr5, uVar5, (a) objA2, c6994qI, 0)).longValue();
                            zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                            objA3 = c6994qI.A();
                            if (zF) {
                                objA3 = new p290o0.i(jLongValue, z15, j10);
                                c6994qI.t(objA3);
                            } else {
                                objA3 = new p290o0.i(jLongValue, z15, j10);
                                c6994qI.t(objA3);
                            }
                            c6994qI.Y(false);
                            iVar2 = (p290o0.i) objA3;
                        } else {
                            c6994qI.P(356914239);
                            c6994qI.Y(false);
                            iVar2 = null;
                        }
                        final f.a aVar6 = (f.a) c6994qI.y(C5675o0.f67969k);
                        int i39 = (i24 & 14) | ((i24 >> 3) & 112);
                        executor = (Executor) c6994qI.y(V.f34415a);
                        if (executor == null) {
                            z16 = false;
                            c6994qI.P(1250991751);
                        } else {
                            z16 = false;
                            c6994qI.P(1250991751);
                        }
                        c6994qI.Y(z16);
                        if (iVar2 == null) {
                            z17 = z14;
                            i31 = i17;
                            V0.C c111 = c12;
                            i32 = i30;
                            c6994qI.P(357232113);
                            c6994q = c6994qI;
                            lVar5 = lVar4;
                            iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c111, null);
                            c13 = c111;
                            c6994q.Y(z16);
                        } else {
                            z17 = z14;
                            i31 = i17;
                            V0.C c112 = c12;
                            i32 = i30;
                            c6994qI.P(357232113);
                            c6994q = c6994qI;
                            lVar5 = lVar4;
                            iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c112, null);
                            c13 = c112;
                            c6994q.Y(z16);
                        }
                        E0 e14 = E0.f34195a;
                        int iHashCode5 = Long.hashCode(c6994q.f86140T);
                        i iVarC5 = h.c(iVarE, c6994q);
                        J0 j0T5 = c6994q.T();
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994q.G();
                        if (c6994q.f86139S) {
                            c6994q.H(aVar);
                        } else {
                            c6994q.r();
                        }
                        H1.c(e14, InterfaceC5563g.a.f66771f, c6994q);
                        H1.c(j0T5, InterfaceC5563g.a.f66770e, c6994q);
                        H1.b(c6994q, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC5, InterfaceC5563g.a.f66769d, c6994q);
                        H1.a(c6994q, Integer.valueOf(iHashCode5), InterfaceC5563g.a.f66772g);
                        c6994q.Y(true);
                        z12 = z17;
                        c11 = c13;
                        i29 = i31;
                        i28 = i32;
                        lVar3 = lVar5;
                    } else {
                        c6994q = c6994qI;
                        c6994q.I();
                        z12 = z10;
                        c11 = c10;
                        i28 = i22;
                        lVar3 = lVar2;
                        i29 = i17;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: b0.M
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                V0.C c113 = c11;
                                S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c113, (InterfaceC6988n) obj, iM, i14);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i24 |= 100663296;
                if ((i14 & 512) != 0) {
                    i24 |= C.ENCODING_PCM_32BIT;
                } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                    if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                        zC = c6994qI.O(null);
                    } else {
                        zC = c6994qI.C(null);
                    }
                    if (zC) {
                        i27 = 536870912;
                    } else {
                        i27 = 268435456;
                    }
                    i24 |= i27;
                }
                if ((i24 & 306783379) != 306783378) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c6994qI.s(i24 & 1, z11)) {
                    if (i34 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i19 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    z14 = z13;
                    if (i21 != 0) {
                        i30 = 1;
                    } else {
                        i30 = i22;
                    }
                    if (i25 != 0) {
                        c12 = null;
                    } else {
                        c12 = c10;
                    }
                    I0.a(i30, i11);
                    z15 = (Z) c6994qI.y(C5617a0.f67574a);
                    InterfaceC6988n.a.C0912a c0912a6 = InterfaceC6988n.a.f86081a;
                    if (z15 != null) {
                        c6994qI.P(356423075);
                        j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                        Object[] objArr6 = {z15};
                        u uVar6 = new u(new P(z15, 0), new k(3));
                        zC2 = c6994qI.C(z15);
                        objA2 = c6994qI.A();
                        if (zC2) {
                            objA2 = new C1760l(z15, 3);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1760l(z15, 3);
                            c6994qI.t(objA2);
                        }
                        jLongValue = ((Number) d.b(objArr6, uVar6, (a) objA2, c6994qI, 0)).longValue();
                        zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                        objA3 = c6994qI.A();
                        if (zF) {
                            objA3 = new p290o0.i(jLongValue, z15, j10);
                            c6994qI.t(objA3);
                        } else {
                            objA3 = new p290o0.i(jLongValue, z15, j10);
                            c6994qI.t(objA3);
                        }
                        c6994qI.Y(false);
                        iVar2 = (p290o0.i) objA3;
                    } else {
                        c6994qI.P(356914239);
                        c6994qI.Y(false);
                        iVar2 = null;
                    }
                    final f.a aVar7 = (f.a) c6994qI.y(C5675o0.f67969k);
                    int i310 = (i24 & 14) | ((i24 >> 3) & 112);
                    executor = (Executor) c6994qI.y(V.f34415a);
                    if (executor == null) {
                        z16 = false;
                        c6994qI.P(1250991751);
                    } else {
                        z16 = false;
                        c6994qI.P(1250991751);
                    }
                    c6994qI.Y(z16);
                    if (iVar2 == null) {
                        z17 = z14;
                        i31 = i17;
                        V0.C c113 = c12;
                        i32 = i30;
                        c6994qI.P(357232113);
                        c6994q = c6994qI;
                        lVar5 = lVar4;
                        iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c113, null);
                        c13 = c113;
                        c6994q.Y(z16);
                    } else {
                        z17 = z14;
                        i31 = i17;
                        V0.C c114 = c12;
                        i32 = i30;
                        c6994qI.P(357232113);
                        c6994q = c6994qI;
                        lVar5 = lVar4;
                        iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c114, null);
                        c13 = c114;
                        c6994q.Y(z16);
                    }
                    E0 e15 = E0.f34195a;
                    int iHashCode6 = Long.hashCode(c6994q.f86140T);
                    i iVarC6 = h.c(iVarE, c6994q);
                    J0 j0T6 = c6994q.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994q.G();
                    if (c6994q.f86139S) {
                        c6994q.H(aVar);
                    } else {
                        c6994q.r();
                    }
                    H1.c(e15, InterfaceC5563g.a.f66771f, c6994q);
                    H1.c(j0T6, InterfaceC5563g.a.f66770e, c6994q);
                    H1.b(c6994q, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC6, InterfaceC5563g.a.f66769d, c6994q);
                    H1.a(c6994q, Integer.valueOf(iHashCode6), InterfaceC5563g.a.f66772g);
                    c6994q.Y(true);
                    z12 = z17;
                    c11 = c13;
                    i29 = i31;
                    i28 = i32;
                    lVar3 = lVar5;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    z12 = z10;
                    c11 = c10;
                    i28 = i22;
                    lVar3 = lVar2;
                    i29 = i17;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: b0.M
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            V0.C c115 = c11;
                            S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c115, (InterfaceC6988n) obj, iM, i14);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i15 |= 196608;
            if ((i13 & 1572864) == 0) {
                if (c6994qI.e(i11)) {
                    i33 = 1048576;
                } else {
                    i33 = 524288;
                }
                i15 |= i33;
            }
            i21 = i14 & 128;
            if (i21 != 0) {
                i15 |= 12582912;
                i22 = i12;
            } else {
                i22 = i12;
                if ((i13 & 12582912) == 0) {
                    if (c6994qI.e(i22)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i15 |= i23;
                }
            }
            i24 = i15;
            i25 = i14 & 256;
            if (i25 != 0) {
                if ((i13 & 100663296) == 0) {
                    if (c6994qI.C(c10)) {
                        i26 = 67108864;
                    } else {
                        i26 = 33554432;
                    }
                    i24 |= i26;
                }
                if ((i14 & 512) != 0) {
                    i24 |= C.ENCODING_PCM_32BIT;
                } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                    if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                        zC = c6994qI.O(null);
                    } else {
                        zC = c6994qI.C(null);
                    }
                    if (zC) {
                        i27 = 536870912;
                    } else {
                        i27 = 268435456;
                    }
                    i24 |= i27;
                }
                if ((i24 & 306783379) != 306783378) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c6994qI.s(i24 & 1, z11)) {
                    if (i34 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i19 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    z14 = z13;
                    if (i21 != 0) {
                        i30 = 1;
                    } else {
                        i30 = i22;
                    }
                    if (i25 != 0) {
                        c12 = null;
                    } else {
                        c12 = c10;
                    }
                    I0.a(i30, i11);
                    z15 = (Z) c6994qI.y(C5617a0.f67574a);
                    InterfaceC6988n.a.C0912a c0912a7 = InterfaceC6988n.a.f86081a;
                    if (z15 != null) {
                        c6994qI.P(356423075);
                        j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                        Object[] objArr7 = {z15};
                        u uVar7 = new u(new P(z15, 0), new k(3));
                        zC2 = c6994qI.C(z15);
                        objA2 = c6994qI.A();
                        if (zC2) {
                            objA2 = new C1760l(z15, 3);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1760l(z15, 3);
                            c6994qI.t(objA2);
                        }
                        jLongValue = ((Number) d.b(objArr7, uVar7, (a) objA2, c6994qI, 0)).longValue();
                        zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                        objA3 = c6994qI.A();
                        if (zF) {
                            objA3 = new p290o0.i(jLongValue, z15, j10);
                            c6994qI.t(objA3);
                        } else {
                            objA3 = new p290o0.i(jLongValue, z15, j10);
                            c6994qI.t(objA3);
                        }
                        c6994qI.Y(false);
                        iVar2 = (p290o0.i) objA3;
                    } else {
                        c6994qI.P(356914239);
                        c6994qI.Y(false);
                        iVar2 = null;
                    }
                    final f.a aVar8 = (f.a) c6994qI.y(C5675o0.f67969k);
                    int i311 = (i24 & 14) | ((i24 >> 3) & 112);
                    executor = (Executor) c6994qI.y(V.f34415a);
                    if (executor == null) {
                        z16 = false;
                        c6994qI.P(1250991751);
                    } else {
                        z16 = false;
                        c6994qI.P(1250991751);
                    }
                    c6994qI.Y(z16);
                    if (iVar2 == null) {
                        z17 = z14;
                        i31 = i17;
                        V0.C c115 = c12;
                        i32 = i30;
                        c6994qI.P(357232113);
                        c6994q = c6994qI;
                        lVar5 = lVar4;
                        iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c115, null);
                        c13 = c115;
                        c6994q.Y(z16);
                    } else {
                        z17 = z14;
                        i31 = i17;
                        V0.C c116 = c12;
                        i32 = i30;
                        c6994qI.P(357232113);
                        c6994q = c6994qI;
                        lVar5 = lVar4;
                        iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c116, null);
                        c13 = c116;
                        c6994q.Y(z16);
                    }
                    E0 e16 = E0.f34195a;
                    int iHashCode7 = Long.hashCode(c6994q.f86140T);
                    i iVarC7 = h.c(iVarE, c6994q);
                    J0 j0T7 = c6994q.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994q.G();
                    if (c6994q.f86139S) {
                        c6994q.H(aVar);
                    } else {
                        c6994q.r();
                    }
                    H1.c(e16, InterfaceC5563g.a.f66771f, c6994q);
                    H1.c(j0T7, InterfaceC5563g.a.f66770e, c6994q);
                    H1.b(c6994q, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC7, InterfaceC5563g.a.f66769d, c6994q);
                    H1.a(c6994q, Integer.valueOf(iHashCode7), InterfaceC5563g.a.f66772g);
                    c6994q.Y(true);
                    z12 = z17;
                    c11 = c13;
                    i29 = i31;
                    i28 = i32;
                    lVar3 = lVar5;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    z12 = z10;
                    c11 = c10;
                    i28 = i22;
                    lVar3 = lVar2;
                    i29 = i17;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: b0.M
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            V0.C c117 = c11;
                            S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c117, (InterfaceC6988n) obj, iM, i14);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i24 |= 100663296;
            if ((i14 & 512) != 0) {
                i24 |= C.ENCODING_PCM_32BIT;
            } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                    zC = c6994qI.O(null);
                } else {
                    zC = c6994qI.C(null);
                }
                if (zC) {
                    i27 = 536870912;
                } else {
                    i27 = 268435456;
                }
                i24 |= i27;
            }
            if ((i24 & 306783379) != 306783378) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c6994qI.s(i24 & 1, z11)) {
                if (i34 != 0) {
                    lVar4 = null;
                } else {
                    lVar4 = lVar2;
                }
                if (i16 != 0) {
                    i17 = 1;
                }
                if (i19 != 0) {
                    z13 = true;
                } else {
                    z13 = z10;
                }
                z14 = z13;
                if (i21 != 0) {
                    i30 = 1;
                } else {
                    i30 = i22;
                }
                if (i25 != 0) {
                    c12 = null;
                } else {
                    c12 = c10;
                }
                I0.a(i30, i11);
                z15 = (Z) c6994qI.y(C5617a0.f67574a);
                InterfaceC6988n.a.C0912a c0912a8 = InterfaceC6988n.a.f86081a;
                if (z15 != null) {
                    c6994qI.P(356423075);
                    j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                    Object[] objArr8 = {z15};
                    u uVar8 = new u(new P(z15, 0), new k(3));
                    zC2 = c6994qI.C(z15);
                    objA2 = c6994qI.A();
                    if (zC2) {
                        objA2 = new C1760l(z15, 3);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new C1760l(z15, 3);
                        c6994qI.t(objA2);
                    }
                    jLongValue = ((Number) d.b(objArr8, uVar8, (a) objA2, c6994qI, 0)).longValue();
                    zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                    objA3 = c6994qI.A();
                    if (zF) {
                        objA3 = new p290o0.i(jLongValue, z15, j10);
                        c6994qI.t(objA3);
                    } else {
                        objA3 = new p290o0.i(jLongValue, z15, j10);
                        c6994qI.t(objA3);
                    }
                    c6994qI.Y(false);
                    iVar2 = (p290o0.i) objA3;
                } else {
                    c6994qI.P(356914239);
                    c6994qI.Y(false);
                    iVar2 = null;
                }
                final f.a aVar9 = (f.a) c6994qI.y(C5675o0.f67969k);
                int i312 = (i24 & 14) | ((i24 >> 3) & 112);
                executor = (Executor) c6994qI.y(V.f34415a);
                if (executor == null) {
                    z16 = false;
                    c6994qI.P(1250991751);
                } else {
                    z16 = false;
                    c6994qI.P(1250991751);
                }
                c6994qI.Y(z16);
                if (iVar2 == null) {
                    z17 = z14;
                    i31 = i17;
                    V0.C c117 = c12;
                    i32 = i30;
                    c6994qI.P(357232113);
                    c6994q = c6994qI;
                    lVar5 = lVar4;
                    iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c117, null);
                    c13 = c117;
                    c6994q.Y(z16);
                } else {
                    z17 = z14;
                    i31 = i17;
                    V0.C c118 = c12;
                    i32 = i30;
                    c6994qI.P(357232113);
                    c6994q = c6994qI;
                    lVar5 = lVar4;
                    iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c118, null);
                    c13 = c118;
                    c6994q.Y(z16);
                }
                E0 e17 = E0.f34195a;
                int iHashCode8 = Long.hashCode(c6994q.f86140T);
                i iVarC8 = h.c(iVarE, c6994q);
                J0 j0T8 = c6994q.T();
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar);
                } else {
                    c6994q.r();
                }
                H1.c(e17, InterfaceC5563g.a.f66771f, c6994q);
                H1.c(j0T8, InterfaceC5563g.a.f66770e, c6994q);
                H1.b(c6994q, InterfaceC5563g.a.f66773h);
                H1.c(iVarC8, InterfaceC5563g.a.f66769d, c6994q);
                H1.a(c6994q, Integer.valueOf(iHashCode8), InterfaceC5563g.a.f66772g);
                c6994q.Y(true);
                z12 = z17;
                c11 = c13;
                i29 = i31;
                i28 = i32;
                lVar3 = lVar5;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                z12 = z10;
                c11 = c10;
                i28 = i22;
                lVar3 = lVar2;
                i29 = i17;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: b0.M
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i13 | 1);
                        V0.C c119 = c11;
                        S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c119, (InterfaceC6988n) obj, iM, i14);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i15 |= 3072;
        lVar2 = lVar;
        i16 = i14 & 16;
        if (i16 != 0) {
            if ((i13 & 24576) == 0) {
                i17 = i10;
                if (c6994qI.e(i17)) {
                    i18 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i15 |= i18;
            }
            i19 = i14 & 32;
            if (i19 != 0) {
                if ((196608 & i13) == 0) {
                    if (c6994qI.c(z10)) {
                        i20 = 131072;
                    } else {
                        i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i15 |= i20;
                }
                if ((i13 & 1572864) == 0) {
                    if (c6994qI.e(i11)) {
                        i33 = 1048576;
                    } else {
                        i33 = 524288;
                    }
                    i15 |= i33;
                }
                i21 = i14 & 128;
                if (i21 != 0) {
                    i15 |= 12582912;
                    i22 = i12;
                } else {
                    i22 = i12;
                    if ((i13 & 12582912) == 0) {
                        if (c6994qI.e(i22)) {
                            i23 = 8388608;
                        } else {
                            i23 = 4194304;
                        }
                        i15 |= i23;
                    }
                }
                i24 = i15;
                i25 = i14 & 256;
                if (i25 != 0) {
                    if ((i13 & 100663296) == 0) {
                        if (c6994qI.C(c10)) {
                            i26 = 67108864;
                        } else {
                            i26 = 33554432;
                        }
                        i24 |= i26;
                    }
                    if ((i14 & 512) != 0) {
                        i24 |= C.ENCODING_PCM_32BIT;
                    } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                        if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                            zC = c6994qI.O(null);
                        } else {
                            zC = c6994qI.C(null);
                        }
                        if (zC) {
                            i27 = 536870912;
                        } else {
                            i27 = 268435456;
                        }
                        i24 |= i27;
                    }
                    if ((i24 & 306783379) != 306783378) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (c6994qI.s(i24 & 1, z11)) {
                        if (i34 != 0) {
                            lVar4 = null;
                        } else {
                            lVar4 = lVar2;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i19 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        z14 = z13;
                        if (i21 != 0) {
                            i30 = 1;
                        } else {
                            i30 = i22;
                        }
                        if (i25 != 0) {
                            c12 = null;
                        } else {
                            c12 = c10;
                        }
                        I0.a(i30, i11);
                        z15 = (Z) c6994qI.y(C5617a0.f67574a);
                        InterfaceC6988n.a.C0912a c0912a9 = InterfaceC6988n.a.f86081a;
                        if (z15 != null) {
                            c6994qI.P(356423075);
                            j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                            Object[] objArr9 = {z15};
                            u uVar9 = new u(new P(z15, 0), new k(3));
                            zC2 = c6994qI.C(z15);
                            objA2 = c6994qI.A();
                            if (zC2) {
                                objA2 = new C1760l(z15, 3);
                                c6994qI.t(objA2);
                            } else {
                                objA2 = new C1760l(z15, 3);
                                c6994qI.t(objA2);
                            }
                            jLongValue = ((Number) d.b(objArr9, uVar9, (a) objA2, c6994qI, 0)).longValue();
                            zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                            objA3 = c6994qI.A();
                            if (zF) {
                                objA3 = new p290o0.i(jLongValue, z15, j10);
                                c6994qI.t(objA3);
                            } else {
                                objA3 = new p290o0.i(jLongValue, z15, j10);
                                c6994qI.t(objA3);
                            }
                            c6994qI.Y(false);
                            iVar2 = (p290o0.i) objA3;
                        } else {
                            c6994qI.P(356914239);
                            c6994qI.Y(false);
                            iVar2 = null;
                        }
                        final f.a aVar10 = (f.a) c6994qI.y(C5675o0.f67969k);
                        int i313 = (i24 & 14) | ((i24 >> 3) & 112);
                        executor = (Executor) c6994qI.y(V.f34415a);
                        if (executor == null) {
                            z16 = false;
                            c6994qI.P(1250991751);
                        } else {
                            z16 = false;
                            c6994qI.P(1250991751);
                        }
                        c6994qI.Y(z16);
                        if (iVar2 == null) {
                            z17 = z14;
                            i31 = i17;
                            V0.C c119 = c12;
                            i32 = i30;
                            c6994qI.P(357232113);
                            c6994q = c6994qI;
                            lVar5 = lVar4;
                            iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c119, null);
                            c13 = c119;
                            c6994q.Y(z16);
                        } else {
                            z17 = z14;
                            i31 = i17;
                            V0.C c1110 = c12;
                            i32 = i30;
                            c6994qI.P(357232113);
                            c6994q = c6994qI;
                            lVar5 = lVar4;
                            iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c1110, null);
                            c13 = c1110;
                            c6994q.Y(z16);
                        }
                        E0 e18 = E0.f34195a;
                        int iHashCode9 = Long.hashCode(c6994q.f86140T);
                        i iVarC9 = h.c(iVarE, c6994q);
                        J0 j0T9 = c6994q.T();
                        InterfaceC5563g.f66765I.getClass();
                        aVar = InterfaceC5563g.a.f66767b;
                        c6994q.G();
                        if (c6994q.f86139S) {
                            c6994q.H(aVar);
                        } else {
                            c6994q.r();
                        }
                        H1.c(e18, InterfaceC5563g.a.f66771f, c6994q);
                        H1.c(j0T9, InterfaceC5563g.a.f66770e, c6994q);
                        H1.b(c6994q, InterfaceC5563g.a.f66773h);
                        H1.c(iVarC9, InterfaceC5563g.a.f66769d, c6994q);
                        H1.a(c6994q, Integer.valueOf(iHashCode9), InterfaceC5563g.a.f66772g);
                        c6994q.Y(true);
                        z12 = z17;
                        c11 = c13;
                        i29 = i31;
                        i28 = i32;
                        lVar3 = lVar5;
                    } else {
                        c6994q = c6994qI;
                        c6994q.I();
                        z12 = z10;
                        c11 = c10;
                        i28 = i22;
                        lVar3 = lVar2;
                        i29 = i17;
                    }
                    s0A0 = c6994q.a0();
                    if (s0A0 != null) {
                        s0A0.f85921d = new p() { // from class: b0.M
                            @Override // p308oi.p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM = o.m(i13 | 1);
                                V0.C c1111 = c11;
                                S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c1111, (InterfaceC6988n) obj, iM, i14);
                                return Unit.f62964a;
                            }
                        };
                    }
                }
                i24 |= 100663296;
                if ((i14 & 512) != 0) {
                    i24 |= C.ENCODING_PCM_32BIT;
                } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                    if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                        zC = c6994qI.O(null);
                    } else {
                        zC = c6994qI.C(null);
                    }
                    if (zC) {
                        i27 = 536870912;
                    } else {
                        i27 = 268435456;
                    }
                    i24 |= i27;
                }
                if ((i24 & 306783379) != 306783378) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c6994qI.s(i24 & 1, z11)) {
                    if (i34 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i19 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    z14 = z13;
                    if (i21 != 0) {
                        i30 = 1;
                    } else {
                        i30 = i22;
                    }
                    if (i25 != 0) {
                        c12 = null;
                    } else {
                        c12 = c10;
                    }
                    I0.a(i30, i11);
                    z15 = (Z) c6994qI.y(C5617a0.f67574a);
                    InterfaceC6988n.a.C0912a c0912a10 = InterfaceC6988n.a.f86081a;
                    if (z15 != null) {
                        c6994qI.P(356423075);
                        j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                        Object[] objArr10 = {z15};
                        u uVar10 = new u(new P(z15, 0), new k(3));
                        zC2 = c6994qI.C(z15);
                        objA2 = c6994qI.A();
                        if (zC2) {
                            objA2 = new C1760l(z15, 3);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1760l(z15, 3);
                            c6994qI.t(objA2);
                        }
                        jLongValue = ((Number) d.b(objArr10, uVar10, (a) objA2, c6994qI, 0)).longValue();
                        zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                        objA3 = c6994qI.A();
                        if (zF) {
                            objA3 = new p290o0.i(jLongValue, z15, j10);
                            c6994qI.t(objA3);
                        } else {
                            objA3 = new p290o0.i(jLongValue, z15, j10);
                            c6994qI.t(objA3);
                        }
                        c6994qI.Y(false);
                        iVar2 = (p290o0.i) objA3;
                    } else {
                        c6994qI.P(356914239);
                        c6994qI.Y(false);
                        iVar2 = null;
                    }
                    final f.a aVar11 = (f.a) c6994qI.y(C5675o0.f67969k);
                    int i314 = (i24 & 14) | ((i24 >> 3) & 112);
                    executor = (Executor) c6994qI.y(V.f34415a);
                    if (executor == null) {
                        z16 = false;
                        c6994qI.P(1250991751);
                    } else {
                        z16 = false;
                        c6994qI.P(1250991751);
                    }
                    c6994qI.Y(z16);
                    if (iVar2 == null) {
                        z17 = z14;
                        i31 = i17;
                        V0.C c1111 = c12;
                        i32 = i30;
                        c6994qI.P(357232113);
                        c6994q = c6994qI;
                        lVar5 = lVar4;
                        iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c1111, null);
                        c13 = c1111;
                        c6994q.Y(z16);
                    } else {
                        z17 = z14;
                        i31 = i17;
                        V0.C c1112 = c12;
                        i32 = i30;
                        c6994qI.P(357232113);
                        c6994q = c6994qI;
                        lVar5 = lVar4;
                        iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c1112, null);
                        c13 = c1112;
                        c6994q.Y(z16);
                    }
                    E0 e19 = E0.f34195a;
                    int iHashCode10 = Long.hashCode(c6994q.f86140T);
                    i iVarC10 = h.c(iVarE, c6994q);
                    J0 j0T10 = c6994q.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994q.G();
                    if (c6994q.f86139S) {
                        c6994q.H(aVar);
                    } else {
                        c6994q.r();
                    }
                    H1.c(e19, InterfaceC5563g.a.f66771f, c6994q);
                    H1.c(j0T10, InterfaceC5563g.a.f66770e, c6994q);
                    H1.b(c6994q, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC10, InterfaceC5563g.a.f66769d, c6994q);
                    H1.a(c6994q, Integer.valueOf(iHashCode10), InterfaceC5563g.a.f66772g);
                    c6994q.Y(true);
                    z12 = z17;
                    c11 = c13;
                    i29 = i31;
                    i28 = i32;
                    lVar3 = lVar5;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    z12 = z10;
                    c11 = c10;
                    i28 = i22;
                    lVar3 = lVar2;
                    i29 = i17;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: b0.M
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            V0.C c1113 = c11;
                            S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c1113, (InterfaceC6988n) obj, iM, i14);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i15 |= 196608;
            if ((i13 & 1572864) == 0) {
                if (c6994qI.e(i11)) {
                    i33 = 1048576;
                } else {
                    i33 = 524288;
                }
                i15 |= i33;
            }
            i21 = i14 & 128;
            if (i21 != 0) {
                i15 |= 12582912;
                i22 = i12;
            } else {
                i22 = i12;
                if ((i13 & 12582912) == 0) {
                    if (c6994qI.e(i22)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i15 |= i23;
                }
            }
            i24 = i15;
            i25 = i14 & 256;
            if (i25 != 0) {
                if ((i13 & 100663296) == 0) {
                    if (c6994qI.C(c10)) {
                        i26 = 67108864;
                    } else {
                        i26 = 33554432;
                    }
                    i24 |= i26;
                }
                if ((i14 & 512) != 0) {
                    i24 |= C.ENCODING_PCM_32BIT;
                } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                    if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                        zC = c6994qI.O(null);
                    } else {
                        zC = c6994qI.C(null);
                    }
                    if (zC) {
                        i27 = 536870912;
                    } else {
                        i27 = 268435456;
                    }
                    i24 |= i27;
                }
                if ((i24 & 306783379) != 306783378) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c6994qI.s(i24 & 1, z11)) {
                    if (i34 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i19 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    z14 = z13;
                    if (i21 != 0) {
                        i30 = 1;
                    } else {
                        i30 = i22;
                    }
                    if (i25 != 0) {
                        c12 = null;
                    } else {
                        c12 = c10;
                    }
                    I0.a(i30, i11);
                    z15 = (Z) c6994qI.y(C5617a0.f67574a);
                    InterfaceC6988n.a.C0912a c0912a11 = InterfaceC6988n.a.f86081a;
                    if (z15 != null) {
                        c6994qI.P(356423075);
                        j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                        Object[] objArr11 = {z15};
                        u uVar11 = new u(new P(z15, 0), new k(3));
                        zC2 = c6994qI.C(z15);
                        objA2 = c6994qI.A();
                        if (zC2) {
                            objA2 = new C1760l(z15, 3);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1760l(z15, 3);
                            c6994qI.t(objA2);
                        }
                        jLongValue = ((Number) d.b(objArr11, uVar11, (a) objA2, c6994qI, 0)).longValue();
                        zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                        objA3 = c6994qI.A();
                        if (zF) {
                            objA3 = new p290o0.i(jLongValue, z15, j10);
                            c6994qI.t(objA3);
                        } else {
                            objA3 = new p290o0.i(jLongValue, z15, j10);
                            c6994qI.t(objA3);
                        }
                        c6994qI.Y(false);
                        iVar2 = (p290o0.i) objA3;
                    } else {
                        c6994qI.P(356914239);
                        c6994qI.Y(false);
                        iVar2 = null;
                    }
                    final f.a aVar12 = (f.a) c6994qI.y(C5675o0.f67969k);
                    int i315 = (i24 & 14) | ((i24 >> 3) & 112);
                    executor = (Executor) c6994qI.y(V.f34415a);
                    if (executor == null) {
                        z16 = false;
                        c6994qI.P(1250991751);
                    } else {
                        z16 = false;
                        c6994qI.P(1250991751);
                    }
                    c6994qI.Y(z16);
                    if (iVar2 == null) {
                        z17 = z14;
                        i31 = i17;
                        V0.C c1113 = c12;
                        i32 = i30;
                        c6994qI.P(357232113);
                        c6994q = c6994qI;
                        lVar5 = lVar4;
                        iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c1113, null);
                        c13 = c1113;
                        c6994q.Y(z16);
                    } else {
                        z17 = z14;
                        i31 = i17;
                        V0.C c1114 = c12;
                        i32 = i30;
                        c6994qI.P(357232113);
                        c6994q = c6994qI;
                        lVar5 = lVar4;
                        iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c1114, null);
                        c13 = c1114;
                        c6994q.Y(z16);
                    }
                    E0 e110 = E0.f34195a;
                    int iHashCode11 = Long.hashCode(c6994q.f86140T);
                    i iVarC11 = h.c(iVarE, c6994q);
                    J0 j0T11 = c6994q.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994q.G();
                    if (c6994q.f86139S) {
                        c6994q.H(aVar);
                    } else {
                        c6994q.r();
                    }
                    H1.c(e110, InterfaceC5563g.a.f66771f, c6994q);
                    H1.c(j0T11, InterfaceC5563g.a.f66770e, c6994q);
                    H1.b(c6994q, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC11, InterfaceC5563g.a.f66769d, c6994q);
                    H1.a(c6994q, Integer.valueOf(iHashCode11), InterfaceC5563g.a.f66772g);
                    c6994q.Y(true);
                    z12 = z17;
                    c11 = c13;
                    i29 = i31;
                    i28 = i32;
                    lVar3 = lVar5;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    z12 = z10;
                    c11 = c10;
                    i28 = i22;
                    lVar3 = lVar2;
                    i29 = i17;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: b0.M
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            V0.C c1115 = c11;
                            S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c1115, (InterfaceC6988n) obj, iM, i14);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i24 |= 100663296;
            if ((i14 & 512) != 0) {
                i24 |= C.ENCODING_PCM_32BIT;
            } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                    zC = c6994qI.O(null);
                } else {
                    zC = c6994qI.C(null);
                }
                if (zC) {
                    i27 = 536870912;
                } else {
                    i27 = 268435456;
                }
                i24 |= i27;
            }
            if ((i24 & 306783379) != 306783378) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c6994qI.s(i24 & 1, z11)) {
                if (i34 != 0) {
                    lVar4 = null;
                } else {
                    lVar4 = lVar2;
                }
                if (i16 != 0) {
                    i17 = 1;
                }
                if (i19 != 0) {
                    z13 = true;
                } else {
                    z13 = z10;
                }
                z14 = z13;
                if (i21 != 0) {
                    i30 = 1;
                } else {
                    i30 = i22;
                }
                if (i25 != 0) {
                    c12 = null;
                } else {
                    c12 = c10;
                }
                I0.a(i30, i11);
                z15 = (Z) c6994qI.y(C5617a0.f67574a);
                InterfaceC6988n.a.C0912a c0912a12 = InterfaceC6988n.a.f86081a;
                if (z15 != null) {
                    c6994qI.P(356423075);
                    j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                    Object[] objArr12 = {z15};
                    u uVar12 = new u(new P(z15, 0), new k(3));
                    zC2 = c6994qI.C(z15);
                    objA2 = c6994qI.A();
                    if (zC2) {
                        objA2 = new C1760l(z15, 3);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new C1760l(z15, 3);
                        c6994qI.t(objA2);
                    }
                    jLongValue = ((Number) d.b(objArr12, uVar12, (a) objA2, c6994qI, 0)).longValue();
                    zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                    objA3 = c6994qI.A();
                    if (zF) {
                        objA3 = new p290o0.i(jLongValue, z15, j10);
                        c6994qI.t(objA3);
                    } else {
                        objA3 = new p290o0.i(jLongValue, z15, j10);
                        c6994qI.t(objA3);
                    }
                    c6994qI.Y(false);
                    iVar2 = (p290o0.i) objA3;
                } else {
                    c6994qI.P(356914239);
                    c6994qI.Y(false);
                    iVar2 = null;
                }
                final f.a aVar13 = (f.a) c6994qI.y(C5675o0.f67969k);
                int i316 = (i24 & 14) | ((i24 >> 3) & 112);
                executor = (Executor) c6994qI.y(V.f34415a);
                if (executor == null) {
                    z16 = false;
                    c6994qI.P(1250991751);
                } else {
                    z16 = false;
                    c6994qI.P(1250991751);
                }
                c6994qI.Y(z16);
                if (iVar2 == null) {
                    z17 = z14;
                    i31 = i17;
                    V0.C c1115 = c12;
                    i32 = i30;
                    c6994qI.P(357232113);
                    c6994q = c6994qI;
                    lVar5 = lVar4;
                    iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c1115, null);
                    c13 = c1115;
                    c6994q.Y(z16);
                } else {
                    z17 = z14;
                    i31 = i17;
                    V0.C c1116 = c12;
                    i32 = i30;
                    c6994qI.P(357232113);
                    c6994q = c6994qI;
                    lVar5 = lVar4;
                    iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c1116, null);
                    c13 = c1116;
                    c6994q.Y(z16);
                }
                E0 e111 = E0.f34195a;
                int iHashCode12 = Long.hashCode(c6994q.f86140T);
                i iVarC12 = h.c(iVarE, c6994q);
                J0 j0T12 = c6994q.T();
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar);
                } else {
                    c6994q.r();
                }
                H1.c(e111, InterfaceC5563g.a.f66771f, c6994q);
                H1.c(j0T12, InterfaceC5563g.a.f66770e, c6994q);
                H1.b(c6994q, InterfaceC5563g.a.f66773h);
                H1.c(iVarC12, InterfaceC5563g.a.f66769d, c6994q);
                H1.a(c6994q, Integer.valueOf(iHashCode12), InterfaceC5563g.a.f66772g);
                c6994q.Y(true);
                z12 = z17;
                c11 = c13;
                i29 = i31;
                i28 = i32;
                lVar3 = lVar5;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                z12 = z10;
                c11 = c10;
                i28 = i22;
                lVar3 = lVar2;
                i29 = i17;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: b0.M
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i13 | 1);
                        V0.C c1117 = c11;
                        S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c1117, (InterfaceC6988n) obj, iM, i14);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i15 |= 24576;
        i17 = i10;
        i19 = i14 & 32;
        if (i19 != 0) {
            if ((196608 & i13) == 0) {
                if (c6994qI.c(z10)) {
                    i20 = 131072;
                } else {
                    i20 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i15 |= i20;
            }
            if ((i13 & 1572864) == 0) {
                if (c6994qI.e(i11)) {
                    i33 = 1048576;
                } else {
                    i33 = 524288;
                }
                i15 |= i33;
            }
            i21 = i14 & 128;
            if (i21 != 0) {
                i15 |= 12582912;
                i22 = i12;
            } else {
                i22 = i12;
                if ((i13 & 12582912) == 0) {
                    if (c6994qI.e(i22)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i15 |= i23;
                }
            }
            i24 = i15;
            i25 = i14 & 256;
            if (i25 != 0) {
                if ((i13 & 100663296) == 0) {
                    if (c6994qI.C(c10)) {
                        i26 = 67108864;
                    } else {
                        i26 = 33554432;
                    }
                    i24 |= i26;
                }
                if ((i14 & 512) != 0) {
                    i24 |= C.ENCODING_PCM_32BIT;
                } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                    if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                        zC = c6994qI.O(null);
                    } else {
                        zC = c6994qI.C(null);
                    }
                    if (zC) {
                        i27 = 536870912;
                    } else {
                        i27 = 268435456;
                    }
                    i24 |= i27;
                }
                if ((i24 & 306783379) != 306783378) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c6994qI.s(i24 & 1, z11)) {
                    if (i34 != 0) {
                        lVar4 = null;
                    } else {
                        lVar4 = lVar2;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i19 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    z14 = z13;
                    if (i21 != 0) {
                        i30 = 1;
                    } else {
                        i30 = i22;
                    }
                    if (i25 != 0) {
                        c12 = null;
                    } else {
                        c12 = c10;
                    }
                    I0.a(i30, i11);
                    z15 = (Z) c6994qI.y(C5617a0.f67574a);
                    InterfaceC6988n.a.C0912a c0912a13 = InterfaceC6988n.a.f86081a;
                    if (z15 != null) {
                        c6994qI.P(356423075);
                        j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                        Object[] objArr13 = {z15};
                        u uVar13 = new u(new P(z15, 0), new k(3));
                        zC2 = c6994qI.C(z15);
                        objA2 = c6994qI.A();
                        if (zC2) {
                            objA2 = new C1760l(z15, 3);
                            c6994qI.t(objA2);
                        } else {
                            objA2 = new C1760l(z15, 3);
                            c6994qI.t(objA2);
                        }
                        jLongValue = ((Number) d.b(objArr13, uVar13, (a) objA2, c6994qI, 0)).longValue();
                        zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                        objA3 = c6994qI.A();
                        if (zF) {
                            objA3 = new p290o0.i(jLongValue, z15, j10);
                            c6994qI.t(objA3);
                        } else {
                            objA3 = new p290o0.i(jLongValue, z15, j10);
                            c6994qI.t(objA3);
                        }
                        c6994qI.Y(false);
                        iVar2 = (p290o0.i) objA3;
                    } else {
                        c6994qI.P(356914239);
                        c6994qI.Y(false);
                        iVar2 = null;
                    }
                    final f.a aVar14 = (f.a) c6994qI.y(C5675o0.f67969k);
                    int i317 = (i24 & 14) | ((i24 >> 3) & 112);
                    executor = (Executor) c6994qI.y(V.f34415a);
                    if (executor == null) {
                        z16 = false;
                        c6994qI.P(1250991751);
                    } else {
                        z16 = false;
                        c6994qI.P(1250991751);
                    }
                    c6994qI.Y(z16);
                    if (iVar2 == null) {
                        z17 = z14;
                        i31 = i17;
                        V0.C c1117 = c12;
                        i32 = i30;
                        c6994qI.P(357232113);
                        c6994q = c6994qI;
                        lVar5 = lVar4;
                        iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c1117, null);
                        c13 = c1117;
                        c6994q.Y(z16);
                    } else {
                        z17 = z14;
                        i31 = i17;
                        V0.C c1118 = c12;
                        i32 = i30;
                        c6994qI.P(357232113);
                        c6994q = c6994qI;
                        lVar5 = lVar4;
                        iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c1118, null);
                        c13 = c1118;
                        c6994q.Y(z16);
                    }
                    E0 e112 = E0.f34195a;
                    int iHashCode13 = Long.hashCode(c6994q.f86140T);
                    i iVarC13 = h.c(iVarE, c6994q);
                    J0 j0T13 = c6994q.T();
                    InterfaceC5563g.f66765I.getClass();
                    aVar = InterfaceC5563g.a.f66767b;
                    c6994q.G();
                    if (c6994q.f86139S) {
                        c6994q.H(aVar);
                    } else {
                        c6994q.r();
                    }
                    H1.c(e112, InterfaceC5563g.a.f66771f, c6994q);
                    H1.c(j0T13, InterfaceC5563g.a.f66770e, c6994q);
                    H1.b(c6994q, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC13, InterfaceC5563g.a.f66769d, c6994q);
                    H1.a(c6994q, Integer.valueOf(iHashCode13), InterfaceC5563g.a.f66772g);
                    c6994q.Y(true);
                    z12 = z17;
                    c11 = c13;
                    i29 = i31;
                    i28 = i32;
                    lVar3 = lVar5;
                } else {
                    c6994q = c6994qI;
                    c6994q.I();
                    z12 = z10;
                    c11 = c10;
                    i28 = i22;
                    lVar3 = lVar2;
                    i29 = i17;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: b0.M
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i13 | 1);
                            V0.C c1119 = c11;
                            S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c1119, (InterfaceC6988n) obj, iM, i14);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i24 |= 100663296;
            if ((i14 & 512) != 0) {
                i24 |= C.ENCODING_PCM_32BIT;
            } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                    zC = c6994qI.O(null);
                } else {
                    zC = c6994qI.C(null);
                }
                if (zC) {
                    i27 = 536870912;
                } else {
                    i27 = 268435456;
                }
                i24 |= i27;
            }
            if ((i24 & 306783379) != 306783378) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c6994qI.s(i24 & 1, z11)) {
                if (i34 != 0) {
                    lVar4 = null;
                } else {
                    lVar4 = lVar2;
                }
                if (i16 != 0) {
                    i17 = 1;
                }
                if (i19 != 0) {
                    z13 = true;
                } else {
                    z13 = z10;
                }
                z14 = z13;
                if (i21 != 0) {
                    i30 = 1;
                } else {
                    i30 = i22;
                }
                if (i25 != 0) {
                    c12 = null;
                } else {
                    c12 = c10;
                }
                I0.a(i30, i11);
                z15 = (Z) c6994qI.y(C5617a0.f67574a);
                InterfaceC6988n.a.C0912a c0912a14 = InterfaceC6988n.a.f86081a;
                if (z15 != null) {
                    c6994qI.P(356423075);
                    j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                    Object[] objArr14 = {z15};
                    u uVar14 = new u(new P(z15, 0), new k(3));
                    zC2 = c6994qI.C(z15);
                    objA2 = c6994qI.A();
                    if (zC2) {
                        objA2 = new C1760l(z15, 3);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new C1760l(z15, 3);
                        c6994qI.t(objA2);
                    }
                    jLongValue = ((Number) d.b(objArr14, uVar14, (a) objA2, c6994qI, 0)).longValue();
                    zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                    objA3 = c6994qI.A();
                    if (zF) {
                        objA3 = new p290o0.i(jLongValue, z15, j10);
                        c6994qI.t(objA3);
                    } else {
                        objA3 = new p290o0.i(jLongValue, z15, j10);
                        c6994qI.t(objA3);
                    }
                    c6994qI.Y(false);
                    iVar2 = (p290o0.i) objA3;
                } else {
                    c6994qI.P(356914239);
                    c6994qI.Y(false);
                    iVar2 = null;
                }
                final f.a aVar15 = (f.a) c6994qI.y(C5675o0.f67969k);
                int i318 = (i24 & 14) | ((i24 >> 3) & 112);
                executor = (Executor) c6994qI.y(V.f34415a);
                if (executor == null) {
                    z16 = false;
                    c6994qI.P(1250991751);
                } else {
                    z16 = false;
                    c6994qI.P(1250991751);
                }
                c6994qI.Y(z16);
                if (iVar2 == null) {
                    z17 = z14;
                    i31 = i17;
                    V0.C c1119 = c12;
                    i32 = i30;
                    c6994qI.P(357232113);
                    c6994q = c6994qI;
                    lVar5 = lVar4;
                    iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c1119, null);
                    c13 = c1119;
                    c6994q.Y(z16);
                } else {
                    z17 = z14;
                    i31 = i17;
                    V0.C c11110 = c12;
                    i32 = i30;
                    c6994qI.P(357232113);
                    c6994q = c6994qI;
                    lVar5 = lVar4;
                    iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c11110, null);
                    c13 = c11110;
                    c6994q.Y(z16);
                }
                E0 e113 = E0.f34195a;
                int iHashCode14 = Long.hashCode(c6994q.f86140T);
                i iVarC14 = h.c(iVarE, c6994q);
                J0 j0T14 = c6994q.T();
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar);
                } else {
                    c6994q.r();
                }
                H1.c(e113, InterfaceC5563g.a.f66771f, c6994q);
                H1.c(j0T14, InterfaceC5563g.a.f66770e, c6994q);
                H1.b(c6994q, InterfaceC5563g.a.f66773h);
                H1.c(iVarC14, InterfaceC5563g.a.f66769d, c6994q);
                H1.a(c6994q, Integer.valueOf(iHashCode14), InterfaceC5563g.a.f66772g);
                c6994q.Y(true);
                z12 = z17;
                c11 = c13;
                i29 = i31;
                i28 = i32;
                lVar3 = lVar5;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                z12 = z10;
                c11 = c10;
                i28 = i22;
                lVar3 = lVar2;
                i29 = i17;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: b0.M
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i13 | 1);
                        V0.C c11111 = c11;
                        S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c11111, (InterfaceC6988n) obj, iM, i14);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i15 |= 196608;
        if ((i13 & 1572864) == 0) {
            if (c6994qI.e(i11)) {
                i33 = 1048576;
            } else {
                i33 = 524288;
            }
            i15 |= i33;
        }
        i21 = i14 & 128;
        if (i21 != 0) {
            i15 |= 12582912;
            i22 = i12;
        } else {
            i22 = i12;
            if ((i13 & 12582912) == 0) {
                if (c6994qI.e(i22)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i15 |= i23;
            }
        }
        i24 = i15;
        i25 = i14 & 256;
        if (i25 != 0) {
            if ((i13 & 100663296) == 0) {
                if (c6994qI.C(c10)) {
                    i26 = 67108864;
                } else {
                    i26 = 33554432;
                }
                i24 |= i26;
            }
            if ((i14 & 512) != 0) {
                i24 |= C.ENCODING_PCM_32BIT;
            } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
                if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                    zC = c6994qI.O(null);
                } else {
                    zC = c6994qI.C(null);
                }
                if (zC) {
                    i27 = 536870912;
                } else {
                    i27 = 268435456;
                }
                i24 |= i27;
            }
            if ((i24 & 306783379) != 306783378) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c6994qI.s(i24 & 1, z11)) {
                if (i34 != 0) {
                    lVar4 = null;
                } else {
                    lVar4 = lVar2;
                }
                if (i16 != 0) {
                    i17 = 1;
                }
                if (i19 != 0) {
                    z13 = true;
                } else {
                    z13 = z10;
                }
                z14 = z13;
                if (i21 != 0) {
                    i30 = 1;
                } else {
                    i30 = i22;
                }
                if (i25 != 0) {
                    c12 = null;
                } else {
                    c12 = c10;
                }
                I0.a(i30, i11);
                z15 = (Z) c6994qI.y(C5617a0.f67574a);
                InterfaceC6988n.a.C0912a c0912a15 = InterfaceC6988n.a.f86081a;
                if (z15 != null) {
                    c6994qI.P(356423075);
                    j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                    Object[] objArr15 = {z15};
                    u uVar15 = new u(new P(z15, 0), new k(3));
                    zC2 = c6994qI.C(z15);
                    objA2 = c6994qI.A();
                    if (zC2) {
                        objA2 = new C1760l(z15, 3);
                        c6994qI.t(objA2);
                    } else {
                        objA2 = new C1760l(z15, 3);
                        c6994qI.t(objA2);
                    }
                    jLongValue = ((Number) d.b(objArr15, uVar15, (a) objA2, c6994qI, 0)).longValue();
                    zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                    objA3 = c6994qI.A();
                    if (zF) {
                        objA3 = new p290o0.i(jLongValue, z15, j10);
                        c6994qI.t(objA3);
                    } else {
                        objA3 = new p290o0.i(jLongValue, z15, j10);
                        c6994qI.t(objA3);
                    }
                    c6994qI.Y(false);
                    iVar2 = (p290o0.i) objA3;
                } else {
                    c6994qI.P(356914239);
                    c6994qI.Y(false);
                    iVar2 = null;
                }
                final f.a aVar16 = (f.a) c6994qI.y(C5675o0.f67969k);
                int i319 = (i24 & 14) | ((i24 >> 3) & 112);
                executor = (Executor) c6994qI.y(V.f34415a);
                if (executor == null) {
                    z16 = false;
                    c6994qI.P(1250991751);
                } else {
                    z16 = false;
                    c6994qI.P(1250991751);
                }
                c6994qI.Y(z16);
                if (iVar2 == null) {
                    z17 = z14;
                    i31 = i17;
                    V0.C c11111 = c12;
                    i32 = i30;
                    c6994qI.P(357232113);
                    c6994q = c6994qI;
                    lVar5 = lVar4;
                    iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c11111, null);
                    c13 = c11111;
                    c6994q.Y(z16);
                } else {
                    z17 = z14;
                    i31 = i17;
                    V0.C c11112 = c12;
                    i32 = i30;
                    c6994qI.P(357232113);
                    c6994q = c6994qI;
                    lVar5 = lVar4;
                    iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c11112, null);
                    c13 = c11112;
                    c6994q.Y(z16);
                }
                E0 e114 = E0.f34195a;
                int iHashCode15 = Long.hashCode(c6994q.f86140T);
                i iVarC15 = h.c(iVarE, c6994q);
                J0 j0T15 = c6994q.T();
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994q.G();
                if (c6994q.f86139S) {
                    c6994q.H(aVar);
                } else {
                    c6994q.r();
                }
                H1.c(e114, InterfaceC5563g.a.f66771f, c6994q);
                H1.c(j0T15, InterfaceC5563g.a.f66770e, c6994q);
                H1.b(c6994q, InterfaceC5563g.a.f66773h);
                H1.c(iVarC15, InterfaceC5563g.a.f66769d, c6994q);
                H1.a(c6994q, Integer.valueOf(iHashCode15), InterfaceC5563g.a.f66772g);
                c6994q.Y(true);
                z12 = z17;
                c11 = c13;
                i29 = i31;
                i28 = i32;
                lVar3 = lVar5;
            } else {
                c6994q = c6994qI;
                c6994q.I();
                z12 = z10;
                c11 = c10;
                i28 = i22;
                lVar3 = lVar2;
                i29 = i17;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: b0.M
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i13 | 1);
                        V0.C c11113 = c11;
                        S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c11113, (InterfaceC6988n) obj, iM, i14);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i24 |= 100663296;
        if ((i14 & 512) != 0) {
            i24 |= C.ENCODING_PCM_32BIT;
        } else if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
            if ((i13 & C.BUFFER_FLAG_ENCRYPTED) == 0) {
                zC = c6994qI.O(null);
            } else {
                zC = c6994qI.C(null);
            }
            if (zC) {
                i27 = 536870912;
            } else {
                i27 = 268435456;
            }
            i24 |= i27;
        }
        if ((i24 & 306783379) != 306783378) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (c6994qI.s(i24 & 1, z11)) {
            if (i34 != 0) {
                lVar4 = null;
            } else {
                lVar4 = lVar2;
            }
            if (i16 != 0) {
                i17 = 1;
            }
            if (i19 != 0) {
                z13 = true;
            } else {
                z13 = z10;
            }
            z14 = z13;
            if (i21 != 0) {
                i30 = 1;
            } else {
                i30 = i22;
            }
            if (i25 != 0) {
                c12 = null;
            } else {
                c12 = c10;
            }
            I0.a(i30, i11);
            z15 = (Z) c6994qI.y(C5617a0.f67574a);
            InterfaceC6988n.a.C0912a c0912a16 = InterfaceC6988n.a.f86081a;
            if (z15 != null) {
                c6994qI.P(356423075);
                j10 = ((A0) c6994qI.y(B0.f67495a)).f67490b;
                Object[] objArr16 = {z15};
                u uVar16 = new u(new P(z15, 0), new k(3));
                zC2 = c6994qI.C(z15);
                objA2 = c6994qI.A();
                if (zC2) {
                    objA2 = new C1760l(z15, 3);
                    c6994qI.t(objA2);
                } else {
                    objA2 = new C1760l(z15, 3);
                    c6994qI.t(objA2);
                }
                jLongValue = ((Number) d.b(objArr16, uVar16, (a) objA2, c6994qI, 0)).longValue();
                zF = c6994qI.f(jLongValue) | c6994qI.O(z15) | c6994qI.f(j10);
                objA3 = c6994qI.A();
                if (zF) {
                    objA3 = new p290o0.i(jLongValue, z15, j10);
                    c6994qI.t(objA3);
                } else {
                    objA3 = new p290o0.i(jLongValue, z15, j10);
                    c6994qI.t(objA3);
                }
                c6994qI.Y(false);
                iVar2 = (p290o0.i) objA3;
            } else {
                c6994qI.P(356914239);
                c6994qI.Y(false);
                iVar2 = null;
            }
            final f.a aVar17 = (f.a) c6994qI.y(C5675o0.f67969k);
            int i3110 = (i24 & 14) | ((i24 >> 3) & 112);
            executor = (Executor) c6994qI.y(V.f34415a);
            if (executor == null) {
                z16 = false;
                c6994qI.P(1250991751);
            } else {
                z16 = false;
                c6994qI.P(1250991751);
            }
            c6994qI.Y(z16);
            if (iVar2 == null) {
                z17 = z14;
                i31 = i17;
                V0.C c11113 = c12;
                i32 = i30;
                c6994qI.P(357232113);
                c6994q = c6994qI;
                lVar5 = lVar4;
                iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c11113, null);
                c13 = c11113;
                c6994q.Y(z16);
            } else {
                z17 = z14;
                i31 = i17;
                V0.C c11114 = c12;
                i32 = i30;
                c6994qI.P(357232113);
                c6994q = c6994qI;
                lVar5 = lVar4;
                iVarE = e(iVar, new C7015c(str), x10, lVar5, i31, z17, i11, i32, (f.a) c6994qI.y(C5675o0.f67969k), null, null, iVar2, c11114, null);
                c13 = c11114;
                c6994q.Y(z16);
            }
            E0 e115 = E0.f34195a;
            int iHashCode16 = Long.hashCode(c6994q.f86140T);
            i iVarC16 = h.c(iVarE, c6994q);
            J0 j0T16 = c6994q.T();
            InterfaceC5563g.f66765I.getClass();
            aVar = InterfaceC5563g.a.f66767b;
            c6994q.G();
            if (c6994q.f86139S) {
                c6994q.H(aVar);
            } else {
                c6994q.r();
            }
            H1.c(e115, InterfaceC5563g.a.f66771f, c6994q);
            H1.c(j0T16, InterfaceC5563g.a.f66770e, c6994q);
            H1.b(c6994q, InterfaceC5563g.a.f66773h);
            H1.c(iVarC16, InterfaceC5563g.a.f66769d, c6994q);
            H1.a(c6994q, Integer.valueOf(iHashCode16), InterfaceC5563g.a.f66772g);
            c6994q.Y(true);
            z12 = z17;
            c11 = c13;
            i29 = i31;
            i28 = i32;
            lVar3 = lVar5;
        } else {
            c6994q = c6994qI;
            c6994q.I();
            z12 = z10;
            c11 = c10;
            i28 = i22;
            lVar3 = lVar2;
            i29 = i17;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: b0.M
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i13 | 1);
                    V0.C c11115 = c11;
                    S.b(str, iVar, x10, lVar3, i29, z12, i11, i28, c11115, (InterfaceC6988n) obj, iM, i14);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x020c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0272  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r12v2, types: [b0.T1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r46v1 */
    /* JADX WARN: Type inference failed for: r4v0, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, z0.t0] */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final void c(final i iVar, final C7015c c7015c, final l lVar, final boolean z10, final Map map, final X x10, final int i10, final boolean z11, final int i11, final int i12, final f.a aVar, final p290o0.i iVar2, final l lVar2, InterfaceC6988n interfaceC6988n, final int i13, final int i14) {
        T1 t9;
        a aVar2;
        Pair<List<C7015c.d<A>>, List<C7015c.d<q<String, InterfaceC6988n, Integer, Unit>>>> pair;
        l lVar3;
        ?? r10;
        boolean z12;
        Object obj;
        Object x11;
        boolean z13;
        ?? arrayList;
        int i15;
        boolean z14;
        Object obj2;
        ?? I10 = interfaceC6988n.i(-2118572703);
        int i16 = (i13 & 6) == 0 ? (I10.O(iVar) ? 4 : 2) | i13 : i13;
        if ((i13 & 48) == 0) {
            i16 |= I10.O(c7015c) ? 32 : 16;
        }
        if ((i13 & BR.showDescription) == 0) {
            i16 |= I10.C(lVar) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i16 |= I10.c(z10) ? 2048 : 1024;
        }
        int i17 = i13 & 24576;
        int i18 = C.ROLE_FLAG_EASY_TO_READ;
        if (i17 == 0) {
            i16 |= I10.C(map) ? 16384 : 8192;
        }
        if ((196608 & i13) == 0) {
            i16 |= I10.O(x10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i19 = 3;
        if ((i13 & 1572864) == 0) {
            i16 |= I10.e(i10) ? 1048576 : 524288;
        }
        if ((i13 & 12582912) == 0) {
            i16 |= I10.c(z11) ? 8388608 : 4194304;
        }
        int i20 = 1;
        if ((i13 & 100663296) == 0) {
            i16 |= I10.e(i11) ? 67108864 : 33554432;
        }
        if ((i13 & C.ENCODING_PCM_32BIT) == 0) {
            i16 |= I10.e(i12) ? 536870912 : 268435456;
        }
        int i21 = (i14 & 6) == 0 ? i14 | (I10.C(aVar) ? 4 : 2) : i14;
        if ((i14 & 48) == 0) {
            i21 |= I10.C(iVar2) ? 32 : 16;
        }
        int i22 = i16;
        if ((i14 & BR.showDescription) == 0) {
            i21 |= I10.C(null) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i21 |= I10.C(lVar2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            if ((32768 & i14) == 0 ? I10.O(null) : I10.C(null)) {
                i18 = 16384;
            }
            i21 |= i18;
        }
        int i23 = i21;
        if (I10.s(i22 & 1, ((i22 & 306783379) == 306783378 && (i23 & 9363) == 9362) ? false : true)) {
            boolean zO = c.o(c7015c);
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO) {
                I10.P(145641571);
                boolean z15 = (i22 & 112) == 32;
                Object objA = I10.A();
                Object obj3 = objA;
                if (z15 || objA == c0912a) {
                    T1 t10 = new T1(c7015c);
                    I10.t(t10);
                    obj3 = t10;
                }
                I10.Y(false);
                t9 = (T1) obj3;
            } else {
                I10.P(145707228);
                I10.Y(false);
                t9 = null;
            }
            if (c.o(c7015c)) {
                I10.P(145905443);
                boolean zO2 = ((i22 & 112) == 32) | I10.O(t9);
                Object objA2 = I10.A();
                if (zO2 || objA2 == c0912a) {
                    z14 = false;
                    Q q2 = new Q(t9, false ? 1 : 0, c7015c);
                    I10.t(q2);
                    obj2 = q2;
                } else {
                    z14 = false;
                    obj2 = objA2;
                }
                aVar2 = (a) obj2;
                I10.Y(z14);
            } else {
                I10.P(146002721);
                boolean z16 = (i22 & 112) == 32;
                Object objA3 = I10.A();
                Object obj4 = objA3;
                if (z16 || objA3 == c0912a) {
                    m mVar = new m(c7015c, 5);
                    I10.t(mVar);
                    obj4 = mVar;
                }
                aVar2 = (a) obj4;
                I10.Y(false);
            }
            a aVar3 = aVar2;
            if (z10) {
                if (map != null) {
                    Pair<List<C7015c.d<A>>, List<C7015c.d<q<String, InterfaceC6988n, Integer, Unit>>>> pair2 = C3007h.f34519a;
                    if (map.isEmpty()) {
                        t9 = t9;
                        i23 = i23;
                        pair = C3007h.f34519a;
                    } else {
                        int length = c7015c.f86347b.length();
                        List<C7015c.d<? extends C7015c.a>> list = c7015c.f86346a;
                        if (list != null) {
                            arrayList = new ArrayList(list.size());
                            int size = list.size();
                            int i24 = 0;
                            while (i24 < size) {
                                int i25 = size;
                                C7015c.d<? extends C7015c.a> dVar = list.get(i24);
                                List<C7015c.d<? extends C7015c.a>> list2 = list;
                                if (dVar.f86357a instanceof N) {
                                    i15 = i24;
                                    String str = dVar.f86360d;
                                    if ("androidx.compose.foundation.text.inlineContent".equals(str)) {
                                        int i26 = dVar.f86358b;
                                        int i27 = dVar.f86359c;
                                        if (C7017e.b(0, length, i26, i27)) {
                                            Object obj5 = dVar.f86357a;
                                            kotlin.jvm.internal.l.e(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
                                            arrayList.add(new C7015c.d(((N) obj5).f86300a, i26, i27, str));
                                        }
                                    }
                                } else {
                                    i15 = i24;
                                }
                                i24 = i15 + 1;
                                size = i25;
                                list = list2;
                                length = length;
                            }
                        } else {
                            arrayList = x.f36258a;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        int i28 = 0;
                        ?? r11 = arrayList;
                        for (int size2 = ((Collection) arrayList).size(); i28 < size2; size2 = size2) {
                            C7015c.d dVar2 = (C7015c.d) r11.get(i28);
                            L0 l10 = (L0) map.get(dVar2.f86357a);
                            ?? r46 = r11;
                            if (l10 != null) {
                                A a10 = l10.f34304a;
                                int i29 = dVar2.f86358b;
                                int i30 = dVar2.f86359c;
                                arrayList2.add(new C7015c.d(i29, i30, a10));
                                arrayList3.add(new C7015c.d(i29, i30, l10.f34305b));
                            }
                            i28++;
                            r11 = r46;
                        }
                        pair = new Pair<>(arrayList2, arrayList3);
                    }
                } else {
                    t9 = t9;
                    i23 = i23;
                    pair = C3007h.f34519a;
                }
                lVar3 = null;
            } else {
                t9 = t9;
                i23 = i23;
                lVar3 = null;
                pair = new Pair<>(null, null);
            }
            List<C7015c.d<A>> listComponent1 = pair.component1();
            List<C7015c.d<q<String, InterfaceC6988n, Integer, Unit>>> listComponent2 = pair.component2();
            if (z10) {
                I10.P(146318828);
                Object objA4 = I10.A();
                Object obj6 = objA4;
                if (objA4 == c0912a) {
                    C0 c0H = C4.f.h(lVar3);
                    I10.t(c0H);
                    obj6 = c0H;
                }
                I10.Y(false);
                r10 = (InterfaceC7000t0) obj6;
            } else {
                I10.P(146406588);
                I10.Y(false);
                r10 = lVar3;
            }
            if (z10) {
                I10.P(146499837);
                boolean zO3 = I10.O(r10);
                Object objA5 = I10.A();
                Object obj7 = objA5;
                if (zO3 || objA5 == c0912a) {
                    Fj.n nVar = new Fj.n(r10, i20);
                    I10.t(nVar);
                    obj7 = nVar;
                }
                lVar3 = (l) obj7;
                I10.Y(false);
            } else {
                I10.P(146571260);
                I10.Y(false);
            }
            l lVar4 = lVar3;
            int i31 = (i22 >> 3) & 14;
            ?? r12 = t9;
            V.a(c7015c, x10, aVar, listComponent1, I10, ((i22 >> 12) & 112) | i31 | ((i23 << 6) & 896));
            C7015c c7015c2 = (C7015c) aVar3.invoke();
            boolean zC = I10.C(r12) | ((i22 & 896) == 256);
            Object objA6 = I10.A();
            Object obj8 = objA6;
            if (zC || objA6 == c0912a) {
                H h3 = new H(r12, i19, lVar);
                I10.t(h3);
                obj8 = h3;
            }
            i iVarE = e(iVar, c7015c2, x10, (l) obj8, i10, z11, i11, i12, aVar, listComponent1, lVar4, iVar2, null, lVar2);
            if (z10) {
                I10.P(147927697);
                boolean zC2 = I10.C(r12);
                Object objA7 = I10.A();
                Object obj9 = objA7;
                if (zC2 || objA7 == c0912a) {
                    Q q10 = new Q(r12, 3);
                    I10.t(q10);
                    obj9 = q10;
                }
                a aVar4 = (a) obj9;
                boolean zO4 = I10.O(r10);
                Object objA8 = I10.A();
                if (zO4 || objA8 == c0912a) {
                    z12 = false;
                    K k10 = new K(r10, 0);
                    I10.t(k10);
                    obj = k10;
                } else {
                    z12 = false;
                    obj = objA8;
                }
                V1 v9 = new V1(aVar4, (a) obj);
                I10.Y(z12);
                x11 = v9;
            } else {
                I10.P(147750935);
                boolean zC3 = I10.C(r12);
                Object objA9 = I10.A();
                Object obj10 = objA9;
                if (zC3 || objA9 == c0912a) {
                    e0 e0Var = new e0(r12, 4);
                    I10.t(e0Var);
                    obj10 = e0Var;
                }
                x11 = new X0((a) obj10);
                I10.Y(false);
            }
            int iHashCode = Long.hashCode(I10.f86140T);
            J0 j0T = I10.T();
            i iVarC = h.c(iVarE, I10);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar5 = InterfaceC5563g.a.f66767b;
            I10.G();
            if (I10.f86139S) {
                I10.H(aVar5);
            } else {
                I10.r();
            }
            H1.c(x11, InterfaceC5563g.a.f66771f, I10);
            H1.c(j0T, InterfaceC5563g.a.f66770e, I10);
            H1.a(I10, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(I10, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, I10);
            if (r12 == 0) {
                I10.P(-433557001);
                z13 = false;
                I10.Y(false);
            } else {
                z13 = false;
                I10.P(-291080374);
                r12.a(I10, 0);
                I10.Y(false);
                Unit unit = Unit.f62964a;
            }
            if (listComponent2 == null) {
                I10.P(-433506223);
            } else {
                I10.P(-433506222);
                C3007h.a(c7015c, listComponent2, I10, i31);
                Unit unit2 = Unit.f62964a;
            }
            I10.Y(z13);
            I10.Y(true);
        } else {
            I10.I();
        }
        S0 s0A0 = I10.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: b0.L
                @Override // p308oi.p
                public final Object invoke(Object obj11, Object obj12) {
                    ((Integer) obj12).getClass();
                    int iM = o.m(i13 | 1);
                    int iM2 = o.m(i14);
                    p290o0.i iVar3 = iVar2;
                    l lVar5 = lVar2;
                    S.c(iVar, c7015c, lVar, z10, map, x10, i10, z11, i11, i12, aVar, iVar3, lVar5, (InterfaceC6988n) obj11, iM, iM2);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ArrayList d(List list, a aVar) {
        X1 x10;
        if (!((Boolean) aVar.invoke()).booleanValue()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            p252m1.Z z10 = (p252m1.Z) list.get(i10);
            Object objD = z10.d();
            kotlin.jvm.internal.l.e(objD, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier");
            S1 s10 = ((Y1) objD).f34441a;
            p507z1.Q q2 = (p507z1.Q) s10.f34361a.f34376a.getValue();
            if (q2 == null) {
                x10 = new X1(0, 0, new Ua.Q(1));
            } else {
                C7015c.d dVarC = T1.c(s10.f34362b, q2);
                if (dVarC == null) {
                    x10 = new X1(0, 0, new Ua.S(2));
                } else {
                    O1.k kVarL = C0984b.l(q2.j(dVarC.f86358b, dVarC.f86359c).a());
                    x10 = new X1(kVarL.d(), kVarL.b(), new z(kVarL, 3));
                }
            }
            int i11 = x10.f34433a;
            int i12 = x10.f34434b;
            arrayList.add(new Pair(z10.z(O1.a.C0145a.b(i11, i11, i12, i12)), x10.f34435c));
        }
        return arrayList;
    }

    public static final i e(i iVar, C7015c c7015c, X x10, l lVar, int i10, boolean z10, int i11, int i12, f.a aVar, List list, l lVar2, p290o0.i iVar2, V0.C c10, l lVar3) {
        if (iVar2 == null) {
            return iVar.d1(i.a.f14365a).d1(new p290o0.n(c7015c, x10, aVar, lVar, i10, z10, i11, i12, list, lVar2, c10, lVar3));
        }
        return iVar.d1(iVar2.f66374e).d1(new p290o0.g(c7015c, x10, aVar, lVar, i10, z10, i11, i12, list, lVar2, iVar2, c10));
    }
}
