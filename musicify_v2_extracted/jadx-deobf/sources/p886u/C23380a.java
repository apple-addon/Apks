package p886u;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import p088E0.C0938x;

/* JADX INFO: renamed from: u.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23380a {

    /* JADX INFO: renamed from: a */
    public final Intent f78077a;

    /* JADX INFO: renamed from: b */
    public final Bundle f78078b;

    /* JADX INFO: renamed from: u.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static ActivityOptions m29681a() {
            return ActivityOptions.makeBasic();
        }
    }

    /* JADX INFO: renamed from: u.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static String m29682a() {
            LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
            if (adjustedDefault.size() > 0) {
                return adjustedDefault.get(0).toLanguageTag();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: u.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static void m29683a(ActivityOptions activityOptions, boolean z10) {
            activityOptions.setShareIdentityEnabled(z10);
        }
    }

    /* JADX INFO: renamed from: u.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: c */
        public ActivityOptions f78081c;

        /* JADX INFO: renamed from: a */
        public final Intent f78079a = new Intent("android.intent.action.VIEW");

        /* JADX INFO: renamed from: b */
        public final C0938x f78080b = new C0938x(7);

        /* JADX INFO: renamed from: d */
        public final boolean f78082d = true;

        /* JADX INFO: renamed from: a */
        public final C23380a m29684a() {
            Intent intent = this.f78079a;
            if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
                Bundle bundle = new Bundle();
                bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                intent.putExtras(bundle);
            }
            intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f78082d);
            this.f78080b.getClass();
            intent.putExtras(new Bundle());
            intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
            int i10 = Build.VERSION.SDK_INT;
            String strM29682a = b.m29682a();
            if (!TextUtils.isEmpty(strM29682a)) {
                Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
                if (!bundleExtra.containsKey(AppleHeaderName.AcceptLanguage)) {
                    bundleExtra.putString(AppleHeaderName.AcceptLanguage, strM29682a);
                    intent.putExtra("com.android.browser.headers", bundleExtra);
                }
            }
            if (i10 >= 34) {
                if (this.f78081c == null) {
                    this.f78081c = a.m29681a();
                }
                c.m29683a(this.f78081c, false);
            }
            ActivityOptions activityOptions = this.f78081c;
            return new C23380a(intent, activityOptions != null ? activityOptions.toBundle() : null);
        }
    }

    public C23380a(Intent intent, Bundle bundle) {
        this.f78077a = intent;
        this.f78078b = bundle;
    }

    /* JADX INFO: renamed from: a */
    public final void m29680a(Context context, Uri uri) {
        Intent intent = this.f78077a;
        intent.setData(uri);
        context.startActivity(intent, this.f78078b);
    }
}
