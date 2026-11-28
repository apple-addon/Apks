package p352r2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f74664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f74665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f74666c;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void onCancel();
    }

    public final void a(a aVar) {
        synchronized (this) {
            while (this.f74666c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f74665b == aVar) {
                return;
            }
            this.f74665b = aVar;
            if (this.f74664a) {
                aVar.onCancel();
            }
        }
    }
}
