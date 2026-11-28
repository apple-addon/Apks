package p245Lc;

import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;
import p170I.AbstractC2074Q0;
import p315P0.C4569o;

/* JADX INFO: renamed from: Lc.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3498g {

    /* JADX INFO: renamed from: a */
    public final C3496e<a, Object> f11801a = new C3496e<>();

    /* JADX INFO: renamed from: b */
    public final b f11802b = new b(1);

    /* JADX INFO: renamed from: c */
    public final HashMap f11803c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final HashMap f11804d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final int f11805e;

    /* JADX INFO: renamed from: f */
    public int f11806f;

    /* JADX INFO: renamed from: Lc.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC3500i {

        /* JADX INFO: renamed from: a */
        public final b f11807a;

        /* JADX INFO: renamed from: b */
        public int f11808b;

        /* JADX INFO: renamed from: c */
        public Class<?> f11809c;

        public a(b bVar) {
            this.f11807a = bVar;
        }

        @Override // p245Lc.InterfaceC3500i
        /* JADX INFO: renamed from: a */
        public final void mo5430a() {
            this.f11807a.m3423A(this);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f11808b == aVar.f11808b && this.f11809c == aVar.f11809c) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i10 = this.f11808b * 31;
            Class<?> cls = this.f11809c;
            return i10 + (cls != null ? cls.hashCode() : 0);
        }

        public final String toString() {
            return "Key{size=" + this.f11808b + "array=" + this.f11809c + '}';
        }
    }

    /* JADX INFO: renamed from: Lc.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC2074Q0 {
        /* JADX INFO: renamed from: C */
        public final InterfaceC3500i m5431C() {
            return new a(this);
        }
    }

    public C3498g(int i10) {
        this.f11805e = i10;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m5422a() {
        m5424c(0);
    }

    /* JADX INFO: renamed from: b */
    public final void m5423b(int i10, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapM5428g = m5428g(cls);
        Integer num = navigableMapM5428g.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapM5428g.remove(Integer.valueOf(i10));
                return;
            } else {
                navigableMapM5428g.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    /* JADX INFO: renamed from: c */
    public final void m5424c(int i10) {
        while (this.f11806f > i10) {
            Object objM5421c = this.f11801a.m5421c();
            C4569o.m6866g(objM5421c);
            InterfaceC3492a interfaceC3492aM5426e = m5426e(objM5421c.getClass());
            this.f11806f -= interfaceC3492aM5426e.mo5412a() * interfaceC3492aM5426e.mo5413b(objM5421c);
            m5423b(interfaceC3492aM5426e.mo5413b(objM5421c), objM5421c.getClass());
            if (Log.isLoggable(interfaceC3492aM5426e.getTag(), 2)) {
                interfaceC3492aM5426e.mo5413b(objM5421c);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final synchronized <T> T m5425d(int i10, Class<T> cls) {
        a aVar;
        int i11;
        try {
            Integer numCeilingKey = m5428g(cls).ceilingKey(Integer.valueOf(i10));
            if (numCeilingKey == null || ((i11 = this.f11806f) != 0 && this.f11805e / i11 < 2 && numCeilingKey.intValue() > i10 * 8)) {
                b bVar = this.f11802b;
                InterfaceC3500i interfaceC3500iM5431C = (InterfaceC3500i) ((ArrayDeque) bVar.f6733a).poll();
                if (interfaceC3500iM5431C == null) {
                    interfaceC3500iM5431C = bVar.m5431C();
                }
                aVar = (a) interfaceC3500iM5431C;
                aVar.f11808b = i10;
                aVar.f11809c = cls;
            } else {
                b bVar2 = this.f11802b;
                int iIntValue = numCeilingKey.intValue();
                InterfaceC3500i interfaceC3500iM5431C2 = (InterfaceC3500i) ((ArrayDeque) bVar2.f6733a).poll();
                if (interfaceC3500iM5431C2 == null) {
                    interfaceC3500iM5431C2 = bVar2.m5431C();
                }
                aVar = (a) interfaceC3500iM5431C2;
                aVar.f11808b = iIntValue;
                aVar.f11809c = cls;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (T) m5427f(aVar, cls);
    }

    /* JADX INFO: renamed from: e */
    public final <T> InterfaceC3492a<T> m5426e(Class<T> cls) {
        InterfaceC3492a<T> c3495d;
        HashMap map = this.f11804d;
        InterfaceC3492a<T> interfaceC3492a = (InterfaceC3492a) map.get(cls);
        if (interfaceC3492a != null) {
            return interfaceC3492a;
        }
        if (cls.equals(int[].class)) {
            c3495d = new C3497f();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            c3495d = new C3495d();
        }
        map.put(cls, c3495d);
        return c3495d;
    }

    /* JADX INFO: renamed from: f */
    public final <T> T m5427f(a aVar, Class<T> cls) {
        InterfaceC3492a<T> interfaceC3492aM5426e = m5426e(cls);
        T t9 = (T) this.f11801a.m5419a(aVar);
        if (t9 != null) {
            this.f11806f -= interfaceC3492aM5426e.mo5412a() * interfaceC3492aM5426e.mo5413b(t9);
            m5423b(interfaceC3492aM5426e.mo5413b(t9), cls);
        }
        if (t9 != null) {
            return t9;
        }
        Log.isLoggable(interfaceC3492aM5426e.getTag(), 2);
        return interfaceC3492aM5426e.newArray(aVar.f11808b);
    }

    /* JADX INFO: renamed from: g */
    public final NavigableMap<Integer, Integer> m5428g(Class<?> cls) {
        HashMap map = this.f11803c;
        NavigableMap<Integer, Integer> navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    /* JADX INFO: renamed from: h */
    public final synchronized <T> void m5429h(T t9) {
        Class<?> cls = t9.getClass();
        InterfaceC3492a<T> interfaceC3492aM5426e = m5426e(cls);
        int iMo5413b = interfaceC3492aM5426e.mo5413b(t9);
        int iMo5412a = interfaceC3492aM5426e.mo5412a() * iMo5413b;
        if (iMo5412a <= this.f11805e / 2) {
            b bVar = this.f11802b;
            InterfaceC3500i interfaceC3500iM5431C = (InterfaceC3500i) ((ArrayDeque) bVar.f6733a).poll();
            if (interfaceC3500iM5431C == null) {
                interfaceC3500iM5431C = bVar.m5431C();
            }
            a aVar = (a) interfaceC3500iM5431C;
            aVar.f11808b = iMo5413b;
            aVar.f11809c = cls;
            this.f11801a.m5420b(aVar, t9);
            NavigableMap<Integer, Integer> navigableMapM5428g = m5428g(cls);
            Integer num = navigableMapM5428g.get(Integer.valueOf(aVar.f11808b));
            Integer numValueOf = Integer.valueOf(aVar.f11808b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapM5428g.put(numValueOf, Integer.valueOf(iIntValue));
            this.f11806f += iMo5412a;
            m5424c(this.f11805e);
        }
    }
}
