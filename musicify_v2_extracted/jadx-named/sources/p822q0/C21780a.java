package p822q0;

import java.util.concurrent.CancellationException;
import p873t0.C23244a;

/* JADX INFO: renamed from: q0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21780a extends CancellationException {
    public C21780a() {
        super("Anchored drag finished");
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(C23244a.f77558a);
        return this;
    }
}
