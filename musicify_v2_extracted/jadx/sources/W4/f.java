package W4;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.PreferenceScreen;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f24761b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f24762c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences.Editor f24763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f24764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f24765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public PreferenceScreen f24766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.preference.b f24767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.preference.b f24768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.preference.b f24769j;

    public f(Context context) {
        this.f24760a = context;
        this.f24765f = a(context);
    }

    public static String a(Context context) {
        return context.getPackageName() + "_preferences";
    }

    public final SharedPreferences.Editor b() {
        if (!this.f24764e) {
            return c().edit();
        }
        if (this.f24763d == null) {
            this.f24763d = c().edit();
        }
        return this.f24763d;
    }

    public final SharedPreferences c() {
        if (this.f24762c == null) {
            this.f24762c = this.f24760a.getSharedPreferences(this.f24765f, 0);
        }
        return this.f24762c;
    }
}
