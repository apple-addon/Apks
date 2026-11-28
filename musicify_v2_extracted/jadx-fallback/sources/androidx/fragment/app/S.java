package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList<androidx.fragment.app.S.a> f30979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f30985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public java.lang.String f30987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f30988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.lang.CharSequence f30989k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public java.lang.CharSequence f30990m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public java.util.ArrayList<java.lang.String> f30991n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public java.util.ArrayList<java.lang.String> f30992o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f30993p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public java.util.ArrayList<java.lang.Runnable> f30994q;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30995a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.fragment.app.ComponentCallbacksC2867o f30996b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f30997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f30998d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f30999e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f31000f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f31001g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public androidx.lifecycle.AbstractC2922u.b f31002h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public androidx.lifecycle.AbstractC2922u.b f31003i;

        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public a(int r1, androidx.fragment.app.ComponentCallbacksC2867o r2, int r3) {
                r0 = this;
                r0.<init>()
                r0.f30995a = r1
                r0.f30996b = r2
                r1 = 1
                r0.f30997c = r1
                androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.RESUMED
                r0.f31002h = r1
                r0.f31003i = r1
                return
        }

        public a(androidx.fragment.app.ComponentCallbacksC2867o r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f30995a = r2
                r0.f30996b = r1
                r1 = 0
                r0.f30997c = r1
                androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.RESUMED
                r0.f31002h = r1
                r0.f31003i = r1
                return
        }
    }

    public S() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f30979a = r0
            r0 = 1
            r1.f30986h = r0
            r0 = 0
            r1.f30993p = r0
            return
    }

    public final void b(androidx.fragment.app.S.a r2) {
            r1 = this;
            java.util.ArrayList<androidx.fragment.app.S$a> r0 = r1.f30979a
            r0.add(r2)
            int r0 = r1.f30980b
            r2.f30998d = r0
            int r0 = r1.f30981c
            r2.f30999e = r0
            int r0 = r1.f30982d
            r2.f31000f = r0
            int r1 = r1.f30983e
            r2.f31001g = r1
            return
    }

    public final void c(java.lang.String r2) {
            r1 = this;
            boolean r0 = r1.f30986h
            if (r0 == 0) goto La
            r0 = 1
            r1.f30985g = r0
            r1.f30987i = r2
            return
        La:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "This FragmentTransaction is not allowed to be added to the back stack."
            r1.<init>(r2)
            throw r1
    }

    public abstract void d(int r1, androidx.fragment.app.ComponentCallbacksC2867o r2, java.lang.String r3, int r4);

    public final void e(int r2, androidx.fragment.app.ComponentCallbacksC2867o r3, java.lang.String r4) {
            r1 = this;
            if (r2 == 0) goto L7
            r0 = 2
            r1.d(r2, r3, r4, r0)
            return
        L7:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Must use non-zero containerViewId"
            r1.<init>(r2)
            throw r1
    }

    public final void f(java.lang.Runnable r2) {
            r1 = this;
            boolean r0 = r1.f30985g
            if (r0 != 0) goto L18
            r0 = 0
            r1.f30986h = r0
            java.util.ArrayList<java.lang.Runnable> r0 = r1.f30994q
            if (r0 != 0) goto L12
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f30994q = r0
        L12:
            java.util.ArrayList<java.lang.Runnable> r1 = r1.f30994q
            r1.add(r2)
            return
        L18:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "This transaction is already being added to the back stack"
            r1.<init>(r2)
            throw r1
    }
}
