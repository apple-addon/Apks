package Ck;

import O.D0;
import U.InterfaceC2404d;
import com.apple.android.music.library3.X0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n0 {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2384a;

        static {
            int[] iArr = new int[D0.values().length];
            try {
                iArr[D0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[D0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2384a = iArr;
        }
    }

    public static final void a(final InterfaceC2404d interfaceC2404d, final r0 state, final Integer num, O0.i iVar, boolean z10, final O0.i iVar2, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        H0.h hVar2;
        O0.i iVar3;
        boolean z11;
        O0.i iVarD1;
        boolean z12;
        O0.i iVarA;
        final boolean z13;
        final O0.i iVar4;
        boolean z14;
        O0.i iVarA2;
        kotlin.jvm.internal.l.g(interfaceC2404d, "<this>");
        kotlin.jvm.internal.l.g(state, "state");
        C6994q c6994qI = interfaceC6988n.i(1460064126);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(interfaceC2404d) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(state) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(num) ? 256 : 128;
        }
        int i12 = i11 | 27648;
        if ((196608 & i10) == 0) {
            i12 |= c6994qI.O(iVar2) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            hVar2 = hVar;
            i12 |= c6994qI.C(hVar2) ? 1048576 : 524288;
        } else {
            hVar2 = hVar;
        }
        if ((599187 & i12) == 599186 && c6994qI.j()) {
            c6994qI.I();
            iVar4 = iVar;
            z13 = z10;
        } else {
            c6994qI.z0();
            int i13 = i10 & 1;
            O0.i.a aVar = O0.i.a.f14365a;
            if (i13 == 0 || c6994qI.g0()) {
                iVar3 = aVar;
                z11 = true;
            } else {
                c6994qI.I();
                iVar3 = iVar;
                z11 = z10;
            }
            c6994qI.Z();
            c6994qI.P(-1662944388);
            int i14 = i12 & 112;
            boolean z15 = i14 == 32;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z15 || objA == c0912a) {
                objA = new h0(state, 0);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            p506z0.M mF = C4.f.f((p308oi.a) objA);
            p506z0.M mF2 = C4.f.f(new E(num, 0, state));
            if (((Boolean) mF2.getValue()).booleanValue()) {
                c6994qI.P(-11550209);
                O0.i iVarJ = X0.j(aVar);
                int i15 = a.f2384a[((D0) mF.getValue()).ordinal()];
                if (i15 == 1) {
                    c6994qI.P(-1662936154);
                    c6994qI.P(-1662935720);
                    boolean z16 = i14 == 32;
                    Object objA2 = c6994qI.A();
                    if (z16 || objA2 == c0912a) {
                        objA2 = new i0(state, 0);
                        c6994qI.t(objA2);
                    }
                    z14 = false;
                    c6994qI.Y(false);
                    iVarA2 = V0.L.a(aVar, (p308oi.l) objA2);
                    c6994qI.Y(false);
                } else {
                    if (i15 != 2) {
                        throw J3.A.a(-1662938162, c6994qI, false);
                    }
                    c6994qI.P(-1662931418);
                    c6994qI.P(-1662930984);
                    boolean z17 = i14 == 32;
                    Object objA3 = c6994qI.A();
                    if (z17 || objA3 == c0912a) {
                        objA3 = new j0(state, 0);
                        c6994qI.t(objA3);
                    }
                    z14 = false;
                    c6994qI.Y(false);
                    iVarA2 = V0.L.a(aVar, (p308oi.l) objA3);
                    c6994qI.Y(false);
                }
                iVarD1 = iVarJ.d1(iVarA2);
                c6994qI.Y(z14);
            } else if (num.equals(state.f2235s.getValue())) {
                c6994qI.P(-11093021);
                O0.i iVarJ2 = X0.j(aVar);
                int i16 = a.f2384a[((D0) mF.getValue()).ordinal()];
                if (i16 == 1) {
                    c6994qI.P(-1662921420);
                    c6994qI.P(-1662920986);
                    boolean z18 = i14 == 32;
                    Object objA4 = c6994qI.A();
                    if (z18 || objA4 == c0912a) {
                        objA4 = new k0(state, 0);
                        c6994qI.t(objA4);
                    }
                    z12 = false;
                    c6994qI.Y(false);
                    iVarA = V0.L.a(aVar, (p308oi.l) objA4);
                    c6994qI.Y(false);
                } else {
                    if (i16 != 2) {
                        throw J3.A.a(-1662923414, c6994qI, false);
                    }
                    c6994qI.P(-1662916236);
                    c6994qI.P(-1662915802);
                    boolean z19 = i14 == 32;
                    Object objA5 = c6994qI.A();
                    if (z19 || objA5 == c0912a) {
                        objA5 = new l0(state, 0);
                        c6994qI.t(objA5);
                    }
                    z12 = false;
                    c6994qI.Y(false);
                    iVarA = V0.L.a(aVar, (p308oi.l) objA5);
                    c6994qI.Y(false);
                }
                iVarD1 = iVarJ2.d1(iVarA);
                c6994qI.Y(z12);
            } else {
                c6994qI.P(-10663144);
                c6994qI.Y(false);
                iVarD1 = iVar2;
            }
            z13 = z11;
            C1040z.a(state, num, iVar3.d1(iVarD1), z13, ((Boolean) mF2.getValue()).booleanValue(), hVar2, c6994qI, (i12 >> 3) & 466046);
            iVar4 = iVar3;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ck.m0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    Integer num2 = num;
                    H0.h hVar3 = hVar;
                    n0.a(interfaceC2404d, state, num2, iVar4, z13, iVar2, hVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
