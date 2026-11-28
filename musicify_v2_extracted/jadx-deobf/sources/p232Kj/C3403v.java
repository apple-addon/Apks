package p232Kj;

import kotlin.jvm.internal.C19981l;
import p088E0.AbstractC0935u;

/* JADX INFO: renamed from: Kj.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3403v<K, V> extends AbstractC0935u {

    /* JADX INFO: renamed from: e */
    public final C3389h<K, V> f11432e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3403v(C3389h<K, V> parentIterator) {
        super(1);
        C19981l.m26525g(parentIterator, "parentIterator");
        this.f11432e = parentIterator;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f3049d;
        this.f3049d = i10 + 2;
        Object[] objArr = this.f3047b;
        return new C3384c(this.f11432e, objArr[i10], objArr[i10 + 1]);
    }
}
