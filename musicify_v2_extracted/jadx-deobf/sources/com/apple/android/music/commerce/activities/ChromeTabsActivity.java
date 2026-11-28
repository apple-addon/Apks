package com.apple.android.music.commerce.activities;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ChromeTabsActivity extends StoreBaseActivity {

    /* JADX INFO: renamed from: u0 */
    public static final /* synthetic */ int f41126u0 = 0;

    /* JADX INFO: renamed from: o0 */
    public C11263a f41127o0;

    /* JADX INFO: renamed from: p0 */
    public String f41128p0;

    /* JADX INFO: renamed from: q0 */
    public String f41129q0;

    /* JADX INFO: renamed from: r0 */
    public String f41130r0;

    /* JADX INFO: renamed from: s0 */
    public boolean f41131s0 = false;

    /* JADX INFO: renamed from: t0 */
    public boolean f41132t0 = false;

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            finish();
            return;
        }
        this.f41128p0 = extras.getString("original_url");
        this.f41129q0 = extras.getString("javascript_callback");
        this.f41130r0 = extras.getString("javascript_url_tag");
        String str = this.f41128p0;
        if (str == null || str.isEmpty()) {
            finish();
        }
    }

    @Override // p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C11263a c11263a = this.f41127o0;
        if (c11263a != null) {
            unbindService(c11263a);
            this.f41127o0 = null;
        }
    }

    @Override // p609e.ActivityC18198i, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Objects.toString(intent.getData());
        Objects.toString(this.f41127o0);
        Objects.toString(getCallingActivity());
        if (intent.getData() == null || GetTracksResponseConstants.RESPONSE_KEY_CONTENT.equalsIgnoreCase(intent.getData().getScheme())) {
            setResult(0);
        } else {
            Intent intent2 = new Intent();
            if (intent.getData() != null) {
                intent2.setData(intent.getData());
            }
            intent2.putExtra("javascript_callback", this.f41129q0);
            intent2.putExtra("javascript_url_tag", this.f41130r0);
            Objects.toString(intent2.getData());
            setResult(-1, intent2);
        }
        finish();
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onStart() {
        String str;
        super.onStart();
        Objects.toString(this.f41127o0);
        toString();
        boolean z10 = this.f41132t0;
        if (this.f41127o0 != null && (!this.f41131s0 || z10)) {
            setResult(0);
            unbindService(this.f41127o0);
            this.f41127o0 = null;
            finish();
            return;
        }
        Uri uri = Uri.parse(this.f41128p0);
        uri.getAuthority();
        uri.getQueryParameter("paymentMethod");
        if (uri.getAuthority() != null && uri.getAuthority().contains("buy.itunes") && uri.getQueryParameter("paymentMethod") != null && !"Paypal".equalsIgnoreCase(uri.getQueryParameter("paymentMethod"))) {
            PackageManager packageManager = getPackageManager();
            Intent intent = new Intent("android.intent.action.VIEW", uri);
            if (packageManager.resolveActivity(intent, C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != null) {
                startActivity(intent);
                this.f41131s0 = true;
                return;
            }
        }
        String str2 = this.f41128p0;
        if (str2 != null) {
            this.f41127o0 = new C11263a(this, str2);
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager2 = getPackageManager();
            List<ResolveInfo> listQueryIntentActivities = packageManager2.queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(this.f41128p0)), 0);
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
                this.f41127o0 = null;
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse(this.f41128p0));
                if (intent3.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent3);
                }
                finish();
                return;
            }
            C11263a c11263a = this.f41127o0;
            c11263a.f78083a = getApplicationContext();
            Intent intent4 = new Intent("android.support.customtabs.action.CustomTabsService");
            if (!TextUtils.isEmpty(str)) {
                intent4.setPackage(str);
            }
            if (bindService(intent4, c11263a, 33)) {
                return;
            }
            this.f41127o0 = null;
        }
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onStop() {
        toString();
        super.onStop();
    }
}
