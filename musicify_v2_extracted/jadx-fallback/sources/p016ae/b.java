package p016ae;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.util.concurrent.locks.ReentrantLock f29056c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p016ae.b f29057d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.concurrent.locks.ReentrantLock f29058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.SharedPreferences f29059b;

    static {
            java.util.concurrent.locks.ReentrantLock r0 = new java.util.concurrent.locks.ReentrantLock
            r0.<init>()
            p016ae.b.f29056c = r0
            return
    }

    public b(android.content.Context r3) {
            r2 = this;
            r2.<init>()
            java.util.concurrent.locks.ReentrantLock r0 = new java.util.concurrent.locks.ReentrantLock
            r0.<init>()
            r2.f29058a = r0
            java.lang.String r0 = "com.google.android.gms.signin"
            r1 = 0
            android.content.SharedPreferences r3 = r3.getSharedPreferences(r0, r1)
            r2.f29059b = r3
            return
    }

    public static p016ae.b a(android.content.Context r2) {
            p283ne.C5538m.h(r2)
            java.util.concurrent.locks.ReentrantLock r0 = p016ae.b.f29056c
            r0.lock()
            ae.b r1 = p016ae.b.f29057d     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1a
            ae.b r1 = new ae.b     // Catch: java.lang.Throwable -> L18
            android.content.Context r2 = r2.getApplicationContext()     // Catch: java.lang.Throwable -> L18
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L18
            p016ae.b.f29057d = r1     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r2 = move-exception
            goto L20
        L1a:
            ae.b r2 = p016ae.b.f29057d     // Catch: java.lang.Throwable -> L18
            r0.unlock()
            return r2
        L20:
            r0.unlock()
            throw r2
    }

    public static final java.lang.String f(java.lang.String r3, java.lang.String r4) {
            java.lang.String r0 = java.lang.String.valueOf(r4)
            int r0 = r0.length()
            int r1 = r3.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r1 = r1 + 1
            int r1 = r1 + r0
            r2.<init>(r1)
            java.lang.String r0 = ":"
            java.lang.String r3 = F9.k.c(r2, r3, r0, r4)
            return r3
    }

    public final com.google.android.gms.auth.api.signin.GoogleSignInAccount b() {
            r2 = this;
            java.lang.String r0 = "defaultGoogleSignInAccount"
            java.lang.String r0 = r2.e(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto Ld
            goto L1e
        Ld:
            java.lang.String r1 = "googleSignInAccount"
            java.lang.String r0 = f(r1, r0)
            java.lang.String r2 = r2.e(r0)
            if (r2 == 0) goto L1e
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r2 = com.google.android.gms.auth.api.signin.GoogleSignInAccount.b0(r2)     // Catch: org.json.JSONException -> L1e
            return r2
        L1e:
            r2 = 0
            return r2
    }

    public final void c(com.google.android.gms.auth.api.signin.GoogleSignInAccount r9, com.google.android.gms.auth.api.signin.GoogleSignInOptions r10) {
            r8 = this;
            p283ne.C5538m.h(r9)
            p283ne.C5538m.h(r10)
            java.lang.String r0 = "defaultGoogleSignInAccount"
            java.lang.String r1 = r9.f52703h
            r8.d(r0, r1)
            java.lang.String r0 = "googleSignInAccount"
            java.lang.String r0 = f(r0, r1)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r3 = r9.f52696a     // Catch: org.json.JSONException -> L120
            if (r3 == 0) goto L21
            java.lang.String r4 = "id"
            r2.put(r4, r3)     // Catch: org.json.JSONException -> L120
        L21:
            java.lang.String r3 = r9.f52697b     // Catch: org.json.JSONException -> L120
            if (r3 == 0) goto L2a
            java.lang.String r4 = "tokenId"
            r2.put(r4, r3)     // Catch: org.json.JSONException -> L120
        L2a:
            java.lang.String r3 = r9.f52698c     // Catch: org.json.JSONException -> L120
            if (r3 == 0) goto L33
            java.lang.String r4 = "email"
            r2.put(r4, r3)     // Catch: org.json.JSONException -> L120
        L33:
            java.lang.String r3 = r9.f52699d     // Catch: org.json.JSONException -> L120
            if (r3 == 0) goto L3c
            java.lang.String r4 = "displayName"
            r2.put(r4, r3)     // Catch: org.json.JSONException -> L120
        L3c:
            java.lang.String r3 = r9.f52705k     // Catch: org.json.JSONException -> L120
            if (r3 == 0) goto L45
            java.lang.String r4 = "givenName"
            r2.put(r4, r3)     // Catch: org.json.JSONException -> L120
        L45:
            java.lang.String r3 = r9.l     // Catch: org.json.JSONException -> L120
            if (r3 == 0) goto L4e
            java.lang.String r4 = "familyName"
            r2.put(r4, r3)     // Catch: org.json.JSONException -> L120
        L4e:
            android.net.Uri r3 = r9.f52700e     // Catch: org.json.JSONException -> L120
            if (r3 == 0) goto L5b
            java.lang.String r4 = "photoUrl"
            java.lang.String r3 = r3.toString()     // Catch: org.json.JSONException -> L120
            r2.put(r4, r3)     // Catch: org.json.JSONException -> L120
        L5b:
            java.lang.String r3 = r9.f52701f     // Catch: org.json.JSONException -> L120
            java.lang.String r4 = "serverAuthCode"
            if (r3 == 0) goto L64
            r2.put(r4, r3)     // Catch: org.json.JSONException -> L120
        L64:
            java.lang.String r3 = "expirationTime"
            long r5 = r9.f52702g     // Catch: org.json.JSONException -> L120
            r2.put(r3, r5)     // Catch: org.json.JSONException -> L120
            java.lang.String r3 = "obfuscatedIdentifier"
            r2.put(r3, r1)     // Catch: org.json.JSONException -> L120
            org.json.JSONArray r3 = new org.json.JSONArray     // Catch: org.json.JSONException -> L120
            r3.<init>()     // Catch: org.json.JSONException -> L120
            java.util.ArrayList r9 = r9.f52704j     // Catch: org.json.JSONException -> L120
            int r5 = r9.size()     // Catch: org.json.JSONException -> L120
            com.google.android.gms.common.api.Scope[] r5 = new com.google.android.gms.common.api.Scope[r5]     // Catch: org.json.JSONException -> L120
            java.lang.Object[] r9 = r9.toArray(r5)     // Catch: org.json.JSONException -> L120
            com.google.android.gms.common.api.Scope[] r9 = (com.google.android.gms.common.api.Scope[]) r9     // Catch: org.json.JSONException -> L120
            Zd.b r5 = Zd.b.f28331a     // Catch: org.json.JSONException -> L120
            java.util.Arrays.sort(r9, r5)     // Catch: org.json.JSONException -> L120
            int r5 = r9.length     // Catch: org.json.JSONException -> L120
            r6 = 0
        L8a:
            if (r6 >= r5) goto L96
            r7 = r9[r6]     // Catch: org.json.JSONException -> L120
            java.lang.String r7 = r7.f52821b     // Catch: org.json.JSONException -> L120
            r3.put(r7)     // Catch: org.json.JSONException -> L120
            int r6 = r6 + 1
            goto L8a
        L96:
            java.lang.String r9 = "grantedScopes"
            r2.put(r9, r3)     // Catch: org.json.JSONException -> L120
            r2.remove(r4)
            java.lang.String r9 = r2.toString()
            r8.d(r0, r9)
            java.lang.String r9 = "googleSignInOptions"
            java.lang.String r9 = f(r9, r1)
            java.lang.String r0 = r10.f52718h
            java.lang.String r1 = r10.f52717g
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            org.json.JSONArray r3 = new org.json.JSONArray     // Catch: org.json.JSONException -> L119
            r3.<init>()     // Catch: org.json.JSONException -> L119
            java.util.ArrayList r4 = r10.f52712b     // Catch: org.json.JSONException -> L119
            Zd.d r5 = com.google.android.gms.auth.api.signin.GoogleSignInOptions.f52708L     // Catch: org.json.JSONException -> L119
            java.util.Collections.sort(r4, r5)     // Catch: org.json.JSONException -> L119
            java.util.Iterator r4 = r4.iterator()     // Catch: org.json.JSONException -> L119
        Lc4:
            boolean r5 = r4.hasNext()     // Catch: org.json.JSONException -> L119
            if (r5 == 0) goto Ld6
            java.lang.Object r5 = r4.next()     // Catch: org.json.JSONException -> L119
            com.google.android.gms.common.api.Scope r5 = (com.google.android.gms.common.api.Scope) r5     // Catch: org.json.JSONException -> L119
            java.lang.String r5 = r5.f52821b     // Catch: org.json.JSONException -> L119
            r3.put(r5)     // Catch: org.json.JSONException -> L119
            goto Lc4
        Ld6:
            java.lang.String r4 = "scopes"
            r2.put(r4, r3)     // Catch: org.json.JSONException -> L119
            android.accounts.Account r3 = r10.f52713c     // Catch: org.json.JSONException -> L119
            if (r3 == 0) goto Le6
            java.lang.String r4 = "accountName"
            java.lang.String r3 = r3.name     // Catch: org.json.JSONException -> L119
            r2.put(r4, r3)     // Catch: org.json.JSONException -> L119
        Le6:
            java.lang.String r3 = "idTokenRequested"
            boolean r4 = r10.f52714d     // Catch: org.json.JSONException -> L119
            r2.put(r3, r4)     // Catch: org.json.JSONException -> L119
            java.lang.String r3 = "forceCodeForRefreshToken"
            boolean r4 = r10.f52716f     // Catch: org.json.JSONException -> L119
            r2.put(r3, r4)     // Catch: org.json.JSONException -> L119
            java.lang.String r3 = "serverAuthRequested"
            boolean r10 = r10.f52715e     // Catch: org.json.JSONException -> L119
            r2.put(r3, r10)     // Catch: org.json.JSONException -> L119
            boolean r10 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> L119
            if (r10 != 0) goto L106
            java.lang.String r10 = "serverClientId"
            r2.put(r10, r1)     // Catch: org.json.JSONException -> L119
        L106:
            boolean r10 = android.text.TextUtils.isEmpty(r0)     // Catch: org.json.JSONException -> L119
            if (r10 != 0) goto L111
            java.lang.String r10 = "hostedDomain"
            r2.put(r10, r0)     // Catch: org.json.JSONException -> L119
        L111:
            java.lang.String r10 = r2.toString()
            r8.d(r9, r10)
            return
        L119:
            r8 = move-exception
            java.lang.RuntimeException r9 = new java.lang.RuntimeException
            r9.<init>(r8)
            throw r9
        L120:
            r8 = move-exception
            java.lang.RuntimeException r9 = new java.lang.RuntimeException
            r9.<init>(r8)
            throw r9
    }

    public final void d(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r1.f29058a
            r0.lock()
            android.content.SharedPreferences r1 = r1.f29059b     // Catch: java.lang.Throwable -> L16
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch: java.lang.Throwable -> L16
            android.content.SharedPreferences$Editor r1 = r1.putString(r2, r3)     // Catch: java.lang.Throwable -> L16
            r1.apply()     // Catch: java.lang.Throwable -> L16
            r0.unlock()
            return
        L16:
            r1 = move-exception
            r0.unlock()
            throw r1
    }

    public final java.lang.String e(java.lang.String r3) {
            r2 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r2.f29058a
            r0.lock()
            android.content.SharedPreferences r2 = r2.f29059b     // Catch: java.lang.Throwable -> L10
            r1 = 0
            java.lang.String r2 = r2.getString(r3, r1)     // Catch: java.lang.Throwable -> L10
            r0.unlock()
            return r2
        L10:
            r2 = move-exception
            r0.unlock()
            throw r2
    }
}
