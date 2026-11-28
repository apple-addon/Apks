package androidx.paging;

import android.os.Build;
import android.util.Log;
import bi.C10083v;
import bi.C10085x;
import gi.AbstractC18775c;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1728s;
import p170I.C2084W;
import p402T4.C6282A;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: androidx.paging.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9309b0<Key, Value> {

    /* JADX INFO: renamed from: a */
    public final C6282A<InterfaceC21222a<Unit>> f33187a = new C6282A<>(c.f33199a, null);

    /* JADX INFO: renamed from: androidx.paging.b0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<Key> {

        /* JADX INFO: renamed from: a */
        public final int f33188a;

        /* JADX INFO: renamed from: b */
        public final boolean f33189b;

        /* JADX INFO: renamed from: androidx.paging.b0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26105a<Key> extends a<Key> {

            /* JADX INFO: renamed from: c */
            public final Key f33190c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C26105a(int i10, Object key, boolean z10) {
                super(i10, z10);
                C19981l.m26525g(key, "key");
                this.f33190c = key;
            }

            @Override // androidx.paging.AbstractC9309b0.a
            /* JADX INFO: renamed from: a */
            public final Key mo13194a() {
                return this.f33190c;
            }
        }

        /* JADX INFO: renamed from: androidx.paging.b0$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b<Key> extends a<Key> {

            /* JADX INFO: renamed from: c */
            public final Key f33191c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(int i10, Object key, boolean z10) {
                super(i10, z10);
                C19981l.m26525g(key, "key");
                this.f33191c = key;
            }

            @Override // androidx.paging.AbstractC9309b0.a
            /* JADX INFO: renamed from: a */
            public final Key mo13194a() {
                return this.f33191c;
            }
        }

        /* JADX INFO: renamed from: androidx.paging.b0$a$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c<Key> extends a<Key> {

            /* JADX INFO: renamed from: c */
            public final Key f33192c;

            /* JADX WARN: Multi-variable type inference failed */
            public c(int i10, Object obj, boolean z10) {
                super(i10, z10);
                this.f33192c = obj;
            }

            @Override // androidx.paging.AbstractC9309b0.a
            /* JADX INFO: renamed from: a */
            public final Key mo13194a() {
                return this.f33192c;
            }
        }

        public a(int i10, boolean z10) {
            this.f33188a = i10;
            this.f33189b = z10;
        }

        /* JADX INFO: renamed from: a */
        public abstract Key mo13194a();
    }

    /* JADX INFO: renamed from: androidx.paging.b0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<Key, Value> {

        /* JADX INFO: renamed from: androidx.paging.b0$b$a */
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
                return C1728s.m2963m("LoadResult.Error(\n                    |   throwable: null\n                    |) ");
            }
        }

        /* JADX INFO: renamed from: androidx.paging.b0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26106b<Key, Value> extends b<Key, Value> implements Iterable<Value>, InterfaceC21665a {

            /* JADX INFO: renamed from: f */
            public static final C26106b f33193f = new C26106b(C10085x.f36819a, null, null, 0, 0);

            /* JADX INFO: renamed from: a */
            public final List<Value> f33194a;

            /* JADX INFO: renamed from: b */
            public final Key f33195b;

            /* JADX INFO: renamed from: c */
            public final Key f33196c;

            /* JADX INFO: renamed from: d */
            public final int f33197d;

            /* JADX INFO: renamed from: e */
            public final int f33198e;

            public C26106b() {
                throw null;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public C26106b(List<? extends Value> data, Key key, Key key2, int i10, int i11) {
                C19981l.m26525g(data, "data");
                this.f33194a = data;
                this.f33195b = key;
                this.f33196c = key2;
                this.f33197d = i10;
                this.f33198e = i11;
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
                if (!(obj instanceof C26106b)) {
                    return false;
                }
                C26106b c26106b = (C26106b) obj;
                return C19981l.m26521c(this.f33194a, c26106b.f33194a) && C19981l.m26521c(this.f33195b, c26106b.f33195b) && C19981l.m26521c(this.f33196c, c26106b.f33196c) && this.f33197d == c26106b.f33197d && this.f33198e == c26106b.f33198e;
            }

            public final int hashCode() {
                int iHashCode = this.f33194a.hashCode() * 31;
                Key key = this.f33195b;
                int iHashCode2 = (iHashCode + (key == null ? 0 : key.hashCode())) * 31;
                Key key2 = this.f33196c;
                return Integer.hashCode(this.f33198e) + C2084W.m3470a(this.f33197d, (iHashCode2 + (key2 != null ? key2.hashCode() : 0)) * 31, 31);
            }

            @Override // java.lang.Iterable
            public final Iterator<Value> iterator() {
                return this.f33194a.listIterator();
            }

            public final String toString() {
                StringBuilder sb2 = new StringBuilder("LoadResult.Page(\n                    |   data size: ");
                List<Value> list = this.f33194a;
                sb2.append(list.size());
                sb2.append("\n                    |   first Item: ");
                sb2.append(C10083v.m14448d0(list));
                sb2.append("\n                    |   last Item: ");
                sb2.append(C10083v.m14457m0(list));
                sb2.append("\n                    |   nextKey: ");
                sb2.append(this.f33196c);
                sb2.append("\n                    |   prevKey: ");
                sb2.append(this.f33195b);
                sb2.append("\n                    |   itemsBefore: ");
                sb2.append(this.f33197d);
                sb2.append("\n                    |   itemsAfter: ");
                sb2.append(this.f33198e);
                sb2.append("\n                    |) ");
                return C1728s.m2963m(sb2.toString());
            }
        }
    }

    /* JADX INFO: renamed from: androidx.paging.b0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21233l<InterfaceC21222a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: a */
        public static final c f33199a = new c(1);

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC21222a<? extends Unit> interfaceC21222a) {
            InterfaceC21222a<? extends Unit> it = interfaceC21222a;
            C19981l.m26525g(it, "it");
            it.invoke();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract Key mo1457b(C9313d0<Key, Value> c9313d0);

    /* JADX INFO: renamed from: c */
    public final void m13193c() {
        if (this.f33187a.m8620a()) {
            if (Build.ID != null && Log.isLoggable("Paging", 3)) {
                String message = "Invalidated PagingSource " + this;
                C19981l.m26525g(message, "message");
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo1458d(a aVar, AbstractC18775c abstractC18775c);
}
