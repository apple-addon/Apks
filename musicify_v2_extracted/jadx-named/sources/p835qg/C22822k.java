package p835qg;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p331Pg.InterfaceC4662b;
import pg.C21654p;

/* JADX INFO: renamed from: qg.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C22822k implements InterfaceC4662b {
    @Override // p331Pg.InterfaceC4662b
    public final Object get() {
        C21654p<ScheduledExecutorService> c21654p = ExecutorsRegistrar.f57020a;
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        builderDetectNetwork.detectResourceMismatches();
        builderDetectNetwork.detectUnbufferedIo();
        return new ScheduledExecutorServiceC22820i(Executors.newFixedThreadPool(4, new ThreadFactoryC22812a("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), ExecutorsRegistrar.f57023d.get());
    }
}
