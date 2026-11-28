package p108F;

import java.util.Map;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: F.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1229x<K, V> implements Map.Entry<K, V>, InterfaceC21665a {

    /* JADX INFO: renamed from: a */
    public final K f3695a;

    /* JADX INFO: renamed from: b */
    public final V f3696b;

    public C1229x(K k10, V v9) {
        this.f3695a = k10;
        this.f3696b = v9;
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f3695a;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.f3696b;
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v9) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
