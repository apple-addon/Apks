package androidx.paging;

import android.os.Build;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b0<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T4.A<p308oi.a<Unit>> f32690a = new T4.A<>(c.f32702a, null);

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<Key> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f32691a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f32692b;

        /* JADX INFO: renamed from: androidx.paging.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0387a<Key> extends a<Key> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Key f32693c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0387a(int i10, Object key, boolean z10) {
                super(i10, z10);
                kotlin.jvm.internal.l.g(key, "key");
                this.f32693c = key;
            }

            @Override // androidx.paging.b0.a
            public final Key a() {
                return this.f32693c;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b<Key> extends a<Key> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Key f32694c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(int i10, Object key, boolean z10) {
                super(i10, z10);
                kotlin.jvm.internal.l.g(key, "key");
                this.f32694c = key;
            }

            @Override // androidx.paging.b0.a
            public final Key a() {
                return this.f32694c;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c<Key> extends a<Key> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Key f32695c;

            /* JADX WARN: Multi-variable type inference failed */
            public c(int i10, Object obj, boolean z10) {
                super(i10, z10);
                this.f32695c = obj;
            }

            @Override // androidx.paging.b0.a
            public final Key a() {
                return this.f32695c;
            }
        }

        public a(int i10, boolean z10) {
            this.f32691a = i10;
            this.f32692b = z10;
        }

        public abstract Key a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<Key, Value> {

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<Key, Value> extends b<Key, Value> {
            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                ((a) obj).getClass();
                return true;
            }

            public final int hashCode() {
                throw null;
            }

            public final String toString() {
                return Gj.s.m("LoadResult.Error(\n                    |   throwable: null\n                    |) ");
            }
        }

        /* JADX INFO: renamed from: androidx.paging.b0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0388b<Key, Value> extends b<Key, Value> implements Iterable<Value>, p328pi.a {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public static final C0388b f32696f = new C0388b(p042bi.x.f36258a, null, null, 0, 0);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final List<Value> f32697a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final Key f32698b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Key f32699c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final int f32700d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final int f32701e;

            public C0388b() {
                throw null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C0388b(List<? extends Value> data, Key key, Key key2, int i10, int i11) {
                kotlin.jvm.internal.l.g(data, "data");
                this.f32697a = data;
                this.f32698b = key;
                this.f32699c = key2;
                this.f32700d = i10;
                this.f32701e = i11;
                if (i10 != Integer.MIN_VALUE && i10 < 0) {
                    throw new IllegalArgumentException("itemsBefore cannot be negative");
                }
                if (i11 != Integer.MIN_VALUE && i11 < 0) {
                    throw new IllegalArgumentException("itemsAfter cannot be negative");
                }
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0388b)) {
                    return false;
                }
                C0388b c0388b = (C0388b) obj;
                return kotlin.jvm.internal.l.c(this.f32697a, c0388b.f32697a) && kotlin.jvm.internal.l.c(this.f32698b, c0388b.f32698b) && kotlin.jvm.internal.l.c(this.f32699c, c0388b.f32699c) && this.f32700d == c0388b.f32700d && this.f32701e == c0388b.f32701e;
            }

            public final int hashCode() {
                int iHashCode = this.f32697a.hashCode() * 31;
                Key key = this.f32698b;
                int iHashCode2 = (iHashCode + (key == null ? 0 : key.hashCode())) * 31;
                Key key2 = this.f32699c;
                return Integer.hashCode(this.f32701e) + I.W.a(this.f32700d, (iHashCode2 + (key2 != null ? key2.hashCode() : 0)) * 31, 31);
            }

            @Override // java.lang.Iterable
            public final Iterator<Value> iterator() {
                return this.f32697a.listIterator();
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("LoadResult.Page(\n                    |   data size: ");
                List<Value> list = this.f32697a;
                sb2.append(list.size());
                sb2.append("\n                    |   first Item: ");
                sb2.append(p042bi.v.d0(list));
                sb2.append("\n                    |   last Item: ");
                sb2.append(p042bi.v.m0(list));
                sb2.append("\n                    |   nextKey: ");
                sb2.append(this.f32699c);
                sb2.append("\n                    |   prevKey: ");
                sb2.append(this.f32698b);
                sb2.append("\n                    |   itemsBefore: ");
                sb2.append(this.f32700d);
                sb2.append("\n                    |   itemsAfter: ");
                sb2.append(this.f32701e);
                sb2.append("\n                    |) ");
                return Gj.s.m(sb2.toString());
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<p308oi.a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f32702a = new c(1);

        @Override // p308oi.l
        public final Unit invoke(p308oi.a<? extends Unit> aVar) {
            p308oi.a<? extends Unit> it = aVar;
            kotlin.jvm.internal.l.g(it, "it");
            it.invoke();
            return Unit.f62964a;
        }
    }

    public abstract Key b(d0<Key, Value> d0Var);

    public final void c() {
        if (this.f32690a.a()) {
            if (Build.ID != null && Log.isLoggable("Paging", 3)) {
                String message = "Invalidated PagingSource " + this;
                kotlin.jvm.internal.l.g(message, "message");
            }
        }
    }

    public abstract Object d(a aVar, p150gi.c cVar);
}
