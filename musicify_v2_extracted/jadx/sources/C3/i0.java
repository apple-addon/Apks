package C3;

import android.content.Context;
import android.os.Looper;
import android.os.PowerManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f1761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1001t f1762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1001t f1763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1765e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f1766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public PowerManager.WakeLock f1767b;

        public a(Context context) {
            this.f1766a = context;
        }

        public static void a(a aVar, boolean z10, boolean z11) {
            synchronized (aVar) {
                boolean z12 = false;
                if (z10) {
                    if (aVar.f1767b == null) {
                        if (aVar.f1766a.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                            C1005x.g("WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                            return;
                        }
                        PowerManager powerManager = (PowerManager) aVar.f1766a.getSystemService("power");
                        if (powerManager == null) {
                            C1005x.g("PowerManager is null, therefore not creating the WakeLock.");
                            return;
                        } else {
                            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                            aVar.f1767b = wakeLockNewWakeLock;
                            wakeLockNewWakeLock.setReferenceCounted(false);
                        }
                    }
                }
                PowerManager.WakeLock wakeLock = aVar.f1767b;
                if (wakeLock == null) {
                    return;
                }
                if (z10 && z11) {
                    z12 = true;
                }
                if (z12) {
                    wakeLock.acquire();
                } else {
                    wakeLock.release();
                }
            }
        }
    }

    public i0(Context context, Looper looper, Q q2) {
        this.f1761a = new a(context.getApplicationContext());
        this.f1762b = q2.createHandler(looper, null);
        this.f1763c = q2.createHandler(Looper.getMainLooper(), null);
    }

    public final void a(final boolean z10, final boolean z11) {
        boolean z12 = z10 && z11;
        InterfaceC1001t interfaceC1001t = this.f1762b;
        if (z12) {
            interfaceC1001t.post(new Runnable() { // from class: C3.e0
                @Override // java.lang.Runnable
                public final void run() {
                    i0.a.a(this.f1738a.f1761a, z10, z11);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f1763c.e(new f0(this, 0, atomicBoolean));
        interfaceC1001t.post(new Runnable() { // from class: C3.g0
            @Override // java.lang.Runnable
            public final void run() {
                i0 i0Var = this.f1750a;
                i0Var.getClass();
                atomicBoolean.set(false);
                i0.a.a(i0Var.f1761a, z10, z11);
            }
        });
    }

    public final void b(boolean z10) {
        if (this.f1765e == z10) {
            return;
        }
        this.f1765e = z10;
        if (this.f1764d) {
            a(true, z10);
        }
    }
}
