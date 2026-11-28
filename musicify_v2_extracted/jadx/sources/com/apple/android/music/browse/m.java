package com.apple.android.music.browse;

import Ba.F;
import I.B0;
import Nj.G;
import S.C2062f1;
import S.O0;
import S.T0;
import S.u1;
import Sa.C2135i;
import U.E;
import V0.C2558y;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.model.Link;
import com.apple.android.music.playback.BR;
import com.apple.android.music.ui.modal.C4132x0;
import com.apple.android.music.ui.modal.H;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p446w0.C6461n4;
import p446w0.N2;
import p446w0.S5;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f38382a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0 f38383b = C4.f.h(Boolean.FALSE);

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.browse.TopChartsAppBarInitializer$ChartGenreBottomSheetContextMenu$dismissBottomSheet$1$1$1", f = "TopChartsAppBarInitializer.kt", l = {95}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C6461n4 f38385b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6461n4 c6461n4, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f38385b = c6461n4;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f38385b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f38384a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f38384a = 1;
                if (this.f38385b.c(this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(final p308oi.l<? super Link, Unit> lVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        S0 s0A0;
        int i11 = 4;
        C6994q c6994qI = interfaceC6988n.i(-1996113913);
        int i12 = (c6994qI.C(lVar) ? 4 : 2) | i10;
        if ((i12 & 19) != 18 || !c6994qI.j()) {
            g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final TopChartViewModel topChartViewModel = (TopChartViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(TopChartViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            C6461n4 c6461n4F = N2.f(false, c6994qI, 0, 3);
            if (((Boolean) f38383b.getValue()).booleanValue()) {
                Object objA = c6994qI.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    S s10 = V.f85954a;
                    objA = B0.f(c6994qI.p(), c6994qI);
                }
                G g10 = (G) objA;
                c6994qI.P(-1805951975);
                Object objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = new F(g10, i11, c6461n4F);
                    c6994qI.t(objA2);
                }
                final p308oi.a aVar = (p308oi.a) objA2;
                c6994qI.Y(false);
                T0 t0A = O0.a(((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 2);
                float f10 = com.apple.android.music.browse.a.f38360a;
                long j10 = C2558y.f23310h;
                c6994qI.P(-1805912373);
                Object objA3 = c6994qI.A();
                if (objA3 == c0912a) {
                    objA3 = new C2135i(2);
                    c6994qI.t(objA3);
                }
                p308oi.a aVar2 = (p308oi.a) objA3;
                c6994qI.Y(false);
                c6994qI.P(-1805926330);
                boolean zC = ((i12 & 14) == 4) | c6994qI.C(topChartViewModel);
                Object objA4 = c6994qI.A();
                if (zC || objA4 == c0912a) {
                    objA4 = new p308oi.l() { // from class: com.apple.android.music.browse.j
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            E LazyColumnBottomSheet = (E) obj;
                            kotlin.jvm.internal.l.g(LazyColumnBottomSheet, "$this$LazyColumnBottomSheet");
                            TopChartViewModel topChartViewModel2 = topChartViewModel;
                            List<Link> chartGenreList = topChartViewModel2.getChartGenreList();
                            kotlin.jvm.internal.l.f(chartGenreList, "getChartGenreList(...)");
                            Link selectedChartGenre = topChartViewModel2.getSelectedChartGenre();
                            kotlin.jvm.internal.l.f(selectedChartGenre, "getSelectedChartGenre(...)");
                            E.d(LazyColumnBottomSheet, chartGenreList.size(), new Ac.a(chartGenreList, 3), new H0.h(-1973618397, new n(chartGenreList, new u1(lVar, 1, aVar), selectedChartGenre), true), 4);
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA4);
                }
                c6994qI.Y(false);
                c6994q = c6994qI;
                C4132x0.a(null, t0A, f10, j10, 0L, 0.0f, c6461n4F, aVar2, null, (p308oi.l) objA4, b.f38362b, c6994q, 12586368, BR.notes);
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new k(this, lVar, i10, 0);
            }
        }
        c6994qI.I();
        c6994q = c6994qI;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new k(this, lVar, i10, 0);
        }
    }

    public final void b(InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(1497185603);
        if ((i10 & 1) == 0 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994q = c6994qI;
            S5.b(O1.q.s(c6994qI, R.string.genres), O0.h(C2062f1.e(O0.i.a.f14365a, 1.0f), 0.0f, H.f50680a, 1), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(3), 0L, 0, false, 0, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35707j.d(c6994qI), c6994q, 48, 0, 130040);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new i(this, i10);
        }
    }
}
