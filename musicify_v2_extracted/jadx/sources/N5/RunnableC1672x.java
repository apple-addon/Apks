package N5;

import Nj.C1709l;
import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import p245le.C5413s;

/* JADX INFO: renamed from: N5.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1672x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13126c;

    public RunnableC1672x(p245le.h0 h0Var, C5413s c5413s) {
        this.f13124a = 2;
        this.f13125b = c5413s;
        Objects.requireNonNull(h0Var);
        this.f13126c = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13124a) {
            case 0:
                Zf.q qVar = (Zf.q) this.f13125b;
                boolean zIsCancelled = qVar.isCancelled();
                C1709l c1709l = (C1709l) this.f13126c;
                if (zIsCancelled) {
                    c1709l.q(null);
                    return;
                }
                try {
                    c1709l.resumeWith(p0.b(qVar));
                    return;
                } catch (ExecutionException e10) {
                    Throwable cause = e10.getCause();
                    kotlin.jvm.internal.l.d(cause);
                    c1709l.resumeWith(p020ai.r.a(cause));
                    return;
                }
            case 1:
                Zf.q qVar2 = (Zf.q) this.f13125b;
                boolean zIsCancelled2 = qVar2.isCancelled();
                C1709l c1709l2 = (C1709l) this.f13126c;
                if (zIsCancelled2) {
                    c1709l2.q(null);
                    return;
                }
                try {
                    c1709l2.resumeWith(T1.b.r(qVar2));
                    return;
                } catch (ExecutionException e11) {
                    Throwable cause2 = e11.getCause();
                    if (cause2 != null) {
                        c1709l2.resumeWith(p020ai.r.a(cause2));
                        return;
                    } else {
                        p020ai.i iVar = new p020ai.i();
                        kotlin.jvm.internal.l.k(iVar, kotlin.jvm.internal.l.class.getName());
                        throw iVar;
                    }
                }
            default:
                p245le.h0 h0Var = (p245le.h0) this.f13126c;
                int i10 = h0Var.f64429b;
                C5413s c5413s = (C5413s) this.f13125b;
                if (i10 > 0) {
                    Bundle bundle = h0Var.f64430c;
                    c5413s.c(bundle != null ? bundle.getBundle("ConnectionlessLifecycleHelper") : null);
                }
                if (h0Var.f64429b >= 2) {
                    c5413s.f();
                }
                if (h0Var.f64429b >= 3) {
                    c5413s.d();
                }
                if (h0Var.f64429b >= 4) {
                    c5413s.g();
                    return;
                }
                return;
        }
    }

    public RunnableC1672x(Zf.q qVar, C1709l c1709l, int i10) {
        this.f13124a = i10;
        switch (i10) {
            case 1:
                if (qVar != null) {
                    this.f13125b = qVar;
                    this.f13126c = c1709l;
                    return;
                } else {
                    IllegalArgumentException illegalArgumentException = new IllegalArgumentException(kotlin.jvm.internal.l.j("futureToObserve"));
                    kotlin.jvm.internal.l.k(illegalArgumentException, kotlin.jvm.internal.l.class.getName());
                    throw illegalArgumentException;
                }
            default:
                this.f13125b = qVar;
                this.f13126c = c1709l;
                return;
        }
    }
}
