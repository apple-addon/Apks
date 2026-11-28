package com.apple.android.music.newtab;

import Ba.C;
import C3.C0993k;
import J3.A;
import Nj.G;
import O0.h;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Rb.I;
import Rb.n;
import S.C2062f1;
import S.C2076l;
import S.O0;
import S.T0;
import Sb.C2185e4;
import Sb.C2189f1;
import Sb.C2192f4;
import Sb.C2298v;
import Sb.T3;
import U.C2403c;
import U.InterfaceC2404d;
import U.L;
import U.O;
import Zb.g;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.i;
import p202ja.a1;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p446w0.k6;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabScreenKt$NewTabScreen$1$1$1", f = "NewTabScreen.kt", l = {94}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1832g<Unit> f45668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ L f45669c;

        /* JADX INFO: renamed from: com.apple.android.music.newtab.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0547a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ L f45670a;

            public C0547a(L l) {
                this.f45670a = l;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object objF = L.f(this.f45670a, 0, continuation);
                return objF == p129fi.a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC1832g<Unit> interfaceC1832g, L l, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f45668b = interfaceC1832g;
            this.f45669c = l;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f45668b, this.f45669c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f45667a;
            if (i10 == 0) {
                r.b(obj);
                C0547a c0547a = new C0547a(this.f45669c);
                this.f45667a = 1;
                if (this.f45668b.collect(c0547a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f45671a;

        public b(p308oi.a<Unit> aVar) {
            this.f45671a = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            String strB;
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                interfaceC6988n2.P(74679539);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    a1.f60659a.getClass();
                    objA = a1.j().c(a1.f60678u, Boolean.TRUE);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                InterfaceC7000t0 interfaceC7000t0B = p333q3.b.b((InterfaceC1832g) objA, Boolean.TRUE, interfaceC6988n2, 48);
                interfaceC6988n2.P(74686134);
                Object objA2 = interfaceC6988n2.A();
                if (objA2 == c0912a) {
                    a1.f60659a.getClass();
                    objA2 = a1.j().c(a1.f60675r, "");
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                InterfaceC7000t0 interfaceC7000t0B2 = p333q3.b.b((InterfaceC1832g) objA2, "", interfaceC6988n2, 48);
                if (((Boolean) interfaceC7000t0B.getValue()).booleanValue()) {
                    strB = C0993k.b(interfaceC6988n2, -1979295938, R.string.default_welcome_button, interfaceC6988n2);
                } else {
                    interfaceC6988n2.P(-1979456456);
                    strB = (String) interfaceC7000t0B2.getValue();
                    if (strB.length() == 0) {
                        strB = O1.q.s(interfaceC6988n2, R.string.default_welcome_button_notrial);
                    }
                    interfaceC6988n2.J();
                }
                String str = strB;
                float f10 = C2192f4.f20155a;
                float f11 = I.a(interfaceC6988n2) ? k6.f79333a : 0;
                O0.i.a aVar = O0.i.a.f14365a;
                E1 e10 = n.f17008c;
                C2185e4.a(C2062f1.e(O0.i(aVar, ((p036bc.l) interfaceC6988n2.y(e10)).f35817b, f11 + f10, ((p036bc.l) interfaceC6988n2.y(e10)).f35817b, f10), 1.0f), str, null, this.f45671a, interfaceC6988n2, 0, 4);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C5525w f45672a;

        public c(C5525w c5525w) {
            this.f45672a = c5525w;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                T3.a(O0.h(O0.i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35817b, 0.0f, 2), O1.q.s(interfaceC6988n2, R.string.new_tab_name), false, true, this.f45672a, interfaceC6988n2, 3456, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f45673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ L f45674b;

        public d(L l, boolean z10) {
            this.f45673a = z10;
            this.f45674b = l;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else if (this.f45673a) {
                interfaceC6988n2.P(-81289496);
                C.f988a.i(null, interfaceC6988n2, 48, 1);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-81208183);
                C.f988a.j(this.f45674b, interfaceC6988n2, 48);
                interfaceC6988n2.J();
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0232  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void a(final f newTabUiState, final p<? super MediaEntity, ? super Boolean, Unit> onHeaderClicked, final q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> onLockupClicked, final q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> onLockupLongClicked, final p308oi.a<Unit> onUpSellButtonClick, final p308oi.a<Unit> onRetryButtonClicked, final g mixedContentLockupFactory, InterfaceC6988n interfaceC6988n, final int i10) {
        final C5525w c5525w;
        C6994q c6994q;
        S0 s0A0;
        l.g(newTabUiState, "newTabUiState");
        l.g(onHeaderClicked, "onHeaderClicked");
        l.g(onLockupClicked, "onLockupClicked");
        l.g(onLockupLongClicked, "onLockupLongClicked");
        l.g(onUpSellButtonClick, "onUpSellButtonClick");
        l.g(onRetryButtonClicked, "onRetryButtonClicked");
        l.g(mixedContentLockupFactory, "mixedContentLockupFactory");
        C6994q c6994qI = interfaceC6988n.i(760554845);
        int i11 = i10 | (c6994qI.O(newTabUiState) ? 4 : 2) | (c6994qI.C(onHeaderClicked) ? 32 : 16) | (c6994qI.C(onLockupClicked) ? 256 : 128) | (c6994qI.C(onLockupLongClicked) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(onUpSellButtonClick) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(onRetryButtonClicked) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.O(mixedContentLockupFactory) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (!(newTabUiState instanceof f.b)) {
                if (newTabUiState instanceof f.a) {
                    c6994qI.P(16629386);
                    C2189f1.d(((f.a) newTabUiState).f45675a, onRetryButtonClicked, c6994qI, (i11 >> 12) & 112, 0);
                    c6994qI.Y(false);
                } else {
                    if (!(newTabUiState instanceof f.c)) {
                        throw A.a(277631353, c6994qI, false);
                    }
                    c6994qI.P(16971595);
                    final boolean zA = I.a(c6994qI);
                    O0.i.a aVar = O0.i.a.f14365a;
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                    int iHashCode = Long.hashCode(c6994qI.f86140T);
                    J0 j0T = c6994qI.T();
                    O0.i iVarC = h.c(aVar, c6994qI);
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
                    L lA = O.a(0, c6994qI, 3);
                    C5525w c5525wM = Gj.f.m(c6994qI);
                    final g gVar = (g) c6994qI.y(n.f17013h);
                    InterfaceC1832g interfaceC1832g = (InterfaceC1832g) c6994qI.y(n.f17017m);
                    Unit unit = Unit.f62964a;
                    c6994qI.P(1476142973);
                    boolean zC = c6994qI.C(interfaceC1832g) | c6994qI.O(lA);
                    Object objA = c6994qI.A();
                    InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                    if (zC || objA == c0912a) {
                        objA = new a(interfaceC1832g, lA, null);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    V.g(unit, (p) objA, c6994qI);
                    O0.i iVarK = Gj.f.k(aVar, c5525wM, 0.0f, 6);
                    C2298v.f20504a.getClass();
                    T0 t0E = C2298v.e(false, 0.0f, c6994qI, BR.showMoreOptionsButton, 2);
                    c6994qI.P(1476160033);
                    boolean zC2 = ((i11 & 3670016) == 1048576) | ((i11 & 14) == 4) | ((57344 & i11) == 16384) | c6994qI.c(zA) | c6994qI.O(c5525wM) | ((i11 & 112) == 32) | ((i11 & 896) == 256) | ((i11 & 7168) == 2048) | c6994qI.C(gVar);
                    Object objA2 = c6994qI.A();
                    if (zC2 || objA2 == c0912a) {
                        c5525w = c5525wM;
                        p308oi.l lVar = new p308oi.l() { // from class: O9.g
                            @Override // p308oi.l
                            public final Object invoke(Object obj) {
                                U.E LazyColumn = (U.E) obj;
                                kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                                com.apple.android.music.newtab.f.c cVar = (com.apple.android.music.newtab.f.c) newTabUiState;
                                if (!cVar.f45677a) {
                                    U.E.f(LazyColumn, null, new H0.h(1553458087, new com.apple.android.music.newtab.e.b(onUpSellButtonClick), true), 3);
                                }
                                if (!zA) {
                                    U.E.f(LazyColumn, null, new H0.h(937810576, new com.apple.android.music.newtab.e.c(c5525w), true), 3);
                                } else if (cVar.f45677a) {
                                    U.E.f(LazyColumn, null, a.f14798a, 3);
                                }
                                List<MediaEntity> list = cVar.f45678b;
                                U.E.d(LazyColumn, list.size(), null, new H0.h(2065738873, new o(list, onHeaderClicked, mixedContentLockupFactory, gVar, onLockupClicked, onLockupLongClicked), true), 6);
                                return Unit.f62964a;
                            }
                        };
                        c6994qI.t(lVar);
                        objA2 = lVar;
                    } else {
                        c5525w = c5525wM;
                    }
                    c6994qI.Y(false);
                    C2403c.a(iVarK, lA, t0E, null, null, null, false, null, (p308oi.l) objA2, c6994qI, 0, 504);
                    c6994q = c6994qI;
                    F.a(n.f17007b.b(c5525w), H0.i.c(-1807402473, true, new d(lA, zA), c6994q), c6994q, 56);
                    c6994q.Y(true);
                    c6994q.Y(false);
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p(onHeaderClicked, onLockupClicked, onLockupLongClicked, onUpSellButtonClick, onRetryButtonClicked, mixedContentLockupFactory, i10) { // from class: O9.h

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ p f14842b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ q f14843c;

                        /* JADX INFO: renamed from: d, reason: collision with root package name */
                        public final /* synthetic */ q f14844d;

                        /* JADX INFO: renamed from: e, reason: collision with root package name */
                        public final /* synthetic */ p308oi.a f14845e;

                        /* JADX INFO: renamed from: f, reason: collision with root package name */
                        public final /* synthetic */ p308oi.a f14846f;

                        /* JADX INFO: renamed from: g, reason: collision with root package name */
                        public final /* synthetic */ Zb.g f14847g;

                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(1);
                            p308oi.a aVar3 = this.f14846f;
                            Zb.g gVar2 = this.f14847g;
                            com.apple.android.music.newtab.e.a(this.f14841a, this.f14842b, this.f14843c, this.f14844d, this.f14845e, aVar3, gVar2, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            c6994qI.P(16542369);
            Sb.E1.a(null, c6994qI, 0, 1);
            c6994qI.Y(false);
        }
        c6994q = c6994qI;
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(onHeaderClicked, onLockupClicked, onLockupLongClicked, onUpSellButtonClick, onRetryButtonClicked, mixedContentLockupFactory, i10) { // from class: O9.h

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ p f14842b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ q f14843c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ q f14844d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f14845e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f14846f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Zb.g f14847g;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    p308oi.a aVar3 = this.f14846f;
                    Zb.g gVar2 = this.f14847g;
                    com.apple.android.music.newtab.e.a(this.f14841a, this.f14842b, this.f14843c, this.f14844d, this.f14845e, aVar3, gVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
