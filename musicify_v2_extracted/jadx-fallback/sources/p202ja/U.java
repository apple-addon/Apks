package p202ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> f60579a = null;

    static {
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r1 = 0
            r0.<init>(r1)
            p202ja.U.f60579a = r0
            return
    }

    public static final boolean a() {
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r0 = p202ja.U.f60579a
            java.lang.Object r1 = r0.get()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto Lf
            boolean r0 = r1.booleanValue()
            return r0
        Lf:
            ja.L0 r1 = p202ja.L0.f60507a     // Catch: java.lang.Exception -> L24
            ja.E0 r1 = p202ja.L0.a()     // Catch: java.lang.Exception -> L24
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L24
            O2.e$a<java.lang.Boolean> r3 = p202ja.L0.f60519n     // Catch: java.lang.Exception -> L24
            java.lang.Object r1 = r1.d(r3, r2)     // Catch: java.lang.Exception -> L24
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Exception -> L24
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Exception -> L24
            goto L25
        L24:
            r1 = 1
        L25:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
        L29:
            r3 = 0
            boolean r3 = r0.compareAndSet(r3, r2)
            if (r3 == 0) goto L31
            goto L37
        L31:
            java.lang.Object r3 = r0.get()
            if (r3 == 0) goto L29
        L37:
            java.lang.Object r0 = r0.get()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L43
            boolean r1 = r0.booleanValue()
        L43:
            return r1
    }

    public static final boolean b(android.content.Context r4) {
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            android.content.res.Resources r0 = r4.getResources()
            r1 = 2132017348(0x7f1400c4, float:1.9672972E38)
            java.lang.String r1 = r0.getString(r1)
            java.lang.String r2 = "getString(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r2 = 0
            android.content.SharedPreferences r4 = r4.getSharedPreferences(r1, r2)
            r1 = 2132017552(0x7f140190, float:1.9673386E38)
            java.lang.String r0 = r0.getString(r1)
            r1 = 0
            java.lang.String r4 = r4.getString(r0, r1)
            r0 = 1
            if (r4 != 0) goto L59
            int r4 = com.apple.android.music.utils.C4153i.i()
            if (r4 == r0) goto L49
            r0 = 2
            if (r4 == r0) goto L33
            goto L80
        L33:
            boolean r4 = p202ja.L0.e()
            if (r4 == 0) goto L41
            if (r4 == 0) goto L80
            boolean r4 = c()
            if (r4 == 0) goto L80
        L41:
            boolean r4 = com.apple.android.music.utils.C4153i.z()
            p202ja.L0.g(r4)
            goto L80
        L49:
            boolean r4 = p202ja.L0.e()
            if (r4 == 0) goto L80
            boolean r4 = c()
            if (r4 == 0) goto L80
            p202ja.L0.g(r0)
            goto L80
        L59:
            Ma.b$a r4 = Ma.b.a.valueOf(r4)     // Catch: java.lang.Throwable -> L5e
            goto L63
        L5e:
            r4 = move-exception
            ai.q$a r4 = p020ai.r.a(r4)
        L63:
            boolean r3 = r4 instanceof ai.q.a
            if (r3 == 0) goto L68
            goto L69
        L68:
            r1 = r4
        L69:
            Ma.b$a r1 = (Ma.b.a) r1
            if (r1 == 0) goto L76
            Ma.b$a r4 = Ma.b.a.ALLOW
            if (r1 != r4) goto L72
            r2 = r0
        L72:
            p202ja.L0.g(r2)
            goto L80
        L76:
            c()
            boolean r4 = c()
            p202ja.L0.g(r4)
        L80:
            boolean r4 = c()
            return r4
    }

    public static final boolean c() {
            ai.t r0 = p202ja.L0.f60523r
            java.lang.Object r0 = r0.getValue()
            Qj.x0 r0 = (Qj.x0) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L21
            int r0 = com.apple.android.music.utils.C4153i.i()
            r1 = 2
            if (r0 != r1) goto L1c
            goto L21
        L1c:
            boolean r0 = a()
            return r0
        L21:
            boolean r0 = a()
            ja.E0 r1 = p202ja.L0.a()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            O2.e$a<java.lang.Boolean> r2 = p202ja.L0.f60509c
            java.lang.Object r0 = r1.d(r2, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public static final void d(boolean r2) {
            java.util.concurrent.atomic.AtomicReference<java.lang.Boolean> r0 = p202ja.U.f60579a
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r2)
            r0.set(r1)
            ja.L0 r0 = p202ja.L0.f60507a
            ja.E0 r0 = p202ja.L0.a()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            O2.e$a<java.lang.Boolean> r1 = p202ja.L0.f60519n
            r0.h(r1, r2)
            return
    }
}
