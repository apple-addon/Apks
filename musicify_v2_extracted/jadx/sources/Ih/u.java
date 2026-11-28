package Ih;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u<T, R> extends p522zh.c<R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f7817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Dh.g<? super T, ? extends zk.a<? extends R>> f7818c;

    public u(T t9, Dh.g<? super T, ? extends zk.a<? extends R>> gVar) {
        this.f7817b = t9;
        this.f7818c = gVar;
    }

    @Override // p522zh.c
    public final void h(p522zh.f fVar) {
        try {
            zk.a<? extends R> aVarMo3apply = this.f7818c.mo3apply(this.f7817b);
            Objects.requireNonNull(aVarMo3apply, "The mapper returned a null Publisher");
            zk.a<? extends R> aVar = aVarMo3apply;
            if (!(aVar instanceof Dh.i)) {
                aVar.a(fVar);
                return;
            }
            try {
                Object obj = ((Dh.i) aVar).get();
                if (obj != null) {
                    fVar.d(new Qh.e(fVar, obj));
                } else {
                    fVar.d(Qh.d.INSTANCE);
                    fVar.b();
                }
            } catch (Throwable th2) {
                Bh.b.j(th2);
                Qh.d.a(th2, fVar);
            }
        } catch (Throwable th3) {
            Bh.b.j(th3);
            Qh.d.a(th3, fVar);
        }
    }
}
