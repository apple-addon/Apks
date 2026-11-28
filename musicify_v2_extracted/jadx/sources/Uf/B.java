package Uf;

import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class B<K, V> extends G<K, V> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<K, V> extends G.a<K, V> {
        @Override // Uf.G.a
        @Deprecated
        public final G b() {
            throw new UnsupportedOperationException("Not supported for bimaps");
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // Uf.G.a
        public final G.a d(Object obj, Object obj2) {
            super.d(obj, obj2);
            return this;
        }

        @Override // Uf.G.a
        public final G.a e(Iterable iterable) {
            super.e(iterable);
            return this;
        }

        @Override // Uf.G.a
        public final G.a f(Map map) {
            super.f(map);
            return this;
        }

        @Override // Uf.G.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final k0 c() {
            if (this.f22680b == 0) {
                return k0.f22814j;
            }
            return new k0(this.f22680b, this.f22679a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void h(p509z3.N n10, String str) {
            super.d(n10, str);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K, V> extends G.b<K, V> {
        private static final long serialVersionUID = 0;

        @Override // Uf.G.b
        public final G.a a(int i10) {
            return new a(i10);
        }
    }

    @Override // Uf.G
    public final C f() {
        throw new AssertionError("should never be called");
    }

    @Override // Uf.G
    /* JADX INFO: renamed from: i */
    public final C values() {
        return j().keySet();
    }

    public abstract k0 j();

    @Override // Uf.G, java.util.Map
    public final Collection values() {
        return j().keySet();
    }

    @Override // Uf.G
    public Object writeReplace() {
        return new b(this);
    }
}
