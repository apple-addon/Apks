package F6;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class n<T> extends D6.a<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ExecutorService f3939e = Executors.newFixedThreadPool(13);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final G6.g f3940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ah.b f3941d;

    public n(int i10, String str, G6.g gVar) {
        super(i10, str);
        this.f3940c = gVar;
        this.f3941d = null;
    }

    @Override // p522zh.m
    public final void k(p522zh.o<? super T> oVar) {
        G6.g gVar = this.f3940c;
        if (gVar.l()) {
            t(oVar);
            return;
        }
        p();
        Ah.b bVar = this.f3941d;
        if (bVar == null || bVar.e()) {
            return;
        }
        oVar.onError(new A6.b("ERROR Not Ready to Read state: " + gVar.state()));
    }

    @Override // D6.a
    public final boolean o() {
        return this.f3940c.l();
    }

    @Override // D6.a
    public final Ah.b q() {
        return this.f3941d;
    }

    @Override // D6.a
    public final void s(Ah.b bVar) {
        this.f3941d = bVar;
    }

    public abstract void t(p522zh.o<? super T> oVar);
}
