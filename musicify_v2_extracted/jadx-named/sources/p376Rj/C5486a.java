package p376Rj;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Rj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5486a extends CancellationException {

    /* JADX INFO: renamed from: a */
    public final transient Object f18702a;

    public C5486a(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f18702a = obj;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
