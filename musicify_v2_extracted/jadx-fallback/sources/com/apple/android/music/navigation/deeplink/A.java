package com.apple.android.music.navigation.deeplink;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.navigation.deeplink.A f45557a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static com.apple.android.music.navigation.deeplink.A.a f45558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Nj.C1722s f45559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f45560d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f45561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f45562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f45563c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.lang.String f45564d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final java.lang.String f45565e;

        public a(int r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, boolean r5) {
                r0 = this;
                r0.<init>()
                r0.f45561a = r1
                r0.f45562b = r2
                r0.f45563c = r5
                r0.f45564d = r3
                r0.f45565e = r4
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.navigation.deeplink.A.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.navigation.deeplink.A$a r5 = (com.apple.android.music.navigation.deeplink.A.a) r5
                int r1 = r5.f45561a
                int r3 = r4.f45561a
                if (r3 == r1) goto L13
                return r2
            L13:
                java.lang.String r1 = r4.f45562b
                java.lang.String r3 = r5.f45562b
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L1e
                return r2
            L1e:
                boolean r1 = r4.f45563c
                boolean r3 = r5.f45563c
                if (r1 == r3) goto L25
                return r2
            L25:
                java.lang.String r1 = r4.f45564d
                java.lang.String r3 = r5.f45564d
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L30
                return r2
            L30:
                java.lang.String r4 = r4.f45565e
                java.lang.String r5 = r5.f45565e
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L3b
                return r2
            L3b:
                return r0
        }

        public final int hashCode() {
                r4 = this;
                int r0 = r4.f45561a
                int r0 = java.lang.Integer.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                r2 = 0
                java.lang.String r3 = r4.f45562b
                if (r3 != 0) goto L10
                r3 = r2
                goto L14
            L10:
                int r3 = r3.hashCode()
            L14:
                int r0 = r0 + r3
                int r0 = r0 * r1
                boolean r3 = r4.f45563c
                int r0 = F9.j.b(r0, r1, r3)
                java.lang.String r3 = r4.f45564d
                if (r3 != 0) goto L22
                r3 = r2
                goto L26
            L22:
                int r3 = r3.hashCode()
            L26:
                int r0 = r0 + r3
                int r0 = r0 * r1
                java.lang.String r4 = r4.f45565e
                if (r4 != 0) goto L2d
                goto L31
            L2d:
                int r2 = r4.hashCode()
            L31:
                int r0 = r0 + r2
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PendingSdkAuthRequest(sdkVersion="
                r0.<init>(r1)
                int r1 = r2.f45561a
                r0.append(r1)
                java.lang.String r1 = ", referrerAppPackage="
                r0.append(r1)
                java.lang.String r1 = r2.f45562b
                r0.append(r1)
                java.lang.String r1 = ", isInstallReferrerDeeplink="
                r0.append(r1)
                boolean r1 = r2.f45563c
                r0.append(r1)
                java.lang.String r1 = ", devToken="
                r0.append(r1)
                java.lang.String r1 = r2.f45564d
                r0.append(r1)
                java.lang.String r1 = ", appName="
                r0.append(r1)
                java.lang.String r2 = r2.f45565e
                java.lang.String r1 = ")"
                java.lang.String r2 = J3.B.a(r0, r2, r1)
                return r2
        }
    }

    static {
            com.apple.android.music.navigation.deeplink.A r0 = new com.apple.android.music.navigation.deeplink.A
            r0.<init>()
            com.apple.android.music.navigation.deeplink.A.f45557a = r0
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.navigation.deeplink.A> r1 = com.apple.android.music.navigation.deeplink.A.class
            vi.d r0 = r0.b(r1)
            r0.i()
            return
    }

    public A() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void b(int r2, android.content.Intent r3) {
            Nj.s r0 = com.apple.android.music.navigation.deeplink.A.f45559c
            if (r0 == 0) goto Lc
            com.apple.android.music.navigation.deeplink.D r1 = new com.apple.android.music.navigation.deeplink.D
            r1.<init>(r2, r3)
            r0.m0(r1)
        Lc:
            r2 = 0
            com.apple.android.music.navigation.deeplink.A.f45559c = r2
            com.apple.android.music.navigation.deeplink.A.f45558b = r2
            r2 = 0
            com.apple.android.music.navigation.deeplink.A.f45560d = r2
            return
    }

    public static void c(int r6, android.content.Intent r7, androidx.fragment.app.ActivityC2871t r8) {
            com.apple.android.music.navigation.deeplink.A$a r0 = com.apple.android.music.navigation.deeplink.A.f45558b
            java.util.Objects.toString(r7)
            if (r0 == 0) goto L7c
            boolean r1 = r0.f45563c
            if (r1 == 0) goto L7c
            r1 = 3
            int r2 = r0.f45561a
            if (r2 >= r1) goto L7c
            java.lang.String r1 = "music_user_token"
            if (r7 == 0) goto L19
            java.lang.String r2 = r7.getStringExtra(r1)
            goto L1a
        L19:
            r2 = 0
        L1a:
            if (r2 == 0) goto L20
            int r2 = r2.length()
        L20:
            android.net.Uri$Builder r2 = new android.net.Uri$Builder
            r2.<init>()
            java.lang.String r3 = "musicsdk"
            android.net.Uri$Builder r2 = r2.scheme(r3)
            java.lang.String r3 = r0.f45562b
            android.net.Uri$Builder r2 = r2.authority(r3)
            java.lang.String r4 = "authenticateresult"
            android.net.Uri$Builder r2 = r2.appendPath(r4)
            if (r7 == 0) goto L70
            java.lang.String r1 = r7.getStringExtra(r1)
            if (r1 == 0) goto L50
            int r4 = r1.length()
            if (r4 != 0) goto L46
            goto L50
        L46:
            java.lang.String r4 = "usertoken"
            java.lang.String r1 = android.net.Uri.encode(r1)
            r2.appendQueryParameter(r4, r1)
            goto L70
        L50:
            java.lang.String r1 = "music_user_token_error"
            boolean r4 = r7.hasExtra(r1)
            if (r4 == 0) goto L70
            Ca.d r4 = Ca.d.UNKNOWN
            int r5 = r4.a()
            r7.getIntExtra(r1, r5)
            int r4 = r4.a()
            int r4 = r7.getIntExtra(r1, r4)
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r2.appendQueryParameter(r1, r4)
        L70:
            android.net.Uri r1 = r2.build()
            java.lang.String r2 = "build(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            d(r8, r3, r1)
        L7c:
            b(r6, r7)
            if (r0 == 0) goto L8a
            boolean r6 = r0.f45563c
            if (r6 == 0) goto L86
            goto L8a
        L86:
            r6 = 1
            r8.moveTaskToBack(r6)
        L8a:
            return
    }

    public static void d(androidx.fragment.app.ActivityC2871t r4, java.lang.String r5, android.net.Uri r6) {
            if (r5 == 0) goto L50
            int r0 = r5.length()
            if (r0 != 0) goto L9
            goto L50
        L9:
            java.util.Objects.toString(r6)
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.VIEW"
            r0.<init>(r1)
            r0.setData(r6)
            r0.setPackage(r5)
            r5 = 268435456(0x10000000, float:2.524355E-29)
            r0.setFlags(r5)
            r4.startActivity(r0)     // Catch: java.lang.SecurityException -> L22 android.content.ActivityNotFoundException -> L50
            return
        L22:
            r4 = move-exception
            java.util.Objects.toString(r6)
            com.google.firebase.crashlytics.FirebaseCrashlytics r5 = com.google.firebase.crashlytics.FirebaseCrashlytics.getInstance()
            java.lang.Throwable r0 = new java.lang.Throwable
            lb.b r1 = D1.v.e()
            java.lang.String r1 = r1.k()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "SecurityException! musicSDK return uri: "
            r2.<init>(r3)
            r2.append(r6)
            java.lang.String r6 = ", storefront: "
            r2.append(r6)
            r2.append(r1)
            java.lang.String r6 = r2.toString()
            r0.<init>(r6, r4)
            r5.recordException(r0)
        L50:
            return
    }

    public static final void e(androidx.fragment.app.ActivityC2871t r3, android.os.Bundle r4, java.lang.String r5) {
            boolean r0 = r3 instanceof com.apple.android.music.common.MainActivity
            if (r0 != 0) goto L2d
            com.apple.android.music.navigation.deeplink.A r4 = com.apple.android.music.navigation.deeplink.A.f45557a
            r0 = 0
            r1 = 0
            if (r5 == 0) goto L26
            r4.getClass()
            androidx.fragment.app.H r3 = r3.M()
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r2 = "sdk_auth_result_code"
            r4.putInt(r2, r1)
            java.lang.String r1 = "sdk_auth_result_data"
            r4.putParcelable(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r3.g0(r5, r4)
            return
        L26:
            r4.getClass()
            b(r1, r0)
            return
        L2d:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>(r4)
            java.lang.String r4 = "sdk_auth_result_key"
            r0.putString(r4, r5)
            r4 = 4
            r5 = 2131364208(0x7f0a0970, float:1.8348247E38)
            M9.p.d(r3, r5, r0, r4)
            return
    }

    public static void f(java.lang.String r3, java.lang.String r4, java.lang.String r5, androidx.fragment.app.ActivityC2871t r6) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "url"
            java.lang.String r2 = "https://finance-app.itunes.apple.com/sdkSubscribe"
            r0.putString(r1, r2)
            java.lang.String r1 = "developer_token"
            r0.putString(r1, r3)
            java.lang.String r3 = "sdk_app_package"
            r0.putString(r3, r5)
            java.lang.String r3 = "sdk_app_name"
            r0.putString(r3, r4)
            r3 = 0
            e(r6, r0, r3)
            return
    }

    public final java.lang.Object a(p150gi.c r8) {
            r7 = this;
            boolean r0 = r8 instanceof com.apple.android.music.navigation.deeplink.B
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.navigation.deeplink.B r0 = (com.apple.android.music.navigation.deeplink.B) r0
            int r1 = r0.f45568c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45568c = r1
            goto L18
        L13:
            com.apple.android.music.navigation.deeplink.B r0 = new com.apple.android.music.navigation.deeplink.B
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r7 = r0.f45566a
            fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.f45568c
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L33
            if (r1 != r3) goto L2b
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L29
            goto L4e
        L29:
            r7 = move-exception
            goto L57
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            p020ai.r.b(r7)
            Nj.s r7 = new Nj.s
            r7.<init>()
            com.apple.android.music.navigation.deeplink.A.f45559c = r7
            com.apple.android.music.navigation.deeplink.C r1 = new com.apple.android.music.navigation.deeplink.C     // Catch: java.lang.Throwable -> L29
            r1.<init>(r7, r4)     // Catch: java.lang.Throwable -> L29
            r0.f45568c = r3     // Catch: java.lang.Throwable -> L29
            r5 = 300000(0x493e0, double:1.482197E-318)
            java.lang.Object r7 = Nj.S0.d(r5, r1, r0)     // Catch: java.lang.Throwable -> L29
            if (r7 != r8) goto L4e
            return r8
        L4e:
            com.apple.android.music.navigation.deeplink.D r7 = (com.apple.android.music.navigation.deeplink.D) r7     // Catch: java.lang.Throwable -> L29
            com.apple.android.music.navigation.deeplink.A.f45558b = r4
            com.apple.android.music.navigation.deeplink.A.f45559c = r4
            com.apple.android.music.navigation.deeplink.A.f45560d = r2
            return r7
        L57:
            com.apple.android.music.navigation.deeplink.A.f45558b = r4
            com.apple.android.music.navigation.deeplink.A.f45559c = r4
            com.apple.android.music.navigation.deeplink.A.f45560d = r2
            throw r7
    }
}
