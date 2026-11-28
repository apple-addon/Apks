package p279N5;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.C9552a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import p258M5.AbstractC3639r;
import p403T5.C6360b;
import p403T5.InterfaceC6359a;
import p443V5.C7046c;

/* JADX INFO: renamed from: N5.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3901p implements InterfaceC6359a {

    /* JADX INFO: renamed from: b */
    public final Context f13265b;

    /* JADX INFO: renamed from: c */
    public final C9552a f13266c;

    /* JADX INFO: renamed from: d */
    public final C7046c f13267d;

    /* JADX INFO: renamed from: e */
    public final WorkDatabase f13268e;

    /* JADX INFO: renamed from: g */
    public final HashMap f13270g = new HashMap();

    /* JADX INFO: renamed from: f */
    public final HashMap f13269f = new HashMap();

    /* JADX INFO: renamed from: i */
    public final HashSet f13272i = new HashSet();

    /* JADX INFO: renamed from: j */
    public final ArrayList f13273j = new ArrayList();

    /* JADX INFO: renamed from: a */
    public PowerManager.WakeLock f13264a = null;

    /* JADX INFO: renamed from: k */
    public final Object f13274k = new Object();

    /* JADX INFO: renamed from: h */
    public final HashMap f13271h = new HashMap();

    static {
        AbstractC3639r.m5644b("Processor");
    }

    public C3901p(Context context, C9552a c9552a, C7046c c7046c, WorkDatabase workDatabase) {
        this.f13265b = context;
        this.f13266c = c9552a;
        this.f13267d = c7046c;
        this.f13268e = workDatabase;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5974d(C3890j0 c3890j0, int i10) {
        if (c3890j0 == null) {
            AbstractC3639r.m5643a().getClass();
            return false;
        }
        c3890j0.f13227m.mo6280Q(new C3878d0(i10));
        AbstractC3639r.m5643a().getClass();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m5975a(InterfaceC3873b interfaceC3873b) {
        synchronized (this.f13274k) {
            this.f13273j.add(interfaceC3873b);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C3890j0 m5976b(String str) {
        C3890j0 c3890j0 = (C3890j0) this.f13269f.remove(str);
        boolean z10 = c3890j0 != null;
        if (!z10) {
            c3890j0 = (C3890j0) this.f13270g.remove(str);
        }
        this.f13271h.remove(str);
        if (z10) {
            synchronized (this.f13274k) {
                try {
                    if (this.f13269f.isEmpty()) {
                        Context context = this.f13265b;
                        int i10 = C6360b.f21404k;
                        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        try {
                            this.f13265b.startService(intent);
                        } catch (Throwable unused) {
                            AbstractC3639r.m5643a().getClass();
                        }
                        PowerManager.WakeLock wakeLock = this.f13264a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.f13264a = null;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return c3890j0;
    }

    /* JADX INFO: renamed from: c */
    public final C3890j0 m5977c(String str) {
        C3890j0 c3890j0 = (C3890j0) this.f13269f.get(str);
        return c3890j0 == null ? (C3890j0) this.f13270g.get(str) : c3890j0;
    }
}
