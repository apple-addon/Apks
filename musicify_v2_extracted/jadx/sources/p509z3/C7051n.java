package p509z3;

import C3.d0;
import Uf.E;
import Uf.l0;
import com.google.android.exoplayer2.C;
import java.util.AbstractCollection;
import java.util.Objects;

/* JADX INFO: renamed from: z3.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7051n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f86784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f86785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f86786k;
    public static final String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f86787m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f86788n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f86789o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f86790p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f86791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f86792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f86793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f86794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f86795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f86796f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final E<String> f86797g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f86798h;

    /* JADX INFO: renamed from: z3.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f86799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f86800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f86801c = C.TIME_UNSET;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f86802d = C.TIME_UNSET;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f86803e = C.TIME_UNSET;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f86804f = C.TIME_UNSET;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public AbstractCollection f86805g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f86806h;

        public a(String str) {
            this.f86799a = str;
            E.b bVar = E.f22670b;
            this.f86805g = l0.f22820e;
        }
    }

    static {
        int i10 = d0.f1720a;
        f86784i = Integer.toString(0, 36);
        f86785j = Integer.toString(1, 36);
        f86786k = Integer.toString(2, 36);
        l = Integer.toString(3, 36);
        f86787m = Integer.toString(4, 36);
        f86788n = Integer.toString(5, 36);
        f86789o = Integer.toString(6, 36);
        f86790p = Integer.toString(7, 36);
    }

    public C7051n(a aVar) {
        this.f86791a = aVar.f86799a;
        this.f86792b = aVar.f86800b;
        this.f86793c = aVar.f86801c;
        this.f86794d = aVar.f86802d;
        this.f86795e = aVar.f86803e;
        this.f86796f = aVar.f86804f;
        this.f86797g = E.y(aVar.f86805g);
        this.f86798h = aVar.f86806h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7051n)) {
            return false;
        }
        C7051n c7051n = (C7051n) obj;
        return this.f86793c == c7051n.f86793c && this.f86794d == c7051n.f86794d && this.f86795e == c7051n.f86795e && this.f86796f == c7051n.f86796f && this.f86798h == c7051n.f86798h && Objects.equals(this.f86791a, c7051n.f86791a) && Objects.equals(this.f86792b, c7051n.f86792b) && this.f86797g.equals(c7051n.f86797g);
    }

    public final int hashCode() {
        return Objects.hash(this.f86791a, this.f86792b, Long.valueOf(this.f86793c), Long.valueOf(this.f86794d), Long.valueOf(this.f86795e), Long.valueOf(this.f86796f), this.f86797g, Boolean.valueOf(this.f86798h));
    }
}
