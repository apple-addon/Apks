package p534Zg;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.util.Base64;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p149Gj.C1711b;
import se.C23192f;

/* JADX INFO: renamed from: Zg.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8335s {

    /* JADX INFO: renamed from: a */
    public static final String f28947a;

    /* JADX INFO: renamed from: b */
    public static final String f28948b;

    static {
        String processName;
        if (Build.VERSION.SDK_INT >= 33) {
            processName = Process.myProcessName();
            C19981l.m26524f(processName, "myProcessName()");
        } else {
            processName = Application.getProcessName();
            if (processName == null && (processName = C23192f.m29490a()) == null) {
                processName = "";
            }
        }
        byte[] bytes = processName.getBytes(C1711b.f5563b);
        C19981l.m26524f(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 10);
        f28947a = C1364j.m2297c("firebase_session_", strEncodeToString, "_data");
        f28948b = C1364j.m2297c("firebase_session_", strEncodeToString, "_settings");
    }
}
