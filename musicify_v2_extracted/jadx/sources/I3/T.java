package I3;

import C3.InterfaceC1001t;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1001t f6998a;

    public /* synthetic */ T(InterfaceC1001t interfaceC1001t) {
        this.f6998a = interfaceC1001t;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f6998a.post(runnable);
    }
}
