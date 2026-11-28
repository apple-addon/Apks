package E0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z<K, V> extends u {
    @Override // java.util.Iterator
    public final V next() {
        int i10 = this.f3046d;
        this.f3046d = i10 + 2;
        return (V) this.f3044b[i10 + 1];
    }
}
