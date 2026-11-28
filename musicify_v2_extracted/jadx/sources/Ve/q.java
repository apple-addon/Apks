package Ve;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f24201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC2599b f24202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f24203c;

    public q(Executor executor, InterfaceC2599b interfaceC2599b, F f10) {
        this.f24201a = executor;
        this.f24202b = interfaceC2599b;
        this.f24203c = f10;
    }

    @Override // Ve.B
    public final void a(k kVar) {
        this.f24201a.execute(new p(this, kVar));
    }
}
