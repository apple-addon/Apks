package androidx.paging;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: androidx.paging.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2935h<Key, Value> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f32746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T4.A<c> f32747b;

    /* JADX INFO: renamed from: androidx.paging.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Value> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Value> f32748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Integer f32749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Integer f32750c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f32751d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f32752e;

        public a(List data, Integer num, Integer num2, int i10, int i11) {
            kotlin.jvm.internal.l.g(data, "data");
            this.f32748a = data;
            this.f32749b = num;
            this.f32750c = num2;
            this.f32751d = i10;
            this.f32752e = i11;
            if (i10 < 0 && i10 != Integer.MIN_VALUE) {
                throw new IllegalArgumentException("Position must be non-negative");
            }
            if (data.isEmpty() && (i10 > 0 || i11 > 0)) {
                throw new IllegalArgumentException("Initial result cannot be empty if items are present in data set.");
            }
            if (i11 < 0 && i11 != Integer.MIN_VALUE) {
                throw new IllegalArgumentException("List size + position too large, last item in list beyond totalCount.");
            }
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f32748a, aVar.f32748a) && kotlin.jvm.internal.l.c(this.f32749b, aVar.f32749b) && kotlin.jvm.internal.l.c(this.f32750c, aVar.f32750c) && this.f32751d == aVar.f32751d && this.f32752e == aVar.f32752e;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<Key, Value> {
        public abstract AbstractC2935h<Key, Value> a();
    }

    /* JADX INFO: renamed from: androidx.paging.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void a();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: androidx.paging.h$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ d[] $VALUES;
        public static final d ITEM_KEYED;
        public static final d PAGE_KEYED;
        public static final d POSITIONAL;

        static {
            d dVar = new d("POSITIONAL", 0);
            POSITIONAL = dVar;
            d dVar2 = new d("PAGE_KEYED", 1);
            PAGE_KEYED = dVar2;
            d dVar3 = new d("ITEM_KEYED", 2);
            ITEM_KEYED = dVar3;
            $VALUES = new d[]{dVar, dVar2, dVar3};
        }

        public d() {
            throw null;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: androidx.paging.h$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T4.D f32753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f32754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f32755c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f32756d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f32757e;

        public e(T4.D type, K k10, int i10, boolean z10, int i11) {
            kotlin.jvm.internal.l.g(type, "type");
            this.f32753a = type;
            this.f32754b = k10;
            this.f32755c = i10;
            this.f32756d = z10;
            this.f32757e = i11;
            if (type != T4.D.REFRESH && k10 == null) {
                throw new IllegalArgumentException("Key must be non-null for prepend/append");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.paging.h$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.l<c, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f32758a = new f(1);

        @Override // p308oi.l
        public final Unit invoke(c cVar) {
            c it = cVar;
            kotlin.jvm.internal.l.g(it, "it");
            it.a();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.h$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC2935h<Key, Value> f32759a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AbstractC2935h<Key, Value> abstractC2935h) {
            super(0);
            this.f32759a = abstractC2935h;
        }

        @Override // p308oi.a
        public final Boolean invoke() {
            return Boolean.valueOf(this.f32759a.d());
        }
    }

    public AbstractC2935h(d type) {
        kotlin.jvm.internal.l.g(type, "type");
        this.f32746a = type;
        this.f32747b = new T4.A<>(f.f32758a, new g(this));
    }

    public void a(C2947u.a aVar) {
        this.f32747b.b(aVar);
    }

    public abstract Key b(Value value);

    public void c() {
        this.f32747b.a();
    }

    public boolean d() {
        return this.f32747b.f20841e;
    }

    public abstract Object e(e eVar, p150gi.c cVar);

    public void f(C2948v c2948v) {
        this.f32747b.c(c2948v);
    }
}
