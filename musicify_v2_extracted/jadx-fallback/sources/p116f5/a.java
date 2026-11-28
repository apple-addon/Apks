package p116f5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ei.e.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p116f5.a.C0680a f57901b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p116f5.i f57902a;

    /* JADX INFO: renamed from: f5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0680a implements ei.e.b<p116f5.a> {
    }

    static {
            f5.a$a r0 = new f5.a$a
            r0.<init>()
            p116f5.a.f57901b = r0
            return
    }

    public a(p116f5.i r2) {
            r1 = this;
            java.lang.String r0 = "connectionWrapper"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f57902a = r2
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

    @Override // ei.e.a
    public final ei.e.b<p116f5.a> getKey() {
            r0 = this;
            f5.a$a r0 = p116f5.a.f57901b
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
