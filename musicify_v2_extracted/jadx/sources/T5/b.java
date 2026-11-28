package T5;

import Gj.f;
import M5.k;
import N5.C1665p;
import N5.C1670v;
import N5.InterfaceC1651b;
import N5.Z;
import Nj.InterfaceC1721r0;
import Q5.g;
import Q5.i;
import U5.r;
import U5.z;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.foreground.SystemForegroundService;
import androidx.work.impl.utils.o;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements g, InterfaceC1651b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f21139k = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f21140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V5.b f21141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f21142c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r f21143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f21144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f21145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f21146g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f21147h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public SystemForegroundService f21148j;

    static {
        M5.r.b("SystemFgDispatcher");
    }

    public b(Context context) {
        Z zF = Z.f(context);
        this.f21140a = zF;
        this.f21141b = zF.f13012d;
        this.f21143d = null;
        this.f21144e = new LinkedHashMap();
        this.f21146g = new HashMap();
        this.f21145f = new HashMap();
        this.f21147h = new i(zF.f13018j);
        zF.f13014f.a(this);
    }

    public static Intent a(Context context, r rVar, k kVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", rVar.f22155a);
        intent.putExtra("KEY_GENERATION", rVar.f22156b);
        intent.putExtra("KEY_NOTIFICATION_ID", kVar.f12268a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", kVar.f12269b);
        intent.putExtra("KEY_NOTIFICATION", kVar.f12270c);
        return intent;
    }

    public final void b(Intent intent) {
        if (this.f21148j == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int i10 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        r rVar = new r(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        M5.r.a().getClass();
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        k kVar = new k(intExtra, intExtra2, notification);
        LinkedHashMap linkedHashMap = this.f21144e;
        linkedHashMap.put(rVar, kVar);
        k kVar2 = (k) linkedHashMap.get(this.f21143d);
        if (kVar2 == null) {
            this.f21143d = rVar;
        } else {
            this.f21148j.f34081d.notify(intExtra, notification);
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                i10 |= ((k) ((Map.Entry) it.next()).getValue()).f12269b;
            }
            kVar = new k(kVar2.f12268a, i10, kVar2.f12270c);
        }
        this.f21148j.b(kVar.f12268a, kVar.f12269b, kVar.f12270c);
    }

    @Override // Q5.g
    public final void c(z zVar, Q5.b bVar) {
        if (bVar instanceof Q5.b.C0167b) {
            M5.r.a().getClass();
            r rVarJ = f.j(zVar);
            int i10 = ((Q5.b.C0167b) bVar).f15659a;
            Z z10 = this.f21140a;
            z10.getClass();
            z10.f13012d.c(new o(z10.f13014f, new C1670v(rVarJ), true, i10));
        }
    }

    @Override // N5.InterfaceC1651b
    public final void d(r rVar, boolean z10) {
        Map.Entry entry;
        synchronized (this.f21142c) {
            try {
                InterfaceC1721r0 interfaceC1721r0 = ((z) this.f21145f.remove(rVar)) != null ? (InterfaceC1721r0) this.f21146g.remove(rVar) : null;
                if (interfaceC1721r0 != null) {
                    interfaceC1721r0.a(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        k kVar = (k) this.f21144e.remove(rVar);
        if (rVar.equals(this.f21143d)) {
            if (this.f21144e.size() > 0) {
                Iterator it = this.f21144e.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f21143d = (r) entry.getKey();
                if (this.f21148j != null) {
                    k kVar2 = (k) entry.getValue();
                    this.f21148j.b(kVar2.f12268a, kVar2.f12269b, kVar2.f12270c);
                    this.f21148j.f34081d.cancel(kVar2.f12268a);
                }
            } else {
                this.f21143d = null;
            }
        }
        SystemForegroundService systemForegroundService = this.f21148j;
        if (kVar == null || systemForegroundService == null) {
            return;
        }
        M5.r rVarA = M5.r.a();
        rVar.toString();
        rVarA.getClass();
        systemForegroundService.f34081d.cancel(kVar.f12268a);
    }

    public final void e() {
        this.f21148j = null;
        synchronized (this.f21142c) {
            try {
                Iterator it = this.f21146g.values().iterator();
                while (it.hasNext()) {
                    ((InterfaceC1721r0) it.next()).a(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C1665p c1665p = this.f21140a.f13014f;
        synchronized (c1665p.f13109k) {
            c1665p.f13108j.remove(this);
        }
    }

    public final void f(int i10, int i11) {
        M5.r.a().getClass();
        for (Map.Entry entry : this.f21144e.entrySet()) {
            if (((k) entry.getValue()).f12269b == i11) {
                r rVar = (r) entry.getKey();
                Z z10 = this.f21140a;
                z10.getClass();
                z10.f13012d.c(new o(z10.f13014f, new C1670v(rVar), true, -128));
            }
        }
        SystemForegroundService systemForegroundService = this.f21148j;
        if (systemForegroundService != null) {
            systemForegroundService.f34079b = true;
            M5.r.a().getClass();
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf(i10);
        }
    }
}
