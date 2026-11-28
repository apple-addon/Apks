package Nj;

import Uj.C2509h;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f13593a;

    public X(C c10) {
        this.f13593a = c10;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        p108ei.f fVar = p108ei.f.f57341a;
        C c10 = this.f13593a;
        if (C2509h.c(c10, fVar)) {
            C2509h.b(c10, fVar, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f13593a.toString();
    }
}
