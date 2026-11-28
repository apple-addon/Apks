package androidx.paging;

import ai.InterfaceC8527d;
import bi.C10085x;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p402T4.EnumC6285D;

/* JADX INFO: renamed from: androidx.paging.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC8527d
public abstract class AbstractC9295O<Key, Value> extends AbstractC9320h<Key, Value> {

    /* JADX INFO: renamed from: androidx.paging.O$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<Key, Value> {
        /* JADX INFO: renamed from: a */
        public abstract void mo13152a(List list);
    }

    /* JADX INFO: renamed from: androidx.paging.O$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<Key, Value> {
        /* JADX INFO: renamed from: a */
        public abstract void mo13153a(List list);
    }

    /* JADX INFO: renamed from: androidx.paging.O$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c<Key> {
    }

    /* JADX INFO: renamed from: androidx.paging.O$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d<Key> {

        /* JADX INFO: renamed from: a */
        public final Key f33091a;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Object key) {
            C19981l.m26525g(key, "key");
            this.f33091a = key;
        }
    }

    @Override // androidx.paging.AbstractC9320h
    /* JADX INFO: renamed from: b */
    public final Key mo13147b(Value value) {
        throw new IllegalStateException("Cannot get key by item in pageKeyedDataSource");
    }

    @Override // androidx.paging.AbstractC9320h
    /* JADX INFO: renamed from: e */
    public final Object mo13148e(AbstractC9320h.e eVar, AbstractC18775c abstractC18775c) throws Throwable {
        EnumC6285D enumC6285D = eVar.f33251a;
        if (enumC6285D == EnumC6285D.REFRESH) {
            c<Key> cVar = new c<>();
            C4111l c4111l = new C4111l(1, C12957W.m16698c(abstractC18775c));
            c4111l.m6245s();
            mo13151i(cVar, new C9297Q(c4111l));
            Object objM6244r = c4111l.m6244r();
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            return objM6244r;
        }
        K k10 = eVar.f33252b;
        if (k10 == 0) {
            return new AbstractC9320h.a(C10085x.f36819a, null, null, 0, 0);
        }
        if (enumC6285D == EnumC6285D.PREPEND) {
            d<Key> dVar = new d<>(k10);
            C4111l c4111l2 = new C4111l(1, C12957W.m16698c(abstractC18775c));
            c4111l2.m6245s();
            mo13150h(dVar, new C9296P(c4111l2, false));
            Object objM6244r2 = c4111l2.m6244r();
            EnumC18475a enumC18475a2 = EnumC18475a.COROUTINE_SUSPENDED;
            return objM6244r2;
        }
        if (enumC6285D != EnumC6285D.APPEND) {
            throw new IllegalArgumentException("Unsupported type " + eVar.f33251a);
        }
        d<Key> dVar2 = new d<>(k10);
        C4111l c4111l3 = new C4111l(1, C12957W.m16698c(abstractC18775c));
        c4111l3.m6245s();
        mo13149g(dVar2, new C9296P(c4111l3, true));
        Object objM6244r3 = c4111l3.m6244r();
        EnumC18475a enumC18475a3 = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r3;
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo13149g(d<Key> dVar, a<Key, Value> aVar);

    /* JADX INFO: renamed from: h */
    public abstract void mo13150h(d<Key> dVar, a<Key, Value> aVar);

    /* JADX INFO: renamed from: i */
    public abstract void mo13151i(c<Key> cVar, b<Key, Value> bVar);
}
