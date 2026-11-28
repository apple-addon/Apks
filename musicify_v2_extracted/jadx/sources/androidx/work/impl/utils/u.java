package androidx.work.impl.utils;

import N5.C1665p;
import N5.j0;
import U5.A;
import U5.z;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.UUID;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V5.c f34128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T5.a f34129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final A f34130c;

    static {
        M5.r.b("WMFgUpdater");
    }

    @SuppressLint({"LambdaLast"})
    public u(WorkDatabase workDatabase, T5.a aVar, V5.c cVar) {
        this.f34129b = aVar;
        this.f34128a = cVar;
        this.f34130c = workDatabase.g();
    }

    public final T1.c.d a(final Context context, final UUID uuid, final M5.k kVar) {
        V5.c cVar = this.f34128a;
        return M5.q.a(cVar.f23499a, "setForegroundAsync", new p308oi.a() { // from class: androidx.work.impl.utils.t
            @Override // p308oi.a
            public final Object invoke() {
                u uVar = this.f34124a;
                UUID uuid2 = uuid;
                M5.k kVar2 = kVar;
                Context context2 = context;
                uVar.getClass();
                String string = uuid2.toString();
                z zVarI = uVar.f34130c.i(string);
                if (zVarI == null || zVarI.f22170b.a()) {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                C1665p c1665p = (C1665p) uVar.f34129b;
                synchronized (c1665p.f13109k) {
                    try {
                        M5.r.a().getClass();
                        j0 j0Var = (j0) c1665p.f13105g.remove(string);
                        if (j0Var != null) {
                            if (c1665p.f13099a == null) {
                                PowerManager.WakeLock wakeLockA = p.a(c1665p.f13100b);
                                c1665p.f13099a = wakeLockA;
                                wakeLockA.acquire();
                            }
                            c1665p.f13104f.put(string, j0Var);
                            c1665p.f13100b.startForegroundService(T5.b.a(c1665p.f13100b, Gj.f.j(j0Var.f13051a), kVar2));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                U5.r rVarJ = Gj.f.j(zVarI);
                int i10 = T5.b.f21139k;
                Intent intent = new Intent(context2, (Class<?>) SystemForegroundService.class);
                intent.setAction("ACTION_NOTIFY");
                intent.putExtra("KEY_NOTIFICATION_ID", kVar2.f12268a);
                intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", kVar2.f12269b);
                intent.putExtra("KEY_NOTIFICATION", kVar2.f12270c);
                intent.putExtra("KEY_WORKSPEC_ID", rVarJ.f22155a);
                intent.putExtra("KEY_GENERATION", rVarJ.f22156b);
                context2.startService(intent);
                return null;
            }
        });
    }
}
