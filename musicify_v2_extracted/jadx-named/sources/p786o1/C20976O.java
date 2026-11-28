package p786o1;

import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.C17167h0;
import com.google.android.gms.internal.measurement.C17183j2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4296j;
import p438V0.InterfaceC6967M;
import p498Y0.C7880e;
import p679hi.InterfaceC18961a;
import p741l1.C20115a;
import p757m1.AbstractC20507a;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: o1.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20976O extends AbstractC20556y0 implements InterfaceC20506Z, InterfaceC20990b, InterfaceC20987Z {

    /* JADX INFO: renamed from: H */
    public C4287a f68249H;

    /* JADX INFO: renamed from: M */
    public InterfaceC21233l<? super InterfaceC6967M, Unit> f68251M;

    /* JADX INFO: renamed from: Q */
    public C7880e f68252Q;

    /* JADX INFO: renamed from: X */
    public boolean f68257X;

    /* JADX INFO: renamed from: a0 */
    public Object f68260a0;

    /* JADX INFO: renamed from: e0 */
    public boolean f68264e0;

    /* JADX INFO: renamed from: f */
    public final C20966J f68265f;

    /* JADX INFO: renamed from: g */
    public boolean f68266g;

    /* JADX INFO: renamed from: l */
    public boolean f68270l;

    /* JADX INFO: renamed from: x */
    public boolean f68271x;

    /* JADX INFO: renamed from: y */
    public boolean f68272y;

    /* JADX INFO: renamed from: h */
    public int f68267h = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: j */
    public int f68268j = Log.LOG_LEVEL_OFF;

    /* JADX INFO: renamed from: k */
    public C20956E.f f68269k = C20956E.f.NotUsed;

    /* JADX INFO: renamed from: L */
    public long f68250L = 0;

    /* JADX INFO: renamed from: T */
    public a f68253T = a.IsNotPlaced;

    /* JADX INFO: renamed from: U */
    public final C20968K f68254U = new C20968K(this);

    /* JADX INFO: renamed from: V */
    public final C0212c<C20976O> f68255V = new C0212c<>(0, new C20976O[16]);

    /* JADX INFO: renamed from: W */
    public boolean f68256W = true;

    /* JADX INFO: renamed from: Y */
    public final c f68258Y = new c();

    /* JADX INFO: renamed from: Z */
    public boolean f68259Z = true;

    /* JADX INFO: renamed from: b0 */
    public long f68261b0 = C4288b.m6460b(0, 0, 15);

    /* JADX INFO: renamed from: c0 */
    public final e f68262c0 = new e();

    /* JADX INFO: renamed from: d0 */
    public final d f68263d0 = new d();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: o1.O$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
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
            $ENTRIES = C17167h0.m21477e(aVarArr);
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

    /* JADX INFO: renamed from: o1.O$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f68273a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f68274b;

        static {
            int[] iArr = new int[C20956E.d.values().length];
            try {
                iArr[C20956E.d.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C20956E.d.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C20956E.d.LayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C20956E.d.LookaheadLayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f68273a = iArr;
            int[] iArr2 = new int[C20956E.f.values().length];
            try {
                iArr2[C20956E.f.InMeasureBlock.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[C20956E.f.InLayoutBlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f68274b = iArr2;
        }
    }

    /* JADX INFO: renamed from: o1.O$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21222a<Unit> {
        public c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C20976O c20976o = C20976O.this;
            C20966J c20966j = c20976o.f68265f;
            c20966j.f68206h = 0;
            C0212c<C20956E> c0212cM27566K = c20966j.f68199a.m27566K();
            C20956E[] c20956eArr = c0212cM27566K.f732a;
            int i10 = c0212cM27566K.f734c;
            for (int i11 = 0; i11 < i10; i11++) {
                C20976O c20976o2 = c20956eArr[i11].f68165j0.f68215q;
                C19981l.m26522d(c20976o2);
                c20976o2.f68267h = c20976o2.f68268j;
                c20976o2.f68268j = Log.LOG_LEVEL_OFF;
                if (c20976o2.f68269k == C20956E.f.InLayoutBlock) {
                    c20976o2.f68269k = C20956E.f.NotUsed;
                }
            }
            c20976o.mo27663n(C20978P.f68279a);
            C21030v.a aVar = c20976o.mo27666s().f68484A0;
            C20966J c20966j2 = c20976o.f68265f;
            if (aVar != null) {
                boolean z10 = aVar.f68225l;
                List<C20956E> listM27556A = c20966j2.f68199a.m27556A();
                int size = listM27556A.size();
                for (int i12 = 0; i12 < size; i12++) {
                    AbstractC20974N abstractC20974NMo27547l1 = ((C20956E) ((C0212c.a) listM27556A).get(i12)).f68163i0.f68352d.mo27547l1();
                    if (abstractC20974NMo27547l1 != null) {
                        abstractC20974NMo27547l1.f68225l = z10;
                    }
                }
            }
            C21030v.a aVar2 = c20976o.mo27666s().f68484A0;
            C19981l.m26522d(aVar2);
            aVar2.mo27646w0().mo8766n();
            if (c20976o.mo27666s().f68484A0 != null) {
                List<C20956E> listM27556A2 = c20966j2.f68199a.m27556A();
                int size2 = listM27556A2.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    AbstractC20974N abstractC20974NMo27547l2 = ((C20956E) ((C0212c.a) listM27556A2).get(i13)).f68163i0.f68352d.mo27547l1();
                    if (abstractC20974NMo27547l2 != null) {
                        abstractC20974NMo27547l2.f68225l = false;
                    }
                }
            }
            C0212c<C20956E> c0212cM27566K2 = c20966j2.f68199a.m27566K();
            C20956E[] c20956eArr2 = c0212cM27566K2.f732a;
            int i14 = c0212cM27566K2.f734c;
            for (int i15 = 0; i15 < i14; i15++) {
                C20976O c20976o3 = c20956eArr2[i15].f68165j0.f68215q;
                C19981l.m26522d(c20976o3);
                int i16 = c20976o3.f68267h;
                int i17 = c20976o3.f68268j;
                if (i16 != i17 && i17 == Integer.MAX_VALUE) {
                    c20976o3.m27658e0(true);
                }
            }
            c20976o.mo27663n(C20979Q.f68280a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: o1.O$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC19983n implements InterfaceC21222a<Unit> {
        public d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            AbstractC20974N abstractC20974NMo27547l1;
            C20976O c20976o = C20976O.this;
            boolean zM21554e = C17183j2.m21554e(c20976o.f68265f.f68199a);
            C20966J c20966j = c20976o.f68265f;
            AbstractC20556y0.a placementScope = null;
            if (zM21554e || c20966j.f68201c) {
                AbstractC20995d0 abstractC20995d0 = c20966j.m27620a().f68386V;
                if (abstractC20995d0 != null) {
                    placementScope = abstractC20995d0.f68226x;
                }
            } else {
                AbstractC20995d0 abstractC20995d1 = c20966j.m27620a().f68386V;
                if (abstractC20995d1 != null && (abstractC20974NMo27547l1 = abstractC20995d1.mo27547l1()) != null) {
                    placementScope = abstractC20974NMo27547l1.f68226x;
                }
            }
            if (placementScope == null) {
                placementScope = C20964I.m27619a(c20966j.f68199a).getPlacementScope();
            }
            AbstractC20974N abstractC20974NMo27547l2 = c20966j.m27620a().mo27547l1();
            C19981l.m26522d(abstractC20974NMo27547l2);
            AbstractC20556y0.a.m27087j(placementScope, abstractC20974NMo27547l2, c20976o.f68250L);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: o1.O$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21222a<Unit> {
        public e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            C20976O c20976o = C20976O.this;
            AbstractC20974N abstractC20974NMo27547l1 = c20976o.f68265f.m27620a().mo27547l1();
            C19981l.m26522d(abstractC20974NMo27547l1);
            abstractC20974NMo27547l1.mo27057z(c20976o.f68261b0);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: o1.O$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21233l<InterfaceC20990b, Unit> {

        /* JADX INFO: renamed from: a */
        public static final f f68278a = new f(1);

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC20990b interfaceC20990b) {
            interfaceC20990b.mo27660j().f68339c = false;
            return Unit.f64582a;
        }
    }

    public C20976O(C20966J c20966j) {
        this.f68265f = c20966j;
        this.f68260a0 = c20966j.f68214p.f68299U;
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m27655A0(long j10) {
        long j11;
        C20966J c20966j = this.f68265f;
        C20956E c20956e = c20966j.f68199a;
        C20956E c20956e2 = c20966j.f68199a;
        try {
            if (c20956e.f68177t0) {
                C20115a.m26656a("measure is called on a deactivated node");
            }
            C20956E c20956eM27563H = c20956e2.m27563H();
            c20956e2.f68162h0 = c20956e2.f68162h0 || (c20956eM27563H != null && c20956eM27563H.f68162h0);
            if (!c20956e2.f68165j0.f68203e) {
                C4287a c4287a = this.f68249H;
                if (c4287a == null ? false : C4287a.m6447b(c4287a.f14574a, j10)) {
                    ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = c20956e2.f68137L;
                    if (viewTreeObserverOnGlobalLayoutListenerC8824a != null) {
                        viewTreeObserverOnGlobalLayoutListenerC8824a.m11479o(c20956e2, true);
                    }
                    c20956e2.m27588i0();
                    return false;
                }
            }
            this.f68249H = new C4287a(j10);
            m27084Z(j10);
            this.f68254U.f68342f = false;
            mo27663n(f.f68278a);
            if (this.f68272y) {
                j11 = this.f66672c;
            } else {
                long j12 = Integer.MIN_VALUE;
                j11 = (j12 & 4294967295L) | (j12 << 32);
            }
            this.f68272y = true;
            AbstractC20974N abstractC20974NMo27547l1 = c20966j.m27620a().mo27547l1();
            if (!(abstractC20974NMo27547l1 != null)) {
                C20115a.m26657b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            c20966j.m27622c(j10);
            m27083Y((((long) abstractC20974NMo27547l1.f66671b) & 4294967295L) | (((long) abstractC20974NMo27547l1.f66670a) << 32));
            return (((int) (j11 >> 32)) == abstractC20974NMo27547l1.f66670a && ((int) (j11 & 4294967295L)) == abstractC20974NMo27547l1.f66671b) ? false : true;
        } catch (Throwable th2) {
            c20956e.m27590j0(th2);
            throw null;
        }
    }

    @Override // p786o1.InterfaceC20990b
    /* JADX INFO: renamed from: O */
    public final void mo27656O() {
        C20956E.m27552e0(this.f68265f.f68199a, false, 7);
    }

    @Override // p757m1.AbstractC20556y0
    /* JADX INFO: renamed from: Q */
    public final int mo27079Q() {
        AbstractC20974N abstractC20974NMo27547l1 = this.f68265f.m27620a().mo27547l1();
        C19981l.m26522d(abstractC20974NMo27547l1);
        return abstractC20974NMo27547l1.mo27079Q();
    }

    @Override // p757m1.AbstractC20556y0
    /* JADX INFO: renamed from: T */
    public final int mo27080T() {
        AbstractC20974N abstractC20974NMo27547l1 = this.f68265f.m27620a().mo27547l1();
        C19981l.m26522d(abstractC20974NMo27547l1);
        return abstractC20974NMo27547l1.mo27080T();
    }

    @Override // p757m1.AbstractC20556y0
    /* JADX INFO: renamed from: W */
    public final void mo27082W(long j10, float f10, C7880e c7880e) {
        m27669w0(j10, c7880e, null);
    }

    @Override // p757m1.AbstractC20556y0
    /* JADX INFO: renamed from: X */
    public final void mo27070X(long j10, float f10, InterfaceC21233l<? super InterfaceC6967M, Unit> interfaceC21233l) {
        m27669w0(j10, null, interfaceC21233l);
    }

    /* JADX INFO: renamed from: c0 */
    public final boolean m27657c0() {
        C20966J c20966j = this.f68265f;
        return C17183j2.m21554e(c20966j.f68199a) || c20966j.f68201c;
    }

    @Override // p757m1.InterfaceC20516e0, p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: d */
    public final Object mo27064d() {
        return this.f68260a0;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m27658e0(boolean z10) {
        if (z10 && m27657c0()) {
            return;
        }
        if (z10 || m27657c0()) {
            this.f68253T = a.IsNotPlaced;
            C0212c<C20956E> c0212cM27566K = this.f68265f.f68199a.m27566K();
            C20956E[] c20956eArr = c0212cM27566K.f732a;
            int i10 = c0212cM27566K.f734c;
            for (int i11 = 0; i11 < i10; i11++) {
                C20976O c20976o = c20956eArr[i11].f68165j0.f68215q;
                C19981l.m26522d(c20976o);
                c20976o.m27658e0(true);
            }
        }
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: f */
    public final int mo27066f(int i10) {
        m27665p0();
        AbstractC20974N abstractC20974NMo27547l1 = this.f68265f.m27620a().mo27547l1();
        C19981l.m26522d(abstractC20974NMo27547l1);
        return abstractC20974NMo27547l1.mo27066f(i10);
    }

    @Override // p786o1.InterfaceC20990b
    /* JADX INFO: renamed from: g */
    public final InterfaceC20990b mo27659g() {
        C20966J c20966j;
        C20956E c20956eM27563H = this.f68265f.f68199a.m27563H();
        if (c20956eM27563H == null || (c20966j = c20956eM27563H.f68165j0) == null) {
            return null;
        }
        return c20966j.f68215q;
    }

    @Override // p757m1.InterfaceC20516e0
    /* JADX INFO: renamed from: h */
    public final int mo27065h(AbstractC20507a abstractC20507a) {
        C20966J c20966j = this.f68265f;
        C20956E c20956eM27563H = c20966j.f68199a.m27563H();
        C20956E.d dVar = c20956eM27563H != null ? c20956eM27563H.f68165j0.f68202d : null;
        C20956E.d dVar2 = C20956E.d.LookaheadMeasuring;
        C20968K c20968k = this.f68254U;
        if (dVar == dVar2) {
            c20968k.f68339c = true;
        } else {
            C20956E c20956eM27563H2 = c20966j.f68199a.m27563H();
            if ((c20956eM27563H2 != null ? c20956eM27563H2.f68165j0.f68202d : null) == C20956E.d.LookaheadLayingOut) {
                c20968k.f68340d = true;
            }
        }
        this.f68270l = true;
        AbstractC20974N abstractC20974NMo27547l1 = c20966j.m27620a().mo27547l1();
        C19981l.m26522d(abstractC20974NMo27547l1);
        int iMo27065h = abstractC20974NMo27547l1.mo27065h(abstractC20507a);
        this.f68270l = false;
        return iMo27065h;
    }

    @Override // p786o1.InterfaceC20990b
    /* JADX INFO: renamed from: j */
    public final AbstractC20988a mo27660j() {
        return this.f68254U;
    }

    @Override // p786o1.InterfaceC20987Z
    /* JADX INFO: renamed from: k */
    public final void mo27641k(boolean z10) {
        AbstractC20974N abstractC20974NMo27547l1;
        C20966J c20966j = this.f68265f;
        AbstractC20974N abstractC20974NMo27547l2 = c20966j.m27620a().mo27547l1();
        if (Boolean.valueOf(z10).equals(abstractC20974NMo27547l2 != null ? Boolean.valueOf(abstractC20974NMo27547l2.f68223j) : null) || (abstractC20974NMo27547l1 = c20966j.m27620a().mo27547l1()) == null) {
            return;
        }
        abstractC20974NMo27547l1.f68223j = z10;
    }

    @Override // p786o1.InterfaceC20990b
    /* JADX INFO: renamed from: l */
    public final void mo27661l() {
        this.f68257X = true;
        C20968K c20968k = this.f68254U;
        c20968k.m27703i();
        C20966J c20966j = this.f68265f;
        boolean z10 = c20966j.f68204f;
        C20956E c20956e = c20966j.f68199a;
        if (z10) {
            C0212c<C20956E> c0212cM27566K = c20956e.m27566K();
            C20956E[] c20956eArr = c0212cM27566K.f732a;
            int i10 = c0212cM27566K.f734c;
            for (int i11 = 0; i11 < i10; i11++) {
                C20956E c20956e2 = c20956eArr[i11];
                if (c20956e2.f68165j0.f68203e && c20956e2.m27561F() == C20956E.f.InMeasureBlock) {
                    C20966J c20966j2 = c20956e2.f68165j0;
                    C20976O c20976o = c20966j2.f68215q;
                    C19981l.m26522d(c20976o);
                    C20976O c20976o2 = c20966j2.f68215q;
                    C4287a c4287a = c20976o2 != null ? c20976o2.f68249H : null;
                    C19981l.m26522d(c4287a);
                    if (c20976o.m27655A0(c4287a.f14574a)) {
                        C20956E.m27552e0(c20956e, false, 7);
                    }
                }
            }
        }
        C21030v.a aVar = mo27666s().f68484A0;
        C19981l.m26522d(aVar);
        if (c20966j.f68205g || (!this.f68270l && !aVar.f68225l && c20966j.f68204f)) {
            c20966j.f68204f = false;
            C20956E.d dVar = c20966j.f68202d;
            c20966j.f68202d = C20956E.d.LookaheadLayingOut;
            c20966j.m27628i(false);
            C20949A0 snapshotObserver = C20964I.m27619a(c20956e).getSnapshotObserver();
            snapshotObserver.f68113a.m5563c(c20956e, snapshotObserver.f68120h, this.f68258Y);
            c20966j.f68202d = dVar;
            if (c20966j.f68211m && aVar.f68225l) {
                requestLayout();
            }
            c20966j.f68205g = false;
        }
        if (c20968k.f68340d) {
            c20968k.f68341e = true;
        }
        if (c20968k.f68338b && c20968k.m27700f()) {
            c20968k.m27702h();
        }
        this.f68257X = false;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m27662l0() {
        a aVar = this.f68253T;
        C20966J c20966j = this.f68265f;
        if (c20966j.f68201c) {
            this.f68253T = a.IsPlacedInApproach;
        } else {
            this.f68253T = a.IsPlacedInLookahead;
        }
        a aVar2 = a.IsPlacedInLookahead;
        C20956E c20956e = c20966j.f68199a;
        if (aVar != aVar2 && c20966j.f68203e) {
            C20956E.m27552e0(c20956e, true, 6);
        }
        C0212c<C20956E> c0212cM27566K = c20956e.m27566K();
        C20956E[] c20956eArr = c0212cM27566K.f732a;
        int i10 = c0212cM27566K.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            C20956E c20956e2 = c20956eArr[i11];
            C20976O c20976o = c20956e2.f68165j0.f68215q;
            if (c20976o == null) {
                throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
            }
            if (c20976o.f68268j != Integer.MAX_VALUE) {
                c20976o.m27662l0();
                C20956E.m27554h0(c20956e2);
            }
        }
    }

    @Override // p786o1.InterfaceC20990b
    /* JADX INFO: renamed from: n */
    public final void mo27663n(InterfaceC21233l<? super InterfaceC20990b, Unit> interfaceC21233l) {
        C0212c<C20956E> c0212cM27566K = this.f68265f.f68199a.m27566K();
        C20956E[] c20956eArr = c0212cM27566K.f732a;
        int i10 = c0212cM27566K.f734c;
        for (int i11 = 0; i11 < i10; i11++) {
            C20976O c20976o = c20956eArr[i11].f68165j0.f68215q;
            C19981l.m26522d(c20976o);
            interfaceC21233l.invoke(c20976o);
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m27664n0() {
        C20966J c20966j = this.f68265f;
        if (c20966j.f68213o > 0) {
            C0212c<C20956E> c0212cM27566K = c20966j.f68199a.m27566K();
            C20956E[] c20956eArr = c0212cM27566K.f732a;
            int i10 = c0212cM27566K.f734c;
            for (int i11 = 0; i11 < i10; i11++) {
                C20956E c20956e = c20956eArr[i11];
                C20966J c20966j2 = c20956e.f68165j0;
                if ((c20966j2.f68211m || c20966j2.f68212n) && !c20966j2.f68204f) {
                    c20956e.m27585d0(false);
                }
                C20976O c20976o = c20966j2.f68215q;
                if (c20976o != null) {
                    c20976o.m27664n0();
                }
            }
        }
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: o */
    public final int mo27067o(int i10) {
        m27665p0();
        AbstractC20974N abstractC20974NMo27547l1 = this.f68265f.m27620a().mo27547l1();
        C19981l.m26522d(abstractC20974NMo27547l1);
        return abstractC20974NMo27547l1.mo27067o(i10);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m27665p0() {
        C20956E.f fVar;
        C20966J c20966j = this.f68265f;
        C20956E.m27552e0(c20966j.f68199a, false, 7);
        C20956E c20956e = c20966j.f68199a;
        C20956E c20956eM27563H = c20956e.m27563H();
        if (c20956eM27563H == null || c20956e.f68158f0 != C20956E.f.NotUsed) {
            return;
        }
        int i10 = b.f68273a[c20956eM27563H.f68165j0.f68202d.ordinal()];
        if (i10 != 2) {
            fVar = i10 != 3 ? c20956eM27563H.f68158f0 : C20956E.f.InLayoutBlock;
        } else {
            fVar = C20956E.f.InMeasureBlock;
        }
        c20956e.f68158f0 = fVar;
    }

    @Override // p786o1.InterfaceC20990b
    public final void requestLayout() {
        C20956E c20956e = this.f68265f.f68199a;
        C20956E.c cVar = C20956E.f68132u0;
        c20956e.m27585d0(false);
    }

    @Override // p786o1.InterfaceC20990b
    /* JADX INFO: renamed from: s */
    public final C21030v mo27666s() {
        return this.f68265f.f68199a.f68163i0.f68351c;
    }

    /* JADX INFO: renamed from: u0 */
    public final void m27667u0() {
        C20966J c20966j;
        C20956E.d dVar;
        this.f68264e0 = true;
        C20966J c20966j2 = this.f68265f;
        C20956E c20956eM27563H = c20966j2.f68199a.m27563H();
        a aVar = this.f68253T;
        if ((aVar != a.IsPlacedInLookahead && !c20966j2.f68201c) || (aVar != a.IsPlacedInApproach && c20966j2.f68201c)) {
            m27662l0();
            if (this.f68266g && c20956eM27563H != null) {
                c20956eM27563H.m27585d0(false);
            }
        }
        if (c20956eM27563H == null) {
            this.f68268j = 0;
        } else if (!this.f68266g && ((dVar = (c20966j = c20956eM27563H.f68165j0).f68202d) == C20956E.d.LayingOut || dVar == C20956E.d.LookaheadLayingOut)) {
            if (this.f68268j != Integer.MAX_VALUE) {
                C20115a.m26657b("Place was called on a node which was placed already");
            }
            int i10 = c20966j.f68206h;
            this.f68268j = i10;
            c20966j.f68206h = i10 + 1;
        }
        mo27661l();
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: v */
    public final int mo27068v(int i10) {
        m27665p0();
        AbstractC20974N abstractC20974NMo27547l1 = this.f68265f.m27620a().mo27547l1();
        C19981l.m26522d(abstractC20974NMo27547l1);
        return abstractC20974NMo27547l1.mo27068v(i10);
    }

    @Override // p786o1.InterfaceC20990b
    /* JADX INFO: renamed from: w */
    public final int mo27668w() {
        return this.f68268j;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006e A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0007, B:5:0x000d, B:7:0x0013, B:9:0x0018, B:10:0x001a, B:12:0x001e, B:15:0x0026, B:17:0x0035, B:19:0x0039, B:22:0x003f, B:21:0x003d, B:23:0x0042, B:25:0x004c, B:30:0x0056, B:32:0x0082, B:31:0x006e), top: B:36:0x0007 }] */
    /* JADX INFO: renamed from: w0 */
    public final void m27669w0(long j10, C7880e c7880e, InterfaceC21233l interfaceC21233l) {
        C20966J c20966j = this.f68265f;
        C20956E c20956e = c20966j.f68199a;
        C20956E c20956e2 = c20966j.f68199a;
        try {
            C20956E c20956eM27563H = c20956e.m27563H();
            C20956E.d dVar = c20956eM27563H != null ? c20956eM27563H.f68165j0.f68202d : null;
            C20956E.d dVar2 = C20956E.d.LookaheadLayingOut;
            if (dVar == dVar2) {
                c20966j.f68201c = false;
            }
            if (c20956e2.f68177t0) {
                C20115a.m26656a("place is called on a deactivated node");
            }
            c20966j.f68202d = dVar2;
            boolean z10 = true;
            this.f68271x = true;
            this.f68264e0 = false;
            if (!C4296j.m6482b(j10, this.f68250L)) {
                if (c20966j.f68212n || c20966j.f68211m) {
                    c20966j.f68204f = true;
                }
                m27664n0();
            }
            InterfaceC21021q0 interfaceC21021q0M27619a = C20964I.m27619a(c20956e2);
            this.f68250L = j10;
            if (c20966j.f68204f) {
                c20966j.m27627h(false);
                this.f68254U.f68343g = false;
                C20949A0 snapshotObserver = interfaceC21021q0M27619a.getSnapshotObserver();
                snapshotObserver.f68113a.m5563c(c20956e2, snapshotObserver.f68119g, this.f68263d0);
            } else {
                if (this.f68253T == a.IsNotPlaced) {
                    z10 = false;
                }
                if (z10) {
                    AbstractC20974N abstractC20974NMo27547l1 = c20966j.m27620a().mo27547l1();
                    C19981l.m26522d(abstractC20974NMo27547l1);
                    abstractC20974NMo27547l1.m27652X0(C4296j.m6484d(j10, abstractC20974NMo27547l1.f66674e));
                    m27667u0();
                } else {
                    c20966j.m27627h(false);
                    this.f68254U.f68343g = false;
                    C20949A0 snapshotObserver2 = interfaceC21021q0M27619a.getSnapshotObserver();
                    snapshotObserver2.f68113a.m5563c(c20956e2, snapshotObserver2.f68119g, this.f68263d0);
                }
            }
            this.f68251M = interfaceC21233l;
            this.f68252Q = c7880e;
            c20966j.f68202d = C20956E.d.Idle;
            Unit unit = Unit.f64582a;
        } catch (Throwable th2) {
            c20956e.m27590j0(th2);
            throw null;
        }
    }

    @Override // p757m1.InterfaceC20547u
    /* JADX INFO: renamed from: x */
    public final int mo27069x(int i10) {
        m27665p0();
        AbstractC20974N abstractC20974NMo27547l1 = this.f68265f.m27620a().mo27547l1();
        C19981l.m26522d(abstractC20974NMo27547l1);
        return abstractC20974NMo27547l1.mo27069x(i10);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // p757m1.InterfaceC20506Z
    /* JADX INFO: renamed from: z */
    public final AbstractC20556y0 mo27057z(long j10) {
        C20956E.f fVar;
        C20966J c20966j = this.f68265f;
        C20956E c20956eM27563H = c20966j.f68199a.m27563H();
        if ((c20956eM27563H != null ? c20956eM27563H.f68165j0.f68202d : null) == C20956E.d.LookaheadMeasuring) {
            c20966j.f68200b = false;
        } else {
            C20956E c20956eM27563H2 = c20966j.f68199a.m27563H();
            if ((c20956eM27563H2 != null ? c20956eM27563H2.f68165j0.f68202d : null) == C20956E.d.LookaheadLayingOut) {
                c20966j.f68200b = false;
            }
        }
        C20956E c20956e = c20966j.f68199a;
        C20956E c20956eM27563H3 = c20956e.m27563H();
        if (c20956eM27563H3 != null) {
            if (this.f68269k != C20956E.f.NotUsed && !c20956e.f68162h0) {
                C20115a.m26657b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            C20966J c20966j2 = c20956eM27563H3.f68165j0;
            int i10 = b.f68273a[c20966j2.f68202d.ordinal()];
            if (i10 == 1 || i10 == 2) {
                fVar = C20956E.f.InMeasureBlock;
            } else {
                if (i10 != 3 && i10 != 4) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + c20966j2.f68202d);
                }
                fVar = C20956E.f.InLayoutBlock;
            }
            this.f68269k = fVar;
        } else {
            this.f68269k = C20956E.f.NotUsed;
        }
        C20956E c20956e2 = c20966j.f68199a;
        if (c20956e2.f68158f0 == C20956E.f.NotUsed) {
            c20956e2.m27598o();
        }
        m27655A0(j10);
        return this;
    }
}
