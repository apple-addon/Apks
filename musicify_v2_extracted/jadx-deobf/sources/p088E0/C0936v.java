package p088E0;

/* JADX INFO: renamed from: E0.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0936v<K, V> extends AbstractC0935u {
    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f3049d;
        this.f3049d = i10 + 2;
        Object[] objArr = this.f3047b;
        return new C0916b(objArr[i10], objArr[i10 + 1]);
    }
}
