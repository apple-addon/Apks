package androidx.work.impl.workers;

import android.content.Context;
import androidx.work.AbstractC9554c;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import com.apple.android.music.model.notifications.InappNotificationsDB;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;
import p279N5.C3870Z;
import p424U5.C6665z;
import p424U5.InterfaceC6617A;
import p424U5.InterfaceC6636U;
import p424U5.InterfaceC6653n;
import p424U5.InterfaceC6659t;
import p463W5.C7417a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", InappNotificationsDB.InappNotificationsEntry.COLUMN_NAME_TEMPLATE_PARAMETERS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters parameters) {
        super(context, parameters);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(parameters, "parameters");
    }

    @Override // androidx.work.Worker
    public final AbstractC9554c.a doWork() {
        C3870Z c3870zM5949f = C3870Z.m5949f(getApplicationContext());
        C19981l.m26524f(c3870zM5949f, "getInstance(...)");
        WorkDatabase workDatabase = c3870zM5949f.f13175c;
        C19981l.m26524f(workDatabase, "getWorkDatabase(...)");
        InterfaceC6617A interfaceC6617AMo13940g = workDatabase.mo13940g();
        InterfaceC6659t interfaceC6659tMo13938e = workDatabase.mo13938e();
        InterfaceC6636U interfaceC6636UMo13941h = workDatabase.mo13941h();
        InterfaceC6653n interfaceC6653nMo13937d = workDatabase.mo13937d();
        c3870zM5949f.f13174b.f34573d.getClass();
        List<C6665z> listMo8967d = interfaceC6617AMo13940g.mo8967d(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List<C6665z> listMo8986w = interfaceC6617AMo13940g.mo8986w();
        List listMo8979p = interfaceC6617AMo13940g.mo8979p();
        if (!listMo8967d.isEmpty()) {
            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
            int i10 = C7417a.f25120a;
            abstractC3639rM5643a.getClass();
            AbstractC3639r abstractC3639rM5643a2 = AbstractC3639r.m5643a();
            C7417a.m9858a(interfaceC6659tMo13938e, interfaceC6636UMo13941h, interfaceC6653nMo13937d, listMo8967d);
            abstractC3639rM5643a2.getClass();
        }
        if (!listMo8986w.isEmpty()) {
            AbstractC3639r abstractC3639rM5643a3 = AbstractC3639r.m5643a();
            int i11 = C7417a.f25120a;
            abstractC3639rM5643a3.getClass();
            AbstractC3639r abstractC3639rM5643a4 = AbstractC3639r.m5643a();
            C7417a.m9858a(interfaceC6659tMo13938e, interfaceC6636UMo13941h, interfaceC6653nMo13937d, listMo8986w);
            abstractC3639rM5643a4.getClass();
        }
        if (!listMo8979p.isEmpty()) {
            AbstractC3639r abstractC3639rM5643a5 = AbstractC3639r.m5643a();
            int i12 = C7417a.f25120a;
            abstractC3639rM5643a5.getClass();
            AbstractC3639r abstractC3639rM5643a6 = AbstractC3639r.m5643a();
            C7417a.m9858a(interfaceC6659tMo13938e, interfaceC6636UMo13941h, interfaceC6653nMo13937d, listMo8979p);
            abstractC3639rM5643a6.getClass();
        }
        return new AbstractC9554c.a.c();
    }
}
