package p047C3;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: C3.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0539n0 {

    /* JADX INFO: renamed from: a */
    public final a f1785a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0546t f1786b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0546t f1787c;

    /* JADX INFO: renamed from: d */
    public boolean f1788d;

    /* JADX INFO: renamed from: e */
    public boolean f1789e;

    /* JADX INFO: renamed from: C3.n0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Context f1790a;

        /* JADX INFO: renamed from: b */
        public WifiManager.WifiLock f1791b;

        public a(Context context) {
            this.f1790a = context;
        }

        /* JADX INFO: renamed from: a */
        public final void m1041a(boolean z10, boolean z11) {
            if (z10 && this.f1791b == null) {
                Context context = this.f1790a;
                if (context.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    C0550x.m1062g("WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
                if (wifiManager == null) {
                    C0550x.m1062g("WifiManager is null, therefore not creating the WifiLock.");
                    return;
                } else {
                    WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                    this.f1791b = wifiLockCreateWifiLock;
                    wifiLockCreateWifiLock.setReferenceCounted(false);
                }
            }
            WifiManager.WifiLock wifiLock = this.f1791b;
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

    public C0539n0(Context context, Looper looper, C0503Q c0503q) {
        this.f1785a = new a(context.getApplicationContext());
        this.f1786b = c0503q.createHandler(looper, null);
        this.f1787c = c0503q.createHandler(Looper.getMainLooper(), null);
    }

    /* JADX INFO: renamed from: a */
    public final void m1039a(final boolean z10, final boolean z11) {
        boolean z12 = z10 && z11;
        InterfaceC0546t interfaceC0546t = this.f1786b;
        if (z12) {
            interfaceC0546t.post(new Runnable() { // from class: C3.j0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1763a.f1785a.m1041a(z10, z11);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f1787c.mo917e(new RunnableC0533k0(this, 0, atomicBoolean));
        interfaceC0546t.post(new Runnable() { // from class: C3.l0
            @Override // java.lang.Runnable
            public final void run() {
                C0539n0 c0539n0 = this.f1772a;
                c0539n0.getClass();
                atomicBoolean.set(false);
                c0539n0.f1785a.m1041a(z10, z11);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m1040b(boolean z10) {
        if (this.f1789e == z10) {
            return;
        }
        this.f1789e = z10;
        if (this.f1788d) {
            m1039a(true, z10);
        }
    }
}
