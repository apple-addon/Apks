package androidx.work.impl.utils;

import androidx.work.C9552a;
import androidx.work.C9553b;
import androidx.work.impl.WorkDatabase;
import bi.C10076o;
import bi.C10080s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p138G8.C1592m;
import p258M5.AbstractC3617E;
import p279N5.C3848C;
import p279N5.InterfaceC3904r;
import p424U5.C6665z;

/* JADX INFO: renamed from: androidx.work.impl.utils.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9561e {
    /* JADX INFO: renamed from: a */
    public static final void m13951a(WorkDatabase workDatabase, C9552a configuration, C3848C continuation) {
        int i10;
        C19981l.m26525g(workDatabase, "workDatabase");
        C19981l.m26525g(configuration, "configuration");
        C19981l.m26525g(continuation, "continuation");
        ArrayList arrayListM14392v = C10076o.m14392v(continuation);
        int i11 = 0;
        while (!arrayListM14392v.isEmpty()) {
            List<? extends AbstractC3617E> list = ((C3848C) C10080s.m14409M(arrayListM14392v)).f13143e;
            C19981l.m26524f(list, "getWork(...)");
            List<? extends AbstractC3617E> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i10 = 0;
            } else {
                Iterator<T> it = list2.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    if (((AbstractC3617E) it.next()).f12393b.f22461j.m5639a() && (i10 = i10 + 1) < 0) {
                        C10076o.m14395y();
                        throw null;
                    }
                }
            }
            i11 += i10;
        }
        if (i11 == 0) {
            return;
        }
        int iMo8963B = workDatabase.mo13940g().mo8963B();
        int i12 = iMo8963B + i11;
        int i13 = configuration.f34579j;
        if (i12 > i13) {
            throw new IllegalArgumentException(C1592m.m2677b(i11, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.", C0004e.m31d("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", i13, ";\nalready enqueued count: ", iMo8963B, ";\ncurrent enqueue operation count: ")));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final C6665z m13952b(List<? extends InterfaceC3904r> schedulers, C6665z workSpec) {
        C19981l.m26525g(schedulers, "schedulers");
        C19981l.m26525g(workSpec, "workSpec");
        boolean zM13927a = workSpec.f22456e.m13927a("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
        boolean zM13927a2 = workSpec.f22456e.m13927a("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
        boolean zM13927a3 = workSpec.f22456e.m13927a("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
        if (zM13927a || !zM13927a2 || !zM13927a3) {
            return workSpec;
        }
        C9553b.a aVar = new C9553b.a();
        C9553b data = workSpec.f22456e;
        C19981l.m26525g(data, "data");
        aVar.m13929b(data.f34584a);
        String str = workSpec.f22454c;
        LinkedHashMap linkedHashMap = aVar.f34585a;
        linkedHashMap.put("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", str);
        C9553b c9553b = new C9553b(linkedHashMap);
        C9553b.b.m13932c(c9553b);
        return C6665z.m9022b(workSpec, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", c9553b, 0, 0L, 0, 0, 0L, 0, 33554411);
    }
}
