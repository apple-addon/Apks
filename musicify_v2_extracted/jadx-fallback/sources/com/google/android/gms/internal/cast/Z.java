package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z extends com.google.android.gms.internal.cast.M {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p146ge.C4993b f53037m = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final N4.m f53038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p060ce.C3203c f53039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.HashMap f53040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4377d0 f53041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f53042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f53043k;
    public boolean l;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "MediaRouterProxy"
            r0.<init>(r2, r1)
            com.google.android.gms.internal.cast.Z.f53037m = r0
            return
    }

    public Z(android.content.Context r4, N4.m r5, p060ce.C3203c r6, p146ge.B r7) {
            r3 = this;
            java.lang.String r0 = "com.google.android.gms.cast.framework.internal.IMediaRouter"
            r3.<init>(r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r3.f53040h = r0
            r3.f53038f = r5
            r3.f53039g = r6
            int r5 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r5 >= r0) goto L17
            return
        L17:
            r5 = 0
            java.lang.Object[] r0 = new java.lang.Object[r5]
            ge.b r1 = com.google.android.gms.internal.cast.Z.f53037m
            java.lang.String r2 = "Set up MediaRouterParams based on module flag and CastOptions for Android T or above"
            r1.a(r2, r0)
            com.google.android.gms.internal.cast.d0 r0 = new com.google.android.gms.internal.cast.d0
            r0.<init>(r6)
            r3.f53041i = r0
            android.content.Intent r6 = new android.content.Intent
            java.lang.Class<androidx.mediarouter.media.MediaTransferReceiver> r0 = androidx.mediarouter.media.MediaTransferReceiver.class
            r6.<init>(r4, r0)
            java.lang.String r0 = r4.getPackageName()
            r6.setPackage(r0)
            android.content.pm.PackageManager r4 = r4.getPackageManager()
            java.util.List r4 = r4.queryBroadcastReceivers(r6, r5)
            boolean r4 = r4.isEmpty()
            r5 = 1
            r4 = r4 ^ r5
            r3.f53042j = r4
            r3.f53043k = r5
            java.lang.String r4 = "com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            Ve.F r4 = r7.e(r4)
            Ak.s r5 = new Ak.s
            r5.<init>(r3)
            r4.b(r5)
            return
    }

    public final boolean A() {
            r1 = this;
            boolean r0 = r1.f53042j
            if (r0 == 0) goto L12
            boolean r0 = r1.f53043k
            if (r0 == 0) goto L12
            ce.c r1 = r1.f53039g
            if (r1 == 0) goto L12
            boolean r1 = r1.f37255y
            if (r1 == 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    public final void M3(N4.l r4, int r5) {
            r3 = this;
            java.util.HashMap r0 = r3.f53040h
            java.lang.Object r0 = r0.get(r4)
            java.util.Set r0 = (java.util.Set) r0
            if (r0 != 0) goto Lb
            goto L21
        Lb:
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r0.next()
            N4.m$a r1 = (N4.m.a) r1
            N4.m r2 = r3.f53038f
            r2.a(r4, r1, r5)
            goto Lf
        L21:
            return
    }

    public final void N3(N4.l r3) {
            r2 = this;
            java.util.HashMap r0 = r2.f53040h
            java.lang.Object r3 = r0.get(r3)
            java.util.Set r3 = (java.util.Set) r3
            if (r3 != 0) goto Lb
            goto L21
        Lb:
            java.util.Iterator r3 = r3.iterator()
        Lf:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L21
            java.lang.Object r0 = r3.next()
            N4.m$a r0 = (N4.m.a) r0
            N4.m r1 = r2.f53038f
            r1.j(r0)
            goto Lf
        L21:
            return
    }

    public final void j1(android.support.v4.media.session.MediaSessionCompat r2) {
            r1 = this;
            N4.m r1 = r1.f53038f
            r1.getClass()
            N4.m.b()
            N4.a r1 = N4.m.c()
            r1.f12715E = r2
            if (r2 == 0) goto L16
            N4.a$c r0 = new N4.a$c
            r0.<init>(r1, r2)
            goto L17
        L16:
            r0 = 0
        L17:
            N4.a$c r2 = r1.f12714D
            if (r2 == 0) goto L1e
            r2.a()
        L1e:
            r1.f12714D = r0
            if (r0 == 0) goto L25
            r1.o()
        L25:
            return
    }
}
