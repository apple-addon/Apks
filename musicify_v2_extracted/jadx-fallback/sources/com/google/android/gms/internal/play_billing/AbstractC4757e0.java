package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4757e0<V> extends com.google.android.gms.internal.play_billing.AbstractC4816t0 implements com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0<V> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.Object f54093d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.C4797o0 f54094e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f54095f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.gms.internal.play_billing.Z f54096g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile java.lang.Object f54097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile com.google.android.gms.internal.play_billing.W f54098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile com.google.android.gms.internal.play_billing.C4753d0 f54099c;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            com.google.android.gms.internal.play_billing.AbstractC4757e0.f54093d = r0
            com.google.android.gms.internal.play_billing.o0 r0 = new com.google.android.gms.internal.play_billing.o0
            java.lang.Class<com.google.android.gms.internal.play_billing.Y> r1 = com.google.android.gms.internal.play_billing.Y.class
            r0.<init>(r1)
            com.google.android.gms.internal.play_billing.AbstractC4757e0.f54094e = r0
            java.lang.String r0 = "guava.concurrent.generate_cancellation_cause"
            java.lang.String r1 = "false"
            java.lang.String r0 = java.lang.System.getProperty(r0, r1)     // Catch: java.lang.SecurityException -> L1d
            boolean r0 = java.lang.Boolean.parseBoolean(r0)     // Catch: java.lang.SecurityException -> L1d
            goto L1e
        L1d:
            r0 = 0
        L1e:
            com.google.android.gms.internal.play_billing.AbstractC4757e0.f54095f = r0
            java.lang.String r0 = "java.runtime.name"
            java.lang.String r1 = ""
            java.lang.String r0 = java.lang.System.getProperty(r0, r1)
            r1 = 0
            if (r0 == 0) goto L42
            java.lang.String r2 = "Android"
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L34
            goto L42
        L34:
            com.google.android.gms.internal.play_billing.a0 r0 = new com.google.android.gms.internal.play_billing.a0     // Catch: java.lang.NoClassDefFoundError -> L3c
            r0.<init>()     // Catch: java.lang.NoClassDefFoundError -> L3c
        L39:
            r6 = r1
            r12 = r6
            goto L5e
        L3c:
            com.google.android.gms.internal.play_billing.b0 r0 = new com.google.android.gms.internal.play_billing.b0
            r0.<init>()
            goto L39
        L42:
            com.google.android.gms.internal.play_billing.c0 r0 = new com.google.android.gms.internal.play_billing.c0     // Catch: java.lang.Throwable -> L4a
            r0.<init>()     // Catch: java.lang.Throwable -> L4a
            goto L39
        L48:
            r2 = r0
            goto L4c
        L4a:
            r0 = move-exception
            goto L48
        L4c:
            com.google.android.gms.internal.play_billing.a0 r0 = new com.google.android.gms.internal.play_billing.a0     // Catch: java.lang.Throwable -> L56
            r0.<init>()     // Catch: java.lang.Throwable -> L56
        L51:
            r6 = r1
            r12 = r2
            goto L5e
        L54:
            r1 = r0
            goto L58
        L56:
            r0 = move-exception
            goto L54
        L58:
            com.google.android.gms.internal.play_billing.b0 r0 = new com.google.android.gms.internal.play_billing.b0
            r0.<init>()
            goto L51
        L5e:
            com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g = r0
            if (r6 == 0) goto L81
            com.google.android.gms.internal.play_billing.o0 r0 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54094e
            java.util.logging.Logger r7 = r0.a()
            java.util.logging.Level r2 = java.util.logging.Level.SEVERE
            java.lang.String r10 = "<clinit>"
            java.lang.String r11 = "UnsafeAtomicHelper is broken!"
            java.lang.String r9 = "com.google.common.util.concurrent.AbstractFutureState"
            r8 = r2
            r7.logp(r8, r9, r10, r11, r12)
            java.util.logging.Logger r1 = r0.a()
            java.lang.String r4 = "<clinit>"
            java.lang.String r5 = "AtomicReferenceFieldUpdaterAtomicHelper is broken!"
            java.lang.String r3 = "com.google.common.util.concurrent.AbstractFutureState"
            r1.logp(r2, r3, r4, r5, r6)
        L81:
            return
    }

    public AbstractC4757e0() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void b(com.google.android.gms.internal.play_billing.C4753d0 r5) {
            r4 = this;
            r0 = 0
            r5.f54090a = r0
        L3:
            com.google.android.gms.internal.play_billing.d0 r5 = r4.f54099c
            com.google.android.gms.internal.play_billing.d0 r1 = com.google.android.gms.internal.play_billing.C4753d0.f54089c
            if (r5 == r1) goto L28
            r1 = r0
        La:
            if (r5 == 0) goto L28
            com.google.android.gms.internal.play_billing.d0 r2 = r5.f54091b
            java.lang.Thread r3 = r5.f54090a
            if (r3 == 0) goto L14
            r1 = r5
            goto L26
        L14:
            if (r1 == 0) goto L1d
            r1.f54091b = r2
            java.lang.Thread r5 = r1.f54090a
            if (r5 != 0) goto L26
            goto L3
        L1d:
            com.google.android.gms.internal.play_billing.Z r3 = com.google.android.gms.internal.play_billing.AbstractC4757e0.f54096g
            boolean r5 = r3.g(r4, r5, r2)
            if (r5 != 0) goto L26
            goto L3
        L26:
            r5 = r2
            goto La
        L28:
            return
    }
}
