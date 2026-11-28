package p221k8;

import Ba.M;
import Ba.N;
import G4.C1135c;
import H.S;
import I.B0;
import J3.C1366x;
import N8.q;
import Nj.G;
import Qj.InterfaceC1833h;
import Qj.m0;
import Rb.n;
import S.C2057e;
import S.C2058e0;
import S.C2062f1;
import S.C2076l;
import S.C2093u;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.C2104z0;
import S.H;
import S.InterfaceC2095v;
import S.O0;
import S.u1;
import S.w1;
import S.y1;
import Sb.B3;
import T0.InterfaceC2347o;
import Ta.C2386k;
import U.L;
import U.O;
import V.F;
import V0.C2558y;
import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.apple.android.music.R;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.concerts.z;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4148f0;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.i;
import p200j8.C;
import p200j8.C5094c;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p312p1.C5675o0;
import p378s7.m;
import p446w0.B5;
import p446w0.C6478q0;
import p446w0.C6510u5;
import p446w0.C6541z1;
import p486y0.C6896p;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W0 {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.composables.ConcertHubLocationContentKt$ConcertHubLocationContent$1$1", f = "ConcertHubLocationContent.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f62227a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC2347o f62228b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z10, InterfaceC2347o interfaceC2347o, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f62227a = z10;
            this.f62228b = interfaceC2347o;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f62227a, this.f62228b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            if (!this.f62227a) {
                this.f62228b.x(false);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.composables.ConcertHubLocationContentKt$ConcertHubLocationContent$2$1", f = "ConcertHubLocationContent.kt", l = {95}, m = "invokeSuspend")
    public static final class b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62229a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ L f62230b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC2347o f62231c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC2347o f62232a;

            public a(InterfaceC2347o interfaceC2347o) {
                this.f62232a = interfaceC2347o;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                if (((Boolean) obj).booleanValue()) {
                    this.f62232a.x(false);
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(L l, InterfaceC2347o interfaceC2347o, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f62230b = l;
            this.f62231c = interfaceC2347o;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f62230b, this.f62231c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f62229a;
            if (i10 == 0) {
                r.b(obj);
                m0 m0VarL = C4.f.l(new M(this.f62230b, 8));
                a aVar2 = new a(this.f62231c);
                this.f62229a = 1;
                if (m0VarL.collect(aVar2, this) == aVar) {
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
    @p150gi.e(c = "com.apple.android.music.concerts.composables.ConcertHubLocationContentKt$ConcertHubLocationContent$3$1", f = "ConcertHubLocationContent.kt", l = {}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f62233a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q f62234b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z10, q qVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f62233a = z10;
            this.f62234b = qVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f62233a, this.f62234b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            if (this.f62233a) {
                com.apple.android.music.metrics.c.h(this.f62234b, ClickEvent.ClickTargetType.searchBar, ClickEvent.ClickActionType.SEARCH, "searchLocations", null, null, null, null, null, null, 1008);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.concerts.composables.ConcertHubLocationContentKt$ConcertHubLocationContent$4$1$1", f = "ConcertHubLocationContent.kt", l = {BR.hasVariation}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ L f62236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0<Boolean> f62237c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ L f62238a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ InterfaceC7000t0<Boolean> f62239b;

            public a(L l, InterfaceC7000t0<Boolean> interfaceC7000t0) {
                this.f62238a = l;
                this.f62239b = interfaceC7000t0;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                if (!((Boolean) obj).booleanValue()) {
                    L l = this.f62238a;
                    this.f62239b.setValue(Boolean.valueOf(l.h() > 0 || l.i() > 0));
                }
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(L l, InterfaceC7000t0<Boolean> interfaceC7000t0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f62236b = l;
            this.f62237c = interfaceC7000t0;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f62236b, this.f62237c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f62235a;
            if (i10 == 0) {
                r.b(obj);
                L l = this.f62236b;
                m0 m0VarL = C4.f.l(new N(l, 7));
                a aVar2 = new a(l, this.f62237c);
                this.f62235a = 1;
                if (m0VarL.collect(aVar2, this) == aVar) {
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
    public static final class e implements p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H0.h f62240a;

        public e(H0.h hVar) {
            this.f62240a = hVar;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2095v BoxWithConstraints = interfaceC2095v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                this.f62240a.invoke(new O1.f(BoxWithConstraints.e()), interfaceC6988n2, 48);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ H0.h f62241a;

        public f(H0.h hVar) {
            this.f62241a = hVar;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2095v BoxWithConstraints = interfaceC2095v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                this.f62241a.invoke(new O1.f(BoxWithConstraints.e()), interfaceC6988n2, 48);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements p308oi.q<O1.f, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ L f62242a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f62243b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ z f62244c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C f62245d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ B3<C> f62246e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ C f62247f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<C, Unit> f62248g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ ConcertHubLocationPickerFragment.c f62249h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ ConcertHubLocationPickerFragment.d f62250j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ q f62251k;

        public g(L l, String str, z zVar, C c10, B3 b10, C c11, p308oi.l lVar, ConcertHubLocationPickerFragment.c cVar, ConcertHubLocationPickerFragment.d dVar, q qVar) {
            this.f62242a = l;
            this.f62243b = str;
            this.f62244c = zVar;
            this.f62245d = c10;
            this.f62246e = b10;
            this.f62247f = c11;
            this.f62248g = lVar;
            this.f62249h = cVar;
            this.f62250j = dVar;
            this.f62251k = qVar;
        }

        @Override // p308oi.q
        public final Unit invoke(O1.f fVar, InterfaceC6988n interfaceC6988n, Integer num) {
            float f10 = fVar.f14397a;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.d(f10) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                ConcertHubLocationPickerFragment.d dVar = this.f62250j;
                U0.a(this.f62242a, this.f62243b, this.f62244c, this.f62245d, this.f62246e, this.f62247f, this.f62248g, this.f62249h, dVar, f10, this.f62251k, interfaceC6988n2, (iIntValue << 27) & 1879048192);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f62252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ConcertHubLocationPickerFragment.a f62253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ q f62254c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC2347o f62255d;

        public h(String str, ConcertHubLocationPickerFragment.a aVar, q qVar, InterfaceC2347o interfaceC2347o) {
            this.f62252a = str;
            this.f62253b = aVar;
            this.f62254c = qVar;
            this.f62255d = interfaceC2347o;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String str = this.f62252a;
                if (str == null) {
                    str = "";
                }
                interfaceC6988n2.P(-1905111680);
                q qVar = this.f62254c;
                boolean zC = interfaceC6988n2.C(qVar);
                InterfaceC2347o interfaceC2347o = this.f62255d;
                boolean zC2 = zC | interfaceC6988n2.C(interfaceC2347o);
                Object objA = interfaceC6988n2.A();
                if (zC2 || objA == InterfaceC6988n.a.f86081a) {
                    objA = new u1(qVar, 3, interfaceC2347o);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                W0.b(str, this.f62253b, (p308oi.l) objA, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final C5094c locationPickerState, final boolean z10, final float f10, final p308oi.a<Unit> onDismiss, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        boolean z11;
        l.g(locationPickerState, "locationPickerState");
        l.g(onDismiss, "onDismiss");
        C6994q c6994qI = interfaceC6988n.i(1353736959);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(locationPickerState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.c(z10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.d(f10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.C(onDismiss) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            q qVar = (q) c6994qI.y(n.f17014i);
            E1 e10 = C5675o0.f67967i;
            InterfaceC2347o interfaceC2347o = (InterfaceC2347o) c6994qI.y(e10);
            L lA = O.a(0, c6994qI, 3);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            Boolean bool = (Boolean) w1.a.c(c6994qI).f18869c.f18724d.getValue();
            boolean zBooleanValue = bool.booleanValue();
            c6994qI.P(133064590);
            boolean zC = c6994qI.c(zBooleanValue) | c6994qI.C(interfaceC2347o);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC || objA == c0912a) {
                objA = new a(zBooleanValue, interfaceC2347o, null);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            V.g(bool, (p) objA, c6994qI);
            Unit unit = Unit.f62964a;
            c6994qI.P(133068396);
            boolean zO = c6994qI.O(lA) | c6994qI.C(interfaceC2347o);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = new b(lA, interfaceC2347o, null);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            V.g(unit, (p) objA2, c6994qI);
            c6994qI.P(133075662);
            boolean zC2 = c6994qI.c(zBooleanValue) | c6994qI.C(qVar);
            Object objA3 = c6994qI.A();
            if (zC2 || objA3 == c0912a) {
                objA3 = new c(zBooleanValue, qVar, null);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            V.g(bool, (p) objA3, c6994qI);
            c6994qI.P(133087268);
            ConcertHubLocationPickerFragment.b bVar = locationPickerState.f60289g;
            boolean zO2 = ((i11 & 7168) == 2048) | c6994qI.O(bVar);
            Object objA4 = c6994qI.A();
            if (zO2 || objA4 == c0912a) {
                objA4 = new F(bVar, 4, onDismiss);
                c6994qI.t(objA4);
            }
            c6994qI.Y(false);
            ConcertHubLocationPickerFragment.a aVar = locationPickerState.f60288f;
            String str = locationPickerState.f60286d;
            H0.h hVarC = H0.i.c(2137006405, true, new h(str, aVar, qVar, interfaceC2347o), c6994qI);
            H0.h hVarC2 = H0.i.c(1481801847, true, new g(lA, str, locationPickerState.f60287e, locationPickerState.f60284b, locationPickerState.f60285c, locationPickerState.f60283a, (p308oi.l) objA4, locationPickerState.f60290h, locationPickerState.f60291i, qVar), c6994qI);
            O0.i.a aVar2 = O0.i.a.f14365a;
            O0.i iVarF = C2062f1.f(O0.h(ExtensionsKt.b(aVar2, "concert_hub_location_screen", c6994qI), ((p036bc.l) c6994qI.y(n.f17008c)).f35817b, 0.0f, 2), f10);
            l.g(iVarF, "<this>");
            c6994qI.P(1639865825);
            InterfaceC2347o interfaceC2347o2 = (InterfaceC2347o) c6994qI.y(e10);
            c6994qI.P(-1538104014);
            boolean zC3 = c6994qI.C(interfaceC2347o2);
            Object objA5 = c6994qI.A();
            if (zC3 || objA5 == c0912a) {
                objA5 = new C4148f0(interfaceC2347o2);
                c6994qI.t(objA5);
            }
            c6994qI.Y(false);
            O0.i iVarB = p173i1.M.b(iVarF, interfaceC2347o2, (PointerInputEventHandler) objA5);
            c6994qI.Y(false);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarB, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar3);
            } else {
                c6994qI.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, c6994qI);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T, eVar, c6994qI);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar2 = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf, bVar2);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, c6994qI);
            float f11 = X0.f62270d;
            E1.M.c(C2062f1.f(aVar2, f11), c6994qI);
            c6994qI.P(-1905065546);
            Object objA6 = c6994qI.A();
            if (objA6 == c0912a) {
                objA6 = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA6);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA6;
            c6994qI.Y(false);
            c6994qI.P(-1905063224);
            boolean zO3 = c6994qI.O(lA);
            Object objA7 = c6994qI.A();
            if (zO3 || objA7 == c0912a) {
                objA7 = new d(lA, interfaceC7000t0, null);
                c6994qI.t(objA7);
            }
            c6994qI.Y(false);
            V.g(unit, (p) objA7, c6994qI);
            S.f(!(!(str == null || str.length() == 0) || zBooleanValue || ((Boolean) interfaceC7000t0.getValue()).booleanValue()), new C2058e0(O0.c.a.f14351n), C2386k.f21325a, C2386k.f21326b, null, C5206m.f62433a, c6994qI, 1600518, 16);
            c6994qI = c6994qI;
            O0.e eVar2 = O0.c.a.f14339a;
            if (z10) {
                c6994qI.P(1073785591);
                O0.i iVarJ = O0.j(aVar2, 0.0f, 0.0f, 0.0f, f11, 7);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar2, false);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                J0 j0T2 = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVarJ, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar3);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D, cVar, c6994qI);
                H1.c(j0T2, eVar, c6994qI);
                C1366x.f(iHashCode2, c6994qI, bVar2, c6994qI, c0784a);
                H1.c(iVarC2, dVar, c6994qI);
                B0.g(6, hVarC, c6994qI, true);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                C2093u.a(O0.j(new C2100x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 0.0f, 0.0f, X0.f62269c, 7), null, H0.i.c(429863544, true, new e(hVarC2), c6994qI), c6994qI, 3072, 6);
                c6994qI.Y(false);
                z11 = true;
            } else {
                c6994qI.P(1074227031);
                if (1.0f <= 0.0d) {
                    T.a.a("invalid weight; must be greater than zero");
                }
                C2093u.a(new C2100x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), null, H0.i.c(-1403066225, true, new f(hVarC2), c6994qI), c6994qI, 3072, 6);
                O0.i iVarC3 = y1.c(aVar2, new C2104z0(new H(w1.a.c(c6994qI).f18869c, w1.a.c(c6994qI).f18871e), 32));
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar2, false);
                int iHashCode3 = Long.hashCode(c6994qI.f86140T);
                J0 j0T3 = c6994qI.T();
                O0.i iVarC4 = O0.h.c(iVarC3, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar3);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D2, cVar, c6994qI);
                H1.c(j0T3, eVar, c6994qI);
                C1366x.f(iHashCode3, c6994qI, bVar2, c6994qI, c0784a);
                H1.c(iVarC4, dVar, c6994qI);
                z11 = true;
                C1135c.e(6, hVarC, c6994qI, true, false);
            }
            c6994qI.Y(z11);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: k8.V0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    float f12 = f10;
                    a aVar4 = onDismiss;
                    W0.a(locationPickerState, z10, f12, aVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(String str, ConcertHubLocationPickerFragment.a aVar, p308oi.l lVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(564366568);
        int i11 = i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.C(aVar) ? 32 : 16) | (c6994qI.C(lVar) ? 256 : 128);
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i iVarH = O0.h(C2062f1.e(O0.i.a.f14365a, 1.0f), 0.0f, X0.f62268b, 1);
            float f10 = C6541z1.f80028a;
            O0.i iVarA = K.E.a(1, C6478q0.e(C6896p.f84676a, c6994qI), iVarH, ((p036bc.f) c6994qI.y(n.f17011f)).f35679d);
            E1 e10 = n.f17009d;
            long j10 = ((p036bc.a) c6994qI.y(e10)).f35614A;
            c6994qI.P(-922856394);
            B5 b10 = B5.f78004a;
            long jB = C2558y.b(C2558y.f23307e, 0.2f);
            long j11 = C2558y.f23310h;
            C6510u5 c6510u5D = B5.d(((p036bc.a) c6994qI.y(e10)).f35667z, ((p036bc.a) c6994qI.y(e10)).f35667z, C2558y.b(j11, 0.4f), jB, 0L, 0L, ((p036bc.a) c6994qI.y(e10)).f35667z, j11, j11, j11, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c6994qI, 2147469004, 4095);
            c6994qI = c6994qI;
            c6994qI.Y(false);
            int i12 = i11 << 3;
            m.a(iVarA, str, aVar, null, C5206m.f62434b, R.drawable.search_mag_icon, c6510u5D, j10, 0, lVar, c6994qI, (i12 & 896) | (i12 & 112) | 221184 | ((i11 << 21) & 1879048192), BR.isUsedInSwipingLists);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new com.apple.android.music.collection2.fragment.e(str, aVar, lVar, i10, 1);
        }
    }
}
