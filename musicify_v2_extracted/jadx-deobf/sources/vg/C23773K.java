package vg;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p352Qg.AbstractC4800k;
import p352Qg.InterfaceC4796g;
import p452Ve.C7204n;
import p935wg.C24703g;
import p935wg.C24704h;
import p935wg.C24705i;

/* JADX INFO: renamed from: vg.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23773K {

    /* JADX INFO: renamed from: g */
    public static final Pattern f79535g = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: h */
    public static final String f79536h = Pattern.quote("/");

    /* JADX INFO: renamed from: a */
    public final C23775M f79537a;

    /* JADX INFO: renamed from: b */
    public final Context f79538b;

    /* JADX INFO: renamed from: c */
    public final String f79539c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC4796g f79540d;

    /* JADX INFO: renamed from: e */
    public final C23767E f79541e;

    /* JADX INFO: renamed from: f */
    public C23784c f79542f;

    public C23773K(Context context, String str, InterfaceC4796g interfaceC4796g, C23767E c23767e) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f79538b = context;
        this.f79539c = str;
        this.f79540d = interfaceC4796g;
        this.f79541e = c23767e;
        this.f79537a = new C23775M();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized String m30131a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = f79535g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        Log.isLoggable("FirebaseCrashlytics", 2);
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    /* JADX INFO: renamed from: b */
    public final C23772J m30132b(boolean z10) {
        String strMo7066a;
        C24705i.a aVar = C24705i.f84181d;
        aVar.getClass();
        C24705i.a.m30705a(new C24703g(0, aVar, C24705i.a.class, "isNotMainThread", "isNotMainThread()Z", 0), C24704h.f84180a);
        InterfaceC4796g interfaceC4796g = this.f79540d;
        String str = null;
        if (z10) {
            try {
                strMo7066a = ((AbstractC4800k) C7204n.m9690b(interfaceC4796g.getToken(), 10000L, TimeUnit.MILLISECONDS)).mo7066a();
            } catch (Exception unused) {
                strMo7066a = null;
            }
        } else {
            strMo7066a = null;
        }
        try {
            str = (String) C7204n.m9690b(interfaceC4796g.getId(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception unused2) {
        }
        return new C23772J(str, strMo7066a);
    }

    /* JADX INFO: renamed from: c */
    public final synchronized AbstractC23774L m30133c() {
        String str;
        C23784c c23784c = this.f79542f;
        if (c23784c != null && (c23784c.f79568b != null || !this.f79541e.m30127b())) {
            return this.f79542f;
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        SharedPreferences sharedPreferences = this.f79538b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        Log.isLoggable("FirebaseCrashlytics", 2);
        if (this.f79541e.m30127b()) {
            C23772J c23772jM30132b = m30132b(false);
            Log.isLoggable("FirebaseCrashlytics", 2);
            if (c23772jM30132b.f79533a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                c23772jM30132b = new C23772J(str, null);
            }
            if (Objects.equals(c23772jM30132b.f79533a, string)) {
                this.f79542f = new C23784c(sharedPreferences.getString("crashlytics.installation.id", null), c23772jM30132b.f79533a, c23772jM30132b.f79534b);
            } else {
                this.f79542f = new C23784c(m30131a(sharedPreferences, c23772jM30132b.f79533a), c23772jM30132b.f79533a, c23772jM30132b.f79534b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f79542f = new C23784c(m30131a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
        } else {
            this.f79542f = new C23784c(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        Objects.toString(this.f79542f);
        Log.isLoggable("FirebaseCrashlytics", 2);
        return this.f79542f;
    }

    /* JADX INFO: renamed from: d */
    public final String m30134d() {
        String str;
        C23775M c23775m = this.f79537a;
        Context context = this.f79538b;
        synchronized (c23775m) {
            try {
                if (c23775m.f79543a == null) {
                    String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                    if (installerPackageName == null) {
                        installerPackageName = "";
                    }
                    c23775m.f79543a = installerPackageName;
                }
                str = "".equals(c23775m.f79543a) ? null : c23775m.f79543a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}
