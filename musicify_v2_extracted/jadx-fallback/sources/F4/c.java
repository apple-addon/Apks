package F4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f3827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f3828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.Set<java.lang.String> f3829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f3830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f3831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3832f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3833g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3835i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f3836j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3837k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3838m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3839n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f3840o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3841p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3842q;

    public c() {
            r2 = this;
            r2.<init>()
            java.lang.String r0 = ""
            r2.f3827a = r0
            r2.f3828b = r0
            java.util.Set r1 = java.util.Collections.EMPTY_SET
            r2.f3829c = r1
            r2.f3830d = r0
            r0 = 0
            r2.f3831e = r0
            r0 = 0
            r2.f3833g = r0
            r2.f3835i = r0
            r1 = -1
            r2.f3836j = r1
            r2.f3837k = r1
            r2.l = r1
            r2.f3838m = r1
            r2.f3839n = r1
            r2.f3841p = r1
            r2.f3842q = r0
            return
    }

    public static int a(int r1, java.lang.String r2, java.lang.String r3, int r4) {
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L13
            r0 = -1
            if (r1 != r0) goto La
            goto L13
        La:
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L12
            int r1 = r1 + r4
            return r1
        L12:
            return r0
        L13:
            return r1
    }
}
