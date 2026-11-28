package N5;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: renamed from: N5.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1665p implements T5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f13100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.work.a f13101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V5.c f13102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WorkDatabase f13103e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f13105g = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f13104f = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f13107i = new HashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f13108j = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PowerManager.WakeLock f13099a = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f13109k = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f13106h = new HashMap();

    static {
        M5.r.b("Processor");
    }

    public C1665p(Context context, androidx.work.a aVar, V5.c cVar, WorkDatabase workDatabase) {
        this.f13100b = context;
        this.f13101c = aVar;
        this.f13102d = cVar;
        this.f13103e = workDatabase;
    }

    public static boolean d(j0 j0Var, int i10) {
        if (j0Var == null) {
            M5.r.a().getClass();
            return false;
        }
        j0Var.f13062m.Q(new d0(i10));
        M5.r.a().getClass();
        return true;
    }

    public final void a(InterfaceC1651b interfaceC1651b) {
        synchronized (this.f13109k) {
            this.f13108j.add(interfaceC1651b);
        }
    }

    public final j0 b(String str) {
        j0 j0Var = (j0) this.f13104f.remove(str);
        boolean z10 = j0Var != null;
        if (!z10) {
            j0Var = (j0) this.f13105g.remove(str);
        }
        this.f13106h.remove(str);
        if (z10) {
            synchronized (this.f13109k) {
                try {
                    if (this.f13104f.isEmpty()) {
                        Context context = this.f13100b;
                        int i10 = T5.b.f21139k;
                        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        try {
                            this.f13100b.startService(intent);
                        } catch (Throwable unused) {
                            M5.r.a().getClass();
                        }
                        PowerManager.WakeLock wakeLock = this.f13099a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.f13099a = null;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return j0Var;
    }

    public final j0 c(String str) {
        j0 j0Var = (j0) this.f13104f.get(str);
        return j0Var == null ? (j0) this.f13105g.get(str) : j0Var;
    }
}
