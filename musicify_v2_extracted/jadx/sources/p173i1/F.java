package p173i1;

import I.Q0;
import Ki.n;
import S1.r;
import android.view.MotionEvent;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Collection;
import kotlin.Unit;
import p252m1.A;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f59424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n f59425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f59426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f59427d = new b();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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
    public static final class b extends Q0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f59428b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C5058o f59429c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends kotlin.jvm.internal.n implements l<MotionEvent, Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ F f59432b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(F f10) {
                super(1);
                this.f59432b = f10;
            }

            @Override // p308oi.l
            public final Unit invoke(MotionEvent motionEvent) {
                MotionEvent motionEvent2 = motionEvent;
                int actionMasked = motionEvent2.getActionMasked();
                F f10 = this.f59432b;
                if (actionMasked == 0) {
                    r rVar = f10.f59424a;
                    if (rVar == null) {
                        kotlin.jvm.internal.l.m("onTouchEvent");
                        throw null;
                    }
                    b.this.f59428b = ((Boolean) rVar.invoke(motionEvent2)).booleanValue() ? a.Dispatching : a.NotDispatching;
                } else {
                    r rVar2 = f10.f59424a;
                    if (rVar2 == null) {
                        kotlin.jvm.internal.l.m("onTouchEvent");
                        throw null;
                    }
                    rVar2.invoke(motionEvent2);
                }
                return Unit.f62964a;
            }
        }

        /* JADX INFO: renamed from: i1.F$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0703b extends kotlin.jvm.internal.n implements l<MotionEvent, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ F f59433a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0703b(F f10) {
                super(1);
                this.f59433a = f10;
            }

            @Override // p308oi.l
            public final Unit invoke(MotionEvent motionEvent) {
                MotionEvent motionEvent2 = motionEvent;
                r rVar = this.f59433a.f59424a;
                if (rVar != null) {
                    rVar.invoke(motionEvent2);
                    return Unit.f62964a;
                }
                kotlin.jvm.internal.l.m("onTouchEvent");
                throw null;
            }
        }

        public b() {
            super(4);
            this.f59428b = a.Unknown;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
        public final void C(C5058o c5058o, boolean z10) {
            ?? r10 = c5058o.f59518a;
            Collection collection = (Collection) r10;
            int size = collection.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((x) r10.get(i10)).b()) {
                    F(c5058o);
                    return;
                }
            }
            A a10 = (A) this.f6668a;
            if (a10 == null) {
                throw new IllegalStateException("layoutCoordinates not set");
            }
            long jI = a10.I(0L);
            F f10 = F.this;
            G.b.n(c5058o, jI, new a(f10), false);
            if (this.f59428b == a.Dispatching) {
                if (z10) {
                    int size2 = collection.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        ((x) r10.get(i11)).a();
                    }
                }
                C5053j c5053j = c5058o.f59519b;
                if (c5053j != null) {
                    c5053j.f59499c = !f10.f59426c;
                }
            }
        }

        public final void F(C5058o c5058o) {
            if (this.f59428b == a.Dispatching) {
                A a10 = (A) this.f6668a;
                if (a10 == null) {
                    throw new IllegalStateException("layoutCoordinates not set");
                }
                G.b.n(c5058o, a10.I(0L), new C0703b(F.this), true);
            }
            this.f59428b = a.NotDispatching;
        }
    }

    @Override // p173i1.C
    public final b p1() {
        return this.f59427d;
    }
}
