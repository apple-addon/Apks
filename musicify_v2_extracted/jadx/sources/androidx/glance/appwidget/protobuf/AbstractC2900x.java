package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.AbstractC2900x;
import androidx.glance.appwidget.protobuf.AbstractC2900x.a;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2900x<MessageType extends AbstractC2900x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC2878a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC2900x<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected n0 unknownFields = n0.f31348f;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends AbstractC2900x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC2878a.AbstractC0360a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MessageType f31384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MessageType f31385b;

        public a(MessageType messagetype) {
            this.f31384a = messagetype;
            if (messagetype.m()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f31385b = (MessageType) messagetype.o();
        }

        public static <MessageType> void g(MessageType messagetype, MessageType messagetype2) {
            d0 d0Var = d0.f31265c;
            d0Var.getClass();
            d0Var.a(messagetype.getClass()).a(messagetype, messagetype2);
        }

        public final MessageType c() {
            MessageType messagetype = (MessageType) e();
            messagetype.getClass();
            if (AbstractC2900x.l(messagetype, true)) {
                return messagetype;
            }
            throw new l0();
        }

        public final Object clone() throws CloneNotSupportedException {
            a aVar = (a) this.f31384a.i(f.NEW_BUILDER);
            aVar.f31385b = (MessageType) e();
            return aVar;
        }

        public final MessageType e() {
            if (!this.f31385b.m()) {
                return this.f31385b;
            }
            MessageType messagetype = this.f31385b;
            messagetype.getClass();
            d0 d0Var = d0.f31265c;
            d0Var.getClass();
            d0Var.a(messagetype.getClass()).b(messagetype);
            messagetype.n();
            return this.f31385b;
        }

        public final void f() {
            if (this.f31385b.m()) {
                return;
            }
            MessageType messagetype = (MessageType) this.f31384a.o();
            g(messagetype, this.f31385b);
            this.f31385b = messagetype;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<T extends AbstractC2900x<T, ?>> extends AbstractC2879b<T> {
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends AbstractC2900x<MessageType, BuilderType> implements T {
        protected C2896t<d> extensions = C2896t.f31372d;

        @Override // androidx.glance.appwidget.protobuf.AbstractC2900x, androidx.glance.appwidget.protobuf.T
        public final AbstractC2900x a() {
            return (AbstractC2900x) i(f.GET_DEFAULT_INSTANCE);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC2900x, androidx.glance.appwidget.protobuf.S
        public final a newBuilderForType() {
            return (a) i(f.NEW_BUILDER);
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements C2896t.b<d> {
        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            ((d) obj).getClass();
            return 0;
        }

        @Override // androidx.glance.appwidget.protobuf.C2896t.b
        public final s0 h() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e<ContainingType extends S, Type> extends AbstractC2884g {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$f */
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

    public static <T extends AbstractC2900x<?, ?>> T j(Class<T> cls) {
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
        T t10 = (T) ((AbstractC2900x) p0.b(cls)).i(f.GET_DEFAULT_INSTANCE);
        if (t10 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t10);
        return t10;
    }

    public static Object k(Method method, S s10, Object... objArr) {
        try {
            return method.invoke(s10, objArr);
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

    public static final <T extends AbstractC2900x<T, ?>> boolean l(T t9, boolean z10) {
        byte bByteValue = ((Byte) t9.i(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        d0 d0Var = d0.f31265c;
        d0Var.getClass();
        boolean zC = d0Var.a(t9.getClass()).c(t9);
        if (z10) {
            t9.i(f.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zC;
    }

    public static <T extends AbstractC2900x<?, ?>> void p(Class<T> cls, T t9) {
        t9.n();
        defaultInstanceMap.put(cls, t9);
    }

    @Override // androidx.glance.appwidget.protobuf.T
    public AbstractC2900x a() {
        return (AbstractC2900x) i(f.GET_DEFAULT_INSTANCE);
    }

    @Override // androidx.glance.appwidget.protobuf.S
    public final void b(AbstractC2889l abstractC2889l) throws IOException {
        d0 d0Var = d0.f31265c;
        d0Var.getClass();
        g0 g0VarA = d0Var.a(getClass());
        C2890m c2890m = abstractC2889l.f31337a;
        if (c2890m == null) {
            c2890m = new C2890m(abstractC2889l);
        }
        g0VarA.f(this, c2890m);
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2878a
    public final int d() {
        return this.memoizedSerializedSize & Log.LOG_LEVEL_OFF;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2878a
    public final int e(g0 g0Var) {
        int i10;
        int i11;
        if (m()) {
            if (g0Var == null) {
                d0 d0Var = d0.f31265c;
                d0Var.getClass();
                i11 = d0Var.a(getClass()).i(this);
            } else {
                i11 = g0Var.i(this);
            }
            if (i11 >= 0) {
                return i11;
            }
            throw new IllegalStateException(F9.c.a(i11, "serialized size must be non-negative, was "));
        }
        if (d() != Integer.MAX_VALUE) {
            return d();
        }
        if (g0Var == null) {
            d0 d0Var2 = d0.f31265c;
            d0Var2.getClass();
            i10 = d0Var2.a(getClass()).i(this);
        } else {
            i10 = g0Var.i(this);
        }
        g(i10);
        return i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d0 d0Var = d0.f31265c;
        d0Var.getClass();
        return d0Var.a(getClass()).j(this, (AbstractC2900x) obj);
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2878a
    public final void g(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(F9.c.a(i10, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i10 & Log.LOG_LEVEL_OFF) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
    }

    @Override // androidx.glance.appwidget.protobuf.S
    public final int getSerializedSize() {
        return e(null);
    }

    public final <MessageType extends AbstractC2900x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType h() {
        return (BuilderType) i(f.NEW_BUILDER);
    }

    public final int hashCode() {
        if (m()) {
            d0 d0Var = d0.f31265c;
            d0Var.getClass();
            return d0Var.a(getClass()).g(this);
        }
        if (this.memoizedHashCode == 0) {
            d0 d0Var2 = d0.f31265c;
            d0Var2.getClass();
            this.memoizedHashCode = d0Var2.a(getClass()).g(this);
        }
        return this.memoizedHashCode;
    }

    public abstract Object i(f fVar);

    public final boolean m() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void n() {
        this.memoizedSerializedSize &= Log.LOG_LEVEL_OFF;
    }

    @Override // androidx.glance.appwidget.protobuf.S
    public a newBuilderForType() {
        return (a) i(f.NEW_BUILDER);
    }

    public final MessageType o() {
        return (MessageType) i(f.NEW_MUTABLE_INSTANCE);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = U.f31239a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        U.c(this, sb2, 0);
        return sb2.toString();
    }
}
