package Lc;

import I.Q0;
import P0.o;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e<a, Object> f11666a = new e<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f11667b = new b(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f11668c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f11669d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f11670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11671f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f11672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Class<?> f11674c;

        public a(b bVar) {
            this.f11672a = bVar;
        }

        @Override // Lc.i
        public final void a() {
            this.f11672a.A(this);
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f11673b == aVar.f11673b && this.f11674c == aVar.f11674c) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i10 = this.f11673b * 31;
            Class<?> cls = this.f11674c;
            return i10 + (cls != null ? cls.hashCode() : 0);
        }

        public final String toString() {
            return "Key{size=" + this.f11673b + "array=" + this.f11674c + '}';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends Q0 {
        public final i C() {
            return new a(this);
        }
    }

    public g(int i10) {
        this.f11670e = i10;
    }

    public final synchronized void a() {
        c(0);
    }

    public final void b(int i10, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapG = g(cls);
        Integer num = navigableMapG.get(Integer.valueOf(i10));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapG.remove(Integer.valueOf(i10));
                return;
            } else {
                navigableMapG.put(Integer.valueOf(i10), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i10 + ", this: " + this);
    }

    public final void c(int i10) {
        while (this.f11671f > i10) {
            Object objC = this.f11666a.c();
            o.g(objC);
            Lc.a aVarE = e(objC.getClass());
            this.f11671f -= aVarE.a() * aVarE.b(objC);
            b(aVarE.b(objC), objC.getClass());
            if (Log.isLoggable(aVarE.getTag(), 2)) {
                aVarE.b(objC);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized <T> T d(int i10, Class<T> cls) {
        a aVar;
        int i11;
        try {
            Integer numCeilingKey = g(cls).ceilingKey(Integer.valueOf(i10));
            if (numCeilingKey == null || ((i11 = this.f11671f) != 0 && this.f11670e / i11 < 2 && numCeilingKey.intValue() > i10 * 8)) {
                b bVar = this.f11667b;
                i iVarC = (i) ((ArrayDeque) bVar.f6668a).poll();
                if (iVarC == null) {
                    iVarC = bVar.C();
                }
                aVar = (a) iVarC;
                aVar.f11673b = i10;
                aVar.f11674c = cls;
            } else {
                b bVar2 = this.f11667b;
                int iIntValue = numCeilingKey.intValue();
                i iVarC2 = (i) ((ArrayDeque) bVar2.f6668a).poll();
                if (iVarC2 == null) {
                    iVarC2 = bVar2.C();
                }
                aVar = (a) iVarC2;
                aVar.f11673b = iIntValue;
                aVar.f11674c = cls;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return (T) f(aVar, cls);
    }

    public final <T> Lc.a<T> e(Class<T> cls) {
        Lc.a<T> dVar;
        HashMap map = this.f11669d;
        Lc.a<T> aVar = (Lc.a) map.get(cls);
        if (aVar != null) {
            return aVar;
        }
        if (cls.equals(int[].class)) {
            dVar = new f();
        } else {
            if (!cls.equals(byte[].class)) {
                throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
            }
            dVar = new d();
        }
        map.put(cls, dVar);
        return dVar;
    }

    public final <T> T f(a aVar, Class<T> cls) {
        Lc.a<T> aVarE = e(cls);
        T t9 = (T) this.f11666a.a(aVar);
        if (t9 != null) {
            this.f11671f -= aVarE.a() * aVarE.b(t9);
            b(aVarE.b(t9), cls);
        }
        if (t9 != null) {
            return t9;
        }
        Log.isLoggable(aVarE.getTag(), 2);
        return aVarE.newArray(aVar.f11673b);
    }

    public final NavigableMap<Integer, Integer> g(Class<?> cls) {
        HashMap map = this.f11668c;
        NavigableMap<Integer, Integer> navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    public final synchronized <T> void h(T t9) {
        Class<?> cls = t9.getClass();
        Lc.a<T> aVarE = e(cls);
        int iB = aVarE.b(t9);
        int iA = aVarE.a() * iB;
        if (iA <= this.f11670e / 2) {
            b bVar = this.f11667b;
            i iVarC = (i) ((ArrayDeque) bVar.f6668a).poll();
            if (iVarC == null) {
                iVarC = bVar.C();
            }
            a aVar = (a) iVarC;
            aVar.f11673b = iB;
            aVar.f11674c = cls;
            this.f11666a.b(aVar, t9);
            NavigableMap<Integer, Integer> navigableMapG = g(cls);
            Integer num = navigableMapG.get(Integer.valueOf(aVar.f11673b));
            Integer numValueOf = Integer.valueOf(aVar.f11673b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapG.put(numValueOf, Integer.valueOf(iIntValue));
            this.f11671f += iA;
            c(this.f11670e);
        }
    }
}
