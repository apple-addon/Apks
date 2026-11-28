package p011a9;

import E1.M;
import K.U;
import K1.h;
import Kf.f;
import O0.i;
import Rb.n;
import S.C2062f1;
import S.O0;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p036bc.g;
import p308oi.a;
import p308oi.p;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class o {
    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d A[PHI: r1 r3
      0x009d: PHI (r1v16 int) = (r1v9 int), (r1v9 int), (r1v17 int) binds: [B:57:0x00a7, B:51:0x0099, B:52:0x009b] A[DONT_GENERATE, DONT_INLINE]
      0x009d: PHI (r3v23 boolean) = (r3v3 boolean), (r3v2 boolean), (r3v2 boolean) binds: [B:57:0x00a7, B:51:0x0099, B:52:0x009b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:64:0x0108  */
    /* JADX WARN: Code duplicated, block: B:66:0x011d  */
    /* JADX WARN: Code duplicated, block: B:70:0x016c  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public static final void a(final String title, boolean z10, int i10, final a<Unit> onClick, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        boolean z11;
        int i14;
        int i15;
        int i16;
        boolean z12;
        i iVarC;
        long j10;
        C6994q c6994q;
        final boolean z13;
        final int i17;
        S0 s0A0;
        int i18;
        l.g(title, "title");
        l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(396618921);
        if ((i11 & 6) == 0) {
            i13 = (c6994qI.O(title) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i19 = i12 & 2;
        if (i19 == 0) {
            if ((i11 & 48) == 0) {
                z11 = z10;
                i13 |= c6994qI.c(z11) ? 32 : 16;
            }
            if ((i11 & BR.showDescription) == 0) {
                if ((i12 & 4) == 0) {
                    i14 = i10;
                    int i20 = c6994qI.e(i14) ? 256 : 128;
                    i13 |= i20;
                } else {
                    i14 = i10;
                }
                i13 |= i20;
            } else {
                i14 = i10;
            }
            if ((i11 & 3072) == 0) {
                if (c6994qI.C(onClick)) {
                    i18 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i18 = 1024;
                }
                i13 |= i18;
            }
            if ((i13 & 1171) == 1170 || !c6994qI.j()) {
                c6994qI.z0();
                if ((i11 & 1) != 0 || c6994qI.g0()) {
                    if (i19 != 0) {
                        z11 = true;
                    }
                    if ((i12 & 4) != 0) {
                        i15 = i13 & (-897);
                        i16 = 3;
                        z12 = z11;
                    }
                    c6994qI.Z();
                    iVarC = i.a.f14365a;
                    i iVarF = f.f(O0.j(C2062f1.e(iVarC, 1.0f), 0.0f, M.f(c6994qI, R.dimen.default_padding), 0.0f, 0.0f, 13), ((p036bc.f) c6994qI.y(n.f17011f)).f35684i);
                    if (z12) {
                        iVarC = U.c(iVarC, false, null, null, onClick, 15);
                    }
                    i iVarH = O0.h(iVarF.d1(iVarC), 0.0f, M.f(c6994qI, R.dimen.settings_list_item_vertical_padding), 1);
                    X xD = ((g) c6994qI.y(n.f17010e)).f35710n.d(c6994qI);
                    if (z12) {
                        c6994qI.P(911787123);
                        j10 = ((p036bc.a) c6994qI.y(n.f17009d)).f35623J;
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(911852750);
                        j10 = ((p036bc.a) c6994qI.y(n.f17009d)).f35616C;
                        c6994qI.Y(false);
                    }
                    c6994q = c6994qI;
                    S5.b(title, iVarH, j10, 0L, null, null, null, 0L, null, new h(i16), 0L, 0, false, 0, 0, null, xD, c6994q, i15 & 14, (i15 >> 6) & 14, 130040);
                    z13 = z12;
                    i17 = i16;
                } else {
                    c6994qI.I();
                    if ((i12 & 4) != 0) {
                        i13 &= -897;
                    }
                }
                i15 = i13;
                z12 = z11;
                i16 = i14;
                c6994qI.Z();
                iVarC = i.a.f14365a;
                i iVarF2 = f.f(O0.j(C2062f1.e(iVarC, 1.0f), 0.0f, M.f(c6994qI, R.dimen.default_padding), 0.0f, 0.0f, 13), ((p036bc.f) c6994qI.y(n.f17011f)).f35684i);
                if (z12) {
                    iVarC = U.c(iVarC, false, null, null, onClick, 15);
                }
                i iVarH2 = O0.h(iVarF2.d1(iVarC), 0.0f, M.f(c6994qI, R.dimen.settings_list_item_vertical_padding), 1);
                X xD2 = ((g) c6994qI.y(n.f17010e)).f35710n.d(c6994qI);
                if (z12) {
                    c6994qI.P(911787123);
                    j10 = ((p036bc.a) c6994qI.y(n.f17009d)).f35623J;
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(911852750);
                    j10 = ((p036bc.a) c6994qI.y(n.f17009d)).f35616C;
                    c6994qI.Y(false);
                }
                c6994q = c6994qI;
                S5.b(title, iVarH2, j10, 0L, null, null, null, 0L, null, new h(i16), 0L, 0, false, 0, 0, null, xD2, c6994q, i15 & 14, (i15 >> 6) & 14, 130040);
                z13 = z12;
                i17 = i16;
            } else {
                c6994qI.I();
                z13 = z11;
                i17 = i14;
                c6994q = c6994qI;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p() { // from class: a9.n
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i11 | 1);
                        a aVar = onClick;
                        o.a(title, z13, i17, aVar, (InterfaceC6988n) obj, iM, i12);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i13 |= 48;
        z11 = z10;
        if ((i11 & BR.showDescription) == 0) {
            if ((i12 & 4) == 0) {
                i14 = i10;
                if (c6994qI.e(i14)) {
                }
                i13 |= i20;
            } else {
                i14 = i10;
            }
            i13 |= i20;
        } else {
            i14 = i10;
        }
        if ((i11 & 3072) == 0) {
            if (c6994qI.C(onClick)) {
                i18 = C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i18 = 1024;
            }
            i13 |= i18;
        }
        if ((i13 & 1171) == 1170) {
            c6994qI.z0();
            if ((i11 & 1) != 0) {
                if (i19 != 0) {
                    z11 = true;
                }
                if ((i12 & 4) != 0) {
                    i15 = i13 & (-897);
                    i16 = 3;
                    z12 = z11;
                } else {
                    i15 = i13;
                    z12 = z11;
                    i16 = i14;
                }
            } else {
                if (i19 != 0) {
                    z11 = true;
                }
                if ((i12 & 4) != 0) {
                    i15 = i13 & (-897);
                    i16 = 3;
                    z12 = z11;
                } else {
                    i15 = i13;
                    z12 = z11;
                    i16 = i14;
                }
            }
            c6994qI.Z();
            iVarC = i.a.f14365a;
            i iVarF3 = f.f(O0.j(C2062f1.e(iVarC, 1.0f), 0.0f, M.f(c6994qI, R.dimen.default_padding), 0.0f, 0.0f, 13), ((p036bc.f) c6994qI.y(n.f17011f)).f35684i);
            if (z12) {
                iVarC = U.c(iVarC, false, null, null, onClick, 15);
            }
            i iVarH3 = O0.h(iVarF3.d1(iVarC), 0.0f, M.f(c6994qI, R.dimen.settings_list_item_vertical_padding), 1);
            X xD3 = ((g) c6994qI.y(n.f17010e)).f35710n.d(c6994qI);
            if (z12) {
                c6994qI.P(911787123);
                j10 = ((p036bc.a) c6994qI.y(n.f17009d)).f35623J;
                c6994qI.Y(false);
            } else {
                c6994qI.P(911852750);
                j10 = ((p036bc.a) c6994qI.y(n.f17009d)).f35616C;
                c6994qI.Y(false);
            }
            c6994q = c6994qI;
            S5.b(title, iVarH3, j10, 0L, null, null, null, 0L, null, new h(i16), 0L, 0, false, 0, 0, null, xD3, c6994q, i15 & 14, (i15 >> 6) & 14, 130040);
            z13 = z12;
            i17 = i16;
        } else {
            c6994qI.z0();
            if ((i11 & 1) != 0) {
                if (i19 != 0) {
                    z11 = true;
                }
                if ((i12 & 4) != 0) {
                    i15 = i13 & (-897);
                    i16 = 3;
                    z12 = z11;
                } else {
                    i15 = i13;
                    z12 = z11;
                    i16 = i14;
                }
            } else {
                if (i19 != 0) {
                    z11 = true;
                }
                if ((i12 & 4) != 0) {
                    i15 = i13 & (-897);
                    i16 = 3;
                    z12 = z11;
                } else {
                    i15 = i13;
                    z12 = z11;
                    i16 = i14;
                }
            }
            c6994qI.Z();
            iVarC = i.a.f14365a;
            i iVarF4 = f.f(O0.j(C2062f1.e(iVarC, 1.0f), 0.0f, M.f(c6994qI, R.dimen.default_padding), 0.0f, 0.0f, 13), ((p036bc.f) c6994qI.y(n.f17011f)).f35684i);
            if (z12) {
                iVarC = U.c(iVarC, false, null, null, onClick, 15);
            }
            i iVarH4 = O0.h(iVarF4.d1(iVarC), 0.0f, M.f(c6994qI, R.dimen.settings_list_item_vertical_padding), 1);
            X xD4 = ((g) c6994qI.y(n.f17010e)).f35710n.d(c6994qI);
            if (z12) {
                c6994qI.P(911787123);
                j10 = ((p036bc.a) c6994qI.y(n.f17009d)).f35623J;
                c6994qI.Y(false);
            } else {
                c6994qI.P(911852750);
                j10 = ((p036bc.a) c6994qI.y(n.f17009d)).f35616C;
                c6994qI.Y(false);
            }
            c6994q = c6994qI;
            S5.b(title, iVarH4, j10, 0L, null, null, null, 0L, null, new h(i16), 0L, 0, false, 0, 0, null, xD4, c6994q, i15 & 14, (i15 >> 6) & 14, 130040);
            z13 = z12;
            i17 = i16;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: a9.n
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    a aVar = onClick;
                    o.a(title, z13, i17, aVar, (InterfaceC6988n) obj, iM, i12);
                    return Unit.f62964a;
                }
            };
        }
    }
}
