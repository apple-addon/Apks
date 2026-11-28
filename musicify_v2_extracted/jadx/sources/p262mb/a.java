package p262mb;

import Oc.c;
import android.content.Context;
import android.telephony.TelephonyManager;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface a {
    static TelephonyManager c(Context context) {
        l.g(context, "context");
        Object systemService = context.getSystemService("phone");
        if (systemService instanceof TelephonyManager) {
            return (TelephonyManager) systemService;
        }
        return null;
    }

    @InterfaceC2824d
    static a f() {
        return c.h().f();
    }

    boolean a(Context context);

    boolean b(Context context);

    String d(Context context);

    boolean e(Context context);

    boolean g(Context context);

    boolean h(Context context);
}
