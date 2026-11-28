package p292Nj;

import java.util.concurrent.Executor;
import p436Uj.C6881h;
import p625ei.C18311f;

/* JADX INFO: renamed from: Nj.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC4085X implements Executor {

    /* JADX INFO: renamed from: a */
    public final AbstractC4044C f13767a;

    public ExecutorC4085X(AbstractC4044C abstractC4044C) {
        this.f13767a = abstractC4044C;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        C18311f c18311f = C18311f.f58862a;
        AbstractC4044C abstractC4044C = this.f13767a;
        if (C6881h.m9251c(abstractC4044C, c18311f)) {
            C6881h.m9250b(abstractC4044C, c18311f, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f13767a.toString();
    }
}
