package Ve;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f24209a;

    public t(u uVar) {
        Objects.requireNonNull(uVar);
        this.f24209a = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f24209a;
        synchronized (uVar.f24211b) {
            try {
                InterfaceC2601d interfaceC2601d = uVar.f24212c;
                if (interfaceC2601d != null) {
                    interfaceC2601d.onCanceled();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
