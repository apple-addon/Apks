package androidx.paging;

import Nj.C1709l;
import java.util.List;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2824d
public abstract class O<Key, Value> extends AbstractC2935h<Key, Value> {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<Key, Value> {
        public abstract void a(List list);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<Key, Value> {
        public abstract void a(List list);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c<Key> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d<Key> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Key f32595a;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Object key) {
            kotlin.jvm.internal.l.g(key, "key");
            this.f32595a = key;
        }
    }

    @Override // androidx.paging.AbstractC2935h
    public final Key b(Value value) {
        throw new IllegalStateException("Cannot get key by item in pageKeyedDataSource");
    }

    @Override // androidx.paging.AbstractC2935h
    public final Object e(AbstractC2935h.e eVar, p150gi.c cVar) throws Throwable {
        T4.D d10 = eVar.f32753a;
        if (d10 == T4.D.REFRESH) {
            c<Key> cVar2 = new c<>();
            C1709l c1709l = new C1709l(1, com.apple.android.music.library3.W.c(cVar));
            c1709l.s();
            i(cVar2, new Q(c1709l));
            Object objR = c1709l.r();
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            return objR;
        }
        K k10 = eVar.f32754b;
        if (k10 == 0) {
            return new AbstractC2935h.a(p042bi.x.f36258a, null, null, 0, 0);
        }
        if (d10 == T4.D.PREPEND) {
            d<Key> dVar = new d<>(k10);
            C1709l c1709l2 = new C1709l(1, com.apple.android.music.library3.W.c(cVar));
            c1709l2.s();
            h(dVar, new P(c1709l2, false));
            Object objR2 = c1709l2.r();
            p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
            return objR2;
        }
        if (d10 != T4.D.APPEND) {
            throw new IllegalArgumentException("Unsupported type " + eVar.f32753a);
        }
        d<Key> dVar2 = new d<>(k10);
        C1709l c1709l3 = new C1709l(1, com.apple.android.music.library3.W.c(cVar));
        c1709l3.s();
        g(dVar2, new P(c1709l3, true));
        Object objR3 = c1709l3.r();
        p129fi.a aVar3 = p129fi.a.COROUTINE_SUSPENDED;
        return objR3;
    }

    public abstract void g(d<Key> dVar, a<Key, Value> aVar);

    public abstract void h(d<Key> dVar, a<Key, Value> aVar);

    public abstract void i(c<Key> cVar, b<Key, Value> bVar);
}
