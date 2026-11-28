package p466x0;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: x0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6736h extends CancellationException {
    public C6736h() {
        super("Anchored drag finished");
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(m0.f82648a);
        return this;
    }
}
