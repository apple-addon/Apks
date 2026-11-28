package p403T5;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.foreground.SystemForegroundService;
import androidx.work.impl.utils.RunnableC9571o;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p149Gj.C1715f;
import p258M5.AbstractC3639r;
import p258M5.C3632k;
import p279N5.C3870Z;
import p279N5.C3901p;
import p279N5.C3908v;
import p279N5.InterfaceC3873b;
import p292Nj.InterfaceC4124r0;
import p341Q5.AbstractC4729b;
import p341Q5.C4736i;
import p341Q5.InterfaceC4734g;
import p424U5.C6657r;
import p424U5.C6665z;
import p443V5.InterfaceC7045b;

/* JADX INFO: renamed from: T5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6360b implements InterfaceC4734g, InterfaceC3873b {

    /* JADX INFO: renamed from: k */
    public static final /* synthetic */ int f21404k = 0;

    /* JADX INFO: renamed from: a */
    public final C3870Z f21405a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7045b f21406b;

    /* JADX INFO: renamed from: c */
    public final Object f21407c = new Object();

    /* JADX INFO: renamed from: d */
    public C6657r f21408d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f21409e;

    /* JADX INFO: renamed from: f */
    public final HashMap f21410f;

    /* JADX INFO: renamed from: g */
    public final HashMap f21411g;

    /* JADX INFO: renamed from: h */
    public final C4736i f21412h;

    /* JADX INFO: renamed from: j */
    public SystemForegroundService f21413j;

    static {
        AbstractC3639r.m5644b("SystemFgDispatcher");
    }

    public C6360b(Context context) {
        C3870Z c3870zM5949f = C3870Z.m5949f(context);
        this.f21405a = c3870zM5949f;
        this.f21406b = c3870zM5949f.f13176d;
        this.f21408d = null;
        this.f21409e = new LinkedHashMap();
        this.f21411g = new HashMap();
        this.f21410f = new HashMap();
        this.f21412h = new C4736i(c3870zM5949f.f13182j);
        c3870zM5949f.f13178f.m5975a(this);
    }

    /* JADX INFO: renamed from: a */
    public static Intent m8645a(Context context, C6657r c6657r, C3632k c3632k) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", c6657r.f22438a);
        intent.putExtra("KEY_GENERATION", c6657r.f22439b);
        intent.putExtra("KEY_NOTIFICATION_ID", c3632k.f12420a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c3632k.f12421b);
        intent.putExtra("KEY_NOTIFICATION", c3632k.f12422c);
        return intent;
    }

    /* JADX INFO: renamed from: b */
    public final void m8646b(Intent intent) {
        if (this.f21413j == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int i10 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        C6657r c6657r = new C6657r(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        AbstractC3639r.m5643a().getClass();
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        C3632k c3632k = new C3632k(intExtra, intExtra2, notification);
        LinkedHashMap linkedHashMap = this.f21409e;
        linkedHashMap.put(c6657r, c3632k);
        C3632k c3632k2 = (C3632k) linkedHashMap.get(this.f21408d);
        if (c3632k2 == null) {
            this.f21408d = c6657r;
        } else {
            this.f21413j.f34602d.notify(intExtra, notification);
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                i10 |= ((C3632k) ((Map.Entry) it.next()).getValue()).f12421b;
            }
            c3632k = new C3632k(c3632k2.f12420a, i10, c3632k2.f12422c);
        }
        this.f21413j.m13946b(c3632k.f12420a, c3632k.f12421b, c3632k.f12422c);
    }

    @Override // p341Q5.InterfaceC4734g
    /* JADX INFO: renamed from: c */
    public final void mo6726c(C6665z c6665z, AbstractC4729b abstractC4729b) {
        if (abstractC4729b instanceof AbstractC4729b.b) {
            AbstractC3639r.m5643a().getClass();
            C6657r c6657rM2924j = C1715f.m2924j(c6665z);
            int i10 = ((AbstractC4729b.b) abstractC4729b).f15855a;
            C3870Z c3870z = this.f21405a;
            c3870z.getClass();
            c3870z.f13176d.m9554c(new RunnableC9571o(c3870z.f13178f, new C3908v(c6657rM2924j), true, i10));
        }
    }

    @Override // p279N5.InterfaceC3873b
    /* JADX INFO: renamed from: d */
    public final void mo5956d(C6657r c6657r, boolean z10) {
        Map.Entry entry;
        synchronized (this.f21407c) {
            try {
                InterfaceC4124r0 interfaceC4124r0 = ((C6665z) this.f21410f.remove(c6657r)) != null ? (InterfaceC4124r0) this.f21411g.remove(c6657r) : null;
                if (interfaceC4124r0 != null) {
                    interfaceC4124r0.mo6132a(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C3632k c3632k = (C3632k) this.f21409e.remove(c6657r);
        if (c6657r.equals(this.f21408d)) {
            if (this.f21409e.size() > 0) {
                Iterator it = this.f21409e.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f21408d = (C6657r) entry.getKey();
                if (this.f21413j != null) {
                    C3632k c3632k2 = (C3632k) entry.getValue();
                    this.f21413j.m13946b(c3632k2.f12420a, c3632k2.f12421b, c3632k2.f12422c);
                    this.f21413j.f34602d.cancel(c3632k2.f12420a);
                }
            } else {
                this.f21408d = null;
            }
        }
        SystemForegroundService systemForegroundService = this.f21413j;
        if (c3632k == null || systemForegroundService == null) {
            return;
        }
        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
        c6657r.toString();
        abstractC3639rM5643a.getClass();
        systemForegroundService.f34602d.cancel(c3632k.f12420a);
    }

    /* JADX INFO: renamed from: e */
    public final void m8647e() {
        this.f21413j = null;
        synchronized (this.f21407c) {
            try {
                Iterator it = this.f21411g.values().iterator();
                while (it.hasNext()) {
                    ((InterfaceC4124r0) it.next()).mo6132a(null);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C3901p c3901p = this.f21405a.f13178f;
        synchronized (c3901p.f13274k) {
            c3901p.f13273j.remove(this);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m8648f(int i10, int i11) {
        AbstractC3639r.m5643a().getClass();
        for (Map.Entry entry : this.f21409e.entrySet()) {
            if (((C3632k) entry.getValue()).f12421b == i11) {
                C6657r c6657r = (C6657r) entry.getKey();
                C3870Z c3870z = this.f21405a;
                c3870z.getClass();
                c3870z.f13176d.m9554c(new RunnableC9571o(c3870z.f13178f, new C3908v(c6657r), true, -128));
            }
        }
        SystemForegroundService systemForegroundService = this.f21413j;
        if (systemForegroundService != null) {
            systemForegroundService.f34600b = true;
            AbstractC3639r.m5643a().getClass();
            systemForegroundService.stopForeground(true);
            systemForegroundService.stopSelf(i10);
        }
    }
}
