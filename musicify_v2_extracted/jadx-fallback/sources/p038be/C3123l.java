package p038be;

/* JADX INFO: renamed from: be.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3123l extends p304oe.a {
    public static final android.os.Parcelable.Creator<p038be.C3123l> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f36025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.ArrayList f36026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.util.ArrayList f36027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f36028e;

    static {
            be.Y r0 = new be.Y
            r0.<init>()
            p038be.C3123l.CREATOR = r0
            return
    }

    public C3123l() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public final org.json.JSONObject a0() {
            r4 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            int r1 = r4.f36024a     // Catch: org.json.JSONException -> L73
            java.lang.String r2 = "containerType"
            if (r1 == 0) goto L15
            r3 = 1
            if (r1 == r3) goto Lf
            goto L1a
        Lf:
            java.lang.String r1 = "AUDIOBOOK_CONTAINER"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L73
            goto L1a
        L15:
            java.lang.String r1 = "GENERIC_CONTAINER"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L73
        L1a:
            java.lang.String r1 = r4.f36025b     // Catch: org.json.JSONException -> L73
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> L73
            if (r1 != 0) goto L29
            java.lang.String r1 = "title"
            java.lang.String r2 = r4.f36025b     // Catch: org.json.JSONException -> L73
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L73
        L29:
            java.util.ArrayList r1 = r4.f36026c     // Catch: org.json.JSONException -> L73
            if (r1 == 0) goto L57
            boolean r1 = r1.isEmpty()     // Catch: org.json.JSONException -> L73
            if (r1 != 0) goto L57
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: org.json.JSONException -> L73
            r1.<init>()     // Catch: org.json.JSONException -> L73
            java.util.ArrayList r2 = r4.f36026c     // Catch: org.json.JSONException -> L73
            java.util.Iterator r2 = r2.iterator()     // Catch: org.json.JSONException -> L73
        L3e:
            boolean r3 = r2.hasNext()     // Catch: org.json.JSONException -> L73
            if (r3 == 0) goto L52
            java.lang.Object r3 = r2.next()     // Catch: org.json.JSONException -> L73
            be.k r3 = (p038be.C3122k) r3     // Catch: org.json.JSONException -> L73
            org.json.JSONObject r3 = r3.d0()     // Catch: org.json.JSONException -> L73
            r1.put(r3)     // Catch: org.json.JSONException -> L73
            goto L3e
        L52:
            java.lang.String r2 = "sections"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L73
        L57:
            java.util.ArrayList r1 = r4.f36027d     // Catch: org.json.JSONException -> L73
            if (r1 == 0) goto L6c
            boolean r1 = r1.isEmpty()     // Catch: org.json.JSONException -> L73
            if (r1 != 0) goto L6c
            java.util.ArrayList r1 = r4.f36027d     // Catch: org.json.JSONException -> L73
            org.json.JSONArray r1 = p165he.a.b(r1)     // Catch: org.json.JSONException -> L73
            java.lang.String r2 = "containerImages"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> L73
        L6c:
            java.lang.String r1 = "containerDuration"
            double r2 = r4.f36028e     // Catch: org.json.JSONException -> L73
            r0.put(r1, r2)     // Catch: org.json.JSONException -> L73
        L73:
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L36
        L3:
            boolean r0 = r3 instanceof p038be.C3123l
            if (r0 != 0) goto L8
            goto L38
        L8:
            be.l r3 = (p038be.C3123l) r3
            int r0 = r2.f36024a
            int r1 = r3.f36024a
            if (r0 != r1) goto L38
            java.lang.String r0 = r2.f36025b
            java.lang.String r1 = r3.f36025b
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L38
            java.util.ArrayList r0 = r2.f36026c
            java.util.ArrayList r1 = r3.f36026c
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L38
            java.util.ArrayList r0 = r2.f36027d
            java.util.ArrayList r1 = r3.f36027d
            boolean r0 = p283ne.C5537l.a(r0, r1)
            if (r0 == 0) goto L38
            double r0 = r2.f36028e
            double r2 = r3.f36028e
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 != 0) goto L38
        L36:
            r2 = 1
            return r2
        L38:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r6 = this;
            int r0 = r6.f36024a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r6.f36025b
            java.util.ArrayList r2 = r6.f36026c
            java.util.ArrayList r3 = r6.f36027d
            double r4 = r6.f36028e
            java.lang.Double r6 = java.lang.Double.valueOf(r4)
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r1, r2, r3, r6}
            int r6 = java.util.Arrays.hashCode(r6)
            return r6
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r5 = 20293(0x4f45, float:2.8437E-41)
            int r5 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r5)
            int r0 = r3.f36024a
            r1 = 2
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r1, r2)
            r4.writeInt(r0)
            java.lang.String r0 = r3.f36025b
            r1 = 3
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r1, r0)
            java.util.ArrayList r0 = r3.f36026c
            r1 = 0
            if (r0 != 0) goto L1d
            r0 = r1
            goto L21
        L1d:
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)
        L21:
            com.google.android.gms.internal.measurement.C4609h0.v(r4, r2, r0)
            java.util.ArrayList r0 = r3.f36027d
            if (r0 != 0) goto L29
            goto L2d
        L29:
            java.util.List r1 = java.util.Collections.unmodifiableList(r0)
        L2d:
            r0 = 5
            com.google.android.gms.internal.measurement.C4609h0.v(r4, r0, r1)
            double r0 = r3.f36028e
            r3 = 8
            r2 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r2, r3)
            r4.writeDouble(r0)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r5)
            return
    }
}
