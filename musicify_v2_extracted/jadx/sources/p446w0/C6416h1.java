package p446w0;

import B3.h;
import Ck.F;
import Ck.z0;
import H.C1174l0;
import Nj.G;
import S.C2057e;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.T0;
import T0.A;
import U.C2403c;
import U.L;
import U.M;
import U.O;
import com.apple.android.music.R;
import com.apple.android.music.common.views.N0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.profiles.E;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.o;
import p150gi.e;
import p150gi.i;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p425ui.f;
import p447w1.C6552g;
import p447w1.v;
import p466x0.P;
import p486y0.C6894n;
import p506z0.C6967e1;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: renamed from: w0.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6416h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final T0 f79178a = O0.b(24, 20, 0.0f, 8, 4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f79179b;

    /* JADX INFO: renamed from: w0.h1$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material3.DateRangePickerKt$DateRangePickerContent$1$1", f = "DateRangePicker.kt", l = {775}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f79180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ L f79181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f79182c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(L l, int i10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f79181b = l;
            this.f79182c = i10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f79181b, this.f79182c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f79180a;
            if (i10 == 0) {
                r.b(obj);
                L l = this.f79181b;
                int iH = l.h();
                int i11 = this.f79182c;
                if (iH != i11) {
                    this.f79180a = 1;
                    l.getClass();
                    Object objA = l.a(K.O0.Default, new M(l, i11, 0, null), this);
                    if (objA != aVar) {
                        objA = Unit.f62964a;
                    }
                    if (objA == aVar) {
                        return aVar;
                    }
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

    /* JADX INFO: renamed from: w0.h1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Long f79183a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Long f79184b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p<Long, Long, Unit> f79185c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ L f79186d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ f f79187e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p466x0.M f79188f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ P f79189g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ H0 f79190h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ F0 f79191j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ p466x0.L f79192k;
        public final /* synthetic */ Z3 l;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Long l, Long l10, p<? super Long, ? super Long, Unit> pVar, L l11, f fVar, p466x0.M m10, P p8, H0 h3, F0 f10, p466x0.L l12, Z3 z10) {
            this.f79183a = l;
            this.f79184b = l10;
            this.f79185c = pVar;
            this.f79186d = l11;
            this.f79187e = fVar;
            this.f79188f = m10;
            this.f79189g = p8;
            this.f79190h = h3;
            this.f79191j = f10;
            this.f79192k = l12;
            this.l = z10;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    S s10 = V.f85954a;
                    C6967e1 c6967e1 = new C6967e1(interfaceC6988n2.p());
                    interfaceC6988n2.t(c6967e1);
                    objA = c6967e1;
                }
                G g10 = (G) objA;
                String strL = h.l(interfaceC6988n2, R.string.m3c_date_range_picker_scroll_to_previous_month);
                String strL2 = h.l(interfaceC6988n2, R.string.m3c_date_range_picker_scroll_to_next_month);
                final Long l = this.f79183a;
                boolean zO = interfaceC6988n2.O(l);
                final Long l10 = this.f79184b;
                boolean zO2 = zO | interfaceC6988n2.O(l10);
                final p<Long, Long, Unit> pVar = this.f79185c;
                boolean zO3 = zO2 | interfaceC6988n2.O(pVar);
                Object objA2 = interfaceC6988n2.A();
                if (zO3 || objA2 == c0912a) {
                    objA2 = new l() { // from class: w0.j1
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            Long l11 = (Long) obj;
                            long jLongValue = l11.longValue();
                            T0 t9 = C6416h1.f79178a;
                            Long l12 = l;
                            Long l13 = l10;
                            p pVar2 = pVar;
                            if (!(l12 == null && l13 == null) && ((l12 == null || l13 == null) && l12 != null && jLongValue >= l12.longValue())) {
                                pVar2.invoke(l12, l11);
                            } else {
                                pVar2.invoke(l11, null);
                            }
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA2);
                }
                final l lVar = (l) objA2;
                L l11 = this.f79186d;
                final List listT = o.t(new C6552g(strL, new z0(l11, 5, g10)), new C6552g(strL2, new E(l11, 3, g10)));
                O0.i.a aVar = O0.i.a.f14365a;
                Object objA3 = interfaceC6988n2.A();
                if (objA3 == c0912a) {
                    objA3 = new Sa.E(7);
                    interfaceC6988n2.t(objA3);
                }
                O0.i iVarB = v.b(aVar, false, (l) objA3);
                boolean zC = interfaceC6988n2.C(this.f79187e) | interfaceC6988n2.C(this.f79188f) | interfaceC6988n2.O(this.f79189g) | interfaceC6988n2.C(this.f79190h) | interfaceC6988n2.C(listT);
                final F0 f10 = this.f79191j;
                boolean zO4 = zC | interfaceC6988n2.O(f10) | interfaceC6988n2.O(l) | interfaceC6988n2.O(l10) | interfaceC6988n2.O(lVar) | interfaceC6988n2.O(this.f79192k) | interfaceC6988n2.O(this.l);
                Object objA4 = interfaceC6988n2.A();
                if (zO4 || objA4 == c0912a) {
                    final p466x0.L l12 = this.f79192k;
                    final H0 h3 = this.f79190h;
                    final f fVar = this.f79187e;
                    final p466x0.M m10 = this.f79188f;
                    final P p8 = this.f79189g;
                    final Long l13 = this.f79183a;
                    final Long l14 = this.f79184b;
                    final Z3 z10 = this.l;
                    l lVar2 = new l() { // from class: w0.k1
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            float f11 = U0.f78631a;
                            f fVar2 = fVar;
                            U.E.d((U.E) obj, ((fVar2.f76977b - fVar2.f76976a) + 1) * 12, null, new H0.h(682334170, new C6451m1(m10, p8, l13, l14, lVar, l12, h3, z10, f10, listT), true), 6);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(lVar2);
                    objA4 = lVar2;
                }
                C2403c.a(iVarB, this.f79186d, null, null, null, null, false, null, (l) objA4, interfaceC6988n2, 0, 508);
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: w0.h1$c */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$2$1", f = "DateRangePicker.kt", l = {901}, m = "invokeSuspend")
    public static final class c extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f79193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ L f79194b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ l<Long, Unit> f79195c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p466x0.M f79196d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ f f79197e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(L l, l<? super Long, Unit> lVar, p466x0.M m10, f fVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f79194b = l;
            this.f79195c = lVar;
            this.f79196d = m10;
            this.f79197e = fVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f79194b, this.f79195c, this.f79196d, this.f79197e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f79193a;
            if (i10 == 0) {
                r.b(obj);
                this.f79193a = 1;
                float f10 = U0.f78631a;
                L l = this.f79194b;
                Object objCollect = C4.f.l(new F(l, 8)).collect(new X0(l, this.f79195c, this.f79196d, this.f79197e), this);
                if (objCollect != aVar) {
                    objCollect = Unit.f62964a;
                }
                if (objCollect == aVar) {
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

    static {
        float f10 = 64;
        float f11 = 12;
        O0.b(f10, 0.0f, f11, 0.0f, 10);
        O0.b(f10, 0.0f, f11, f11, 2);
        f79179b = 60;
    }

    public static final void a(final C6472p1 c6472p1, final O0.i iVar, H0 h3, final F0 f10, final H0.h hVar, final H0.h hVar2, final boolean z10, A a10, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final H0 h10;
        final A a11;
        H0 h11;
        int i12;
        A a12;
        H0.h hVarC;
        C6994q c6994qI = interfaceC6988n.i(1969726368);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(c6472p1) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(iVar) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.O(f10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.C(hVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(hVar2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.c(z10) ? 1048576 : 524288;
        }
        int i13 = i11 | 12582912;
        if (c6994qI.s(i13 & 1, (4793491 & i13) != 4793490)) {
            c6994qI.z0();
            int i14 = i10 & 1;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (i14 == 0 || c6994qI.g0()) {
                Object objA = c6994qI.A();
                if (objA == c0912a) {
                    f fVar = G0.f78193a;
                    objA = new I0();
                    c6994qI.t(objA);
                }
                h11 = (H0) objA;
                i12 = i13 & (-897);
                Object objA2 = c6994qI.A();
                if (objA2 == c0912a) {
                    objA2 = new A();
                    c6994qI.t(objA2);
                }
                a12 = (A) objA2;
            } else {
                c6994qI.I();
                i12 = i13 & (-897);
                h11 = h3;
                a12 = a10;
            }
            int i15 = i12;
            c6994qI.Z();
            boolean zO = c6994qI.O(c6472p1.f79582b);
            Object objA3 = c6994qI.A();
            if (zO || objA3 == c0912a) {
                objA3 = c6472p1.f79583c;
                c6994qI.t(objA3);
            }
            p466x0.M m10 = (p466x0.M) objA3;
            if (z10) {
                c6994qI.P(-2018438858);
                hVarC = H0.i.c(1343236786, true, new C6402f1(c6472p1, f10), c6994qI);
                c6994qI.Y(false);
            } else {
                c6994qI.P(-2018051234);
                c6994qI.Y(false);
                hVarC = null;
            }
            H0 h12 = h11;
            A a13 = a12;
            int i16 = i15 >> 9;
            U0.a(iVar, hVar, hVar2, hVarC, f10, o6.a(C6894n.f84661t, c6994qI), C6894n.f84660s - f79179b, H0.i.c(684885105, true, new C6409g1(c6472p1, m10, h12, f10, a13), c6994qI), c6994qI, ((i15 >> 3) & 14) | 14155776 | (i16 & 112) | (i16 & 896) | (57344 & (i15 << 3)));
            h10 = h12;
            a11 = a13;
        } else {
            c6994qI.I();
            h10 = h3;
            a11 = a10;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.a1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    C6472p1 c6472p2 = c6472p1;
                    F0 f11 = f10;
                    boolean z11 = z10;
                    A a14 = a11;
                    C6416h1.a(c6472p2, iVar, h10, f11, hVar, hVar2, z11, a14, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final Long l, final Long l10, final long j10, final p<? super Long, ? super Long, Unit> pVar, final l<? super Long, Unit> lVar, final p466x0.M m10, final f fVar, final H0 h3, final Z3 z10, final F0 f10, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-787063721);
        int i11 = i10 | (c6994qI.O(l) ? 4 : 2) | (c6994qI.O(l10) ? 32 : 16) | (c6994qI.f(j10) ? 256 : 128) | (c6994qI.C(pVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(lVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(m10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(fVar) ? 1048576 : 524288) | (c6994qI.O(h3) ? 8388608 : 4194304) | (c6994qI.O(z10) ? 67108864 : 33554432) | (c6994qI.O(f10) ? 536870912 : 268435456);
        if (c6994qI.s(i11 & 1, (306783379 & i11) != 306783378)) {
            P pF = m10.f(j10);
            pF.getClass();
            int i12 = (((pF.f82552a - fVar.f76976a) * 12) + pF.f82553b) - 1;
            if (i12 < 0) {
                i12 = 0;
            }
            L lA = O.a(i12, c6994qI, 2);
            Integer numValueOf = Integer.valueOf(i12);
            boolean zO = c6994qI.O(lA) | c6994qI.e(i12);
            Object objA = c6994qI.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new a(lA, i12, null);
                c6994qI.t(objA);
            }
            V.g(numValueOf, (p) objA, c6994qI);
            O0.i iVarH = O0.h(O0.i.a.f14365a, U0.f78632b, 0.0f, 2);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iK = c6994qI.K();
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarH, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (c6994qI.f86139S || !kotlin.jvm.internal.l.c(c6994qI.A(), Integer.valueOf(iK))) {
                F9.b.b(iK, c6994qI, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            U0.g(f10, m10, c6994qI, ((i11 >> 27) & 14) | ((i11 >> 12) & 112));
            d(lA, l, l10, pVar, lVar, m10, fVar, h3, z10, f10, c6994qI, ((i11 << 3) & 1008) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | (29360128 & i11) | (234881024 & i11) | (i11 & 1879048192));
            c6994qI.Y(true);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(l, l10, j10, pVar, lVar, m10, fVar, h3, z10, f10, i10) { // from class: w0.c1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Long f78985a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Long f78986b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f78987c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p f78988d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ l f78989e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ p466x0.M f78990f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ f f78991g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ H0 f78992h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ Z3 f78993j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ F0 f78994k;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    F0 f11 = this.f78994k;
                    C6416h1.b(this.f78985a, this.f78986b, this.f78987c, this.f78988d, this.f78989e, this.f78990f, this.f78991g, this.f78992h, this.f78993j, f11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final Long l, final Long l10, final long j10, final int i10, final p pVar, final l lVar, final p466x0.M m10, final f fVar, final H0 h3, final Z3 z10, final F0 f10, final A a10, InterfaceC6988n interfaceC6988n, final int i11) {
        C6994q c6994qI = interfaceC6988n.i(621028059);
        int i12 = i11 | (c6994qI.O(l) ? 4 : 2) | (c6994qI.O(l10) ? 32 : 16) | (c6994qI.f(j10) ? 256 : 128) | (c6994qI.e(i10) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(pVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(lVar) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(m10) ? 1048576 : 524288) | (c6994qI.C(fVar) ? 8388608 : 4194304) | (c6994qI.O(h3) ? 67108864 : 33554432) | (c6994qI.O(z10) ? 536870912 : 268435456);
        if (c6994qI.s(i12 & 1, ((i12 & 306783379) == 306783378 && (((c6994qI.O(f10) ? (char) 4 : (char) 2) | (c6994qI.O(a10) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            I.E eB = U2.b(p486y0.A.FastEffects, c6994qI);
            O0.i.a aVar = O0.i.a.f14365a;
            Object objA = c6994qI.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new N0(5);
                c6994qI.t(objA);
            }
            C1174l0.b(new C6534y1(i10), v.b(aVar, false, (l) objA), eB, null, H0.i.c(-773828161, true, new C6423i1(l, l10, j10, pVar, lVar, m10, fVar, h3, z10, f10, a10), c6994qI), c6994qI, ((i12 >> 9) & 14) | 24576, 8);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(l, l10, j10, i10, pVar, lVar, m10, fVar, h3, z10, f10, a10, i11) { // from class: w0.b1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Long f78933a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ Long f78934b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f78935c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f78936d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p f78937e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ l f78938f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ p466x0.M f78939g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ f f78940h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ H0 f78941j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ Z3 f78942k;
                public final /* synthetic */ F0 l;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                public final /* synthetic */ A f78943x;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    F0 f11 = this.l;
                    A a11 = this.f78943x;
                    C6416h1.c(this.f78933a, this.f78934b, this.f78935c, this.f78936d, this.f78937e, this.f78938f, this.f78939g, this.f78940h, this.f78941j, this.f78942k, f11, a11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(L l, final Long l10, final Long l11, final p<? super Long, ? super Long, Unit> pVar, final l<? super Long, Unit> lVar, final p466x0.M m10, final f fVar, final H0 h3, final Z3 z10, final F0 f10, InterfaceC6988n interfaceC6988n, final int i10) {
        Long l12;
        Object cVar;
        final L l13 = l;
        C6994q c6994qI = interfaceC6988n.i(1257365001);
        int i11 = (c6994qI.O(l13) ? 4 : 2) | i10;
        if ((i10 & 48) == 0) {
            l12 = l10;
            i11 |= c6994qI.O(l12) ? 32 : 16;
        } else {
            l12 = l10;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(l11) ? 256 : 128;
        }
        int i12 = i11 | (c6994qI.C(pVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(lVar) ? 16384 : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.C(m10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.C(fVar) ? 1048576 : 524288) | (c6994qI.O(h3) ? 8388608 : 4194304) | (c6994qI.O(z10) ? 67108864 : 33554432) | (c6994qI.O(f10) ? 536870912 : 268435456);
        if (c6994qI.s(i12 & 1, (i12 & 306783379) != 306783378)) {
            p466x0.L lG = m10.g();
            boolean zO = c6994qI.O(fVar);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = m10.e(fVar.f76976a, 1);
                c6994qI.t(objA);
            }
            boolean z11 = true;
            S5.a(o6.a(C6894n.f84648f, c6994qI), H0.i.c(1090773432, true, new b(l12, l11, pVar, l13, fVar, m10, (P) objA, h3, f10, lG, z10), c6994qI), c6994qI, 48);
            boolean z12 = (i12 & 14) == 4;
            if ((i12 & 57344) != 16384) {
                z11 = false;
            }
            boolean zC = z12 | z11 | c6994qI.C(m10) | c6994qI.C(fVar);
            Object objA2 = c6994qI.A();
            if (zC || objA2 == c0912a) {
                l13 = l;
                cVar = new c(l13, lVar, m10, fVar, null);
                c6994qI.t(cVar);
            } else {
                cVar = objA2;
                l13 = l;
            }
            V.g(l13, (p) cVar, c6994qI);
        } else {
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: w0.d1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    F0 f11 = f10;
                    C6416h1.d(l13, l10, l11, pVar, lVar, m10, fVar, h3, z10, f11, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
