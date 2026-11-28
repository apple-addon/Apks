package p452Ve;

import java.util.concurrent.Executor;
import p371Re.RunnableC5274f1;

/* JADX INFO: renamed from: Ve.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7212v implements InterfaceC7186B {

    /* JADX INFO: renamed from: a */
    public final Executor f24532a;

    /* JADX INFO: renamed from: b */
    public final Object f24533b = new Object();

    /* JADX INFO: renamed from: c */
    public final InterfaceC7195e f24534c;

    public C7212v(Executor executor, InterfaceC7195e interfaceC7195e) {
        this.f24532a = executor;
        this.f24534c = interfaceC7195e;
    }

    @Override // p452Ve.InterfaceC7186B
    /* JADX INFO: renamed from: a */
    public final void mo9658a(AbstractC7201k abstractC7201k) {
        synchronized (this.f24533b) {
        }
        this.f24532a.execute(new RunnableC5274f1(this, abstractC7201k));
    }
}
