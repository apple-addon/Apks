package p452Ve;

import java.util.Objects;

/* JADX INFO: renamed from: Ve.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC7210t implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7211u f24528a;

    public RunnableC7210t(C7211u c7211u) {
        Objects.requireNonNull(c7211u);
        this.f24528a = c7211u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7211u c7211u = this.f24528a;
        synchronized (c7211u.f24530b) {
            try {
                InterfaceC7194d interfaceC7194d = c7211u.f24531c;
                if (interfaceC7194d != null) {
                    interfaceC7194d.onCanceled();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
