package p345qg;

import Pg.b;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p326pg.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements b {
    @Override // Pg.b
    public final Object get() {
        p<ScheduledExecutorService> pVar = ExecutorsRegistrar.f55546a;
        return Executors.newSingleThreadScheduledExecutor(new a("Firebase Scheduler", 0, null));
    }
}
