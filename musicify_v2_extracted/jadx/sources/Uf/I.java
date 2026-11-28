package Uf;

import com.apple.android.music.playback.util.PlayerConstants;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class I<K, V> extends AbstractC2487m<K, V> implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient m0 f22690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient int f22691f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<K, V> extends C<Map.Entry<K, V>> {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final I<K, V> f22692b;

        public a(I<K, V> i10) {
            this.f22692b = i10;
        }

        @Override // Uf.C, java.util.AbstractCollection, java.util.Collection
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.f22692b.c(entry.getKey(), entry.getValue());
        }

        @Override // Uf.C, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        /* JADX INFO: renamed from: r */
        public final z0<Map.Entry<K, V>> iterator() {
            I<K, V> i10 = this.f22692b;
            i10.getClass();
            return new H(i10);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public final int size() {
            return this.f22692b.f22691f;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final r0.a<I> f22693a = r0.a(I.class, "map");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final r0.a<I> f22694b = r0.a(I.class, PlayerConstants.KEY_PLAYBACK_ASSET_SIZE);
    }

    public I(m0 m0Var, int i10) {
        this.f22690e = m0Var;
        this.f22691f = i10;
    }

    @Override // Uf.AbstractC2484j, Uf.Z
    public Collection a() {
        return (C) super.a();
    }

    @Override // Uf.AbstractC2484j, Uf.Z
    public final Map b() {
        return this.f22690e;
    }

    @Override // Uf.Z
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // Uf.AbstractC2484j
    public final boolean d(Object obj) {
        return obj != null && super.d(obj);
    }

    @Override // Uf.AbstractC2484j
    public final Map<K, Collection<V>> e() {
        throw new AssertionError("should never be called");
    }

    @Override // Uf.AbstractC2484j
    public final Collection f() {
        return new a(this);
    }

    @Override // Uf.AbstractC2484j
    public final Set<K> g() {
        throw new AssertionError("unreachable");
    }

    @Override // Uf.AbstractC2484j
    public final Iterator h() {
        return new H(this);
    }

    @Override // Uf.Z
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public abstract C<V> get(K k10);

    @Override // Uf.AbstractC2484j, Uf.Z
    public final Set keySet() {
        return this.f22690e.keySet();
    }

    @Override // Uf.AbstractC2484j, Uf.Z
    @Deprecated
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // Uf.Z
    public final int size() {
        return this.f22691f;
    }
}
