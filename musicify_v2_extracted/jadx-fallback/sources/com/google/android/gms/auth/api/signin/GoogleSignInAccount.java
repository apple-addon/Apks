package com.google.android.gms.auth.api.signin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public class GoogleSignInAccount extends p304oe.a implements com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.signin.GoogleSignInAccount> CREATOR = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f52696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f52697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f52698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f52699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.net.Uri f52700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.String f52701f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f52702g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f52703h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.ArrayList f52704j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.String f52705k;
    public final java.lang.String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.util.HashSet f52706x;

    static {
            Zd.c r0 = new Zd.c
            r0.<init>()
            com.google.android.gms.auth.api.signin.GoogleSignInAccount.CREATOR = r0
            return
    }

    public GoogleSignInAccount(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, android.net.Uri r6, java.lang.String r7, long r8, java.lang.String r10, java.util.ArrayList r11, java.lang.String r12, java.lang.String r13) {
            r1 = this;
            r1.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f52706x = r0
            r1.f52696a = r2
            r1.f52697b = r3
            r1.f52698c = r4
            r1.f52699d = r5
            r1.f52700e = r6
            r1.f52701f = r7
            r1.f52702g = r8
            r1.f52703h = r10
            r1.f52704j = r11
            r1.f52705k = r12
            r1.l = r13
            return
    }

    public static com.google.android.gms.auth.api.signin.GoogleSignInAccount b0(java.lang.String r15) throws org.json.JSONException {
            boolean r0 = android.text.TextUtils.isEmpty(r15)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r15)
            java.lang.String r15 = "photoUrl"
            java.lang.String r15 = r0.optString(r15)
            boolean r2 = android.text.TextUtils.isEmpty(r15)
            if (r2 != 0) goto L1f
            android.net.Uri r15 = android.net.Uri.parse(r15)
            r7 = r15
            goto L20
        L1f:
            r7 = r1
        L20:
            java.lang.String r15 = "expirationTime"
            java.lang.String r15 = r0.getString(r15)
            long r9 = java.lang.Long.parseLong(r15)
            java.util.HashSet r15 = new java.util.HashSet
            r15.<init>()
            java.lang.String r2 = "grantedScopes"
            org.json.JSONArray r2 = r0.getJSONArray(r2)
            int r3 = r2.length()
            r4 = 0
        L3a:
            if (r4 >= r3) goto L4c
            com.google.android.gms.common.api.Scope r5 = new com.google.android.gms.common.api.Scope
            java.lang.String r6 = r2.getString(r4)
            r8 = 1
            r5.<init>(r8, r6)
            r15.add(r5)
            int r4 = r4 + 1
            goto L3a
        L4c:
            java.lang.String r2 = "id"
            java.lang.String r3 = r0.optString(r2)
            java.lang.String r2 = "tokenId"
            boolean r4 = r0.has(r2)
            if (r4 == 0) goto L60
            java.lang.String r2 = r0.optString(r2)
            r4 = r2
            goto L61
        L60:
            r4 = r1
        L61:
            java.lang.String r2 = "email"
            boolean r5 = r0.has(r2)
            if (r5 == 0) goto L6f
            java.lang.String r2 = r0.optString(r2)
            r5 = r2
            goto L70
        L6f:
            r5 = r1
        L70:
            java.lang.String r2 = "displayName"
            boolean r6 = r0.has(r2)
            if (r6 == 0) goto L7e
            java.lang.String r2 = r0.optString(r2)
            r6 = r2
            goto L7f
        L7e:
            r6 = r1
        L7f:
            java.lang.String r2 = "givenName"
            boolean r8 = r0.has(r2)
            if (r8 == 0) goto L8d
            java.lang.String r2 = r0.optString(r2)
            r13 = r2
            goto L8e
        L8d:
            r13 = r1
        L8e:
            java.lang.String r2 = "familyName"
            boolean r8 = r0.has(r2)
            if (r8 == 0) goto L9c
            java.lang.String r2 = r0.optString(r2)
            r14 = r2
            goto L9d
        L9c:
            r14 = r1
        L9d:
            java.lang.String r2 = "obfuscatedIdentifier"
            java.lang.String r11 = r0.getString(r2)
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r2 = new com.google.android.gms.auth.api.signin.GoogleSignInAccount
            p283ne.C5538m.e(r11)
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>(r15)
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14)
            java.lang.String r15 = "serverAuthCode"
            boolean r3 = r0.has(r15)
            if (r3 == 0) goto Lbd
            java.lang.String r1 = r0.optString(r15)
        Lbd:
            r2.f52701f = r1
            return r2
    }

    public final java.util.HashSet a0() {
            r2 = this;
            java.util.HashSet r0 = new java.util.HashSet
            java.util.ArrayList r1 = r2.f52704j
            r0.<init>(r1)
            java.util.HashSet r2 = r2.f52706x
            r0.addAll(r2)
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != 0) goto L3
            goto L27
        L3:
            if (r3 != r2) goto L6
            goto L25
        L6:
            boolean r0 = r3 instanceof com.google.android.gms.auth.api.signin.GoogleSignInAccount
            if (r0 != 0) goto Lb
            goto L27
        Lb:
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r3 = (com.google.android.gms.auth.api.signin.GoogleSignInAccount) r3
            java.lang.String r0 = r3.f52703h
            java.lang.String r1 = r2.f52703h
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L27
            java.util.HashSet r3 = r3.a0()
            java.util.HashSet r2 = r2.a0()
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L27
        L25:
            r2 = 1
            return r2
        L27:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f52703h
            int r0 = r0.hashCode()
            int r0 = r0 + 527
            java.util.HashSet r1 = r1.a0()
            int r1 = r1.hashCode()
            int r0 = r0 * 31
            int r0 = r0 + r1
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r4, r0)
            r1 = 2
            java.lang.String r2 = r3.f52696a
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r1, r2)
            r1 = 3
            java.lang.String r2 = r3.f52697b
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r1, r2)
            r1 = 4
            java.lang.String r2 = r3.f52698c
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r1, r2)
            r1 = 5
            java.lang.String r2 = r3.f52699d
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r1, r2)
            r1 = 6
            android.net.Uri r2 = r3.f52700e
            com.google.android.gms.internal.measurement.C4609h0.r(r4, r1, r2, r5)
            java.lang.String r5 = r3.f52701f
            r1 = 7
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r1, r5)
            r5 = 8
            com.google.android.gms.internal.measurement.C4609h0.w(r4, r5, r5)
            long r1 = r3.f52702g
            r4.writeLong(r1)
            r5 = 9
            java.lang.String r1 = r3.f52703h
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r5, r1)
            r5 = 10
            java.util.ArrayList r1 = r3.f52704j
            com.google.android.gms.internal.measurement.C4609h0.v(r4, r5, r1)
            r5 = 11
            java.lang.String r1 = r3.f52705k
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r5, r1)
            r5 = 12
            java.lang.String r3 = r3.l
            com.google.android.gms.internal.measurement.C4609h0.s(r4, r5, r3)
            com.google.android.gms.internal.measurement.C4609h0.y(r4, r0)
            return
    }
}
