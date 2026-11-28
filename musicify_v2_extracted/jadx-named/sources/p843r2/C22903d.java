package p843r2;

/* JADX INFO: renamed from: r2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C22903d {

    /* JADX INFO: renamed from: a */
    public boolean f76382a;

    /* JADX INFO: renamed from: b */
    public a f76383b;

    /* JADX INFO: renamed from: c */
    public boolean f76384c;

    /* JADX INFO: renamed from: r2.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void onCancel();
    }

    /* JADX INFO: renamed from: a */
    public final void m29231a(a aVar) {
        synchronized (this) {
            while (this.f76384c) {
                try {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (this.f76383b == aVar) {
                return;
            }
            this.f76383b = aVar;
            if (this.f76382a) {
                aVar.onCancel();
            }
        }
    }
}
