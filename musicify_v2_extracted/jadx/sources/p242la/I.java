package p242la;

import Ba.c0;
import Ba.j0;
import Bc.a;
import C4.f;
import E1.M;
import F3.m;
import Gj.A;
import I.C1231c;
import I.C1235e;
import I6.P;
import J3.C1366x;
import K.L0;
import N8.d;
import Nj.G;
import Nj.K;
import O0.h;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.m0;
import Rb.C1872a;
import Rb.I;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.O0;
import S.T0;
import Sb.C2298v;
import Sb.R3;
import U.C2403c;
import U.InterfaceC2404d;
import U.O;
import V0.C2551q;
import V0.C2554u;
import V0.C2558y;
import V0.L;
import W8.c;
import Wb.k;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import com.apple.android.music.collection.mediaapi.controller.b;
import com.apple.android.music.common.fragment.x;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.model.FcKind;
import com.apple.android.music.model.ForYouModuleType;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.C3886c;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.profiles2.ArtistViewModel;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p020ai.u;
import p042bi.n;
import p042bi.v;
import p042bi.y;
import p057cb.H;
import p150gi.e;
import p150gi.i;
import p202ja.W;
import p221k8.C5213o0;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p425ui.j;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.E1;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.Q;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f63563a = 24;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f63564b = 20;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f63565c = 12;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set<String> f63566d = n.q0(new String[]{"MORE_TO_HEAR", "ALL_UPCOMING_CONCERTS", BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS});

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap<Integer, C2554u> f63567e = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.profiles2.ArtistContentKt$ArtistScrollableContent$1$1", f = "ArtistContent.kt", l = {FcKind.MULTIPLY_RADIO_LIVE_SHOW}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f63568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ D1<Float> f63569b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ FloatingElementsViewModel f63570c;

        /* JADX INFO: renamed from: la.I$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0754a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FloatingElementsViewModel f63571a;

            public C0754a(FloatingElementsViewModel floatingElementsViewModel) {
                this.f63571a = floatingElementsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                int iIntValue = ((Number) obj).intValue();
                FloatingElementsViewModel floatingElementsViewModel = this.f63571a;
                floatingElementsViewModel.setContainerTopGradientOverlayColor(iIntValue);
                floatingElementsViewModel.setContainerBottomGradientOverlayColor(iIntValue);
                return Unit.f62964a;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b implements InterfaceC1832g<Integer> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ m0 f63572a;

            /* JADX INFO: renamed from: la.I$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public static final class C0755a<T> implements InterfaceC1833h {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ InterfaceC1833h f63573a;

                /* JADX INFO: renamed from: la.I$a$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: MusicApp */
                @e(c = "com.apple.android.music.profiles2.ArtistContentKt$ArtistScrollableContent$1$1$invokeSuspend$$inlined$map$1$2", f = "ArtistContent.kt", l = {50}, m = "emit")
                public static final class C0756a extends p150gi.c {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    public /* synthetic */ Object f63574a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public int f63575b;

                    public C0756a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // p150gi.a
                    public final Object invokeSuspend(Object obj) {
                        this.f63574a = obj;
                        this.f63575b |= Integer.MIN_VALUE;
                        return C0755a.this.emit(null, this);
                    }
                }

                public C0755a(InterfaceC1833h interfaceC1833h) {
                    this.f63573a = interfaceC1833h;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // Qj.InterfaceC1833h
                public final Object emit(Object obj, Continuation continuation) {
                    C0756a c0756a;
                    if (continuation instanceof C0756a) {
                        c0756a = (C0756a) continuation;
                        int i10 = c0756a.f63575b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0756a.f63575b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0756a = new C0756a(continuation);
                        }
                    } else {
                        c0756a = new C0756a(continuation);
                    }
                    Object obj2 = c0756a.f63574a;
                    p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                    int i11 = c0756a.f63575b;
                    if (i11 == 0) {
                        r.b(obj2);
                        float fFloatValue = ((Number) obj).floatValue();
                        Integer num = new Integer(fFloatValue > 0.0f ? m.L(C2558y.b(C2558y.f23304b, fFloatValue)) : 0);
                        c0756a.f63575b = 1;
                        if (this.f63573a.emit(num, c0756a) == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r.b(obj2);
                    }
                    return Unit.f62964a;
                }
            }

            public b(m0 m0Var) {
                this.f63572a = m0Var;
            }

            @Override // Qj.InterfaceC1832g
            public final Object collect(InterfaceC1833h<? super Integer> interfaceC1833h, Continuation continuation) throws Throwable {
                Object objCollect = this.f63572a.collect(new C0755a(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(D1<Float> d10, FloatingElementsViewModel floatingElementsViewModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f63569b = d10;
            this.f63570c = floatingElementsViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f63569b, this.f63570c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f63568a;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC1832g interfaceC1832gO = Q0.o(new b(f.l(new L0(this.f63569b, 6))));
                C0754a c0754a = new C0754a(this.f63570c);
                this.f63568a = 1;
                if (interfaceC1832gO.collect(c0754a, this) == aVar) {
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
        public final /* synthetic */ boolean f63577a;

        public b(boolean z10) {
            this.f63577a = z10;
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
                M.c(C2062f1.f(O0.i.a.f14365a, this.f63577a ? I.f63564b : I.f63565c), interfaceC6988n2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ FloatingElementsViewModel f63578a;

        public c(FloatingElementsViewModel floatingElementsViewModel) {
            this.f63578a = floatingElementsViewModel;
        }

        @Override // p506z0.Q
        public final void dispose() {
            FloatingElementsViewModel floatingElementsViewModel = this.f63578a;
            floatingElementsViewModel.setContainerTopGradientOverlayColor(0);
            floatingElementsViewModel.setContainerBottomGradientOverlayColor(0);
        }
    }

    public static final void a(final ArtistViewModel vm, final com.apple.android.music.collection.mediaapi.controller.b detailPresenter, final C5377t1 lockupFactory, final C5328d callbacks, O0.i.a aVar, InterfaceC6988n interfaceC6988n, final int i10) {
        l.g(vm, "vm");
        l.g(detailPresenter, "detailPresenter");
        l.g(lockupFactory, "lockupFactory");
        l.g(callbacks, "callbacks");
        C6994q c6994qI = interfaceC6988n.i(-1132045652);
        if (((i10 | (c6994qI.C(vm) ? 4 : 2) | (c6994qI.C(detailPresenter) ? 32 : 16) | (c6994qI.O(lockupFactory) ? 256 : 128) | 24576) & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            aVar = O0.i.a.f14365a;
            F.a(Rb.n.f17013h.b(lockupFactory), H0.i.c(-744993300, true, new com.apple.android.music.profiles2.a(vm, callbacks, detailPresenter), c6994qI), c6994qI, 56);
        }
        final O0.i.a aVar2 = aVar;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(detailPresenter, lockupFactory, callbacks, aVar2, i10) { // from class: la.e

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f63920b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C5377t1 f63921c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ C5328d f63922d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ O0.i.a f63923e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(3073);
                    C5328d c5328d = this.f63922d;
                    O0.i.a aVar3 = this.f63923e;
                    I.a(this.f63919a, this.f63920b, this.f63921c, c5328d, aVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final MediaEntity mediaEntity, final m2 m2Var, final String str, final D1 d10, final C1231c c1231c, final boolean z10, final boolean z11, final boolean z12, final boolean z13, final C5525w c5525w, final D1 d11, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final m2 m2Var2;
        final String str2;
        final D1 d12;
        final C1231c c1231c2;
        boolean z14;
        C6994q c6994qI = interfaceC6988n.i(-432625818);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            m2Var2 = m2Var;
            i11 |= c6994qI.O(m2Var2) ? 32 : 16;
        } else {
            m2Var2 = m2Var;
        }
        if ((i10 & BR.showDescription) == 0) {
            str2 = str;
            i11 |= c6994qI.O(str2) ? 256 : 128;
        } else {
            str2 = str;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(d10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (i10 & 32768) == 0 ? c6994qI.O(c1231c) : c6994qI.C(c1231c) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.c(z10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.c(z11) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i11 |= c6994qI.c(z12) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i11 |= c6994qI.c(z13) ? 67108864 : 33554432;
        }
        if ((805306368 & i10) == 0) {
            i11 |= c6994qI.O(c5525w) ? 536870912 : 268435456;
        }
        if ((306783379 & i11) == 306783378 && c6994qI.j()) {
            c6994qI.I();
            d12 = d10;
            c1231c2 = c1231c;
        } else {
            if (z12) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: la.g
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            m2 m2Var3 = m2Var2;
                            D1 d13 = d10;
                            C1231c c1231c3 = c1231c;
                            C5525w c5525w2 = c5525w;
                            D1 d14 = d11;
                            I.b(mediaEntity, m2Var3, str2, d13, c1231c3, z10, z11, z12, z13, c5525w2, d14, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            d12 = d10;
            c1231c2 = c1231c;
            final long jA = C1872a.a(0L, c6994qI, 1);
            final float density = ((O1.c) c6994qI.y(C5675o0.f67966h)).getDensity();
            final boolean zE = Rb.I.e(c6994qI);
            c6994qI.P(929330447);
            int i12 = i11 & 7168;
            boolean zD = c6994qI.d(density) | (i12 == 2048);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zD || objA == c0912a) {
                objA = f.f(new p308oi.a() { // from class: la.h
                    @Override // p308oi.a
                    public final Object invoke() {
                        float fFloatValue = ((Number) d12.getValue()).floatValue();
                        float fB = 1.0f;
                        if (fFloatValue != Float.MAX_VALUE) {
                            fB = fFloatValue <= 0.0f ? 0.0f : 1.0f - K.b(fFloatValue / density, 180.0f);
                        }
                        return Float.valueOf(fB);
                    }
                });
                c6994qI.t(objA);
            }
            final D1 d13 = (D1) objA;
            c6994qI.Y(false);
            c6994qI.P(929351746);
            boolean zD2 = c6994qI.d(density) | (i12 == 2048);
            Object objA2 = c6994qI.A();
            if (zD2 || objA2 == c0912a) {
                objA2 = new p308oi.a() { // from class: la.i
                    @Override // p308oi.a
                    public final Object invoke() {
                        float fFloatValue = ((Number) d12.getValue()).floatValue();
                        return Boolean.valueOf((((Boolean) d11.getValue()).booleanValue() || fFloatValue == Float.MAX_VALUE || K.b(fFloatValue / density, 180.0f) <= 0.0f) ? false : true);
                    }
                };
                c6994qI.t(objA2);
            }
            p308oi.a aVar = (p308oi.a) objA2;
            c6994qI.Y(false);
            O0.i.a aVar2 = O0.i.a.f14365a;
            int i13 = i11;
            O0.i iVarK = Gj.f.k(C2062f1.e(aVar2, 1.0f), c5525w, 0.0f, 6);
            O0.e eVar = O0.c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = h.c(iVarK, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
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
            O0.i iVarE = C2062f1.e(aVar2, 1.0f);
            c6994qI.P(966824372);
            boolean zD3 = ((i13 & 57344) == 16384 || ((i13 & 32768) != 0 && c6994qI.C(c1231c2))) | (i12 == 2048) | c6994qI.d(density) | c6994qI.c(zE);
            Object objA3 = c6994qI.A();
            if (zD3 || objA3 == c0912a) {
                objA3 = new p308oi.l() { // from class: la.j
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        C2554u c2554u;
                        V0.M graphicsLayer = (V0.M) obj;
                        l.g(graphicsLayer, "$this$graphicsLayer");
                        float fFloatValue = ((Number) c1231c2.d()).floatValue();
                        float fFloatValue2 = ((Number) d12.getValue()).floatValue();
                        boolean z15 = fFloatValue2 == Float.MAX_VALUE;
                        float f10 = z15 ? Float.MAX_VALUE : fFloatValue2 / density;
                        float fG = 0.0f;
                        graphicsLayer.y0(C2551q.a(0.5f, 0.0f));
                        float fB = K.b(f10, 180.0f);
                        graphicsLayer.r(fB);
                        graphicsLayer.F((z15 || fFloatValue2 <= 0.0f) ? 0.0f : (-fFloatValue2) * 0.4f);
                        if (fFloatValue <= 0.0f && !z15) {
                            float fA = 1.0f;
                            if (f10 >= 180.0f) {
                                fA = P.a(f10, 180.0f, 2.5E-4f, 1.0f);
                                if (fA > 1.05f) {
                                    fA = 1.05f;
                                }
                            }
                            graphicsLayer.r0(fA);
                            graphicsLayer.f1(fA);
                        }
                        if (zE) {
                            if (fB > 0.0f && f10 >= 180.0f) {
                                fG = j.g((f10 - 180.0f) * 100.0f * 0.0016666667f, 0.0f, 100.0f);
                            }
                            int iA1 = (int) graphicsLayer.A1(fG);
                            if (iA1 > 0) {
                                C2554u c2554uComputeIfAbsent = I.f63567e.computeIfAbsent(Integer.valueOf(iA1), new W(new a(8), 1));
                                l.f(c2554uComputeIfAbsent, "computeIfAbsent(...)");
                                c2554u = c2554uComputeIfAbsent;
                            } else {
                                c2554u = null;
                            }
                            graphicsLayer.L(c2554u);
                        }
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            O0.i iVarA = L.a(iVarE, (p308oi.l) objA3);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, false);
            int iHashCode2 = Long.hashCode(c6994qI.f86140T);
            J0 j0T2 = c6994qI.T();
            O0.i iVarC2 = h.c(iVarA, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D2, cVar, c6994qI);
            H1.c(j0T2, eVar2, c6994qI);
            C1366x.f(iHashCode2, c6994qI, bVar, c6994qI, c0784a);
            H1.c(iVarC2, dVar, c6994qI);
            float fFloatValue = ((Number) c1231c2.d()).floatValue() / density;
            F.a(Rb.n.f17018n.b(aVar), H0.i.c(2133630130, true, new H(z11, mediaEntity, m2Var, str, ((fFloatValue < 0.0f ? 0.0f : fFloatValue) * 0.002f) + 1.0f, z10), c6994qI), c6994qI, 56);
            c6994qI.Y(true);
            c6994qI.P(966999377);
            if (z13) {
                z14 = false;
            } else {
                float f10 = 3.0f;
                if (!z11 && !z10) {
                    f10 = 2.0f;
                }
                O0.i iVarF = C2062f1.f(C2062f1.e(aVar2, 1.0f), (f10 + 1.0f) * ((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).screenWidthDp * (z10 ? 0.5f : 1.0f));
                c6994qI.P(967037545);
                boolean zO = c6994qI.O(d13) | c6994qI.f(jA);
                Object objA4 = c6994qI.A();
                if (zO || objA4 == c0912a) {
                    objA4 = new p308oi.l() { // from class: la.k
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            X0.e drawBehind = (X0.e) obj;
                            l.g(drawBehind, "$this$drawBehind");
                            float fFloatValue2 = ((Number) d13.getValue()).floatValue();
                            if (fFloatValue2 > 0.0f) {
                                X0.e.u1(drawBehind, jA, 0L, 0L, fFloatValue2, 0, BR.drawableResId);
                            }
                            return Unit.f62964a;
                        }
                    };
                    c6994qI.t(objA4);
                }
                z14 = false;
                c6994qI.Y(false);
                C2076l.a(S0.l.a(iVarF, (p308oi.l) objA4), c6994qI, 0);
            }
            c6994qI.Y(z14);
            c6994qI.Y(true);
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            final D1 d14 = d12;
            final C1231c c1231c3 = c1231c2;
            s0A1.f85921d = new p() { // from class: la.l
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    m2 m2Var3 = m2Var;
                    D1 d15 = d14;
                    C1231c c1231c4 = c1231c3;
                    C5525w c5525w2 = c5525w;
                    D1 d16 = d11;
                    I.b(mediaEntity, m2Var3, str, d15, c1231c4, z10, z11, z12, z13, c5525w2, d16, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final ArtistViewModel artistViewModel, final com.apple.android.music.collection.mediaapi.controller.b bVar, final MediaEntity mediaEntity, final m2 m2Var, final boolean z10, final String str, final String str2, final String str3, final C5525w c5525w, final C5328d c5328d, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        int i12;
        U.L l;
        Map mapO;
        boolean z11;
        T0 t0E;
        C6994q c6994q;
        Relationship relationship;
        C6994q c6994qI = interfaceC6988n.i(-1920872557);
        int i13 = i10 | (c6994qI.C(artistViewModel) ? 4 : 2) | (c6994qI.C(bVar) ? 32 : 16) | (c6994qI.C(mediaEntity) ? 256 : 128) | (c6994qI.O(m2Var) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.c(z10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.O(str) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.O(str2) ? 1048576 : 524288) | (c6994qI.O(str3) ? 8388608 : 4194304) | (c6994qI.O(c5525w) ? 67108864 : 33554432) | (c6994qI.O(c5328d) ? 536870912 : 268435456);
        if ((i13 & 306783379) == 306783378 && c6994qI.j()) {
            c6994qI.I();
        } else {
            final boolean zA = Rb.I.a(c6994qI);
            boolean z12 = zA && (((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).orientation == 2);
            String str4 = m2Var.f64076a;
            boolean z13 = str4 == null || A.Q(str4);
            boolean z14 = zA && (!z10 || str4 == null || A.Q(str4));
            boolean z15 = !zA && (str4 == null || A.Q(str4)) && (str2 == null || A.Q(str2));
            U.L lA = O.a(0, c6994qI, 3);
            D1 d1H = K.h(lA, c6994qI);
            c6994qI.P(353151223);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C1235e.a(0.0f);
                c6994qI.t(objA);
            }
            C1231c c1231c = (C1231c) objA;
            c6994qI.Y(false);
            C5389x1 c5389x1I = K.i(lA, c1231c, c6994qI);
            final boolean z16 = z12;
            boolean z17 = false;
            D1 d1J = K.j(d1H, C1872a.a(0L, c6994qI, 1), c6994qI, 0, 4);
            g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FloatingElementsViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            c6994qI.P(353193275);
            boolean zO = c6994qI.O(d1J) | c6994qI.C(floatingElementsViewModel);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = new a(d1J, floatingElementsViewModel, null);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            V.f(floatingElementsViewModel, d1J, (p) objA2, c6994qI);
            c6994qI.P(353225646);
            boolean zC = c6994qI.C(floatingElementsViewModel);
            Object objA3 = c6994qI.A();
            if (zC || objA3 == c0912a) {
                objA3 = new c0(floatingElementsViewModel, 10);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            V.c(floatingElementsViewModel, (p308oi.l) objA3, c6994qI);
            E1 e10 = Rb.n.f17008c;
            final float f10 = ((p036bc.l) c6994qI.y(e10)).f35817b;
            c6994qI.P(353239729);
            if (zA) {
                i11 = 6;
                i12 = (int) ((p036bc.l) c6994qI.y(e10)).f35816a.invoke(W8.c.f24804a, c6994qI, 6).f24803c;
                z17 = false;
            } else {
                i11 = 6;
                i12 = 1;
            }
            c6994qI.Y(z17);
            final int i14 = ((p036bc.l) c6994qI.y(e10)).f35812D.f35869b;
            c6994qI.P(353254769);
            int i15 = zA ? (int) ((p036bc.l) c6994qI.y(e10)).f35816a.invoke(W8.c.f24810d, c6994qI, Integer.valueOf(i11)).f24803c : 1;
            c6994qI.Y(false);
            Integer numValueOf = (!zA || z16) ? null : Integer.valueOf(i11);
            final float f11 = ((p036bc.l) c6994qI.y(e10)).f35823h;
            Map<String, Relationship> views = mediaEntity.getViews();
            MediaEntity[] entities = (views == null || (relationship = views.get(Relationship.CANVAS_RELATIONSHIP_KEY)) == null) ? null : relationship.getEntities();
            c6994qI.P(353308011);
            int i16 = i13 & 29360128;
            MediaEntity[] mediaEntityArr = entities;
            int i17 = i13 & 1879048192;
            boolean z18 = (i16 == 8388608) | (i17 == 536870912);
            Object objA4 = c6994qI.A();
            if (z18 || objA4 == c0912a) {
                objA4 = str3 == null ? null : c5328d.f63901j;
                c6994qI.t(objA4);
            }
            final p308oi.a aVar = (p308oi.a) objA4;
            c6994qI.Y(false);
            c6994qI.P(353311940);
            if (z13) {
                l = lA;
            } else {
                l = lA;
                j0.f1143a.g(l, c6994qI, BR.textColorOverride);
            }
            c6994qI.Y(false);
            O0.i.a aVar2 = O0.i.a.f14365a;
            U.L l10 = l;
            O0.i iVarA = p154h1.f.a(Kf.f.g(C2062f1.e(aVar2, 1.0f)), c5389x1I, null);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            final int i18 = i15;
            final Integer num = numValueOf;
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = h.c(iVarA, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C2086q c2086q = C2086q.f18836a;
            InterfaceC7000t0 interfaceC7000t0C = f.c(((androidx.lifecycle.C) c6994qI.y(p333q3.c.f69365a)).getLifecycle().c(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(artistViewModel.isHostHiddenFlow(), c6994qI);
            InterfaceC7000t0 interfaceC7000t0C3 = p333q3.b.c(artistViewModel.isPlayerExpandedFlow(), c6994qI);
            c6994qI.P(-1220509642);
            Object objA5 = c6994qI.A();
            if (objA5 == c0912a) {
                objA5 = f.f(new C3886c(interfaceC7000t0C2, interfaceC7000t0C3, interfaceC7000t0C));
                c6994qI.t(objA5);
            }
            c6994qI.Y(false);
            final int i19 = i12;
            final boolean z19 = z15;
            final boolean z20 = z14;
            b(mediaEntity, m2Var, str2, d1H, c1231c, zA, z16, z20, z19, c5525w, (D1) objA5, c6994qI, ((i13 >> 6) & 126) | ((i13 >> 12) & 896) | 32768 | ((i13 << 3) & 1879048192));
            O0.i iVarB = c2086q.b();
            c6994qI.P(-1220464464);
            boolean zO2 = c6994qI.O(d1J);
            Object objA6 = c6994qI.A();
            if (zO2 || objA6 == c0912a) {
                objA6 = new C5384w(d1J, 0);
                c6994qI.t(objA6);
            }
            c6994qI.Y(false);
            M.c(S0.l.a(iVarB, (p308oi.l) objA6), c6994qI);
            final d f26924a = ((N8.q) c6994qI.y(Rb.n.f17014i)).getF26924a();
            c6994qI.P(-1220455346);
            boolean zO3 = c6994qI.O(mediaEntityArr);
            Object objA7 = c6994qI.A();
            if (zO3 || objA7 == c0912a) {
                bVar.getClass();
                com.apple.android.music.collection.mediaapi.controller.b.C0463b c0463bT = com.apple.android.music.collection.mediaapi.controller.b.t(mediaEntity);
                if (c0463bT == null) {
                    mapO = null;
                } else {
                    mapO = p042bi.G.o(new Pair(c0463bT.f38579a > 0 ? "Nearby Shows" : "On Tour", Boolean.TRUE));
                }
                c6994qI.t(mapO);
                objA7 = mapO;
            }
            final Map map = (Map) objA7;
            c6994qI.Y(false);
            O0.i iVarE = C2062f1.e(aVar2, 1.0f);
            c6994qI.P(-1220448988);
            boolean zC2 = c6994qI.C(c1231c);
            Object objA8 = c6994qI.A();
            if (zC2 || objA8 == c0912a) {
                objA8 = new C5387x(c1231c, 0);
                c6994qI.t(objA8);
            }
            c6994qI.Y(false);
            O0.i iVarA2 = L.a(iVarE, (p308oi.l) objA8);
            float f12 = f63563a;
            if (z13 || z20) {
                c6994qI.P(821050786);
                C2298v.f20504a.getClass();
                z11 = true;
                t0E = C2298v.e(false, f12, c6994qI, BR.textColorOverride, 1);
                c6994qI.Y(false);
            } else {
                c6994qI.P(820935032);
                C2298v.f20504a.getClass();
                t0E = C2298v.d(f12, c6994qI, 54, 0);
                c6994qI.Y(false);
                z11 = true;
            }
            T0 t9 = t0E;
            c6994qI.P(-1220435383);
            boolean zC3 = c6994qI.C(artistViewModel) | c6994qI.C(mediaEntity) | ((i13 & 458752) == 131072 ? z11 : false) | ((i13 & 7168) == 2048 ? z11 : false) | c6994qI.c(zA) | c6994qI.c(z16) | c6994qI.c(z20) | c6994qI.c(z19) | (i16 == 8388608 ? z11 : false) | c6994qI.C(map) | ((i13 & 234881024) == 67108864 ? z11 : false) | c6994qI.O(aVar) | c6994qI.C(f26924a) | (i17 == 536870912 ? z11 : false) | c6994qI.d(f10) | c6994qI.e(i19) | c6994qI.e(i14) | c6994qI.e(i18) | c6994qI.O(num) | c6994qI.d(f11);
            Object objA9 = c6994qI.A();
            if (zC3 || objA9 == c0912a) {
                p308oi.l lVar = new p308oi.l() { // from class: la.y
                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Code duplicated, block: B:229:0x04d1  */
                    /* JADX WARN: Code duplicated, block: B:244:0x04fd  */
                    /* JADX WARN: Code duplicated, block: B:247:0x0508  */
                    /* JADX WARN: Code duplicated, block: B:249:0x0510  */
                    /* JADX WARN: Code duplicated, block: B:252:0x051b  */
                    /* JADX WARN: Failed to find 'out' block for switch in B:196:0x046b. Please report as an issue. */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        C5328d c5328d2;
                        d dVar;
                        boolean z21;
                        C5525w c5525w2;
                        boolean z22;
                        int i20;
                        String kind;
                        char c10;
                        u uVar;
                        c cVar;
                        c cVar2;
                        Map<String, List<String>> map2;
                        final String str5;
                        final C5328d c5328d3;
                        p308oi.a aVar4;
                        boolean z23;
                        float f13;
                        Display display;
                        boolean z24;
                        Display display2;
                        Display display3;
                        Display display4;
                        Relationship relationship2;
                        Title title;
                        d dVar2;
                        Attributes attributes;
                        Display display5;
                        Attributes attributes2;
                        Attributes attributes3;
                        Title title2;
                        final C5328d c5328d4;
                        p308oi.a aVar5;
                        String str6;
                        Attributes attributes4;
                        Display display6;
                        Map<String, Relationship> relationships;
                        Attributes attributes5;
                        Title title3;
                        Attributes attributes6;
                        Display display7;
                        Map<String, Relationship> relationships2;
                        Attributes attributes7;
                        Title title4;
                        Attributes attributes8;
                        Title title5;
                        MediaEntity[] entities2;
                        Map<String, Relationship> relationships3;
                        Map<String, Relationship> relationships4;
                        Display display8;
                        Relationship relationship3;
                        C5390y c5390y = this;
                        U.E LazyColumn = (U.E) obj;
                        l.g(LazyColumn, "$this$LazyColumn");
                        m2 m2Var2 = m2Var;
                        C5525w c5525w3 = c5525w;
                        ArtistViewModel artistViewModel2 = artistViewModel;
                        MediaEntity mediaEntity2 = mediaEntity;
                        String str7 = str;
                        boolean z25 = zA;
                        boolean z26 = z20;
                        String str8 = str3;
                        Map map3 = map;
                        p308oi.a aVar6 = aVar;
                        d dVar3 = f26924a;
                        C5328d c5328d5 = c5328d;
                        if (z26) {
                            dVar = dVar3;
                            c5328d2 = c5328d5;
                            U.E.f(LazyColumn, "artist-identity", new H0.h(673233980, new M(dVar, mediaEntity2, map3, artistViewModel2, m2Var2.f64076a, str7, str8, aVar6, c5328d5), true), 2);
                            i20 = 2;
                            z21 = true;
                            c5525w2 = c5525w3;
                            z22 = z25;
                        } else {
                            c5328d2 = c5328d5;
                            dVar = dVar3;
                            if (z19) {
                                z22 = z25;
                                N n10 = new N(dVar, mediaEntity2, map3, artistViewModel2, str7, c5328d2, str8, aVar6, c5525w3);
                                c5525w2 = c5525w3;
                                U.E.f(LazyColumn, "artist-identity", new H0.h(219232741, n10, true), 2);
                                i20 = 2;
                                z21 = true;
                            } else {
                                z21 = true;
                                O o10 = new O(dVar, mediaEntity2, map3, artistViewModel2, str7, c5328d2, str8, aVar6, z25, z16, c5525w3);
                                c5525w2 = c5525w3;
                                z22 = z25;
                                H0.h hVar = new H0.h(-1745705993, o10, true);
                                i20 = 2;
                                U.E.f(LazyColumn, "artist-identity", hVar, 2);
                            }
                        }
                        U.E.f(LazyColumn, "artist-identity-spacer", new H0.h(534459928, new I.b(z22), z21), i20);
                        int i21 = i19;
                        Integer numValueOf2 = z22 ? Integer.valueOf(i21 * 3) : null;
                        Map<String, Relationship> views2 = mediaEntity2.getViews();
                        MediaEntity[] entities3 = (views2 == null || (relationship3 = views2.get(Relationship.CANVAS_RELATIONSHIP_KEY)) == null) ? null : relationship3.getEntities();
                        if (entities3 != null) {
                            int length = entities3.length;
                            int i22 = 0;
                            int i23 = 0;
                            while (i22 < length) {
                                MediaEntity mediaEntity3 = entities3[i22];
                                int i24 = i23 + 1;
                                Attributes attributes9 = mediaEntity3.getAttributes();
                                if (attributes9 == null || (kind = attributes9.getKind()) == null) {
                                    kind = "";
                                }
                                String id2 = mediaEntity3.getId();
                                if (id2 == null) {
                                    id2 = kind.length() == 0 ? F9.c.a(i23, "idx-") : kind;
                                }
                                String strA = A.Q(kind) ? F9.c.a(i23, "idx-") : kind + "#" + i23;
                                Attributes attributes10 = mediaEntity3.getAttributes();
                                boolean zC4 = l.c((attributes10 == null || (display8 = attributes10.getDisplay()) == null) ? null : display8.getStyle(), "artist-featured-content-and-tracks");
                                Map<String, List<String>> map4 = y.f36259a;
                                O0.i.a aVar7 = O0.i.a.f14365a;
                                float f14 = f10;
                                float f15 = f11;
                                int i25 = i22;
                                if (zC4) {
                                    MediaEntity mediaEntityT = C5335f0.t(mediaEntity3);
                                    MediaEntity mediaEntityU = C5335f0.u(mediaEntity3);
                                    Relationship relationship4 = (mediaEntityT == null || (relationships4 = mediaEntityT.getRelationships()) == null) ? null : relationships4.get("contents");
                                    Relationship relationship5 = (mediaEntityU == null || (relationships3 = mediaEntityU.getRelationships()) == null) ? null : relationships3.get("contents");
                                    int i26 = I.i(relationship4) ? 1 : -1;
                                    int i27 = I.i(relationship5) ? 1 : -1;
                                    boolean zC5 = Hj.d.c((relationship4 == null || (entities2 = relationship4.getEntities()) == null) ? null : (MediaEntity) n.S(entities2));
                                    if (z22) {
                                        String stringForDisplay = (mediaEntityT == null || (attributes8 = mediaEntityT.getAttributes()) == null || (title5 = attributes8.getTitle()) == null) ? null : title5.getStringForDisplay();
                                        String stringForDisplay2 = (mediaEntityU == null || (attributes7 = mediaEntityU.getAttributes()) == null || (title4 = attributes7.getTitle()) == null) ? null : title4.getStringForDisplay();
                                        Relationship relationship6 = (mediaEntityU == null || (relationships2 = mediaEntityU.getRelationships()) == null) ? null : relationships2.get(Relationship.SEE_ALL_RELATIONSHIP_KEY);
                                        String strB = C5335f0.B(mediaEntityU);
                                        Map<String, List<String>> variants = (mediaEntityU == null || (attributes6 = mediaEntityU.getAttributes()) == null || (display7 = attributes6.getDisplay()) == null) ? null : display7.getVariants();
                                        Relationship relationship7 = relationship5;
                                        d dVar4 = dVar;
                                        dVar = dVar4;
                                        U.E.f(LazyColumn, "featured-content-tablet", new H0.h(101564576, new L(zC5, dVar4, i26, stringForDisplay, relationship7, i27, stringForDisplay2, mediaEntityT, mediaEntityU, relationship4, relationship6, strB, variants == null ? map4 : variants, c5328d2), true), 2);
                                        c5525w2 = c5525w2;
                                        str6 = "shelf-spacer-";
                                    } else {
                                        if (zC5) {
                                            String stringForDisplay3 = (mediaEntityT == null || (attributes3 = mediaEntityT.getAttributes()) == null || (title2 = attributes3.getTitle()) == null) ? null : title2.getStringForDisplay();
                                            String kind2 = (mediaEntityT == null || (attributes2 = mediaEntityT.getAttributes()) == null) ? null : attributes2.getKind();
                                            Map<String, List<String>> variants2 = (mediaEntityT == null || (attributes = mediaEntityT.getAttributes()) == null || (display5 = attributes.getDisplay()) == null) ? null : display5.getVariants();
                                            if (variants2 == null) {
                                                variants2 = map4;
                                            }
                                            Rb.A a10 = new Rb.A(kind2, variants2);
                                            d dVar5 = dVar;
                                            C5328d c5328d6 = c5328d2;
                                            dVar2 = dVar5;
                                            c5328d2 = c5328d6;
                                            U.E.f(LazyColumn, "spotlight-shelf", new H0.h(194500482, new T(dVar5, i26, stringForDisplay3, relationship4, a10, c5525w2, c5328d6), true), 2);
                                        } else {
                                            dVar2 = dVar;
                                        }
                                        final List<MediaEntity> listK = I.k(relationship5);
                                        if (listK.isEmpty()) {
                                            dVar = dVar2;
                                            id2 = id2;
                                            str6 = "shelf-spacer-";
                                        } else {
                                            final String stringForDisplay4 = (mediaEntityU == null || (attributes5 = mediaEntityU.getAttributes()) == null || (title3 = attributes5.getTitle()) == null) ? null : title3.getStringForDisplay();
                                            final Relationship relationship8 = (mediaEntityU == null || (relationships = mediaEntityU.getRelationships()) == null) ? null : relationships.get(Relationship.SEE_ALL_RELATIONSHIP_KEY);
                                            String strN = I.n(i27);
                                            final String strB2 = C5335f0.B(mediaEntityU);
                                            Map<String, List<String>> variants3 = (mediaEntityU == null || (attributes4 = mediaEntityU.getAttributes()) == null || (display6 = attributes4.getDisplay()) == null) ? null : display6.getVariants();
                                            final Map<String, List<String>> map5 = variants3 == null ? map4 : variants3;
                                            final Relationship relationship9 = relationship5;
                                            if (I.l(relationship9, strB2, 5, listK.size())) {
                                                final C5328d c5328d7 = c5328d2;
                                                p308oi.a aVar8 = new p308oi.a() { // from class: la.p
                                                    @Override // p308oi.a
                                                    public final Object invoke() {
                                                        c5328d7.f63898g.a("TOP_SONGS", relationship9, relationship8, stringForDisplay4, strB2, map5);
                                                        return Unit.f62964a;
                                                    }
                                                };
                                                c5328d4 = c5328d7;
                                                aVar5 = aVar8;
                                            } else {
                                                c5328d4 = c5328d2;
                                                aVar5 = null;
                                            }
                                            final String str9 = stringForDisplay4;
                                            final int i28 = i27;
                                            dVar = dVar2;
                                            U.E.f(LazyColumn, "top-songs-impression", new H0.h(-719432172, new Z(i28, dVar2, strN, str9), true), 2);
                                            c5328d2 = c5328d4;
                                            str6 = "shelf-spacer-";
                                            R3.a(LazyColumn, O0.h(aVar7, f14, 0.0f, 2), O0.j(aVar7, 0.0f, 0.0f, f14 / 2, 0.0f, 11), str9, v.G0(listK, 5), strN, null, 0, 0.0f, aVar5, new q() { // from class: la.q
                                                @Override // p308oi.q
                                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                                    Integer num2 = (Integer) obj2;
                                                    num2.getClass();
                                                    l.g((List) obj3, "<unused var>");
                                                    l.g((ClickEvent.ClickTargetType) obj4, "<unused var>");
                                                    C5323b0 c5323b0 = c5328d4.f63899h;
                                                    Integer numValueOf3 = Integer.valueOf(i28);
                                                    c5323b0.k("TOP_SONGS", str9, listK, numValueOf3, num2);
                                                    return Unit.f62964a;
                                                }
                                            }, new r(c5328d4, i28, relationship9), BR.useBigFont);
                                            id2 = id2;
                                        }
                                    }
                                    c10 = 2;
                                    U.E.f(LazyColumn, A.b.e(str6, id2), new H0.h(1328277220, new P(f15), true), 2);
                                } else {
                                    c5525w2 = c5525w2;
                                    length = length;
                                    z22 = z22;
                                    i21 = i21;
                                    c10 = 2;
                                    entities3 = entities3;
                                    Map<String, Relationship> relationships5 = mediaEntity3.getRelationships();
                                    if (relationships5 == null || (relationship2 = relationships5.get("contents")) == null) {
                                        uVar = null;
                                    } else {
                                        Map<String, Relationship> relationships6 = mediaEntity3.getRelationships();
                                        Relationship relationship10 = relationships6 != null ? relationships6.get(Relationship.SEE_ALL_RELATIONSHIP_KEY) : null;
                                        Attributes attributes11 = mediaEntity3.getAttributes();
                                        uVar = new u(relationship2, relationship10, (attributes11 == null || (title = attributes11.getTitle()) == null) ? null : title.getStringForDisplay());
                                    }
                                    if (uVar != null) {
                                        final Relationship relationship11 = (Relationship) uVar.f29119a;
                                        final Relationship relationship12 = (Relationship) uVar.f29120b;
                                        String str10 = (String) uVar.f29121c;
                                        if (I.i(relationship11)) {
                                            Attributes attributes12 = mediaEntity3.getAttributes();
                                            String layoutDirection = (attributes12 == null || (display4 = attributes12.getDisplay()) == null) ? null : display4.getLayoutDirection();
                                            Attributes attributes13 = mediaEntity3.getAttributes();
                                            String style = (attributes13 == null || (display3 = attributes13.getDisplay()) == null) ? null : display3.getStyle();
                                            switch (kind.hashCode()) {
                                                case -1814238446:
                                                    if (!kind.equals("ALL_UPCOMING_CONCERTS")) {
                                                        if ((!l.c(layoutDirection, "horizontal") && l.c(style, "square-lockup")) || kind.length() == 0) {
                                                            cVar = c.f24807b;
                                                            cVar2 = cVar;
                                                            break;
                                                        }
                                                    }
                                                    break;
                                                case -1544186158:
                                                    if (!kind.equals("MUSIC_VIDEOS")) {
                                                        cVar2 = !l.c(layoutDirection, "horizontal") ? null : null;
                                                    } else {
                                                        cVar = c.f24804a;
                                                    }
                                                    cVar2 = cVar;
                                                    break;
                                                case -1289323630:
                                                    if (kind.equals("RADIO_SHOWS")) {
                                                        cVar = c.f24804a;
                                                    } else if (!l.c(layoutDirection, "horizontal")) {
                                                    }
                                                    cVar2 = cVar;
                                                    break;
                                                case -1252115376:
                                                    if (!kind.equals(BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS)) {
                                                        if (!l.c(layoutDirection, "horizontal")) {
                                                        }
                                                        cVar2 = cVar;
                                                    }
                                                    break;
                                                case -1113742472:
                                                    if (kind.equals("SIMILAR_ARTISTS")) {
                                                        cVar = c.f24809c;
                                                    } else if (!l.c(layoutDirection, "horizontal")) {
                                                    }
                                                    cVar2 = cVar;
                                                    break;
                                                case -1070729577:
                                                    if (kind.equals("LIVE_ALBUMS")) {
                                                        cVar = c.f24807b;
                                                    } else if (!l.c(layoutDirection, "horizontal")) {
                                                    }
                                                    cVar2 = cVar;
                                                    break;
                                                case -564325223:
                                                    if (kind.equals("MORE_TO_SEE")) {
                                                        cVar = c.f24807b;
                                                    } else if (!l.c(layoutDirection, "horizontal")) {
                                                    }
                                                    cVar2 = cVar;
                                                    break;
                                                case 308521336:
                                                    if (kind.equals(BaseProfileEpoxyController.TOP_MUSIC_VIDEOS)) {
                                                        cVar = c.f24804a;
                                                    } else if (!l.c(layoutDirection, "horizontal")) {
                                                    }
                                                    cVar2 = cVar;
                                                    break;
                                                case 352733998:
                                                    if (kind.equals(BaseProfileEpoxyController.COMPILATION_ALBUMS)) {
                                                        cVar = c.f24807b;
                                                    } else if (!l.c(layoutDirection, "horizontal")) {
                                                    }
                                                    cVar2 = cVar;
                                                    break;
                                                case 832546307:
                                                    if (kind.equals(BaseProfileEpoxyController.APPEARS_ON_ALBUMS)) {
                                                        cVar = c.f24807b;
                                                    } else if (!l.c(layoutDirection, "horizontal")) {
                                                    }
                                                    cVar2 = cVar;
                                                    break;
                                                case 1353476322:
                                                    if (kind.equals(BaseProfileEpoxyController.FULL_ALBUMS)) {
                                                        cVar = c.f24807b;
                                                    } else if (!l.c(layoutDirection, "horizontal")) {
                                                    }
                                                    cVar2 = cVar;
                                                    break;
                                                case 1676075749:
                                                    if (!kind.equals("ESSENTIALS")) {
                                                        if (!l.c(layoutDirection, "horizontal")) {
                                                        }
                                                        cVar2 = cVar;
                                                    }
                                                    break;
                                                case 1715104201:
                                                    if (kind.equals(ForYouModuleType.ARTIST_PLAYLISTS)) {
                                                        cVar = c.f24807b;
                                                    } else if (!l.c(layoutDirection, "horizontal")) {
                                                    }
                                                    cVar2 = cVar;
                                                    break;
                                                case 1933132772:
                                                    if (kind.equals("ALBUMS")) {
                                                        cVar = c.f24807b;
                                                    } else if (!l.c(layoutDirection, "horizontal")) {
                                                    }
                                                    cVar2 = cVar;
                                                    break;
                                                case 2094531883:
                                                    if (kind.equals(BaseProfileEpoxyController.SINGLES)) {
                                                        cVar = c.f24807b;
                                                    } else if (!l.c(layoutDirection, "horizontal")) {
                                                    }
                                                    cVar2 = cVar;
                                                    break;
                                                default:
                                                    if (!l.c(layoutDirection, "horizontal")) {
                                                    }
                                                    cVar2 = cVar;
                                                    break;
                                            }
                                            Objects.toString(cVar2);
                                            int i29 = i14;
                                            int i30 = i18;
                                            if (cVar2 != null) {
                                                int iJ = I.j(i21, i29, kind, i30);
                                                String strB3 = C5335f0.B(mediaEntity3);
                                                Attributes attributes14 = mediaEntity3.getAttributes();
                                                Map<String, List<String>> variants4 = (attributes14 == null || (display2 = attributes14.getDisplay()) == null) ? null : display2.getVariants();
                                                Map<String, List<String>> map6 = variants4 == null ? map4 : variants4;
                                                List<MediaEntity> listK2 = I.k(relationship11);
                                                if (!listK2.isEmpty()) {
                                                    U.E.f(LazyColumn, A.b.e("swiping-shelf-", id2), new H0.h(801303819, new Y(dVar, strA, i23, str10, kind, relationship11, relationship12, strB3, map6, listK2, cVar2, iJ, listK2, c5328d2), true), 2);
                                                }
                                                dVar = dVar;
                                                i21 = i21;
                                            } else {
                                                final int i31 = i23;
                                                final String str11 = kind;
                                                d dVar6 = dVar;
                                                int iJ2 = I.j(i21, i29, str11, i30);
                                                float f16 = str11.equals("ESSENTIALS") ? f15 : 0;
                                                Integer num2 = str11.equals("ESSENTIALS") ? num : str11.equals("MORE_TO_HEAR") ? numValueOf2 : null;
                                                final String strB4 = C5335f0.B(mediaEntity3);
                                                Attributes attributes15 = mediaEntity3.getAttributes();
                                                Map<String, List<String>> variants5 = (attributes15 == null || (display = attributes15.getDisplay()) == null) ? null : display.getVariants();
                                                if (variants5 != null) {
                                                    map4 = variants5;
                                                }
                                                List<MediaEntity> listK3 = I.k(relationship11);
                                                List<MediaEntity> listG0 = num2 != null ? v.G0(listK3, num2.intValue()) : listK3;
                                                if (listG0.isEmpty()) {
                                                    dVar = dVar6;
                                                    i21 = i21;
                                                } else {
                                                    List<MediaEntity> list = listG0;
                                                    String str12 = strA;
                                                    U.E.f(LazyColumn, "shelf-impression-" + str11 + "#" + i31, new H0.h(1216612993, new U(i31, dVar6, strA, str10), true), 2);
                                                    if (I.l(relationship11, strB4, list.size(), listK3.size())) {
                                                        str5 = str10;
                                                        final Map<String, List<String>> map7 = map4;
                                                        final C5328d c5328d8 = c5328d2;
                                                        p308oi.a aVar9 = new p308oi.a() { // from class: la.n
                                                            @Override // p308oi.a
                                                            public final Object invoke() {
                                                                c5328d8.f63898g.a(str11, relationship11, relationship12, str5, strB4, map7);
                                                                return Unit.f62964a;
                                                            }
                                                        };
                                                        c5328d3 = c5328d8;
                                                        map2 = map7;
                                                        aVar4 = aVar9;
                                                    } else {
                                                        map2 = map4;
                                                        str5 = str10;
                                                        c5328d3 = c5328d2;
                                                        aVar4 = null;
                                                    }
                                                    boolean z27 = iJ2 > 1;
                                                    U.E e11 = LazyColumn;
                                                    O0.i iVarH = O0.h(aVar7, f14, 0.0f, 2);
                                                    if (z27 || I.f63566d.contains(str11)) {
                                                        z23 = false;
                                                        f13 = f14;
                                                    } else {
                                                        z23 = false;
                                                        f13 = 0;
                                                    }
                                                    O0.i iVarJ = O0.j(aVar7, f13, 0.0f, z27 ? f14 : f14 / 2, 0.0f, 10);
                                                    if (str12 == null) {
                                                        str12 = str11;
                                                    }
                                                    i21 = i21;
                                                    float f17 = f16;
                                                    Rb.A a11 = new Rb.A(str11, map2);
                                                    q qVar = new q() { // from class: la.o
                                                        @Override // p308oi.q
                                                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                                            Integer num3 = (Integer) obj2;
                                                            num3.getClass();
                                                            List list2 = (List) obj3;
                                                            l.g(list2, "list");
                                                            l.g((ClickEvent.ClickTargetType) obj4, "<unused var>");
                                                            c5328d3.f63899h.k(str11, str5, list2, Integer.valueOf(i31), num3);
                                                            return Unit.f62964a;
                                                        }
                                                    };
                                                    H h3 = new H(c5328d3, i31, relationship11);
                                                    c5328d2 = c5328d3;
                                                    LazyColumn = e11;
                                                    dVar = dVar6;
                                                    id2 = id2;
                                                    R3.a(LazyColumn, iVarH, iVarJ, str5, list, str12, a11, iJ2, f17, aVar4, qVar, h3, 8);
                                                }
                                                z24 = true;
                                                U.E.f(LazyColumn, A.b.e("shelf-spacer-", id2), new H0.h(-2013515319, new Q(f15), true), 2);
                                            }
                                            z24 = true;
                                            U.E.f(LazyColumn, A.b.e("shelf-spacer-", id2), new H0.h(-2013515319, new Q(f15), true), 2);
                                        }
                                    }
                                    i22 = i25 + 1;
                                    c5390y = this;
                                    i23 = i24;
                                    i21 = i21;
                                    entities3 = entities3;
                                    z22 = z22;
                                    c5525w2 = c5525w2;
                                    length = length;
                                }
                                z24 = true;
                                i22 = i25 + 1;
                                c5390y = this;
                                i23 = i24;
                                i21 = i21;
                                entities3 = entities3;
                                z22 = z22;
                                c5525w2 = c5525w2;
                                length = length;
                            }
                        }
                        return Unit.f62964a;
                    }
                };
                c6994q = c6994qI;
                c6994q.t(lVar);
                objA9 = lVar;
            } else {
                c6994q = c6994qI;
            }
            c6994q.Y(false);
            C6994q c6994q2 = c6994q;
            C2403c.a(iVarA2, l10, t9, null, null, null, false, null, (p308oi.l) objA9, c6994q2, 0, 504);
            c6994qI = c6994q2;
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(bVar, mediaEntity, m2Var, z10, str, str2, str3, c5525w, c5328d, i10) { // from class: la.z

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ b f64273b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ MediaEntity f64274c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ m2 f64275d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f64276e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ String f64277f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ String f64278g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ String f64279h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ C5525w f64280j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ C5328d f64281k;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    m2 m2Var2 = this.f64275d;
                    C5525w c5525w2 = this.f64280j;
                    C5328d c5328d2 = this.f64281k;
                    I.c(this.f64272a, this.f64273b, this.f64274c, m2Var2, this.f64276e, this.f64277f, this.f64278g, this.f64279h, c5525w2, c5328d2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(d dVar, MediaEntity mediaEntity, Map<String, Boolean> map, InterfaceC6988n interfaceC6988n, final int i10) {
        d dVar2;
        final MediaEntity mediaEntity2;
        final Map<String, Boolean> map2;
        final d dVar3;
        C6994q c6994qI = interfaceC6988n.i(-1680496628);
        int i11 = (c6994qI.C(dVar) ? 4 : 2) | i10 | (c6994qI.C(mediaEntity) ? 32 : 16) | (c6994qI.C(map) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            dVar3 = dVar;
            mediaEntity2 = mediaEntity;
            map2 = map;
        } else {
            String id2 = mediaEntity.getId();
            if (id2 == null) {
                id2 = "";
            }
            String str = id2;
            c6994qI.P(-730646147);
            boolean zC = c6994qI.C(mediaEntity);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new F5.j(mediaEntity, 9);
                c6994qI.t(objA);
            }
            p308oi.a aVar = (p308oi.a) objA;
            c6994qI.Y(false);
            c6994qI.P(-730643659);
            boolean zO = c6994qI.O(str) | c6994qI.C(mediaEntity) | c6994qI.C(map) | c6994qI.C(dVar);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                dVar2 = dVar;
                C5213o0 c5213o0 = new C5213o0(str, mediaEntity, map, dVar2, 1);
                mediaEntity2 = mediaEntity;
                map2 = map;
                c6994qI.t(c5213o0);
                objA2 = c5213o0;
            } else {
                dVar2 = dVar;
                mediaEntity2 = mediaEntity;
                map2 = map;
            }
            c6994qI.Y(false);
            d dVar4 = dVar2;
            G.b.b(dVar4, str, map2, aVar, (p308oi.a) objA2, null, c6994qI, i11 & 910, 32);
            dVar3 = dVar4;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(mediaEntity2, map2, i10) { // from class: la.A

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ MediaEntity f63457b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Map f63458c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    MediaEntity mediaEntity3 = this.f63457b;
                    Map map3 = this.f63458c;
                    I.d(this.f63456a, mediaEntity3, map3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void e(MediaEntity mediaEntity, String str, String str2, float f10, InterfaceC6988n interfaceC6988n, final int i10) {
        final MediaEntity mediaEntity2;
        final String str3;
        final String str4;
        final float f11;
        C6994q c6994qI = interfaceC6988n.i(-789087148);
        int i11 = (c6994qI.C(mediaEntity) ? 4 : 2) | i10 | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(str2) ? 256 : 128) | (c6994qI.d(f10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            f11 = f10;
            str4 = str2;
            str3 = str;
            mediaEntity2 = mediaEntity;
        } else {
            C0.e(mediaEntity, str, str2, f10, c6994qI, i11 & 8190);
            mediaEntity2 = mediaEntity;
            str3 = str;
            str4 = str2;
            f11 = f10;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str3, str4, f11, i10) { // from class: la.m

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f64063b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f64064c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f64065d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    String str5 = this.f64064c;
                    float f12 = this.f64065d;
                    I.e(this.f64062a, this.f64063b, str5, f12, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void f(final d dVar, final String str, final int i10, final String str2, InterfaceC6988n interfaceC6988n, final int i11) {
        C6994q c6994qI = interfaceC6988n.i(411036443);
        int i12 = i11 | (c6994qI.C(dVar) ? 4 : 2) | (c6994qI.O(str) ? 32 : 16) | (c6994qI.e(i10) ? 256 : 128) | (c6994qI.O(str2) ? 2048 : 1024);
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Integer numValueOf = Integer.valueOf(i10);
            c6994qI.P(556491177);
            int i13 = i12 & 896;
            int i14 = i12 & 7168;
            boolean z10 = (i13 == 256) | (i14 == 2048);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10 || objA == c0912a) {
                objA = new p308oi.a() { // from class: la.t
                    @Override // p308oi.a
                    public final Object invoke() {
                        return "shelf index=" + i10 + " title=" + str2;
                    }
                };
                c6994qI.t(objA);
            }
            p308oi.a aVar = (p308oi.a) objA;
            c6994qI.Y(false);
            c6994qI.P(556493901);
            boolean zC = ((i12 & 112) == 32) | (i13 == 256) | (i14 == 2048) | c6994qI.C(dVar);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                objA2 = new p308oi.a() { // from class: la.u
                    @Override // p308oi.a
                    public final Object invoke() {
                        I.c(str, i10, "shelf", 0, null, str2, null, null, false, null, dVar, null, null, 7128);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            G.b.b(dVar, str, numValueOf, aVar, (p308oi.a) objA2, null, c6994qI, i12 & 1022, 32);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, i10, str2, i11) { // from class: la.v

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f64189b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f64190c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f64191d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    int i15 = this.f64190c;
                    String str3 = this.f64191d;
                    I.f(this.f64188a, this.f64189b, i15, str3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void g(float f10, final int i10, MediaEntity mediaEntity, String str, i2 i2Var, m2 m2Var, InterfaceC6988n interfaceC6988n) {
        float f11;
        final MediaEntity mediaEntity2;
        final String str2;
        final i2 i2Var2;
        final m2 m2Var2;
        C6994q c6994qI = interfaceC6988n.i(167280492);
        int i11 = (c6994qI.C(mediaEntity) ? 4 : 2) | i10 | (c6994qI.O(m2Var) ? 32 : 16) | (c6994qI.O(str) ? 256 : 128) | (c6994qI.d(f10) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            f11 = f10;
            m2Var2 = m2Var;
            i2Var2 = i2Var;
            str2 = str;
            mediaEntity2 = mediaEntity;
        } else {
            f11 = f10;
            T0.g(f11, (i11 & 126) | BR.showDescription | ((i11 << 3) & 7168) | (i11 & 57344), mediaEntity, str, i2Var, m2Var, c6994qI);
            mediaEntity2 = mediaEntity;
            str2 = str;
            i2Var2 = i2Var;
            m2Var2 = m2Var;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            final float f12 = f11;
            s0A0.f85921d = new p(f12, i10, mediaEntity2, str2, i2Var2, m2Var2) { // from class: la.s

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ MediaEntity f64156a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ m2 f64157b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f64158c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ i2 f64159d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ float f64160e;

                {
                    this.f64156a = mediaEntity2;
                    this.f64157b = m2Var2;
                    this.f64158c = str2;
                    this.f64159d = i2Var2;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(3073);
                    m2 m2Var3 = this.f64157b;
                    i2 i2Var3 = this.f64159d;
                    I.g(this.f64160e, iM, this.f64156a, this.f64158c, i2Var3, m2Var3, (InterfaceC6988n) obj);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(final ArtistViewModel artistViewModel, final MediaEntity mediaEntity, final String str, final String str2, final String str3, final p308oi.a<Unit> aVar, final C5328d c5328d, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-2090157755);
        int i11 = i10 | (c6994qI.C(artistViewModel) ? 4 : 2) | (c6994qI.C(mediaEntity) ? 32 : 16) | (c6994qI.O(str) ? 256 : 128) | (c6994qI.O(str2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(str3) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(aVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.O(c5328d) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && c6994qI.j()) {
            c6994qI.I();
        } else {
            InterfaceC7000t0 interfaceC7000t0M = m(artistViewModel, c6994qI);
            boolean zD = Rb.I.d(c6994qI);
            boolean zBooleanValue = ((Boolean) interfaceC7000t0M.getValue()).booleanValue();
            c6994qI.P(-352120749);
            int i12 = 3670016 & i11;
            boolean zC = (i12 == 1048576) | c6994qI.C(mediaEntity);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new k(c5328d, 1, mediaEntity);
                c6994qI.t(objA);
            }
            p308oi.a aVar2 = (p308oi.a) objA;
            c6994qI.Y(false);
            c6994qI.P(-352118797);
            boolean zC2 = (i12 == 1048576) | c6994qI.C(mediaEntity);
            Object objA2 = c6994qI.A();
            if (zC2 || objA2 == c0912a) {
                objA2 = new x(c5328d, 1, mediaEntity);
                c6994qI.t(objA2);
            }
            p308oi.a aVar3 = (p308oi.a) objA2;
            c6994qI.Y(false);
            c6994qI.P(-352116713);
            boolean zC3 = (i12 == 1048576) | c6994qI.C(mediaEntity);
            Object objA3 = c6994qI.A();
            if (zC3 || objA3 == c0912a) {
                objA3 = new G5.k(c5328d, 7, mediaEntity);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            T0.e(mediaEntity, str, str2, zBooleanValue, zD, str3, aVar2, aVar3, (p308oi.a) objA3, aVar, c6994qI, ((i11 << 12) & 1879048192) | ((i11 >> 3) & 1022) | ((i11 << 3) & 458752));
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(mediaEntity, str, str2, str3, aVar, c5328d, i10) { // from class: la.f

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ MediaEntity f63935b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ String f63936c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ String f63937d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ String f63938e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f63939f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ C5328d f63940g;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    p308oi.a aVar4 = this.f63939f;
                    C5328d c5328d2 = this.f63940g;
                    I.h(this.f63934a, this.f63935b, this.f63936c, this.f63937d, this.f63938e, aVar4, c5328d2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final boolean i(Relationship relationship) {
        MediaEntity[] entities;
        if (relationship != null && (entities = relationship.getEntities()) != null) {
            for (MediaEntity mediaEntity : entities) {
                if (mediaEntity.getAttributes() != null) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002f A[RETURN] */
    public static final int j(int i10, int i11, String str, int i12) {
        switch (str) {
            case "ALL_UPCOMING_CONCERTS":
            case "nearby-upcoming-concerts":
                return i11;
            case "MORE_TO_HEAR":
                return i10;
            case "ESSENTIALS":
                return i12;
            default:
                return 1;
        }
    }

    public static final List<MediaEntity> k(Relationship relationship) {
        MediaEntity[] entities;
        if (relationship == null || (entities = relationship.getEntities()) == null) {
            return p042bi.x.f36258a;
        }
        ArrayList arrayList = new ArrayList();
        for (MediaEntity mediaEntity : entities) {
            if (mediaEntity.getAttributes() != null) {
                arrayList.add(mediaEntity);
            }
        }
        return arrayList;
    }

    public static final boolean l(Relationship relationship, String str, int i10, int i11) {
        return C5335f0.A(relationship) || str != null || i11 > i10;
    }

    public static final InterfaceC7000t0 m(ArtistViewModel vm, InterfaceC6988n interfaceC6988n) {
        l.g(vm, "vm");
        interfaceC6988n.P(1379397734);
        InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(vm.isArtistFavoriteFlow(), interfaceC6988n);
        interfaceC6988n.J();
        return interfaceC7000t0C;
    }

    public static final String n(int i10) {
        return F9.c.a(i10, "featured/TOP_SONGS#");
    }
}
