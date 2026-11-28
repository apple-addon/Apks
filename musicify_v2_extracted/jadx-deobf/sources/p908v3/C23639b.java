package p908v3;

import androidx.loader.app.LoaderManagerImpl;
import p138G8.C1592m;

/* JADX INFO: renamed from: v3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C23639b<D> {

    /* JADX INFO: renamed from: a */
    public int f78973a;

    /* JADX INFO: renamed from: b */
    public LoaderManagerImpl.LoaderInfo f78974b;

    /* JADX INFO: renamed from: c */
    public boolean f78975c;

    /* JADX INFO: renamed from: d */
    public boolean f78976d;

    /* JADX INFO: renamed from: e */
    public boolean f78977e;

    /* JADX INFO: renamed from: f */
    public boolean f78978f;

    /* JADX INFO: renamed from: v3.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a<D> {
        void onLoadComplete(C23639b<D> c23639b, D d10);
    }

    /* JADX INFO: renamed from: a */
    public final void m29986a() {
        AbstractC23638a abstractC23638a = (AbstractC23638a) this;
        if (abstractC23638a.f78970h != null) {
            boolean z10 = abstractC23638a.f78975c;
            if (!z10) {
                if (z10) {
                    abstractC23638a.m29986a();
                    abstractC23638a.f78970h = new AbstractC23638a.a();
                    abstractC23638a.m29982b();
                } else {
                    abstractC23638a.f78978f = true;
                }
            }
            if (abstractC23638a.f78971i != null) {
                abstractC23638a.f78970h.getClass();
                abstractC23638a.f78970h = null;
                return;
            }
            abstractC23638a.f78970h.getClass();
            AbstractC23638a<D>.a aVar = abstractC23638a.f78970h;
            aVar.f78982c.set(true);
            if (aVar.f78980a.cancel(false)) {
                abstractC23638a.f78971i = abstractC23638a.f78970h;
            }
            abstractC23638a.f78970h = null;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        Class<?> cls = getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append(" id=");
        return C1592m.m2677b(this.f78973a, "}", sb2);
    }
}
