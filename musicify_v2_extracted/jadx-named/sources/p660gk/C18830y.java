package p660gk;

import bi.C10083v;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.jvm.internal.C19981l;
import p343Q7.C4743b;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p819pi.InterfaceC21665a;

/* JADX INFO: renamed from: gk.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10096h(with = C18802A.class)
public final class C18830y extends AbstractC18817l implements Map<String, AbstractC18817l>, InterfaceC21665a {
    public static final a Companion = new a();

    /* JADX INFO: renamed from: a */
    public final Map<String, AbstractC18817l> f60503a;

    /* JADX INFO: renamed from: gk.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public final InterfaceC10091c<C18830y> serializer() {
            return C18802A.f60452a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C18830y(Map<String, ? extends AbstractC18817l> content) {
        C19981l.m26525g(content, "content");
        this.f60503a = content;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC18817l compute(String str, BiFunction<? super String, ? super AbstractC18817l, ? extends AbstractC18817l> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC18817l computeIfAbsent(String str, Function<? super String, ? extends AbstractC18817l> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC18817l computeIfPresent(String str, BiFunction<? super String, ? super AbstractC18817l, ? extends AbstractC18817l> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        String key = (String) obj;
        C19981l.m26525g(key, "key");
        return this.f60503a.containsKey(key);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof AbstractC18817l)) {
            return false;
        }
        AbstractC18817l value = (AbstractC18817l) obj;
        C19981l.m26525g(value, "value");
        return this.f60503a.containsValue(value);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC18817l m25078d(String key) {
        C19981l.m26525g(key, "key");
        return this.f60503a.get(key);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, AbstractC18817l>> entrySet() {
        return this.f60503a.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return C19981l.m26521c(this.f60503a, obj);
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC18817l get(Object obj) {
        if (obj instanceof String) {
            return m25078d((String) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f60503a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f60503a.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.f60503a.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC18817l merge(String str, AbstractC18817l abstractC18817l, BiFunction<? super AbstractC18817l, ? super AbstractC18817l, ? extends AbstractC18817l> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC18817l put(String str, AbstractC18817l abstractC18817l) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends AbstractC18817l> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC18817l putIfAbsent(String str, AbstractC18817l abstractC18817l) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final AbstractC18817l remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC18817l replace(String str, AbstractC18817l abstractC18817l) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super AbstractC18817l, ? extends AbstractC18817l> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f60503a.size();
    }

    public final String toString() {
        return C10083v.m14454j0(this.f60503a.entrySet(), ",", "{", "}", new C4743b(7), 24);
    }

    @Override // java.util.Map
    public final Collection<AbstractC18817l> values() {
        return this.f60503a.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, AbstractC18817l abstractC18817l, AbstractC18817l abstractC18817l2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
