package Aj;

/* JADX INFO: renamed from: Aj.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0943a<K, V> implements java.lang.Iterable<V>, p328pi.a {

    /* JADX INFO: renamed from: Aj.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0005a<K, V, T extends V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f506a;

        public AbstractC0005a(int r1) {
                r0 = this;
                r0.<init>()
                r0.f506a = r1
                return
        }
    }

    public abstract Aj.AbstractC0945c<V> d();

    public final boolean isEmpty() {
            r0 = this;
            Aj.e r0 = (Aj.e) r0
            Aj.c<T> r0 = r0.f511a
            int r0 = r0.d()
            if (r0 != 0) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<V> iterator() {
            r0 = this;
            Aj.c r0 = r0.d()
            java.util.Iterator r0 = r0.iterator()
            return r0
    }
}
