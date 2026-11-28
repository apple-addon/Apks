package re;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import ne.C20856m;
import ne.InterfaceC20845g0;
import p899ue.C23514c;

/* JADX INFO: renamed from: re.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22956a {

    /* JADX INFO: renamed from: b */
    public static final Object f76668b = new Object();

    /* JADX INFO: renamed from: c */
    public static volatile C22956a f76669c;

    /* JADX INFO: renamed from: a */
    public final ConcurrentHashMap f76670a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b */
    public static C22956a m29271b() {
        if (f76669c == null) {
            synchronized (f76668b) {
                try {
                    if (f76669c == null) {
                        f76669c = new C22956a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C22956a c22956a = f76669c;
        C20856m.m27427h(c22956a);
        return c22956a;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m29272a(Context context, Intent intent, ServiceConnection serviceConnection, int i10) {
        return m29274d(context, context.getClass().getName(), intent, serviceConnection, i10, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m29273c(Context context, ServiceConnection serviceConnection) {
        if (!(serviceConnection instanceof InterfaceC20845g0)) {
            ConcurrentHashMap concurrentHashMap = this.f76670a;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    try {
                        context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                    } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
                    }
                    return;
                } finally {
                    concurrentHashMap.remove(serviceConnection);
                }
            }
        }
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m29274d(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i10, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((C23514c.m29838a(context).m29835a(0, packageName).flags & 2097152) != 0) {
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof InterfaceC20845g0) {
            if (executor == null) {
                executor = null;
            }
            return executor != null ? context.bindService(intent, i10, executor, serviceConnection) : context.bindService(intent, serviceConnection, i10);
        }
        ConcurrentHashMap concurrentHashMap = this.f76670a;
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction());
        }
        if (executor == null) {
            executor = null;
        }
        try {
            boolean zBindService = executor != null ? context.bindService(intent, i10, executor, serviceConnection) : context.bindService(intent, serviceConnection, i10);
            if (zBindService) {
                return zBindService;
            }
            concurrentHashMap.remove(serviceConnection, serviceConnection);
            return false;
        } catch (Throwable th2) {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
            throw th2;
        }
    }
}
