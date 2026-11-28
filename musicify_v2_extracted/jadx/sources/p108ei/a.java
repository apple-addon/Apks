package p108ei;

import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001e\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lei/a;", "Lei/e$a;", "Lei/e$b;", "key", "<init>", "(Lei/e$b;)V", "Lei/e$b;", "getKey", "()Lei/e$b;", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a implements e.a {
    private final e.b<?> key;

    public a(e.b<?> key) {
        l.g(key, "key");
        this.key = key;
    }

    @Override // p108ei.e
    public <R> R fold(R r10, p<? super R, ? super e.a, ? extends R> operation) {
        l.g(operation, "operation");
        return operation.invoke(r10, this);
    }

    @Override // p108ei.e
    public <E extends e.a> E get(e.b<E> bVar) {
        return (E) e.a.C0675a.a(this, bVar);
    }

    @Override // ei.e.a
    public e.b<?> getKey() {
        return this.key;
    }

    @Override // p108ei.e
    public e minusKey(e.b<?> bVar) {
        return e.a.C0675a.b(this, bVar);
    }

    @Override // p108ei.e
    public e plus(e eVar) {
        return e.a.C0675a.c(this, eVar);
    }
}
