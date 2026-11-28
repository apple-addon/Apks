package p279N5;

import androidx.work.WorkerParameters;
import androidx.work.impl.utils.RunnableC9571o;
import kotlin.jvm.internal.C19981l;
import p443V5.InterfaceC7045b;

/* JADX INFO: renamed from: N5.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3868X {

    /* JADX INFO: renamed from: a */
    public final C3901p f13166a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7045b f13167b;

    public C3868X(C3901p processor, InterfaceC7045b workTaskExecutor) {
        C19981l.m26525g(processor, "processor");
        C19981l.m26525g(workTaskExecutor, "workTaskExecutor");
        this.f13166a = processor;
        this.f13167b = workTaskExecutor;
    }

    /* JADX INFO: renamed from: a */
    public final void m5946a(C3908v workSpecId, WorkerParameters.C9551a c9551a) {
        C19981l.m26525g(workSpecId, "workSpecId");
        this.f13167b.m9554c(new RunnableC3867W(this, workSpecId, c9551a, 0));
    }

    /* JADX INFO: renamed from: b */
    public final void m5947b(C3908v workSpecId, int i10) {
        C19981l.m26525g(workSpecId, "workSpecId");
        this.f13167b.m9554c(new RunnableC9571o(this.f13166a, workSpecId, false, i10));
    }
}
