package Sb;

import S.C2057e;
import S.C2099x;
import S.C2103z;
import X.C2677d;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class I4 {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19577a;

        static {
            int[] iArr = new int[W8.c.values().length];
            try {
                iArr[W8.c.f24804a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[W8.c.f24810d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19577a = iArr;
        }
    }

    public static final void a(O0.i iVar, final String str, U3 u9, final List entities, final W8.c gridStyle, int i10, boolean z10, boolean z11, boolean z12, String str2, Rb.A a10, p308oi.a aVar, final p308oi.q onLockupClicked, final p308oi.p onLockupLongClicked, boolean z13, InterfaceC6988n interfaceC6988n, final int i11, final int i12, final int i13) {
        O0.i iVar2;
        int i14;
        int i15;
        int i16;
        boolean z14;
        int i17;
        boolean z15;
        boolean z16;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        p308oi.a aVar2;
        Rb.A a11;
        p308oi.a aVar3;
        boolean z17;
        String str3;
        Rb.A a12;
        int i24;
        O0.i iVar3;
        U3 u10;
        U3 u11;
        boolean z18;
        C6994q c6994q;
        final int i25;
        final String str4;
        final boolean z19;
        final boolean z20;
        final boolean z21;
        final p308oi.a aVar4;
        final O0.i iVar4;
        final Rb.A a13;
        final boolean z22;
        final U3 u12;
        kotlin.jvm.internal.l.g(entities, "entities");
        kotlin.jvm.internal.l.g(gridStyle, "gridStyle");
        kotlin.jvm.internal.l.g(onLockupClicked, "onLockupClicked");
        kotlin.jvm.internal.l.g(onLockupLongClicked, "onLockupLongClicked");
        C6994q c6994qI = interfaceC6988n.i(-763184458);
        int i26 = i13 & 1;
        if (i26 != 0) {
            i14 = i11 | 6;
            iVar2 = iVar;
        } else {
            iVar2 = iVar;
            i14 = i11 | (c6994qI.O(iVar2) ? 4 : 2);
        }
        int i27 = i14 | (c6994qI.O(str) ? 32 : 16) | 1408;
        boolean zC = c6994qI.C(entities);
        int i28 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
        int i29 = i27 | (zC ? 16384 : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ);
        int i30 = i11 & 196608;
        int i31 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        if (i30 == 0) {
            i29 |= c6994qI.O(gridStyle) ? 131072 : 65536;
        }
        int i32 = i13 & 64;
        if (i32 != 0) {
            i16 = i29 | 1572864;
            i15 = i10;
        } else {
            i15 = i10;
            i16 = i29 | (c6994qI.e(i15) ? 1048576 : 524288);
        }
        int i33 = i13 & 128;
        if (i33 != 0) {
            i17 = i16 | 12582912;
            z14 = z10;
        } else {
            z14 = z10;
            i17 = i16 | (c6994qI.c(z14) ? 8388608 : 4194304);
        }
        if ((i11 & 100663296) == 0) {
            if ((i13 & 256) == 0) {
                z15 = z11;
                int i34 = c6994qI.c(z15) ? 67108864 : 33554432;
                i17 |= i34;
            } else {
                z15 = z11;
            }
            i17 |= i34;
        } else {
            z15 = z11;
        }
        int i35 = i13 & 512;
        if (i35 != 0) {
            i18 = i17 | com.google.android.exoplayer2.C.ENCODING_PCM_32BIT;
            z16 = z12;
        } else {
            z16 = z12;
            i18 = i17 | (c6994qI.c(z16) ? 536870912 : 268435456);
        }
        int i36 = i13 & 1024;
        if (i36 != 0) {
            i19 = 6;
        } else if ((i12 & 6) == 0) {
            i19 = i12 | (c6994qI.O(str2) ? 4 : 2);
        } else {
            i19 = i12;
        }
        int i37 = i13 & com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
        if (i37 != 0) {
            i20 = i19 | 48;
        } else {
            i20 = i19 | (c6994qI.O(a10) ? 32 : 16);
        }
        int i38 = i20;
        int i39 = i13 & 4096;
        if (i39 != 0) {
            i21 = i38 | BR.showDescription;
        } else {
            i21 = i38 | (c6994qI.C(aVar) ? 256 : 128);
        }
        int i40 = i21 | (c6994qI.C(onLockupClicked) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if (!c6994qI.C(onLockupLongClicked)) {
            i28 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        }
        int i41 = i40 | i28;
        int i42 = i13 & 32768;
        if (i42 != 0) {
            i22 = i41 | 196608;
        } else {
            if (c6994qI.c(z13)) {
                i31 = 131072;
            }
            i22 = i41 | i31;
        }
        if ((i18 & 306783379) == 306783378 && (i22 & 74899) == 74898 && c6994qI.j()) {
            c6994qI.I();
            aVar4 = aVar;
            z19 = z13;
            c6994q = c6994qI;
            z21 = z16;
            iVar4 = iVar2;
            z20 = z14;
            z22 = z15;
            str4 = str2;
            a13 = a10;
            i25 = i15;
            u12 = u9;
        } else {
            c6994qI.z0();
            int i43 = i11 & 1;
            O0.i.a aVar5 = O0.i.a.f14365a;
            if (i43 == 0 || c6994qI.g0()) {
                if (i26 != 0) {
                    iVar2 = aVar5;
                }
                U3 u3A = V3.a(c6994qI);
                int i44 = i18 & (-7169);
                if (i32 != 0) {
                    i15 = 1;
                }
                if (i33 != 0) {
                    z14 = false;
                }
                if ((i13 & 256) != 0) {
                    i23 = i18 & (-234888193);
                    z15 = z14;
                } else {
                    i23 = i44;
                }
                if (i35 != 0) {
                    z16 = false;
                }
                String str5 = i36 != 0 ? null : str2;
                if (i37 != 0) {
                    aVar2 = null;
                    a11 = new Rb.A((String) null, 3);
                } else {
                    aVar2 = null;
                    a11 = a10;
                }
                aVar3 = i39 != 0 ? aVar2 : aVar;
                z17 = i42 != 0 ? false : z13;
                str3 = str5;
                a12 = a11;
                i24 = i15;
                iVar3 = iVar2;
                u10 = u3A;
            } else {
                c6994qI.I();
                int i45 = i18 & (-7169);
                if ((i13 & 256) != 0) {
                    i45 = i18 & (-234888193);
                }
                a12 = a10;
                aVar3 = aVar;
                z17 = z13;
                i23 = i45;
                i24 = i15;
                z16 = z16;
                iVar3 = iVar2;
                z14 = z14;
                u10 = u9;
                str3 = str2;
            }
            c6994qI.Z();
            final int iCeil = (int) Math.ceil(entities.size() / i24);
            c6994qI.P(-1969982910);
            boolean zE = c6994qI.e(iCeil);
            Object objA = c6994qI.A();
            if (zE || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.a() { // from class: Sb.D4
                    @Override // p308oi.a
                    public final Object invoke() {
                        return Integer.valueOf(iCeil);
                    }
                };
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C2677d c2677dB = X.X.b((p308oi.a) objA, 0, c6994qI, 6);
            int i46 = (i23 >> 15) & 14;
            W8.e.f24820a.getClass();
            boolean z23 = z15;
            H4 h10 = new H4(W8.e.b(gridStyle, W8.d.Swiping, z23, c6994qI, i46 | 3120 | ((i23 >> 18) & 896), 0));
            c6994qI.P(-1969964351);
            int i47 = a.f19577a[gridStyle.ordinal()];
            int iC = (i47 == 1 || i47 == 2) ? W8.e.c(gridStyle, c6994qI, i46 | 48) : entities.size();
            c6994qI.Y(false);
            if (iC < 0) {
                R.d.a("pages should be greater than or equal to 0. You have used " + iC + '.');
            }
            O.v1 v1VarC = Eg.b.c(c2677dB, new X.O(iC), c6994qI, 0, 28);
            boolean z24 = entities.size() >= 6;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            p506z0.J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVar3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar6 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            U3 u13 = u10;
            if (c6994qI.f86139S) {
                c6994qI.H(aVar6);
            } else {
                c6994qI.r();
            }
            p506z0.H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            p506z0.H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            p506z0.H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            p506z0.H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            p506z0.H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(-1818976110);
            if (str != null) {
                z18 = true;
                Z3.a(S.O0.h(aVar5, ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 0.0f, 2), str, u13, aVar3 != null && z24, z24 ? aVar3 : null, c6994qI, i23 & 8176, 0);
                u11 = u13;
            } else {
                u11 = u13;
                z18 = true;
            }
            c6994qI.Y(false);
            c6994qI.P(-1818958712);
            float f10 = z14 ? 0 : ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35820e;
            c6994qI.Y(false);
            c6994qI.P(-1818952541);
            float f11 = z23 ? 0 : ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35820e;
            c6994qI.Y(false);
            c6994qI.P(-1818946657);
            float f12 = z16 ? 0 : ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b;
            c6994qI.Y(false);
            O0.i iVar5 = iVar3;
            int i48 = i24;
            String str6 = str3;
            boolean z25 = z18;
            boolean z26 = z17;
            c6994q = c6994qI;
            Rb.A a14 = a12;
            p506z0.F.a(Rb.n.f17019o.b(a12), H0.i.c(-611963540, z25, new G4(f12, c2677dB, h10, f11, v1VarC, entities, i48, str6, onLockupClicked, onLockupLongClicked, z26, f10), c6994q), c6994q, 56);
            c6994q.Y(z25);
            i25 = i48;
            str4 = str6;
            z19 = z26;
            z20 = z14;
            z21 = z16;
            aVar4 = aVar3;
            iVar4 = iVar5;
            a13 = a14;
            z22 = z23;
            u12 = u11;
        }
        p506z0.S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.E4
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i11 | 1);
                    int iM2 = com.apple.android.music.library3.librarypin.o.m(i12);
                    boolean z27 = z19;
                    int i49 = i13;
                    I4.a(iVar4, str, u12, entities, gridStyle, i25, z20, z22, z21, str4, a13, aVar4, onLockupClicked, onLockupLongClicked, z27, (InterfaceC6988n) obj, iM, iM2, i49);
                    return Unit.f62964a;
                }
            };
        }
    }
}
