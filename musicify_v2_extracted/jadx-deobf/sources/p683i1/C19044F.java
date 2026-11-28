package p683i1;

import android.view.MotionEvent;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p129G.C1477b;
import p170I.AbstractC2074Q0;
import p231Ki.C3369n;
import p379S1.C5715r;
import p679hi.InterfaceC18961a;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: i1.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19044F implements InterfaceC19041C {

    /* JADX INFO: renamed from: a */
    public C5715r f60986a;

    /* JADX INFO: renamed from: b */
    public C3369n f60987b;

    /* JADX INFO: renamed from: c */
    public boolean f60988c;

    /* JADX INFO: renamed from: d */
    public final b f60989d = new b();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: i1.F$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a Dispatching;
        public static final a NotDispatching;
        public static final a Unknown;

        static {
            a aVar = new a("Unknown", 0);
            Unknown = aVar;
            a aVar2 = new a("Dispatching", 1);
            Dispatching = aVar2;
            a aVar3 = new a("NotDispatching", 2);
            NotDispatching = aVar3;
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

    /* JADX INFO: renamed from: i1.F$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC2074Q0 {

        /* JADX INFO: renamed from: b */
        public a f60990b;

        /* JADX INFO: renamed from: c */
        public C19072o f60991c;

        /* JADX INFO: renamed from: i1.F$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC19983n implements InterfaceC21233l<MotionEvent, Unit> {

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C19044F f60994b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C19044F c19044f) {
                super(1);
                this.f60994b = c19044f;
            }

            @Override // p803oi.InterfaceC21233l
            public final Unit invoke(MotionEvent motionEvent) {
                MotionEvent motionEvent2 = motionEvent;
                int actionMasked = motionEvent2.getActionMasked();
                C19044F c19044f = this.f60994b;
                if (actionMasked == 0) {
                    C5715r c5715r = c19044f.f60986a;
                    if (c5715r == null) {
                        C19981l.m26531m("onTouchEvent");
                        throw null;
                    }
                    b.this.f60990b = ((Boolean) c5715r.invoke(motionEvent2)).booleanValue() ? a.Dispatching : a.NotDispatching;
                } else {
                    C5715r c5715r2 = c19044f.f60986a;
                    if (c5715r2 == null) {
                        C19981l.m26531m("onTouchEvent");
                        throw null;
                    }
                    c5715r2.invoke(motionEvent2);
                }
                return Unit.f64582a;
            }
        }

        /* JADX INFO: renamed from: i1.F$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26223b extends AbstractC19983n implements InterfaceC21233l<MotionEvent, Unit> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ C19044F f60995a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C26223b(C19044F c19044f) {
                super(1);
                this.f60995a = c19044f;
            }

            @Override // p803oi.InterfaceC21233l
            public final Unit invoke(MotionEvent motionEvent) {
                MotionEvent motionEvent2 = motionEvent;
                C5715r c5715r = this.f60995a.f60986a;
                if (c5715r != null) {
                    c5715r.invoke(motionEvent2);
                    return Unit.f64582a;
                }
                C19981l.m26531m("onTouchEvent");
                throw null;
            }
        }

        public b() {
            super(4);
            this.f60990b = a.Unknown;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
        /* JADX INFO: renamed from: C */
        public final void m25259C(C19072o c19072o, boolean z10) {
            ?? r10 = c19072o.f61080a;
            Collection collection = (Collection) r10;
            int size = collection.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((C19081x) r10.get(i10)).m25298b()) {
                    m25260F(c19072o);
                    return;
                }
            }
            InterfaceC20458A interfaceC20458A = (InterfaceC20458A) this.f6733a;
            if (interfaceC20458A == null) {
                throw new IllegalStateException("layoutCoordinates not set");
            }
            long jMo26995I = interfaceC20458A.mo26995I(0L);
            C19044F c19044f = C19044F.this;
            C1477b.m2540n(c19072o, jMo26995I, new a(c19044f), false);
            if (this.f60990b == a.Dispatching) {
                if (z10) {
                    int size2 = collection.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        ((C19081x) r10.get(i11)).m25297a();
                    }
                }
                C19067j c19067j = c19072o.f61081b;
                if (c19067j != null) {
                    c19067j.f61061c = !c19044f.f60988c;
                }
            }
        }

        /* JADX INFO: renamed from: F */
        public final void m25260F(C19072o c19072o) {
            if (this.f60990b == a.Dispatching) {
                InterfaceC20458A interfaceC20458A = (InterfaceC20458A) this.f6733a;
                if (interfaceC20458A == null) {
                    throw new IllegalStateException("layoutCoordinates not set");
                }
                C1477b.m2540n(c19072o, interfaceC20458A.mo26995I(0L), new C26223b(C19044F.this), true);
            }
            this.f60990b = a.NotDispatching;
        }
    }

    @Override // p683i1.InterfaceC19041C
    /* JADX INFO: renamed from: p1 */
    public final b mo25257p1() {
        return this.f60989d;
    }
}
