package p232Kj;

import p088E0.AbstractC0935u;

/* JADX INFO: renamed from: Kj.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3401t<K, V> extends AbstractC0935u {
    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f3049d;
        this.f3049d = i10 + 2;
        Object[] objArr = this.f3047b;
        return new C3383b(objArr[i10], objArr[i10 + 1]);
    }
}
