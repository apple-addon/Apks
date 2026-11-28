package p296O2;

import bi.C10055G;
import bi.C10075n;
import bi.C10077p;
import bi.C10083v;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p118F9.C1365k;
import p135G5.C1557m;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: O2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4306a extends AbstractC4310e {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f14597a;

    /* JADX INFO: renamed from: b */
    public final C1557m f14598b;

    /* JADX INFO: renamed from: O2.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<Map.Entry<AbstractC4310e.a<?>, Object>, CharSequence> {

        /* JADX INFO: renamed from: a */
        public static final a f14599a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final CharSequence invoke(Map.Entry<AbstractC4310e.a<?>, Object> entry) {
            Map.Entry<AbstractC4310e.a<?>, Object> entry2 = entry;
            C19981l.m26525g(entry2, "entry");
            Object value = entry2.getValue();
            return C1365k.m2299c(new StringBuilder("  "), entry2.getKey().f14605a, " = ", value instanceof byte[] ? C10075n.m14367a0((byte[]) value, ", ", null, 56) : String.valueOf(entry2.getValue()));
        }
    }

    public C4306a() {
        this(false, 3);
    }

    @Override // p296O2.AbstractC4310e
    /* JADX INFO: renamed from: a */
    public final Map<AbstractC4310e.a<?>, Object> mo6532a() {
        Pair pair;
        Set<Map.Entry> setEntrySet = this.f14597a.entrySet();
        int iM14317n = C10055G.m14317n(C10077p.m14397A(setEntrySet, 10));
        if (iM14317n < 16) {
            iM14317n = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                C19981l.m26524f(bArrCopyOf, "copyOf(this, size)");
                pair = new Pair(key, bArrCopyOf);
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Map<AbstractC4310e.a<?>, Object> mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        C19981l.m26524f(mapUnmodifiableMap, "unmodifiableMap(map)");
        return mapUnmodifiableMap;
    }

    @Override // p296O2.AbstractC4310e
    /* JADX INFO: renamed from: b */
    public final <T> boolean mo6533b(AbstractC4310e.a<T> key) {
        C19981l.m26525g(key, "key");
        return this.f14597a.containsKey(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p296O2.AbstractC4310e
    /* JADX INFO: renamed from: c */
    public final <T> T mo6534c(AbstractC4310e.a<T> key) {
        C19981l.m26525g(key, "key");
        T t9 = (T) this.f14597a.get(key);
        if (!(t9 instanceof byte[])) {
            return t9;
        }
        byte[] bArr = (byte[]) t9;
        T t10 = (T) Arrays.copyOf(bArr, bArr.length);
        C19981l.m26524f(t10, "copyOf(this, size)");
        return t10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    public final boolean equals(Object obj) {
        boolean zM26521c;
        if (obj instanceof C4306a) {
            C4306a c4306a = (C4306a) obj;
            LinkedHashMap linkedHashMap = c4306a.f14597a;
            LinkedHashMap linkedHashMap2 = this.f14597a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    LinkedHashMap linkedHashMap3 = c4306a.f14597a;
                    if (!linkedHashMap3.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap3.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    zM26521c = C19981l.m26521c(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    zM26521c = true;
                                } else {
                                    zM26521c = false;
                                }
                            } else {
                                zM26521c = false;
                            }
                            if (!zM26521c) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m6535f() {
        if (((AtomicBoolean) this.f14598b.f5089a).get()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m6536g(AbstractC4310e.a key) {
        C19981l.m26525g(key, "key");
        m6535f();
        this.f14597a.remove(key);
    }

    /* JADX INFO: renamed from: h */
    public final <T> void m6537h(AbstractC4310e.a<T> key, T t9) {
        C19981l.m26525g(key, "key");
        m6538i(key, t9);
    }

    public final int hashCode() {
        Iterator it = this.f14597a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m6538i(AbstractC4310e.a<?> key, Object obj) {
        C19981l.m26525g(key, "key");
        m6535f();
        if (obj == null) {
            m6536g(key);
            return;
        }
        boolean z10 = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.f14597a;
        if (z10) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(C10083v.m14433R0((Set) obj));
            C19981l.m26524f(setUnmodifiableSet, "unmodifiableSet(set.toSet())");
            linkedHashMap.put(key, setUnmodifiableSet);
        } else {
            if (!(obj instanceof byte[])) {
                linkedHashMap.put(key, obj);
                return;
            }
            byte[] bArr = (byte[]) obj;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            C19981l.m26524f(bArrCopyOf, "copyOf(this, size)");
            linkedHashMap.put(key, bArrCopyOf);
        }
    }

    public final String toString() {
        return C10083v.m14454j0(this.f14597a.entrySet(), ",\n", "{\n", "\n}", a.f14599a, 24);
    }

    public /* synthetic */ C4306a(boolean z10, int i10) {
        this(new LinkedHashMap(), (i10 & 2) != 0 ? true : z10);
    }

    public C4306a(LinkedHashMap linkedHashMap, boolean z10) {
        this.f14597a = linkedHashMap;
        C1557m c1557m = new C1557m();
        c1557m.f5089a = new AtomicBoolean(z10);
        this.f14598b = c1557m;
    }
}
