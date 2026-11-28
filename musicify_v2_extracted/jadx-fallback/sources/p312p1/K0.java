package p312p1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K0 implements O0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.C7012z0 f67814a;

    public K0() {
            r2 = this;
            r2.<init>()
            z0.z0 r0 = new z0.z0
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r1)
            r2.f67814a = r0
            return
    }

    @Override // p108ei.e
    public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
            r0 = this;
            java.lang.Object r0 = r2.invoke(r1, r0)
            return r0
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r1) {
            r0 = this;
            ei.e$a r0 = ei.e.a.C0675a.a(r0, r1)
            return r0
    }

    @Override // O0.k
    public final float m() {
            r0 = this;
            z0.z0 r0 = r0.f67814a
            float r0 = r0.a()
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.b(r0, r1)
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            return r0
    }
}
