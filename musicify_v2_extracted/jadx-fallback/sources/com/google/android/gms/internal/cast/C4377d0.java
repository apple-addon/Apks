package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(30)
public final class C4377d0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p146ge.C4993b f53100j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p060ce.C3203c f53101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Set f53102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.internal.cast.HandlerC4496s0 f53103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Oa.j f53104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f53105e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f53106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p060ce.C3210j f53107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public T1.c.a f53108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p038be.C3128q f53109i;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "SessionTransController"
            r0.<init>(r2, r1)
            com.google.android.gms.internal.cast.C4377d0.f53100j = r0
            return
    }

    public C4377d0(p060ce.C3203c r2) {
            r1 = this;
            r1.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.Set r0 = java.util.Collections.synchronizedSet(r0)
            r1.f53102b = r0
            r1.f53101a = r2
            r2 = 0
            r1.f53105e = r2
            com.google.android.gms.internal.cast.s0 r2 = new com.google.android.gms.internal.cast.s0
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r2.<init>(r0)
            r1.f53103c = r2
            Oa.j r2 = new Oa.j
            r0 = 1
            r2.<init>(r1, r0)
            r1.f53104d = r2
            return
    }

    public final void a(p060ce.AbstractC3213m r4) {
            r3 = this;
            java.lang.Object[] r0 = new java.lang.Object[]{r4}
            java.lang.String r1 = "register callback = %s"
            ge.b r2 = com.google.android.gms.internal.cast.C4377d0.f53100j
            r2.a(r1, r0)
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            p283ne.C5538m.h(r4)
            java.util.Set r3 = r3.f53102b
            r3.add(r4)
            return
    }

    public final void b() {
            r2 = this;
            com.google.android.gms.internal.cast.s0 r0 = r2.f53103c
            p283ne.C5538m.h(r0)
            Oa.j r1 = r2.f53104d
            p283ne.C5538m.h(r1)
            r0.removeCallbacks(r1)
            r0 = 0
            r2.f53105e = r0
            r0 = 0
            r2.f53109i = r0
            return
    }

    public final void c(int r4) {
            r3 = this;
            T1.c$a r0 = r3.f53108h
            if (r0 == 0) goto L7
            r0.b()
        L7:
            int r0 = r3.f53105e
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1}
            java.lang.String r1 = "notify failed transfer with type = %d, reason = %d"
            ge.b r2 = com.google.android.gms.internal.cast.C4377d0.f53100j
            r2.a(r1, r0)
            java.util.HashSet r0 = new java.util.HashSet
            java.util.Set r1 = r3.f53102b
            r0.<init>(r1)
            java.util.Iterator r0 = r0.iterator()
        L27:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L39
            java.lang.Object r1 = r0.next()
            ce.m r1 = (p060ce.AbstractC3213m) r1
            int r2 = r3.f53105e
            r1.onTransferFailed(r2, r4)
            goto L27
        L39:
            r3.b()
            return
    }

    public final p082de.C4929h d() {
            r3 = this;
            ce.j r3 = r3.f53107g
            r0 = 0
            r1 = 0
            ge.b r2 = com.google.android.gms.internal.cast.C4377d0.f53100j
            if (r3 != 0) goto L10
            java.lang.Object[] r3 = new java.lang.Object[r1]
            java.lang.String r1 = "skip transferring as SessionManager is null"
            r2.a(r1, r3)
            return r0
        L10:
            ce.e r3 = r3.c()
            if (r3 != 0) goto L1e
            java.lang.Object[] r3 = new java.lang.Object[r1]
            java.lang.String r1 = "skip transferring as CastSession is null"
            r2.a(r1, r3)
            return r0
        L1e:
            de.h r3 = r3.k()
            return r3
    }
}
