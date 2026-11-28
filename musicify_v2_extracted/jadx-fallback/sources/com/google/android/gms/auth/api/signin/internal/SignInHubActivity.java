package com.google.android.gms.auth.api.signin.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@com.google.android.gms.common.annotation.KeepName
public class SignInHubActivity extends androidx.fragment.app.ActivityC2871t {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static boolean f52735h0 = false;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f52736c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public com.google.android.gms.auth.api.signin.internal.SignInConfiguration f52737d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f52738e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f52739f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public android.content.Intent f52740g0;

    public SignInHubActivity() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f52736c0 = r0
            return
    }

    public final void O() {
            r9 = this;
            androidx.loader.app.LoaderManagerImpl r0 = androidx.loader.app.a.a(r9)
            ae.u r1 = new ae.u
            r1.<init>(r9)
            androidx.loader.app.LoaderManagerImpl$a r2 = r0.f31601b
            boolean r3 = r2.f31604b
            if (r3 != 0) goto L7e
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            android.os.Looper r4 = android.os.Looper.myLooper()
            if (r3 != r4) goto L76
            F.c0<androidx.loader.app.LoaderManagerImpl$LoaderInfo> r3 = r2.f31603a
            r4 = 0
            java.lang.Object r5 = r3.e(r4)
            androidx.loader.app.LoaderManagerImpl$LoaderInfo r5 = (androidx.loader.app.LoaderManagerImpl.LoaderInfo) r5
            java.lang.Object r0 = r0.f31600a
            if (r5 != 0) goto L70
            java.lang.Class<ae.f> r5 = p016ae.f.class
            java.lang.String r6 = "Object returned from onCreateLoader must not be a non-static inner member class: "
            r7 = 1
            r2.f31604b = r7     // Catch: java.lang.Throwable -> L59
            ae.f r7 = new ae.f     // Catch: java.lang.Throwable -> L59
            java.util.Set r8 = p227ke.g.f62881a     // Catch: java.lang.Throwable -> L59
            monitor-enter(r8)     // Catch: java.lang.Throwable -> L59
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L6a
            r7.<init>(r9, r8)     // Catch: java.lang.Throwable -> L59
            boolean r9 = r5.isMemberClass()     // Catch: java.lang.Throwable -> L59
            if (r9 == 0) goto L5b
            int r9 = r5.getModifiers()     // Catch: java.lang.Throwable -> L59
            boolean r9 = java.lang.reflect.Modifier.isStatic(r9)     // Catch: java.lang.Throwable -> L59
            if (r9 == 0) goto L47
            goto L5b
        L47:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L59
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L59
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L59
            r0.append(r7)     // Catch: java.lang.Throwable -> L59
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L59
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L59
            throw r9     // Catch: java.lang.Throwable -> L59
        L59:
            r9 = move-exception
            goto L6d
        L5b:
            androidx.loader.app.LoaderManagerImpl$LoaderInfo r9 = new androidx.loader.app.LoaderManagerImpl$LoaderInfo     // Catch: java.lang.Throwable -> L59
            r5 = 0
            r9.<init>(r4, r5, r7, r5)     // Catch: java.lang.Throwable -> L59
            r3.g(r4, r9)     // Catch: java.lang.Throwable -> L59
            r2.f31604b = r4
            r9.setCallback(r0, r1)
            goto L73
        L6a:
            r9 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L6a
            throw r9     // Catch: java.lang.Throwable -> L59
        L6d:
            r2.f31604b = r4
            throw r9
        L70:
            r5.setCallback(r0, r1)
        L73:
            com.google.android.gms.auth.api.signin.internal.SignInHubActivity.f52735h0 = r4
            return
        L76:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "initLoader must be called on the main thread"
            r9.<init>(r0)
            throw r9
        L7e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Called while creating a loader"
            r9.<init>(r0)
            throw r9
    }

    public final void P(int r3) {
            r2 = this;
            com.google.android.gms.common.api.Status r0 = new com.google.android.gms.common.api.Status
            r1 = 0
            r0.<init>(r3, r1, r1, r1)
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            java.lang.String r1 = "googleSignInStatus"
            r3.putExtra(r1, r0)
            r0 = 0
            r2.setResult(r0, r3)
            r2.finish()
            com.google.android.gms.auth.api.signin.internal.SignInHubActivity.f52735h0 = r0
            return
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(android.view.accessibility.AccessibilityEvent r1) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity
    public final void onActivityResult(int r4, int r5, android.content.Intent r6) {
            r3 = this;
            boolean r0 = r3.f52736c0
            if (r0 == 0) goto L5
            goto Le
        L5:
            r0 = 0
            r3.setResult(r0)
            r0 = 40962(0xa002, float:5.74E-41)
            if (r4 == r0) goto Lf
        Le:
            return
        Lf:
            r4 = 8
            if (r6 == 0) goto L62
            java.lang.String r0 = "signInAccount"
            android.os.Parcelable r0 = r6.getParcelableExtra(r0)
            com.google.android.gms.auth.api.signin.SignInAccount r0 = (com.google.android.gms.auth.api.signin.SignInAccount) r0
            if (r0 == 0) goto L4a
            com.google.android.gms.auth.api.signin.GoogleSignInAccount r0 = r0.f52731b
            if (r0 == 0) goto L4a
            ae.n r1 = p016ae.n.a(r3)
            com.google.android.gms.auth.api.signin.internal.SignInConfiguration r4 = r3.f52737d0
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r4 = r4.f52734b
            monitor-enter(r1)
            java.lang.Object r2 = r1.f29070a     // Catch: java.lang.Throwable -> L47
            ae.b r2 = (p016ae.b) r2     // Catch: java.lang.Throwable -> L47
            r2.c(r0, r4)     // Catch: java.lang.Throwable -> L47
            monitor-exit(r1)
            java.lang.String r4 = "signInAccount"
            r6.removeExtra(r4)
            java.lang.String r4 = "googleSignInAccount"
            r6.putExtra(r4, r0)
            r4 = 1
            r3.f52738e0 = r4
            r3.f52739f0 = r5
            r3.f52740g0 = r6
            r3.O()
            return
        L47:
            r3 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L47
            throw r3
        L4a:
            java.lang.String r5 = "errorCode"
            boolean r5 = r6.hasExtra(r5)
            if (r5 == 0) goto L62
            java.lang.String r5 = "errorCode"
            int r4 = r6.getIntExtra(r5, r4)
            r5 = 13
            if (r4 != r5) goto L5e
            r4 = 12501(0x30d5, float:1.7518E-41)
        L5e:
            r3.P(r4)
            return
        L62:
            r3.P(r4)
            return
    }

    @Override // androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r6) {
            r5 = this;
            super.onCreate(r6)
            android.content.Intent r0 = r5.getIntent()
            java.lang.String r1 = r0.getAction()
            r2 = 12500(0x30d4, float:1.7516E-41)
            if (r1 != 0) goto L13
            r5.P(r2)
            return
        L13:
            java.lang.String r3 = "com.google.android.gms.auth.NO_IMPL"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L1f
            r5.P(r2)
            return
        L1f:
            java.lang.String r2 = "com.google.android.gms.auth.GOOGLE_SIGN_IN"
            boolean r3 = r1.equals(r2)
            if (r3 != 0) goto L41
            java.lang.String r3 = "com.google.android.gms.auth.APPAUTH_SIGN_IN"
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L30
            goto L41
        L30:
            java.lang.String r6 = r0.getAction()
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r0 = "Unknown action: "
            r0.concat(r6)
            r5.finish()
            return
        L41:
            java.lang.String r3 = "config"
            android.os.Bundle r0 = r0.getBundleExtra(r3)
            r4 = 0
            if (r0 != 0) goto L51
            r5.setResult(r4)
            r5.finish()
            return
        L51:
            android.os.Parcelable r0 = r0.getParcelable(r3)
            com.google.android.gms.auth.api.signin.internal.SignInConfiguration r0 = (com.google.android.gms.auth.api.signin.internal.SignInConfiguration) r0
            if (r0 != 0) goto L60
            r5.setResult(r4)
            r5.finish()
            return
        L60:
            r5.f52737d0 = r0
            if (r6 != 0) goto La0
            boolean r6 = com.google.android.gms.auth.api.signin.internal.SignInHubActivity.f52735h0
            if (r6 == 0) goto L71
            r5.setResult(r4)
            r6 = 12502(0x30d6, float:1.7519E-41)
            r5.P(r6)
            return
        L71:
            r6 = 1
            com.google.android.gms.auth.api.signin.internal.SignInHubActivity.f52735h0 = r6
            android.content.Intent r0 = new android.content.Intent
            r0.<init>(r1)
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L85
            java.lang.String r1 = "com.google.android.gms"
            r0.setPackage(r1)
            goto L8c
        L85:
            java.lang.String r1 = r5.getPackageName()
            r0.setPackage(r1)
        L8c:
            com.google.android.gms.auth.api.signin.internal.SignInConfiguration r1 = r5.f52737d0
            r0.putExtra(r3, r1)
            r1 = 40962(0xa002, float:5.74E-41)
            r5.startActivityForResult(r0, r1)     // Catch: android.content.ActivityNotFoundException -> L98
            return
        L98:
            r5.f52736c0 = r6
            r6 = 17
            r5.P(r6)
            goto Lc8
        La0:
            java.lang.String r0 = "signingInGoogleApiClients"
            boolean r0 = r6.getBoolean(r0)
            r5.f52738e0 = r0
            if (r0 == 0) goto Lc8
            java.lang.String r0 = "signInResultCode"
            int r0 = r6.getInt(r0)
            r5.f52739f0 = r0
            java.lang.String r0 = "signInResultData"
            android.os.Parcelable r6 = r6.getParcelable(r0)
            android.content.Intent r6 = (android.content.Intent) r6
            if (r6 != 0) goto Lc3
            r5.setResult(r4)
            r5.finish()
            return
        Lc3:
            r5.f52740g0 = r6
            r5.O()
        Lc8:
            return
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onDestroy() {
            r0 = this;
            super.onDestroy()
            r0 = 0
            com.google.android.gms.auth.api.signin.internal.SignInHubActivity.f52735h0 = r0
            return
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            super.onSaveInstanceState(r3)
            java.lang.String r0 = "signingInGoogleApiClients"
            boolean r1 = r2.f52738e0
            r3.putBoolean(r0, r1)
            boolean r0 = r2.f52738e0
            if (r0 == 0) goto L1c
            int r0 = r2.f52739f0
            java.lang.String r1 = "signInResultCode"
            r3.putInt(r1, r0)
            android.content.Intent r2 = r2.f52740g0
            java.lang.String r0 = "signInResultData"
            r3.putParcelable(r0, r2)
        L1c:
            return
    }
}
