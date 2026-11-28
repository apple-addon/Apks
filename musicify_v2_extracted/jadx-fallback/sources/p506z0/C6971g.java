package p506z0;

/* JADX INFO: renamed from: z0.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6971g implements ei.e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p506z0.C6971g.a f86027a = null;

    /* JADX INFO: renamed from: z0.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements ei.e.b<p506z0.C6971g> {
    }

    static {
            z0.g$a r0 = new z0.g$a
            r0.<init>()
            p506z0.C6971g.f86027a = r0
            return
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
            z0.g$a r0 = p506z0.C6971g.f86027a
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
