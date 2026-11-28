package p434Uf;

import java.util.Collection;
import java.util.Map;
import p987z3.C25713N;

/* JADX INFO: renamed from: Uf.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6762B<K, V> extends AbstractC6767G<K, V> {

    /* JADX INFO: renamed from: Uf.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<K, V> extends AbstractC6767G.a<K, V> {
        @Override // p434Uf.AbstractC6767G.a
        @Deprecated
        /* JADX INFO: renamed from: b */
        public final AbstractC6767G mo9096b() {
            throw new UnsupportedOperationException("Not supported for bimaps");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p434Uf.AbstractC6767G.a
        /* JADX INFO: renamed from: d */
        public final AbstractC6767G.a mo9098d(Object obj, Object obj2) {
            super.mo9098d(obj, obj2);
            return this;
        }

        @Override // p434Uf.AbstractC6767G.a
        /* JADX INFO: renamed from: e */
        public final AbstractC6767G.a mo9099e(Iterable iterable) {
            super.mo9099e(iterable);
            return this;
        }

        @Override // p434Uf.AbstractC6767G.a
        /* JADX INFO: renamed from: f */
        public final AbstractC6767G.a mo9100f(Map map) {
            super.mo9100f(map);
            return this;
        }

        @Override // p434Uf.AbstractC6767G.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C6807k0 mo9097c() {
            if (this.f22972b == 0) {
                return C6807k0.f23106j;
            }
            return new C6807k0(this.f22972b, this.f22971a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: h */
        public final void m9102h(C25713N c25713n, String str) {
            super.mo9098d(c25713n, str);
        }
    }

    /* JADX INFO: renamed from: Uf.B$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<K, V> extends AbstractC6767G.b<K, V> {
        private static final long serialVersionUID = 0;

        @Override // p434Uf.AbstractC6767G.b
        /* JADX INFO: renamed from: a */
        public final AbstractC6767G.a mo9103a(int i10) {
            return new a(i10);
        }
    }

    @Override // p434Uf.AbstractC6767G
    /* JADX INFO: renamed from: f */
    public final AbstractC6763C mo9093f() {
        throw new AssertionError("should never be called");
    }

    @Override // p434Uf.AbstractC6767G
    /* JADX INFO: renamed from: i */
    public final AbstractC6763C values() {
        return mo9095j().keySet();
    }

    /* JADX INFO: renamed from: j */
    public abstract C6807k0 mo9095j();

    @Override // p434Uf.AbstractC6767G, java.util.Map
    public final Collection values() {
        return mo9095j().keySet();
    }

    @Override // p434Uf.AbstractC6767G
    public Object writeReplace() {
        return new b(this);
    }
}
