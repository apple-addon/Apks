package p243lb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static p243lb.a f64288f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ck.b0 f64289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p139g7.b f64290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.apple.android.music.metrics.f f64291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p262mb.b f64292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p020ai.t f64293e;

    public a() {
            r2 = this;
            r2.<init>()
            I.q0 r0 = new I.q0
            r1 = 12
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f64293e = r0
            java.lang.String r2 = "storeapi"
            java.lang.System.loadLibrary(r2)
            return
    }

    public static java.lang.String j() {
            lb.a r0 = Oc.c.h()
            r0.b()
            java.lang.String r0 = "Music"
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.String r1 = "tv"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L22
            Ob.b r0 = new Ob.b
            r0.<init>()
            goto L2f
        L22:
            java.lang.String r1 = "music"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L5b
            Ob.a r0 = new Ob.a
            r0.<init>()
        L2f:
            java.lang.Class<lb.a> r1 = p243lb.a.class
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            vi.d r1 = r2.b(r1)
            monitor-enter(r1)
            lb.a r2 = p243lb.a.f64288f     // Catch: java.lang.Throwable -> L44
            if (r2 != 0) goto L46
            lb.a r2 = new lb.a     // Catch: java.lang.Throwable -> L44
            r2.<init>()     // Catch: java.lang.Throwable -> L44
            p243lb.a.f64288f = r2     // Catch: java.lang.Throwable -> L44
            goto L46
        L44:
            r0 = move-exception
            goto L59
        L46:
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L44
            monitor-exit(r1)
            lb.a r1 = p243lb.a.f64288f
            if (r1 == 0) goto L52
            java.lang.String r0 = r0.a(r1)
            return r0
        L52:
            java.lang.String r0 = "sEnvironmentInstance"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
        L59:
            monitor-exit(r1)
            throw r0
        L5b:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            lb.a r1 = Oc.c.h()
            r1.b()
            java.lang.String r1 = "Unknown client identifier Music"
            r0.<init>(r1)
            throw r0
    }

    public final Ck.b0 a() {
            r0 = this;
            Ck.b0 r0 = r0.f64289a
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "applicationConnector"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final java.lang.String b() {
            r0 = this;
            Ck.b0 r0 = r0.f64289a
            if (r0 == 0) goto L7
            java.lang.String r0 = "Music"
            return r0
        L7:
            java.lang.String r0 = "applicationConnector"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final java.lang.String c() {
            r5 = this;
            java.lang.String r5 = r5.d()
            kotlin.jvm.internal.l.d(r5)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            int r1 = r5.length()
            r2 = 0
        L11:
            if (r2 >= r1) goto L23
            char r3 = r5.charAt(r2)
            boolean r4 = java.lang.Character.isLetterOrDigit(r3)
            if (r4 == 0) goto L20
            r0.append(r3)
        L20:
            int r2 = r2 + 1
            goto L11
        L23:
            java.lang.String r5 = r0.toString()
            return r5
    }

    public final java.lang.String d() {
            r0 = this;
            Ck.b0 r0 = r0.f64289a
            if (r0 == 0) goto L9
            java.lang.String r0 = r0.J0()
            return r0
        L9:
            java.lang.String r0 = "applicationConnector"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final p280nb.a e() {
            r0 = this;
            g7.b r0 = r0.f64290b
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "dialogConnector"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final p262mb.a f() {
            r0 = this;
            mb.b r0 = r0.f64292d
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "internetConnectivityHelper"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final java.lang.String g() {
            r1 = this;
            Ck.b0 r1 = r1.f64289a
            if (r1 == 0) goto L26
            java.lang.Object r1 = r1.f2301a
            android.content.Context r1 = (android.content.Context) r1
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            android.os.LocaleList r1 = r1.getLocales()
            r0 = 0
            java.util.Locale r1 = r1.get(r0)
            kotlin.jvm.internal.l.d(r1)
            java.lang.String r1 = r1.toLanguageTag()
            java.lang.String r0 = "toLanguageTag(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        L26:
            java.lang.String r1 = "applicationConnector"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    public final java.lang.String h() {
            r0 = this;
            Ck.b0 r0 = r0.f64289a
            if (r0 == 0) goto L7
            java.lang.String r0 = "Android"
            return r0
        L7:
            java.lang.String r0 = "applicationConnector"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final java.io.File i() {
            r1 = this;
            Ck.b0 r1 = r1.f64289a
            if (r1 == 0) goto L12
            java.lang.Object r1 = r1.f2301a
            android.content.Context r1 = (android.content.Context) r1
            java.io.File r1 = r1.getFilesDir()
            java.lang.String r0 = "getFilesDir(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
        L12:
            java.lang.String r1 = "applicationConnector"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    public final java.lang.String k() {
            r0 = this;
            Ck.b0 r0 = r0.f64289a
            if (r0 == 0) goto L7
            java.lang.String r0 = "1626"
            return r0
        L7:
            java.lang.String r0 = "applicationConnector"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final java.lang.String l() {
            r0 = this;
            Ck.b0 r0 = r0.f64289a
            if (r0 == 0) goto L7
            java.lang.String r0 = "7.0.3"
            return r0
        L7:
            java.lang.String r0 = "applicationConnector"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final boolean m() {
            r1 = this;
            Ck.b0 r1 = r1.f64289a
            if (r1 == 0) goto L13
            java.lang.Object r1 = r1.f2301a
            android.content.Context r1 = (android.content.Context) r1
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            java.lang.String r0 = "android.hardware.type.automotive"
            boolean r1 = r1.hasSystemFeature(r0)
            return r1
        L13:
            java.lang.String r1 = "applicationConnector"
            kotlin.jvm.internal.l.m(r1)
            r1 = 0
            throw r1
    }

    public final boolean n() {
            r0 = this;
            Ck.b0 r0 = r0.f64289a
            if (r0 == 0) goto L6
            r0 = 0
            return r0
        L6:
            java.lang.String r0 = "applicationConnector"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }
}
