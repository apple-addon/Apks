package p206je;

/* JADX INFO: renamed from: je.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5155b extends p304oe.a {
    public static final android.os.Parcelable.Creator<p206je.C5155b> CREATOR = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p206je.C5155b f61139f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f61141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.app.PendingIntent f61142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f61143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Integer f61144e;

    static {
            je.b r0 = new je.b
            r1 = 0
            r2 = 0
            r0.<init>(r2, r1, r1)
            p206je.C5155b.f61139f = r0
            je.m r0 = new je.m
            r0.<init>()
            p206je.C5155b.CREATOR = r0
            return
    }

    public C5155b(int r1, int r2, android.app.PendingIntent r3, java.lang.String r4, java.lang.Integer r5) {
            r0 = this;
            r0.<init>()
            r0.f61140a = r1
            r0.f61141b = r2
            r0.f61142c = r3
            r0.f61143d = r4
            r0.f61144e = r5
            return
    }

    public C5155b(int r7, android.app.PendingIntent r8, java.lang.String r9) {
            r6 = this;
            r1 = 1
            r5 = 0
            r0 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static java.lang.String b0(int r2) {
            r0 = 99
            if (r2 == r0) goto L80
            r0 = 1500(0x5dc, float:2.102E-42)
            if (r2 == r0) goto L7d
            switch(r2) {
                case -1: goto L7a;
                case 0: goto L77;
                case 1: goto L74;
                case 2: goto L71;
                case 3: goto L6e;
                case 4: goto L6b;
                case 5: goto L68;
                case 6: goto L65;
                case 7: goto L62;
                case 8: goto L5f;
                case 9: goto L5c;
                case 10: goto L59;
                case 11: goto L56;
                default: goto Lb;
            }
        Lb:
            switch(r2) {
                case 13: goto L53;
                case 14: goto L50;
                case 15: goto L4d;
                case 16: goto L4a;
                case 17: goto L47;
                case 18: goto L44;
                case 19: goto L41;
                case 20: goto L3e;
                case 21: goto L3b;
                case 22: goto L38;
                case 23: goto L35;
                case 24: goto L32;
                case 25: goto L2f;
                default: goto Le;
            }
        Le:
            java.lang.String r0 = java.lang.String.valueOf(r2)
            int r0 = r0.length()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = r0 + 20
            r1.<init>(r0)
            java.lang.String r0 = "UNKNOWN_ERROR_CODE("
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = ")"
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            return r2
        L2f:
            java.lang.String r2 = "API_INSTALL_REQUIRED"
            return r2
        L32:
            java.lang.String r2 = "API_DISABLED_FOR_CONNECTION"
            return r2
        L35:
            java.lang.String r2 = "API_DISABLED"
            return r2
        L38:
            java.lang.String r2 = "RESOLUTION_ACTIVITY_NOT_FOUND"
            return r2
        L3b:
            java.lang.String r2 = "API_VERSION_UPDATE_REQUIRED"
            return r2
        L3e:
            java.lang.String r2 = "RESTRICTED_PROFILE"
            return r2
        L41:
            java.lang.String r2 = "SERVICE_MISSING_PERMISSION"
            return r2
        L44:
            java.lang.String r2 = "SERVICE_UPDATING"
            return r2
        L47:
            java.lang.String r2 = "SIGN_IN_FAILED"
            return r2
        L4a:
            java.lang.String r2 = "API_UNAVAILABLE"
            return r2
        L4d:
            java.lang.String r2 = "INTERRUPTED"
            return r2
        L50:
            java.lang.String r2 = "TIMEOUT"
            return r2
        L53:
            java.lang.String r2 = "CANCELED"
            return r2
        L56:
            java.lang.String r2 = "LICENSE_CHECK_FAILED"
            return r2
        L59:
            java.lang.String r2 = "DEVELOPER_ERROR"
            return r2
        L5c:
            java.lang.String r2 = "SERVICE_INVALID"
            return r2
        L5f:
            java.lang.String r2 = "INTERNAL_ERROR"
            return r2
        L62:
            java.lang.String r2 = "NETWORK_ERROR"
            return r2
        L65:
            java.lang.String r2 = "RESOLUTION_REQUIRED"
            return r2
        L68:
            java.lang.String r2 = "INVALID_ACCOUNT"
            return r2
        L6b:
            java.lang.String r2 = "SIGN_IN_REQUIRED"
            return r2
        L6e:
            java.lang.String r2 = "SERVICE_DISABLED"
            return r2
        L71:
            java.lang.String r2 = "SERVICE_VERSION_UPDATE_REQUIRED"
            return r2
        L74:
            java.lang.String r2 = "SERVICE_MISSING"
            return r2
        L77:
            java.lang.String r2 = "SUCCESS"
            return r2
        L7a:
            java.lang.String r2 = "UNKNOWN"
            return r2
        L7d:
            java.lang.String r2 = "DRIVE_EXTERNAL_STORAGE_REQUIRED"
            return r2
        L80:
            java.lang.String r2 = "UNFINISHED"
            return r2
    }

    public final boolean a0() {
            r0 = this;
            int r0 = r0.f61141b
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p206je.C5155b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            je.b r5 = (p206je.C5155b) r5
            int r1 = r5.f61141b
            int r3 = r4.f61141b
            if (r3 != r1) goto L31
            android.app.PendingIntent r1 = r4.f61142c
            android.app.PendingIntent r3 = r5.f61142c
            boolean r1 = p283ne.C5537l.a(r1, r3)
            if (r1 == 0) goto L31
            java.lang.String r1 = r4.f61143d
            java.lang.String r3 = r5.f61143d
            boolean r1 = p283ne.C5537l.a(r1, r3)
            if (r1 == 0) goto L31
            java.lang.Integer r4 = r4.f61144e
            java.lang.Integer r5 = r5.f61144e
            boolean r4 = p283ne.C5537l.a(r4, r5)
            if (r4 == 0) goto L31
            return r0
        L31:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f61141b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r3.f61143d
            java.lang.Integer r2 = r3.f61144e
            android.app.PendingIntent r3 = r3.f61142c
            java.lang.Object[] r3 = new java.lang.Object[]{r0, r3, r1, r2}
            int r3 = java.util.Arrays.hashCode(r3)
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            ne.l$a r0 = new ne.l$a
            r0.<init>(r3)
            int r1 = r3.f61141b
            java.lang.String r1 = b0(r1)
            java.lang.String r2 = "statusCode"
            r0.a(r1, r2)
            java.lang.String r1 = "resolution"
            android.app.PendingIntent r2 = r3.f61142c
            r0.a(r2, r1)
            java.lang.String r1 = "message"
            java.lang.String r2 = r3.f61143d
            r0.a(r2, r1)
            java.lang.String r1 = "clientMethodKey"
            java.lang.Integer r3 = r3.f61144e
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
            int r1 = r4.f61140a
            r5.writeInt(r1)
            r1 = 2
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            int r1 = r4.f61141b
            r5.writeInt(r1)
            r1 = 3
            android.app.PendingIntent r3 = r4.f61142c
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r3, r6)
            java.lang.String r6 = r4.f61143d
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r2, r6)
            r6 = 5
            java.lang.Integer r4 = r4.f61144e
            com.google.android.gms.internal.measurement.C4609h0.p(r5, r6, r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
