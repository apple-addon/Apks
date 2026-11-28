package p431v3;

import G8.m;
import androidx.loader.app.LoaderManagerImpl;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class b<D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LoaderManagerImpl.LoaderInfo f77218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f77219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f77220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f77221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f77222f;

    /* JADX INFO: compiled from: MusicApp */
    public interface a<D> {
        void onLoadComplete(b<D> bVar, D d10);
    }

    public final void a() {
        p431v3.a aVar = (p431v3.a) this;
        if (aVar.f77214h != null) {
            boolean z10 = aVar.f77219c;
            if (!z10) {
                if (z10) {
                    aVar.a();
                    aVar.f77214h = new p431v3.a.RunnableC0848a();
                    aVar.b();
                } else {
                    aVar.f77222f = true;
                }
            }
            if (aVar.f77215i != null) {
                aVar.f77214h.getClass();
                aVar.f77214h = null;
                return;
            }
            aVar.f77214h.getClass();
            p431v3.a<D>.RunnableC0848a runnableC0848a = aVar.f77214h;
            runnableC0848a.f77226c.set(true);
            if (runnableC0848a.f77224a.cancel(false)) {
                aVar.f77215i = aVar.f77214h;
            }
            aVar.f77214h = null;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        Class<?> cls = getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append(" id=");
        return m.b(this.f77217a, "}", sb2);
    }
}
