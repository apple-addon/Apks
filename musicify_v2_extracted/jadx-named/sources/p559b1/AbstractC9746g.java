package p559b1;

import p118F9.C1361g;
import p118F9.C1364j;
import p150H.C1787a;

/* JADX INFO: renamed from: b1.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9746g {

    /* JADX INFO: renamed from: a */
    public final boolean f35414a;

    /* JADX INFO: renamed from: b */
    public final boolean f35415b;

    /* JADX INFO: renamed from: b1.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35416c;

        /* JADX INFO: renamed from: d */
        public final float f35417d;

        /* JADX INFO: renamed from: e */
        public final float f35418e;

        /* JADX INFO: renamed from: f */
        public final boolean f35419f;

        /* JADX INFO: renamed from: g */
        public final boolean f35420g;

        /* JADX INFO: renamed from: h */
        public final float f35421h;

        /* JADX INFO: renamed from: i */
        public final float f35422i;

        public a(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            super(3);
            this.f35416c = f10;
            this.f35417d = f11;
            this.f35418e = f12;
            this.f35419f = z10;
            this.f35420g = z11;
            this.f35421h = f13;
            this.f35422i = f14;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f35416c, aVar.f35416c) == 0 && Float.compare(this.f35417d, aVar.f35417d) == 0 && Float.compare(this.f35418e, aVar.f35418e) == 0 && this.f35419f == aVar.f35419f && this.f35420g == aVar.f35420g && Float.compare(this.f35421h, aVar.f35421h) == 0 && Float.compare(this.f35422i, aVar.f35422i) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35422i) + C1361g.m2290b(this.f35421h, C1364j.m2296b(C1364j.m2296b(C1361g.m2290b(this.f35418e, C1361g.m2290b(this.f35417d, Float.hashCode(this.f35416c) * 31, 31), 31), 31, this.f35419f), 31, this.f35420g), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ArcTo(horizontalEllipseRadius=");
            sb2.append(this.f35416c);
            sb2.append(", verticalEllipseRadius=");
            sb2.append(this.f35417d);
            sb2.append(", theta=");
            sb2.append(this.f35418e);
            sb2.append(", isMoreThanHalf=");
            sb2.append(this.f35419f);
            sb2.append(", isPositiveArc=");
            sb2.append(this.f35420g);
            sb2.append(", arcStartX=");
            sb2.append(this.f35421h);
            sb2.append(", arcStartY=");
            return C1787a.m3019e(sb2, this.f35422i, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public static final b f35423c = new b(3);
    }

    /* JADX INFO: renamed from: b1.g$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35424c;

        /* JADX INFO: renamed from: d */
        public final float f35425d;

        /* JADX INFO: renamed from: e */
        public final float f35426e;

        /* JADX INFO: renamed from: f */
        public final float f35427f;

        /* JADX INFO: renamed from: g */
        public final float f35428g;

        /* JADX INFO: renamed from: h */
        public final float f35429h;

        public c(float f10, float f11, float f12, float f13, float f14, float f15) {
            super(2);
            this.f35424c = f10;
            this.f35425d = f11;
            this.f35426e = f12;
            this.f35427f = f13;
            this.f35428g = f14;
            this.f35429h = f15;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Float.compare(this.f35424c, cVar.f35424c) == 0 && Float.compare(this.f35425d, cVar.f35425d) == 0 && Float.compare(this.f35426e, cVar.f35426e) == 0 && Float.compare(this.f35427f, cVar.f35427f) == 0 && Float.compare(this.f35428g, cVar.f35428g) == 0 && Float.compare(this.f35429h, cVar.f35429h) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35429h) + C1361g.m2290b(this.f35428g, C1361g.m2290b(this.f35427f, C1361g.m2290b(this.f35426e, C1361g.m2290b(this.f35425d, Float.hashCode(this.f35424c) * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CurveTo(x1=");
            sb2.append(this.f35424c);
            sb2.append(", y1=");
            sb2.append(this.f35425d);
            sb2.append(", x2=");
            sb2.append(this.f35426e);
            sb2.append(", y2=");
            sb2.append(this.f35427f);
            sb2.append(", x3=");
            sb2.append(this.f35428g);
            sb2.append(", y3=");
            return C1787a.m3019e(sb2, this.f35429h, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35430c;

        public d(float f10) {
            super(3);
            this.f35430c = f10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Float.compare(this.f35430c, ((d) obj).f35430c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35430c);
        }

        public final String toString() {
            return C1787a.m3019e(new StringBuilder("HorizontalTo(x="), this.f35430c, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35431c;

        /* JADX INFO: renamed from: d */
        public final float f35432d;

        public e(float f10, float f11) {
            super(3);
            this.f35431c = f10;
            this.f35432d = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Float.compare(this.f35431c, eVar.f35431c) == 0 && Float.compare(this.f35432d, eVar.f35432d) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35432d) + (Float.hashCode(this.f35431c) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("LineTo(x=");
            sb2.append(this.f35431c);
            sb2.append(", y=");
            return C1787a.m3019e(sb2, this.f35432d, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35433c;

        /* JADX INFO: renamed from: d */
        public final float f35434d;

        public f(float f10, float f11) {
            super(3);
            this.f35433c = f10;
            this.f35434d = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Float.compare(this.f35433c, fVar.f35433c) == 0 && Float.compare(this.f35434d, fVar.f35434d) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35434d) + (Float.hashCode(this.f35433c) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MoveTo(x=");
            sb2.append(this.f35433c);
            sb2.append(", y=");
            return C1787a.m3019e(sb2, this.f35434d, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35435c;

        /* JADX INFO: renamed from: d */
        public final float f35436d;

        /* JADX INFO: renamed from: e */
        public final float f35437e;

        /* JADX INFO: renamed from: f */
        public final float f35438f;

        public g(float f10, float f11, float f12, float f13) {
            super(1);
            this.f35435c = f10;
            this.f35436d = f11;
            this.f35437e = f12;
            this.f35438f = f13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return Float.compare(this.f35435c, gVar.f35435c) == 0 && Float.compare(this.f35436d, gVar.f35436d) == 0 && Float.compare(this.f35437e, gVar.f35437e) == 0 && Float.compare(this.f35438f, gVar.f35438f) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35438f) + C1361g.m2290b(this.f35437e, C1361g.m2290b(this.f35436d, Float.hashCode(this.f35435c) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("QuadTo(x1=");
            sb2.append(this.f35435c);
            sb2.append(", y1=");
            sb2.append(this.f35436d);
            sb2.append(", x2=");
            sb2.append(this.f35437e);
            sb2.append(", y2=");
            return C1787a.m3019e(sb2, this.f35438f, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35439c;

        /* JADX INFO: renamed from: d */
        public final float f35440d;

        /* JADX INFO: renamed from: e */
        public final float f35441e;

        /* JADX INFO: renamed from: f */
        public final float f35442f;

        public h(float f10, float f11, float f12, float f13) {
            super(2);
            this.f35439c = f10;
            this.f35440d = f11;
            this.f35441e = f12;
            this.f35442f = f13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Float.compare(this.f35439c, hVar.f35439c) == 0 && Float.compare(this.f35440d, hVar.f35440d) == 0 && Float.compare(this.f35441e, hVar.f35441e) == 0 && Float.compare(this.f35442f, hVar.f35442f) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35442f) + C1361g.m2290b(this.f35441e, C1361g.m2290b(this.f35440d, Float.hashCode(this.f35439c) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ReflectiveCurveTo(x1=");
            sb2.append(this.f35439c);
            sb2.append(", y1=");
            sb2.append(this.f35440d);
            sb2.append(", x2=");
            sb2.append(this.f35441e);
            sb2.append(", y2=");
            return C1787a.m3019e(sb2, this.f35442f, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35443c;

        /* JADX INFO: renamed from: d */
        public final float f35444d;

        public i(float f10, float f11) {
            super(1);
            this.f35443c = f10;
            this.f35444d = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Float.compare(this.f35443c, iVar.f35443c) == 0 && Float.compare(this.f35444d, iVar.f35444d) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35444d) + (Float.hashCode(this.f35443c) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ReflectiveQuadTo(x=");
            sb2.append(this.f35443c);
            sb2.append(", y=");
            return C1787a.m3019e(sb2, this.f35444d, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35445c;

        /* JADX INFO: renamed from: d */
        public final float f35446d;

        /* JADX INFO: renamed from: e */
        public final float f35447e;

        /* JADX INFO: renamed from: f */
        public final boolean f35448f;

        /* JADX INFO: renamed from: g */
        public final boolean f35449g;

        /* JADX INFO: renamed from: h */
        public final float f35450h;

        /* JADX INFO: renamed from: i */
        public final float f35451i;

        public j(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            super(3);
            this.f35445c = f10;
            this.f35446d = f11;
            this.f35447e = f12;
            this.f35448f = z10;
            this.f35449g = z11;
            this.f35450h = f13;
            this.f35451i = f14;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Float.compare(this.f35445c, jVar.f35445c) == 0 && Float.compare(this.f35446d, jVar.f35446d) == 0 && Float.compare(this.f35447e, jVar.f35447e) == 0 && this.f35448f == jVar.f35448f && this.f35449g == jVar.f35449g && Float.compare(this.f35450h, jVar.f35450h) == 0 && Float.compare(this.f35451i, jVar.f35451i) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35451i) + C1361g.m2290b(this.f35450h, C1364j.m2296b(C1364j.m2296b(C1361g.m2290b(this.f35447e, C1361g.m2290b(this.f35446d, Float.hashCode(this.f35445c) * 31, 31), 31), 31, this.f35448f), 31, this.f35449g), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
            sb2.append(this.f35445c);
            sb2.append(", verticalEllipseRadius=");
            sb2.append(this.f35446d);
            sb2.append(", theta=");
            sb2.append(this.f35447e);
            sb2.append(", isMoreThanHalf=");
            sb2.append(this.f35448f);
            sb2.append(", isPositiveArc=");
            sb2.append(this.f35449g);
            sb2.append(", arcStartDx=");
            sb2.append(this.f35450h);
            sb2.append(", arcStartDy=");
            return C1787a.m3019e(sb2, this.f35451i, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35452c;

        /* JADX INFO: renamed from: d */
        public final float f35453d;

        /* JADX INFO: renamed from: e */
        public final float f35454e;

        /* JADX INFO: renamed from: f */
        public final float f35455f;

        /* JADX INFO: renamed from: g */
        public final float f35456g;

        /* JADX INFO: renamed from: h */
        public final float f35457h;

        public k(float f10, float f11, float f12, float f13, float f14, float f15) {
            super(2);
            this.f35452c = f10;
            this.f35453d = f11;
            this.f35454e = f12;
            this.f35455f = f13;
            this.f35456g = f14;
            this.f35457h = f15;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return Float.compare(this.f35452c, kVar.f35452c) == 0 && Float.compare(this.f35453d, kVar.f35453d) == 0 && Float.compare(this.f35454e, kVar.f35454e) == 0 && Float.compare(this.f35455f, kVar.f35455f) == 0 && Float.compare(this.f35456g, kVar.f35456g) == 0 && Float.compare(this.f35457h, kVar.f35457h) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35457h) + C1361g.m2290b(this.f35456g, C1361g.m2290b(this.f35455f, C1361g.m2290b(this.f35454e, C1361g.m2290b(this.f35453d, Float.hashCode(this.f35452c) * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeCurveTo(dx1=");
            sb2.append(this.f35452c);
            sb2.append(", dy1=");
            sb2.append(this.f35453d);
            sb2.append(", dx2=");
            sb2.append(this.f35454e);
            sb2.append(", dy2=");
            sb2.append(this.f35455f);
            sb2.append(", dx3=");
            sb2.append(this.f35456g);
            sb2.append(", dy3=");
            return C1787a.m3019e(sb2, this.f35457h, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35458c;

        public l(float f10) {
            super(3);
            this.f35458c = f10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && Float.compare(this.f35458c, ((l) obj).f35458c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35458c);
        }

        public final String toString() {
            return C1787a.m3019e(new StringBuilder("RelativeHorizontalTo(dx="), this.f35458c, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35459c;

        /* JADX INFO: renamed from: d */
        public final float f35460d;

        public m(float f10, float f11) {
            super(3);
            this.f35459c = f10;
            this.f35460d = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return Float.compare(this.f35459c, mVar.f35459c) == 0 && Float.compare(this.f35460d, mVar.f35460d) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35460d) + (Float.hashCode(this.f35459c) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeLineTo(dx=");
            sb2.append(this.f35459c);
            sb2.append(", dy=");
            return C1787a.m3019e(sb2, this.f35460d, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35461c;

        /* JADX INFO: renamed from: d */
        public final float f35462d;

        public n(float f10, float f11) {
            super(3);
            this.f35461c = f10;
            this.f35462d = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return Float.compare(this.f35461c, nVar.f35461c) == 0 && Float.compare(this.f35462d, nVar.f35462d) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35462d) + (Float.hashCode(this.f35461c) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeMoveTo(dx=");
            sb2.append(this.f35461c);
            sb2.append(", dy=");
            return C1787a.m3019e(sb2, this.f35462d, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35463c;

        /* JADX INFO: renamed from: d */
        public final float f35464d;

        /* JADX INFO: renamed from: e */
        public final float f35465e;

        /* JADX INFO: renamed from: f */
        public final float f35466f;

        public o(float f10, float f11, float f12, float f13) {
            super(1);
            this.f35463c = f10;
            this.f35464d = f11;
            this.f35465e = f12;
            this.f35466f = f13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return Float.compare(this.f35463c, oVar.f35463c) == 0 && Float.compare(this.f35464d, oVar.f35464d) == 0 && Float.compare(this.f35465e, oVar.f35465e) == 0 && Float.compare(this.f35466f, oVar.f35466f) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35466f) + C1361g.m2290b(this.f35465e, C1361g.m2290b(this.f35464d, Float.hashCode(this.f35463c) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeQuadTo(dx1=");
            sb2.append(this.f35463c);
            sb2.append(", dy1=");
            sb2.append(this.f35464d);
            sb2.append(", dx2=");
            sb2.append(this.f35465e);
            sb2.append(", dy2=");
            return C1787a.m3019e(sb2, this.f35466f, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35467c;

        /* JADX INFO: renamed from: d */
        public final float f35468d;

        /* JADX INFO: renamed from: e */
        public final float f35469e;

        /* JADX INFO: renamed from: f */
        public final float f35470f;

        public p(float f10, float f11, float f12, float f13) {
            super(2);
            this.f35467c = f10;
            this.f35468d = f11;
            this.f35469e = f12;
            this.f35470f = f13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof p)) {
                return false;
            }
            p pVar = (p) obj;
            return Float.compare(this.f35467c, pVar.f35467c) == 0 && Float.compare(this.f35468d, pVar.f35468d) == 0 && Float.compare(this.f35469e, pVar.f35469e) == 0 && Float.compare(this.f35470f, pVar.f35470f) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35470f) + C1361g.m2290b(this.f35469e, C1361g.m2290b(this.f35468d, Float.hashCode(this.f35467c) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
            sb2.append(this.f35467c);
            sb2.append(", dy1=");
            sb2.append(this.f35468d);
            sb2.append(", dx2=");
            sb2.append(this.f35469e);
            sb2.append(", dy2=");
            return C1787a.m3019e(sb2, this.f35470f, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35471c;

        /* JADX INFO: renamed from: d */
        public final float f35472d;

        public q(float f10, float f11) {
            super(1);
            this.f35471c = f10;
            this.f35472d = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof q)) {
                return false;
            }
            q qVar = (q) obj;
            return Float.compare(this.f35471c, qVar.f35471c) == 0 && Float.compare(this.f35472d, qVar.f35472d) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35472d) + (Float.hashCode(this.f35471c) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeReflectiveQuadTo(dx=");
            sb2.append(this.f35471c);
            sb2.append(", dy=");
            return C1787a.m3019e(sb2, this.f35472d, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35473c;

        public r(float f10) {
            super(3);
            this.f35473c = f10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof r) && Float.compare(this.f35473c, ((r) obj).f35473c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35473c);
        }

        public final String toString() {
            return C1787a.m3019e(new StringBuilder("RelativeVerticalTo(dy="), this.f35473c, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends AbstractC9746g {

        /* JADX INFO: renamed from: c */
        public final float f35474c;

        public s(float f10) {
            super(3);
            this.f35474c = f10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof s) && Float.compare(this.f35474c, ((s) obj).f35474c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f35474c);
        }

        public final String toString() {
            return C1787a.m3019e(new StringBuilder("VerticalTo(y="), this.f35474c, ')');
        }
    }

    public AbstractC9746g(int i10) {
        boolean z10 = (i10 & 1) == 0;
        boolean z11 = (i10 & 2) == 0;
        this.f35414a = z10;
        this.f35415b = z11;
    }
}
