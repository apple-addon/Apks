package ne;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import com.apple.android.music.R;
import java.util.Locale;
import je.C19518h;
import p108F.C1202b0;
import p899ue.C23514c;
import se.C23188b;

/* JADX INFO: renamed from: ne.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20864u {

    /* JADX INFO: renamed from: a */
    public static final C1202b0 f67704a = new C1202b0();

    /* JADX INFO: renamed from: b */
    public static Locale f67705b;

    /* JADX INFO: renamed from: a */
    public static String m27431a(Context context, int i10) {
        Resources resources = context.getResources();
        switch (i10) {
            case 1:
                return resources.getString(R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(R.string.common_google_play_services_enable_title);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                return m27435e(context, "common_google_play_services_invalid_account_title");
            case 7:
                return m27435e(context, "common_google_play_services_network_error_title");
            case 8:
            case 9:
            case 10:
            case 11:
            case 16:
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                new StringBuilder(String.valueOf(i10).length() + 22);
                return null;
            case 17:
                return m27435e(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                return m27435e(context, "common_google_play_services_restricted_profile_title");
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m27432b(Context context, int i10) {
        Resources resources = context.getResources();
        String strM27433c = m27433c(context);
        if (i10 == 1) {
            return resources.getString(R.string.common_google_play_services_install_text, strM27433c);
        }
        if (i10 == 2) {
            return C23188b.m29487a(context) ? resources.getString(R.string.common_google_play_services_wear_update_text) : resources.getString(R.string.common_google_play_services_update_text, strM27433c);
        }
        if (i10 == 3) {
            return resources.getString(R.string.common_google_play_services_enable_text, strM27433c);
        }
        if (i10 == 5) {
            return m27434d(context, "common_google_play_services_invalid_account_text", strM27433c);
        }
        if (i10 == 7) {
            return m27434d(context, "common_google_play_services_network_error_text", strM27433c);
        }
        if (i10 == 9) {
            return resources.getString(R.string.common_google_play_services_unsupported_text, strM27433c);
        }
        if (i10 == 20) {
            return m27434d(context, "common_google_play_services_restricted_profile_text", strM27433c);
        }
        switch (i10) {
            case 16:
                return m27434d(context, "common_google_play_services_api_unavailable_text", strM27433c);
            case 17:
                return m27434d(context, "common_google_play_services_sign_in_failed_text", strM27433c);
            case 18:
                return resources.getString(R.string.common_google_play_services_updating_text, strM27433c);
            default:
                return resources.getString(R.string.common_google_play_services_unknown_issue, strM27433c);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m27433c(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = C23514c.m29838a(context).f78631a;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m27434d(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strM27435e = m27435e(context, str);
        if (strM27435e == null) {
            strM27435e = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strM27435e, str2);
    }

    /* JADX INFO: renamed from: e */
    public static String m27435e(Context context, String str) {
        Resources resourcesForApplication;
        C1202b0 c1202b0 = f67704a;
        synchronized (c1202b0) {
            try {
                Locale locale = context.getResources().getConfiguration().getLocales().get(0);
                if (!locale.equals(f67705b)) {
                    c1202b0.clear();
                    f67705b = locale;
                }
                String str2 = (String) c1202b0.get(str);
                if (str2 != null) {
                    return str2;
                }
                int i10 = C19518h.f62745e;
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resourcesForApplication = null;
                }
                if (resourcesForApplication != null) {
                    int identifier = resourcesForApplication.getIdentifier(str, "string", "com.google.android.gms");
                    if (identifier == 0) {
                        new StringBuilder(str.length() + 18);
                    } else {
                        String string = resourcesForApplication.getString(identifier);
                        if (!TextUtils.isEmpty(string)) {
                            c1202b0.put(str, string);
                            return string;
                        }
                        new StringBuilder(str.length() + 20);
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
