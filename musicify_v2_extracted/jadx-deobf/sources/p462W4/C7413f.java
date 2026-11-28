package p462W4;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.preference.AbstractC9370b;
import androidx.preference.PreferenceScreen;

/* JADX INFO: renamed from: W4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7413f {

    /* JADX INFO: renamed from: a */
    public final Context f25088a;

    /* JADX INFO: renamed from: b */
    public long f25089b = 0;

    /* JADX INFO: renamed from: c */
    public SharedPreferences f25090c = null;

    /* JADX INFO: renamed from: d */
    public SharedPreferences.Editor f25091d;

    /* JADX INFO: renamed from: e */
    public boolean f25092e;

    /* JADX INFO: renamed from: f */
    public String f25093f;

    /* JADX INFO: renamed from: g */
    public PreferenceScreen f25094g;

    /* JADX INFO: renamed from: h */
    public AbstractC9370b f25095h;

    /* JADX INFO: renamed from: i */
    public AbstractC9370b f25096i;

    /* JADX INFO: renamed from: j */
    public AbstractC9370b f25097j;

    public C7413f(Context context) {
        this.f25088a = context;
        this.f25093f = m9853a(context);
    }

    /* JADX INFO: renamed from: a */
    public static String m9853a(Context context) {
        return context.getPackageName() + "_preferences";
    }

    /* JADX INFO: renamed from: b */
    public final SharedPreferences.Editor m9854b() {
        if (!this.f25092e) {
            return m9855c().edit();
        }
        if (this.f25091d == null) {
            this.f25091d = m9855c().edit();
        }
        return this.f25091d;
    }

    /* JADX INFO: renamed from: c */
    public final SharedPreferences m9855c() {
        if (this.f25090c == null) {
            this.f25090c = this.f25088a.getSharedPreferences(this.f25093f, 0);
        }
        return this.f25090c;
    }
}
