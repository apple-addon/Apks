package C3;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f1791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1001t f1792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1001t f1793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1795e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f1796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WifiManager.WifiLock f1797b;

        public a(Context context) {
            this.f1796a = context;
        }

        public final void a(boolean z10, boolean z11) {
            if (z10 && this.f1797b == null) {
                Context context = this.f1796a;
                if (context.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    C1005x.g("WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                if (wifiManager == null) {
                    C1005x.g("WifiManager is null, therefore not creating the WifiLock.");
                    return;
                } else {
                    WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                    this.f1797b = wifiLockCreateWifiLock;
                    wifiLockCreateWifiLock.setReferenceCounted(false);
                }
            }
            WifiManager.WifiLock wifiLock = this.f1797b;
            if (wifiLock == null) {
                return;
            }
            if (z10 && z11) {
                wifiLock.acquire();
            } else {
                wifiLock.release();
            }
        }
    }

    public n0(Context context, Looper looper, Q q2) {
        this.f1791a = new a(context.getApplicationContext());
        this.f1792b = q2.createHandler(looper, null);
        this.f1793c = q2.createHandler(Looper.getMainLooper(), null);
    }

    public final void a(final boolean z10, final boolean z11) {
        boolean z12 = z10 && z11;
        InterfaceC1001t interfaceC1001t = this.f1792b;
        if (z12) {
            interfaceC1001t.post(new Runnable() { // from class: C3.j0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1769a.f1791a.a(z10, z11);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f1793c.e(new k0(this, 0, atomicBoolean));
        interfaceC1001t.post(new Runnable() { // from class: C3.l0
            @Override // java.lang.Runnable
            public final void run() {
                n0 n0Var = this.f1778a;
                n0Var.getClass();
                atomicBoolean.set(false);
                n0Var.f1791a.a(z10, z11);
            }
        });
    }

    public final void b(boolean z10) {
        if (this.f1795e == z10) {
            return;
        }
        this.f1795e = z10;
        if (this.f1794d) {
            a(true, z10);
        }
    }
}
