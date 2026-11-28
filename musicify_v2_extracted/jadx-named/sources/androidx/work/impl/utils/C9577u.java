package androidx.work.impl.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.UUID;
import p149Gj.C1715f;
import p258M5.AbstractC3639r;
import p258M5.C3632k;
import p258M5.C3638q;
import p279N5.C3890j0;
import p279N5.C3901p;
import p399T1.C6265c;
import p403T5.C6360b;
import p403T5.InterfaceC6359a;
import p424U5.C6657r;
import p424U5.C6665z;
import p424U5.InterfaceC6617A;
import p443V5.C7046c;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: androidx.work.impl.utils.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9577u {

    /* JADX INFO: renamed from: a */
    public final C7046c f34649a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6359a f34650b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC6617A f34651c;

    static {
        AbstractC3639r.m5644b("WMFgUpdater");
    }

    @SuppressLint({"LambdaLast"})
    public C9577u(WorkDatabase workDatabase, InterfaceC6359a interfaceC6359a, C7046c c7046c) {
        this.f34650b = interfaceC6359a;
        this.f34649a = c7046c;
        this.f34651c = workDatabase.mo13940g();
    }

    /* JADX INFO: renamed from: a */
    public final C6265c.d m13958a(final Context context, final UUID uuid, final C3632k c3632k) {
        C7046c c7046c = this.f34649a;
        return C3638q.m5641a(c7046c.f23803a, "setForegroundAsync", new InterfaceC21222a() { // from class: androidx.work.impl.utils.t
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                C9577u c9577u = this.f34645a;
                UUID uuid2 = uuid;
                C3632k c3632k2 = c3632k;
                Context context2 = context;
                c9577u.getClass();
                String string = uuid2.toString();
                C6665z c6665zMo8972i = c9577u.f34651c.mo8972i(string);
                if (c6665zMo8972i == null || c6665zMo8972i.f22453b.m5627a()) {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                C3901p c3901p = (C3901p) c9577u.f34650b;
                synchronized (c3901p.f13274k) {
                    try {
                        AbstractC3639r.m5643a().getClass();
                        C3890j0 c3890j0 = (C3890j0) c3901p.f13270g.remove(string);
                        if (c3890j0 != null) {
                            if (c3901p.f13264a == null) {
                                PowerManager.WakeLock wakeLockM13957a = C9572p.m13957a(c3901p.f13265b);
                                c3901p.f13264a = wakeLockM13957a;
                                wakeLockM13957a.acquire();
                            }
                            c3901p.f13269f.put(string, c3890j0);
                            c3901p.f13265b.startForegroundService(C6360b.m8645a(c3901p.f13265b, C1715f.m2924j(c3890j0.f13215a), c3632k2));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                C6657r c6657rM2924j = C1715f.m2924j(c6665zMo8972i);
                int i10 = C6360b.f21404k;
                Intent intent = new Intent(context2, (Class<?>) SystemForegroundService.class);
                intent.setAction("ACTION_NOTIFY");
                intent.putExtra("KEY_NOTIFICATION_ID", c3632k2.f12420a);
                intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c3632k2.f12421b);
                intent.putExtra("KEY_NOTIFICATION", c3632k2.f12422c);
                intent.putExtra("KEY_WORKSPEC_ID", c6657rM2924j.f22438a);
                intent.putExtra("KEY_GENERATION", c6657rM2924j.f22439b);
                context2.startService(intent);
                return null;
            }
        });
    }
}
