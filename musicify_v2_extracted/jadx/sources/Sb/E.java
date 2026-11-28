package Sb;

import S.C2104z0;
import V0.C2558y;
import android.view.View;
import com.apple.android.music.playback.BR;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import p252m1.C5467r0;
import p446w0.C6511v;
import p446w0.k6;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class E {
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:58:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:62:0x0126  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    public static final void a(final H0.h hVar, final List buttons, boolean z10, final p308oi.a aVar, final p308oi.l getToolbarHeight, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        boolean z11;
        boolean z12;
        boolean z13;
        Object objA;
        final boolean z14;
        p506z0.S0 s0A0;
        int i13;
        int i14;
        int i15 = 0;
        kotlin.jvm.internal.l.g(buttons, "buttons");
        kotlin.jvm.internal.l.g(getToolbarHeight, "getToolbarHeight");
        C6994q c6994qI = interfaceC6988n.i(-805030472);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(hVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(buttons) ? 32 : 16;
        }
        int i16 = i11 & 4;
        if (i16 == 0) {
            if ((i10 & BR.showDescription) == 0) {
                z11 = z10;
                i12 |= c6994qI.c(z11) ? 256 : 128;
            }
            if ((i10 & 3072) == 0) {
                if (c6994qI.C(aVar)) {
                    i14 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i14 = 1024;
                }
                i12 |= i14;
            }
            if ((i10 & 24576) == 0) {
                if (c6994qI.C(getToolbarHeight)) {
                    i13 = 16384;
                } else {
                    i13 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i13;
            }
            if ((i12 & 9363) == 9362 || !c6994qI.j()) {
                if (i16 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                float f10 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35835u;
                O0.i iVarJ = S.O0.j(O0.i.a.f14365a, f10, 0.0f, f10, 0.0f, 10);
                c6994qI.P(-1578316575);
                if ((57344 & i12) == 16384) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objA = c6994qI.A();
                if (z13 || objA == c0912a) {
                    objA = new C2305w(getToolbarHeight, i15);
                    c6994qI.t(objA);
                }
                c6994qI.Y(false);
                O0.i iVarA = C5467r0.a(iVarJ, (p308oi.l) objA);
                float f11 = k6.f79333a;
                WeakHashMap<View, S.w1> weakHashMap = S.w1.f18866x;
                C6511v.b(hVar, iVarA, H0.i.c(1613504126, true, new B(aVar, z12), c6994qI), H0.i.c(-1382065241, true, new C(buttons), c6994qI), 0.0f, new C2104z0(new S.k1(S.w1.a.c(c6994qI).f18873g, S.w1.a.c(c6994qI).f18868b), S.B1.f18556e | 16), k6.a(C2558y.f23310h, c6994qI), c6994qI, (i12 & 14) | 3456, 144);
                z14 = z12;
            } else {
                c6994qI.I();
                z14 = z11;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Sb.x
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        H0.h hVar2 = hVar;
                        p308oi.l lVar = getToolbarHeight;
                        E.a(hVar2, buttons, z14, aVar, lVar, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= BR.showDescription;
        z11 = z10;
        if ((i10 & 3072) == 0) {
            if (c6994qI.C(aVar)) {
                i14 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i14 = 1024;
            }
            i12 |= i14;
        }
        if ((i10 & 24576) == 0) {
            if (c6994qI.C(getToolbarHeight)) {
                i13 = 16384;
            } else {
                i13 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i13;
        }
        if ((i12 & 9363) == 9362) {
            if (i16 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
            float f12 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35835u;
            O0.i iVarJ2 = S.O0.j(O0.i.a.f14365a, f12, 0.0f, f12, 0.0f, 10);
            c6994qI.P(-1578316575);
            if ((57344 & i12) == 16384) {
                z13 = true;
            } else {
                z13 = false;
            }
            objA = c6994qI.A();
            if (z13) {
                objA = new C2305w(getToolbarHeight, i15);
                c6994qI.t(objA);
            } else {
                objA = new C2305w(getToolbarHeight, i15);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarA2 = C5467r0.a(iVarJ2, (p308oi.l) objA);
            float f13 = k6.f79333a;
            WeakHashMap<View, S.w1> weakHashMap2 = S.w1.f18866x;
            C6511v.b(hVar, iVarA2, H0.i.c(1613504126, true, new B(aVar, z12), c6994qI), H0.i.c(-1382065241, true, new C(buttons), c6994qI), 0.0f, new C2104z0(new S.k1(S.w1.a.c(c6994qI).f18873g, S.w1.a.c(c6994qI).f18868b), S.B1.f18556e | 16), k6.a(C2558y.f23310h, c6994qI), c6994qI, (i12 & 14) | 3456, 144);
            z14 = z12;
        } else {
            if (i16 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            InterfaceC6988n.a.C0912a c0912a3 = InterfaceC6988n.a.f86081a;
            float f14 = ((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35835u;
            O0.i iVarJ3 = S.O0.j(O0.i.a.f14365a, f14, 0.0f, f14, 0.0f, 10);
            c6994qI.P(-1578316575);
            if ((57344 & i12) == 16384) {
                z13 = true;
            } else {
                z13 = false;
            }
            objA = c6994qI.A();
            if (z13) {
                objA = new C2305w(getToolbarHeight, i15);
                c6994qI.t(objA);
            } else {
                objA = new C2305w(getToolbarHeight, i15);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            O0.i iVarA3 = C5467r0.a(iVarJ3, (p308oi.l) objA);
            float f15 = k6.f79333a;
            WeakHashMap<View, S.w1> weakHashMap3 = S.w1.f18866x;
            C6511v.b(hVar, iVarA3, H0.i.c(1613504126, true, new B(aVar, z12), c6994qI), H0.i.c(-1382065241, true, new C(buttons), c6994qI), 0.0f, new C2104z0(new S.k1(S.w1.a.c(c6994qI).f18873g, S.w1.a.c(c6994qI).f18868b), S.B1.f18556e | 16), k6.a(C2558y.f23310h, c6994qI), c6994qI, (i12 & 14) | 3456, 144);
            z14 = z12;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Sb.x
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar2 = hVar;
                    p308oi.l lVar = getToolbarHeight;
                    E.a(hVar2, buttons, z14, aVar, lVar, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final boolean z10, long j10, final p308oi.a onClick, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        long j11;
        final long j12;
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-1695533588);
        int i12 = i10 | (c6994qI.c(z10) ? 4 : 2) | 16 | (c6994qI.C(onClick) ? 256 : 128);
        if ((i12 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            j12 = j10;
        } else {
            c6994qI.z0();
            if ((i10 & 1) == 0 || c6994qI.g0()) {
                i11 = i12 & (-113);
                j11 = ((p036bc.a) c6994qI.y(Rb.n.f17009d)).l;
            } else {
                c6994qI.I();
                i11 = i12 & (-113);
                j11 = j10;
            }
            c6994qI.Z();
            C2208i.a(H0.i.c(2146708054, true, new D(j11, z10), c6994qI), onClick, false, 0L, c6994qI, ((i11 >> 3) & 112) | 6, 12);
            j12 = j11;
        }
        p506z0.S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(z10, j12, onClick, i10) { // from class: Sb.y

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f20563a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ long f20564b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f20565c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    long j13 = this.f20564b;
                    p308oi.a aVar = this.f20565c;
                    E.b(this.f20563a, j13, aVar, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
