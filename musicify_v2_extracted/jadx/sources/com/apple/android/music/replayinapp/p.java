package com.apple.android.music.replayinapp;

import E1.M;
import K.U;
import Nj.G;
import S.C2062f1;
import S.O0;
import S.T0;
import U.C2403c;
import U.InterfaceC2404d;
import U.L;
import U.O;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.X0;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p446w0.S5;
import p447w1.H;
import p447w1.v;
import p456wa.B0;
import p456wa.u0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p506z0.V;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.replayinapp.ReplayTabBarKt$ReplayTabBar$1$1", f = "ReplayTabBar.kt", l = {33}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ L f48535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f48536c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(L l, int i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f48535b = l;
            this.f48536c = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f48535b, this.f48536c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48534a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                float f10 = u0.f82183a;
                int i11 = this.f48536c - 2;
                if (i11 < 0) {
                    i11 = 0;
                }
                this.f48534a = 1;
                if (L.f(this.f48535b, i11, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.l<p447w1.L, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ B0 f48537a;

        public b(B0 b10) {
            this.f48537a = b10;
        }

        @Override // p308oi.l
        public final Unit invoke(p447w1.L l) {
            p447w1.L semantics = l;
            kotlin.jvm.internal.l.g(semantics, "$this$semantics");
            H.h(this.f48537a.a(), semantics);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.a<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<B0, Unit> f48538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ B0 f48539b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(p308oi.l<? super B0, Unit> lVar, B0 b10) {
            this.f48538a = lVar;
            this.f48539b = b10;
        }

        @Override // p308oi.a
        public final Unit invoke() {
            this.f48538a.invoke(this.f48539b);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.l<Integer, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f48540a;

        public d(List list) {
            this.f48540a = list;
        }

        @Override // p308oi.l
        public final Object invoke(Integer num) {
            this.f48540a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f48541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ B0 f48542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l f48543c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ r.c f48544d;

        public e(List list, B0 b10, p308oi.l lVar, r.c cVar) {
            this.f48541a = list;
            this.f48542b = b10;
            this.f48543c = lVar;
            this.f48544d = cVar;
        }

        @Override // p308oi.r
        public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
            int i10;
            long j10;
            InterfaceC2404d interfaceC2404d2 = interfaceC2404d;
            int iIntValue = num.intValue();
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue2 = num2.intValue();
            if ((iIntValue2 & 6) == 0) {
                i10 = (interfaceC6988n2.O(interfaceC2404d2) ? 4 : 2) | iIntValue2;
            } else {
                i10 = iIntValue2;
            }
            if ((iIntValue2 & 48) == 0) {
                i10 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
            }
            if (interfaceC6988n2.s(i10 & 1, (i10 & BR.forceLyricsButtonEnabled) != 146)) {
                B0 b10 = (B0) this.f48541a.get(iIntValue);
                interfaceC6988n2.P(1671449997);
                boolean zC = kotlin.jvm.internal.l.c(this.f48542b, b10);
                String displayName = b10.getDisplayName();
                O0.i.a aVar = O0.i.a.f14365a;
                interfaceC6988n2.P(331016644);
                boolean zC2 = interfaceC6988n2.C(b10);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC2 || objA == c0912a) {
                    objA = new b(b10);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                O0.i iVarB = v.b(aVar, false, (p308oi.l) objA);
                interfaceC6988n2.P(331022123);
                Object objA2 = interfaceC6988n2.A();
                if (objA2 == c0912a) {
                    objA2 = H4.b.b(interfaceC6988n2);
                }
                Q.k kVar = (Q.k) objA2;
                interfaceC6988n2.J();
                interfaceC6988n2.P(331025542);
                p308oi.l lVar = this.f48543c;
                boolean zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.C(b10);
                Object objA3 = interfaceC6988n2.A();
                if (zO || objA3 == c0912a) {
                    objA3 = new c(lVar, b10);
                    interfaceC6988n2.t(objA3);
                }
                interfaceC6988n2.J();
                O0.i iVarB2 = U.b(iVarB, kVar, null, false, null, (p308oi.a) objA3, 28);
                X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35710n.d(interfaceC6988n2);
                if (zC) {
                    interfaceC6988n2.P(1672059797);
                    j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z;
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(1672138444);
                    j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35614A;
                    interfaceC6988n2.J();
                }
                S5.b(displayName, iVarB2, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, xD, interfaceC6988n2, 0, 24576, 114680);
                interfaceC6988n2.P(331039190);
                if (iIntValue < p042bi.o.s(this.f48544d.f48547a)) {
                    M.c(C2062f1.s(aVar, u0.f82183a), interfaceC6988n2);
                }
                interfaceC6988n2.J();
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    public static final void a(r.c tabBarUiState, B0 selectedTab, p308oi.l<? super B0, Unit> onTabSelected, InterfaceC6988n interfaceC6988n, int i10) {
        kotlin.jvm.internal.l.g(tabBarUiState, "tabBarUiState");
        kotlin.jvm.internal.l.g(selectedTab, "selectedTab");
        kotlin.jvm.internal.l.g(onTabSelected, "onTabSelected");
        C6994q c6994qI = interfaceC6988n.i(1953485674);
        int i11 = (c6994qI.C(tabBarUiState) ? 4 : 2) | i10 | (c6994qI.O(selectedTab) ? 32 : 16) | (c6994qI.C(onTabSelected) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            int iIndexOf = tabBarUiState.f48547a.indexOf(selectedTab);
            L lA = O.a(iIndexOf, c6994qI, 2);
            String id2 = selectedTab.getId();
            c6994qI.P(99012580);
            boolean zO = c6994qI.O(lA) | c6994qI.e(iIndexOf);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new a(lA, iIndexOf, null);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            V.g(id2, (p308oi.p) objA, c6994qI);
            T0 t0A = O0.a(((p036bc.l) c6994qI.y(Rb.n.f17008c)).f35817b, 2);
            c6994qI.P(99022257);
            boolean zC = ((i11 & 112) == 32) | c6994qI.C(tabBarUiState) | ((i11 & 896) == 256);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new com.apple.android.music.collection.mediaapi.fragment.O0(tabBarUiState, selectedTab, onTabSelected, 1);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            C2403c.b(null, lA, t0A, null, null, null, false, null, (p308oi.l) objA2, c6994qI, 0, 505);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new X0(tabBarUiState, selectedTab, onTabSelected, i10);
        }
    }
}
