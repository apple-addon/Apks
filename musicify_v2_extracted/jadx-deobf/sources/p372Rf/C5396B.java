package p372Rf;

import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;
import p025B3.C0230b;
import p174I3.C2212d;
import p195J3.C2495e;

/* JADX INFO: renamed from: Rf.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5396B {

    /* JADX INFO: renamed from: a */
    public final String f18483a;

    public C5396B(String str) {
        this.f18483a = C0230b.m479a("UID: [", Process.myUid(), "]  PID: [", Process.myPid(), "] ").concat(str);
    }

    /* JADX INFO: renamed from: c */
    public static String m8024c(String str, String str2, Object... objArr) {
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
    public final void m8025a(RemoteException remoteException, String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 6)) {
            m8024c(this.f18483a, str, objArr);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8026b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            m8024c(this.f18483a, str, objArr);
        }
    }
}
