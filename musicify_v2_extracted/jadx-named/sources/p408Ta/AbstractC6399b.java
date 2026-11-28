package p408Ta;

import ai.C8537n;
import bi.C10083v;
import bi.C10085x;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1363i;
import p170I.C2075R0;
import p170I.C2090Z;
import p170I.C2098c;
import p170I.C2128m;
import p170I.C2134o;
import p170I.InterfaceC2041A;
import p170I.InterfaceC2125l;
import p234L0.C3408a;

/* JADX INFO: renamed from: Ta.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6399b {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f21523a = 0;

    /* JADX INFO: renamed from: Ta.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC6399b {

        /* JADX INFO: renamed from: b */
        public final float f21524b;

        /* JADX INFO: renamed from: c */
        public final C2098c<Float, C2134o> f21525c;

        /* JADX INFO: renamed from: d */
        public final List<Float> f21526d;

        /* JADX INFO: renamed from: e */
        public final List<Float> f21527e;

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
            return Float.compare(this.f21524b, aVar.f21524b) == 0 && C19981l.m26521c(this.f21525c, aVar.f21525c) && C19981l.m26521c(this.f21526d, aVar.f21526d) && C19981l.m26521c(this.f21527e, aVar.f21527e);
        }

        public final int hashCode() {
            int iHashCode = Float.hashCode(this.f21524b) * 31;
            C2098c<Float, C2134o> c2098c = this.f21525c;
            return this.f21527e.hashCode() + C1363i.m2293d((iHashCode + (c2098c == null ? 0 : c2098c.hashCode())) * 31, 31, this.f21526d);
        }

        public final String toString() {
            return "Derived(defaultValue=" + this.f21524b + ", timeline=" + this.f21525c + ", xValues=" + this.f21526d + ", yValues=" + this.f21527e + ")";
        }

        public a(float f10, C2098c<Float, C2134o> c2098c, List<Float> xValues, List<Float> yValues) {
            C19981l.m26525g(xValues, "xValues");
            C19981l.m26525g(yValues, "yValues");
            this.f21524b = f10;
            this.f21525c = c2098c;
            this.f21526d = xValues;
            this.f21527e = yValues;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ a(C2098c c2098c, List list, int i10) {
            c2098c = (i10 & 2) != 0 ? null : c2098c;
            C10085x c10085x = C10085x.f36819a;
            this(0.0f, c2098c, c10085x, (i10 & 8) != 0 ? c10085x : list);
        }
    }

    /* JADX INFO: renamed from: Ta.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC6399b {

        /* JADX INFO: renamed from: b */
        public final float f21529b;

        /* JADX INFO: renamed from: c */
        public final C2098c<Float, C2134o> f21530c;

        /* JADX INFO: renamed from: d */
        public final Float f21531d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC2125l<Float> f21532e;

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
            return Float.compare(this.f21529b, cVar.f21529b) == 0 && C19981l.m26521c(this.f21530c, cVar.f21530c) && C19981l.m26521c(this.f21531d, cVar.f21531d) && C19981l.m26521c(this.f21532e, cVar.f21532e);
        }

        public final int hashCode() {
            int iHashCode = Float.hashCode(this.f21529b) * 961;
            C2098c<Float, C2134o> c2098c = this.f21530c;
            int iHashCode2 = (iHashCode + (c2098c == null ? 0 : c2098c.hashCode())) * 961;
            Float f10 = this.f21531d;
            int iHashCode3 = (iHashCode2 + (f10 == null ? 0 : f10.hashCode())) * 961;
            InterfaceC2125l<Float> interfaceC2125l = this.f21532e;
            return iHashCode3 + (interfaceC2125l != null ? interfaceC2125l.hashCode() : 0);
        }

        public final String toString() {
            return "Separate(defaultValue=" + this.f21529b + ", animX=null, animY=" + this.f21530c + ", targetValueX=null, targetValueY=" + this.f21531d + ", animSpecX=null, animSpecY=" + this.f21532e + ")";
        }

        public c(C2098c c2098c, Float f10, C2090Z c2090z, int i10) {
            c2098c = (i10 & 4) != 0 ? null : c2098c;
            f10 = (i10 & 16) != 0 ? null : f10;
            c2090z = (i10 & 64) != 0 ? null : c2090z;
            this.f21529b = 0.0f;
            this.f21530c = c2098c;
            this.f21531d = f10;
            this.f21532e = c2090z;
        }
    }

    /* JADX INFO: renamed from: Ta.b$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC6399b {

        /* JADX INFO: renamed from: b */
        public final float f21533b;

        /* JADX INFO: renamed from: c */
        public final C2098c<Float, C2134o> f21534c;

        /* JADX INFO: renamed from: d */
        public final float f21535d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC2041A f21536e;

        public d(float f10, C2098c c2098c, float f11, InterfaceC2041A interfaceC2041A) {
            this.f21533b = f10;
            this.f21534c = c2098c;
            this.f21535d = f11;
            this.f21536e = interfaceC2041A;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Float.compare(this.f21533b, dVar.f21533b) == 0 && C19981l.m26521c(this.f21534c, dVar.f21534c) && Float.compare(this.f21535d, dVar.f21535d) == 0 && C19981l.m26521c(this.f21536e, dVar.f21536e);
        }

        public final int hashCode() {
            return this.f21536e.hashCode() + C1361g.m2290b(this.f21535d, (this.f21534c.hashCode() + (Float.hashCode(this.f21533b) * 31)) * 31, 31);
        }

        public final String toString() {
            return "Uniform(defaultValue=" + this.f21533b + ", anim=" + this.f21534c + ", targetValue=" + this.f21535d + ", animSpec=" + this.f21536e + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    public final Pair<InterfaceC2125l<Float>, InterfaceC2125l<Float>> m8660a() {
        if (this instanceof b) {
            return new Pair<>(C2128m.m3509f(0, 0, null, 6), C2128m.m3509f(0, 0, null, 6));
        }
        if (this instanceof c) {
            C2075R0 c2075r0M3509f = C2128m.m3509f(0, 0, null, 6);
            Object objM3509f = ((c) this).f21532e;
            if (objM3509f == null) {
                objM3509f = C2128m.m3509f(0, 0, null, 6);
            }
            return new Pair<>(c2075r0M3509f, objM3509f);
        }
        if (this instanceof d) {
            InterfaceC2041A interfaceC2041A = ((d) this).f21536e;
            return new Pair<>(interfaceC2041A, interfaceC2041A);
        }
        if (this instanceof a) {
            return new Pair<>(C2128m.m3509f(0, 0, null, 6), C2128m.m3509f(0, 0, null, 6));
        }
        throw new C8537n();
    }

    /* JADX INFO: renamed from: b */
    public final Pair<Float, Float> m8661b() {
        if (this instanceof b) {
            float f10 = ((b) this).f21528b;
            return new Pair<>(Float.valueOf(f10), Float.valueOf(f10));
        }
        if (this instanceof c) {
            c cVar = (c) this;
            float fFloatValue = cVar.f21529b;
            Float fValueOf = Float.valueOf(fFloatValue);
            C2098c<Float, C2134o> c2098c = cVar.f21530c;
            if (c2098c != null) {
                fFloatValue = c2098c.m3481d().floatValue();
            }
            return new Pair<>(fValueOf, Float.valueOf(fFloatValue));
        }
        if (this instanceof d) {
            C2098c<Float, C2134o> c2098c2 = ((d) this).f21534c;
            return new Pair<>(c2098c2.m3481d(), c2098c2.m3481d());
        }
        if (!(this instanceof a)) {
            throw new C8537n();
        }
        a aVar = (a) this;
        C2098c<Float, C2134o> c2098c3 = aVar.f21525c;
        float fFloatValue2 = c2098c3 != null ? c2098c3.m3481d().floatValue() : 0.0f;
        List<Float> list = aVar.f21526d;
        float f11 = aVar.f21524b;
        return new Pair<>(Float.valueOf(C3408a.m5308m(fFloatValue2, list, f11)), Float.valueOf(C3408a.m5308m(fFloatValue2, aVar.f21527e, f11)));
    }

    /* JADX INFO: renamed from: c */
    public final Pair<Float, Float> m8662c() {
        if (this instanceof b) {
            float f10 = ((b) this).f21528b;
            return new Pair<>(Float.valueOf(f10), Float.valueOf(f10));
        }
        if (this instanceof c) {
            c cVar = (c) this;
            float fFloatValue = cVar.f21529b;
            Float fValueOf = Float.valueOf(fFloatValue);
            Float f11 = cVar.f21531d;
            if (f11 != null) {
                fFloatValue = f11.floatValue();
            }
            return new Pair<>(fValueOf, Float.valueOf(fFloatValue));
        }
        if (this instanceof d) {
            float f12 = ((d) this).f21535d;
            return new Pair<>(Float.valueOf(f12), Float.valueOf(f12));
        }
        if (!(this instanceof a)) {
            throw new C8537n();
        }
        a aVar = (a) this;
        return new Pair<>(C10083v.m14456l0(aVar.f21526d), C10083v.m14456l0(aVar.f21527e));
    }

    /* JADX INFO: renamed from: Ta.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC6399b {

        /* JADX INFO: renamed from: b */
        public final float f21528b;

        public b(float f10) {
            this.f21528b = f10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Float.compare(this.f21528b, ((b) obj).f21528b) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f21528b);
        }

        public final String toString() {
            return "None(defaultValue=" + this.f21528b + ")";
        }

        public b() {
            this(0.0f);
        }
    }
}
