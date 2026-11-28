package p221k8;

import F3.m;
import I.W0;
import J3.C1366x;
import O0.c;
import O0.e;
import O0.h;
import O0.i;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.D0;
import Sb.F0;
import V0.A;
import V0.B;
import V0.C2558y;
import V0.L;
import android.os.Build;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.F;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p252m1.InterfaceC5434a0;
import p258m7.f;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p393t3.b;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.Q;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: renamed from: k8.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5226t {
    public static final void a(final int i10, final int i11, i iVar, final String str, final String str2, InterfaceC6988n interfaceC6988n) {
        i iVar2;
        int i12;
        Pair pair;
        C6994q c6994q;
        boolean z10;
        boolean z11;
        final i iVar3;
        C6994q c6994qI = interfaceC6988n.i(279893715);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            iVar2 = iVar;
        } else {
            iVar2 = iVar;
            i12 = i10 | (c6994qI.O(iVar2) ? 4 : 2);
        }
        int i14 = i12 | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(str2) ? 256 : 128);
        if ((i14 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
            iVar3 = iVar2;
        } else {
            i.a aVar = i.a.f14365a;
            if (i13 != 0) {
                iVar2 = aVar;
            }
            c6994qI.P(-1473390599);
            if (str != null) {
                pair = new Pair(new C2558y(m.c(F.o(str))), Float.valueOf(((float) p272n2.a.e(F.o(str))) * 0.4f));
            } else {
                pair = new Pair(new C2558y(((p036bc.a) c6994qI.y(n.f17009d)).f35658p), Float.valueOf(0.0f));
            }
            c6994qI.Y(false);
            final long j10 = ((C2558y) pair.component1()).f23313a;
            final float fFloatValue = ((Number) pair.component2()).floatValue();
            i iVarB = ExtensionsKt.b(C2062f1.d(aVar, 1.0f).d1(iVar2), "concert_details_background", c6994qI);
            e eVar = c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            i iVar4 = iVar2;
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, c6994qI);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar2, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) b.a(G.f62970a.b(FloatingElementsViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            C2558y c2558y = new C2558y(j10);
            Float fValueOf = Float.valueOf(fFloatValue);
            c6994qI.P(501511861);
            boolean zC = c6994qI.C(floatingElementsViewModel) | c6994qI.d(fFloatValue) | c6994qI.f(j10);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new l() { // from class: k8.q
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        S DisposableEffect = (S) obj;
                        kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                        int i15 = f.f65148k;
                        int iL = m.L(m.A(C2558y.b(C2558y.f23304b, fFloatValue), j10));
                        p258m7.c.f65114g.getClass();
                        floatingElementsViewModel.propagate(new f(m7.c.a.b(iL, null), iL, iL, iL, 0));
                        return new C5226t.a();
                    }
                };
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            V.a(c2558y, fValueOf, (l) objA, c6994qI);
            i iVarD = C2062f1.d(aVar, 1.0f);
            c6994qI.P(501525148);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new W0(7);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            i iVarA = L.a(iVarD, (l) objA2);
            c6994qI.P(501528281);
            boolean zF = c6994qI.f(j10) | c6994qI.d(fFloatValue);
            Object objA3 = c6994qI.A();
            if (zF || objA3 == c0912a) {
                objA3 = new l() { // from class: k8.r
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        X0.e Canvas = (X0.e) obj;
                        kotlin.jvm.internal.l.g(Canvas, "$this$Canvas");
                        X0.e.u1(Canvas, j10, 0L, 0L, 0.0f, 0, 126);
                        X0.e.u1(Canvas, C2558y.f23304b, 0L, 0L, fFloatValue, 16, 54);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            H1.n.c(iVarA, (l) objA3, c6994qI, 6);
            c6994qI.P(501536206);
            if (Build.VERSION.SDK_INT >= 31) {
                float[] fArrA = A.a();
                A.b(1.4f, fArrA);
                i iVarD2 = C2062f1.d(aVar, 1.0f);
                float f10 = C5229u.f62529b;
                i iVarB2 = F2.a.b(iVarD2, f10, f10, null);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, false);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                J0 j0T2 = c6994qI.T();
                i iVarC2 = h.c(iVarB2, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar2);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D2, cVar, c6994qI);
                H1.c(j0T2, eVar2, c6994qI);
                C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
                H1.c(iVarC2, dVar, c6994qI);
                int i15 = (i14 & 896) | 54;
                z10 = true;
                z11 = false;
                F0.a(R6.b.d(D0.c(C2062f1.k(aVar, C5229u.f62530c), 0.0f, C5229u.f62528a, 1), 0.2f), 1.0f, str2, p199j7.a.SPECIFIC_RECTANGLE.a(), null, null, null, new B(fArrA), 0, Bd.c.l(new p238l6.a()), null, null, null, c6994qI, i15, 0, 7536);
                c6994q = c6994qI;
                c6994q.Y(true);
            } else {
                c6994q = c6994qI;
                z10 = true;
                z11 = false;
            }
            c6994q.Y(z11);
            c6994q.Y(z10);
            iVar3 = iVar4;
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(i10, i11, iVar3, str, str2) { // from class: k8.s

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ i f62510a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f62511b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f62512c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f62513d;

                {
                    this.f62510a = iVar3;
                    this.f62511b = str;
                    this.f62512c = str2;
                    this.f62513d = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    String str3 = this.f62512c;
                    C5226t.a(iM, this.f62513d, this.f62510a, this.f62511b, str3, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: k8.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Q {
        @Override // p506z0.Q
        public final void dispose() {
        }
    }
}
