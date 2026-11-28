package androidx.work.impl.workers;

import M5.r;
import N5.Z;
import U5.A;
import U5.InterfaceC2440n;
import U5.InterfaceC2445t;
import U5.U;
import U5.z;
import W5.a;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.impl.WorkDatabase;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters parameters) {
        super(context, parameters);
        l.g(context, "context");
        l.g(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    public final c.a doWork() {
        Z zF = Z.f(getApplicationContext());
        l.f(zF, "getInstance(...)");
        WorkDatabase workDatabase = zF.f13011c;
        l.f(workDatabase, "getWorkDatabase(...)");
        A aG = workDatabase.g();
        InterfaceC2445t interfaceC2445tE = workDatabase.e();
        U uH = workDatabase.h();
        InterfaceC2440n interfaceC2440nD = workDatabase.d();
        zF.f13010b.f34053d.getClass();
        List<z> listD = aG.d(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<z> listW = aG.w();
        List listP = aG.p();
        if (!listD.isEmpty()) {
            r rVarA = r.a();
            int i10 = a.f24790a;
            rVarA.getClass();
            r rVarA2 = r.a();
            a.a(interfaceC2445tE, uH, interfaceC2440nD, listD);
            rVarA2.getClass();
        }
        if (!listW.isEmpty()) {
            r rVarA3 = r.a();
            int i11 = a.f24790a;
            rVarA3.getClass();
            r rVarA4 = r.a();
            a.a(interfaceC2445tE, uH, interfaceC2440nD, listW);
            rVarA4.getClass();
        }
        if (!listP.isEmpty()) {
            r rVarA5 = r.a();
            int i12 = a.f24790a;
            rVarA5.getClass();
            r rVarA6 = r.a();
            a.a(interfaceC2445tE, uH, interfaceC2440nD, listP);
            rVarA6.getClass();
        }
        return new c.a.C0409c();
    }
}
