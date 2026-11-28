package com.google.android.gms.auth.api.signin;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@java.lang.Deprecated
public class GoogleSignInOptions extends p304oe.a implements ke.a.d, com.google.android.gms.common.internal.ReflectedParcelable {
    public static final android.os.Parcelable.Creator<com.google.android.gms.auth.api.signin.GoogleSignInOptions> CREATOR = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Scope f52707H = null;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final Zd.d f52708L = null;
    public static final com.google.android.gms.auth.api.signin.GoogleSignInOptions l = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Scope f52709x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final com.google.android.gms.common.api.Scope f52710y = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f52711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList f52712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.accounts.Account f52713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f52714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f52715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f52716f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f52717g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f52718h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.ArrayList f52719j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.String f52720k;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.Deprecated
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.HashSet f52721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f52722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f52723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f52724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.String f52725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public android.accounts.Account f52726f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public java.lang.String f52727g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.util.HashMap f52728h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public java.lang.String f52729i;
    }

    static {
            com.google.android.gms.common.api.Scope r0 = new com.google.android.gms.common.api.Scope
            java.lang.String r1 = "profile"
            r2 = 1
            r0.<init>(r2, r1)
            com.google.android.gms.common.api.Scope r1 = new com.google.android.gms.common.api.Scope
            java.lang.String r3 = "email"
            r1.<init>(r2, r3)
            com.google.android.gms.common.api.Scope r1 = new com.google.android.gms.common.api.Scope
            java.lang.String r3 = "openid"
            r1.<init>(r2, r3)
            com.google.android.gms.auth.api.signin.GoogleSignInOptions.f52709x = r1
            com.google.android.gms.common.api.Scope r3 = new com.google.android.gms.common.api.Scope
            java.lang.String r4 = "https://www.googleapis.com/auth/games_lite"
            r3.<init>(r2, r4)
            com.google.android.gms.auth.api.signin.GoogleSignInOptions.f52710y = r3
            com.google.android.gms.common.api.Scope r4 = new com.google.android.gms.common.api.Scope
            java.lang.String r5 = "https://www.googleapis.com/auth/games"
            r4.<init>(r2, r5)
            com.google.android.gms.auth.api.signin.GoogleSignInOptions.f52707H = r4
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>()
            r2.add(r1)
            r2.add(r0)
            com.google.android.gms.common.api.Scope r0 = com.google.android.gms.auth.api.signin.GoogleSignInOptions.f52707H
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L4d
            com.google.android.gms.common.api.Scope r0 = com.google.android.gms.auth.api.signin.GoogleSignInOptions.f52710y
            boolean r1 = r2.contains(r0)
            if (r1 == 0) goto L4d
            r2.remove(r0)
        L4d:
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r4 = new com.google.android.gms.auth.api.signin.GoogleSignInOptions
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r2)
            r5 = 3
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            com.google.android.gms.auth.api.signin.GoogleSignInOptions.l = r4
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>()
            r1 = 0
            com.google.android.gms.common.api.Scope[] r1 = new com.google.android.gms.common.api.Scope[r1]
            r0.add(r3)
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.addAll(r1)
            com.google.android.gms.common.api.Scope r1 = com.google.android.gms.auth.api.signin.GoogleSignInOptions.f52707H
            boolean r1 = r0.contains(r1)
            if (r1 == 0) goto L8b
            com.google.android.gms.common.api.Scope r1 = com.google.android.gms.auth.api.signin.GoogleSignInOptions.f52710y
            boolean r2 = r0.contains(r1)
            if (r2 == 0) goto L8b
            r0.remove(r1)
        L8b:
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r4 = new com.google.android.gms.auth.api.signin.GoogleSignInOptions
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r0)
            r5 = 3
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            Zd.e r0 = new Zd.e
            r0.<init>()
            com.google.android.gms.auth.api.signin.GoogleSignInOptions.CREATOR = r0
            Zd.d r0 = new Zd.d
            r0.<init>()
            com.google.android.gms.auth.api.signin.GoogleSignInOptions.f52708L = r0
            return
    }

    public GoogleSignInOptions(int r1, java.util.ArrayList r2, android.accounts.Account r3, boolean r4, boolean r5, boolean r6, java.lang.String r7, java.lang.String r8, java.util.HashMap r9, java.lang.String r10) {
            r0 = this;
            r0.<init>()
            r0.f52711a = r1
            r0.f52712b = r2
            r0.f52713c = r3
            r0.f52714d = r4
            r0.f52715e = r5
            r0.f52716f = r6
            r0.f52717g = r7
            r0.f52718h = r8
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.Collection r2 = r9.values()
            r1.<init>(r2)
            r0.f52719j = r1
            r0.f52720k = r10
            return
    }

    public static com.google.android.gms.auth.api.signin.GoogleSignInOptions a0(java.lang.String r17) throws org.json.JSONException {
            boolean r0 = android.text.TextUtils.isEmpty(r17)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            org.json.JSONObject r0 = new org.json.JSONObject
            r2 = r17
            r0.<init>(r2)
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            java.lang.String r3 = "scopes"
            org.json.JSONArray r3 = r0.getJSONArray(r3)
            int r4 = r3.length()
            r5 = 0
        L1f:
            if (r5 >= r4) goto L31
            com.google.android.gms.common.api.Scope r6 = new com.google.android.gms.common.api.Scope
            java.lang.String r7 = r3.getString(r5)
            r8 = 1
            r6.<init>(r8, r7)
            r2.add(r6)
            int r5 = r5 + 1
            goto L1f
        L31:
            java.lang.String r3 = "accountName"
            boolean r4 = r0.has(r3)
            if (r4 == 0) goto L3e
            java.lang.String r3 = r0.optString(r3)
            goto L3f
        L3e:
            r3 = r1
        L3f:
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L4e
            android.accounts.Account r4 = new android.accounts.Account
            java.lang.String r5 = "com.google"
            r4.<init>(r3, r5)
            r9 = r4
            goto L4f
        L4e:
            r9 = r1
        L4f:
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r6 = new com.google.android.gms.auth.api.signin.GoogleSignInOptions
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>(r2)
            java.lang.String r2 = "idTokenRequested"
            boolean r10 = r0.getBoolean(r2)
            java.lang.String r2 = "serverAuthRequested"
            boolean r11 = r0.getBoolean(r2)
            java.lang.String r2 = "forceCodeForRefreshToken"
            boolean r12 = r0.getBoolean(r2)
            java.lang.String r2 = "serverClientId"
            boolean r3 = r0.has(r2)
            if (r3 == 0) goto L76
            java.lang.String r2 = r0.optString(r2)
            r13 = r2
            goto L77
        L76:
            r13 = r1
        L77:
            java.lang.String r2 = "hostedDomain"
            boolean r3 = r0.has(r2)
            if (r3 == 0) goto L83
            java.lang.String r1 = r0.optString(r2)
        L83:
            r14 = r1
            java.util.HashMap r15 = new java.util.HashMap
            r15.<init>()
            r16 = 0
            r7 = 3
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r6
    }

    public static java.util.HashMap b0(java.util.ArrayList r3) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            if (r3 != 0) goto L8
            goto L22
        L8:
            java.util.Iterator r3 = r3.iterator()
        Lc:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r3.next()
            ae.a r1 = (p016ae.a) r1
            int r2 = r1.f29054b
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r2, r1)
            goto Lc
        L22:
            return r0
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            java.lang.String r0 = r7.f52717g
            if (r8 != 0) goto L6
            goto L7b
        L6:
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r8 = (com.google.android.gms.auth.api.signin.GoogleSignInOptions) r8     // Catch: java.lang.ClassCastException -> L7b
            java.util.ArrayList r1 = r8.f52712b     // Catch: java.lang.ClassCastException -> L7b
            java.lang.String r2 = r8.f52717g     // Catch: java.lang.ClassCastException -> L7b
            android.accounts.Account r3 = r8.f52713c     // Catch: java.lang.ClassCastException -> L7b
            java.util.ArrayList r4 = r7.f52719j     // Catch: java.lang.ClassCastException -> L7b
            boolean r4 = r4.isEmpty()     // Catch: java.lang.ClassCastException -> L7b
            if (r4 == 0) goto L7b
            java.util.ArrayList r4 = r8.f52719j     // Catch: java.lang.ClassCastException -> L7b
            boolean r4 = r4.isEmpty()     // Catch: java.lang.ClassCastException -> L7b
            if (r4 != 0) goto L1f
            goto L7b
        L1f:
            java.util.ArrayList r4 = r7.f52712b     // Catch: java.lang.ClassCastException -> L7b
            int r5 = r4.size()     // Catch: java.lang.ClassCastException -> L7b
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.ClassCastException -> L7b
            r6.<init>(r1)     // Catch: java.lang.ClassCastException -> L7b
            int r6 = r6.size()     // Catch: java.lang.ClassCastException -> L7b
            if (r5 != r6) goto L7b
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.ClassCastException -> L7b
            r5.<init>(r1)     // Catch: java.lang.ClassCastException -> L7b
            boolean r1 = r4.containsAll(r5)     // Catch: java.lang.ClassCastException -> L7b
            if (r1 != 0) goto L3c
            goto L7b
        L3c:
            android.accounts.Account r1 = r7.f52713c     // Catch: java.lang.ClassCastException -> L7b
            if (r1 != 0) goto L43
            if (r3 != 0) goto L7b
            goto L49
        L43:
            boolean r1 = r1.equals(r3)     // Catch: java.lang.ClassCastException -> L7b
            if (r1 == 0) goto L7b
        L49:
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.ClassCastException -> L7b
            if (r1 == 0) goto L56
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.ClassCastException -> L7b
            if (r0 == 0) goto L7b
            goto L5d
        L56:
            boolean r0 = r0.equals(r2)     // Catch: java.lang.ClassCastException -> L7b
            if (r0 != 0) goto L5d
            goto L7b
        L5d:
            boolean r0 = r7.f52716f     // Catch: java.lang.ClassCastException -> L7b
            boolean r1 = r8.f52716f     // Catch: java.lang.ClassCastException -> L7b
            if (r0 != r1) goto L7b
            boolean r0 = r7.f52714d     // Catch: java.lang.ClassCastException -> L7b
            boolean r1 = r8.f52714d     // Catch: java.lang.ClassCastException -> L7b
            if (r0 != r1) goto L7b
            boolean r0 = r7.f52715e     // Catch: java.lang.ClassCastException -> L7b
            boolean r1 = r8.f52715e     // Catch: java.lang.ClassCastException -> L7b
            if (r0 != r1) goto L7b
            java.lang.String r7 = r7.f52720k     // Catch: java.lang.ClassCastException -> L7b
            java.lang.String r8 = r8.f52720k     // Catch: java.lang.ClassCastException -> L7b
            boolean r7 = android.text.TextUtils.equals(r7, r8)     // Catch: java.lang.ClassCastException -> L7b
            if (r7 == 0) goto L7b
            r7 = 1
            return r7
        L7b:
            r7 = 0
            return r7
    }

    public final int hashCode() {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = r6.f52712b
            int r2 = r1.size()
            r3 = 0
            r4 = r3
        Ld:
            if (r4 >= r2) goto L1d
            java.lang.Object r5 = r1.get(r4)
            com.google.android.gms.common.api.Scope r5 = (com.google.android.gms.common.api.Scope) r5
            java.lang.String r5 = r5.f52821b
            r0.add(r5)
            int r4 = r4 + 1
            goto Ld
        L1d:
            java.util.Collections.sort(r0)
            r1 = 1
            int r1 = r1 * 31
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            android.accounts.Account r1 = r6.f52713c
            int r0 = r0 * 31
            if (r1 != 0) goto L30
            r1 = r3
            goto L34
        L30:
            int r1 = r1.hashCode()
        L34:
            int r0 = r0 + r1
            java.lang.String r1 = r6.f52717g
            int r0 = r0 * 31
            if (r1 != 0) goto L3d
            r1 = r3
            goto L41
        L3d:
            int r1 = r1.hashCode()
        L41:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f52716f
            int r0 = r0 + r1
            boolean r1 = r6.f52714d
            int r0 = r0 * 31
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r6.f52715e
            int r0 = r0 + r1
            java.lang.String r6 = r6.f52720k
            int r0 = r0 * 31
            if (r6 != 0) goto L58
            goto L5c
        L58:
            int r3 = r6.hashCode()
        L5c:
            int r0 = r0 + r3
            return r0
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel r5, int r6) {
            r4 = this;
            r0 = 20293(0x4f45, float:2.8437E-41)
            int r0 = com.google.android.gms.internal.measurement.C4609h0.x(r5, r0)
            r1 = 1
            r2 = 4
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r1, r2)
            int r1 = r4.f52711a
            r5.writeInt(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.ArrayList r3 = r4.f52712b
            r1.<init>(r3)
            r3 = 2
            com.google.android.gms.internal.measurement.C4609h0.v(r5, r3, r1)
            r1 = 3
            android.accounts.Account r3 = r4.f52713c
            com.google.android.gms.internal.measurement.C4609h0.r(r5, r1, r3, r6)
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r2, r2)
            boolean r6 = r4.f52714d
            r5.writeInt(r6)
            r6 = 5
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r2)
            boolean r6 = r4.f52715e
            r5.writeInt(r6)
            r6 = 6
            com.google.android.gms.internal.measurement.C4609h0.w(r5, r6, r2)
            boolean r6 = r4.f52716f
            r5.writeInt(r6)
            r6 = 7
            java.lang.String r1 = r4.f52717g
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r6, r1)
            r6 = 8
            java.lang.String r1 = r4.f52718h
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r6, r1)
            java.util.ArrayList r6 = r4.f52719j
            r1 = 9
            com.google.android.gms.internal.measurement.C4609h0.v(r5, r1, r6)
            r6 = 10
            java.lang.String r4 = r4.f52720k
            com.google.android.gms.internal.measurement.C4609h0.s(r5, r6, r4)
            com.google.android.gms.internal.measurement.C4609h0.y(r5, r0)
            return
    }
}
