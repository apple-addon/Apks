package Kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v<K, V> extends E0.u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h<K, V> f11306e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(h<K, V> parentIterator) {
        super(1);
        kotlin.jvm.internal.l.g(parentIterator, "parentIterator");
        this.f11306e = parentIterator;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f3046d;
        this.f3046d = i10 + 2;
        Object[] objArr = this.f3044b;
        return new c(this.f11306e, objArr[i10], objArr[i10 + 1]);
    }
}
