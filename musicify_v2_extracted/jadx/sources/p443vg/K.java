package p443vg;

import Qg.g;
import Qg.k;
import Ve.n;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import p462wg.h;
import p462wg.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f77773g = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f77774h = Pattern.quote("/");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f77775a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f77776b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77777c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f77778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final E f77779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C6348c f77780f;

    public K(Context context, String str, g gVar, E e10) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f77776b = context;
        this.f77777c = str;
        this.f77778d = gVar;
        this.f77779e = e10;
        this.f77775a = new M();
    }

    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = f77773g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        Log.isLoggable("FirebaseCrashlytics", 2);
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    public final J b(boolean z10) {
        String strA;
        i.a aVar = i.f82337d;
        aVar.getClass();
        i.a.a(new p462wg.g(0, aVar, i.a.class, "isNotMainThread", "isNotMainThread()Z", 0), h.f82336a);
        g gVar = this.f77778d;
        String str = null;
        if (z10) {
            try {
                strA = ((k) n.b(gVar.getToken(), 10000L, TimeUnit.MILLISECONDS)).a();
            } catch (Exception unused) {
                strA = null;
            }
        } else {
            strA = null;
        }
        try {
            str = (String) n.b(gVar.getId(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception unused2) {
        }
        return new J(str, strA);
    }

    public final synchronized L c() {
        String str;
        C6348c c6348c = this.f77780f;
        if (c6348c != null && (c6348c.f77806b != null || !this.f77779e.b())) {
            return this.f77780f;
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        SharedPreferences sharedPreferences = this.f77776b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        Log.isLoggable("FirebaseCrashlytics", 2);
        if (this.f77779e.b()) {
            J jB = b(false);
            Log.isLoggable("FirebaseCrashlytics", 2);
            if (jB.f77771a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                jB = new J(str, null);
            }
            if (Objects.equals(jB.f77771a, string)) {
                this.f77780f = new C6348c(sharedPreferences.getString("crashlytics.installation.id", null), jB.f77771a, jB.f77772b);
            } else {
                this.f77780f = new C6348c(a(sharedPreferences, jB.f77771a), jB.f77771a, jB.f77772b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f77780f = new C6348c(a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
        } else {
            this.f77780f = new C6348c(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        Objects.toString(this.f77780f);
        Log.isLoggable("FirebaseCrashlytics", 2);
        return this.f77780f;
    }

    public final String d() {
        String str;
        M m10 = this.f77775a;
        Context context = this.f77776b;
        synchronized (m10) {
            try {
                if (m10.f77781a == null) {
                    String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                    if (installerPackageName == null) {
                        installerPackageName = "";
                    }
                    m10.f77781a = installerPackageName;
                }
                str = "".equals(m10.f77781a) ? null : m10.f77781a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}
