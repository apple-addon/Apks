package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f54147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.google.android.gms.internal.play_billing.q3 f54148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.gms.internal.play_billing.r3 f54149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f54150d;

    public n3() {
            r1 = this;
            r1.<init>()
            com.google.android.gms.internal.play_billing.r3 r0 = new com.google.android.gms.internal.play_billing.r3
            r0.<init>()
            r1.f54149c = r0
            return
    }

    public final void a(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            r3.f54150d = r0
            com.google.android.gms.internal.play_billing.q3 r0 = r3.f54148b
            if (r0 == 0) goto L22
            com.google.android.gms.internal.play_billing.p3 r0 = r0.f54163b
            r0.getClass()
            if (r4 != 0) goto L10
            java.lang.Object r4 = com.google.android.gms.internal.play_billing.m3.f54141g
        L10:
            com.google.android.gms.internal.play_billing.i0 r1 = com.google.android.gms.internal.play_billing.m3.f54140f
            r2 = 0
            boolean r4 = r1.d(r0, r2, r4)
            if (r4 == 0) goto L22
            com.google.android.gms.internal.play_billing.m3.b(r0)
            r3.f54147a = r2
            r3.f54148b = r2
            r3.f54149c = r2
        L22:
            return
    }

    public final void finalize() {
            r5 = this;
            com.google.android.gms.internal.play_billing.q3 r0 = r5.f54148b
            r1 = 0
            if (r0 == 0) goto L2e
            com.google.android.gms.internal.play_billing.p3 r0 = r0.f54163b
            boolean r2 = r0.isDone()
            if (r2 != 0) goto L2e
            com.google.android.gms.internal.play_billing.o3 r2 = new com.google.android.gms.internal.play_billing.o3
            java.lang.Object r3 = r5.f54147a
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r4 = "The completer object was garbage collected - this future would otherwise never complete. The tag was: "
            java.lang.String r3 = r4.concat(r3)
            r2.<init>(r3)
            com.google.android.gms.internal.play_billing.a1 r3 = new com.google.android.gms.internal.play_billing.a1
            r3.<init>(r2)
            com.google.android.gms.internal.play_billing.i0 r2 = com.google.android.gms.internal.play_billing.m3.f54140f
            boolean r2 = r2.d(r0, r1, r3)
            if (r2 == 0) goto L2e
            com.google.android.gms.internal.play_billing.m3.b(r0)
        L2e:
            boolean r0 = r5.f54150d
            if (r0 != 0) goto L39
            com.google.android.gms.internal.play_billing.r3 r5 = r5.f54149c
            if (r5 == 0) goto L39
            r5.g(r1)
        L39:
            return
    }
}
