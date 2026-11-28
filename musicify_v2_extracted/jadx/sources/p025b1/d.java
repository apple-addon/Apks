package p025b1;

import F9.g;
import F9.h;
import I.W;
import J3.C1330c;
import O1.f;
import V0.C2558y;
import V0.i0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f34820k;
    public static final b l = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f34822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f34823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f34824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f34825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f34826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f34827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f34828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f34829i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f34830j;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f34831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f34832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f34833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f34834d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f34835e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f34836f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f34837g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f34838h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final ArrayList<C0415a> f34839i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final C0415a f34840j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f34841k;

        /* JADX INFO: renamed from: b1.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0415a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final String f34842a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final float f34843b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final float f34844c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final float f34845d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final float f34846e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final float f34847f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final float f34848g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final float f34849h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public final List<? extends g> f34850i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public final ArrayList f34851j;

            public C0415a() {
                this(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
            }

            public C0415a(String str, float f10, float f11, float f12, float f13, float f14, float f15, float f16, List list, int i10) {
                str = (i10 & 1) != 0 ? "" : str;
                f10 = (i10 & 2) != 0 ? 0.0f : f10;
                f11 = (i10 & 4) != 0 ? 0.0f : f11;
                f12 = (i10 & 8) != 0 ? 0.0f : f12;
                f13 = (i10 & 16) != 0 ? 1.0f : f13;
                f14 = (i10 & 32) != 0 ? 1.0f : f14;
                f15 = (i10 & 64) != 0 ? 0.0f : f15;
                f16 = (i10 & 128) != 0 ? 0.0f : f16;
                if ((i10 & 256) != 0) {
                    int i11 = l.f34960a;
                    list = x.f36258a;
                }
                ArrayList arrayList = new ArrayList();
                this.f34842a = str;
                this.f34843b = f10;
                this.f34844c = f11;
                this.f34845d = f12;
                this.f34846e = f13;
                this.f34847f = f14;
                this.f34848g = f15;
                this.f34849h = f16;
                this.f34850i = list;
                this.f34851j = arrayList;
            }
        }

        public a(String str, float f10, float f11, float f12, float f13, long j10, int i10, boolean z10, int i11) {
            str = (i11 & 1) != 0 ? "" : str;
            long j11 = (i11 & 32) != 0 ? C2558y.f23311i : j10;
            int i12 = (i11 & 64) != 0 ? 5 : i10;
            boolean z11 = (i11 & 128) != 0 ? false : z10;
            this.f34831a = str;
            this.f34832b = f10;
            this.f34833c = f11;
            this.f34834d = f12;
            this.f34835e = f13;
            this.f34836f = j11;
            this.f34837g = i12;
            this.f34838h = z11;
            ArrayList<C0415a> arrayList = new ArrayList<>();
            this.f34839i = arrayList;
            C0415a c0415a = new C0415a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
            this.f34840j = c0415a;
            arrayList.add(c0415a);
        }

        public static void a(a aVar, ArrayList arrayList, i0 i0Var) {
            if (aVar.f34841k) {
                p234l1.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            ((C0415a) C1330c.b(1, aVar.f34839i)).f34851j.add(new p("", arrayList, 0, i0Var, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
        }

        public final d b() {
            if (this.f34841k) {
                p234l1.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            while (true) {
                ArrayList<C0415a> arrayList = this.f34839i;
                if (arrayList.size() <= 1) {
                    C0415a c0415a = this.f34840j;
                    d dVar = new d(this.f34831a, this.f34832b, this.f34833c, this.f34834d, this.f34835e, new k(c0415a.f34842a, c0415a.f34843b, c0415a.f34844c, c0415a.f34845d, c0415a.f34846e, c0415a.f34847f, c0415a.f34848g, c0415a.f34849h, c0415a.f34850i, c0415a.f34851j), this.f34836f, this.f34837g, this.f34838h);
                    this.f34841k = true;
                    return dVar;
                }
                if (this.f34841k) {
                    p234l1.a.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                }
                C0415a c0415aRemove = arrayList.remove(arrayList.size() - 1);
                ((C0415a) C1330c.b(1, arrayList)).f34851j.add(new k(c0415aRemove.f34842a, c0415aRemove.f34843b, c0415aRemove.f34844c, c0415aRemove.f34845d, c0415aRemove.f34846e, c0415aRemove.f34847f, c0415aRemove.f34848g, c0415aRemove.f34849h, c0415aRemove.f34850i, c0415aRemove.f34851j));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    public d(String str, float f10, float f11, float f12, float f13, k kVar, long j10, int i10, boolean z10) {
        int i11;
        synchronized (l) {
            i11 = f34820k;
            f34820k = i11 + 1;
        }
        this.f34821a = str;
        this.f34822b = f10;
        this.f34823c = f11;
        this.f34824d = f12;
        this.f34825e = f13;
        this.f34826f = kVar;
        this.f34827g = j10;
        this.f34828h = i10;
        this.f34829i = z10;
        this.f34830j = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return l.c(this.f34821a, dVar.f34821a) && f.e(this.f34822b, dVar.f34822b) && f.e(this.f34823c, dVar.f34823c) && this.f34824d == dVar.f34824d && this.f34825e == dVar.f34825e && this.f34826f.equals(dVar.f34826f) && C2558y.c(this.f34827g, dVar.f34827g) && this.f34828h == dVar.f34828h && this.f34829i == dVar.f34829i;
    }

    public final int hashCode() {
        int iHashCode = (this.f34826f.hashCode() + g.b(this.f34825e, g.b(this.f34824d, g.b(this.f34823c, g.b(this.f34822b, this.f34821a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i10 = C2558y.f23312j;
        return Boolean.hashCode(this.f34829i) + W.a(this.f34828h, h.b(iHashCode, 31, this.f34827g), 31);
    }
}
