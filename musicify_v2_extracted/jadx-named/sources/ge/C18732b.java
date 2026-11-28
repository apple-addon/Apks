package ge;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
import ne.C20856m;
import p118F9.C1364j;

/* JADX INFO: renamed from: ge.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18732b {

    /* JADX INFO: renamed from: a */
    public final String f60328a;

    /* JADX INFO: renamed from: b */
    public final boolean f60329b;

    /* JADX INFO: renamed from: c */
    public final String f60330c;

    public C18732b(String str, String str2) {
        C20856m.m27425f(str, "The log tag cannot be null or empty.");
        this.f60328a = str;
        this.f60330c = str2;
        this.f60329b = str.length() <= 23;
    }

    /* JADX INFO: renamed from: a */
    public final void m24856a(String str, Object... objArr) {
        if (!Build.TYPE.equals("user") && this.f60329b && Log.isLoggable(this.f60328a, 3)) {
            m24858c(str, objArr);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m24857b(String str, Object... objArr) {
        if (!Build.TYPE.equals("user") && this.f60329b && Log.isLoggable(this.f60328a, 3)) {
            m24858c(str, objArr);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m24858c(String str, Object... objArr) {
        if (objArr.length != 0) {
            str = String.format(Locale.ROOT, str, objArr);
        }
        String str2 = this.f60330c;
        String strM2297c = TextUtils.isEmpty(str2) ? "" : C1364j.m2297c("[", str2, "] ");
        if (TextUtils.isEmpty(strM2297c)) {
            return;
        }
        strM2297c.concat(String.valueOf(str));
    }
}
