package p195j3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import com.apple.android.music.profiles.E;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.o;
import p042bi.v;

/* JADX INFO: renamed from: j3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5084d extends BroadcastReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List<String> f60048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final IntentFilter f60049c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E f60050a;

    static {
        List<String> listT = o.t("android.os.action.DEVICE_IDLE_MODE_CHANGED", "android.os.action.LIGHT_DEVICE_IDLE_MODE_CHANGED", "android.os.action.LOW_POWER_STANDBY_ENABLED_CHANGED");
        f60048b = listT;
        IntentFilter intentFilter = new IntentFilter();
        Iterator<T> it = listT.iterator();
        while (it.hasNext()) {
            intentFilter.addAction((String) it.next());
        }
        f60049c = intentFilter;
    }

    public C5084d(E e10) {
        this.f60050a = e10;
    }

    public final void a(Context context) {
        int i10 = Build.VERSION.SDK_INT;
        Object systemService = context.getSystemService("power");
        l.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        PowerManager powerManager = (PowerManager) systemService;
        boolean zIsDeviceIdleMode = powerManager.isDeviceIdleMode();
        if (i10 >= 33) {
            zIsDeviceIdleMode = zIsDeviceIdleMode || C5081a.a(powerManager);
        }
        if (zIsDeviceIdleMode) {
            this.f60050a.invoke();
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (v.T(f60048b, intent.getAction())) {
            a(context);
        }
    }
}
