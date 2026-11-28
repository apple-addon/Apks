package p108ei;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lei/a;", "Lei/e$a;", "Lei/e$b;", "key", "<init>", "(Lei/e$b;)V", "Lei/e$b;", "getKey", "()Lei/e$b;", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a implements ei.e.a {
    private final ei.e.b<?> key;

    public a(ei.e.b<?> r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.key = r2
            return
    }

    @Override // p108ei.e
    public <R> R fold(R r2, p308oi.p<? super R, ? super ei.e.a, ? extends R> r3) {
            r1 = this;
            java.lang.String r0 = "operation"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Object r1 = r3.invoke(r2, r1)
            return r1
    }

    @Override // p108ei.e
    public <E extends ei.e.a> E get(ei.e.b<E> r1) {
            r0 = this;
            ei.e$a r0 = ei.e.a.C0675a.a(r0, r1)
            return r0
    }

    @Override // ei.e.a
    public ei.e.b<?> getKey() {
            r0 = this;
            ei.e$b<?> r0 = r0.key
            return r0
    }

    @Override // p108ei.e
    public p108ei.e minusKey(ei.e.b<?> r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.b(r0, r1)
            return r0
    }

    @Override // p108ei.e
    public p108ei.e plus(p108ei.e r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            return r0
    }
}
