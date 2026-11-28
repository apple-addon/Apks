package N0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements N0.f, A0.e, ei.e.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final N0.h.a f12650b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.C6994q f12651a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ei.e.b<N0.h> {
        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "CompositionErrorContext"
                return r0
        }
    }

    static {
            N0.h$a r0 = new N0.h$a
            r0.<init>()
            N0.h.f12650b = r0
            return
    }

    public h(p506z0.C6994q r1) {
            r0 = this;
            r0.<init>()
            r0.f12651a = r1
            return
    }

    @Override // A0.e
    public final java.util.List<N0.d> d(java.lang.Integer r1) {
            r0 = this;
            z0.q r0 = r0.f12651a
            java.util.List r0 = r0.l0()
            return r0
    }

    @Override // N0.f
    public final boolean e(java.lang.Object r3, java.lang.Throwable r4) {
            r2 = this;
            N0.g r0 = new N0.g
            r1 = 0
            r0.<init>(r2, r1, r3)
            boolean r2 = G.b.o(r4, r0)
            return r2
    }

    @Override // p108ei.e
    public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
            r0 = this;
            java.lang.Object r0 = r2.invoke(r1, r0)
            return r0
    }

    @Override // p108ei.e
    public final /* bridge */ <E extends ei.e.a> E get(ei.e.b<E> r1) {
            r0 = this;
            ei.e$a r0 = ei.e.a.C0675a.a(r0, r1)
            return r0
    }

    @Override // ei.e.a
    public final ei.e.b<?> getKey() {
            r0 = this;
            N0.h$a r0 = N0.h.f12650b
            return r0
    }

    @Override // p108ei.e
    public final /* bridge */ p108ei.e minusKey(ei.e.b<?> r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.b(r0, r1)
            return r0
    }

    @Override // p108ei.e
    public final /* bridge */ p108ei.e plus(p108ei.e r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            return r0
    }
}
