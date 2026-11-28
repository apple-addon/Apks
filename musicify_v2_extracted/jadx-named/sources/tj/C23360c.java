package tj;

import dj.C18164c;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0426q;
import p085Dj.C0909f;
import p134G4.C1505A;
import p149Gj.C1708A;
import p184Id.C2378j;
import p195J3.C2446B;
import p279N5.C3874b0;
import p369Rc.C5087b;
import p456Vi.C7274y;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: tj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C23360c implements InterfaceC23369l {

    /* JADX INFO: renamed from: d */
    public static final String f78044d;

    /* JADX INFO: renamed from: e */
    public static final a f78045e;

    /* JADX INFO: renamed from: a */
    public final InterfaceC23368k f78046a;

    /* JADX INFO: renamed from: b */
    public final d.a f78047b;

    /* JADX INFO: renamed from: c */
    public final String f78048c;

    /* JADX INFO: renamed from: tj.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends C23360c {
        @Override // tj.C23360c
        /* JADX INFO: renamed from: g */
        public final m mo29660g(Object obj, String str) {
            return new m(null, true);
        }
    }

    /* JADX INFO: renamed from: tj.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<K, V> extends c<K, V> implements InterfaceC23358a<K, V> {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m29661a(int i10) {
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

    /* JADX INFO: renamed from: tj.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c<K, V> extends j<e<K, V>, V> {
    }

    /* JADX INFO: renamed from: tj.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {

        /* JADX INFO: renamed from: a */
        public static final a f78049a = new a();

        /* JADX INFO: renamed from: tj.c$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a implements d {
        }
    }

    /* JADX INFO: renamed from: tj.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e<K, V> {

        /* JADX INFO: renamed from: a */
        public final C18164c f78050a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC21222a<? extends V> f78051b;

        public e(C18164c c18164c, InterfaceC21222a interfaceC21222a) {
            this.f78050a = c18164c;
            this.f78051b = interfaceC21222a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && e.class == obj.getClass() && this.f78050a.equals(((e) obj).f78050a);
        }

        public final int hashCode() {
            return this.f78050a.hashCode();
        }
    }

    /* JADX INFO: renamed from: tj.c$g */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class g<T> extends f<T> {

        /* JADX INFO: renamed from: d */
        public volatile C5087b f78055d;

        @Override // tj.C23360c.f
        /* JADX INFO: renamed from: b */
        public final void mo29663b(T t9) {
            this.f78055d = new C5087b(t9);
            try {
                C23362e c23362e = (C23362e) this;
                if (t9 == null) {
                    C23362e.m29671a(2);
                    throw null;
                }
                c23362e.f78061e.invoke(t9);
                this.f78055d = null;
            } catch (Throwable th2) {
                this.f78055d = null;
                throw th2;
            }
        }

        @Override // tj.C23360c.f, p803oi.InterfaceC21222a
        public T invoke() {
            C5087b c5087b = this.f78055d;
            if (c5087b == null || ((Thread) c5087b.f17320b) != Thread.currentThread()) {
                return (T) super.invoke();
            }
            if (((Thread) c5087b.f17320b) == Thread.currentThread()) {
                return (T) c5087b.f17319a;
            }
            throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
        }
    }

    /* JADX INFO: renamed from: tj.c$h */
    /* JADX INFO: compiled from: MusicApp */
    public static class h<T> extends f<T> implements InterfaceC23366i<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C23360c c23360c, InterfaceC21222a<? extends T> interfaceC21222a) {
            super(c23360c, interfaceC21222a);
            if (c23360c != null) {
            } else {
                m29665a(0);
                throw null;
            }
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m29665a(int i10) {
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

        @Override // tj.C23360c.f, p803oi.InterfaceC21222a
        public final T invoke() {
            T t9 = (T) super.invoke();
            if (t9 != null) {
                return t9;
            }
            m29665a(2);
            throw null;
        }
    }

    /* JADX INFO: renamed from: tj.c$i */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class i<T> extends g<T> implements InterfaceC23366i<T> {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m29666a(int i10) {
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

        @Override // tj.C23360c.g, tj.C23360c.f, p803oi.InterfaceC21222a
        public final T invoke() {
            T t9 = (T) super.invoke();
            if (t9 != null) {
                return t9;
            }
            m29666a(2);
            throw null;
        }
    }

    /* JADX INFO: renamed from: tj.c$j */
    /* JADX INFO: compiled from: MusicApp */
    public static class j<K, V> implements InterfaceC23365h<K, V> {

        /* JADX INFO: renamed from: a */
        public final C23360c f78056a;

        /* JADX INFO: renamed from: b */
        public final ConcurrentHashMap f78057b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC21233l<? super K, ? extends V> f78058c;

        public j(C23360c c23360c, ConcurrentHashMap concurrentHashMap, InterfaceC21233l interfaceC21233l) {
            if (c23360c == null) {
                m29667a(0);
                throw null;
            }
            this.f78056a = c23360c;
            this.f78057b = concurrentHashMap;
            this.f78058c = interfaceC21233l;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m29667a(int i10) {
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

        /* JADX INFO: renamed from: b */
        public final AssertionError m29668b(K k10, Object obj) {
            AssertionError assertionError = new AssertionError("Inconsistent key detected. " + l.COMPUTING + " is expected, was: " + obj + ", most probably race condition detected on input " + k10 + " under " + this.f78056a);
            C23360c.m29653h(assertionError);
            return assertionError;
        }

        /* JADX INFO: renamed from: c */
        public final AssertionError m29669c(K k10, Object obj) {
            AssertionError assertionError = new AssertionError("Race condition detected on input " + k10 + ". Old value is " + obj + " under " + this.f78056a);
            C23360c.m29653h(assertionError);
            return assertionError;
        }

        /* JADX INFO: renamed from: d */
        public final AssertionError m29670d(K k10, Throwable th2) {
            AssertionError assertionError = new AssertionError("Unable to remove " + k10 + " under " + this.f78056a, th2);
            C23360c.m29653h(assertionError);
            return assertionError;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21233l
        public V invoke(K k10) throws Throwable {
            ConcurrentHashMap concurrentHashMap = this.f78057b;
            V v9 = (V) concurrentHashMap.get(k10);
            Object obj = C0909f.f2993a;
            RuntimeException runtimeException = (V) null;
            if (v9 != null && v9 != l.COMPUTING) {
                C0909f.m1569a(v9);
                if (v9 == obj) {
                    return null;
                }
                return v9;
            }
            C23360c c23360c = this.f78056a;
            InterfaceC23368k interfaceC23368k = c23360c.f78046a;
            InterfaceC23368k interfaceC23368k2 = c23360c.f78046a;
            interfaceC23368k.lock();
            try {
                Object obj2 = concurrentHashMap.get(k10);
                l lVar = l.COMPUTING;
                if (obj2 == lVar) {
                    obj2 = l.RECURSION_WAS_DETECTED;
                    m mVarMo29660g = c23360c.mo29660g(k10, "");
                    if (mVarMo29660g == null) {
                        m29667a(3);
                        throw null;
                    }
                    if (!mVarMo29660g.f78060b) {
                        V v10 = (V) mVarMo29660g.f78059a;
                        interfaceC23368k2.unlock();
                        return v10;
                    }
                }
                if (obj2 == l.RECURSION_WAS_DETECTED) {
                    m mVarMo29660g2 = c23360c.mo29660g(k10, "");
                    if (mVarMo29660g2 == null) {
                        m29667a(3);
                        throw null;
                    }
                    if (!mVarMo29660g2.f78060b) {
                        V v11 = (V) mVarMo29660g2.f78059a;
                        interfaceC23368k2.unlock();
                        return v11;
                    }
                }
                if (obj2 != null) {
                    C0909f.m1569a(obj2);
                    Object obj3 = runtimeException;
                    if (obj2 != obj) {
                        obj3 = (V) obj2;
                    }
                    interfaceC23368k2.unlock();
                    return (V) obj3;
                }
                try {
                    concurrentHashMap.put(k10, lVar);
                    V vInvoke = this.f78058c.invoke(k10);
                    if (vInvoke != null) {
                        obj = vInvoke;
                    }
                    Object objPut = concurrentHashMap.put(k10, obj);
                    if (objPut == lVar) {
                        interfaceC23368k2.unlock();
                        return vInvoke;
                    }
                    runtimeException = (V) m29669c(k10, objPut);
                    throw runtimeException;
                } catch (Throwable th2) {
                    if (C3874b0.m5963h(th2)) {
                        try {
                            Object objRemove = concurrentHashMap.remove(k10);
                            if (objRemove != l.COMPUTING) {
                                throw m29668b(k10, objRemove);
                            }
                            throw th2;
                        } catch (Throwable th3) {
                            throw m29670d(k10, th3);
                        }
                    }
                    d.a aVar = c23360c.f78047b;
                    if (th2 != runtimeException) {
                        Object objPut2 = concurrentHashMap.put(k10, new C0909f.b(th2));
                        if (objPut2 != l.COMPUTING) {
                            throw m29669c(k10, objPut2);
                        }
                        aVar.getClass();
                        throw th2;
                    }
                    try {
                        concurrentHashMap.remove(k10);
                        aVar.getClass();
                        throw th2;
                    } catch (Throwable th4) {
                        throw m29670d(k10, th4);
                    }
                }
                interfaceC23368k2.unlock();
                throw th;
            } catch (Throwable th5) {
                interfaceC23368k2.unlock();
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: tj.c$k */
    /* JADX INFO: compiled from: MusicApp */
    public static class k<K, V> extends j<K, V> implements InterfaceC23364g<K, V> {
        @Override // tj.C23360c.j, p803oi.InterfaceC21233l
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
    /* JADX INFO: renamed from: tj.c$l */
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

    /* JADX INFO: renamed from: tj.c$m */
    /* JADX INFO: compiled from: MusicApp */
    public static class m<T> {

        /* JADX INFO: renamed from: a */
        public final T f78059a;

        /* JADX INFO: renamed from: b */
        public final boolean f78060b;

        public m(T t9, boolean z10) {
            this.f78059a = t9;
            this.f78060b = z10;
        }

        public final String toString() {
            return this.f78060b ? "FALL_THROUGH" : String.valueOf(this.f78059a);
        }
    }

    static {
        String strSubstring;
        String canonicalName = C23360c.class.getCanonicalName();
        C19981l.m26525g(canonicalName, "<this>");
        int iM2862S = C1708A.m2862S(canonicalName, ".", 0, 6);
        if (iM2862S == -1) {
            strSubstring = "";
        } else {
            strSubstring = canonicalName.substring(0, iM2862S);
            C19981l.m26524f(strSubstring, "substring(...)");
        }
        f78044d = strSubstring;
        f78045e = new a("NO_LOCKS", C23359b.f78043a);
    }

    public C23360c() {
        throw null;
    }

    public C23360c(String str) {
        this(str, new C2378j(0));
    }

    /* JADX INFO: renamed from: h */
    public static void m29653h(AssertionError assertionError) {
        StackTraceElement[] stackTrace = assertionError.getStackTrace();
        int length = stackTrace.length;
        int i10 = 0;
        while (i10 < length) {
            if (!stackTrace[i10].getClassName().startsWith(f78044d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i10, length);
                assertionError.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
            }
            i10++;
        }
        i10 = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i10, length);
        assertionError.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
    }

    @Override // tj.InterfaceC23369l
    /* JADX INFO: renamed from: a */
    public final C23362e mo29654a(C0426q c0426q, C7274y c7274y) {
        return new C23362e(this, c0426q, c7274y);
    }

    @Override // tj.InterfaceC23369l
    /* JADX INFO: renamed from: b */
    public final f mo29655b(InterfaceC21222a interfaceC21222a) {
        return new f(this, interfaceC21222a);
    }

    @Override // tj.InterfaceC23369l
    /* JADX INFO: renamed from: c */
    public final h mo29656c(InterfaceC21222a interfaceC21222a) {
        return new h(this, interfaceC21222a);
    }

    /* JADX INFO: renamed from: d */
    public final b m29657d() {
        return new b(this, new ConcurrentHashMap(3, 1.0f, 2), new C23363f());
    }

    /* JADX INFO: renamed from: e */
    public final k m29658e(InterfaceC21233l interfaceC21233l) {
        return new k(this, new ConcurrentHashMap(3, 1.0f, 2), interfaceC21233l);
    }

    /* JADX INFO: renamed from: f */
    public final j m29659f(InterfaceC21233l interfaceC21233l) {
        return new j(this, new ConcurrentHashMap(3, 1.0f, 2), interfaceC21233l);
    }

    /* JADX INFO: renamed from: g */
    public m mo29660g(Object obj, String str) {
        StringBuilder sb2 = new StringBuilder("Recursion detected ");
        sb2.append(str);
        sb2.append(obj == null ? "" : C1505A.m2595b(obj, "on input: "));
        sb2.append(" under ");
        sb2.append(this);
        AssertionError assertionError = new AssertionError(sb2.toString());
        m29653h(assertionError);
        throw assertionError;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(" (");
        return C2446B.m3847a(sb2, this.f78048c, ")");
    }

    public C23360c(String str, InterfaceC23368k interfaceC23368k) {
        d.a aVar = d.f78049a;
        this.f78046a = interfaceC23368k;
        this.f78047b = aVar;
        this.f78048c = str;
    }

    /* JADX INFO: renamed from: tj.c$f */
    /* JADX INFO: compiled from: MusicApp */
    public static class f<T> implements InterfaceC23367j<T> {

        /* JADX INFO: renamed from: a */
        public final C23360c f78052a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC21222a<? extends T> f78053b;

        /* JADX INFO: renamed from: c */
        public volatile Object f78054c;

        public f(C23360c c23360c, InterfaceC21222a<? extends T> interfaceC21222a) {
            if (c23360c == null) {
                m29662a(0);
                throw null;
            }
            this.f78054c = l.NOT_COMPUTED;
            this.f78052a = c23360c;
            this.f78053b = interfaceC21222a;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m29662a(int i10) {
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

        /* JADX INFO: renamed from: c */
        public m<T> mo29664c(boolean z10) {
            m<T> mVarMo29660g = this.f78052a.mo29660g(null, "in a lazy value");
            if (mVarMo29660g != null) {
                return mVarMo29660g;
            }
            m29662a(2);
            throw null;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0038 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x003c A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0045 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0048 A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
        @Override // p803oi.InterfaceC21222a
        public T invoke() throws Throwable {
            m<T> mVarMo29664c;
            T t9 = (T) this.f78054c;
            if (!(t9 instanceof l)) {
                C0909f.m1569a(t9);
                return t9;
            }
            this.f78052a.f78046a.lock();
            try {
                T tInvoke = (T) this.f78054c;
                if (tInvoke instanceof l) {
                    l lVar = l.COMPUTING;
                    if (tInvoke == lVar) {
                        this.f78054c = l.RECURSION_WAS_DETECTED;
                        m<T> mVarMo29664c2 = mo29664c(true);
                        if (!mVarMo29664c2.f78060b) {
                            tInvoke = mVarMo29664c2.f78059a;
                        } else if (tInvoke == l.RECURSION_WAS_DETECTED) {
                            mVarMo29664c = mo29664c(false);
                            if (mVarMo29664c.f78060b) {
                                this.f78054c = lVar;
                                try {
                                    tInvoke = this.f78053b.invoke();
                                    mo29663b(tInvoke);
                                    this.f78054c = tInvoke;
                                } catch (Throwable th2) {
                                    if (C3874b0.m5963h(th2)) {
                                        this.f78054c = l.NOT_COMPUTED;
                                        throw th2;
                                    }
                                    if (this.f78054c == l.COMPUTING) {
                                        this.f78054c = new C0909f.b(th2);
                                    }
                                    this.f78052a.f78047b.getClass();
                                    throw th2;
                                }
                            } else {
                                tInvoke = mVarMo29664c.f78059a;
                            }
                        } else {
                            this.f78054c = lVar;
                            tInvoke = this.f78053b.invoke();
                            mo29663b(tInvoke);
                            this.f78054c = tInvoke;
                        }
                    } else if (tInvoke == l.RECURSION_WAS_DETECTED) {
                        mVarMo29664c = mo29664c(false);
                        if (mVarMo29664c.f78060b) {
                            tInvoke = mVarMo29664c.f78059a;
                        } else {
                            this.f78054c = lVar;
                            tInvoke = this.f78053b.invoke();
                            mo29663b(tInvoke);
                            this.f78054c = tInvoke;
                        }
                    } else {
                        this.f78054c = lVar;
                        tInvoke = this.f78053b.invoke();
                        mo29663b(tInvoke);
                        this.f78054c = tInvoke;
                    }
                } else {
                    C0909f.m1569a(tInvoke);
                }
                this.f78052a.f78046a.unlock();
                return tInvoke;
            } catch (Throwable th3) {
                this.f78052a.f78046a.unlock();
                throw th3;
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo29663b(T t9) {
        }
    }
}
