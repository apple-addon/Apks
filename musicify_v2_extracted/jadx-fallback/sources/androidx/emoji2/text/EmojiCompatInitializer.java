package androidx.emoji2.text;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements p376s5.b<java.lang.Boolean> {

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends androidx.emoji2.text.c.AbstractC0355c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements androidx.emoji2.text.c.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f30816a;

        public b(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                android.content.Context r1 = r1.getApplicationContext()
                r0.f30816a = r1
                return
        }

        @Override // androidx.emoji2.text.c.g
        public final void a(androidx.emoji2.text.c.h r9) {
                r8 = this;
                R2.a r7 = new R2.a
                java.lang.String r0 = "EmojiCompatInitializer"
                r7.<init>(r0)
                java.util.concurrent.ThreadPoolExecutor r0 = new java.util.concurrent.ThreadPoolExecutor
                java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS
                java.util.concurrent.LinkedBlockingDeque r6 = new java.util.concurrent.LinkedBlockingDeque
                r6.<init>()
                r3 = 15
                r1 = 0
                r2 = 1
                r0.<init>(r1, r2, r3, r5, r6, r7)
                r1 = 1
                r0.allowCoreThreadTimeOut(r1)
                R2.e r1 = new R2.e
                r2 = 0
                r1.<init>(r8, r9, r0, r2)
                r0.execute(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements java.lang.Runnable {
        @Override // java.lang.Runnable
        public final void run() {
                r0 = this;
                java.lang.String r0 = "EmojiCompat.EmojiCompatInitializer.run"
                android.os.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> L16
                boolean r0 = androidx.emoji2.text.c.d()     // Catch: java.lang.Throwable -> L16
                if (r0 == 0) goto L12
                androidx.emoji2.text.c r0 = androidx.emoji2.text.c.a()     // Catch: java.lang.Throwable -> L16
                r0.e()     // Catch: java.lang.Throwable -> L16
            L12:
                android.os.Trace.endSection()
                return
            L16:
                r0 = move-exception
                android.os.Trace.endSection()
                throw r0
        }
    }

    public EmojiCompatInitializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p376s5.b
    public final java.util.List<java.lang.Class<? extends p376s5.b<?>>> a() {
            r0 = this;
            java.lang.Class<androidx.lifecycle.ProcessLifecycleInitializer> r0 = androidx.lifecycle.ProcessLifecycleInitializer.class
            java.util.List r0 = java.util.Collections.singletonList(r0)
            return r0
    }

    @Override // p376s5.b
    public final java.lang.Boolean b(android.content.Context r4) {
            r3 = this;
            androidx.emoji2.text.EmojiCompatInitializer$a r0 = new androidx.emoji2.text.EmojiCompatInitializer$a
            androidx.emoji2.text.EmojiCompatInitializer$b r1 = new androidx.emoji2.text.EmojiCompatInitializer$b
            r1.<init>(r4)
            r0.<init>(r1)
            r1 = 1
            r0.f30833b = r1
            androidx.emoji2.text.c r1 = androidx.emoji2.text.c.f30819k
            if (r1 != 0) goto L26
            java.lang.Object r1 = androidx.emoji2.text.c.f30818j
            monitor-enter(r1)
            androidx.emoji2.text.c r2 = androidx.emoji2.text.c.f30819k     // Catch: java.lang.Throwable -> L20
            if (r2 != 0) goto L22
            androidx.emoji2.text.c r2 = new androidx.emoji2.text.c     // Catch: java.lang.Throwable -> L20
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L20
            androidx.emoji2.text.c.f30819k = r2     // Catch: java.lang.Throwable -> L20
            goto L22
        L20:
            r3 = move-exception
            goto L24
        L22:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            goto L26
        L24:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            throw r3
        L26:
            s5.a r4 = p376s5.a.c(r4)
            java.lang.Class<androidx.lifecycle.ProcessLifecycleInitializer> r0 = androidx.lifecycle.ProcessLifecycleInitializer.class
            r4.getClass()
            java.lang.Object r1 = p376s5.a.f75228e
            monitor-enter(r1)
            java.util.HashMap r2 = r4.f75229a     // Catch: java.lang.Throwable -> L44
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> L44
            if (r2 != 0) goto L46
            java.util.HashSet r2 = new java.util.HashSet     // Catch: java.lang.Throwable -> L44
            r2.<init>()     // Catch: java.lang.Throwable -> L44
            java.lang.Object r2 = r4.b(r0, r2)     // Catch: java.lang.Throwable -> L44
            goto L46
        L44:
            r3 = move-exception
            goto L58
        L46:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L44
            androidx.lifecycle.C r2 = (androidx.lifecycle.C) r2
            androidx.lifecycle.u r4 = r2.getLifecycle()
            R2.d r0 = new R2.d
            r0.<init>(r3, r4)
            r4.a(r0)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            return r3
        L58:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L44
            throw r3
    }
}
