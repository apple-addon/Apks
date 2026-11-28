package androidx.work.impl.utils;

import M5.E;
import N5.C;
import U5.z;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final void a(WorkDatabase workDatabase, androidx.work.a configuration, C continuation) {
        int i10;
        kotlin.jvm.internal.l.g(workDatabase, "workDatabase");
        kotlin.jvm.internal.l.g(configuration, "configuration");
        kotlin.jvm.internal.l.g(continuation, "continuation");
        ArrayList arrayListV = p042bi.o.v(continuation);
        int i11 = 0;
        while (!arrayListV.isEmpty()) {
            List<? extends E> list = ((C) p042bi.s.M(arrayListV)).f12980e;
            kotlin.jvm.internal.l.f(list, "getWork(...)");
            List<? extends E> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i10 = 0;
            } else {
                Iterator<T> it = list2.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    if (((E) it.next()).f12241b.f22178j.a() && (i10 = i10 + 1) < 0) {
                        p042bi.o.y();
                        throw null;
                    }
                }
            }
            i11 += i10;
        }
        if (i11 == 0) {
            return;
        }
        int iB = workDatabase.g().B();
        int i12 = iB + i11;
        int i13 = configuration.f34059j;
        if (i12 > i13) {
            throw new IllegalArgumentException(G8.m.b(i11, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed.", A.e.d("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", i13, ";\nalready enqueued count: ", iB, ";\ncurrent enqueue operation count: ")));
        }
    }

    public static final z b(List<? extends N5.r> schedulers, z workSpec) {
        kotlin.jvm.internal.l.g(schedulers, "schedulers");
        kotlin.jvm.internal.l.g(workSpec, "workSpec");
        boolean zA = workSpec.f22173e.a("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
        boolean zA2 = workSpec.f22173e.a("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
        boolean zA3 = workSpec.f22173e.a("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
        if (zA || !zA2 || !zA3) {
            return workSpec;
        }
        androidx.work.b.a aVar = new androidx.work.b.a();
        androidx.work.b data = workSpec.f22173e;
        kotlin.jvm.internal.l.g(data, "data");
        aVar.b(data.f34063a);
        String str = workSpec.f22171c;
        LinkedHashMap linkedHashMap = aVar.f34064a;
        linkedHashMap.put("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", str);
        androidx.work.b bVar = new androidx.work.b(linkedHashMap);
        androidx.work.b.C0407b.c(bVar);
        return z.b(workSpec, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", bVar, 0, 0L, 0, 0, 0L, 0, 33554411);
    }
}
