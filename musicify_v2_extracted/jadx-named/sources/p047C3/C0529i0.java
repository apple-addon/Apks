package p047C3;

import android.content.Context;
import android.os.Looper;
import android.os.PowerManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: C3.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0529i0 {

    /* JADX INFO: renamed from: a */
    public final a f1755a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0546t f1756b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0546t f1757c;

    /* JADX INFO: renamed from: d */
    public boolean f1758d;

    /* JADX INFO: renamed from: e */
    public boolean f1759e;

    /* JADX INFO: renamed from: C3.i0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Context f1760a;

        /* JADX INFO: renamed from: b */
        public PowerManager.WakeLock f1761b;

        public a(Context context) {
            this.f1760a = context;
        }

        /* JADX INFO: renamed from: a */
        public static void m1024a(a aVar, boolean z10, boolean z11) {
            synchronized (aVar) {
                boolean z12 = false;
                if (z10) {
                    if (aVar.f1761b == null) {
                        if (aVar.f1760a.checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                            C0550x.m1062g("WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                            return;
                        }
                        PowerManager powerManager = (PowerManager) aVar.f1760a.getSystemService("power");
                        if (powerManager == null) {
                            C0550x.m1062g("PowerManager is null, therefore not creating the WakeLock.");
                            return;
                        } else {
                            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                            aVar.f1761b = wakeLockNewWakeLock;
                            wakeLockNewWakeLock.setReferenceCounted(false);
                        }
                    }
                }
                PowerManager.WakeLock wakeLock = aVar.f1761b;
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

    public C0529i0(Context context, Looper looper, C0503Q c0503q) {
        this.f1755a = new a(context.getApplicationContext());
        this.f1756b = c0503q.createHandler(looper, null);
        this.f1757c = c0503q.createHandler(Looper.getMainLooper(), null);
    }

    /* JADX INFO: renamed from: a */
    public final void m1022a(final boolean z10, final boolean z11) {
        boolean z12 = z10 && z11;
        InterfaceC0546t interfaceC0546t = this.f1756b;
        if (z12) {
            interfaceC0546t.post(new Runnable() { // from class: C3.e0
                @Override // java.lang.Runnable
                public final void run() {
                    C0529i0.a.m1024a(this.f1732a.f1755a, z10, z11);
                }
            });
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        this.f1757c.mo917e(new RunnableC0523f0(this, 0, atomicBoolean));
        interfaceC0546t.post(new Runnable() { // from class: C3.g0
            @Override // java.lang.Runnable
            public final void run() {
                C0529i0 c0529i0 = this.f1744a;
                c0529i0.getClass();
                atomicBoolean.set(false);
                C0529i0.a.m1024a(c0529i0.f1755a, z10, z11);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m1023b(boolean z10) {
        if (this.f1759e == z10) {
            return;
        }
        this.f1759e = z10;
        if (this.f1758d) {
            m1022a(true, z10);
        }
    }
}
