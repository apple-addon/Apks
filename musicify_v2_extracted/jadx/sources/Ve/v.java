package Ve;

import Re.RunnableC1913f1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f24213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f24214b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC2602e f24215c;

    public v(Executor executor, InterfaceC2602e interfaceC2602e) {
        this.f24213a = executor;
        this.f24215c = interfaceC2602e;
    }

    @Override // Ve.B
    public final void a(k kVar) {
        synchronized (this.f24214b) {
        }
        this.f24213a.execute(new RunnableC1913f1(this, kVar));
    }
}
