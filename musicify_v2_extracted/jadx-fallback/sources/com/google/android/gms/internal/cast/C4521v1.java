package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4521v1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p146ge.C4993b f53334j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f53335k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p060ce.C3210j f53336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.C4377d0 f53337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.F f53338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f53339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Long f53340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.concurrent.ExecutorService f53341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Ed.h f53342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.gms.internal.cast.C4417i0 f53343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f53344i;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "ClientCastAnalytics"
            r0.<init>(r2, r1)
            com.google.android.gms.internal.cast.C4521v1.f53334j = r0
            r0 = 1
            com.google.android.gms.internal.cast.C4521v1.f53335k = r0
            return
    }

    public C4521v1(android.content.Context r1, p146ge.B r2, p060ce.C3210j r3, com.google.android.gms.internal.cast.C4377d0 r4, com.google.android.gms.internal.cast.F r5) {
            r0 = this;
            r0.<init>()
            r0.f53336a = r3
            r0.f53337b = r4
            r0.f53338c = r5
            r1 = 1
            r0.f53344i = r1
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r1 = r1.toString()
            r0.f53339d = r1
            java.util.concurrent.ExecutorService r1 = java.util.concurrent.Executors.newCachedThreadPool()
            java.util.concurrent.ExecutorService r1 = java.util.concurrent.Executors.unconfigurableExecutorService(r1)
            r0.f53341f = r1
            return
    }

    public final void a(com.google.android.gms.internal.cast.C4436k3 r2, int r3) {
            r1 = this;
            com.google.android.gms.internal.cast.I0 r0 = new com.google.android.gms.internal.cast.I0
            r0.<init>(r1, r2, r3)
            java.util.concurrent.ExecutorService r1 = r1.f53341f
            r1.execute(r0)
            return
    }
}
