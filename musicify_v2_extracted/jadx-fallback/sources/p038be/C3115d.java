package p038be;

/* JADX INFO: renamed from: be.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3115d extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3115d> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f35977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f35978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f35979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f35980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.net.Uri f35981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f35982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f35983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.Boolean f35984h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.lang.Boolean f35985j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f35986k;

    static {
            be.e0 r0 = new be.e0
            r0.<init>()
            p038be.C3115d.CREATOR = r0
            return
    }

    public C3115d() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f35979c = r0
            r0 = 1
            r1.f35986k = r0
            return
    }

    public C3115d(java.lang.String r1, java.lang.String r2, java.util.ArrayList r3, java.lang.String r4, android.net.Uri r5, java.lang.String r6, java.lang.String r7, java.lang.Boolean r8, java.lang.Boolean r9, int r10) {
            r0 = this;
            r0.<init>()
            r0.f35977a = r1
            r0.f35978b = r2
            r0.f35979c = r3
            r0.f35980d = r4
            r0.f35981e = r5
            r0.f35982f = r6
            r0.f35983g = r7
            r0.f35984h = r8
            r0.f35985j = r9
            r0.f35986k = r10
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L56
        L3:
            boolean r0 = r3 instanceof p038be.C3115d
            if (r0 != 0) goto L8
            goto L58
        L8:
            be.d r3 = (p038be.C3115d) r3
            java.lang.String r0 = r3.f35977a
            java.lang.String r1 = r2.f35977a
            boolean r0 = p146ge.C4992a.d(r1, r0)
            if (r0 == 0) goto L58
            java.lang.String r0 = r2.f35978b
            java.lang.String r1 = r3.f35978b
            boolean r0 = p146ge.C4992a.d(r0, r1)
            if (r0 == 0) goto L58
            java.util.ArrayList r0 = r2.f35979c
            java.util.ArrayList r1 = r3.f35979c
            boolean r0 = p146ge.C4992a.d(r0, r1)
            if (r0 == 0) goto L58
            java.lang.String r0 = r2.f35980d
            java.lang.String r1 = r3.f35980d
            boolean r0 = p146ge.C4992a.d(r0, r1)
            if (r0 == 0) goto L58
            android.net.Uri r0 = r2.f35981e
            android.net.Uri r1 = r3.f35981e
            boolean r0 = p146ge.C4992a.d(r0, r1)
            if (r0 == 0) goto L58
            java.lang.String r0 = r2.f35982f
            java.lang.String r1 = r3.f35982f
            boolean r0 = p146ge.C4992a.d(r0, r1)
            if (r0 == 0) goto L58
            java.lang.String r0 = r2.f35983g
            java.lang.String r1 = r3.f35983g
            boolean r0 = p146ge.C4992a.d(r0, r1)
            if (r0 == 0) goto L58
            int r2 = r2.f35986k
            int r3 = r3.f35986k
            if (r2 != r3) goto L58
        L56:
            r2 = 1
            return r2
        L58:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r8 = this;
            int r0 = r8.f35986k
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r8.f35977a
            java.lang.String r2 = r8.f35978b
            java.lang.String r4 = r8.f35980d
            android.net.Uri r5 = r8.f35981e
            java.lang.String r6 = r8.f35982f
            java.util.ArrayList r3 = r8.f35979c
            java.lang.Object[] r8 = new java.lang.Object[]{r1, r2, r3, r4, r5, r6, r7}
            int r8 = java.util.Arrays.hashCode(r8)
            return r8
    }

    public final java.lang.String toString() {
            r9 = this;
            java.util.ArrayList r0 = r9.f35979c
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.size()
        La:
            android.net.Uri r1 = r9.f35981e
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = r9.f35977a
            java.lang.String r3 = java.lang.String.valueOf(r2)
            int r3 = r3.length()
            java.lang.String r4 = r9.f35978b
            java.lang.String r5 = java.lang.String.valueOf(r4)
            int r3 = r3 + 23
            int r5 = r5.length()
            int r5 = r5 + r3
            java.lang.String r3 = java.lang.String.valueOf(r0)
            int r5 = r5 + 20
            int r3 = r3.length()
            java.lang.String r6 = r9.f35980d
            java.lang.String r7 = java.lang.String.valueOf(r6)
            int r5 = r5 + r3
            int r5 = r5 + 23
            int r3 = r7.length()
            int r3 = r3 + r5
            int r3 = r3 + 22
            int r5 = r1.length()
            java.lang.String r7 = r9.f35982f
            java.lang.String r8 = java.lang.String.valueOf(r7)
            int r3 = r3 + r5
            int r3 = r3 + 11
            int r5 = r8.length()
            java.lang.String r9 = r9.f35983g
            java.lang.String r8 = java.lang.String.valueOf(r9)
            int r3 = r3 + r5
            int r3 = r3 + 8
            int r5 = r8.length()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            int r3 = r3 + r5
            r8.<init>(r3)
            java.lang.String r3 = "applicationId: "
            java.lang.String r5 = ", name: "
            G4.A.c(r8, r3, r2, r5, r4)
            java.lang.String r2 = ", namespaces.count: "
            r8.append(r2)
            r8.append(r0)
            java.lang.String r0 = ", senderAppIdentifier: "
            r8.append(r0)
            r8.append(r6)
            java.lang.String r0 = ", senderAppLaunchUrl: "
            java.lang.String r2 = ", iconUrl: "
            G4.A.c(r8, r0, r1, r2, r7)
            java.lang.String r0 = ", type: "
            java.lang.String r9 = J3.B.a(r8, r0, r9)
            return r9
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            r1 = 2
            java.lang.String r2 = r3.f35977a
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r1, r2)
            r1 = 3
            java.lang.String r2 = r3.f35978b
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r1, r2)
            java.util.ArrayList r1 = r3.f35979c
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            r2 = 5
            com.google.android.gms.internal.measurement.C4609h0.t(r4, r2, r1)
            r1 = 6
            java.lang.String r2 = r3.f35980d
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r1, r2)
            r1 = 7
            android.net.Uri r2 = r3.f35981e
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r2, r5)
            r5 = 8
            java.lang.String r1 = r3.f35982f
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r5, r1)
            r5 = 9
            java.lang.String r1 = r3.f35983g
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r5, r1)
            r5 = 10
            java.lang.Boolean r1 = r3.f35984h
            com.google.android.gms.internal.measurement.C4609h0.j(r4, r5, r1)
            r5 = 11
            java.lang.Boolean r1 = r3.f35985j
            com.google.android.gms.internal.measurement.C4609h0.j(r4, r5, r1)
            r5 = 4
            r1 = 12
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r5)
            int r3 = r3.f35986k
            r4.writeInt(r3)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
