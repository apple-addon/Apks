package p146ge;

import F9.j;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
import p283ne.C5538m;

/* JADX INFO: renamed from: ge.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4993b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f58770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f58771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f58772c;

    public C4993b(String str, String str2) {
        C5538m.f(str, "The log tag cannot be null or empty.");
        this.f58770a = str;
        this.f58772c = str2;
        this.f58771b = str.length() <= 23;
    }

    public final void a(String str, Object... objArr) {
        if (!Build.TYPE.equals("user") && this.f58771b && Log.isLoggable(this.f58770a, 3)) {
            c(str, objArr);
        }
    }

    public final void b(String str, Object... objArr) {
        if (!Build.TYPE.equals("user") && this.f58771b && Log.isLoggable(this.f58770a, 3)) {
            c(str, objArr);
        }
    }

    public final void c(String str, Object... objArr) {
        if (objArr.length != 0) {
            str = String.format(Locale.ROOT, str, objArr);
        }
        String str2 = this.f58772c;
        String strC = TextUtils.isEmpty(str2) ? "" : j.c("[", str2, "] ");
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        strC.concat(String.valueOf(str));
    }
}
