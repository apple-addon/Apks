package p174I3;

import java.util.concurrent.Executor;
import p047C3.InterfaceC0546t;

/* JADX INFO: renamed from: I3.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ExecutorC2199T implements Executor {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC0546t f7066a;

    public /* synthetic */ ExecutorC2199T(InterfaceC0546t interfaceC0546t) {
        this.f7066a = interfaceC0546t;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f7066a.post(runnable);
    }
}
