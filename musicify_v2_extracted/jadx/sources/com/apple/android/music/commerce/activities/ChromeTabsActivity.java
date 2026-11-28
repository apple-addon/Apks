package com.apple.android.music.commerce.activities;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ChromeTabsActivity extends StoreBaseActivity {

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final /* synthetic */ int f39946u0 = 0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public a f39947o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public String f39948p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public String f39949q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public String f39950r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f39951s0 = false;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f39952t0 = false;

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            finish();
            return;
        }
        this.f39948p0 = extras.getString("original_url");
        this.f39949q0 = extras.getString("javascript_callback");
        this.f39950r0 = extras.getString("javascript_url_tag");
        String str = this.f39948p0;
        if (str == null || str.isEmpty()) {
            finish();
        }
    }

    @Override // p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        a aVar = this.f39947o0;
        if (aVar != null) {
            unbindService(aVar);
            this.f39947o0 = null;
        }
    }

    @Override // p089e.i, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Objects.toString(intent.getData());
        Objects.toString(this.f39947o0);
        Objects.toString(getCallingActivity());
        if (intent.getData() == null || GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equalsIgnoreCase(intent.getData().getScheme())) {
            setResult(0);
        } else {
            Intent intent2 = new Intent();
            if (intent.getData() != null) {
                intent2.setData(intent.getData());
            }
            intent2.putExtra("javascript_callback", this.f39949q0);
            intent2.putExtra("javascript_url_tag", this.f39950r0);
            Objects.toString(intent2.getData());
            setResult(-1, intent2);
        }
        finish();
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStart() {
        String str;
        super.onStart();
        Objects.toString(this.f39947o0);
        toString();
        boolean z10 = this.f39952t0;
        if (this.f39947o0 != null && (!this.f39951s0 || z10)) {
            setResult(0);
            unbindService(this.f39947o0);
            this.f39947o0 = null;
            finish();
            return;
        }
        Uri uri = Uri.parse(this.f39948p0);
        uri.getAuthority();
        uri.getQueryParameter("paymentMethod");
        if (uri.getAuthority() != null && uri.getAuthority().contains("buy.itunes") && uri.getQueryParameter("paymentMethod") != null && !"Paypal".equalsIgnoreCase(uri.getQueryParameter("paymentMethod"))) {
            PackageManager packageManager = getPackageManager();
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (packageManager.resolveActivity(intent, C.DEFAULT_BUFFER_SEGMENT_SIZE) != null) {
                startActivity(intent);
                this.f39951s0 = true;
                return;
            }
        }
        String str2 = this.f39948p0;
        if (str2 != null) {
            this.f39947o0 = new a(this, str2);
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager2 = getPackageManager();
            List<ResolveInfo> listQueryIntentActivities = packageManager2.queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(this.f39948p0)), 0);
            Intent intent2 = new Intent();
            intent2.setAction("android.support.customtabs.action.CustomTabsService");
            listQueryIntentActivities.size();
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                Objects.toString(resolveInfo);
                intent2.setPackage(resolveInfo.activityInfo.packageName);
                ResolveInfo resolveInfoResolveService = packageManager2.resolveService(intent2, 0);
                if (resolveInfoResolveService != null) {
                    arrayList.add(resolveInfo.activityInfo.packageName);
                    String str3 = resolveInfo.activityInfo.packageName;
                    String str4 = resolveInfoResolveService.serviceInfo.packageName;
                }
            }
            if (!arrayList.isEmpty() && arrayList.size() > 0) {
                str = "com.android.chrome";
                if (!arrayList.contains("com.android.chrome")) {
                    str = "com.chrome.beta";
                    if (!arrayList.contains("com.chrome.beta")) {
                        str = "com.chrome.dev";
                        if (!arrayList.contains("com.chrome.dev")) {
                            str = (String) arrayList.get(0);
                        }
                    }
                }
            } else {
                str = null;
            }
            if (str == null) {
                this.f39947o0 = null;
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(this.f39948p0));
                if (intent3.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent3);
                }
                finish();
                return;
            }
            a aVar = this.f39947o0;
            aVar.f76337a = getApplicationContext();
            Intent intent4 = new Intent("android.support.customtabs.action.CustomTabsService");
            if (!TextUtils.isEmpty(str)) {
                intent4.setPackage(str);
            }
            if (bindService(intent4, aVar, 33)) {
                return;
            }
            this.f39947o0 = null;
        }
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onStop() {
        toString();
        super.onStop();
    }
}
