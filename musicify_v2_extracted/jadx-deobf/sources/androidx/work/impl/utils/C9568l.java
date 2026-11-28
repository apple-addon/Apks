package androidx.work.impl.utils;

import android.app.Application;
import android.content.Context;
import androidx.work.C9552a;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;

/* JADX INFO: renamed from: androidx.work.impl.utils.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9568l {
    static {
        C19981l.m26524f(AbstractC3639r.m5644b("ProcessUtils"), "tagWithPrefix(...)");
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m13955a(Context context, C9552a configuration) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(configuration, "configuration");
        String processName = Application.getProcessName();
        C19981l.m26524f(processName, "getProcessName(...)");
        return processName.equals(context.getApplicationInfo().processName);
    }
}
