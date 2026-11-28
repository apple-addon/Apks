package p291o1;

import O1.j;
import V0.M;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.C4625j2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p252m1.AbstractC5433a;
import p252m1.Z;
import p252m1.y0;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends y0 implements Z, InterfaceC5553b, Z {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public l<? super M, Unit> f66622L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Y0.e f66623M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public float f66624Q;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public Object f66626U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f66627V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f66628W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f66629X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f66630Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f66631Z;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f66635d0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J f66637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f66639g;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f66642h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f66643i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public l<? super M, Unit> f66645j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f66646k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public Y0.e f66647k0;
    public boolean l;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public float f66649m0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public boolean f66651o0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f66653y;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f66641h = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f66644j = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public E.f f66652x = E.f.NotUsed;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f66621H = 0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f66625T = true;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final G f66632a0 = new G(this);

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final B0.c<T> f66633b0 = new B0.c<>(0, new T[16]);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f66634c0 = true;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f66636e0 = O1.b.b(0, 0, 15);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final c f66638f0 = new c();

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final b f66640g0 = new b();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f66648l0 = 0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final d f66650n0 = new d();

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f66655b;

        static {
            int[] iArr = new int[E.d.values().length];
            try {
                iArr[E.d.Measuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[E.d.LayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f66654a = iArr;
            int[] iArr2 = new int[E.f.values().length];
            try {
                iArr2[E.f.InMeasureBlock.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[E.f.InLayoutBlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f66655b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements p308oi.a<Unit> {
        public b() {
            super(0);
        }

        @Override // p308oi.a
        public final Unit invoke() {
            T t9 = T.this;
            J j10 = t9.f66637f;
            j10.f66537i = 0;
            B0.c<E> cVarK = j10.f66529a.K();
            E[] eArr = cVarK.f755a;
            int i10 = cVarK.f757c;
            for (int i11 = 0; i11 < i10; i11++) {
                T t10 = eArr[i11].f66496j0.f66543p;
                t10.f66641h = t10.f66644j;
                t10.f66644j = Log.LOG_LEVEL_OFF;
                t10.f66628W = false;
                if (t10.f66652x == E.f.InLayoutBlock) {
                    t10.f66652x = E.f.NotUsed;
                }
            }
            t9.n(U.f66660a);
            boolean z10 = t9.s().l;
            J j11 = t9.f66637f;
            if (z10) {
                List<E> listA = j11.f66529a.A();
                int size = listA.size();
                for (int i12 = 0; i12 < size; i12++) {
                    ((E) ((B0.c.a) listA).get(i12)).f66494i0.f66678d.l = true;
                }
            }
            t9.s().w0().n();
            if (t9.s().l) {
                List<E> listA2 = j11.f66529a.A();
                int size2 = listA2.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    ((E) ((B0.c.a) listA2).get(i13)).f66494i0.f66678d.l = false;
                }
            }
            E e10 = j11.f66529a;
            B0.c<E> cVarK2 = e10.K();
            E[] eArr2 = cVarK2.f755a;
            int i14 = cVarK2.f757c;
            for (int i15 = 0; i15 < i14; i15++) {
                E e11 = eArr2[i15];
                if (e11.f66496j0.f66543p.f66641h != e11.I()) {
                    e10.X();
                    e10.N();
                    if (e11.I() == Integer.MAX_VALUE) {
                        J j12 = e11.f66496j0;
                        if (j12.f66531c || C4625j2.e(e11)) {
                            O o10 = j12.f66544q;
                            kotlin.jvm.internal.l.d(o10);
                            o10.e0(false);
                        }
                        j12.f66543p.l0();
                    }
                }
            }
            t9.n(V.f66661a);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<Unit> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final Unit invoke() {
            T t9 = T.this;
            t9.f66637f.a().z(t9.f66636e0);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends n implements p308oi.a<Unit> {
        public d() {
            super(0);
        }

        @Override // p308oi.a
        public final Unit invoke() {
            y0.a placementScope;
            T t9 = T.this;
            AbstractC5558d0 abstractC5558d0 = t9.f66637f.a().f66712V;
            J j10 = t9.f66637f;
            if (abstractC5558d0 == null || (placementScope = abstractC5558d0.f66554x) == null) {
                placementScope = I.a(j10.f66529a).getPlacementScope();
            }
            l<? super M, Unit> lVar = t9.f66645j0;
            Y0.e eVar = t9.f66647k0;
            if (eVar != null) {
                AbstractC5558d0 abstractC5558d0A = j10.a();
                long j11 = t9.f66648l0;
                float f10 = t9.f66649m0;
                placementScope.getClass();
                y0.a.b(placementScope, abstractC5558d0A);
                abstractC5558d0A.W(j.d(j11, abstractC5558d0A.f65023e), f10, eVar);
            } else if (lVar == null) {
                AbstractC5558d0 abstractC5558d0A2 = j10.a();
                long j12 = t9.f66648l0;
                float f11 = t9.f66649m0;
                placementScope.getClass();
                y0.a.b(placementScope, abstractC5558d0A2);
                abstractC5558d0A2.X(j.d(j12, abstractC5558d0A2.f65023e), f11, null);
            } else {
                AbstractC5558d0 abstractC5558d0A3 = j10.a();
                long j13 = t9.f66648l0;
                float f12 = t9.f66649m0;
                placementScope.getClass();
                y0.a.b(placementScope, abstractC5558d0A3);
                abstractC5558d0A3.X(j.d(j13, abstractC5558d0A3.f65023e), f12, lVar);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements l<InterfaceC5553b, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f66659a = new e(1);

        @Override // p308oi.l
        public final Unit invoke(InterfaceC5553b interfaceC5553b) {
            interfaceC5553b.j().f66665c = false;
            return Unit.f62964a;
        }
    }

    public T(J j10) {
        this.f66637f = j10;
    }

    public final void A0(long j10, float f10, l<? super M, Unit> lVar, Y0.e eVar) {
        y0.a placementScope;
        J j11 = this.f66637f;
        E e10 = j11.f66529a;
        try {
            this.f66628W = true;
            if (!j.b(j10, this.f66621H) || this.f66651o0) {
                if (j11.f66539k || j11.f66538j || this.f66651o0) {
                    this.f66630Y = true;
                    this.f66651o0 = false;
                }
                n0();
            }
            O o10 = j11.f66544q;
            if (o10 != null && o10.f66581T == O.a.IsNotPlaced) {
                J j12 = o10.f66593f;
                if (!C4625j2.e(j12.f66529a)) {
                    j12.f66531c = true;
                }
            }
            O o11 = j11.f66544q;
            if (o11 != null && o11.c0()) {
                AbstractC5558d0 abstractC5558d0 = j11.a().f66712V;
                E e11 = j11.f66529a;
                if (abstractC5558d0 == null || (placementScope = abstractC5558d0.f66554x) == null) {
                    placementScope = I.a(e11).getPlacementScope();
                }
                O o12 = j11.f66544q;
                kotlin.jvm.internal.l.d(o12);
                E eH = e11.H();
                if (eH != null) {
                    eH.f66496j0.f66536h = 0;
                }
                o12.f66596j = Log.LOG_LEVEL_OFF;
                placementScope.h(o12, (int) (j10 >> 32), (int) (4294967295L & j10), 0.0f);
            }
            O o13 = j11.f66544q;
            if (o13 != null && !o13.f66598x) {
                p234l1.a.b("Error: Placement happened before lookahead.");
            }
            w0(j10, f10, lVar, eVar);
            Unit unit = Unit.f62964a;
        } catch (Throwable th2) {
            e10.j0(th2);
            throw null;
        }
    }

    public final boolean B0(long j10) {
        J j11 = this.f66637f;
        E e10 = j11.f66529a;
        E e11 = j11.f66529a;
        try {
            if (e10.f66507t0) {
                p234l1.a.a("measure is called on a deactivated node");
            }
            q0 q0VarA = I.a(e11);
            E eH = e11.H();
            boolean z10 = true;
            e11.f66493h0 = e11.f66493h0 || (eH != null && eH.f66493h0);
            if (!e11.D() && O1.a.b(this.f65022d, j10)) {
                ((androidx.compose.ui.platform.a) q0VarA).o(e11, false);
                e11.i0();
                return false;
            }
            this.f66632a0.f66668f = false;
            n(e.f66659a);
            this.f66646k = true;
            long j12 = j11.a().f65021c;
            Z(j10);
            E.d dVar = j11.f66532d;
            E.d dVar2 = E.d.Idle;
            if (dVar != dVar2) {
                p234l1.a.b("layout state is not idle before measure starts");
            }
            this.f66636e0 = j10;
            E.d dVar3 = E.d.Measuring;
            j11.f66532d = dVar3;
            this.f66629X = false;
            A0 snapshotObserver = I.a(e11).getSnapshotObserver();
            snapshotObserver.f66444a.c(e11, snapshotObserver.f66446c, this.f66638f0);
            if (j11.f66532d == dVar3) {
                this.f66630Y = true;
                this.f66631Z = true;
                j11.f66532d = dVar2;
            }
            if (O1.l.b(j11.a().f65021c, j12) && j11.a().f65019a == this.f65019a && j11.a().f65020b == this.f65020b) {
                z10 = false;
            }
            Y((((long) j11.a().f65020b) & 4294967295L) | (((long) j11.a().f65019a) << 32));
            return z10;
        } catch (Throwable th2) {
            e10.j0(th2);
            throw null;
        }
    }

    @Override // p291o1.InterfaceC5553b
    public final void O() {
        E.g0(this.f66637f.f66529a, false, 7);
    }

    @Override // p252m1.y0
    public final int Q() {
        return this.f66637f.a().Q();
    }

    @Override // p252m1.y0
    public final int T() {
        return this.f66637f.a().T();
    }

    @Override // p252m1.y0
    public final void W(long j10, float f10, Y0.e eVar) {
        A0(j10, f10, null, eVar);
    }

    @Override // p252m1.y0
    public final void X(long j10, float f10, l<? super M, Unit> lVar) {
        A0(j10, f10, lVar, null);
    }

    public final List<T> c0() {
        J j10 = this.f66637f;
        j10.f66529a.o0();
        boolean z10 = this.f66634c0;
        B0.c<T> cVar = this.f66633b0;
        if (!z10) {
            return cVar.n();
        }
        E e10 = j10.f66529a;
        B0.c<E> cVarK = e10.K();
        E[] eArr = cVarK.f755a;
        int i10 = cVarK.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            E e11 = eArr[i11];
            if (cVar.f757c <= i11) {
                cVar.e(e11.f66496j0.f66543p);
            } else {
                T t9 = e11.f66496j0.f66543p;
                T[] tArr = cVar.f755a;
                T t10 = tArr[i11];
                tArr[i11] = t9;
            }
        }
        cVar.u(((B0.c.a) e10.A()).f758a.f757c, cVar.f757c);
        this.f66634c0 = false;
        return cVar.n();
    }

    @Override // p252m1.InterfaceC5442e0, p252m1.InterfaceC5472u
    public final Object d() {
        return this.f66626U;
    }

    public final void e0() {
        boolean z10 = this.f66627V;
        this.f66627V = true;
        J j10 = this.f66637f;
        E e10 = j10.f66529a;
        if (!z10) {
            e10.f66494i0.f66677c.I1();
            I.a(e10).getRectManager().e(j10.f66529a, true);
            if (e10.D()) {
                E.g0(e10, true, 6);
            } else if (e10.f66496j0.f66533e) {
                E.e0(e10, true, 6);
            }
        }
        C5554b0 c5554b0 = e10.f66494i0;
        AbstractC5558d0 abstractC5558d0 = c5554b0.f66677c.f66711U;
        for (AbstractC5558d0 abstractC5558d1 = c5554b0.f66678d; !kotlin.jvm.internal.l.c(abstractC5558d1, abstractC5558d0) && abstractC5558d1 != null; abstractC5558d1 = abstractC5558d1.f66711U) {
            if (abstractC5558d1.f66732p0) {
                abstractC5558d1.C1();
            }
        }
        B0.c<E> cVarK = e10.K();
        E[] eArr = cVarK.f755a;
        int i10 = cVarK.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            E e11 = eArr[i11];
            if (e11.I() != Integer.MAX_VALUE) {
                e11.f66496j0.f66543p.e0();
                E.h0(e11);
            }
        }
    }

    @Override // p252m1.InterfaceC5472u
    public final int f(int i10) {
        J j10 = this.f66637f;
        if (!C4625j2.e(j10.f66529a)) {
            p0();
            return j10.a().f(i10);
        }
        O o10 = j10.f66544q;
        kotlin.jvm.internal.l.d(o10);
        return o10.f(i10);
    }

    @Override // p291o1.InterfaceC5553b
    public final InterfaceC5553b g() {
        J j10;
        E eH = this.f66637f.f66529a.H();
        if (eH == null || (j10 = eH.f66496j0) == null) {
            return null;
        }
        return j10.f66543p;
    }

    @Override // p252m1.InterfaceC5442e0
    public final int h(AbstractC5433a abstractC5433a) {
        J j10 = this.f66637f;
        E eH = j10.f66529a.H();
        E.d dVar = eH != null ? eH.f66496j0.f66532d : null;
        E.d dVar2 = E.d.Measuring;
        G g10 = this.f66632a0;
        if (dVar == dVar2) {
            g10.f66665c = true;
        } else {
            E eH2 = j10.f66529a.H();
            if ((eH2 != null ? eH2.f66496j0.f66532d : null) == E.d.LayingOut) {
                g10.f66666d = true;
            }
        }
        this.f66653y = true;
        int iH = j10.a().h(abstractC5433a);
        this.f66653y = false;
        return iH;
    }

    @Override // p291o1.InterfaceC5553b
    public final AbstractC5551a j() {
        return this.f66632a0;
    }

    @Override // p291o1.Z
    public final void k(boolean z10) {
        J j10 = this.f66637f;
        if (z10 != j10.a().f66552j) {
            j10.a().f66552j = z10;
            this.f66651o0 = true;
        }
    }

    @Override // p291o1.InterfaceC5553b
    public final void l() {
        this.f66635d0 = true;
        G g10 = this.f66632a0;
        g10.i();
        boolean z10 = this.f66630Y;
        J j10 = this.f66637f;
        if (z10) {
            B0.c<E> cVarK = j10.f66529a.K();
            E[] eArr = cVarK.f755a;
            int i10 = cVarK.f757c;
            for (int i11 = 0; i11 < i10; i11++) {
                E e10 = eArr[i11];
                if (e10.D() && e10.E() == E.f.InMeasureBlock && E.Z(e10)) {
                    E.g0(j10.f66529a, false, 7);
                }
            }
        }
        if (this.f66631Z || (!this.f66653y && !s().l && this.f66630Y)) {
            this.f66630Y = false;
            E.d dVar = j10.f66532d;
            j10.f66532d = E.d.LayingOut;
            j10.g(false);
            E e11 = j10.f66529a;
            A0 snapshotObserver = I.a(e11).getSnapshotObserver();
            snapshotObserver.f66444a.c(e11, snapshotObserver.f66448e, this.f66640g0);
            j10.f66532d = dVar;
            this.f66631Z = false;
        }
        if (g10.f66666d) {
            g10.f66667e = true;
        }
        if (g10.f66664b && g10.f()) {
            g10.h();
        }
        this.f66635d0 = false;
    }

    public final void l0() {
        if (this.f66627V) {
            this.f66627V = false;
            J j10 = this.f66637f;
            p467x1.d rectManager = I.a(j10.f66529a).getRectManager();
            E e10 = j10.f66529a;
            rectManager.g(e10);
            C5554b0 c5554b0 = e10.f66494i0;
            AbstractC5558d0 abstractC5558d0 = c5554b0.f66677c.f66711U;
            for (AbstractC5558d0 abstractC5558d1 = c5554b0.f66678d; !kotlin.jvm.internal.l.c(abstractC5558d1, abstractC5558d0) && abstractC5558d1 != null; abstractC5558d1 = abstractC5558d1.f66711U) {
                abstractC5558d1.N1();
                abstractC5558d1.W1();
            }
            B0.c<E> cVarK = e10.K();
            E[] eArr = cVarK.f755a;
            int i10 = cVarK.f757c;
            for (int i11 = 0; i11 < i10; i11++) {
                eArr[i11].f66496j0.f66543p.l0();
            }
        }
    }

    @Override // p291o1.InterfaceC5553b
    public final void n(l<? super InterfaceC5553b, Unit> lVar) {
        B0.c<E> cVarK = this.f66637f.f66529a.K();
        E[] eArr = cVarK.f755a;
        int i10 = cVarK.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            lVar.invoke(eArr[i11].f66496j0.f66543p);
        }
    }

    public final void n0() {
        J j10 = this.f66637f;
        if (j10.l > 0) {
            B0.c<E> cVarK = j10.f66529a.K();
            E[] eArr = cVarK.f755a;
            int i10 = cVarK.f757c;
            for (int i11 = 0; i11 < i10; i11++) {
                E e10 = eArr[i11];
                J j11 = e10.f66496j0;
                boolean z10 = j11.f66538j;
                T t9 = j11.f66543p;
                if ((z10 || j11.f66539k) && !t9.f66630Y) {
                    e10.f0(false);
                }
                t9.n0();
            }
        }
    }

    @Override // p252m1.InterfaceC5472u
    public final int o(int i10) {
        J j10 = this.f66637f;
        if (!C4625j2.e(j10.f66529a)) {
            p0();
            return j10.a().o(i10);
        }
        O o10 = j10.f66544q;
        kotlin.jvm.internal.l.d(o10);
        return o10.o(i10);
    }

    public final void p0() {
        E.f fVar;
        J j10 = this.f66637f;
        E.g0(j10.f66529a, false, 7);
        E e10 = j10.f66529a;
        E eH = e10.H();
        if (eH == null || e10.f66489f0 != E.f.NotUsed) {
            return;
        }
        int i10 = a.f66654a[eH.f66496j0.f66532d.ordinal()];
        if (i10 != 1) {
            fVar = i10 != 2 ? eH.f66489f0 : E.f.InLayoutBlock;
        } else {
            fVar = E.f.InMeasureBlock;
        }
        e10.f66489f0 = fVar;
    }

    @Override // p291o1.InterfaceC5553b
    public final void requestLayout() {
        E e10 = this.f66637f.f66529a;
        E.c cVar = E.f66463u0;
        e10.f0(false);
    }

    @Override // p291o1.InterfaceC5553b
    public final C5586v s() {
        return this.f66637f.f66529a.f66494i0.f66677c;
    }

    public final void u0() {
        this.f66643i0 = true;
        J j10 = this.f66637f;
        E eH = j10.f66529a.H();
        float f10 = s().f66722f0;
        E e10 = j10.f66529a;
        C5554b0 c5554b0 = e10.f66494i0;
        AbstractC5558d0 abstractC5558d0 = c5554b0.f66678d;
        while (abstractC5558d0 != c5554b0.f66677c) {
            kotlin.jvm.internal.l.e(abstractC5558d0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C c10 = (C) abstractC5558d0;
            f10 += c10.f66722f0;
            abstractC5558d0 = c10.f66711U;
        }
        if (f10 != this.f66642h0) {
            this.f66642h0 = f10;
            if (eH != null) {
                eH.X();
            }
            if (eH != null) {
                eH.N();
            }
        }
        if (!s().l) {
            boolean z10 = this.f66627V;
            if (!z10 || this.f66632a0.e()) {
                e0();
            }
            if (z10) {
                e10.f66494i0.f66677c.I1();
            } else {
                if (eH != null) {
                    eH.N();
                }
                if (this.f66639g && eH != null) {
                    eH.f0(false);
                }
            }
        }
        if (eH == null) {
            this.f66644j = 0;
        } else if (!this.f66639g) {
            J j11 = eH.f66496j0;
            if (j11.f66532d == E.d.LayingOut) {
                if (this.f66644j != Integer.MAX_VALUE) {
                    p234l1.a.b("Place was called on a node which was placed already");
                }
                int i10 = j11.f66537i;
                this.f66644j = i10;
                j11.f66537i = i10 + 1;
            }
        }
        l();
    }

    @Override // p252m1.InterfaceC5472u
    public final int v(int i10) {
        J j10 = this.f66637f;
        if (!C4625j2.e(j10.f66529a)) {
            p0();
            return j10.a().v(i10);
        }
        O o10 = j10.f66544q;
        kotlin.jvm.internal.l.d(o10);
        return o10.v(i10);
    }

    @Override // p291o1.InterfaceC5553b
    public final int w() {
        return this.f66644j;
    }

    public final void w0(long j10, float f10, l<? super M, Unit> lVar, Y0.e eVar) {
        J j11 = this.f66637f;
        if (j11.f66529a.f66507t0) {
            p234l1.a.a("place is called on a deactivated node");
        }
        j11.f66532d = E.d.LayingOut;
        this.f66621H = j10;
        this.f66624Q = f10;
        this.f66622L = lVar;
        this.f66623M = eVar;
        this.f66643i0 = false;
        E e10 = j11.f66529a;
        q0 q0VarA = I.a(e10);
        if (this.f66630Y || !this.f66627V) {
            this.f66632a0.f66669g = false;
            j11.f(false);
            this.f66645j0 = lVar;
            this.f66648l0 = j10;
            this.f66649m0 = f10;
            this.f66647k0 = eVar;
            A0 snapshotObserver = q0VarA.getSnapshotObserver();
            snapshotObserver.f66444a.c(e10, snapshotObserver.f66449f, this.f66650n0);
        } else {
            AbstractC5558d0 abstractC5558d0A = j11.a();
            abstractC5558d0A.R1(j.d(j10, abstractC5558d0A.f65023e), f10, lVar, eVar);
            u0();
        }
        j11.f66532d = E.d.Idle;
        if (j11.a().l && (j11.f66539k || j11.f66538j)) {
            requestLayout();
        }
        this.l = true;
    }

    @Override // p252m1.InterfaceC5472u
    public final int x(int i10) {
        J j10 = this.f66637f;
        if (!C4625j2.e(j10.f66529a)) {
            p0();
            return j10.a().x(i10);
        }
        O o10 = j10.f66544q;
        kotlin.jvm.internal.l.d(o10);
        return o10.x(i10);
    }

    @Override // p252m1.Z
    public final y0 z(long j10) {
        E.f fVar;
        J j11 = this.f66637f;
        E e10 = j11.f66529a;
        E.f fVar2 = e10.f66489f0;
        E.f fVar3 = E.f.NotUsed;
        if (fVar2 == fVar3) {
            e10.o();
        }
        if (C4625j2.e(j11.f66529a)) {
            O o10 = j11.f66544q;
            kotlin.jvm.internal.l.d(o10);
            o10.f66597k = fVar3;
            o10.z(j10);
        }
        E e11 = j11.f66529a;
        E eH = e11.H();
        if (eH != null) {
            if (this.f66652x != fVar3 && !e11.f66493h0) {
                p234l1.a.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            J j12 = eH.f66496j0;
            int i10 = a.f66654a[j12.f66532d.ordinal()];
            if (i10 == 1) {
                fVar = E.f.InMeasureBlock;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + j12.f66532d);
                }
                fVar = E.f.InLayoutBlock;
            }
            this.f66652x = fVar;
        } else {
            this.f66652x = fVar3;
        }
        B0(j10);
        return this;
    }
}
