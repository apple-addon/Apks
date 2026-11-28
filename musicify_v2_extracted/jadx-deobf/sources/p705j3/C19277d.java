package p705j3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.profiles.C14043E;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: j3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19277d extends BroadcastReceiver {

    /* JADX INFO: renamed from: b */
    public static final List<String> f61618b;

    /* JADX INFO: renamed from: c */
    public static final IntentFilter f61619c;

    /* JADX INFO: renamed from: a */
    public final C14043E f61620a;

    static {
        List<String> listM14390t = C10076o.m14390t("android.os.action.DEVICE_IDLE_MODE_CHANGED", "android.os.action.LIGHT_DEVICE_IDLE_MODE_CHANGED", "android.os.action.LOW_POWER_STANDBY_ENABLED_CHANGED");
        f61618b = listM14390t;
        IntentFilter intentFilter = new IntentFilter();
        Iterator<T> it = listM14390t.iterator();
        while (it.hasNext()) {
            intentFilter.addAction((String) it.next());
        }
        f61619c = intentFilter;
    }

    public C19277d(C14043E c14043e) {
        this.f61620a = c14043e;
    }

    /* JADX INFO: renamed from: a */
    public final void m25626a(Context context) {
        int i10 = Build.VERSION.SDK_INT;
        Object systemService = context.getSystemService("power");
        C19981l.m26523e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager powerManager = (PowerManager) systemService;
        boolean zIsDeviceIdleMode = powerManager.isDeviceIdleMode();
        if (i10 >= 33) {
            zIsDeviceIdleMode = zIsDeviceIdleMode || C19274a.m25624a(powerManager);
        }
        if (zIsDeviceIdleMode) {
            this.f61620a.invoke();
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (C10083v.m14436T(f61618b, intent.getAction())) {
            m25626a(context);
        }
    }
}
