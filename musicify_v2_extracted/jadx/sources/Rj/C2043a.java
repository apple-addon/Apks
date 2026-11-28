package Rj;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Rj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2043a extends CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient Object f18461a;

    public C2043a(Object obj) {
        super("Flow was aborted, no more elements needed");
        this.f18461a = obj;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
