package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends wk.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final wk.z f82397e = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wk.z f82398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wk.l f82399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashMap f82400d;

    static {
            java.lang.String r0 = wk.z.f82455b
            java.lang.String r0 = "/"
            wk.z r0 = wk.z.a.a(r0)
            wk.K.f82397e = r0
            return
    }

    public K(wk.z r2, wk.l r3, java.util.LinkedHashMap r4) {
            r1 = this;
            java.lang.String r0 = "fileSystem"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f82398b = r2
            r1.f82399c = r3
            r1.f82400d = r4
            return
    }

    @Override // wk.l
    public final void a(wk.z r1) {
            r0 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.g(r1, r0)
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "zip file systems are read-only"
            r0.<init>(r1)
            throw r0
    }

    @Override // wk.l
    public final java.util.List<wk.z> d(wk.z r3) {
            r2 = this;
            java.lang.String r0 = "dir"
            kotlin.jvm.internal.l.g(r3, r0)
            wk.z r0 = wk.K.f82397e
            r0.getClass()
            r1 = 1
            wk.z r0 = xk.c.b(r0, r3, r1)
            java.util.LinkedHashMap r2 = r2.f82400d
            java.lang.Object r2 = r2.get(r0)
            xk.h r2 = (xk.h) r2
            if (r2 == 0) goto L20
            java.util.ArrayList r2 = r2.f84163h
            java.util.List r2 = p042bi.v.M0(r2)
            return r2
        L20:
            java.io.IOException r2 = new java.io.IOException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "not a directory: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    @Override // wk.l
    public final wk.C6721k f(wk.z r11) {
            r10 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.g(r11, r0)
            wk.z r0 = wk.K.f82397e
            r0.getClass()
            r1 = 1
            wk.z r11 = xk.c.b(r0, r11, r1)
            java.util.LinkedHashMap r0 = r10.f82400d
            java.lang.Object r11 = r0.get(r11)
            xk.h r11 = (xk.h) r11
            r1 = 0
            if (r11 != 0) goto L1b
            return r1
        L1b:
            wk.k r2 = new wk.k
            boolean r4 = r11.f84157b
            r3 = r4 ^ 1
            if (r4 == 0) goto L25
            r6 = r1
            goto L2c
        L25:
            long r5 = r11.f84159d
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            r6 = r0
        L2c:
            java.lang.Long r8 = r11.f84161f
            r9 = 0
            r5 = 0
            r7 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            long r3 = r11.f84162g
            r5 = -1
            int r11 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r11 != 0) goto L3d
            return r2
        L3d:
            wk.l r11 = r10.f82399c
            wk.z r10 = r10.f82398b
            wk.j r10 = r11.g(r10)
            wk.j$a r11 = r10.i(r3)     // Catch: java.lang.Throwable -> L75
            wk.C r11 = wk.v.b(r11)     // Catch: java.lang.Throwable -> L75
            wk.k r2 = xk.l.e(r11, r2)     // Catch: java.lang.Throwable -> L5c
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Throwable -> L5c
            r11.close()     // Catch: java.lang.Throwable -> L59
            r11 = r1
            goto L69
        L59:
            r0 = move-exception
            r11 = r0
            goto L69
        L5c:
            r0 = move-exception
            r2 = r0
            r11.close()     // Catch: java.lang.Throwable -> L62
            goto L67
        L62:
            r0 = move-exception
            r11 = r0
            L0.a.g(r2, r11)     // Catch: java.lang.Throwable -> L75
        L67:
            r11 = r2
            r2 = r1
        L69:
            if (r11 != 0) goto L78
            kotlin.jvm.internal.l.d(r2)     // Catch: java.lang.Throwable -> L75
            r10.close()     // Catch: java.lang.Throwable -> L72
            goto L86
        L72:
            r0 = move-exception
            r1 = r0
            goto L86
        L75:
            r0 = move-exception
            r11 = r0
            goto L79
        L78:
            throw r11     // Catch: java.lang.Throwable -> L75
        L79:
            if (r10 == 0) goto L84
            r10.close()     // Catch: java.lang.Throwable -> L7f
            goto L84
        L7f:
            r0 = move-exception
            r10 = r0
            L0.a.g(r11, r10)
        L84:
            r2 = r1
            r1 = r11
        L86:
            if (r1 != 0) goto L8c
            kotlin.jvm.internal.l.d(r2)
            return r2
        L8c:
            throw r1
    }

    @Override // wk.l
    public final wk.AbstractC6720j g(wk.z r1) {
            r0 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "not implemented yet!"
            r0.<init>(r1)
            throw r0
    }

    @Override // wk.l
    public final wk.G h(wk.z r1) {
            r0 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.l.g(r1, r0)
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "zip file systems are read-only"
            r0.<init>(r1)
            throw r0
    }

    @Override // wk.l
    public final wk.I i(wk.z r8) throws java.io.IOException {
            r7 = this;
            java.lang.String r0 = "file"
            kotlin.jvm.internal.l.g(r8, r0)
            wk.z r0 = wk.K.f82397e
            r0.getClass()
            r1 = 1
            wk.z r0 = xk.c.b(r0, r8, r1)
            java.util.LinkedHashMap r2 = r7.f82400d
            java.lang.Object r0 = r2.get(r0)
            xk.h r0 = (xk.h) r0
            if (r0 == 0) goto L72
            wk.l r8 = r7.f82399c
            wk.z r7 = r7.f82398b
            wk.j r7 = r8.g(r7)
            r8 = 0
            long r2 = r0.f84162g     // Catch: java.lang.Throwable -> L33
            wk.j$a r2 = r7.i(r2)     // Catch: java.lang.Throwable -> L33
            wk.C r2 = wk.v.b(r2)     // Catch: java.lang.Throwable -> L33
            r7.close()     // Catch: java.lang.Throwable -> L31
            r7 = r8
            goto L40
        L31:
            r7 = move-exception
            goto L40
        L33:
            r2 = move-exception
            if (r7 == 0) goto L3e
            r7.close()     // Catch: java.lang.Throwable -> L3a
            goto L3e
        L3a:
            r7 = move-exception
            L0.a.g(r2, r7)
        L3e:
            r7 = r2
            r2 = r8
        L40:
            if (r7 != 0) goto L71
            kotlin.jvm.internal.l.d(r2)
            xk.l.e(r2, r8)
            int r7 = r0.f84160e
            long r3 = r0.f84159d
            if (r7 != 0) goto L54
            xk.e r7 = new xk.e
            r7.<init>(r2, r3, r1)
            goto L70
        L54:
            wk.q r7 = new wk.q
            xk.e r8 = new xk.e
            long r5 = r0.f84158c
            r8.<init>(r2, r5, r1)
            java.util.zip.Inflater r0 = new java.util.zip.Inflater
            r0.<init>(r1)
            wk.C r8 = wk.v.b(r8)
            r7.<init>(r8, r0)
            xk.e r8 = new xk.e
            r0 = 0
            r8.<init>(r7, r3, r0)
            r7 = r8
        L70:
            return r7
        L71:
            throw r7
        L72:
            java.io.FileNotFoundException r7 = new java.io.FileNotFoundException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "no such file: "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
    }
}
