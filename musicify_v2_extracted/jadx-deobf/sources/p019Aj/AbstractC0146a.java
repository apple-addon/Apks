package p019Aj;

import java.util.Iterator;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: Aj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0146a<K, V> implements Iterable<V>, InterfaceC21665a {

    /* JADX INFO: renamed from: Aj.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<K, V, T extends V> {

        /* JADX INFO: renamed from: a */
        public final int f478a;

        public a(int i10) {
            this.f478a = i10;
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract AbstractC0148c<V> mo331d();

    public final boolean isEmpty() {
        return ((AbstractC0150e) this).f483a.mo332d() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator<V> iterator() {
        return mo331d().iterator();
    }
}
