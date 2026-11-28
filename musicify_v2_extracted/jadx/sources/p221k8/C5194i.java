package p221k8;

import Gj.f;
import J3.A;
import O0.h;
import O0.i;
import Rb.n;
import S.C2076l;
import S.T0;
import Sb.C2189f1;
import Sb.C2298v;
import Sb.E1;
import U.C2403c;
import U.L;
import U.O;
import com.apple.android.music.collection.mediaapi.viewmodel.B;
import com.apple.android.music.concerts.c;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p033b9.C3099m;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p506z0.C6994q;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: renamed from: k8.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5194i {
    public static final void a(final c uiState, final q onLockupClicked, final q onLockupLongClicked, final Object obj, InterfaceC6988n interfaceC6988n, final int i10) {
        C5525w c5525w;
        l.g(uiState, "uiState");
        l.g(onLockupClicked, "onLockupClicked");
        l.g(onLockupLongClicked, "onLockupLongClicked");
        C6994q c6994qI = interfaceC6988n.i(1757154581);
        int i11 = i10 | (c6994qI.O(uiState) ? 4 : 2) | (c6994qI.C(onLockupClicked) ? 32 : 16) | (c6994qI.C(onLockupLongClicked) ? 256 : 128) | (c6994qI.C(obj) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Unit unit = Unit.f62964a;
            c6994qI.P(-1178125418);
            boolean zC = c6994qI.C(obj);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new C3099m(obj, 8);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            V.c(unit, (p308oi.l) objA, c6994qI);
            i.a aVar = i.a.f14365a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C5525w c5525wM = f.m(c6994qI);
            if (uiState instanceof c.b) {
                c6994qI.P(-2142030107);
                E1.a(null, c6994qI, 0, 1);
                c6994qI.Y(false);
            } else {
                if (uiState instanceof c.a) {
                    c6994qI.P(-2141923591);
                    C2189f1.d(((c.a) uiState).f42875a, null, c6994qI, 0, 2);
                    c6994qI.Y(false);
                } else {
                    if (!(uiState instanceof c.C0512c)) {
                        throw A.a(-1731664229, c6994qI, false);
                    }
                    c6994qI.P(-2141699399);
                    L lA = O.a(0, c6994qI, 3);
                    C2298v.f20504a.getClass();
                    T0 t0E = C2298v.e(false, 0.0f, c6994qI, BR.showDescription, 3);
                    i iVarB = ExtensionsKt.b(f.k(aVar, c5525wM, 0.0f, 6), "artist_concert_room_screen", c6994qI);
                    float f10 = t0E.f18671c + C5197j.f62388a;
                    p506z0.E1 e10 = n.f17008c;
                    T0 t9 = new T0(((p036bc.l) c6994qI.y(e10)).f35817b, f10, ((p036bc.l) c6994qI.y(e10)).f35817b, t0E.f18673e);
                    c6994qI.P(-1731620574);
                    boolean z10 = ((i11 & 896) == 256) | ((i11 & 14) == 4) | ((i11 & 112) == 32);
                    Object objA2 = c6994qI.A();
                    if (z10 || objA2 == c0912a) {
                        objA2 = new B(uiState, onLockupClicked, onLockupLongClicked, 1);
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    c5525w = c5525wM;
                    C2403c.a(iVarB, lA, t9, null, null, null, false, null, (p308oi.l) objA2, c6994qI, 0, 504);
                    c6994qI.Y(false);
                }
                F.a(n.f17007b.b(c5525w), C5200k.f62401b, c6994qI, 56);
                c6994qI.Y(true);
            }
            c5525w = c5525wM;
            F.a(n.f17007b.b(c5525w), C5200k.f62401b, c6994qI, 56);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(onLockupClicked, onLockupLongClicked, obj, i10) { // from class: k8.d

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ q f62337b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ q f62338c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Object f62339d;

                @Override // p308oi.p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM = o.m(1);
                    q qVar = this.f62338c;
                    Object obj4 = this.f62339d;
                    C5194i.a(this.f62336a, this.f62337b, qVar, obj4, (InterfaceC6988n) obj2, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
