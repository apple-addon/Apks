package p088E0;

/* JADX INFO: renamed from: E0.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0939y<K, V> extends AbstractC0935u {

    /* JADX INFO: renamed from: e */
    public final C0923i<K, V> f3051e;

    public C0939y(C0923i<K, V> c0923i) {
        super(0);
        this.f3051e = c0923i;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f3049d;
        this.f3049d = i10 + 2;
        Object[] objArr = this.f3047b;
        return new C0917c(this.f3051e, objArr[i10], objArr[i10 + 1]);
    }
}
