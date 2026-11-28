package com.apple.android.music.storeapi.api;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ModelDiscoveryApi {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/storeapi/api/ModelDiscoveryApi$AMDJob;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AMDJob extends androidx.work.Worker {
        public AMDJob(android.content.Context r2, androidx.work.WorkerParameters r3) {
                r1 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "workerParams"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>(r2, r3)
                return
        }

        @Override // androidx.work.Worker
        public final androidx.work.c.a doWork() {
                r1 = this;
                java.util.concurrent.CountDownLatch r1 = new java.util.concurrent.CountDownLatch
                r0 = 1
                r1.<init>(r0)
                com.apple.android.music.storeapi.api.ModelDiscoveryApi r0 = Qd.b.g()
                r0.a()
                r1.await()
                androidx.work.c$a$c r1 = new androidx.work.c$a$c
                r1.<init>()
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                if (r0 != r1) goto L4
                r0 = 1
                return r0
            L4:
                boolean r0 = r1 instanceof com.apple.android.music.storeapi.api.ModelDiscoveryApi.a
                if (r0 != 0) goto La
                r0 = 0
                return r0
            La:
                com.apple.android.music.storeapi.api.ModelDiscoveryApi$a r1 = (com.apple.android.music.storeapi.api.ModelDiscoveryApi.a) r1
                r1.getClass()
                r0 = 0
                throw r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public final java.lang.String toString() {
                r0 = this;
                r0 = 0
                throw r0
        }
    }

    public ModelDiscoveryApi() {
            r16 = this;
            r16.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            lb.a r0 = Oc.c.h()
            Ck.b0 r0 = r0.a()
            java.lang.Object r0 = r0.f2301a
            android.content.Context r0 = (android.content.Context) r0
            N5.Z r1 = N5.Z.f(r0)
            java.lang.String r2 = "getInstance(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Class<com.apple.android.music.storeapi.api.ModelDiscoveryApi$AMDJob> r3 = com.apple.android.music.storeapi.api.ModelDiscoveryApi.AMDJob.class
            java.lang.String r4 = r3.getSimpleName()
            r1.c(r4)
            r16.a()
            androidx.work.impl.utils.h r1 = new androidx.work.impl.utils.h
            M5.s r1 = M5.s.NOT_REQUIRED
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            M5.s r6 = M5.s.UNMETERED
            java.lang.String r4 = "networkType"
            kotlin.jvm.internal.l.g(r6, r4)
            androidx.work.impl.utils.h r5 = new androidx.work.impl.utils.h
            r4 = 0
            r5.<init>(r4)
            java.util.Set r15 = p042bi.v.R0(r1)
            M5.e r4 = new M5.e
            r9 = 0
            r10 = 0
            r7 = 1
            r8 = 0
            r11 = -1
            r13 = r11
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r13, r15)
            M5.B$a r1 = new M5.B$a
            r5 = 1
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.DAYS
            r1.<init>(r3, r5, r7)
            U5.z r5 = r1.f12244b
            r5.f22178j = r4
            java.lang.String r4 = r3.getSimpleName()
            java.util.Set<java.lang.String> r5 = r1.f12245c
            r5.add(r4)
            M5.E r1 = r1.a()
            M5.B r1 = (M5.B) r1
            N5.Z r0 = N5.Z.f(r0)
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r2 = r3.getSimpleName()
            M5.i r3 = M5.EnumC1649i.KEEP
            r0.d(r2, r3, r1)
            return
    }

    public final void a() {
            r2 = this;
            com.apple.android.music.storeapi.api.ModelDiscoveryApi$a r2 = r2.b()
            r0 = 0
            if (r2 != 0) goto L35
            lb.a r2 = Oc.c.h()
            r2.a()
            java.lang.Class<nb.c> r2 = p280nb.c.class
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            vi.d r2 = r1.b(r2)
            monitor-enter(r2)
            nb.c r1 = com.google.android.gms.internal.measurement.C4625j2.f53786d     // Catch: java.lang.Throwable -> L23
            if (r1 != 0) goto L25
            nb.c r1 = new nb.c     // Catch: java.lang.Throwable -> L23
            r1.<init>()     // Catch: java.lang.Throwable -> L23
            com.google.android.gms.internal.measurement.C4625j2.f53786d = r1     // Catch: java.lang.Throwable -> L23
            goto L25
        L23:
            r0 = move-exception
            goto L33
        L25:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)
            nb.c r2 = com.google.android.gms.internal.measurement.C4625j2.f53786d
            if (r2 == 0) goto L2d
            return
        L2d:
            java.lang.String r2 = "sStoreClientConnectorTempInstance"
            kotlin.jvm.internal.l.m(r2)
            throw r0
        L33:
            monitor-exit(r2)
            throw r0
        L35:
            throw r0
    }

    public final com.apple.android.music.storeapi.api.ModelDiscoveryApi.a b() {
            r6 = this;
            java.lang.String r6 = "Content: "
            lb.a r0 = Oc.c.h()
            Ck.b0 r0 = r0.a()
            java.lang.Object r0 = r0.f2301a
            android.content.Context r0 = (android.content.Context) r0
            java.io.File r1 = new java.io.File
            java.io.File r0 = r0.getFilesDir()
            java.lang.String r2 = "va_model.ptl"
            r1.<init>(r0, r2)
            boolean r0 = r1.exists()
            r1 = 0
            if (r0 != 0) goto L21
            return r1
        L21:
            lb.a r0 = Oc.c.h()
            java.io.File r0 = r0.i()
            java.io.File r2 = new java.io.File
            java.lang.Class<com.apple.android.music.storeapi.api.ModelDiscoveryApi$a> r3 = com.apple.android.music.storeapi.api.ModelDiscoveryApi.a.class
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            vi.d r3 = r4.b(r3)
            java.lang.String r3 = r3.i()
            if (r3 != 0) goto L3b
            java.lang.String r3 = "unknown"
        L3b:
            java.lang.String r4 = ".json"
            java.lang.String r3 = r3.concat(r4)
            r2.<init>(r0, r3)
            jb.n r0 = p203jb.n.f61073a
            r0.getClass()
            r2.getAbsolutePath()
            java.lang.Class<com.apple.android.music.storeapi.api.ModelDiscoveryApi$a> r0 = com.apple.android.music.storeapi.api.ModelDiscoveryApi.a.class
            monitor-enter(r0)
            boolean r3 = r2.exists()     // Catch: java.lang.Throwable -> L5a
            if (r3 != 0) goto L5c
            r2.getAbsolutePath()     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r0)
            goto L81
        L5a:
            r6 = move-exception
            goto Lb9
        L5c:
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> Lab
            java.lang.String r4 = "UTF_8"
            kotlin.jvm.internal.l.f(r3, r4)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> Lab
            java.lang.String r3 = li.d.j(r2, r3)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> Lab
            int r4 = r3.length()     // Catch: java.lang.Throwable -> L5a
            if (r4 != 0) goto L72
            r2.getAbsolutePath()     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r0)
            goto L81
        L72:
            com.google.gson.Gson r4 = p203jb.n.c()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L84
            java.lang.Class<com.apple.android.music.storeapi.api.ModelDiscoveryApi$a> r5 = com.apple.android.music.storeapi.api.ModelDiscoveryApi.a.class
            java.lang.Object r6 = r4.fromJson(r3, r5)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L84
            if (r6 != 0) goto L7f
            goto L80
        L7f:
            r1 = r6
        L80:
            monitor-exit(r0)
        L81:
            com.apple.android.music.storeapi.api.ModelDiscoveryApi$a r1 = (com.apple.android.music.storeapi.api.ModelDiscoveryApi.a) r1
            return r1
        L84:
            r1 = move-exception
            jb.n r4 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L5a
            java.lang.String r5 = "Failed to parse JSON"
            r4.getClass()     // Catch: java.lang.Throwable -> L5a
            r4 = 1
            p203jb.n.d(r5, r1, r2, r4, r3)     // Catch: java.lang.Throwable -> L5a
            java.lang.RuntimeException r4 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r6.concat(r3)     // Catch: java.lang.Throwable -> L5a
            r4.<init>(r6, r1)     // Catch: java.lang.Throwable -> L5a
            com.google.firebase.crashlytics.FirebaseCrashlytics r6 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> L5a
            r6.recordException(r4)     // Catch: java.lang.Throwable -> L5a
            com.google.firebase.crashlytics.FirebaseCrashlytics r6 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()     // Catch: java.lang.Throwable -> L5a
            r6.sendUnsentReports()     // Catch: java.lang.Throwable -> L5a
            E.a.e(r2)     // Catch: java.lang.Throwable -> L5a
            throw r1     // Catch: java.lang.Throwable -> L5a
        Lab:
            r6 = move-exception
            jb.n r1 = p203jb.n.f61073a     // Catch: java.lang.Throwable -> L5a
            java.lang.String r3 = "Failed to read preferences file"
            r4 = 24
            p203jb.n.e(r1, r3, r6, r2, r4)     // Catch: java.lang.Throwable -> L5a
            E.a.e(r2)     // Catch: java.lang.Throwable -> L5a
            throw r6     // Catch: java.lang.Throwable -> L5a
        Lb9:
            monitor-exit(r0)
            throw r6
    }
}
