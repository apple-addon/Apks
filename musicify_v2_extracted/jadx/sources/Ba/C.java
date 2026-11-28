package Ba;

import C3.C0984b;
import H.C1182p0;
import I.C1251m;
import I.R0;
import J3.C1344j;
import J3.C1366x;
import K.C1552p;
import K.C1565w;
import K.i1;
import K.p1;
import Qj.InterfaceC1833h;
import Qj.m0;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2093u;
import S.C2099x;
import S.C2103z;
import S.C2104z0;
import S.InterfaceC2095v;
import S.O0;
import S.Y0;
import S.w1;
import S.y1;
import V0.AbstractC2555v;
import V0.C2558y;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC2919q;
import com.apple.android.music.R;
import com.apple.android.music.common.NavTabsViewModel;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import eightbitlab.com.blurview.BlurTarget;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p252m1.InterfaceC5434a0;
import p268mh.C5511h;
import p268mh.C5525w;
import p291o1.InterfaceC5563g;
import p312p1.C5675o0;
import p446w0.C3;
import p446w0.C6511v;
import p446w0.C6519w0;
import p446w0.R1;
import p446w0.S5;
import p446w0.k6;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f988a = new C();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f989b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f990c = 30;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f991d = 48;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ NavTabsViewModel f992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<d> f993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f995d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ p025b1.d f996e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f997f;

        public a(NavTabsViewModel navTabsViewModel, List list, p308oi.a aVar, InterfaceC7000t0 interfaceC7000t0, p025b1.d dVar, p308oi.a aVar2) {
            this.f992a = navTabsViewModel;
            this.f993b = list;
            this.f994c = aVar;
            this.f995d = interfaceC7000t0;
            this.f996e = dVar;
            this.f997f = aVar2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                interfaceC6988n2.P(652632224);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = C4.f.h(Boolean.FALSE);
                    interfaceC6988n2.t(objA);
                }
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
                interfaceC6988n2.J();
                p252m1.A topNavTabsCoordinates = this.f992a.getTopNavTabsCoordinates();
                boolean zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
                interfaceC6988n2.P(652644046);
                boolean zC = interfaceC6988n2.c(zBooleanValue) | interfaceC6988n2.O(this.f993b) | interfaceC6988n2.O(this.f994c) | interfaceC6988n2.O(topNavTabsCoordinates);
                Object objA2 = interfaceC6988n2.A();
                InterfaceC7000t0 interfaceC7000t1 = this.f995d;
                if (zC || objA2 == c0912a) {
                    boolean zBooleanValue2 = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
                    List<d> list = this.f993b;
                    p308oi.a<Unit> aVar = this.f994c;
                    objA2 = !zBooleanValue2 ? new H0.h(-908455304, new C0981y(list, aVar, interfaceC7000t1, topNavTabsCoordinates, interfaceC7000t0), true) : new H0.h(1608907457, new B(list, aVar, interfaceC7000t1), true);
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                float f10 = k6.f79333a;
                C6511v.b(V.f1053d, null, H0.i.c(-1350852881, true, new C0979w(this.f996e, this.f997f, interfaceC7000t1), interfaceC6988n2), (p308oi.q) objA2, 0.0f, null, k6.a(C2558y.f23310h, interfaceC6988n2), interfaceC6988n2, BR.showMoreOptionsButton, BR.highlighted);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<InterfaceC2095v, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f998a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p507z1.X f999b;

        public b(String str, p507z1.X x10) {
            this.f998a = str;
            this.f999b = x10;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2095v BoxWithConstraints = interfaceC2095v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p507z1.T tA = p507z1.U.a(interfaceC6988n2);
                interfaceC6988n2.P(373149151);
                String str = this.f998a;
                boolean zO = interfaceC6988n2.O(str);
                p507z1.X x10 = this.f999b;
                boolean zO2 = zO | interfaceC6988n2.O(x10);
                Object objA = interfaceC6988n2.A();
                if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                    objA = Integer.valueOf((int) (p507z1.T.a(tA, this.f998a, x10, 0, 0L, 1012).f86315c >> 32));
                    interfaceC6988n2.t(objA);
                }
                int iIntValue2 = ((Number) objA).intValue();
                interfaceC6988n2.J();
                if (iIntValue2 > O1.a.h(BoxWithConstraints.c())) {
                    interfaceC6988n2.P(-1317087741);
                    C.f988a.m(this.f998a, x10, iIntValue2, interfaceC6988n2, 3072);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(-1316974591);
                    C.f988a.n(str, x10, interfaceC6988n2, BR.showDescription);
                    interfaceC6988n2.J();
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p025b1.d f1000a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f1001b;

        public c(p025b1.d dVar, String str) {
            this.f1000a = dVar;
            this.f1001b = str;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                R1.c(this.f1000a, this.f1001b, null, 0L, interfaceC6988n2, 0, 12);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.scaffold.AppBarAware$PrimaryAppBar$1$1", f = "AppBarAware.kt", l = {BR.hasProfile}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ U.L f1008b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ FloatingElementsViewModel f1009c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ FloatingElementsViewModel f1010a;

            public a(FloatingElementsViewModel floatingElementsViewModel) {
                this.f1010a = floatingElementsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                this.f1010a.setPageTitleVisible(((Number) obj).intValue() == 0);
                return Unit.f62964a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(U.L l, FloatingElementsViewModel floatingElementsViewModel, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f1008b = l;
            this.f1009c = floatingElementsViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f1008b, this.f1009c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f1007a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                m0 m0VarL = C4.f.l(new J(this.f1008b, 0));
                a aVar2 = new a(this.f1009c);
                this.f1007a = 1;
                if (m0VarL.collect(aVar2, this) == aVar) {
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
    public static final class f implements p308oi.q<H.U, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<InterfaceC6988n, Integer, Unit> f1011a;

        /* JADX WARN: Multi-variable type inference failed */
        public f(p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
            this.f1011a = pVar;
        }

        @Override // p308oi.q
        public final Unit invoke(H.U u9, InterfaceC6988n interfaceC6988n, Integer num) {
            H.U AnimatedVisibility = u9;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            num.intValue();
            kotlin.jvm.internal.l.g(AnimatedVisibility, "$this$AnimatedVisibility");
            interfaceC6988n2.P(-1028076023);
            O0.i.a aVar = O0.i.a.f14365a;
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            O0.i iVarI = O0.i(C2062f1.e(y1.c(aVar, new C2104z0(w1.a.c(interfaceC6988n2).l, 16)), 1.0f), E1.M.f(interfaceC6988n2, R.dimen.endMargin), E1.M.f(interfaceC6988n2, R.dimen.top_level_page_title_top_margin), E1.M.f(interfaceC6988n2, R.dimen.endMargin), E1.M.f(interfaceC6988n2, R.dimen.top_level_page_title_bottom_margin));
            if (Rb.I.a(interfaceC6988n2)) {
                iVarI = C2062f1.f(iVarI, k6.f79333a);
            }
            interfaceC6988n2.J();
            C2047a1 c2047a1A = Y0.a(C2057e.f18732b, O0.c.a.f14349k, interfaceC6988n2, 54);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarI, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            p308oi.p<InterfaceC6988n, Integer, Unit> pVar = this.f1011a;
            if (pVar == null) {
                interfaceC6988n2.P(1112050886);
                C.f988a.o(null, null, null, interfaceC6988n2, 3072, 7);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(1112115056);
                pVar.invoke(interfaceC6988n2, 0);
                interfaceC6988n2.J();
            }
            interfaceC6988n2.u();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.scaffold.AppBarAware$ScrollingTitle$1$1", f = "AppBarAware.kt", l = {947, 953, 954, 955}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public R0 f1012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p1 f1014c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f1015d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ float f1016e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p1 p1Var, int i10, float f10, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f1014c = p1Var;
            this.f1015d = i10;
            this.f1016e = f10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f1014c, this.f1015d, this.f1016e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x005d A[PHI: r1
          0x005d: PHI (r1v8 I.R0) = (r1v5 I.R0), (r1v6 I.R0), (r1v11 I.R0) binds: [B:17:0x004a, B:28:0x009e, B:8:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:21:0x0072 A[PHI: r1
          0x0072: PHI (r1v7 I.R0) = (r1v8 I.R0), (r1v9 I.R0) binds: [B:19:0x006f, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:24:0x0088  */
        /* JADX WARN: Code duplicated, block: B:27:0x008d A[PHI: r1
          0x008d: PHI (r1v6 I.R0) = (r1v7 I.R0), (r1v10 I.R0) binds: [B:25:0x008a, B:11:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x009e -> B:18:0x005d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.f1013b
                r2 = 0
                int r3 = r11.f1015d
                r4 = 4
                r5 = 3
                r6 = 1
                K.p1 r7 = r11.f1014c
                r8 = 2
                if (r1 == 0) goto L35
                if (r1 == r6) goto L31
                if (r1 == r8) goto L2b
                if (r1 == r5) goto L25
                if (r1 != r4) goto L1d
                I.R0 r1 = r11.f1012a
                p020ai.r.b(r12)
                goto L5d
            L1d:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L25:
                I.R0 r1 = r11.f1012a
                p020ai.r.b(r12)
                goto L8d
            L2b:
                I.R0 r1 = r11.f1012a
                p020ai.r.b(r12)
                goto L72
            L31:
                p020ai.r.b(r12)
                goto L4a
            L35:
                p020ai.r.b(r12)
                r11.f1013b = r6
                z0.A0 r12 = r7.f9759a
                int r12 = r12.p()
                int r12 = 0 - r12
                float r12 = (float) r12
                java.lang.Object r12 = D1.c.w(r7, r12, r11)
                if (r12 != r0) goto L4a
                goto La0
            L4a:
                float r12 = (float) r3
                float r1 = r11.f1016e
                float r12 = r12 / r1
                r1 = 1000(0x3e8, float:1.401E-42)
                float r1 = (float) r1
                float r12 = r12 * r1
                int r12 = p347qi.a.b(r12)
                I.C r1 = I.D.f6597d
                I.R0 r12 = I.C1251m.f(r12, r2, r1, r8)
                r1 = r12
            L5d:
                int r12 = Hj.a.f6551d
                r9 = 1200(0x4b0, double:5.93E-321)
                Hj.c r12 = Hj.c.MILLISECONDS
                long r9 = Gj.C1149a.v(r9, r12)
                r11.f1012a = r1
                r11.f1013b = r8
                java.lang.Object r12 = Nj.S.c(r9, r11)
                if (r12 != r0) goto L72
                goto La0
            L72:
                r11.f1012a = r1
                r11.f1013b = r5
                z0.A0 r12 = r7.f9759a
                int r12 = r12.p()
                int r12 = r3 - r12
                float r12 = (float) r12
                java.lang.Object r12 = D1.c.c(r7, r12, r1, r11)
                fi.a r6 = p129fi.a.COROUTINE_SUSPENDED
                if (r12 != r6) goto L88
                goto L8a
            L88:
                kotlin.Unit r12 = kotlin.Unit.f62964a
            L8a:
                if (r12 != r0) goto L8d
                goto La0
            L8d:
                r11.f1012a = r1
                r11.f1013b = r4
                z0.A0 r12 = r7.f9759a
                int r12 = r12.p()
                int r12 = 0 - r12
                float r12 = (float) r12
                java.lang.Object r12 = D1.c.w(r7, r12, r11)
                if (r12 != r0) goto L5d
            La0:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: Ba.C.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static void q(X0.c cVar, boolean z10, float f10) {
        if (f10 <= 0.0f) {
            return;
        }
        float fA1 = cVar.A1(f989b);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(z10 ? 0.0f : Float.intBitsToFloat((int) (cVar.c() >> 32)) - fA1)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (cVar.c() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fA1)) << 32);
        long j10 = C2558y.f23304b;
        List listT = p042bi.o.t(new C2558y(C2558y.b(j10, 1.0f - (f10 > 1.0f ? 1.0f : f10))), new C2558y(j10));
        float fIntBitsToFloat = z10 ? 0.0f : Float.intBitsToFloat((int) (cVar.c() >> 32));
        if (!z10) {
            fA1 = Float.intBitsToFloat((int) (cVar.c() >> 32)) - fA1;
        }
        X0.e.J1(cVar, AbstractC2555v.a.a(listT, fIntBitsToFloat, fA1, 8), jFloatToRawIntBits, jFloatToRawIntBits2, 0.0f, null, null, 6, 56);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0066  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00df  */
    /* JADX WARN: Code duplicated, block: B:70:0x0104  */
    /* JADX WARN: Code duplicated, block: B:79:0x0123  */
    /* JADX WARN: Code duplicated, block: B:83:0x0149  */
    /* JADX WARN: Code duplicated, block: B:85:0x0159  */
    /* JADX WARN: Code duplicated, block: B:87:0x0161  */
    /* JADX WARN: Code duplicated, block: B:89:0x0165  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x0083, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(List<d> list, p308oi.a<Unit> aVar, p025b1.d dVar, p308oi.a<Unit> aVar2, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        List<d> list2;
        int i12;
        p308oi.a<Unit> aVar3;
        int i13;
        p025b1.d dVar2;
        int i14;
        int i15;
        int i16;
        p308oi.a<Unit> aVar4;
        int i17;
        int i18;
        List<d> list3;
        p308oi.a<Unit> aVar5;
        p025b1.d dVar3;
        p308oi.a<Unit> aVar6;
        ComponentCallbacks2 componentCallbacks2;
        androidx.lifecycle.g0 g0Var;
        p374s3.a defaultViewModelCreationExtras;
        kotlin.jvm.internal.H h3;
        NavTabsViewModel navTabsViewModel;
        androidx.lifecycle.g0 g0VarA;
        p374s3.a defaultViewModelCreationExtras2;
        InterfaceC7000t0 interfaceC7000t0G;
        boolean zM;
        final List<d> list4;
        final p308oi.a<Unit> aVar7;
        final p025b1.d dVar4;
        final p308oi.a<Unit> aVar8;
        S0 s0A0;
        C6994q c6994qI = interfaceC6988n.i(883054103);
        int i19 = i11 & 1;
        if (i19 != 0) {
            i12 = i10 | 6;
            list2 = list;
        } else {
            list2 = list;
            i12 = i10 | (c6994qI.C(list2) ? 4 : 2);
        }
        int i20 = i11 & 2;
        if (i20 == 0) {
            if ((i10 & 48) == 0) {
                aVar3 = aVar;
                i12 |= c6994qI.C(aVar3) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                i15 = i12 | BR.showDescription;
                dVar2 = dVar;
            } else {
                dVar2 = dVar;
                if (c6994qI.O(dVar2)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i15 = i12 | i14;
            }
            i16 = i11 & 8;
            if (i16 != 0) {
                i18 = i15 | 3072;
                aVar4 = aVar2;
            } else {
                aVar4 = aVar2;
                if (c6994qI.C(aVar4)) {
                    i17 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i17 = 1024;
                }
                i18 = i15 | i17;
            }
            if ((i18 & 1171) == 1170 || !c6994qI.j()) {
                if (i19 != 0) {
                    list3 = null;
                } else {
                    list3 = list2;
                }
                if (i20 != 0) {
                    aVar5 = null;
                } else {
                    aVar5 = aVar3;
                }
                if (i13 != 0) {
                    dVar3 = null;
                } else {
                    dVar3 = dVar2;
                }
                if (i16 != 0) {
                    aVar6 = null;
                } else {
                    aVar6 = aVar4;
                }
                c6994qI.P(-351148074);
                componentCallbacks2 = (Activity) c6994qI.y(p110f.g.f57458a);
                if (!(componentCallbacks2 instanceof p089e.i)) {
                    throw new ActivityNotFoundException(F9.j.c("Activity (", componentCallbacks2 != null ? C0984b.f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
                }
                g0Var = (androidx.lifecycle.g0) componentCallbacks2;
                if (g0Var instanceof InterfaceC2919q) {
                    defaultViewModelCreationExtras = ((InterfaceC2919q) g0Var).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = p374s3.a.C0822a.f75177b;
                }
                h3 = kotlin.jvm.internal.G.f62970a;
                androidx.lifecycle.b0 b0VarA = p393t3.b.a(h3.b(NavTabsViewModel.class), g0Var, defaultViewModelCreationExtras, c6994qI);
                c6994qI.Y(false);
                navTabsViewModel = (NavTabsViewModel) b0VarA;
                g0VarA = p393t3.a.a(c6994qI);
                if (g0VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                if (g0VarA instanceof InterfaceC2919q) {
                    defaultViewModelCreationExtras2 = ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras2 = p374s3.a.C0822a.f75177b;
                }
                interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(((FloatingElementsViewModel) p393t3.b.a(h3.b(FloatingElementsViewModel.class), g0VarA, defaultViewModelCreationExtras2, c6994qI)).getFloatingElementColorScheme(), c6994qI);
                c6994qI.P(808660103);
                if (((l0) interfaceC7000t0G.getValue()) != null || kotlin.jvm.internal.l.c((l0) interfaceC7000t0G.getValue(), l0.f1160c)) {
                    zM = B3.h.m(c6994qI);
                } else {
                    l0 l0Var = (l0) interfaceC7000t0G.getValue();
                    zM = l0Var != null && l0Var.f1161a;
                }
                c6994qI.Y(false);
                p036bc.e.b(zM, H0.i.c(892946217, true, new a(navTabsViewModel, list3, aVar5, interfaceC7000t0G, dVar3, aVar6), c6994qI), c6994qI, 48, 0);
                list4 = list3;
                aVar7 = aVar5;
                dVar4 = dVar3;
                aVar8 = aVar6;
            } else {
                c6994qI.I();
                list4 = list2;
                aVar7 = aVar3;
                dVar4 = dVar2;
                aVar8 = aVar4;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Ba.a
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        p308oi.a<Unit> aVar9 = aVar8;
                        this.f1068a.a(list4, aVar7, dVar4, aVar9, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        aVar3 = aVar;
        i13 = i11 & 4;
        if (i13 != 0) {
            i15 = i12 | BR.showDescription;
            dVar2 = dVar;
        } else {
            dVar2 = dVar;
            if (c6994qI.O(dVar2)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i15 = i12 | i14;
        }
        i16 = i11 & 8;
        if (i16 != 0) {
            i18 = i15 | 3072;
            aVar4 = aVar2;
        } else {
            aVar4 = aVar2;
            if (c6994qI.C(aVar4)) {
                i17 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i17 = 1024;
            }
            i18 = i15 | i17;
        }
        if ((i18 & 1171) == 1170) {
            if (i19 != 0) {
                list3 = null;
            } else {
                list3 = list2;
            }
            if (i20 != 0) {
                aVar5 = null;
            } else {
                aVar5 = aVar3;
            }
            if (i13 != 0) {
                dVar3 = null;
            } else {
                dVar3 = dVar2;
            }
            if (i16 != 0) {
                aVar6 = null;
            } else {
                aVar6 = aVar4;
            }
            c6994qI.P(-351148074);
            componentCallbacks2 = (Activity) c6994qI.y(p110f.g.f57458a);
            if (!(componentCallbacks2 instanceof p089e.i)) {
                throw new ActivityNotFoundException(F9.j.c("Activity (", componentCallbacks2 != null ? C0984b.f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
            }
            g0Var = (androidx.lifecycle.g0) componentCallbacks2;
            if (g0Var instanceof InterfaceC2919q) {
                defaultViewModelCreationExtras = ((InterfaceC2919q) g0Var).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = p374s3.a.C0822a.f75177b;
            }
            h3 = kotlin.jvm.internal.G.f62970a;
            androidx.lifecycle.b0 b0VarA2 = p393t3.b.a(h3.b(NavTabsViewModel.class), g0Var, defaultViewModelCreationExtras, c6994qI);
            c6994qI.Y(false);
            navTabsViewModel = (NavTabsViewModel) b0VarA2;
            g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            if (g0VarA instanceof InterfaceC2919q) {
                defaultViewModelCreationExtras2 = ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras2 = p374s3.a.C0822a.f75177b;
            }
            interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(((FloatingElementsViewModel) p393t3.b.a(h3.b(FloatingElementsViewModel.class), g0VarA, defaultViewModelCreationExtras2, c6994qI)).getFloatingElementColorScheme(), c6994qI);
            c6994qI.P(808660103);
            if (((l0) interfaceC7000t0G.getValue()) != null) {
                zM = B3.h.m(c6994qI);
            } else {
                zM = B3.h.m(c6994qI);
            }
            c6994qI.Y(false);
            p036bc.e.b(zM, H0.i.c(892946217, true, new a(navTabsViewModel, list3, aVar5, interfaceC7000t0G, dVar3, aVar6), c6994qI), c6994qI, 48, 0);
            list4 = list3;
            aVar7 = aVar5;
            dVar4 = dVar3;
            aVar8 = aVar6;
        } else {
            if (i19 != 0) {
                list3 = null;
            } else {
                list3 = list2;
            }
            if (i20 != 0) {
                aVar5 = null;
            } else {
                aVar5 = aVar3;
            }
            if (i13 != 0) {
                dVar3 = null;
            } else {
                dVar3 = dVar2;
            }
            if (i16 != 0) {
                aVar6 = null;
            } else {
                aVar6 = aVar4;
            }
            c6994qI.P(-351148074);
            componentCallbacks2 = (Activity) c6994qI.y(p110f.g.f57458a);
            if (!(componentCallbacks2 instanceof p089e.i)) {
                throw new ActivityNotFoundException(F9.j.c("Activity (", componentCallbacks2 != null ? C0984b.f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
            }
            g0Var = (androidx.lifecycle.g0) componentCallbacks2;
            if (g0Var instanceof InterfaceC2919q) {
                defaultViewModelCreationExtras = ((InterfaceC2919q) g0Var).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = p374s3.a.C0822a.f75177b;
            }
            h3 = kotlin.jvm.internal.G.f62970a;
            androidx.lifecycle.b0 b0VarA3 = p393t3.b.a(h3.b(NavTabsViewModel.class), g0Var, defaultViewModelCreationExtras, c6994qI);
            c6994qI.Y(false);
            navTabsViewModel = (NavTabsViewModel) b0VarA3;
            g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            if (g0VarA instanceof InterfaceC2919q) {
                defaultViewModelCreationExtras2 = ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras2 = p374s3.a.C0822a.f75177b;
            }
            interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(((FloatingElementsViewModel) p393t3.b.a(h3.b(FloatingElementsViewModel.class), g0VarA, defaultViewModelCreationExtras2, c6994qI)).getFloatingElementColorScheme(), c6994qI);
            c6994qI.P(808660103);
            if (((l0) interfaceC7000t0G.getValue()) != null) {
                zM = B3.h.m(c6994qI);
            } else {
                zM = B3.h.m(c6994qI);
            }
            c6994qI.Y(false);
            p036bc.e.b(zM, H0.i.c(892946217, true, new a(navTabsViewModel, list3, aVar5, interfaceC7000t0G, dVar3, aVar6), c6994qI), c6994qI, 48, 0);
            list4 = list3;
            aVar7 = aVar5;
            dVar4 = dVar3;
            aVar8 = aVar6;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ba.a
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p308oi.a<Unit> aVar9 = aVar8;
                    this.f1068a.a(list4, aVar7, dVar4, aVar9, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(final InterfaceC7000t0 interfaceC7000t0, final l0 l0Var, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1553307979);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(interfaceC7000t0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(l0Var) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(hVar) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            p003a0.g gVar = ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35685j;
            boolean zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
            long j10 = C2558y.f23310h;
            float f10 = 0;
            c6994qI.P(571597976);
            boolean z10 = (i11 & 14) == 4;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C0968k(interfaceC7000t0, 0);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            p446w0.r.a(zBooleanValue, (p308oi.a) objA, null, 0L, null, null, gVar, j10, 0.0f, f10, H0.i.c(1518445530, true, new D(gVar, l0Var, hVar), c6994qI), c6994q, 817889280, 1340);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ba.m
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar2 = hVar;
                    this.f1163a.b(interfaceC7000t0, l0Var, hVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final void c(O0.i iVar, S.R0 r10, p025b1.d dVar, p308oi.a aVar, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1801024868);
        int i11 = i10 | (c6994qI.O(iVar) ? 4 : 2) | (c6994qI.O(r10) ? 32 : 16) | (c6994qI.O(dVar) ? 256 : 128) | (c6994qI.C(aVar) ? 2048 : 1024);
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            View view = (View) c6994qI.y(AndroidCompositionLocals_androidKt.f29976f);
            String strS = O1.q.s(c6994qI, R.string.navigate_up);
            p025b1.d dVarA = dVar == null ? p350r0.a.a() : dVar;
            c6994qI.P(-1463505200);
            boolean zC = ((i11 & 7168) == 2048) | c6994qI.C(view);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new C0977u(aVar, 0, view);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            f(iVar, r10, strS, dVarA, null, (p308oi.a) objA, c6994qI, (i11 & 126) | 1572864, 16);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C0978v(this, iVar, r10, dVar, aVar, i10);
        }
    }

    public final void d(final String title, int i10, InterfaceC6988n interfaceC6988n, final int i11, final int i12) {
        int i13;
        final int i14;
        kotlin.jvm.internal.l.g(title, "title");
        C6994q c6994qI = interfaceC6988n.i(435279981);
        int i15 = (c6994qI.O(title) ? 4 : 2) | i11;
        int i16 = i12 & 2;
        if (i16 != 0) {
            i13 = i15 | 48;
        } else {
            i13 = i15 | (c6994qI.e(i10) ? 32 : 16);
        }
        if ((i13 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            i14 = i10;
        } else {
            int i17 = i16 != 0 ? 0 : i10;
            p507z1.X xD = ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35710n.d(c6994qI);
            E1 e10 = Rb.n.f17008c;
            C2093u.a(O0.h(C2062f1.i(C2062f1.e(O0.i.a.f14365a, 1.0f), k6.f79333a), ((((p036bc.l) c6994qI.y(e10)).f35835u * 2) + ((p036bc.l) c6994qI.y(e10)).f35834t) * (i17 < 1 ? 1 : i17), 0.0f, 2), O0.c.a.f14343e, H0.i.c(-1411568297, true, new b(title, xD), c6994qI), c6994qI, 3120, 4);
            i14 = i17;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(title, i14, i11, i12) { // from class: Ba.l

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f1157b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ int f1158c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f1159d;

                {
                    this.f1159d = i12;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(385);
                    int i18 = this.f1158c;
                    int i19 = this.f1159d;
                    this.f1156a.d(this.f1157b, i18, (InterfaceC6988n) obj, iM, i19);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:104:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0152  */
    /* JADX WARN: Code duplicated, block: B:67:0x015b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0167  */
    /* JADX WARN: Code duplicated, block: B:71:0x016b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0173  */
    /* JADX WARN: Code duplicated, block: B:75:0x0193  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:92:0x0241  */
    /* JADX WARN: Code duplicated, block: B:95:0x0288  */
    /* JADX WARN: Code duplicated, block: B:96:0x028c  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ad  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void e(final O0.i iVar, final S.R0 r10, final p308oi.a onClick, C2558y c2558y, final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        C2558y c2558y2;
        C2558y c2558y3;
        o1.E.a aVar;
        InterfaceC5563g.a.c cVar;
        InterfaceC5563g.a.e eVar;
        InterfaceC5563g.a.b bVar;
        InterfaceC5563g.a.d dVar;
        C2086q c2086q;
        Activity activity;
        C2558y c2558y4;
        C5525w c5525w;
        InterfaceC6988n.a.C0912a c0912a;
        InterfaceC5563g.a.b bVar2;
        InterfaceC6988n.a.C0912a c0912a2;
        InterfaceC5563g.a.c cVar2;
        InterfaceC5563g.a.d dVar2;
        androidx.lifecycle.g0 g0VarA;
        p374s3.a defaultViewModelCreationExtras;
        l0 l0Var;
        boolean zM;
        long j10;
        E1 e10;
        Object objA;
        long j11;
        final C2558y c2558y5;
        S0 s0A0;
        int i13;
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(-410967110);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.O(r10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(onClick) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 == 0) {
            if ((i10 & 3072) == 0) {
                c2558y2 = c2558y;
                i12 |= c6994qI.O(c2558y2) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i10 & 24576) == 0) {
                if (c6994qI.C(hVar)) {
                    i13 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i13 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i13;
            }
            if ((i12 & 9363) == 9362 || !c6994qI.j()) {
                if (i14 != 0) {
                    c2558y3 = null;
                } else {
                    c2558y3 = c2558y2;
                }
                O0.i.a aVar2 = O0.i.a.f14365a;
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode = Long.hashCode(c6994qI.f86140T);
                J0 j0T = c6994qI.T();
                O0.i iVarC = O0.h.c(aVar2, c6994qI);
                InterfaceC5563g.f66765I.getClass();
                aVar = InterfaceC5563g.a.f66767b;
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                cVar = InterfaceC5563g.a.f66771f;
                H1.c(interfaceC5434a0D, cVar, c6994qI);
                eVar = InterfaceC5563g.a.f66770e;
                H1.c(j0T, eVar, c6994qI);
                Integer numValueOf = Integer.valueOf(iHashCode);
                bVar = InterfaceC5563g.a.f66772g;
                H1.a(c6994qI, numValueOf, bVar);
                InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
                H1.b(c6994qI, c0784a);
                dVar = InterfaceC5563g.a.f66769d;
                H1.c(iVarC, dVar, c6994qI);
                c2086q = C2086q.f18836a;
                activity = (Activity) c6994qI.y(p110f.g.f57458a);
                BlurTarget blurTarget = (BlurTarget) c6994qI.y(Rb.n.f17006a);
                c2558y4 = c2558y3;
                c5525w = (C5525w) c6994qI.y(Rb.n.f17007b);
                c0912a = InterfaceC6988n.a.f86081a;
                if (activity != null || blurTarget == null) {
                    eVar = eVar;
                    bVar2 = bVar;
                    c0912a2 = c0912a;
                    cVar2 = cVar;
                    dVar2 = dVar;
                    if (c5525w != null) {
                        c6994qI.P(1800367116);
                        g0VarA = p393t3.a.a(c6994qI);
                        if (g0VarA == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        }
                        if (g0VarA instanceof InterfaceC2919q) {
                            defaultViewModelCreationExtras = ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras();
                        } else {
                            defaultViewModelCreationExtras = p374s3.a.C0822a.f75177b;
                        }
                        l0Var = (l0) com.apple.android.music.library3.librarypin.j.g(((FloatingElementsViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FloatingElementsViewModel.class), g0VarA, defaultViewModelCreationExtras, c6994qI)).getFloatingElementColorScheme(), c6994qI).getValue();
                        if (l0Var == null) {
                            l0Var = l0.f1160c;
                        }
                        c6994qI.P(-496104757);
                        if (kotlin.jvm.internal.l.c(l0Var, l0.f1160c)) {
                            zM = B3.h.m(c6994qI);
                        } else {
                            zM = l0Var.f1161a;
                        }
                        c6994qI.Y(false);
                        O0.i iVarF = Kf.f.f(O0.e(c2086q.b(), r10), p003a0.h.f28635a);
                        if (zM) {
                            j10 = C2558y.f23304b;
                        } else {
                            j10 = C2558y.f23307e;
                        }
                        p268mh.x xVar = new p268mh.x(j10, (p268mh.z) null, 16.0f, 0.0f, 24);
                        kotlin.jvm.internal.l.g(iVarF, "<this>");
                        C2076l.a(C5511h.a(iVarF, c5525w, xVar, new C1552p(4)), c6994qI, 0);
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(1801565483);
                        c6994qI.Y(false);
                    }
                } else {
                    c6994qI.P(1799380014);
                    O0.i iVarF2 = Kf.f.f(O0.e(c2086q.b(), r10), p003a0.h.f28635a);
                    c6994qI.P(-496137714);
                    boolean zC = c6994qI.C(activity) | c6994qI.C(blurTarget);
                    Object objA2 = c6994qI.A();
                    if (zC || objA2 == c0912a) {
                        objA2 = new C0964g(activity, 0, blurTarget);
                        c6994qI.t(objA2);
                    }
                    c6994qI.Y(false);
                    cVar2 = cVar;
                    dVar2 = dVar;
                    bVar2 = bVar;
                    R1.e.b((p308oi.l) objA2, iVarF2, null, c6994qI, 0, 4);
                    c6994qI.Y(false);
                    c0912a2 = c0912a;
                }
                O0.i iVarD1 = O0.e(aVar2, r10).d1(iVar);
                float f10 = E1.M.f(c6994qI, R.dimen.floating_view_elevation);
                p003a0.g gVar = p003a0.h.f28635a;
                O0.i iVarD = ExtensionsKt.d(iVarD1, f10, gVar);
                e10 = Rb.n.f17009d;
                O0.i iVarA = K.E.a(E1.M.f(c6994qI, R.dimen.apple_material_bg_stroke), ((p036bc.a) c6994qI.y(e10)).f35633T, C1565w.b(iVarD, ((p036bc.a) c6994qI.y(e10)).f35632S, gVar), gVar);
                c6994qI.P(-496047394);
                objA = c6994qI.A();
                if (objA == c0912a2) {
                    objA = C1344j.c(c6994qI);
                }
                c6994qI.Y(false);
                InterfaceC5563g.a.d dVar3 = dVar2;
                InterfaceC5563g.a.b bVar3 = bVar2;
                InterfaceC5563g.a.e eVar2 = eVar;
                InterfaceC5563g.a.c cVar3 = cVar2;
                O0.i iVarB = K.U.b(iVarA, (Q.k) objA, C3.a(0.0f, 6, 0L, false), false, null, onClick, 28);
                InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(O0.c.a.f14343e, false);
                int iHashCode2 = Long.hashCode(c6994qI.f86140T);
                J0 j0T2 = c6994qI.T();
                O0.i iVarC2 = O0.h.c(iVarB, c6994qI);
                c6994qI.G();
                if (c6994qI.f86139S) {
                    c6994qI.H(aVar);
                } else {
                    c6994qI.r();
                }
                H1.c(interfaceC5434a0D2, cVar3, c6994qI);
                H1.c(j0T2, eVar2, c6994qI);
                C1366x.f(iHashCode2, c6994qI, bVar3, c6994qI, c0784a);
                H1.c(iVarC2, dVar3, c6994qI);
                p506z0.T t9 = C6519w0.f79895a;
                c6994qI.P(-883288385);
                if (c2558y4 == null) {
                    j11 = ((p036bc.a) c6994qI.y(e10)).f35667z;
                } else {
                    j11 = c2558y4.f23313a;
                }
                c6994qI.Y(false);
                p506z0.F.a(t9.b(new C2558y(j11)), H0.i.c(1588548870, true, new E(hVar), c6994qI), c6994qI, 56);
                c6994qI.Y(true);
                c6994qI.Y(true);
                c2558y5 = c2558y4;
            } else {
                c6994qI.I();
                c2558y5 = c2558y2;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Ba.h
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        H0.h hVar2 = hVar;
                        this.f1124a.e(iVar, r10, onClick, c2558y5, hVar2, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 3072;
        c2558y2 = c2558y;
        if ((i10 & 24576) == 0) {
            if (c6994qI.C(hVar)) {
                i13 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i13 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i13;
        }
        if ((i12 & 9363) == 9362) {
            if (i14 != 0) {
                c2558y3 = null;
            } else {
                c2558y3 = c2558y2;
            }
            O0.i.a aVar3 = O0.i.a.f14365a;
            InterfaceC5434a0 interfaceC5434a0D3 = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode3 = Long.hashCode(c6994qI.f86140T);
            J0 j0T3 = c6994qI.T();
            O0.i iVarC3 = O0.h.c(aVar3, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D3, cVar, c6994qI);
            eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T3, eVar, c6994qI);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf2, bVar);
            InterfaceC5563g.a.C0784a c0784a2 = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a2);
            dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC3, dVar, c6994qI);
            c2086q = C2086q.f18836a;
            activity = (Activity) c6994qI.y(p110f.g.f57458a);
            BlurTarget blurTarget2 = (BlurTarget) c6994qI.y(Rb.n.f17006a);
            c2558y4 = c2558y3;
            c5525w = (C5525w) c6994qI.y(Rb.n.f17007b);
            c0912a = InterfaceC6988n.a.f86081a;
            if (activity != null) {
                eVar = eVar;
                bVar2 = bVar;
                c0912a2 = c0912a;
                cVar2 = cVar;
                dVar2 = dVar;
                if (c5525w != null) {
                    c6994qI.P(1800367116);
                    g0VarA = p393t3.a.a(c6994qI);
                    if (g0VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    if (g0VarA instanceof InterfaceC2919q) {
                        defaultViewModelCreationExtras = ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = p374s3.a.C0822a.f75177b;
                    }
                    l0Var = (l0) com.apple.android.music.library3.librarypin.j.g(((FloatingElementsViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FloatingElementsViewModel.class), g0VarA, defaultViewModelCreationExtras, c6994qI)).getFloatingElementColorScheme(), c6994qI).getValue();
                    if (l0Var == null) {
                        l0Var = l0.f1160c;
                    }
                    c6994qI.P(-496104757);
                    if (kotlin.jvm.internal.l.c(l0Var, l0.f1160c)) {
                        zM = B3.h.m(c6994qI);
                    } else {
                        zM = l0Var.f1161a;
                    }
                    c6994qI.Y(false);
                    O0.i iVarF3 = Kf.f.f(O0.e(c2086q.b(), r10), p003a0.h.f28635a);
                    if (zM) {
                        j10 = C2558y.f23304b;
                    } else {
                        j10 = C2558y.f23307e;
                    }
                    p268mh.x xVar2 = new p268mh.x(j10, (p268mh.z) null, 16.0f, 0.0f, 24);
                    kotlin.jvm.internal.l.g(iVarF3, "<this>");
                    C2076l.a(C5511h.a(iVarF3, c5525w, xVar2, new C1552p(4)), c6994qI, 0);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1801565483);
                    c6994qI.Y(false);
                }
            } else {
                eVar = eVar;
                bVar2 = bVar;
                c0912a2 = c0912a;
                cVar2 = cVar;
                dVar2 = dVar;
                if (c5525w != null) {
                    c6994qI.P(1800367116);
                    g0VarA = p393t3.a.a(c6994qI);
                    if (g0VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    if (g0VarA instanceof InterfaceC2919q) {
                        defaultViewModelCreationExtras = ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = p374s3.a.C0822a.f75177b;
                    }
                    l0Var = (l0) com.apple.android.music.library3.librarypin.j.g(((FloatingElementsViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FloatingElementsViewModel.class), g0VarA, defaultViewModelCreationExtras, c6994qI)).getFloatingElementColorScheme(), c6994qI).getValue();
                    if (l0Var == null) {
                        l0Var = l0.f1160c;
                    }
                    c6994qI.P(-496104757);
                    if (kotlin.jvm.internal.l.c(l0Var, l0.f1160c)) {
                        zM = B3.h.m(c6994qI);
                    } else {
                        zM = l0Var.f1161a;
                    }
                    c6994qI.Y(false);
                    O0.i iVarF4 = Kf.f.f(O0.e(c2086q.b(), r10), p003a0.h.f28635a);
                    if (zM) {
                        j10 = C2558y.f23304b;
                    } else {
                        j10 = C2558y.f23307e;
                    }
                    p268mh.x xVar3 = new p268mh.x(j10, (p268mh.z) null, 16.0f, 0.0f, 24);
                    kotlin.jvm.internal.l.g(iVarF4, "<this>");
                    C2076l.a(C5511h.a(iVarF4, c5525w, xVar3, new C1552p(4)), c6994qI, 0);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1801565483);
                    c6994qI.Y(false);
                }
            }
            O0.i iVarD2 = O0.e(aVar3, r10).d1(iVar);
            float f11 = E1.M.f(c6994qI, R.dimen.floating_view_elevation);
            p003a0.g gVar2 = p003a0.h.f28635a;
            O0.i iVarD3 = ExtensionsKt.d(iVarD2, f11, gVar2);
            e10 = Rb.n.f17009d;
            O0.i iVarA2 = K.E.a(E1.M.f(c6994qI, R.dimen.apple_material_bg_stroke), ((p036bc.a) c6994qI.y(e10)).f35633T, C1565w.b(iVarD3, ((p036bc.a) c6994qI.y(e10)).f35632S, gVar2), gVar2);
            c6994qI.P(-496047394);
            objA = c6994qI.A();
            if (objA == c0912a2) {
                objA = C1344j.c(c6994qI);
            }
            c6994qI.Y(false);
            InterfaceC5563g.a.d dVar4 = dVar2;
            InterfaceC5563g.a.b bVar4 = bVar2;
            InterfaceC5563g.a.e eVar3 = eVar;
            InterfaceC5563g.a.c cVar4 = cVar2;
            O0.i iVarB2 = K.U.b(iVarA2, (Q.k) objA, C3.a(0.0f, 6, 0L, false), false, null, onClick, 28);
            InterfaceC5434a0 interfaceC5434a0D4 = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode4 = Long.hashCode(c6994qI.f86140T);
            J0 j0T4 = c6994qI.T();
            O0.i iVarC4 = O0.h.c(iVarB2, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D4, cVar4, c6994qI);
            H1.c(j0T4, eVar3, c6994qI);
            C1366x.f(iHashCode4, c6994qI, bVar4, c6994qI, c0784a2);
            H1.c(iVarC4, dVar4, c6994qI);
            p506z0.T t10 = C6519w0.f79895a;
            c6994qI.P(-883288385);
            if (c2558y4 == null) {
                j11 = ((p036bc.a) c6994qI.y(e10)).f35667z;
            } else {
                j11 = c2558y4.f23313a;
            }
            c6994qI.Y(false);
            p506z0.F.a(t10.b(new C2558y(j11)), H0.i.c(1588548870, true, new E(hVar), c6994qI), c6994qI, 56);
            c6994qI.Y(true);
            c6994qI.Y(true);
            c2558y5 = c2558y4;
        } else {
            if (i14 != 0) {
                c2558y3 = null;
            } else {
                c2558y3 = c2558y2;
            }
            O0.i.a aVar4 = O0.i.a.f14365a;
            InterfaceC5434a0 interfaceC5434a0D5 = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode5 = Long.hashCode(c6994qI.f86140T);
            J0 j0T5 = c6994qI.T();
            O0.i iVarC5 = O0.h.c(aVar4, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            aVar = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D5, cVar, c6994qI);
            eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0T5, eVar, c6994qI);
            Integer numValueOf3 = Integer.valueOf(iHashCode5);
            bVar = InterfaceC5563g.a.f66772g;
            H1.a(c6994qI, numValueOf3, bVar);
            InterfaceC5563g.a.C0784a c0784a3 = InterfaceC5563g.a.f66773h;
            H1.b(c6994qI, c0784a3);
            dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC5, dVar, c6994qI);
            c2086q = C2086q.f18836a;
            activity = (Activity) c6994qI.y(p110f.g.f57458a);
            BlurTarget blurTarget3 = (BlurTarget) c6994qI.y(Rb.n.f17006a);
            c2558y4 = c2558y3;
            c5525w = (C5525w) c6994qI.y(Rb.n.f17007b);
            c0912a = InterfaceC6988n.a.f86081a;
            if (activity != null) {
                eVar = eVar;
                bVar2 = bVar;
                c0912a2 = c0912a;
                cVar2 = cVar;
                dVar2 = dVar;
                if (c5525w != null) {
                    c6994qI.P(1800367116);
                    g0VarA = p393t3.a.a(c6994qI);
                    if (g0VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    if (g0VarA instanceof InterfaceC2919q) {
                        defaultViewModelCreationExtras = ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = p374s3.a.C0822a.f75177b;
                    }
                    l0Var = (l0) com.apple.android.music.library3.librarypin.j.g(((FloatingElementsViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FloatingElementsViewModel.class), g0VarA, defaultViewModelCreationExtras, c6994qI)).getFloatingElementColorScheme(), c6994qI).getValue();
                    if (l0Var == null) {
                        l0Var = l0.f1160c;
                    }
                    c6994qI.P(-496104757);
                    if (kotlin.jvm.internal.l.c(l0Var, l0.f1160c)) {
                        zM = B3.h.m(c6994qI);
                    } else {
                        zM = l0Var.f1161a;
                    }
                    c6994qI.Y(false);
                    O0.i iVarF5 = Kf.f.f(O0.e(c2086q.b(), r10), p003a0.h.f28635a);
                    if (zM) {
                        j10 = C2558y.f23304b;
                    } else {
                        j10 = C2558y.f23307e;
                    }
                    p268mh.x xVar4 = new p268mh.x(j10, (p268mh.z) null, 16.0f, 0.0f, 24);
                    kotlin.jvm.internal.l.g(iVarF5, "<this>");
                    C2076l.a(C5511h.a(iVarF5, c5525w, xVar4, new C1552p(4)), c6994qI, 0);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1801565483);
                    c6994qI.Y(false);
                }
            } else {
                eVar = eVar;
                bVar2 = bVar;
                c0912a2 = c0912a;
                cVar2 = cVar;
                dVar2 = dVar;
                if (c5525w != null) {
                    c6994qI.P(1800367116);
                    g0VarA = p393t3.a.a(c6994qI);
                    if (g0VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    if (g0VarA instanceof InterfaceC2919q) {
                        defaultViewModelCreationExtras = ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = p374s3.a.C0822a.f75177b;
                    }
                    l0Var = (l0) com.apple.android.music.library3.librarypin.j.g(((FloatingElementsViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FloatingElementsViewModel.class), g0VarA, defaultViewModelCreationExtras, c6994qI)).getFloatingElementColorScheme(), c6994qI).getValue();
                    if (l0Var == null) {
                        l0Var = l0.f1160c;
                    }
                    c6994qI.P(-496104757);
                    if (kotlin.jvm.internal.l.c(l0Var, l0.f1160c)) {
                        zM = B3.h.m(c6994qI);
                    } else {
                        zM = l0Var.f1161a;
                    }
                    c6994qI.Y(false);
                    O0.i iVarF6 = Kf.f.f(O0.e(c2086q.b(), r10), p003a0.h.f28635a);
                    if (zM) {
                        j10 = C2558y.f23304b;
                    } else {
                        j10 = C2558y.f23307e;
                    }
                    p268mh.x xVar5 = new p268mh.x(j10, (p268mh.z) null, 16.0f, 0.0f, 24);
                    kotlin.jvm.internal.l.g(iVarF6, "<this>");
                    C2076l.a(C5511h.a(iVarF6, c5525w, xVar5, new C1552p(4)), c6994qI, 0);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(1801565483);
                    c6994qI.Y(false);
                }
            }
            O0.i iVarD4 = O0.e(aVar4, r10).d1(iVar);
            float f12 = E1.M.f(c6994qI, R.dimen.floating_view_elevation);
            p003a0.g gVar3 = p003a0.h.f28635a;
            O0.i iVarD5 = ExtensionsKt.d(iVarD4, f12, gVar3);
            e10 = Rb.n.f17009d;
            O0.i iVarA3 = K.E.a(E1.M.f(c6994qI, R.dimen.apple_material_bg_stroke), ((p036bc.a) c6994qI.y(e10)).f35633T, C1565w.b(iVarD5, ((p036bc.a) c6994qI.y(e10)).f35632S, gVar3), gVar3);
            c6994qI.P(-496047394);
            objA = c6994qI.A();
            if (objA == c0912a2) {
                objA = C1344j.c(c6994qI);
            }
            c6994qI.Y(false);
            InterfaceC5563g.a.d dVar5 = dVar2;
            InterfaceC5563g.a.b bVar5 = bVar2;
            InterfaceC5563g.a.e eVar4 = eVar;
            InterfaceC5563g.a.c cVar5 = cVar2;
            O0.i iVarB3 = K.U.b(iVarA3, (Q.k) objA, C3.a(0.0f, 6, 0L, false), false, null, onClick, 28);
            InterfaceC5434a0 interfaceC5434a0D6 = C2076l.d(O0.c.a.f14343e, false);
            int iHashCode6 = Long.hashCode(c6994qI.f86140T);
            J0 j0T6 = c6994qI.T();
            O0.i iVarC6 = O0.h.c(iVarB3, c6994qI);
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D6, cVar5, c6994qI);
            H1.c(j0T6, eVar4, c6994qI);
            C1366x.f(iHashCode6, c6994qI, bVar5, c6994qI, c0784a3);
            H1.c(iVarC6, dVar5, c6994qI);
            p506z0.T t11 = C6519w0.f79895a;
            c6994qI.P(-883288385);
            if (c2558y4 == null) {
                j11 = ((p036bc.a) c6994qI.y(e10)).f35667z;
            } else {
                j11 = c2558y4.f23313a;
            }
            c6994qI.Y(false);
            p506z0.F.a(t11.b(new C2558y(j11)), H0.i.c(1588548870, true, new E(hVar), c6994qI), c6994qI, 56);
            c6994qI.Y(true);
            c6994qI.Y(true);
            c2558y5 = c2558y4;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ba.h
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar2 = hVar;
                    this.f1124a.e(iVar, r10, onClick, c2558y5, hVar2, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:44:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:74:0x0103  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    public final void f(final O0.i iVar, S.R0 r10, final String contentDescription, final p025b1.d imageVector, C2558y c2558y, final p308oi.a<Unit> onClick, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        S.R0 r11;
        int i13;
        C2558y c2558y2;
        int i14;
        C2558y c2558y3;
        final S.R0 r12;
        final C2558y c2558y4;
        S0 s0A0;
        int i15;
        int i16;
        int i17;
        int i18;
        kotlin.jvm.internal.l.g(contentDescription, "contentDescription");
        kotlin.jvm.internal.l.g(imageVector, "imageVector");
        kotlin.jvm.internal.l.g(onClick, "onClick");
        C6994q c6994qI = interfaceC6988n.i(1019857736);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i19 = i11 & 2;
        if (i19 == 0) {
            if ((i10 & 48) == 0) {
                r11 = r10;
                i12 |= c6994qI.O(r11) ? 32 : 16;
            }
            if ((i10 & BR.showDescription) == 0) {
                if (c6994qI.O(contentDescription)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i12 |= i18;
            }
            if ((i10 & 3072) == 0) {
                if (c6994qI.O(imageVector)) {
                    i17 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i17 = 1024;
                }
                i12 |= i17;
            }
            i13 = i11 & 16;
            if (i13 != 0) {
                if ((i10 & 24576) == 0) {
                    c2558y2 = c2558y;
                    if (c6994qI.O(c2558y2)) {
                        i14 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i14 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i14;
                }
                if ((196608 & i10) == 0) {
                    if (c6994qI.C(onClick)) {
                        i16 = 131072;
                    } else {
                        i16 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i16;
                }
                if ((1572864 & i10) == 0) {
                    if (c6994qI.O(this)) {
                        i15 = 1048576;
                    } else {
                        i15 = 524288;
                    }
                    i12 |= i15;
                }
                if ((599187 & i12) == 599186 || !c6994qI.j()) {
                    if (i19 != 0) {
                        S.R0.f18659a.getClass();
                        r11 = S.R0.b.f18665b;
                    }
                    if (i13 != 0) {
                        c2558y3 = null;
                    } else {
                        c2558y3 = c2558y2;
                    }
                    int i20 = (i12 & 14) | 24576 | (i12 & 112) | ((i12 >> 9) & 896);
                    int i21 = i12 >> 3;
                    S.R0 r13 = r11;
                    e(iVar, r13, onClick, c2558y3, H0.i.c(-797628496, true, new c(imageVector, contentDescription), c6994qI), c6994qI, i20 | (i21 & 7168) | (i21 & 458752), 0);
                    r12 = r13;
                    c2558y4 = c2558y3;
                } else {
                    c6994qI.I();
                    r12 = r11;
                    c2558y4 = c2558y2;
                }
                s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p308oi.p() { // from class: Ba.e
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                            p308oi.a<Unit> aVar = onClick;
                            this.f1098a.f(iVar, r12, contentDescription, imageVector, c2558y4, aVar, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 24576;
            c2558y2 = c2558y;
            if ((196608 & i10) == 0) {
                if (c6994qI.C(onClick)) {
                    i16 = 131072;
                } else {
                    i16 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i16;
            }
            if ((1572864 & i10) == 0) {
                if (c6994qI.O(this)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i12 |= i15;
            }
            if ((599187 & i12) == 599186) {
                if (i19 != 0) {
                    S.R0.f18659a.getClass();
                    r11 = S.R0.b.f18665b;
                }
                if (i13 != 0) {
                    c2558y3 = null;
                } else {
                    c2558y3 = c2558y2;
                }
                int i22 = (i12 & 14) | 24576 | (i12 & 112) | ((i12 >> 9) & 896);
                int i23 = i12 >> 3;
                S.R0 r14 = r11;
                e(iVar, r14, onClick, c2558y3, H0.i.c(-797628496, true, new c(imageVector, contentDescription), c6994qI), c6994qI, i22 | (i23 & 7168) | (i23 & 458752), 0);
                r12 = r14;
                c2558y4 = c2558y3;
            } else {
                if (i19 != 0) {
                    S.R0.f18659a.getClass();
                    r11 = S.R0.b.f18665b;
                }
                if (i13 != 0) {
                    c2558y3 = null;
                } else {
                    c2558y3 = c2558y2;
                }
                int i24 = (i12 & 14) | 24576 | (i12 & 112) | ((i12 >> 9) & 896);
                int i25 = i12 >> 3;
                S.R0 r15 = r11;
                e(iVar, r15, onClick, c2558y3, H0.i.c(-797628496, true, new c(imageVector, contentDescription), c6994qI), c6994qI, i24 | (i25 & 7168) | (i25 & 458752), 0);
                r12 = r15;
                c2558y4 = c2558y3;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Ba.e
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        p308oi.a<Unit> aVar = onClick;
                        this.f1098a.f(iVar, r12, contentDescription, imageVector, c2558y4, aVar, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 48;
        r11 = r10;
        if ((i10 & BR.showDescription) == 0) {
            if (c6994qI.O(contentDescription)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i12 |= i18;
        }
        if ((i10 & 3072) == 0) {
            if (c6994qI.O(imageVector)) {
                i17 = com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i17 = 1024;
            }
            i12 |= i17;
        }
        i13 = i11 & 16;
        if (i13 != 0) {
            if ((i10 & 24576) == 0) {
                c2558y2 = c2558y;
                if (c6994qI.O(c2558y2)) {
                    i14 = com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i14 = com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i14;
            }
            if ((196608 & i10) == 0) {
                if (c6994qI.C(onClick)) {
                    i16 = 131072;
                } else {
                    i16 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i16;
            }
            if ((1572864 & i10) == 0) {
                if (c6994qI.O(this)) {
                    i15 = 1048576;
                } else {
                    i15 = 524288;
                }
                i12 |= i15;
            }
            if ((599187 & i12) == 599186) {
                if (i19 != 0) {
                    S.R0.f18659a.getClass();
                    r11 = S.R0.b.f18665b;
                }
                if (i13 != 0) {
                    c2558y3 = null;
                } else {
                    c2558y3 = c2558y2;
                }
                int i26 = (i12 & 14) | 24576 | (i12 & 112) | ((i12 >> 9) & 896);
                int i27 = i12 >> 3;
                S.R0 r16 = r11;
                e(iVar, r16, onClick, c2558y3, H0.i.c(-797628496, true, new c(imageVector, contentDescription), c6994qI), c6994qI, i26 | (i27 & 7168) | (i27 & 458752), 0);
                r12 = r16;
                c2558y4 = c2558y3;
            } else {
                if (i19 != 0) {
                    S.R0.f18659a.getClass();
                    r11 = S.R0.b.f18665b;
                }
                if (i13 != 0) {
                    c2558y3 = null;
                } else {
                    c2558y3 = c2558y2;
                }
                int i28 = (i12 & 14) | 24576 | (i12 & 112) | ((i12 >> 9) & 896);
                int i29 = i12 >> 3;
                S.R0 r17 = r11;
                e(iVar, r17, onClick, c2558y3, H0.i.c(-797628496, true, new c(imageVector, contentDescription), c6994qI), c6994qI, i28 | (i29 & 7168) | (i29 & 458752), 0);
                r12 = r17;
                c2558y4 = c2558y3;
            }
            s0A0 = c6994qI.a0();
            if (s0A0 != null) {
                s0A0.f85921d = new p308oi.p() { // from class: Ba.e
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                        p308oi.a<Unit> aVar = onClick;
                        this.f1098a.f(iVar, r12, contentDescription, imageVector, c2558y4, aVar, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 24576;
        c2558y2 = c2558y;
        if ((196608 & i10) == 0) {
            if (c6994qI.C(onClick)) {
                i16 = 131072;
            } else {
                i16 = com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i12 |= i16;
        }
        if ((1572864 & i10) == 0) {
            if (c6994qI.O(this)) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i12 |= i15;
        }
        if ((599187 & i12) == 599186) {
            if (i19 != 0) {
                S.R0.f18659a.getClass();
                r11 = S.R0.b.f18665b;
            }
            if (i13 != 0) {
                c2558y3 = null;
            } else {
                c2558y3 = c2558y2;
            }
            int i210 = (i12 & 14) | 24576 | (i12 & 112) | ((i12 >> 9) & 896);
            int i211 = i12 >> 3;
            S.R0 r18 = r11;
            e(iVar, r18, onClick, c2558y3, H0.i.c(-797628496, true, new c(imageVector, contentDescription), c6994qI), c6994qI, i210 | (i211 & 7168) | (i211 & 458752), 0);
            r12 = r18;
            c2558y4 = c2558y3;
        } else {
            if (i19 != 0) {
                S.R0.f18659a.getClass();
                r11 = S.R0.b.f18665b;
            }
            if (i13 != 0) {
                c2558y3 = null;
            } else {
                c2558y3 = c2558y2;
            }
            int i212 = (i12 & 14) | 24576 | (i12 & 112) | ((i12 >> 9) & 896);
            int i213 = i12 >> 3;
            S.R0 r19 = r11;
            e(iVar, r19, onClick, c2558y3, H0.i.c(-797628496, true, new c(imageVector, contentDescription), c6994qI), c6994qI, i212 | (i213 & 7168) | (i213 & 458752), 0);
            r12 = r19;
            c2558y4 = c2558y3;
        }
        s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ba.e
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p308oi.a<Unit> aVar = onClick;
                    this.f1098a.f(iVar, r12, contentDescription, imageVector, c2558y4, aVar, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final void g(O0.i iVar, S.R0 r10, p308oi.a aVar, InterfaceC6988n interfaceC6988n, int i10) {
        int i11;
        C c10;
        C6994q c6994qI = interfaceC6988n.i(463587639);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(iVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(r10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.C(aVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            c10 = this;
            i11 |= c6994qI.O(c10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            c10 = this;
        }
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            int i12 = i11 & 126;
            int i13 = i11 << 9;
            c10.f(iVar, r10, O1.q.s(c6994qI, R.string.more_options), p411u1.f.b(R.drawable.ic_navbar_platter_more, c6994qI, 54), null, aVar, c6994qI, i12 | (458752 & i13) | (i13 & 3670016), 16);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C0960c(this, iVar, r10, aVar, i10, 0);
        }
    }

    public final void h(InterfaceC7000t0 interfaceC7000t0, l0 l0Var, ArrayList arrayList, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994qI = interfaceC6988n.i(1210128089);
        int i11 = i10 | (c6994qI.O(l0Var) ? 32 : 16) | (c6994qI.C(arrayList) ? 256 : 128);
        if ((i11 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            b(interfaceC7000t0, l0Var, H0.i.c(1747246853, true, new I(arrayList, interfaceC7000t0), c6994qI), c6994qI, (i11 & 112) | 3462);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C0961d(this, interfaceC7000t0, l0Var, arrayList, i10, 0);
        }
    }

    public final void i(final H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        final C c10;
        C6994q c6994qI = interfaceC6988n.i(-902832976);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c6994qI.C(hVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c10 = this;
        } else {
            if (i13 != 0) {
                hVar = null;
            }
            H0.h hVar2 = hVar;
            c10 = this;
            c10.l(false, hVar2, c6994qI, ((i12 << 3) & 112) | BR.showMoreOptionsButton, 0);
            hVar = hVar2;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ba.o
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    H0.h hVar3 = hVar;
                    int i14 = i11;
                    this.f1172a.i(hVar3, (InterfaceC6988n) obj, iM, i14);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(U.L lazyListState, InterfaceC6988n interfaceC6988n, int i10) {
        C c10;
        kotlin.jvm.internal.l.g(lazyListState, "lazyListState");
        C6994q c6994qI = interfaceC6988n.i(-2006049820);
        int i11 = (c6994qI.O(lazyListState) ? 4 : 2) | i10;
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c10 = this;
        } else {
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FloatingElementsViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            c6994qI.P(893378155);
            boolean zC = ((i11 & 14) == 4) | c6994qI.C(floatingElementsViewModel);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new e(lazyListState, floatingElementsViewModel, null);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            p506z0.V.g(lazyListState, (p308oi.p) objA, c6994qI);
            boolean zBooleanValue = ((Boolean) com.apple.android.music.library3.librarypin.j.f(floatingElementsViewModel.isPageTitleVisible(), Boolean.TRUE, c6994qI, 48).getValue()).booleanValue();
            c10 = this;
            c10.l(zBooleanValue, null, c6994qI, BR.showDescription, 2);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C0959b(i10, 0, c10, lazyListState);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(final V.Z z10, H0.h hVar, InterfaceC6988n interfaceC6988n, final int i10) {
        final C c10;
        final H0.h hVar2;
        C6994q c6994qI = interfaceC6988n.i(1350075579);
        int i11 = (c6994qI.O(z10) ? 4 : 2) | i10;
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            c10 = this;
            hVar2 = hVar;
        } else {
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FloatingElementsViewModel floatingElementsViewModel = (FloatingElementsViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FloatingElementsViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, c6994qI);
            c6994qI.P(893415531);
            boolean zC = ((i11 & 14) == 4) | c6994qI.C(floatingElementsViewModel);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = new L(z10, floatingElementsViewModel, null);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            p506z0.V.g(z10, (p308oi.p) objA, c6994qI);
            boolean zBooleanValue = ((Boolean) com.apple.android.music.library3.librarypin.j.f(floatingElementsViewModel.isPageTitleVisible(), Boolean.TRUE, c6994qI, 48).getValue()).booleanValue();
            c10 = this;
            hVar2 = hVar;
            c10.l(zBooleanValue, hVar2, c6994qI, BR.textColorOverride, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(z10, hVar2, i10) { // from class: Ba.f

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ V.Z f1114b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ H0.h f1115c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(BR.thumbnailBGColor);
                    V.Z z11 = this.f1114b;
                    H0.h hVar3 = this.f1115c;
                    this.f1113a.k(z11, hVar3, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final void l(final boolean z10, p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        C6994q c6994qI = interfaceC6988n.i(-77222132);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.c(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c6994qI.C(pVar) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (i13 != 0) {
                pVar = null;
            }
            H.S.d(!z10, null, C1182p0.e(null, 3), C1182p0.f(C1251m.d(), 2), null, H0.i.c(489095140, true, new f(pVar), c6994qI), c6994qI, 200064, 18);
        }
        final p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVar2 = pVar;
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ba.t
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVar3 = pVar2;
                    this.f1188a.l(z10, pVar3, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m(final String str, final p507z1.X x10, final int i10, InterfaceC6988n interfaceC6988n, final int i11) {
        C6994q c6994qI = interfaceC6988n.i(-895927606);
        int i12 = (c6994qI.O(str) ? 4 : 2) | i11 | (c6994qI.O(x10) ? 32 : 16) | (c6994qI.e(i10) ? 256 : 128);
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            p1 p1VarB = i1.b(c6994qI);
            O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            float f10 = f991d;
            int iX0 = cVar.x0(f10) + i10;
            float fA1 = cVar.A1(f990c);
            Integer numValueOf = Integer.valueOf(iX0);
            Float fValueOf = Float.valueOf(fA1);
            c6994qI.P(390129072);
            boolean zO = c6994qI.O(p1VarB) | c6994qI.e(iX0) | c6994qI.d(fA1);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new g(p1VarB, iX0, fA1, null);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            p506z0.V.f(numValueOf, fValueOf, (p308oi.p) objA, c6994qI);
            O0.i.a aVar = O0.i.a.f14365a;
            c6994qI.P(390155275);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new C0974q(0);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            O0.i iVarA = V0.L.a(aVar, (p308oi.l) objA2);
            c6994qI.P(390158966);
            boolean zO2 = c6994qI.O(p1VarB) | c6994qI.e(iX0);
            Object objA3 = c6994qI.A();
            if (zO2 || objA3 == c0912a) {
                objA3 = new r(iX0, 0, p1VarB);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            O0.i iVarA2 = i1.a(S0.l.c(iVarA, (p308oi.l) objA3), p1VarB, 12);
            C2047a1 c2047a1A = Y0.a(C2057e.g(f10), O0.c.a.f14348j, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarA2, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            int i13 = (i12 & 112) | (i12 & 14) | BR.showDescription;
            C c10 = f988a;
            c10.n(str, x10, c6994qI, i13);
            c10.n(str, x10, c6994qI, i13);
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(str, x10, i10, i11) { // from class: Ba.s

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f1185b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ p507z1.X f1186c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ int f1187d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(3073);
                    p507z1.X x11 = this.f1186c;
                    int i14 = this.f1187d;
                    this.f1184a.m(this.f1185b, x11, i14, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final void n(String str, p507z1.X x10, InterfaceC6988n interfaceC6988n, int i10) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-936089535);
        int i11 = i10 | (c6994qI.O(str) ? 4 : 2) | (c6994qI.O(x10) ? 32 : 16);
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994q = c6994qI;
            S5.b(str, null, ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 1, false, 1, 0, null, x10, c6994q, i11 & 14, ((i11 << 18) & 29360128) | 28032, 102394);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new C0973p(this, str, x10, i10, 0);
        }
    }

    public final void o(O0.i iVar, S.R0 r10, List<d> list, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        S.R0 r11;
        int i12;
        List<d> list2;
        int i13;
        S.R0 r12;
        final S.R0 r13;
        final O0.i iVar2;
        final List<d> list3;
        C6994q c6994qI = interfaceC6988n.i(1225773186);
        int i14 = i10 | 6;
        int i15 = i11 & 2;
        if (i15 != 0) {
            i12 = i10 | 54;
            r11 = r10;
        } else {
            r11 = r10;
            i12 = i14 | (c6994qI.O(r11) ? 32 : 16);
        }
        int i16 = i11 & 4;
        if (i16 != 0) {
            i13 = i12 | BR.showDescription;
            list2 = list;
        } else {
            list2 = list;
            i13 = i12 | (c6994qI.C(list2) ? 256 : 128);
        }
        if ((i13 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            iVar2 = iVar;
            r13 = r11;
            list3 = list2;
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            if (i15 != 0) {
                S.R0.f18659a.getClass();
                r12 = S.R0.b.f18665b;
            } else {
                r12 = r11;
            }
            List<d> list4 = i16 != 0 ? null : list2;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(aVar, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            c6994qI.P(408363537);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = C4.f.h(Boolean.FALSE);
                c6994qI.t(objA);
            }
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
            c6994qI.Y(false);
            O0.i iVarN = C2062f1.n(aVar, E1.M.f(c6994qI, R.dimen.profile_foryou));
            c6994qI.P(408370743);
            Object objA2 = c6994qI.A();
            if (objA2 == c0912a) {
                objA2 = new C0966i(interfaceC7000t0, 0);
                c6994qI.t(objA2);
            }
            c6994qI.Y(false);
            S.R0 r14 = r12;
            C c10 = f988a;
            c10.g(iVarN, r14, (p308oi.a) objA2, c6994qI, (i13 & 112) | 3456);
            c10.p(interfaceC7000t0, list4, c6994qI, ((i13 >> 3) & 112) | BR.showMoreOptionsButton);
            c6994qI.Y(true);
            r13 = r14;
            iVar2 = aVar;
            list3 = list4;
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(iVar2, r13, list3, i10, i11) { // from class: Ba.j

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ O0.i f1139b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ S.R0 f1140c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ List f1141d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f1142e;

                {
                    this.f1142e = i11;
                }

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(3073);
                    List<C.d> list5 = this.f1141d;
                    int i17 = this.f1142e;
                    this.f1138a.o(this.f1139b, this.f1140c, list5, (InterfaceC6988n) obj, iM, i17);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(InterfaceC7000t0 interfaceC7000t0, final List list, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final C c10;
        final InterfaceC7000t0 interfaceC7000t1;
        C6994q c6994qI = interfaceC6988n.i(461435393);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(interfaceC7000t0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(list) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.O(this) ? 256 : 128;
        }
        if ((i11 & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
            c10 = this;
            interfaceC7000t1 = interfaceC7000t0;
        } else {
            Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
            boolean zBooleanValue = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
            c6994qI.P(395436314);
            boolean zC = c6994qI.c(zBooleanValue);
            Object objA = c6994qI.A();
            if (zC || objA == InterfaceC6988n.a.f86081a) {
                objA = Boolean.valueOf(D1.v.e().a().isLoggedIn());
                c6994qI.t(objA);
            }
            boolean zBooleanValue2 = ((Boolean) objA).booleanValue();
            c6994qI.Y(false);
            androidx.lifecycle.g0 g0VarA = p393t3.a.a(c6994qI);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            p374s3.a defaultViewModelCreationExtras = g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
            c10 = this;
            interfaceC7000t1 = interfaceC7000t0;
            c10.b(interfaceC7000t1, (l0) com.apple.android.music.library3.librarypin.j.g(((FloatingElementsViewModel) p393t3.b.a(kotlin.jvm.internal.G.f62970a.b(FloatingElementsViewModel.class), g0VarA, defaultViewModelCreationExtras, c6994qI)).getFloatingElementColorScheme(), c6994qI).getValue(), H0.i.c(-789415339, true, new T(list, context, zBooleanValue2), c6994qI), c6994qI, (i11 & 14) | BR.showDescription | ((i11 << 3) & 7168));
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Ba.n
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    InterfaceC7000t0 interfaceC7000t2 = interfaceC7000t1;
                    List list2 = list;
                    this.f1168a.p(interfaceC7000t2, list2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f1002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f1003b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C2558y f1004c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final p308oi.l<p252m1.A, Unit> f1005d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final p308oi.a<Unit> f1006e;

        public d() {
            throw null;
        }

        public d(String contentDescription, int i10, C2558y c2558y, p308oi.l lVar, p308oi.a onClick) {
            kotlin.jvm.internal.l.g(contentDescription, "contentDescription");
            kotlin.jvm.internal.l.g(onClick, "onClick");
            this.f1002a = contentDescription;
            this.f1003b = i10;
            this.f1004c = c2558y;
            this.f1005d = lVar;
            this.f1006e = onClick;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return kotlin.jvm.internal.l.c(this.f1002a, dVar.f1002a) && this.f1003b == dVar.f1003b && kotlin.jvm.internal.l.c(this.f1004c, dVar.f1004c) && kotlin.jvm.internal.l.c(this.f1005d, dVar.f1005d) && kotlin.jvm.internal.l.c(this.f1006e, dVar.f1006e);
        }

        public final int hashCode() {
            int iA = I.W.a(this.f1003b, this.f1002a.hashCode() * 31, 31);
            C2558y c2558y = this.f1004c;
            int iHashCode = (iA + (c2558y == null ? 0 : Long.hashCode(c2558y.f23313a))) * 31;
            p308oi.l<p252m1.A, Unit> lVar = this.f1005d;
            return this.f1006e.hashCode() + ((iHashCode + (lVar != null ? lVar.hashCode() : 0)) * 31);
        }

        public final String toString() {
            return "OptionMenuItem(contentDescription=" + this.f1002a + ", iconResourceId=" + this.f1003b + ", overrideTint=" + this.f1004c + ", onOffsetAndSizeStateChange=" + this.f1005d + ", onClick=" + this.f1006e + ")";
        }

        public /* synthetic */ d(String str, int i10, C2558y c2558y, p308oi.l lVar, p308oi.a aVar, int i11) {
            this(str, i10, (i11 & 4) != 0 ? null : c2558y, (i11 & 8) != 0 ? null : lVar, aVar);
        }
    }
}
