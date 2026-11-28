package p766mb;

import ai.InterfaceC8527d;
import android.content.Context;
import android.telephony.TelephonyManager;
import kotlin.jvm.internal.C19981l;
import p306Oc.C4446c;

/* JADX INFO: renamed from: mb.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC20601a {
    /* JADX INFO: renamed from: c */
    static TelephonyManager m27158c(Context context) {
        C19981l.m26525g(context, "context");
        Object systemService = context.getSystemService("phone");
        if (systemService instanceof TelephonyManager) {
            return (TelephonyManager) systemService;
        }
        return null;
    }

    @InterfaceC8527d
    /* JADX INFO: renamed from: f */
    static InterfaceC20601a m27159f() {
        return C4446c.m6770h().m26781f();
    }

    /* JADX INFO: renamed from: a */
    boolean mo27160a(Context context);

    /* JADX INFO: renamed from: b */
    boolean mo27161b(Context context);

    /* JADX INFO: renamed from: d */
    String mo27162d(Context context);

    /* JADX INFO: renamed from: e */
    boolean mo27163e(Context context);

    /* JADX INFO: renamed from: g */
    boolean mo27164g(Context context);

    /* JADX INFO: renamed from: h */
    boolean mo27165h(Context context);
}
