package O2;

import F9.k;
import G5.m;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.jvm.internal.n;
import p042bi.G;
import p042bi.p;
import p042bi.v;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f14414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f14415b;

    /* JADX INFO: renamed from: O2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0146a extends n implements l<Map.Entry<e.a<?>, Object>, CharSequence> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0146a f14416a = new C0146a(1);

        @Override // p308oi.l
        public final CharSequence invoke(Map.Entry<e.a<?>, Object> entry) {
            Map.Entry<e.a<?>, Object> entry2 = entry;
            kotlin.jvm.internal.l.g(entry2, "entry");
            Object value = entry2.getValue();
            return k.c(new StringBuilder("  "), entry2.getKey().f14422a, " = ", value instanceof byte[] ? p042bi.n.a0((byte[]) value, ", ", null, 56) : String.valueOf(entry2.getValue()));
        }
    }

    public a() {
        this(false, 3);
    }

    @Override // O2.e
    public final Map<e.a<?>, Object> a() {
        Pair pair;
        Set<Map.Entry> setEntrySet = this.f14414a.entrySet();
        int iN = G.n(p.A(setEntrySet, 10));
        if (iN < 16) {
            iN = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iN);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                kotlin.jvm.internal.l.f(bArrCopyOf, "copyOf(this, size)");
                pair = new Pair(key, bArrCopyOf);
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Map<e.a<?>, Object> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        kotlin.jvm.internal.l.f(mapUnmodifiableMap, "unmodifiableMap(map)");
        return mapUnmodifiableMap;
    }

    @Override // O2.e
    public final <T> boolean b(e.a<T> key) {
        kotlin.jvm.internal.l.g(key, "key");
        return this.f14414a.containsKey(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // O2.e
    public final <T> T c(e.a<T> key) {
        kotlin.jvm.internal.l.g(key, "key");
        T t9 = (T) this.f14414a.get(key);
        if (!(t9 instanceof byte[])) {
            return t9;
        }
        byte[] bArr = (byte[]) t9;
        T t10 = (T) Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.l.f(t10, "copyOf(this, size)");
        return t10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    public final boolean equals(Object obj) {
        boolean zC;
        if (obj instanceof a) {
            a aVar = (a) obj;
            LinkedHashMap linkedHashMap = aVar.f14414a;
            LinkedHashMap linkedHashMap2 = this.f14414a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    LinkedHashMap linkedHashMap3 = aVar.f14414a;
                    if (!linkedHashMap3.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap3.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    zC = kotlin.jvm.internal.l.c(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    zC = true;
                                } else {
                                    zC = false;
                                }
                            } else {
                                zC = false;
                            }
                            if (!zC) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final void f() {
        if (((AtomicBoolean) this.f14415b.f5051a).get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void g(e.a key) {
        kotlin.jvm.internal.l.g(key, "key");
        f();
        this.f14414a.remove(key);
    }

    public final <T> void h(e.a<T> key, T t9) {
        kotlin.jvm.internal.l.g(key, "key");
        i(key, t9);
    }

    public final int hashCode() {
        Iterator it = this.f14414a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final void i(e.a<?> key, Object obj) {
        kotlin.jvm.internal.l.g(key, "key");
        f();
        if (obj == null) {
            g(key);
            return;
        }
        boolean z10 = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.f14414a;
        if (z10) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(v.R0((Set) obj));
            kotlin.jvm.internal.l.f(setUnmodifiableSet, "unmodifiableSet(set.toSet())");
            linkedHashMap.put(key, setUnmodifiableSet);
        } else {
            if (!(obj instanceof byte[])) {
                linkedHashMap.put(key, obj);
                return;
            }
            byte[] bArr = (byte[]) obj;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            kotlin.jvm.internal.l.f(bArrCopyOf, "copyOf(this, size)");
            linkedHashMap.put(key, bArrCopyOf);
        }
    }

    public final String toString() {
        return v.j0(this.f14414a.entrySet(), ",\n", "{\n", "\n}", C0146a.f14416a, 24);
    }

    public /* synthetic */ a(boolean z10, int i10) {
        this(new LinkedHashMap(), (i10 & 2) != 0 ? true : z10);
    }

    public a(LinkedHashMap linkedHashMap, boolean z10) {
        this.f14414a = linkedHashMap;
        m mVar = new m();
        mVar.f5051a = new AtomicBoolean(z10);
        this.f14415b = mVar;
    }
}
