package com.google.android.gms.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class MediaError extends p304oe.a implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.cast.MediaError> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f52761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f52762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Integer f52763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f52764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f52765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final org.json.JSONObject f52766f;

    static {
            be.T r0 = new be.T
            r0.<init>()
            com.google.android.gms.cast.MediaError.CREATOR = r0
            return
    }

    public MediaError(java.lang.String r1, long r2, java.lang.Integer r4, java.lang.String r5, org.json.JSONObject r6) {
            r0 = this;
            r0.<init>()
            r0.f52761a = r1
            r0.f52762b = r2
            r0.f52763c = r4
            r0.f52764d = r5
            r0.f52766f = r6
            return
    }

    public static com.google.android.gms.cast.MediaError a0(org.json.JSONObject r9) {
            java.lang.String r0 = "type"
            java.lang.String r1 = "ERROR"
            java.lang.String r3 = r9.optString(r0, r1)
            java.lang.String r0 = "requestId"
            long r4 = r9.optLong(r0)
            java.lang.String r0 = "detailedErrorCode"
            boolean r1 = r9.has(r0)
            r2 = 0
            if (r1 == 0) goto L21
            int r0 = r9.optInt(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6 = r0
            goto L22
        L21:
            r6 = r2
        L22:
            java.lang.String r0 = "reason"
            java.lang.String r7 = p146ge.C4992a.b(r9, r0)
            java.lang.String r0 = "customData"
            boolean r1 = r9.has(r0)
            if (r1 == 0) goto L34
            org.json.JSONObject r2 = r9.optJSONObject(r0)
        L34:
            r8 = r2
            com.google.android.gms.cast.MediaError r2 = new com.google.android.gms.cast.MediaError
            r2.<init>(r3, r4, r6, r7, r8)
            return r2
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r3, int r4) {
            r2 = this;
            org.json.JSONObject r4 = r2.f52766f
            if (r4 != 0) goto L6
            r4 = 0
            goto La
        L6:
            java.lang.String r4 = r4.toString()
        La:
            r2.f52765e = r4
            r4 = 20293(0x4f45, float:2.8437E-41)
            int r4 = com.google.android.gms.internal.measurement.C4609h0.x(r3, r4)
            r0 = 2
            java.lang.String r1 = r2.f52761a
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            r0 = 8
            r1 = 3
            com.google.android.gms.internal.measurement.C4609h0.w(r3, r1, r0)
            long r0 = r2.f52762b
            r3.writeLong(r0)
            r0 = 4
            java.lang.Integer r1 = r2.f52763c
            com.google.android.gms.internal.measurement.C4609h0.p(r3, r0, r1)
            r0 = 5
            java.lang.String r1 = r2.f52764d
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r1)
            r0 = 6
            java.lang.String r2 = r2.f52765e
            com.google.android.gms.internal.measurement.C4609h0.s(r3, r0, r2)
            com.google.android.gms.internal.measurement.C4609h0.y(r3, r4)
            return
    }
}
