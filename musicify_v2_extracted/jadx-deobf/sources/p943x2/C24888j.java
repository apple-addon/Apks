package p943x2;

import androidx.lifecycle.AbstractC9187u;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: x2.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24888j {

    /* JADX INFO: renamed from: a */
    public final Runnable f84716a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList<InterfaceC24889k> f84717b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c */
    public final HashMap f84718c = new HashMap();

    /* JADX INFO: renamed from: x2.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC9187u f84719a;

        /* JADX INFO: renamed from: b */
        public C24887i f84720b;

        public a(AbstractC9187u abstractC9187u, C24887i c24887i) {
            this.f84719a = abstractC9187u;
            this.f84720b = c24887i;
            abstractC9187u.mo12769a(c24887i);
        }
    }

    public C24888j(Runnable runnable) {
        this.f84716a = runnable;
    }

    /* JADX INFO: renamed from: a */
    public final void m31037a(InterfaceC24889k interfaceC24889k) {
        this.f84717b.remove(interfaceC24889k);
        a aVar = (a) this.f84718c.remove(interfaceC24889k);
        if (aVar != null) {
            aVar.f84719a.mo12772d(aVar.f84720b);
            aVar.f84720b = null;
        }
        this.f84716a.run();
    }
}
