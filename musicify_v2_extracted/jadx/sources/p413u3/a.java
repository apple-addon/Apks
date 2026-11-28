package p413u3;

import Nj.C1727u0;
import Nj.G;
import kotlin.jvm.internal.l;
import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements AutoCloseable, G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f76407a;

    public a(e coroutineContext) {
        l.g(coroutineContext, "coroutineContext");
        this.f76407a = coroutineContext;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        C1727u0.e(this.f76407a, null);
    }

    @Override // Nj.G
    public final e getCoroutineContext() {
        return this.f76407a;
    }
}
