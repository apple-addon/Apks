package p279N5;

import ai.C8532i;
import ai.C8541r;
import android.os.Bundle;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p399T1.AbstractC6264b;
import p533Zf.InterfaceFutureC8297q;
import p750le.C20367h0;
import p750le.C20379s;

/* JADX INFO: renamed from: N5.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3910x implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13289a;

    /* JADX INFO: renamed from: b */
    public final Object f13290b;

    /* JADX INFO: renamed from: c */
    public final Object f13291c;

    public RunnableC3910x(C20367h0 c20367h0, C20379s c20379s) {
        this.f13289a = 2;
        this.f13290b = c20379s;
        Objects.requireNonNull(c20367h0);
        this.f13291c = c20367h0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13289a) {
            case 0:
                InterfaceFutureC8297q interfaceFutureC8297q = (InterfaceFutureC8297q) this.f13290b;
                boolean zIsCancelled = interfaceFutureC8297q.isCancelled();
                C4111l c4111l = (C4111l) this.f13291c;
                if (zIsCancelled) {
                    c4111l.mo6231q(null);
                    return;
                }
                try {
                    c4111l.resumeWith(C3902p0.m5979b(interfaceFutureC8297q));
                    return;
                } catch (ExecutionException e10) {
                    Throwable cause = e10.getCause();
                    C19981l.m26522d(cause);
                    c4111l.resumeWith(C8541r.m11033a(cause));
                    return;
                }
            case 1:
                InterfaceFutureC8297q interfaceFutureC8297q2 = (InterfaceFutureC8297q) this.f13290b;
                boolean zIsCancelled2 = interfaceFutureC8297q2.isCancelled();
                C4111l c4111l2 = (C4111l) this.f13291c;
                if (zIsCancelled2) {
                    c4111l2.mo6231q(null);
                    return;
                }
                try {
                    c4111l2.resumeWith(AbstractC6264b.m8591r(interfaceFutureC8297q2));
                    return;
                } catch (ExecutionException e11) {
                    Throwable cause2 = e11.getCause();
                    if (cause2 != null) {
                        c4111l2.resumeWith(C8541r.m11033a(cause2));
                        return;
                    } else {
                        C8532i c8532i = new C8532i();
                        C19981l.m26529k(c8532i, C19981l.class.getName());
                        throw c8532i;
                    }
                }
            default:
                C20367h0 c20367h0 = (C20367h0) this.f13291c;
                int i10 = c20367h0.f66073b;
                C20379s c20379s = (C20379s) this.f13290b;
                if (i10 > 0) {
                    Bundle bundle = c20367h0.f66074c;
                    c20379s.mo26819c(bundle != null ? bundle.getBundle("ConnectionlessLifecycleHelper") : null);
                }
                if (c20367h0.f66073b >= 2) {
                    c20379s.mo26832f();
                }
                if (c20367h0.f66073b >= 3) {
                    c20379s.mo26831d();
                }
                if (c20367h0.f66073b >= 4) {
                    c20379s.mo26833g();
                    return;
                }
                return;
        }
    }

    public RunnableC3910x(InterfaceFutureC8297q interfaceFutureC8297q, C4111l c4111l, int i10) {
        this.f13289a = i10;
        switch (i10) {
            case 1:
                if (interfaceFutureC8297q != null) {
                    this.f13290b = interfaceFutureC8297q;
                    this.f13291c = c4111l;
                    return;
                } else {
                    IllegalArgumentException illegalArgumentException = new IllegalArgumentException(C19981l.m26528j("futureToObserve"));
                    C19981l.m26529k(illegalArgumentException, C19981l.class.getName());
                    throw illegalArgumentException;
                }
            default:
                this.f13290b = interfaceFutureC8297q;
                this.f13291c = c4111l;
                return;
        }
    }
}
