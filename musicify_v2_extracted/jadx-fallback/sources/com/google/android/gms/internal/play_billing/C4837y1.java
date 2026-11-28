package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4837y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.L1 f54178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.gms.internal.play_billing.C4750c1 f54179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile com.google.android.gms.internal.play_billing.U0 f54180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile com.google.android.gms.internal.play_billing.L1 f54181d;

    public C4837y1(com.google.android.gms.internal.play_billing.L1 r1) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto L19
            r0.f54181d = r1
            com.google.android.gms.internal.play_billing.p1 r1 = r1.k()
            r0.f54178a = r1
            com.google.android.gms.internal.play_billing.c1 r1 = com.google.android.gms.internal.play_billing.C4750c1.f54086b
            int r1 = com.google.android.gms.internal.play_billing.M0.f53976a
            com.google.android.gms.internal.play_billing.c1 r1 = com.google.android.gms.internal.play_billing.C4750c1.f54086b
            r0.f54179b = r1
            r1 = 0
            r0.f54180c = r1
            return
        L19:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "message cannot be null"
            r0.<init>(r1)
            throw r0
    }

    public final com.google.android.gms.internal.play_billing.L1 a() {
            r1 = this;
            com.google.android.gms.internal.play_billing.L1 r1 = r1.f54181d     // Catch: com.google.android.gms.internal.play_billing.B1 -> L3
            return r1
        L3:
            com.google.android.gms.internal.play_billing.c1 r0 = com.google.android.gms.internal.play_billing.C4750c1.f54086b
            com.google.android.gms.internal.play_billing.L1 r1 = r1.f54178a
            return r1
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r4 != 0) goto L4
            r3 = 0
            return r3
        L4:
            r0 = 1
            if (r3 != r4) goto L8
            return r0
        L8:
            boolean r1 = r4 instanceof com.google.android.gms.internal.play_billing.C4837y1
            if (r1 == 0) goto L34
            com.google.android.gms.internal.play_billing.y1 r4 = (com.google.android.gms.internal.play_billing.C4837y1) r4
            com.google.android.gms.internal.play_billing.U0 r1 = r3.f54180c
            if (r1 == 0) goto L27
            com.google.android.gms.internal.play_billing.U0 r1 = r4.f54180c
            if (r1 == 0) goto L27
            com.google.android.gms.internal.play_billing.c1 r1 = r3.f54179b
            com.google.android.gms.internal.play_billing.c1 r2 = r4.f54179b
            if (r1 != r2) goto L27
            com.google.android.gms.internal.play_billing.U0 r1 = r3.f54180c
            com.google.android.gms.internal.play_billing.U0 r2 = r4.f54180c
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L27
            return r0
        L27:
            com.google.android.gms.internal.play_billing.L1 r3 = r3.a()
            com.google.android.gms.internal.play_billing.L1 r4 = r4.a()
            boolean r3 = r3.equals(r4)
            return r3
        L34:
            com.google.android.gms.internal.play_billing.L1 r3 = r3.a()
            boolean r3 = r3.equals(r4)
            return r3
    }

    public final int hashCode() {
            r0 = this;
            com.google.android.gms.internal.play_billing.L1 r0 = r0.a()
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            com.google.android.gms.internal.play_billing.L1 r0 = r0.a()
            java.lang.String r0 = r0.toString()
            return r0
    }
}
