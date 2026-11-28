package androidx.work.impl.utils;

import android.app.Application;
import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    static {
        kotlin.jvm.internal.l.f(M5.r.b("ProcessUtils"), "tagWithPrefix(...)");
    }

    public static final boolean a(Context context, androidx.work.a configuration) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(configuration, "configuration");
        String processName = Application.getProcessName();
        kotlin.jvm.internal.l.f(processName, "getProcessName(...)");
        return processName.equals(context.getApplicationInfo().processName);
    }
}
