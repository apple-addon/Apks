package p408tj;

import Bi.q;
import Gj.A;
import J3.B;
import N5.b0;
import Rc.C1882b;
import Vi.C2627y;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c implements p408tj.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f76298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f76299e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p408tj.k f76300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.a f76301b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76302c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends c {
        @Override // p408tj.c
        public final m g(Object obj, String str) {
            return new m(null, true);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b<K, V> extends C0831c<K, V> implements p408tj.a<K, V> {
        public static /* synthetic */ void a(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 3 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "computation";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i10 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 3) {
                throw new IllegalStateException(str2);
            }
        }
    }

    /* JADX INFO: renamed from: tj.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0831c<K, V> extends j<e<K, V>, V> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f76303a = new a();

        /* JADX INFO: compiled from: MusicApp */
        public static class a implements d {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p087dj.c f76304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p308oi.a<? extends V> f76305b;

        public e(p087dj.c cVar, p308oi.a aVar) {
            this.f76304a = cVar;
            this.f76305b = aVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && e.class == obj.getClass() && this.f76304a.equals(((e) obj).f76304a);
        }

        public final int hashCode() {
            return this.f76304a.hashCode();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g<T> extends f<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile C1882b f76309d;

        @Override // tj.c.f
        public final void b(T t9) {
            this.f76309d = new C1882b(t9);
            try {
                p408tj.e eVar = (p408tj.e) this;
                if (t9 == null) {
                    p408tj.e.a(2);
                    throw null;
                }
                eVar.f76315e.invoke(t9);
                this.f76309d = null;
            } catch (Throwable th2) {
                this.f76309d = null;
                throw th2;
            }
        }

        @Override // tj.c.f, p308oi.a
        public T invoke() {
            C1882b c1882b = this.f76309d;
            if (c1882b == null || ((Thread) c1882b.f17102b) != Thread.currentThread()) {
                return (T) super.invoke();
            }
            if (((Thread) c1882b.f17102b) == Thread.currentThread()) {
                return (T) c1882b.f17101a;
            }
            throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class h<T> extends f<T> implements p408tj.i<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(c cVar, p308oi.a<? extends T> aVar) {
            super(cVar, aVar);
            if (cVar != null) {
            } else {
                a(0);
                throw null;
            }
        }

        public static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // tj.c.f, p308oi.a
        public final T invoke() {
            T t9 = (T) super.invoke();
            if (t9 != null) {
                return t9;
            }
            a(2);
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class i<T> extends g<T> implements p408tj.i<T> {
        public static /* synthetic */ void a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // tj.c.g, tj.c.f, p308oi.a
        public final T invoke() {
            T t9 = (T) super.invoke();
            if (t9 != null) {
                return t9;
            }
            a(2);
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class j<K, V> implements p408tj.h<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f76310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ConcurrentHashMap f76311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p308oi.l<? super K, ? extends V> f76312c;

        public j(c cVar, ConcurrentHashMap concurrentHashMap, p308oi.l lVar) {
            if (cVar == null) {
                a(0);
                throw null;
            }
            this.f76310a = cVar;
            this.f76311b = concurrentHashMap;
            this.f76312c = lVar;
        }

        public static /* synthetic */ void a(int i10) {
            String str = (i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 3 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 == 3 || i10 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public final AssertionError b(K k10, Object obj) {
            AssertionError assertionError = new AssertionError("Inconsistent key detected. " + l.COMPUTING + " is expected, was: " + obj + ", most probably race condition detected on input " + k10 + " under " + this.f76310a);
            c.h(assertionError);
            return assertionError;
        }

        public final AssertionError c(K k10, Object obj) {
            AssertionError assertionError = new AssertionError("Race condition detected on input " + k10 + ". Old value is " + obj + " under " + this.f76310a);
            c.h(assertionError);
            return assertionError;
        }

        public final AssertionError d(K k10, Throwable th2) {
            AssertionError assertionError = new AssertionError("Unable to remove " + k10 + " under " + this.f76310a, th2);
            c.h(assertionError);
            return assertionError;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.l
        public V invoke(K k10) throws Throwable {
            ConcurrentHashMap concurrentHashMap = this.f76311b;
            V v9 = (V) concurrentHashMap.get(k10);
            Object obj = Dj.f.f2990a;
            RuntimeException runtimeException = (V) null;
            if (v9 != null && v9 != l.COMPUTING) {
                Dj.f.a(v9);
                if (v9 == obj) {
                    return null;
                }
                return v9;
            }
            c cVar = this.f76310a;
            p408tj.k kVar = cVar.f76300a;
            p408tj.k kVar2 = cVar.f76300a;
            kVar.lock();
            try {
                Object obj2 = concurrentHashMap.get(k10);
                l lVar = l.COMPUTING;
                if (obj2 == lVar) {
                    obj2 = l.RECURSION_WAS_DETECTED;
                    m mVarG = cVar.g(k10, "");
                    if (mVarG == null) {
                        a(3);
                        throw null;
                    }
                    if (!mVarG.f76314b) {
                        V v10 = (V) mVarG.f76313a;
                        kVar2.unlock();
                        return v10;
                    }
                }
                if (obj2 == l.RECURSION_WAS_DETECTED) {
                    m mVarG2 = cVar.g(k10, "");
                    if (mVarG2 == null) {
                        a(3);
                        throw null;
                    }
                    if (!mVarG2.f76314b) {
                        V v11 = (V) mVarG2.f76313a;
                        kVar2.unlock();
                        return v11;
                    }
                }
                if (obj2 != null) {
                    Dj.f.a(obj2);
                    Object obj3 = runtimeException;
                    if (obj2 != obj) {
                        obj3 = (V) obj2;
                    }
                    kVar2.unlock();
                    return (V) obj3;
                }
                try {
                    concurrentHashMap.put(k10, lVar);
                    V vInvoke = this.f76312c.invoke(k10);
                    if (vInvoke != null) {
                        obj = vInvoke;
                    }
                    Object objPut = concurrentHashMap.put(k10, obj);
                    if (objPut == lVar) {
                        kVar2.unlock();
                        return vInvoke;
                    }
                    runtimeException = (V) c(k10, objPut);
                    throw runtimeException;
                } catch (Throwable th2) {
                    if (b0.h(th2)) {
                        try {
                            Object objRemove = concurrentHashMap.remove(k10);
                            if (objRemove != l.COMPUTING) {
                                throw b(k10, objRemove);
                            }
                            throw th2;
                        } catch (Throwable th3) {
                            throw d(k10, th3);
                        }
                    }
                    d.a aVar = cVar.f76301b;
                    if (th2 != runtimeException) {
                        Object objPut2 = concurrentHashMap.put(k10, new Dj.f.b(th2));
                        if (objPut2 != l.COMPUTING) {
                            throw c(k10, objPut2);
                        }
                        aVar.getClass();
                        throw th2;
                    }
                    try {
                        concurrentHashMap.remove(k10);
                        aVar.getClass();
                        throw th2;
                    } catch (Throwable th4) {
                        throw d(k10, th4);
                    }
                }
                kVar2.unlock();
                throw th;
            } catch (Throwable th5) {
                kVar2.unlock();
                throw th5;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class k<K, V> extends j<K, V> implements p408tj.g<K, V> {
        @Override // tj.c.j, p308oi.l
        public final V invoke(K k10) {
            V v9 = (V) super.invoke(k10);
            if (v9 != null) {
                return v9;
            }
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull", "invoke"));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l {
        private static final /* synthetic */ l[] $VALUES;
        public static final l COMPUTING;
        public static final l NOT_COMPUTED;
        public static final l RECURSION_WAS_DETECTED;

        static {
            l lVar = new l("NOT_COMPUTED", 0);
            NOT_COMPUTED = lVar;
            l lVar2 = new l("COMPUTING", 1);
            COMPUTING = lVar2;
            l lVar3 = new l("RECURSION_WAS_DETECTED", 2);
            RECURSION_WAS_DETECTED = lVar3;
            $VALUES = new l[]{lVar, lVar2, lVar3};
        }

        public l() {
            throw null;
        }

        public static l valueOf(String str) {
            return (l) Enum.valueOf(l.class, str);
        }

        public static l[] values() {
            return (l[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class m<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f76313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f76314b;

        public m(T t9, boolean z10) {
            this.f76313a = t9;
            this.f76314b = z10;
        }

        public final String toString() {
            return this.f76314b ? "FALL_THROUGH" : String.valueOf(this.f76313a);
        }
    }

    static {
        String strSubstring;
        String canonicalName = c.class.getCanonicalName();
        kotlin.jvm.internal.l.g(canonicalName, "<this>");
        int iS = A.S(canonicalName, ".", 0, 6);
        if (iS == -1) {
            strSubstring = "";
        } else {
            strSubstring = canonicalName.substring(0, iS);
            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        }
        f76298d = strSubstring;
        f76299e = new a("NO_LOCKS", p408tj.b.f76297a);
    }

    public c() {
        throw null;
    }

    public c(String str) {
        this(str, new Id.j(0));
    }

    public static void h(AssertionError assertionError) {
        StackTraceElement[] stackTrace = assertionError.getStackTrace();
        int length = stackTrace.length;
        int i10 = 0;
        while (i10 < length) {
            if (!stackTrace[i10].getClassName().startsWith(f76298d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i10, length);
                assertionError.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
            }
            i10++;
        }
        i10 = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i10, length);
        assertionError.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
    }

    @Override // p408tj.l
    public final p408tj.e a(q qVar, C2627y c2627y) {
        return new p408tj.e(this, qVar, c2627y);
    }

    @Override // p408tj.l
    public final f b(p308oi.a aVar) {
        return new f(this, aVar);
    }

    @Override // p408tj.l
    public final h c(p308oi.a aVar) {
        return new h(this, aVar);
    }

    public final b d() {
        return new b(this, new ConcurrentHashMap(3, 1.0f, 2), new p408tj.f());
    }

    public final k e(p308oi.l lVar) {
        return new k(this, new ConcurrentHashMap(3, 1.0f, 2), lVar);
    }

    public final j f(p308oi.l lVar) {
        return new j(this, new ConcurrentHashMap(3, 1.0f, 2), lVar);
    }

    public m g(Object obj, String str) {
        StringBuilder sb2 = new StringBuilder("Recursion detected ");
        sb2.append(str);
        sb2.append(obj == null ? "" : G4.A.b(obj, "on input: "));
        sb2.append(" under ");
        sb2.append(this);
        AssertionError assertionError = new AssertionError(sb2.toString());
        h(assertionError);
        throw assertionError;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(" (");
        return B.a(sb2, this.f76302c, ")");
    }

    public c(String str, p408tj.k kVar) {
        d.a aVar = d.f76303a;
        this.f76300a = kVar;
        this.f76301b = aVar;
        this.f76302c = str;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f<T> implements p408tj.j<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f76306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p308oi.a<? extends T> f76307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile Object f76308c;

        public f(c cVar, p308oi.a<? extends T> aVar) {
            if (cVar == null) {
                a(0);
                throw null;
            }
            this.f76308c = l.NOT_COMPUTED;
            this.f76306a = cVar;
            this.f76307b = aVar;
        }

        public static /* synthetic */ void a(int i10) {
            String str = (i10 == 2 || i10 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 2 || i10 == 3) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 == 2 || i10 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i10 != 2 && i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 2 && i10 != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        public m<T> c(boolean z10) {
            m<T> mVarG = this.f76306a.g(null, "in a lazy value");
            if (mVarG != null) {
                return mVarG;
            }
            a(2);
            throw null;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0038 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x003c A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0045 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0048 A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        @Override // p308oi.a
        public T invoke() throws Throwable {
            m<T> mVarC;
            T t9 = (T) this.f76308c;
            if (!(t9 instanceof l)) {
                Dj.f.a(t9);
                return t9;
            }
            this.f76306a.f76300a.lock();
            try {
                T tInvoke = (T) this.f76308c;
                if (tInvoke instanceof l) {
                    l lVar = l.COMPUTING;
                    if (tInvoke == lVar) {
                        this.f76308c = l.RECURSION_WAS_DETECTED;
                        m<T> mVarC2 = c(true);
                        if (!mVarC2.f76314b) {
                            tInvoke = mVarC2.f76313a;
                        } else if (tInvoke == l.RECURSION_WAS_DETECTED) {
                            mVarC = c(false);
                            if (mVarC.f76314b) {
                                this.f76308c = lVar;
                                try {
                                    tInvoke = this.f76307b.invoke();
                                    b(tInvoke);
                                    this.f76308c = tInvoke;
                                } catch (Throwable th2) {
                                    if (b0.h(th2)) {
                                        this.f76308c = l.NOT_COMPUTED;
                                        throw th2;
                                    }
                                    if (this.f76308c == l.COMPUTING) {
                                        this.f76308c = new Dj.f.b(th2);
                                    }
                                    this.f76306a.f76301b.getClass();
                                    throw th2;
                                }
                            } else {
                                tInvoke = mVarC.f76313a;
                            }
                        } else {
                            this.f76308c = lVar;
                            tInvoke = this.f76307b.invoke();
                            b(tInvoke);
                            this.f76308c = tInvoke;
                        }
                    } else if (tInvoke == l.RECURSION_WAS_DETECTED) {
                        mVarC = c(false);
                        if (mVarC.f76314b) {
                            tInvoke = mVarC.f76313a;
                        } else {
                            this.f76308c = lVar;
                            tInvoke = this.f76307b.invoke();
                            b(tInvoke);
                            this.f76308c = tInvoke;
                        }
                    } else {
                        this.f76308c = lVar;
                        tInvoke = this.f76307b.invoke();
                        b(tInvoke);
                        this.f76308c = tInvoke;
                    }
                } else {
                    Dj.f.a(tInvoke);
                }
                this.f76306a.f76300a.unlock();
                return tInvoke;
            } catch (Throwable th3) {
                this.f76306a.f76300a.unlock();
                throw th3;
            }
        }

        public void b(T t9) {
        }
    }
}
