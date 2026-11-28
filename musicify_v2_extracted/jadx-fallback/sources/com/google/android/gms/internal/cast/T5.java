package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class T5<V> extends com.google.android.gms.internal.cast.AbstractC4362b1 implements Zf.q<V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.lang.Object f52992e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.C4359a6 f52993f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f52994g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.android.gms.internal.cast.L5 f52995h = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile java.lang.Object f52996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile com.google.android.gms.internal.cast.I5 f52997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile com.google.android.gms.internal.cast.S5 f52998d;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.android.gms.internal.cast.T5.f52992e = r0
            com.google.android.gms.internal.cast.a6 r0 = new com.google.android.gms.internal.cast.a6
            r0.<init>()
            com.google.android.gms.internal.cast.T5.f52993f = r0
            java.lang.String r0 = "guava.concurrent.generate_cancellation_cause"
            java.lang.String r1 = "false"
            java.lang.String r0 = java.lang.System.getProperty(r0, r1)     // Catch: java.lang.SecurityException -> L1b
            boolean r0 = java.lang.Boolean.parseBoolean(r0)     // Catch: java.lang.SecurityException -> L1b
            goto L1c
        L1b:
            r0 = 0
        L1c:
            com.google.android.gms.internal.cast.T5.f52994g = r0
            java.lang.String r0 = "java.runtime.name"
            java.lang.String r1 = ""
            java.lang.String r0 = java.lang.System.getProperty(r0, r1)
            r1 = 0
            if (r0 == 0) goto L40
            java.lang.String r2 = "Android"
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L32
            goto L40
        L32:
            com.google.android.gms.internal.cast.M5 r0 = new com.google.android.gms.internal.cast.M5     // Catch: java.lang.NoClassDefFoundError -> L3a
            r0.<init>()     // Catch: java.lang.NoClassDefFoundError -> L3a
        L37:
            r6 = r1
            r12 = r6
            goto L5c
        L3a:
            com.google.android.gms.internal.cast.N5 r0 = new com.google.android.gms.internal.cast.N5
            r0.<init>()
            goto L37
        L40:
            com.google.android.gms.internal.cast.R5 r0 = new com.google.android.gms.internal.cast.R5     // Catch: java.lang.Throwable -> L48
            r0.<init>()     // Catch: java.lang.Throwable -> L48
            goto L37
        L46:
            r2 = r0
            goto L4a
        L48:
            r0 = move-exception
            goto L46
        L4a:
            com.google.android.gms.internal.cast.M5 r0 = new com.google.android.gms.internal.cast.M5     // Catch: java.lang.Throwable -> L54
            r0.<init>()     // Catch: java.lang.Throwable -> L54
        L4f:
            r6 = r1
            r12 = r2
            goto L5c
        L52:
            r1 = r0
            goto L56
        L54:
            r0 = move-exception
            goto L52
        L56:
            com.google.android.gms.internal.cast.N5 r0 = new com.google.android.gms.internal.cast.N5
            r0.<init>()
            goto L4f
        L5c:
            com.google.android.gms.internal.cast.T5.f52995h = r0
            if (r6 == 0) goto L7f
            com.google.android.gms.internal.cast.a6 r0 = com.google.android.gms.internal.cast.T5.f52993f
            java.util.logging.Logger r7 = r0.a()
            java.util.logging.Level r2 = java.util.logging.Level.SEVERE
            java.lang.String r11 = "UnsafeAtomicHelper is broken!"
            java.lang.String r9 = "com.google.common.util.concurrent.AbstractFutureState"
            java.lang.String r10 = "<clinit>"
            r8 = r2
            r7.logp(r8, r9, r10, r11, r12)
            java.util.logging.Logger r1 = r0.a()
            java.lang.String r5 = "AtomicReferenceFieldUpdaterAtomicHelper is broken!"
            java.lang.String r3 = "com.google.common.util.concurrent.AbstractFutureState"
            java.lang.String r4 = "<clinit>"
            r1.logp(r2, r3, r4, r5, r6)
        L7f:
            return
    }

    public T5() {
            r1 = this;
            r0 = 1
            r1.<init>(r0)
            return
    }

    public final void a(com.google.android.gms.internal.cast.S5 r5) {
            r4 = this;
            r0 = 0
            r5.f52987a = r0
        L3:
            com.google.android.gms.internal.cast.S5 r5 = r4.f52998d
            com.google.android.gms.internal.cast.S5 r1 = com.google.android.gms.internal.cast.S5.f52986c
            if (r5 == r1) goto L28
            r1 = r0
        La:
            if (r5 == 0) goto L28
            com.google.android.gms.internal.cast.S5 r2 = r5.f52988b
            java.lang.Thread r3 = r5.f52987a
            if (r3 == 0) goto L14
            r1 = r5
            goto L26
        L14:
            if (r1 == 0) goto L1d
            r1.f52988b = r2
            java.lang.Thread r5 = r1.f52987a
            if (r5 != 0) goto L26
            goto L3
        L1d:
            com.google.android.gms.internal.cast.L5 r3 = com.google.android.gms.internal.cast.T5.f52995h
            boolean r5 = r3.c(r4, r5, r2)
            if (r5 != 0) goto L26
            goto L3
        L26:
            r5 = r2
            goto La
        L28:
            return
    }
}
