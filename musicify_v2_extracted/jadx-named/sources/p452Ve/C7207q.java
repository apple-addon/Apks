package p452Ve;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: Ve.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7207q implements InterfaceC7186B {

    /* JADX INFO: renamed from: a */
    public final Executor f24520a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC7192b f24521b;

    /* JADX INFO: renamed from: c */
    public final C7190F f24522c;

    public C7207q(Executor executor, InterfaceC7192b interfaceC7192b, C7190F c7190f) {
        this.f24520a = executor;
        this.f24521b = interfaceC7192b;
        this.f24522c = c7190f;
    }

    @Override // p452Ve.InterfaceC7186B
    /* JADX INFO: renamed from: a */
    public final void mo9658a(AbstractC7201k abstractC7201k) {
        this.f24520a.execute(new RunnableC7206p(this, abstractC7201k));
    }
}
