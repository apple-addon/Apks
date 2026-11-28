package Aj;

import java.util.Iterator;

/* JADX INFO: renamed from: Aj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0943a<K, V> implements Iterable<V>, p328pi.a {

    /* JADX INFO: renamed from: Aj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0005a<K, V, T extends V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f506a;

        public AbstractC0005a(int i10) {
            this.f506a = i10;
        }
    }

    public abstract AbstractC0945c<V> d();

    public final boolean isEmpty() {
        return ((e) this).f511a.d() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator<V> iterator() {
        return d().iterator();
    }
}
