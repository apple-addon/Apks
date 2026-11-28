package p452Ve;

import java.util.Objects;
import ne.C20856m;

/* JADX INFO: renamed from: Ve.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC7213w implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC7201k f24535a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7214x f24536b;

    public RunnableC7213w(C7214x c7214x, AbstractC7201k abstractC7201k) {
        this.f24535a = abstractC7201k;
        Objects.requireNonNull(c7214x);
        this.f24536b = c7214x;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7214x c7214x = this.f24536b;
        synchronized (c7214x.f24538b) {
            try {
                InterfaceC7196f interfaceC7196f = c7214x.f24539c;
                if (interfaceC7196f != null) {
                    Exception excMo9670j = this.f24535a.mo9670j();
                    C20856m.m27427h(excMo9670j);
                    interfaceC7196f.onFailure(excMo9670j);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
