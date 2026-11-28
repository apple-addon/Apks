package p331q0;

import java.util.concurrent.CancellationException;
import p390t0.a;

/* JADX INFO: renamed from: q0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5747a extends CancellationException {
    public C5747a() {
        super("Anchored drag finished");
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(a.f75821a);
        return this;
    }
}
