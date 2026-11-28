package p292Nj;

import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.C19981l;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Nj.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4097e<T> extends AbstractC4089a<T> {

    /* JADX INFO: renamed from: d */
    public final Thread f13788d;

    /* JADX INFO: renamed from: e */
    public final AbstractC4098e0 f13789e;

    public C4097e(InterfaceC18310e interfaceC18310e, Thread thread, AbstractC4098e0 abstractC4098e0) {
        super(interfaceC18310e, true);
        this.f13788d = thread;
        this.f13789e = abstractC4098e0;
    }

    @Override // p292Nj.C4136x0
    /* JADX INFO: renamed from: K */
    public final void mo6192K(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f13788d;
        if (C19981l.m26521c(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
