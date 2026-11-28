package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC4871w;
import com.google.crypto.tink.shaded.protobuf.AbstractC4871w.a;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p082de.AbstractC4927f;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4871w<MessageType extends AbstractC4871w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC4850a<MessageType, BuilderType> {
    private static Map<Object, AbstractC4871w<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected m0 unknownFields = m0.f55493f;
    protected int memoizedSerializedSize = -1;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends AbstractC4871w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC4850a.AbstractC0641a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final MessageType f55533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public MessageType f55534b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f55535c = false;

        public a(MessageType messagetype) {
            this.f55533a = messagetype;
            this.f55534b = (MessageType) messagetype.i(f.NEW_MUTABLE_INSTANCE);
        }

        public static void j(AbstractC4871w abstractC4871w, AbstractC4871w abstractC4871w2) {
            b0 b0Var = b0.f55416c;
            b0Var.getClass();
            b0Var.a(abstractC4871w.getClass()).j(abstractC4871w, abstractC4871w2);
        }

        public final Object clone() throws CloneNotSupportedException {
            a aVar = (a) this.f55533a.i(f.NEW_BUILDER);
            AbstractC4871w abstractC4871wG = g();
            aVar.h();
            j(aVar.f55534b, abstractC4871wG);
            return aVar;
        }

        public final MessageType f() {
            MessageType messagetype = (MessageType) g();
            if (messagetype.l()) {
                return messagetype;
            }
            throw new k0();
        }

        public final MessageType g() {
            if (this.f55535c) {
                return this.f55534b;
            }
            MessageType messagetype = this.f55534b;
            messagetype.getClass();
            b0 b0Var = b0.f55416c;
            b0Var.getClass();
            b0Var.a(messagetype.getClass()).b(messagetype);
            this.f55535c = true;
            return this.f55534b;
        }

        public final void h() {
            if (this.f55535c) {
                MessageType messagetype = (MessageType) this.f55534b.i(f.NEW_MUTABLE_INSTANCE);
                j(messagetype, this.f55534b);
                this.f55534b = messagetype;
                this.f55535c = false;
            }
        }

        public final void i(AbstractC4871w abstractC4871w) {
            h();
            j(this.f55534b, abstractC4871w);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<T extends AbstractC4871w<T, ?>> extends AbstractC4851b<T> {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends AbstractC4871w<MessageType, BuilderType> implements Q {
        protected C4867s<d> extensions = C4867s.f55521d;
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements C4867s.b<d> {
        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            ((d) obj).getClass();
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C4867s.b
        public final s0 h() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e<ContainingType extends P, Type> extends AbstractC4927f {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$f */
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

    public static <T extends AbstractC4871w<?, ?>> T j(Class<T> cls) {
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
        T t10 = (T) ((AbstractC4871w) p0.a(cls)).i(f.GET_DEFAULT_INSTANCE);
        if (t10 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t10);
        return t10;
    }

    public static Object k(Method method, P p8, Object... objArr) {
        try {
            return method.invoke(p8, objArr);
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

    public static <T extends AbstractC4871w<T, ?>> T m(T t9, AbstractC4857h abstractC4857h, C4864o c4864o) throws C4874z {
        AbstractC4858i.a aVarR = abstractC4857h.r();
        T t10 = (T) t9.i(f.NEW_MUTABLE_INSTANCE);
        try {
            b0 b0Var = b0.f55416c;
            b0Var.getClass();
            f0 f0VarA = b0Var.a(t10.getClass());
            C4859j c4859j = aVarR.f55450c;
            if (c4859j == null) {
                c4859j = new C4859j(aVarR);
            }
            f0VarA.e(t10, c4859j, c4864o);
            f0VarA.b(t10);
            aVarR.a(0);
            if (t10.l()) {
                return t10;
            }
            throw new C4874z(new k0().getMessage());
        } catch (IOException e10) {
            if (e10.getCause() instanceof C4874z) {
                throw ((C4874z) e10.getCause());
            }
            throw new C4874z(e10.getMessage());
        } catch (RuntimeException e11) {
            if (e11.getCause() instanceof C4874z) {
                throw ((C4874z) e11.getCause());
            }
            throw e11;
        }
    }

    public static <T extends AbstractC4871w<T, ?>> T n(T t9, byte[] bArr, C4864o c4864o) throws C4874z {
        int length = bArr.length;
        T t10 = (T) t9.i(f.NEW_MUTABLE_INSTANCE);
        try {
            b0 b0Var = b0.f55416c;
            b0Var.getClass();
            f0 f0VarA = b0Var.a(t10.getClass());
            f0VarA.a(t10, bArr, 0, length, new C4854e.a(c4864o));
            f0VarA.b(t10);
            if (t10.memoizedHashCode != 0) {
                throw new RuntimeException();
            }
            if (t10.l()) {
                return t10;
            }
            throw new C4874z(new k0().getMessage());
        } catch (IOException e10) {
            if (e10.getCause() instanceof C4874z) {
                throw ((C4874z) e10.getCause());
            }
            throw new C4874z(e10.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw C4874z.f();
        }
    }

    public static <T extends AbstractC4871w<?, ?>> void o(Class<T> cls, T t9) {
        defaultInstanceMap.put(cls, t9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Q
    public final AbstractC4871w a() {
        return (AbstractC4871w) i(f.GET_DEFAULT_INSTANCE);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final void b(AbstractC4860k.a aVar) throws IOException {
        b0 b0Var = b0.f55416c;
        b0Var.getClass();
        f0 f0VarA = b0Var.a(getClass());
        C4861l c4861l = aVar.f55486b;
        if (c4861l == null) {
            c4861l = new C4861l(aVar);
        }
        f0VarA.h(this, c4861l);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final a c() {
        a aVar = (a) i(f.NEW_BUILDER);
        aVar.i(this);
        return aVar;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4850a
    public final int d() {
        return this.memoizedSerializedSize;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final a e() {
        return (a) i(f.NEW_BUILDER);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((AbstractC4871w) i(f.GET_DEFAULT_INSTANCE)).getClass().isInstance(obj)) {
            return false;
        }
        b0 b0Var = b0.f55416c;
        b0Var.getClass();
        return b0Var.a(getClass()).f(this, (AbstractC4871w) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4850a
    public final void g(int i10) {
        this.memoizedSerializedSize = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.P
    public final int getSerializedSize() {
        if (this.memoizedSerializedSize == -1) {
            b0 b0Var = b0.f55416c;
            b0Var.getClass();
            this.memoizedSerializedSize = b0Var.a(getClass()).i(this);
        }
        return this.memoizedSerializedSize;
    }

    public final <MessageType extends AbstractC4871w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType h() {
        return (BuilderType) i(f.NEW_BUILDER);
    }

    public final int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        b0 b0Var = b0.f55416c;
        b0Var.getClass();
        int iG = b0Var.a(getClass()).g(this);
        this.memoizedHashCode = iG;
        return iG;
    }

    public abstract Object i(f fVar);

    public final boolean l() {
        byte bByteValue = ((Byte) i(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        b0 b0Var = b0.f55416c;
        b0Var.getClass();
        boolean zC = b0Var.a(getClass()).c(this);
        i(f.SET_MEMOIZED_IS_INITIALIZED);
        return zC;
    }

    public final String toString() {
        String string = super.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        S.c(this, sb2, 0);
        return sb2.toString();
    }
}
