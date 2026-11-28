package Ta;

import I.C1231c;
import I.C1251m;
import I.C1255o;
import I.InterfaceC1249l;
import I.R0;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: renamed from: Ta.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2377b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f21258a = 0;

    /* JADX INFO: renamed from: Ta.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC2377b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f21259b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C1231c<Float, C1255o> f21260c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<Float> f21261d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<Float> f21262e;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 0 == true ? 1 : 0, 15);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f21259b, aVar.f21259b) == 0 && kotlin.jvm.internal.l.c(this.f21260c, aVar.f21260c) && kotlin.jvm.internal.l.c(this.f21261d, aVar.f21261d) && kotlin.jvm.internal.l.c(this.f21262e, aVar.f21262e);
        }

        public final int hashCode() {
            int iHashCode = Float.hashCode(this.f21259b) * 31;
            C1231c<Float, C1255o> c1231c = this.f21260c;
            return this.f21262e.hashCode() + F9.i.d((iHashCode + (c1231c == null ? 0 : c1231c.hashCode())) * 31, 31, this.f21261d);
        }

        public final String toString() {
            return "Derived(defaultValue=" + this.f21259b + ", timeline=" + this.f21260c + ", xValues=" + this.f21261d + ", yValues=" + this.f21262e + ")";
        }

        public a(float f10, C1231c<Float, C1255o> c1231c, List<Float> xValues, List<Float> yValues) {
            kotlin.jvm.internal.l.g(xValues, "xValues");
            kotlin.jvm.internal.l.g(yValues, "yValues");
            this.f21259b = f10;
            this.f21260c = c1231c;
            this.f21261d = xValues;
            this.f21262e = yValues;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(C1231c c1231c, List list, int i10) {
            c1231c = (i10 & 2) != 0 ? null : c1231c;
            p042bi.x xVar = p042bi.x.f36258a;
            this(0.0f, c1231c, xVar, (i10 & 8) != 0 ? xVar : list);
        }
    }

    /* JADX INFO: renamed from: Ta.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC2377b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f21264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C1231c<Float, C1255o> f21265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Float f21266d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final InterfaceC1249l<Float> f21267e;

        public c() {
            this(null, null, null, 127);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Float.compare(this.f21264b, cVar.f21264b) == 0 && kotlin.jvm.internal.l.c(this.f21265c, cVar.f21265c) && kotlin.jvm.internal.l.c(this.f21266d, cVar.f21266d) && kotlin.jvm.internal.l.c(this.f21267e, cVar.f21267e);
        }

        public final int hashCode() {
            int iHashCode = Float.hashCode(this.f21264b) * 961;
            C1231c<Float, C1255o> c1231c = this.f21265c;
            int iHashCode2 = (iHashCode + (c1231c == null ? 0 : c1231c.hashCode())) * 961;
            Float f10 = this.f21266d;
            int iHashCode3 = (iHashCode2 + (f10 == null ? 0 : f10.hashCode())) * 961;
            InterfaceC1249l<Float> interfaceC1249l = this.f21267e;
            return iHashCode3 + (interfaceC1249l != null ? interfaceC1249l.hashCode() : 0);
        }

        public final String toString() {
            return "Separate(defaultValue=" + this.f21264b + ", animX=null, animY=" + this.f21265c + ", targetValueX=null, targetValueY=" + this.f21266d + ", animSpecX=null, animSpecY=" + this.f21267e + ")";
        }

        public c(C1231c c1231c, Float f10, I.Z z10, int i10) {
            c1231c = (i10 & 4) != 0 ? null : c1231c;
            f10 = (i10 & 16) != 0 ? null : f10;
            z10 = (i10 & 64) != 0 ? null : z10;
            this.f21264b = 0.0f;
            this.f21265c = c1231c;
            this.f21266d = f10;
            this.f21267e = z10;
        }
    }

    /* JADX INFO: renamed from: Ta.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC2377b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f21268b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C1231c<Float, C1255o> f21269c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f21270d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final I.A f21271e;

        public d(float f10, C1231c c1231c, float f11, I.A a10) {
            this.f21268b = f10;
            this.f21269c = c1231c;
            this.f21270d = f11;
            this.f21271e = a10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Float.compare(this.f21268b, dVar.f21268b) == 0 && kotlin.jvm.internal.l.c(this.f21269c, dVar.f21269c) && Float.compare(this.f21270d, dVar.f21270d) == 0 && kotlin.jvm.internal.l.c(this.f21271e, dVar.f21271e);
        }

        public final int hashCode() {
            return this.f21271e.hashCode() + F9.g.b(this.f21270d, (this.f21269c.hashCode() + (Float.hashCode(this.f21268b) * 31)) * 31, 31);
        }

        public final String toString() {
            return "Uniform(defaultValue=" + this.f21268b + ", anim=" + this.f21269c + ", targetValue=" + this.f21270d + ", animSpec=" + this.f21271e + ")";
        }
    }

    public final Pair<InterfaceC1249l<Float>, InterfaceC1249l<Float>> a() {
        if (this instanceof C0220b) {
            return new Pair<>(C1251m.f(0, 0, null, 6), C1251m.f(0, 0, null, 6));
        }
        if (this instanceof c) {
            R0 r0F = C1251m.f(0, 0, null, 6);
            Object objF = ((c) this).f21267e;
            if (objF == null) {
                objF = C1251m.f(0, 0, null, 6);
            }
            return new Pair<>(r0F, objF);
        }
        if (this instanceof d) {
            I.A a10 = ((d) this).f21271e;
            return new Pair<>(a10, a10);
        }
        if (this instanceof a) {
            return new Pair<>(C1251m.f(0, 0, null, 6), C1251m.f(0, 0, null, 6));
        }
        throw new p020ai.n();
    }

    public final Pair<Float, Float> b() {
        if (this instanceof C0220b) {
            float f10 = ((C0220b) this).f21263b;
            return new Pair<>(Float.valueOf(f10), Float.valueOf(f10));
        }
        if (this instanceof c) {
            c cVar = (c) this;
            float fFloatValue = cVar.f21264b;
            Float fValueOf = Float.valueOf(fFloatValue);
            C1231c<Float, C1255o> c1231c = cVar.f21265c;
            if (c1231c != null) {
                fFloatValue = c1231c.d().floatValue();
            }
            return new Pair<>(fValueOf, Float.valueOf(fFloatValue));
        }
        if (this instanceof d) {
            C1231c<Float, C1255o> c1231c2 = ((d) this).f21269c;
            return new Pair<>(c1231c2.d(), c1231c2.d());
        }
        if (!(this instanceof a)) {
            throw new p020ai.n();
        }
        a aVar = (a) this;
        C1231c<Float, C1255o> c1231c3 = aVar.f21260c;
        float fFloatValue2 = c1231c3 != null ? c1231c3.d().floatValue() : 0.0f;
        List<Float> list = aVar.f21261d;
        float f11 = aVar.f21259b;
        return new Pair<>(Float.valueOf(L0.a.m(fFloatValue2, list, f11)), Float.valueOf(L0.a.m(fFloatValue2, aVar.f21262e, f11)));
    }

    public final Pair<Float, Float> c() {
        if (this instanceof C0220b) {
            float f10 = ((C0220b) this).f21263b;
            return new Pair<>(Float.valueOf(f10), Float.valueOf(f10));
        }
        if (this instanceof c) {
            c cVar = (c) this;
            float fFloatValue = cVar.f21264b;
            Float fValueOf = Float.valueOf(fFloatValue);
            Float f11 = cVar.f21266d;
            if (f11 != null) {
                fFloatValue = f11.floatValue();
            }
            return new Pair<>(fValueOf, Float.valueOf(fFloatValue));
        }
        if (this instanceof d) {
            float f12 = ((d) this).f21270d;
            return new Pair<>(Float.valueOf(f12), Float.valueOf(f12));
        }
        if (!(this instanceof a)) {
            throw new p020ai.n();
        }
        a aVar = (a) this;
        return new Pair<>(p042bi.v.l0(aVar.f21261d), p042bi.v.l0(aVar.f21262e));
    }

    /* JADX INFO: renamed from: Ta.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0220b extends AbstractC2377b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f21263b;

        public C0220b(float f10) {
            this.f21263b = f10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0220b) && Float.compare(this.f21263b, ((C0220b) obj).f21263b) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f21263b);
        }

        public final String toString() {
            return "None(defaultValue=" + this.f21263b + ")";
        }

        public C0220b() {
            this(0.0f);
        }
    }
}
