package p345qg;

import Pg.b;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p326pg.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements b {
    @Override // Pg.b
    public final Object get() {
        p<ScheduledExecutorService> pVar = ExecutorsRegistrar.f55546a;
        return new i(Executors.newCachedThreadPool(new a("Firebase Blocking", 11, null)), ExecutorsRegistrar.f55549d.get());
    }
}
