package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f45641b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.ref.WeakReference<android.content.Context> f45642a;

    static {
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.navigation.deeplink.z> r1 = com.apple.android.music.navigation.deeplink.z.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public z(android.content.Context r2) {
            r1 = this;
            r1.<init>()
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.f45642a = r0
            return
    }

    public static final android.net.Uri a(com.apple.android.music.navigation.deeplink.z r7, java.lang.String r8) {
            r7 = 0
            if (r8 == 0) goto Lf5
            int r0 = r8.length()
            if (r0 != 0) goto Lb
            goto Lf5
        Lb:
            ja.c r0 = p202ja.C5107c.f60731a
            r0.getClass()
            ja.E0 r0 = p202ja.C5107c.f()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60750m
            r0.h(r2, r1)
            java.lang.String r0 = "&"
            java.lang.String[] r1 = new java.lang.String[]{r0}
            r2 = 6
            java.util.List r8 = Gj.A.a0(r8, r1, r2)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r8, r2)
            r1.<init>(r2)
            java.util.Iterator r8 = r8.iterator()
        L37:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto L4d
            java.lang.Object r2 = r8.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "UTF-8"
            java.lang.String r2 = java.net.URLDecoder.decode(r2, r3)     // Catch: java.io.UnsupportedEncodingException -> L49
        L49:
            r1.add(r2)
            goto L37
        L4d:
            r4 = 0
            r6 = 62
            java.lang.String r2 = "&"
            r3 = 0
            r5 = 0
            java.lang.String r8 = p042bi.v.j0(r1, r2, r3, r4, r5, r6)
            java.util.Iterator r2 = r1.iterator()
        L5c:
            boolean r3 = r2.hasNext()
            r4 = 0
            java.lang.String r5 = "apple_link_success="
            if (r3 == 0) goto L73
            java.lang.Object r3 = r2.next()
            r6 = r3
            java.lang.String r6 = (java.lang.String) r6
            boolean r6 = Gj.w.E(r6, r5, r4)
            if (r6 == 0) goto L5c
            goto L74
        L73:
            r3 = r7
        L74:
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L7a
            r2 = r7
            goto L88
        L7a:
            java.lang.String r2 = Gj.A.V(r3, r5)
            java.lang.String r3 = "true"
            boolean r2 = r2.equalsIgnoreCase(r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
        L88:
            if (r2 == 0) goto L98
            ja.a1 r3 = p202ja.a1.f60659a
            r3.getClass()
            ja.E0 r3 = p202ja.a1.j()
            O2.e$a<java.lang.Boolean> r5 = p202ja.a1.f60668j
            r3.h(r5, r2)
        L98:
            java.lang.String r2 = "utm_source"
            boolean r3 = Gj.A.F(r8, r2, r4)
            if (r3 == 0) goto Le3
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.util.Iterator r1 = r1.iterator()
        La9:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Ldf
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            boolean r5 = Gj.A.F(r3, r2, r4)
            if (r5 == 0) goto Lc7
            java.lang.String r5 = "utm_source="
            java.lang.String r6 = ""
            java.lang.String r3 = Gj.w.B(r3, r5, r6)
            r8.append(r3)
            goto La9
        Lc7:
            java.lang.String r5 = "utm"
            boolean r5 = Gj.A.F(r3, r5, r4)
            if (r5 != 0) goto La9
            java.lang.String r5 = "="
            boolean r5 = Gj.A.F(r3, r5, r4)
            if (r5 == 0) goto Ldb
            java.lang.String r3 = r0.concat(r3)
        Ldb:
            r8.append(r3)
            goto La9
        Ldf:
            java.lang.String r8 = r8.toString()
        Le3:
            int r0 = r8.length()
            if (r0 != 0) goto Lea
            goto Lf5
        Lea:
            android.net.Uri r8 = android.net.Uri.parse(r8)
            java.lang.String r0 = r8.getScheme()
            if (r0 == 0) goto Lf5
            r7 = r8
        Lf5:
            return r7
    }
}
