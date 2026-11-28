package p265me;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p304oe.a {
    public static final android.os.Parcelable.Creator<p265me.a> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f65466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.net.Uri f65467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65469d;

    static {
            me.b r0 = new me.b
            r0.<init>()
            p265me.a.CREATOR = r0
            return
    }

    public a(int r1, android.net.Uri r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f65466a = r1
            r0.f65467b = r2
            r0.f65468c = r3
            r0.f65469d = r4
            return
    }

    public a(org.json.JSONObject r5) throws java.lang.IllegalArgumentException {
            r4 = this;
            android.net.Uri r0 = android.net.Uri.EMPTY
            java.lang.String r1 = "url"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L12
            java.lang.String r1 = r5.getString(r1)     // Catch: org.json.JSONException -> L12
            android.net.Uri r0 = android.net.Uri.parse(r1)     // Catch: org.json.JSONException -> L12
        L12:
            java.lang.String r1 = "width"
            r2 = 0
            int r1 = r5.optInt(r1, r2)
            java.lang.String r3 = "height"
            int r5 = r5.optInt(r3, r2)
            r2 = 1
            r4.<init>(r2, r0, r1, r5)
            if (r0 == 0) goto L32
            if (r1 < 0) goto L2a
            if (r5 < 0) goto L2a
            return
        L2a:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "width and height must not be negative"
            r4.<init>(r5)
            throw r4
        L32:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "url cannot be null"
            r4.<init>(r5)
            throw r4
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L25
            boolean r2 = r5 instanceof p265me.a
            if (r2 != 0) goto Lc
            goto L25
        Lc:
            me.a r5 = (p265me.a) r5
            android.net.Uri r2 = r4.f65467b
            android.net.Uri r3 = r5.f65467b
            boolean r2 = p283ne.C5537l.a(r2, r3)
            if (r2 == 0) goto L25
            int r2 = r4.f65468c
            int r3 = r5.f65468c
            if (r2 != r3) goto L25
            int r4 = r4.f65469d
            int r5 = r5.f65469d
            if (r4 != r5) goto L25
            return r0
        L25:
            return r1
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f65468c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r2.f65469d
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            android.net.Uri r2 = r2.f65467b
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r0, r1}
            int r2 = java.util.Arrays.hashCode(r2)
            return r2
    }

    public final java.lang.String toString() {
            r3 = this;
            java.util.Locale r0 = java.util.Locale.US
            android.net.Uri r0 = r3.f65467b
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Image "
            r1.<init>(r2)
            int r2 = r3.f65468c
            r1.append(r2)
            java.lang.String r2 = "x"
            r1.append(r2)
            int r3 = r3.f65469d
            r1.append(r3)
            java.lang.String r3 = " "
            r1.append(r3)
            r1.append(r0)
            java.lang.String r3 = r1.toString()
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
            int r1 = r4.f65466a
            r5.writeInt(r1)
            r1 = 2
            android.net.Uri r3 = r4.f65467b
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r3, r6)
            r6 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r2)
            int r6 = r4.f65468c
            r5.writeInt(r6)
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r2)
            int r4 = r4.f65469d
            r5.writeInt(r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
