package p559b1;

import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p118F9.C1361g;
import p118F9.C1362h;
import p170I.C2084W;
import p195J3.C2491c;
import p295O1.C4292f;
import p438V0.C6997i0;
import p438V0.C7017y;
import p741l1.C20115a;

/* JADX INFO: renamed from: b1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9743d {

    /* JADX INFO: renamed from: k */
    public static int f35359k;

    /* JADX INFO: renamed from: l */
    public static final b f35360l = new b();

    /* JADX INFO: renamed from: a */
    public final String f35361a;

    /* JADX INFO: renamed from: b */
    public final float f35362b;

    /* JADX INFO: renamed from: c */
    public final float f35363c;

    /* JADX INFO: renamed from: d */
    public final float f35364d;

    /* JADX INFO: renamed from: e */
    public final float f35365e;

    /* JADX INFO: renamed from: f */
    public final C9750k f35366f;

    /* JADX INFO: renamed from: g */
    public final long f35367g;

    /* JADX INFO: renamed from: h */
    public final int f35368h;

    /* JADX INFO: renamed from: i */
    public final boolean f35369i;

    /* JADX INFO: renamed from: j */
    public final int f35370j;

    /* JADX INFO: renamed from: b1.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f35371a;

        /* JADX INFO: renamed from: b */
        public final float f35372b;

        /* JADX INFO: renamed from: c */
        public final float f35373c;

        /* JADX INFO: renamed from: d */
        public final float f35374d;

        /* JADX INFO: renamed from: e */
        public final float f35375e;

        /* JADX INFO: renamed from: f */
        public final long f35376f;

        /* JADX INFO: renamed from: g */
        public final int f35377g;

        /* JADX INFO: renamed from: h */
        public final boolean f35378h;

        /* JADX INFO: renamed from: i */
        public final ArrayList<C26119a> f35379i;

        /* JADX INFO: renamed from: j */
        public final C26119a f35380j;

        /* JADX INFO: renamed from: k */
        public boolean f35381k;

        /* JADX INFO: renamed from: b1.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26119a {

            /* JADX INFO: renamed from: a */
            public final String f35382a;

            /* JADX INFO: renamed from: b */
            public final float f35383b;

            /* JADX INFO: renamed from: c */
            public final float f35384c;

            /* JADX INFO: renamed from: d */
            public final float f35385d;

            /* JADX INFO: renamed from: e */
            public final float f35386e;

            /* JADX INFO: renamed from: f */
            public final float f35387f;

            /* JADX INFO: renamed from: g */
            public final float f35388g;

            /* JADX INFO: renamed from: h */
            public final float f35389h;

            /* JADX INFO: renamed from: i */
            public final List<? extends AbstractC9746g> f35390i;

            /* JADX INFO: renamed from: j */
            public final ArrayList f35391j;

            public C26119a() {
                this(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
            }

            public C26119a(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, int i10) {
                str = (i10 & 1) != 0 ? "" : str;
                f10 = (i10 & 2) != 0 ? 0.0f : f10;
                f11 = (i10 & 4) != 0 ? 0.0f : f11;
                f12 = (i10 & 8) != 0 ? 0.0f : f12;
                f13 = (i10 & 16) != 0 ? 1.0f : f13;
                f14 = (i10 & 32) != 0 ? 1.0f : f14;
                f15 = (i10 & 64) != 0 ? 0.0f : f15;
                f16 = (i10 & 128) != 0 ? 0.0f : f16;
                if ((i10 & 256) != 0) {
                    int i11 = C9751l.f35502a;
                    list = C10085x.f36819a;
                }
                ArrayList arrayList = new ArrayList();
                this.f35382a = str;
                this.f35383b = f10;
                this.f35384c = f11;
                this.f35385d = f12;
                this.f35386e = f13;
                this.f35387f = f14;
                this.f35388g = f15;
                this.f35389h = f16;
                this.f35390i = list;
                this.f35391j = arrayList;
            }
        }

        public a(String str, float f10, float f11, float f12, float f13, long j10, int i10, boolean z10, int i11) {
            str = (i11 & 1) != 0 ? "" : str;
            long j11 = (i11 & 32) != 0 ? C7017y.f23612i : j10;
            int i12 = (i11 & 64) != 0 ? 5 : i10;
            boolean z11 = (i11 & 128) != 0 ? false : z10;
            this.f35371a = str;
            this.f35372b = f10;
            this.f35373c = f11;
            this.f35374d = f12;
            this.f35375e = f13;
            this.f35376f = j11;
            this.f35377g = i12;
            this.f35378h = z11;
            ArrayList<C26119a> arrayList = new ArrayList<>();
            this.f35379i = arrayList;
            C26119a c26119a = new C26119a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
            this.f35380j = c26119a;
            arrayList.add(c26119a);
        }

        /* JADX INFO: renamed from: a */
        public static void m14049a(a aVar, ArrayList arrayList, C6997i0 c6997i0) {
            if (aVar.f35381k) {
                C20115a.m26657b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            ((C26119a) C2491c.m3973b(1, aVar.f35379i)).f35391j.add(new C9755p("", arrayList, 0, c6997i0, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
        }

        /* JADX INFO: renamed from: b */
        public final C9743d m14050b() {
            if (this.f35381k) {
                C20115a.m26657b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            while (true) {
                ArrayList<C26119a> arrayList = this.f35379i;
                if (arrayList.size() <= 1) {
                    C26119a c26119a = this.f35380j;
                    C9743d c9743d = new C9743d(this.f35371a, this.f35372b, this.f35373c, this.f35374d, this.f35375e, new C9750k(c26119a.f35382a, c26119a.f35383b, c26119a.f35384c, c26119a.f35385d, c26119a.f35386e, c26119a.f35387f, c26119a.f35388g, c26119a.f35389h, c26119a.f35390i, c26119a.f35391j), this.f35376f, this.f35377g, this.f35378h);
                    this.f35381k = true;
                    return c9743d;
                }
                if (this.f35381k) {
                    C20115a.m26657b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                }
                C26119a c26119aRemove = arrayList.remove(arrayList.size() - 1);
                ((C26119a) C2491c.m3973b(1, arrayList)).f35391j.add(new C9750k(c26119aRemove.f35382a, c26119aRemove.f35383b, c26119aRemove.f35384c, c26119aRemove.f35385d, c26119aRemove.f35386e, c26119aRemove.f35387f, c26119aRemove.f35388g, c26119aRemove.f35389h, c26119aRemove.f35390i, c26119aRemove.f35391j));
            }
        }
    }

    /* JADX INFO: renamed from: b1.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    public C9743d(String str, float f10, float f11, float f12, float f13, C9750k c9750k, long j10, int i10, boolean z10) {
        int i11;
        synchronized (f35360l) {
            i11 = f35359k;
            f35359k = i11 + 1;
        }
        this.f35361a = str;
        this.f35362b = f10;
        this.f35363c = f11;
        this.f35364d = f12;
        this.f35365e = f13;
        this.f35366f = c9750k;
        this.f35367g = j10;
        this.f35368h = i10;
        this.f35369i = z10;
        this.f35370j = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9743d)) {
            return false;
        }
        C9743d c9743d = (C9743d) obj;
        return C19981l.m26521c(this.f35361a, c9743d.f35361a) && C4292f.m6472e(this.f35362b, c9743d.f35362b) && C4292f.m6472e(this.f35363c, c9743d.f35363c) && this.f35364d == c9743d.f35364d && this.f35365e == c9743d.f35365e && this.f35366f.equals(c9743d.f35366f) && C7017y.m9470c(this.f35367g, c9743d.f35367g) && this.f35368h == c9743d.f35368h && this.f35369i == c9743d.f35369i;
    }

    public final int hashCode() {
        int iHashCode = (this.f35366f.hashCode() + C1361g.m2290b(this.f35365e, C1361g.m2290b(this.f35364d, C1361g.m2290b(this.f35363c, C1361g.m2290b(this.f35362b, this.f35361a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i10 = C7017y.f23613j;
        return Boolean.hashCode(this.f35369i) + C2084W.m3470a(this.f35368h, C1362h.m2292b(iHashCode, 31, this.f35367g), 31);
    }
}
