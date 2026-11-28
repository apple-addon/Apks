package I6;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class V<T> extends D6.a<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ExecutorService f7270e = Executors.newFixedThreadPool(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G6.g f7271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ah.b f7272d;

    public V(int i10, String str, G6.g gVar) {
        super(i10, str);
        this.f7271c = gVar;
        this.f7272d = null;
        System.currentTimeMillis();
        ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) f7270e;
        threadPoolExecutor.getActiveCount();
        threadPoolExecutor.getTaskCount();
        threadPoolExecutor.getCompletedTaskCount();
        threadPoolExecutor.getQueue().stream().filter(new U()).count();
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        if (t()) {
            u(oVar);
            return;
        }
        p();
        Ah.b bVar = this.f7272d;
        if (bVar == null || bVar.e()) {
            return;
        }
        oVar.onError(new A6.b("ERROR Not Ready to Write state: " + this.f7271c.state()));
    }

    @Override // D6.a
    public final boolean o() {
        System.currentTimeMillis();
        return this.f7271c.J();
    }

    @Override // D6.a
    public final Ah.b q() {
        return this.f7272d;
    }

    @Override // D6.a
    public final void s(Ah.b bVar) {
        this.f7272d = bVar;
    }

    public boolean t() {
        System.currentTimeMillis();
        return this.f7271c.J();
    }

    public abstract void u(p522zh.o<? super T> oVar);
}
