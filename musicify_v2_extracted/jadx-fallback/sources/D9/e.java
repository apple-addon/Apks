package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f2806b;

    public e() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f2805a = r0
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r1.f2806b = r0
            return
    }

    public void a() {
            r2 = this;
            java.lang.Object r0 = r2.f()
            if (r0 == 0) goto L12
            P9.d r1 = new P9.d
            int r2 = r2.i()
            r1.<init>(r2, r0)
            P9.f.a(r1)
        L12:
            return
    }

    public final void b() {
            r2 = this;
            java.lang.Object r0 = r2.g()
            if (r0 == 0) goto L16
            boolean r1 = r2.f2805a
            if (r1 != 0) goto L16
            P9.d r1 = new P9.d
            int r2 = r2.j()
            r1.<init>(r2, r0)
            P9.f.a(r1)
        L16:
            return
    }

    public void c() {
            r2 = this;
            java.lang.Object r0 = r2.h()
            if (r0 == 0) goto L16
            boolean r1 = r2.f2805a
            if (r1 != 0) goto L16
            P9.d r1 = new P9.d
            int r2 = r2.k()
            r1.<init>(r2, r0)
            P9.f.a(r1)
        L16:
            return
    }

    public void d() {
            r1 = this;
            r1.b()     // Catch: java.lang.Exception -> Lc
            D9.d r0 = new D9.d     // Catch: java.lang.Exception -> Lc
            r0.<init>(r1)     // Catch: java.lang.Exception -> Lc
            r1.e(r0)     // Catch: java.lang.Exception -> Lc
            return
        Lc:
            r1.a()
            return
    }

    public abstract void e(Dh.e<com.apple.android.medialibrary.results.SVMediaError> r1);

    public abstract java.lang.Object f();

    public java.lang.Object g() {
            r0 = this;
            r0 = 0
            return r0
    }

    public abstract java.lang.Object h();

    public abstract int i();

    public int j() {
            r0 = this;
            r0 = -1
            return r0
    }

    public abstract int k();
}
