package p330Pf;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;
import p025B3.C0230b;
import p174I3.C2212d;
import p195J3.C2495e;

/* JADX INFO: renamed from: Pf.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4649g {

    /* JADX INFO: renamed from: a */
    public final String f15626a;

    public C4649g(String str) {
        this.f15626a = C0230b.m479a("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat(str);
    }

    /* JADX INFO: renamed from: b */
    public static String m6913b(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException unused) {
                "Unable to format ".concat(str2);
                str2 = C2212d.m3577d(str2, " [", TextUtils.join(", ", objArr), "]");
            }
        }
        return C2495e.m3980a(str, " : ", str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m6914a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            m6913b(this.f15626a, str, objArr);
        }
    }
}
