package Kj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t<K, V> extends E0.u {
    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f3046d;
        this.f3046d = i10 + 2;
        Object[] objArr = this.f3044b;
        return new b(objArr[i10], objArr[i10 + 1]);
    }
}
