package com.apple.android.music.commerce.activities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ChromeTabsActivity extends com.apple.android.music.commerce.activities.StoreBaseActivity {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final /* synthetic */ int f39946u0 = 0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public com.apple.android.music.commerce.activities.a f39947o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public java.lang.String f39948p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public java.lang.String f39949q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public java.lang.String f39950r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f39951s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f39952t0;

    public ChromeTabsActivity() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f39951s0 = r0
            r1.f39952t0 = r0
            return
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            android.content.Intent r2 = r1.getIntent()
            android.os.Bundle r2 = r2.getExtras()
            if (r2 == 0) goto L35
            java.lang.String r0 = "original_url"
            java.lang.String r0 = r2.getString(r0)
            r1.f39948p0 = r0
            java.lang.String r0 = "javascript_callback"
            java.lang.String r0 = r2.getString(r0)
            r1.f39949q0 = r0
            java.lang.String r0 = "javascript_url_tag"
            java.lang.String r2 = r2.getString(r0)
            r1.f39950r0 = r2
            java.lang.String r2 = r1.f39948p0
            if (r2 == 0) goto L31
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L30
            goto L31
        L30:
            return
        L31:
            r1.finish()
            return
        L35:
            r1.finish()
            return
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onDestroy() {
            r1 = this;
            super.onDestroy()
            com.apple.android.music.commerce.activities.a r0 = r1.f39947o0
            if (r0 == 0) goto Ld
            r1.unbindService(r0)
            r0 = 0
            r1.f39947o0 = r0
        Ld:
            return
    }

    @Override // p089e.i, android.app.Activity
    public final void onNewIntent(android.content.Intent r3) {
            r2 = this;
            super.onNewIntent(r3)
            android.net.Uri r0 = r3.getData()
            java.util.Objects.toString(r0)
            com.apple.android.music.commerce.activities.a r0 = r2.f39947o0
            java.util.Objects.toString(r0)
            android.content.ComponentName r0 = r2.getCallingActivity()
            java.util.Objects.toString(r0)
            android.net.Uri r0 = r3.getData()
            if (r0 == 0) goto L59
            android.net.Uri r0 = r3.getData()
            java.lang.String r0 = r0.getScheme()
            java.lang.String r1 = "content"
            boolean r0 = r1.equalsIgnoreCase(r0)
            if (r0 == 0) goto L2d
            goto L59
        L2d:
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            android.net.Uri r1 = r3.getData()
            if (r1 == 0) goto L3f
            android.net.Uri r3 = r3.getData()
            r0.setData(r3)
        L3f:
            java.lang.String r3 = "javascript_callback"
            java.lang.String r1 = r2.f39949q0
            r0.putExtra(r3, r1)
            java.lang.String r3 = "javascript_url_tag"
            java.lang.String r1 = r2.f39950r0
            r0.putExtra(r3, r1)
            android.net.Uri r3 = r0.getData()
            java.util.Objects.toString(r3)
            r3 = -1
            r2.setResult(r3, r0)
            goto L5d
        L59:
            r3 = 0
            r2.setResult(r3)
        L5d:
            r2.finish()
            return
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStart() {
            r11 = this;
            super.onStart()
            com.apple.android.music.commerce.activities.a r0 = r11.f39947o0
            java.util.Objects.toString(r0)
            r11.toString()
            boolean r0 = r11.f39952t0
            com.apple.android.music.commerce.activities.a r1 = r11.f39947o0
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L27
            boolean r1 = r11.f39951s0
            if (r1 == 0) goto L19
            if (r0 == 0) goto L27
        L19:
            r11.setResult(r3)
            com.apple.android.music.commerce.activities.a r0 = r11.f39947o0
            r11.unbindService(r0)
            r11.f39947o0 = r2
            r11.finish()
            return
        L27:
            java.lang.String r0 = r11.f39948p0
            android.net.Uri r0 = android.net.Uri.parse(r0)
            r0.getAuthority()
            java.lang.String r1 = "paymentMethod"
            r0.getQueryParameter(r1)
            java.lang.String r4 = r0.getAuthority()
            java.lang.String r5 = "android.intent.action.VIEW"
            if (r4 == 0) goto L74
            java.lang.String r4 = r0.getAuthority()
            java.lang.String r6 = "buy.itunes"
            boolean r4 = r4.contains(r6)
            if (r4 == 0) goto L74
            java.lang.String r4 = r0.getQueryParameter(r1)
            if (r4 == 0) goto L74
            java.lang.String r4 = "Paypal"
            java.lang.String r1 = r0.getQueryParameter(r1)
            boolean r1 = r4.equalsIgnoreCase(r1)
            if (r1 == 0) goto L5c
            goto L74
        L5c:
            android.content.pm.PackageManager r1 = r11.getPackageManager()
            android.content.Intent r4 = new android.content.Intent
            r4.<init>(r5, r0)
            r0 = 65536(0x10000, float:9.1835E-41)
            android.content.pm.ResolveInfo r0 = r1.resolveActivity(r4, r0)
            if (r0 == 0) goto L74
            r11.startActivity(r4)
            r0 = 1
            r11.f39951s0 = r0
            return
        L74:
            java.lang.String r0 = r11.f39948p0
            if (r0 == 0) goto L144
            com.apple.android.music.commerce.activities.a r1 = new com.apple.android.music.commerce.activities.a
            r1.<init>(r11, r0)
            r11.f39947o0 = r1
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.content.pm.PackageManager r1 = r11.getPackageManager()
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r6 = r11.f39948p0
            android.net.Uri r6 = android.net.Uri.parse(r6)
            r4.<init>(r5, r6)
            java.util.List r4 = r1.queryIntentActivities(r4, r3)
            android.content.Intent r6 = new android.content.Intent
            r6.<init>()
            java.lang.String r7 = "android.support.customtabs.action.CustomTabsService"
            r6.setAction(r7)
            r4.size()
            java.util.Iterator r4 = r4.iterator()
        La8:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto Ld4
            java.lang.Object r8 = r4.next()
            android.content.pm.ResolveInfo r8 = (android.content.pm.ResolveInfo) r8
            java.util.Objects.toString(r8)
            android.content.pm.ActivityInfo r9 = r8.activityInfo
            java.lang.String r9 = r9.packageName
            r6.setPackage(r9)
            android.content.pm.ResolveInfo r9 = r1.resolveService(r6, r3)
            if (r9 == 0) goto La8
            android.content.pm.ActivityInfo r10 = r8.activityInfo
            java.lang.String r10 = r10.packageName
            r0.add(r10)
            android.content.pm.ActivityInfo r8 = r8.activityInfo
            java.lang.String r8 = r8.packageName
            android.content.pm.ServiceInfo r8 = r9.serviceInfo
            java.lang.String r8 = r8.packageName
            goto La8
        Ld4:
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Ldc
        Lda:
            r1 = r2
            goto L104
        Ldc:
            int r1 = r0.size()
            if (r1 <= 0) goto Lda
            java.lang.String r1 = "com.android.chrome"
            boolean r4 = r0.contains(r1)
            if (r4 == 0) goto Leb
            goto L104
        Leb:
            java.lang.String r1 = "com.chrome.beta"
            boolean r4 = r0.contains(r1)
            if (r4 == 0) goto Lf4
            goto L104
        Lf4:
            java.lang.String r1 = "com.chrome.dev"
            boolean r4 = r0.contains(r1)
            if (r4 == 0) goto Lfd
            goto L104
        Lfd:
            java.lang.Object r0 = r0.get(r3)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
        L104:
            if (r1 == 0) goto L127
            com.apple.android.music.commerce.activities.a r0 = r11.f39947o0
            android.content.Context r3 = r11.getApplicationContext()
            r0.f76337a = r3
            android.content.Intent r3 = new android.content.Intent
            r3.<init>(r7)
            boolean r4 = android.text.TextUtils.isEmpty(r1)
            if (r4 != 0) goto L11c
            r3.setPackage(r1)
        L11c:
            r1 = 33
            boolean r0 = r11.bindService(r3, r0, r1)
            if (r0 != 0) goto L144
            r11.f39947o0 = r2
            return
        L127:
            r11.f39947o0 = r2
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = r11.f39948p0
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r0.<init>(r5, r1)
            android.content.pm.PackageManager r1 = r11.getPackageManager()
            android.content.ComponentName r1 = r0.resolveActivity(r1)
            if (r1 == 0) goto L141
            r11.startActivity(r0)
        L141:
            r11.finish()
        L144:
            return
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStop() {
            r0 = this;
            r0.toString()
            super.onStop()
            return
    }
}
