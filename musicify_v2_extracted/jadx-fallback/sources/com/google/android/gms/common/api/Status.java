package com.google.android.gms.common.api;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Status extends p304oe.a implements p227ke.k, com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.common.api.Status> CREATOR = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f52822e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f52823f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f52824g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f52825h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Status f52826j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f52827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f52828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.app.PendingIntent f52829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p206je.C5155b f52830d;

    static {
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = -1
            r2 = 0
            r0.<init>(r1, r2, r2, r2)
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 0
            r0.<init>(r1, r2, r2, r2)
            com.google.android.gms.common.api.Status.f52822e = r0
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 14
            r0.<init>(r1, r2, r2, r2)
            com.google.android.gms.common.api.Status.f52823f = r0
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 8
            r0.<init>(r1, r2, r2, r2)
            com.google.android.gms.common.api.Status.f52824g = r0
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 15
            r0.<init>(r1, r2, r2, r2)
            com.google.android.gms.common.api.Status.f52825h = r0
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 16
            r0.<init>(r1, r2, r2, r2)
            com.google.android.gms.common.api.Status.f52826j = r0
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 17
            r0.<init>(r1, r2, r2, r2)
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 18
            r0.<init>(r1, r2, r2, r2)
            ke.s r0 = new ke.s
            r0.<init>()
            com.google.android.gms.common.api.Status.CREATOR = r0
            return
    }

    public Status(int r1, java.lang.String r2, android.app.PendingIntent r3, p206je.C5155b r4) {
            r0 = this;
            r0.<init>()
            r0.f52827a = r1
            r0.f52828b = r2
            r0.f52829c = r3
            r0.f52830d = r4
            return
    }

    public final boolean a0() {
            r0 = this;
            int r0 = r0.f52827a
            if (r0 > 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // p227ke.k
    public final com.google.android.gms.common.api.Status d() {
            r0 = this;
            return r0
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof com.google.android.gms.common.api.Status
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.google.android.gms.common.api.Status r4 = (com.google.android.gms.common.api.Status) r4
            int r0 = r4.f52827a
            int r2 = r3.f52827a
            if (r2 != r0) goto L2e
            java.lang.String r0 = r3.f52828b
            java.lang.String r2 = r4.f52828b
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L2e
            android.app.PendingIntent r0 = r3.f52829c
            android.app.PendingIntent r2 = r4.f52829c
            boolean r0 = p283ne.C5537l.a(r0, r2)
            if (r0 == 0) goto L2e
            je.b r3 = r3.f52830d
            je.b r4 = r4.f52830d
            boolean r3 = p283ne.C5537l.a(r3, r4)
            if (r3 == 0) goto L2e
            r3 = 1
            return r3
        L2e:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f52827a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            android.app.PendingIntent r1 = r3.f52829c
            je.b r2 = r3.f52830d
            java.lang.String r3 = r3.f52828b
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r3, r1, r2}
            int r3 = java.util.Arrays.hashCode(r3)
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            ne.l$a r0 = new ne.l$a
            r0.<init>(r3)
            java.lang.String r1 = r3.f52828b
            if (r1 == 0) goto La
            goto L10
        La:
            int r1 = r3.f52827a
            java.lang.String r1 = p227ke.d.a(r1)
        L10:
            java.lang.String r2 = "statusCode"
            r0.a(r1, r2)
            java.lang.String r1 = "resolution"
            android.app.PendingIntent r3 = r3.f52829c
            r0.a(r3, r1)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            r1 = 1
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            int r1 = r4.f52827a
            r5.writeInt(r1)
            r1 = 2
            java.lang.String r3 = r4.f52828b
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r1, r3)
            r1 = 3
            android.app.PendingIntent r3 = r4.f52829c
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r3, r6)
            je.b r4 = r4.f52830d
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r2, r4, r6)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
