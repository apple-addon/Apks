package androidx.paging;

import gi.AbstractC18775c;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p402T4.C6282A;
import p402T4.EnumC6285D;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: androidx.paging.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9320h<Key, Value> {

    /* JADX INFO: renamed from: a */
    public final d f33244a;

    /* JADX INFO: renamed from: b */
    public final C6282A<c> f33245b;

    /* JADX INFO: renamed from: androidx.paging.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Value> {

        /* JADX INFO: renamed from: a */
        public final List<Value> f33246a;

        /* JADX INFO: renamed from: b */
        public final Integer f33247b;

        /* JADX INFO: renamed from: c */
        public final Integer f33248c;

        /* JADX INFO: renamed from: d */
        public final int f33249d;

        /* JADX INFO: renamed from: e */
        public final int f33250e;

        public a(List data, Integer num, Integer num2, int i10, int i11) {
            C19981l.m26525g(data, "data");
            this.f33246a = data;
            this.f33247b = num;
            this.f33248c = num2;
            this.f33249d = i10;
            this.f33250e = i11;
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
            return C19981l.m26521c(this.f33246a, aVar.f33246a) && C19981l.m26521c(this.f33247b, aVar.f33247b) && C19981l.m26521c(this.f33248c, aVar.f33248c) && this.f33249d == aVar.f33249d && this.f33250e == aVar.f33250e;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<Key, Value> {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC9320h<Key, Value> mo10791a();
    }

    /* JADX INFO: renamed from: androidx.paging.h$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo13207a();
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

        /* JADX INFO: renamed from: a */
        public final EnumC6285D f33251a;

        /* JADX INFO: renamed from: b */
        public final K f33252b;

        /* JADX INFO: renamed from: c */
        public final int f33253c;

        /* JADX INFO: renamed from: d */
        public final boolean f33254d;

        /* JADX INFO: renamed from: e */
        public final int f33255e;

        public e(EnumC6285D type, K k10, int i10, boolean z10, int i11) {
            C19981l.m26525g(type, "type");
            this.f33251a = type;
            this.f33252b = k10;
            this.f33253c = i10;
            this.f33254d = z10;
            this.f33255e = i11;
            if (type != EnumC6285D.REFRESH && k10 == null) {
                throw new IllegalArgumentException("Key must be non-null for prepend/append");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.paging.h$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21233l<c, Unit> {

        /* JADX INFO: renamed from: a */
        public static final f f33256a = new f(1);

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(c cVar) {
            c it = cVar;
            C19981l.m26525g(it, "it");
            it.mo13207a();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: androidx.paging.h$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AbstractC19983n implements InterfaceC21222a<Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC9320h<Key, Value> f33257a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AbstractC9320h<Key, Value> abstractC9320h) {
            super(0);
            this.f33257a = abstractC9320h;
        }

        @Override // p803oi.InterfaceC21222a
        public final Boolean invoke() {
            return Boolean.valueOf(this.f33257a.mo13205d());
        }
    }

    public AbstractC9320h(d type) {
        C19981l.m26525g(type, "type");
        this.f33244a = type;
        this.f33245b = new C6282A<>(f.f33256a, new g(this));
    }

    /* JADX INFO: renamed from: a */
    public void mo13203a(C9342u.a aVar) {
        this.f33245b.m8621b(aVar);
    }

    /* JADX INFO: renamed from: b */
    public abstract Key mo13147b(Value value);

    /* JADX INFO: renamed from: c */
    public void mo13204c() {
        this.f33245b.m8620a();
    }

    /* JADX INFO: renamed from: d */
    public boolean mo13205d() {
        return this.f33245b.f21104e;
    }

    /* JADX INFO: renamed from: e */
    public abstract Object mo13148e(e eVar, AbstractC18775c abstractC18775c);

    /* JADX INFO: renamed from: f */
    public void mo13206f(C9343v c9343v) {
        this.f33245b.m8622c(c9343v);
    }
}
