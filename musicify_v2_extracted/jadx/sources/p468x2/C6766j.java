package p468x2;

import androidx.lifecycle.AbstractC2922u;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: x2.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6766j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f82867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<InterfaceC6767k> f82868b = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f82869c = new HashMap();

    /* JADX INFO: renamed from: x2.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2922u f82870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C6765i f82871b;

        public a(AbstractC2922u abstractC2922u, C6765i c6765i) {
            this.f82870a = abstractC2922u;
            this.f82871b = c6765i;
            abstractC2922u.a(c6765i);
        }
    }

    public C6766j(Runnable runnable) {
        this.f82867a = runnable;
    }

    public final void a(InterfaceC6767k interfaceC6767k) {
        this.f82868b.remove(interfaceC6767k);
        a aVar = (a) this.f82869c.remove(interfaceC6767k);
        if (aVar != null) {
            aVar.f82870a.d(aVar.f82871b);
            aVar.f82871b = null;
        }
        this.f82867a.run();
    }
}
