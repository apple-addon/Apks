package p024b0;

import E1.M;
import Nj.K;
import O0.c;
import O0.i;
import O1.h;
import S.C2062f1;
import S.C2076l;
import Sb.F5;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p311p0.C5627j;
import p311p0.r;
import p312p1.G0;
import p447w1.v;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: renamed from: b0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3004g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f34508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f34509b;

    static {
        float f10 = 25;
        f34508a = f10;
        f34509b = (f10 * 2.0f) / 2.4142137f;
    }

    public static final void a(final r rVar, final i iVar, final long j10, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        C6994q c6994qI = interfaceC6988n.i(1776202187);
        int i12 = (c6994qI.O(rVar) ? 4 : 2) | i10 | (c6994qI.O(iVar) ? 32 : 16);
        if ((i10 & BR.showDescription) == 0) {
            i12 |= ((i11 & 4) == 0 && c6994qI.f(j10)) ? 256 : 128;
        }
        if (c6994qI.s(i12 & 1, (i12 & BR.forceLyricsButtonEnabled) != 146)) {
            c6994qI.z0();
            if ((i10 & 1) != 0 && !c6994qI.g0()) {
                c6994qI.I();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            } else if ((i11 & 4) != 0) {
                i12 &= -897;
                j10 = 9205357640488583168L;
            }
            c6994qI.Z();
            int i13 = i12 & 14;
            boolean z10 = i13 == 4;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new F5(rVar, 2);
                c6994qI.t(objA);
            }
            final i iVarB = v.b(iVar, false, (l) objA);
            C5627j.a(rVar, c.a.f14340b, H0.i.c(-1653527038, true, new p() { // from class: b0.b
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        long j11 = j10;
                        i iVar2 = iVarB;
                        if (j11 != 9205357640488583168L) {
                            interfaceC6988n2.P(-1244013944);
                            i iVarM = C2062f1.m(iVar2, h.c(j11), h.b(j11), 0.0f, 0.0f, 12);
                            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14340b, false);
                            int iHashCode = Long.hashCode(interfaceC6988n2.m());
                            J0 j0Q = interfaceC6988n2.q();
                            i iVarC = O0.h.c(iVarM, interfaceC6988n2);
                            InterfaceC5563g.f66765I.getClass();
                            E.a aVar = InterfaceC5563g.a.f66767b;
                            if (interfaceC6988n2.k() == null) {
                                K.g();
                                throw null;
                            }
                            interfaceC6988n2.G();
                            if (interfaceC6988n2.g()) {
                                interfaceC6988n2.H(aVar);
                            } else {
                                interfaceC6988n2.r();
                            }
                            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                            C3004g.b(null, interfaceC6988n2, 0, 1);
                            interfaceC6988n2.u();
                            interfaceC6988n2.J();
                        } else {
                            interfaceC6988n2.P(-1243644858);
                            C3004g.b(iVar2, interfaceC6988n2, 0, 0);
                            interfaceC6988n2.J();
                        }
                    } else {
                        interfaceC6988n2.I();
                    }
                    return Unit.f62964a;
                }
            }, c6994qI), c6994qI, i13 | BR.textColorOverride);
        } else {
            c6994qI.I();
        }
        final long j11 = j10;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: b0.c
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    long j12 = j11;
                    C3004g.a(rVar, iVar, j12, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final i iVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(694251107);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        }
        if (c6994qI.s(i12 & 1, (i12 & 3) != 2)) {
            if (i13 != 0) {
                iVar = i.a.f14365a;
            }
            M.c(O0.h.a(C2062f1.p(iVar, f34509b, f34508a), G0.f67799a, new C2998e()), c6994qI);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, i11, iVar) { // from class: b0.d

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ i f34485a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f34486b;

                {
                    this.f34485a = iVar;
                    this.f34486b = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    C3004g.b(this.f34485a, (InterfaceC6988n) obj, iM, this.f34486b);
                    return Unit.f62964a;
                }
            };
        }
    }
}
