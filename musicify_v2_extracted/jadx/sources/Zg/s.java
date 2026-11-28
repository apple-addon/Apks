package Zg;

import Gj.C1150b;
import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.util.Base64;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f28540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f28541b;

    static {
        String processName;
        if (Build.VERSION.SDK_INT >= 33) {
            processName = Process.myProcessName();
            kotlin.jvm.internal.l.f(processName, "myProcessName()");
        } else {
            processName = Application.getProcessName();
            if (processName == null && (processName = p384se.f.a()) == null) {
                processName = "";
            }
        }
        byte[] bytes = processName.getBytes(C1150b.f5517b);
        kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 10);
        f28540a = F9.j.c("firebase_session_", strEncodeToString, "_data");
        f28541b = F9.j.c("firebase_session_", strEncodeToString, "_settings");
    }
}
