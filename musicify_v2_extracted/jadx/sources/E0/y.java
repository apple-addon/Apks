package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y<K, V> extends u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i<K, V> f3048e;

    public y(i<K, V> iVar) {
        super(0);
        this.f3048e = iVar;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f3046d;
        this.f3046d = i10 + 2;
        Object[] objArr = this.f3044b;
        return new c(this.f3048e, objArr[i10], objArr[i10 + 1]);
    }
}
