package p409u;

import E0.x;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f76331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f76332b;

    /* JADX INFO: renamed from: u.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0832a {
        public static ActivityOptions a() {
            return ActivityOptions.makeBasic();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static String a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public static void a(ActivityOptions activityOptions, boolean z10) {
            activityOptions.setShareIdentityEnabled(z10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ActivityOptions f76335c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Intent f76333a = new Intent("android.intent.action.VIEW");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x f76334b = new x(7);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f76336d = true;

        public final a a() {
            Intent intent = this.f76333a;
            if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
                Bundle bundle = new Bundle();
                bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                intent.putExtras(bundle);
            }
            intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f76336d);
            this.f76334b.getClass();
            intent.putExtras(new Bundle());
            intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
            int i10 = Build.VERSION.SDK_INT;
            String strA = b.a();
            if (!TextUtils.isEmpty(strA)) {
                Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
                if (!bundleExtra.containsKey(AppleHeaderName.AcceptLanguage)) {
                    bundleExtra.putString(AppleHeaderName.AcceptLanguage, strA);
                    intent.putExtra("com.android.browser.headers", bundleExtra);
                }
            }
            if (i10 >= 34) {
                if (this.f76335c == null) {
                    this.f76335c = C0832a.a();
                }
                c.a(this.f76335c, false);
            }
            ActivityOptions activityOptions = this.f76335c;
            return new a(intent, activityOptions != null ? activityOptions.toBundle() : null);
        }
    }

    public a(Intent intent, Bundle bundle) {
        this.f76331a = intent;
        this.f76332b = bundle;
    }

    public final void a(Context context, Uri uri) {
        Intent intent = this.f76331a;
        intent.setData(uri);
        context.startActivity(intent, this.f76332b);
    }
}
