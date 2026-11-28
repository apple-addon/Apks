package p025b1;

import H.C1151a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34874b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34876d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34877e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f34878f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f34879g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f34880h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f34881i;

        public a(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            super(3);
            this.f34875c = f10;
            this.f34876d = f11;
            this.f34877e = f12;
            this.f34878f = z10;
            this.f34879g = z11;
            this.f34880h = f13;
            this.f34881i = f14;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f34875c, aVar.f34875c) == 0 && Float.compare(this.f34876d, aVar.f34876d) == 0 && Float.compare(this.f34877e, aVar.f34877e) == 0 && this.f34878f == aVar.f34878f && this.f34879g == aVar.f34879g && Float.compare(this.f34880h, aVar.f34880h) == 0 && Float.compare(this.f34881i, aVar.f34881i) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34881i) + F9.g.b(this.f34880h, F9.j.b(F9.j.b(F9.g.b(this.f34877e, F9.g.b(this.f34876d, Float.hashCode(this.f34875c) * 31, 31), 31), 31, this.f34878f), 31, this.f34879g), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ArcTo(horizontalEllipseRadius=");
            sb2.append(this.f34875c);
            sb2.append(", verticalEllipseRadius=");
            sb2.append(this.f34876d);
            sb2.append(", theta=");
            sb2.append(this.f34877e);
            sb2.append(", isMoreThanHalf=");
            sb2.append(this.f34878f);
            sb2.append(", isPositiveArc=");
            sb2.append(this.f34879g);
            sb2.append(", arcStartX=");
            sb2.append(this.f34880h);
            sb2.append(", arcStartY=");
            return C1151a.e(sb2, this.f34881i, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f34882c = new b(3);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34883c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34884d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34885e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f34886f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f34887g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f34888h;

        public c(float f10, float f11, float f12, float f13, float f14, float f15) {
            super(2);
            this.f34883c = f10;
            this.f34884d = f11;
            this.f34885e = f12;
            this.f34886f = f13;
            this.f34887g = f14;
            this.f34888h = f15;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Float.compare(this.f34883c, cVar.f34883c) == 0 && Float.compare(this.f34884d, cVar.f34884d) == 0 && Float.compare(this.f34885e, cVar.f34885e) == 0 && Float.compare(this.f34886f, cVar.f34886f) == 0 && Float.compare(this.f34887g, cVar.f34887g) == 0 && Float.compare(this.f34888h, cVar.f34888h) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34888h) + F9.g.b(this.f34887g, F9.g.b(this.f34886f, F9.g.b(this.f34885e, F9.g.b(this.f34884d, Float.hashCode(this.f34883c) * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CurveTo(x1=");
            sb2.append(this.f34883c);
            sb2.append(", y1=");
            sb2.append(this.f34884d);
            sb2.append(", x2=");
            sb2.append(this.f34885e);
            sb2.append(", y2=");
            sb2.append(this.f34886f);
            sb2.append(", x3=");
            sb2.append(this.f34887g);
            sb2.append(", y3=");
            return C1151a.e(sb2, this.f34888h, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34889c;

        public d(float f10) {
            super(3);
            this.f34889c = f10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Float.compare(this.f34889c, ((d) obj).f34889c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34889c);
        }

        public final String toString() {
            return C1151a.e(new StringBuilder("HorizontalTo(x="), this.f34889c, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34890c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34891d;

        public e(float f10, float f11) {
            super(3);
            this.f34890c = f10;
            this.f34891d = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Float.compare(this.f34890c, eVar.f34890c) == 0 && Float.compare(this.f34891d, eVar.f34891d) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34891d) + (Float.hashCode(this.f34890c) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("LineTo(x=");
            sb2.append(this.f34890c);
            sb2.append(", y=");
            return C1151a.e(sb2, this.f34891d, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34892c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34893d;

        public f(float f10, float f11) {
            super(3);
            this.f34892c = f10;
            this.f34893d = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return Float.compare(this.f34892c, fVar.f34892c) == 0 && Float.compare(this.f34893d, fVar.f34893d) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34893d) + (Float.hashCode(this.f34892c) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MoveTo(x=");
            sb2.append(this.f34892c);
            sb2.append(", y=");
            return C1151a.e(sb2, this.f34893d, ')');
        }
    }

    /* JADX INFO: renamed from: b1.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0416g extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34894c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34895d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34896e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f34897f;

        public C0416g(float f10, float f11, float f12, float f13) {
            super(1);
            this.f34894c = f10;
            this.f34895d = f11;
            this.f34896e = f12;
            this.f34897f = f13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0416g)) {
                return false;
            }
            C0416g c0416g = (C0416g) obj;
            return Float.compare(this.f34894c, c0416g.f34894c) == 0 && Float.compare(this.f34895d, c0416g.f34895d) == 0 && Float.compare(this.f34896e, c0416g.f34896e) == 0 && Float.compare(this.f34897f, c0416g.f34897f) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34897f) + F9.g.b(this.f34896e, F9.g.b(this.f34895d, Float.hashCode(this.f34894c) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("QuadTo(x1=");
            sb2.append(this.f34894c);
            sb2.append(", y1=");
            sb2.append(this.f34895d);
            sb2.append(", x2=");
            sb2.append(this.f34896e);
            sb2.append(", y2=");
            return C1151a.e(sb2, this.f34897f, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34899d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34900e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f34901f;

        public h(float f10, float f11, float f12, float f13) {
            super(2);
            this.f34898c = f10;
            this.f34899d = f11;
            this.f34900e = f12;
            this.f34901f = f13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Float.compare(this.f34898c, hVar.f34898c) == 0 && Float.compare(this.f34899d, hVar.f34899d) == 0 && Float.compare(this.f34900e, hVar.f34900e) == 0 && Float.compare(this.f34901f, hVar.f34901f) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34901f) + F9.g.b(this.f34900e, F9.g.b(this.f34899d, Float.hashCode(this.f34898c) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ReflectiveCurveTo(x1=");
            sb2.append(this.f34898c);
            sb2.append(", y1=");
            sb2.append(this.f34899d);
            sb2.append(", x2=");
            sb2.append(this.f34900e);
            sb2.append(", y2=");
            return C1151a.e(sb2, this.f34901f, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34902c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34903d;

        public i(float f10, float f11) {
            super(1);
            this.f34902c = f10;
            this.f34903d = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Float.compare(this.f34902c, iVar.f34902c) == 0 && Float.compare(this.f34903d, iVar.f34903d) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34903d) + (Float.hashCode(this.f34902c) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ReflectiveQuadTo(x=");
            sb2.append(this.f34902c);
            sb2.append(", y=");
            return C1151a.e(sb2, this.f34903d, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34905d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34906e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f34907f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f34908g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f34909h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f34910i;

        public j(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            super(3);
            this.f34904c = f10;
            this.f34905d = f11;
            this.f34906e = f12;
            this.f34907f = z10;
            this.f34908g = z11;
            this.f34909h = f13;
            this.f34910i = f14;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Float.compare(this.f34904c, jVar.f34904c) == 0 && Float.compare(this.f34905d, jVar.f34905d) == 0 && Float.compare(this.f34906e, jVar.f34906e) == 0 && this.f34907f == jVar.f34907f && this.f34908g == jVar.f34908g && Float.compare(this.f34909h, jVar.f34909h) == 0 && Float.compare(this.f34910i, jVar.f34910i) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34910i) + F9.g.b(this.f34909h, F9.j.b(F9.j.b(F9.g.b(this.f34906e, F9.g.b(this.f34905d, Float.hashCode(this.f34904c) * 31, 31), 31), 31, this.f34907f), 31, this.f34908g), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
            sb2.append(this.f34904c);
            sb2.append(", verticalEllipseRadius=");
            sb2.append(this.f34905d);
            sb2.append(", theta=");
            sb2.append(this.f34906e);
            sb2.append(", isMoreThanHalf=");
            sb2.append(this.f34907f);
            sb2.append(", isPositiveArc=");
            sb2.append(this.f34908g);
            sb2.append(", arcStartDx=");
            sb2.append(this.f34909h);
            sb2.append(", arcStartDy=");
            return C1151a.e(sb2, this.f34910i, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34911c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34912d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34913e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f34914f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f34915g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f34916h;

        public k(float f10, float f11, float f12, float f13, float f14, float f15) {
            super(2);
            this.f34911c = f10;
            this.f34912d = f11;
            this.f34913e = f12;
            this.f34914f = f13;
            this.f34915g = f14;
            this.f34916h = f15;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return Float.compare(this.f34911c, kVar.f34911c) == 0 && Float.compare(this.f34912d, kVar.f34912d) == 0 && Float.compare(this.f34913e, kVar.f34913e) == 0 && Float.compare(this.f34914f, kVar.f34914f) == 0 && Float.compare(this.f34915g, kVar.f34915g) == 0 && Float.compare(this.f34916h, kVar.f34916h) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34916h) + F9.g.b(this.f34915g, F9.g.b(this.f34914f, F9.g.b(this.f34913e, F9.g.b(this.f34912d, Float.hashCode(this.f34911c) * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeCurveTo(dx1=");
            sb2.append(this.f34911c);
            sb2.append(", dy1=");
            sb2.append(this.f34912d);
            sb2.append(", dx2=");
            sb2.append(this.f34913e);
            sb2.append(", dy2=");
            sb2.append(this.f34914f);
            sb2.append(", dx3=");
            sb2.append(this.f34915g);
            sb2.append(", dy3=");
            return C1151a.e(sb2, this.f34916h, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34917c;

        public l(float f10) {
            super(3);
            this.f34917c = f10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof l) && Float.compare(this.f34917c, ((l) obj).f34917c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34917c);
        }

        public final String toString() {
            return C1151a.e(new StringBuilder("RelativeHorizontalTo(dx="), this.f34917c, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34918c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34919d;

        public m(float f10, float f11) {
            super(3);
            this.f34918c = f10;
            this.f34919d = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return Float.compare(this.f34918c, mVar.f34918c) == 0 && Float.compare(this.f34919d, mVar.f34919d) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34919d) + (Float.hashCode(this.f34918c) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeLineTo(dx=");
            sb2.append(this.f34918c);
            sb2.append(", dy=");
            return C1151a.e(sb2, this.f34919d, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34921d;

        public n(float f10, float f11) {
            super(3);
            this.f34920c = f10;
            this.f34921d = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return Float.compare(this.f34920c, nVar.f34920c) == 0 && Float.compare(this.f34921d, nVar.f34921d) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34921d) + (Float.hashCode(this.f34920c) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeMoveTo(dx=");
            sb2.append(this.f34920c);
            sb2.append(", dy=");
            return C1151a.e(sb2, this.f34921d, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34922c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34923d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34924e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f34925f;

        public o(float f10, float f11, float f12, float f13) {
            super(1);
            this.f34922c = f10;
            this.f34923d = f11;
            this.f34924e = f12;
            this.f34925f = f13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return Float.compare(this.f34922c, oVar.f34922c) == 0 && Float.compare(this.f34923d, oVar.f34923d) == 0 && Float.compare(this.f34924e, oVar.f34924e) == 0 && Float.compare(this.f34925f, oVar.f34925f) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34925f) + F9.g.b(this.f34924e, F9.g.b(this.f34923d, Float.hashCode(this.f34922c) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeQuadTo(dx1=");
            sb2.append(this.f34922c);
            sb2.append(", dy1=");
            sb2.append(this.f34923d);
            sb2.append(", dx2=");
            sb2.append(this.f34924e);
            sb2.append(", dy2=");
            return C1151a.e(sb2, this.f34925f, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34926c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34927d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34928e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f34929f;

        public p(float f10, float f11, float f12, float f13) {
            super(2);
            this.f34926c = f10;
            this.f34927d = f11;
            this.f34928e = f12;
            this.f34929f = f13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof p)) {
                return false;
            }
            p pVar = (p) obj;
            return Float.compare(this.f34926c, pVar.f34926c) == 0 && Float.compare(this.f34927d, pVar.f34927d) == 0 && Float.compare(this.f34928e, pVar.f34928e) == 0 && Float.compare(this.f34929f, pVar.f34929f) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34929f) + F9.g.b(this.f34928e, F9.g.b(this.f34927d, Float.hashCode(this.f34926c) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeReflectiveCurveTo(dx1=");
            sb2.append(this.f34926c);
            sb2.append(", dy1=");
            sb2.append(this.f34927d);
            sb2.append(", dx2=");
            sb2.append(this.f34928e);
            sb2.append(", dy2=");
            return C1151a.e(sb2, this.f34929f, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34930c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34931d;

        public q(float f10, float f11) {
            super(1);
            this.f34930c = f10;
            this.f34931d = f11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof q)) {
                return false;
            }
            q qVar = (q) obj;
            return Float.compare(this.f34930c, qVar.f34930c) == 0 && Float.compare(this.f34931d, qVar.f34931d) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34931d) + (Float.hashCode(this.f34930c) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("RelativeReflectiveQuadTo(dx=");
            sb2.append(this.f34930c);
            sb2.append(", dy=");
            return C1151a.e(sb2, this.f34931d, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34932c;

        public r(float f10) {
            super(3);
            this.f34932c = f10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof r) && Float.compare(this.f34932c, ((r) obj).f34932c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34932c);
        }

        public final String toString() {
            return C1151a.e(new StringBuilder("RelativeVerticalTo(dy="), this.f34932c, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34933c;

        public s(float f10) {
            super(3);
            this.f34933c = f10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof s) && Float.compare(this.f34933c, ((s) obj).f34933c) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.f34933c);
        }

        public final String toString() {
            return C1151a.e(new StringBuilder("VerticalTo(y="), this.f34933c, ')');
        }
    }

    public g(int i10) {
        boolean z10 = (i10 & 1) == 0;
        boolean z11 = (i10 & 2) == 0;
        this.f34873a = z10;
        this.f34874b = z11;
    }
}
