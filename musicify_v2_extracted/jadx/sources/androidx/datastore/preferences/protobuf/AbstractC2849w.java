package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC2849w;
import androidx.datastore.preferences.protobuf.AbstractC2849w.a;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2849w<MessageType extends AbstractC2849w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC2828a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC2849w<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected m0 unknownFields = m0.f30728f;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends AbstractC2849w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC2828a.AbstractC0354a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MessageType f30764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MessageType f30765b;

        public a(MessageType messagetype) {
            this.f30764a = messagetype;
            if (messagetype.j()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f30765b = (MessageType) messagetype.l();
        }

        public final MessageType c() {
            MessageType messagetype = (MessageType) e();
            messagetype.getClass();
            if (AbstractC2849w.i(messagetype, true)) {
                return messagetype;
            }
            throw new k0();
        }

        public final Object clone() throws CloneNotSupportedException {
            a aVar = (a) this.f30764a.f(f.NEW_BUILDER);
            aVar.f30765b = (MessageType) e();
            return aVar;
        }

        public final MessageType e() {
            if (!this.f30765b.j()) {
                return this.f30765b;
            }
            MessageType messagetype = this.f30765b;
            messagetype.getClass();
            c0 c0Var = c0.f30647c;
            c0Var.getClass();
            c0Var.a(messagetype.getClass()).b(messagetype);
            messagetype.k();
            return this.f30765b;
        }

        public final void f() {
            if (this.f30765b.j()) {
                return;
            }
            MessageType messagetype = (MessageType) this.f30764a.l();
            MessageType messagetype2 = this.f30765b;
            c0 c0Var = c0.f30647c;
            c0Var.getClass();
            c0Var.a(messagetype.getClass()).a(messagetype, messagetype2);
            this.f30765b = messagetype;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<T extends AbstractC2849w<T, ?>> extends AbstractC2829b<T> {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends AbstractC2849w<MessageType, BuilderType> implements S {
        protected C2845s<d> extensions = C2845s.f30752d;

        @Override // androidx.datastore.preferences.protobuf.AbstractC2849w, androidx.datastore.preferences.protobuf.S
        public final AbstractC2849w a() {
            return (AbstractC2849w) f(f.GET_DEFAULT_INSTANCE);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2849w, androidx.datastore.preferences.protobuf.Q
        public final a newBuilderForType() {
            return (a) f(f.NEW_BUILDER);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements C2845s.b<d> {
        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            ((d) obj).getClass();
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.C2845s.b
        public final r0 h() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e<ContainingType extends Q, Type> extends AbstractC2833f {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {
        private static final /* synthetic */ f[] $VALUES;
        public static final f BUILD_MESSAGE_INFO;
        public static final f GET_DEFAULT_INSTANCE;
        public static final f GET_MEMOIZED_IS_INITIALIZED;
        public static final f GET_PARSER;
        public static final f NEW_BUILDER;
        public static final f NEW_MUTABLE_INSTANCE;
        public static final f SET_MEMOIZED_IS_INITIALIZED;

        static {
            f fVar = new f("GET_MEMOIZED_IS_INITIALIZED", 0);
            GET_MEMOIZED_IS_INITIALIZED = fVar;
            f fVar2 = new f("SET_MEMOIZED_IS_INITIALIZED", 1);
            SET_MEMOIZED_IS_INITIALIZED = fVar2;
            f fVar3 = new f("BUILD_MESSAGE_INFO", 2);
            BUILD_MESSAGE_INFO = fVar3;
            f fVar4 = new f("NEW_MUTABLE_INSTANCE", 3);
            NEW_MUTABLE_INSTANCE = fVar4;
            f fVar5 = new f("NEW_BUILDER", 4);
            NEW_BUILDER = fVar5;
            f fVar6 = new f("GET_DEFAULT_INSTANCE", 5);
            GET_DEFAULT_INSTANCE = fVar6;
            f fVar7 = new f("GET_PARSER", 6);
            GET_PARSER = fVar7;
            $VALUES = new f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7};
        }

        public f() {
            throw null;
        }

        public static f valueOf(String str) {
            return (f) Enum.valueOf(f.class, str);
        }

        public static f[] values() {
            return (f[]) $VALUES.clone();
        }
    }

    public static <T extends AbstractC2849w<?, ?>> T g(Class<T> cls) {
        T t9 = (T) defaultInstanceMap.get(cls);
        if (t9 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t9 = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (t9 != null) {
            return t9;
        }
        T t10 = (T) ((AbstractC2849w) o0.d(cls)).f(f.GET_DEFAULT_INSTANCE);
        if (t10 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t10);
        return t10;
    }

    public static Object h(Method method, Q q2, Object... objArr) {
        try {
            return method.invoke(q2, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static final <T extends AbstractC2849w<T, ?>> boolean i(T t9, boolean z10) {
        byte bByteValue = ((Byte) t9.f(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        c0 c0Var = c0.f30647c;
        c0Var.getClass();
        boolean zC = c0Var.a(t9.getClass()).c(t9);
        if (z10) {
            t9.f(f.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zC;
    }

    public static <T extends AbstractC2849w<?, ?>> void m(Class<T> cls, T t9) {
        t9.k();
        defaultInstanceMap.put(cls, t9);
    }

    @Override // androidx.datastore.preferences.protobuf.S
    public AbstractC2849w a() {
        return (AbstractC2849w) f(f.GET_DEFAULT_INSTANCE);
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public final void b(AbstractC2838k abstractC2838k) throws IOException {
        c0 c0Var = c0.f30647c;
        c0Var.getClass();
        f0 f0VarA = c0Var.a(getClass());
        C2839l c2839l = abstractC2838k.f30717a;
        if (c2839l == null) {
            c2839l = new C2839l(abstractC2838k);
        }
        f0VarA.h(this, c2839l);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2828a
    public final int c() {
        return this.memoizedSerializedSize & Log.LOG_LEVEL_OFF;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2828a
    public final int d(f0 f0Var) {
        int iE;
        int iE2;
        if (j()) {
            if (f0Var == null) {
                c0 c0Var = c0.f30647c;
                c0Var.getClass();
                iE2 = c0Var.a(getClass()).e(this);
            } else {
                iE2 = f0Var.e(this);
            }
            if (iE2 >= 0) {
                return iE2;
            }
            throw new IllegalStateException(F9.c.a(iE2, "serialized size must be non-negative, was "));
        }
        if (c() != Integer.MAX_VALUE) {
            return c();
        }
        if (f0Var == null) {
            c0 c0Var2 = c0.f30647c;
            c0Var2.getClass();
            iE = c0Var2.a(getClass()).e(this);
        } else {
            iE = f0Var.e(this);
        }
        e(iE);
        return iE;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2828a
    public final void e(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(F9.c.a(i10, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i10 & Log.LOG_LEVEL_OFF) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c0 c0Var = c0.f30647c;
        c0Var.getClass();
        return c0Var.a(getClass()).i(this, (AbstractC2849w) obj);
    }

    public abstract Object f(f fVar);

    @Override // androidx.datastore.preferences.protobuf.Q
    public final int getSerializedSize() {
        return d(null);
    }

    public final int hashCode() {
        if (j()) {
            c0 c0Var = c0.f30647c;
            c0Var.getClass();
            return c0Var.a(getClass()).g(this);
        }
        if (this.memoizedHashCode == 0) {
            c0 c0Var2 = c0.f30647c;
            c0Var2.getClass();
            this.memoizedHashCode = c0Var2.a(getClass()).g(this);
        }
        return this.memoizedHashCode;
    }

    public final boolean j() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void k() {
        this.memoizedSerializedSize &= Log.LOG_LEVEL_OFF;
    }

    public final MessageType l() {
        return (MessageType) f(f.NEW_MUTABLE_INSTANCE);
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public a newBuilderForType() {
        return (a) f(f.NEW_BUILDER);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = T.f30623a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        T.c(this, sb2, 0);
        return sb2.toString();
    }
}
