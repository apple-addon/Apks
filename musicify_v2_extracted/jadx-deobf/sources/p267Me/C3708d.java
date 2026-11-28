package p267Me;

import android.os.Process;
import android.text.TextUtils;
import android.util.AndroidException;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;
import p025B3.C0230b;
import p174I3.C2212d;
import p195J3.C2495e;

/* JADX INFO: renamed from: Me.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3708d {

    /* JADX INFO: renamed from: a */
    public final String f12610a;

    public C3708d(String str) {
        this.f12610a = C0230b.m479a("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat(str);
    }

    /* JADX INFO: renamed from: e */
    public static String m5727e(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException unused) {
                "Unable to format ".concat(String.valueOf(str2));
                str2 = C2212d.m3577d(str2, " [", TextUtils.join(", ", objArr), "]");
            }
        }
        return C2495e.m3980a(str, " : ", str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m5728a(Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            m5727e(this.f12610a, "onError(%d)", objArr);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5729b(AndroidException androidException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            m5727e(this.f12610a, str, objArr);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5730c(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            m5727e(this.f12610a, str, objArr);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5731d(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            m5727e(this.f12610a, str, objArr);
        }
    }
}
