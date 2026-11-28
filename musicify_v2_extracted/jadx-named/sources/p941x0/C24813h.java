package p941x0;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: x0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24813h extends CancellationException {
    public C24813h() {
        super("Anchored drag finished");
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(C24824m0.f84494a);
        return this;
    }
}
