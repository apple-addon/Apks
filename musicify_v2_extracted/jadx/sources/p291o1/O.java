package p291o1;

import O1.j;
import V0.M;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.C4609h0;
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
public final class O extends y0 implements Z, InterfaceC5553b, Z {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public O1.a f66577H;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public l<? super M, Unit> f66579M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Y0.e f66580Q;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f66585X;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Object f66588a0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f66592e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J f66593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f66594g;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f66598x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f66599y;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f66595h = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f66596j = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public E.f f66597k = E.f.NotUsed;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public long f66578L = 0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public a f66581T = a.IsNotPlaced;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final K f66582U = new K(this);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final B0.c<O> f66583V = new B0.c<>(0, new O[16]);

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f66584W = true;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final c f66586Y = new c();

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f66587Z = true;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f66589b0 = O1.b.b(0, 0, 15);

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final e f66590c0 = new e();

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final d f66591d0 = new d();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a IsNotPlaced;
        public static final a IsPlacedInApproach;
        public static final a IsPlacedInLookahead;

        static {
            a aVar = new a("IsPlacedInLookahead", 0);
            IsPlacedInLookahead = aVar;
            a aVar2 = new a("IsPlacedInApproach", 1);
            IsPlacedInApproach = aVar2;
            a aVar3 = new a("IsNotPlaced", 2);
            IsNotPlaced = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f66601b;

        static {
            int[] iArr = new int[E.d.values().length];
            try {
                iArr[E.d.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[E.d.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[E.d.LayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[E.d.LookaheadLayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f66600a = iArr;
            int[] iArr2 = new int[E.f.values().length];
            try {
                iArr2[E.f.InMeasureBlock.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[E.f.InLayoutBlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f66601b = iArr2;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements p308oi.a<Unit> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final Unit invoke() {
            O o10 = O.this;
            J j10 = o10.f66593f;
            j10.f66536h = 0;
            B0.c<E> cVarK = j10.f66529a.K();
            E[] eArr = cVarK.f755a;
            int i10 = cVarK.f757c;
            for (int i11 = 0; i11 < i10; i11++) {
                O o11 = eArr[i11].f66496j0.f66544q;
                kotlin.jvm.internal.l.d(o11);
                o11.f66595h = o11.f66596j;
                o11.f66596j = Log.LOG_LEVEL_OFF;
                if (o11.f66597k == E.f.InLayoutBlock) {
                    o11.f66597k = E.f.NotUsed;
                }
            }
            o10.n(P.f66606a);
            C5586v.a aVar = o10.s().f66810A0;
            J j11 = o10.f66593f;
            if (aVar != null) {
                boolean z10 = aVar.l;
                List<E> listA = j11.f66529a.A();
                int size = listA.size();
                for (int i12 = 0; i12 < size; i12++) {
                    N nL1 = ((E) ((B0.c.a) listA).get(i12)).f66494i0.f66678d.l1();
                    if (nL1 != null) {
                        nL1.l = z10;
                    }
                }
            }
            C5586v.a aVar2 = o10.s().f66810A0;
            kotlin.jvm.internal.l.d(aVar2);
            aVar2.w0().n();
            if (o10.s().f66810A0 != null) {
                List<E> listA2 = j11.f66529a.A();
                int size2 = listA2.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    N nL2 = ((E) ((B0.c.a) listA2).get(i13)).f66494i0.f66678d.l1();
                    if (nL2 != null) {
                        nL2.l = false;
                    }
                }
            }
            B0.c<E> cVarK2 = j11.f66529a.K();
            E[] eArr2 = cVarK2.f755a;
            int i14 = cVarK2.f757c;
            for (int i15 = 0; i15 < i14; i15++) {
                O o12 = eArr2[i15].f66496j0.f66544q;
                kotlin.jvm.internal.l.d(o12);
                int i16 = o12.f66595h;
                int i17 = o12.f66596j;
                if (i16 != i17 && i17 == Integer.MAX_VALUE) {
                    o12.e0(true);
                }
            }
            o10.n(Q.f66607a);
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
            N nL1;
            O o10 = O.this;
            boolean zE = C4625j2.e(o10.f66593f.f66529a);
            J j10 = o10.f66593f;
            y0.a placementScope = null;
            if (zE || j10.f66531c) {
                AbstractC5558d0 abstractC5558d0 = j10.a().f66712V;
                if (abstractC5558d0 != null) {
                    placementScope = abstractC5558d0.f66554x;
                }
            } else {
                AbstractC5558d0 abstractC5558d1 = j10.a().f66712V;
                if (abstractC5558d1 != null && (nL1 = abstractC5558d1.l1()) != null) {
                    placementScope = nL1.f66554x;
                }
            }
            if (placementScope == null) {
                placementScope = I.a(j10.f66529a).getPlacementScope();
            }
            N nL2 = j10.a().l1();
            kotlin.jvm.internal.l.d(nL2);
            y0.a.j(placementScope, nL2, o10.f66578L);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends n implements p308oi.a<Unit> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final Unit invoke() {
            O o10 = O.this;
            N nL1 = o10.f66593f.a().l1();
            kotlin.jvm.internal.l.d(nL1);
            nL1.z(o10.f66589b0);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends n implements l<InterfaceC5553b, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f66605a = new f(1);

        @Override // p308oi.l
        public final Unit invoke(InterfaceC5553b interfaceC5553b) {
            interfaceC5553b.j().f66665c = false;
            return Unit.f62964a;
        }
    }

    public O(J j10) {
        this.f66593f = j10;
        this.f66588a0 = j10.f66543p.f66626U;
    }

    public final boolean A0(long j10) {
        long j11;
        J j12 = this.f66593f;
        E e10 = j12.f66529a;
        E e11 = j12.f66529a;
        try {
            if (e10.f66507t0) {
                p234l1.a.a("measure is called on a deactivated node");
            }
            E eH = e11.H();
            e11.f66493h0 = e11.f66493h0 || (eH != null && eH.f66493h0);
            if (!e11.f66496j0.f66533e) {
                O1.a aVar = this.f66577H;
                if (aVar == null ? false : O1.a.b(aVar.f14391a, j10)) {
                    androidx.compose.ui.platform.a aVar2 = e11.f66468L;
                    if (aVar2 != null) {
                        aVar2.o(e11, true);
                    }
                    e11.i0();
                    return false;
                }
            }
            this.f66577H = new O1.a(j10);
            Z(j10);
            this.f66582U.f66668f = false;
            n(f.f66605a);
            if (this.f66599y) {
                j11 = this.f65021c;
            } else {
                long j13 = Integer.MIN_VALUE;
                j11 = (j13 & 4294967295L) | (j13 << 32);
            }
            this.f66599y = true;
            N nL1 = j12.a().l1();
            if (!(nL1 != null)) {
                p234l1.a.b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            j12.c(j10);
            Y((((long) nL1.f65020b) & 4294967295L) | (((long) nL1.f65019a) << 32));
            return (((int) (j11 >> 32)) == nL1.f65019a && ((int) (j11 & 4294967295L)) == nL1.f65020b) ? false : true;
        } catch (Throwable th2) {
            e10.j0(th2);
            throw null;
        }
    }

    @Override // p291o1.InterfaceC5553b
    public final void O() {
        E.e0(this.f66593f.f66529a, false, 7);
    }

    @Override // p252m1.y0
    public final int Q() {
        N nL1 = this.f66593f.a().l1();
        kotlin.jvm.internal.l.d(nL1);
        return nL1.Q();
    }

    @Override // p252m1.y0
    public final int T() {
        N nL1 = this.f66593f.a().l1();
        kotlin.jvm.internal.l.d(nL1);
        return nL1.T();
    }

    @Override // p252m1.y0
    public final void W(long j10, float f10, Y0.e eVar) {
        w0(j10, eVar, null);
    }

    @Override // p252m1.y0
    public final void X(long j10, float f10, l<? super M, Unit> lVar) {
        w0(j10, null, lVar);
    }

    public final boolean c0() {
        J j10 = this.f66593f;
        return C4625j2.e(j10.f66529a) || j10.f66531c;
    }

    @Override // p252m1.InterfaceC5442e0, p252m1.InterfaceC5472u
    public final Object d() {
        return this.f66588a0;
    }

    public final void e0(boolean z10) {
        if (z10 && c0()) {
            return;
        }
        if (z10 || c0()) {
            this.f66581T = a.IsNotPlaced;
            B0.c<E> cVarK = this.f66593f.f66529a.K();
            E[] eArr = cVarK.f755a;
            int i10 = cVarK.f757c;
            for (int i11 = 0; i11 < i10; i11++) {
                O o10 = eArr[i11].f66496j0.f66544q;
                kotlin.jvm.internal.l.d(o10);
                o10.e0(true);
            }
        }
    }

    @Override // p252m1.InterfaceC5472u
    public final int f(int i10) {
        p0();
        N nL1 = this.f66593f.a().l1();
        kotlin.jvm.internal.l.d(nL1);
        return nL1.f(i10);
    }

    @Override // p291o1.InterfaceC5553b
    public final InterfaceC5553b g() {
        J j10;
        E eH = this.f66593f.f66529a.H();
        if (eH == null || (j10 = eH.f66496j0) == null) {
            return null;
        }
        return j10.f66544q;
    }

    @Override // p252m1.InterfaceC5442e0
    public final int h(AbstractC5433a abstractC5433a) {
        J j10 = this.f66593f;
        E eH = j10.f66529a.H();
        E.d dVar = eH != null ? eH.f66496j0.f66532d : null;
        E.d dVar2 = E.d.LookaheadMeasuring;
        K k10 = this.f66582U;
        if (dVar == dVar2) {
            k10.f66665c = true;
        } else {
            E eH2 = j10.f66529a.H();
            if ((eH2 != null ? eH2.f66496j0.f66532d : null) == E.d.LookaheadLayingOut) {
                k10.f66666d = true;
            }
        }
        this.l = true;
        N nL1 = j10.a().l1();
        kotlin.jvm.internal.l.d(nL1);
        int iH = nL1.h(abstractC5433a);
        this.l = false;
        return iH;
    }

    @Override // p291o1.InterfaceC5553b
    public final AbstractC5551a j() {
        return this.f66582U;
    }

    @Override // p291o1.Z
    public final void k(boolean z10) {
        N nL1;
        J j10 = this.f66593f;
        N nL2 = j10.a().l1();
        if (Boolean.valueOf(z10).equals(nL2 != null ? Boolean.valueOf(nL2.f66552j) : null) || (nL1 = j10.a().l1()) == null) {
            return;
        }
        nL1.f66552j = z10;
    }

    @Override // p291o1.InterfaceC5553b
    public final void l() {
        this.f66585X = true;
        K k10 = this.f66582U;
        k10.i();
        J j10 = this.f66593f;
        boolean z10 = j10.f66534f;
        E e10 = j10.f66529a;
        if (z10) {
            B0.c<E> cVarK = e10.K();
            E[] eArr = cVarK.f755a;
            int i10 = cVarK.f757c;
            for (int i11 = 0; i11 < i10; i11++) {
                E e11 = eArr[i11];
                if (e11.f66496j0.f66533e && e11.F() == E.f.InMeasureBlock) {
                    J j11 = e11.f66496j0;
                    O o10 = j11.f66544q;
                    kotlin.jvm.internal.l.d(o10);
                    O o11 = j11.f66544q;
                    O1.a aVar = o11 != null ? o11.f66577H : null;
                    kotlin.jvm.internal.l.d(aVar);
                    if (o10.A0(aVar.f14391a)) {
                        E.e0(e10, false, 7);
                    }
                }
            }
        }
        C5586v.a aVar2 = s().f66810A0;
        kotlin.jvm.internal.l.d(aVar2);
        if (j10.f66535g || (!this.l && !aVar2.l && j10.f66534f)) {
            j10.f66534f = false;
            E.d dVar = j10.f66532d;
            j10.f66532d = E.d.LookaheadLayingOut;
            j10.i(false);
            A0 snapshotObserver = I.a(e10).getSnapshotObserver();
            snapshotObserver.f66444a.c(e10, snapshotObserver.f66451h, this.f66586Y);
            j10.f66532d = dVar;
            if (j10.f66540m && aVar2.l) {
                requestLayout();
            }
            j10.f66535g = false;
        }
        if (k10.f66666d) {
            k10.f66667e = true;
        }
        if (k10.f66664b && k10.f()) {
            k10.h();
        }
        this.f66585X = false;
    }

    public final void l0() {
        a aVar = this.f66581T;
        J j10 = this.f66593f;
        if (j10.f66531c) {
            this.f66581T = a.IsPlacedInApproach;
        } else {
            this.f66581T = a.IsPlacedInLookahead;
        }
        a aVar2 = a.IsPlacedInLookahead;
        E e10 = j10.f66529a;
        if (aVar != aVar2 && j10.f66533e) {
            E.e0(e10, true, 6);
        }
        B0.c<E> cVarK = e10.K();
        E[] eArr = cVarK.f755a;
        int i10 = cVarK.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            E e11 = eArr[i11];
            O o10 = e11.f66496j0.f66544q;
            if (o10 == null) {
                throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
            }
            if (o10.f66596j != Integer.MAX_VALUE) {
                o10.l0();
                E.h0(e11);
            }
        }
    }

    @Override // p291o1.InterfaceC5553b
    public final void n(l<? super InterfaceC5553b, Unit> lVar) {
        B0.c<E> cVarK = this.f66593f.f66529a.K();
        E[] eArr = cVarK.f755a;
        int i10 = cVarK.f757c;
        for (int i11 = 0; i11 < i10; i11++) {
            O o10 = eArr[i11].f66496j0.f66544q;
            kotlin.jvm.internal.l.d(o10);
            lVar.invoke(o10);
        }
    }

    public final void n0() {
        J j10 = this.f66593f;
        if (j10.f66542o > 0) {
            B0.c<E> cVarK = j10.f66529a.K();
            E[] eArr = cVarK.f755a;
            int i10 = cVarK.f757c;
            for (int i11 = 0; i11 < i10; i11++) {
                E e10 = eArr[i11];
                J j11 = e10.f66496j0;
                if ((j11.f66540m || j11.f66541n) && !j11.f66534f) {
                    e10.d0(false);
                }
                O o10 = j11.f66544q;
                if (o10 != null) {
                    o10.n0();
                }
            }
        }
    }

    @Override // p252m1.InterfaceC5472u
    public final int o(int i10) {
        p0();
        N nL1 = this.f66593f.a().l1();
        kotlin.jvm.internal.l.d(nL1);
        return nL1.o(i10);
    }

    public final void p0() {
        E.f fVar;
        J j10 = this.f66593f;
        E.e0(j10.f66529a, false, 7);
        E e10 = j10.f66529a;
        E eH = e10.H();
        if (eH == null || e10.f66489f0 != E.f.NotUsed) {
            return;
        }
        int i10 = b.f66600a[eH.f66496j0.f66532d.ordinal()];
        if (i10 != 2) {
            fVar = i10 != 3 ? eH.f66489f0 : E.f.InLayoutBlock;
        } else {
            fVar = E.f.InMeasureBlock;
        }
        e10.f66489f0 = fVar;
    }

    @Override // p291o1.InterfaceC5553b
    public final void requestLayout() {
        E e10 = this.f66593f.f66529a;
        E.c cVar = E.f66463u0;
        e10.d0(false);
    }

    @Override // p291o1.InterfaceC5553b
    public final C5586v s() {
        return this.f66593f.f66529a.f66494i0.f66677c;
    }

    public final void u0() {
        J j10;
        E.d dVar;
        this.f66592e0 = true;
        J j11 = this.f66593f;
        E eH = j11.f66529a.H();
        a aVar = this.f66581T;
        if ((aVar != a.IsPlacedInLookahead && !j11.f66531c) || (aVar != a.IsPlacedInApproach && j11.f66531c)) {
            l0();
            if (this.f66594g && eH != null) {
                eH.d0(false);
            }
        }
        if (eH == null) {
            this.f66596j = 0;
        } else if (!this.f66594g && ((dVar = (j10 = eH.f66496j0).f66532d) == E.d.LayingOut || dVar == E.d.LookaheadLayingOut)) {
            if (this.f66596j != Integer.MAX_VALUE) {
                p234l1.a.b("Place was called on a node which was placed already");
            }
            int i10 = j10.f66536h;
            this.f66596j = i10;
            j10.f66536h = i10 + 1;
        }
        l();
    }

    @Override // p252m1.InterfaceC5472u
    public final int v(int i10) {
        p0();
        N nL1 = this.f66593f.a().l1();
        kotlin.jvm.internal.l.d(nL1);
        return nL1.v(i10);
    }

    @Override // p291o1.InterfaceC5553b
    public final int w() {
        return this.f66596j;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006e A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0007, B:5:0x000d, B:7:0x0013, B:9:0x0018, B:10:0x001a, B:12:0x001e, B:15:0x0026, B:17:0x0035, B:19:0x0039, B:22:0x003f, B:21:0x003d, B:23:0x0042, B:25:0x004c, B:30:0x0056, B:32:0x0082, B:31:0x006e), top: B:36:0x0007 }] */
    public final void w0(long j10, Y0.e eVar, l lVar) {
        J j11 = this.f66593f;
        E e10 = j11.f66529a;
        E e11 = j11.f66529a;
        try {
            E eH = e10.H();
            E.d dVar = eH != null ? eH.f66496j0.f66532d : null;
            E.d dVar2 = E.d.LookaheadLayingOut;
            if (dVar == dVar2) {
                j11.f66531c = false;
            }
            if (e11.f66507t0) {
                p234l1.a.a("place is called on a deactivated node");
            }
            j11.f66532d = dVar2;
            boolean z10 = true;
            this.f66598x = true;
            this.f66592e0 = false;
            if (!j.b(j10, this.f66578L)) {
                if (j11.f66541n || j11.f66540m) {
                    j11.f66534f = true;
                }
                n0();
            }
            q0 q0VarA = I.a(e11);
            this.f66578L = j10;
            if (j11.f66534f) {
                j11.h(false);
                this.f66582U.f66669g = false;
                A0 snapshotObserver = q0VarA.getSnapshotObserver();
                snapshotObserver.f66444a.c(e11, snapshotObserver.f66450g, this.f66591d0);
            } else {
                if (this.f66581T == a.IsNotPlaced) {
                    z10 = false;
                }
                if (z10) {
                    N nL1 = j11.a().l1();
                    kotlin.jvm.internal.l.d(nL1);
                    nL1.X0(j.d(j10, nL1.f65023e));
                    u0();
                } else {
                    j11.h(false);
                    this.f66582U.f66669g = false;
                    A0 snapshotObserver2 = q0VarA.getSnapshotObserver();
                    snapshotObserver2.f66444a.c(e11, snapshotObserver2.f66450g, this.f66591d0);
                }
            }
            this.f66579M = lVar;
            this.f66580Q = eVar;
            j11.f66532d = E.d.Idle;
            Unit unit = Unit.f62964a;
        } catch (Throwable th2) {
            e10.j0(th2);
            throw null;
        }
    }

    @Override // p252m1.InterfaceC5472u
    public final int x(int i10) {
        p0();
        N nL1 = this.f66593f.a().l1();
        kotlin.jvm.internal.l.d(nL1);
        return nL1.x(i10);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // p252m1.Z
    public final y0 z(long j10) {
        E.f fVar;
        J j11 = this.f66593f;
        E eH = j11.f66529a.H();
        if ((eH != null ? eH.f66496j0.f66532d : null) == E.d.LookaheadMeasuring) {
            j11.f66530b = false;
        } else {
            E eH2 = j11.f66529a.H();
            if ((eH2 != null ? eH2.f66496j0.f66532d : null) == E.d.LookaheadLayingOut) {
                j11.f66530b = false;
            }
        }
        E e10 = j11.f66529a;
        E eH3 = e10.H();
        if (eH3 != null) {
            if (this.f66597k != E.f.NotUsed && !e10.f66493h0) {
                p234l1.a.b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            J j12 = eH3.f66496j0;
            int i10 = b.f66600a[j12.f66532d.ordinal()];
            if (i10 == 1 || i10 == 2) {
                fVar = E.f.InMeasureBlock;
            } else {
                if (i10 != 3 && i10 != 4) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + j12.f66532d);
                }
                fVar = E.f.InLayoutBlock;
            }
            this.f66597k = fVar;
        } else {
            this.f66597k = E.f.NotUsed;
        }
        E e11 = j11.f66529a;
        if (e11.f66489f0 == E.f.NotUsed) {
            e11.o();
        }
        A0(j10);
        return this;
    }
}
