package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.AbstractC17774w.a;
import de.AbstractC18125f;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17774w<MessageType extends AbstractC17774w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC17732a<MessageType, BuilderType> {
    private static Map<Object, AbstractC17774w<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected C17757m0 unknownFields = C17757m0.f56967f;
    protected int memoizedSerializedSize = -1;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends AbstractC17774w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC17732a.a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a */
        public final MessageType f57007a;

        /* JADX INFO: renamed from: b */
        public MessageType f57008b;

        /* JADX INFO: renamed from: c */
        public boolean f57009c = false;

        public a(MessageType messagetype) {
            this.f57007a = messagetype;
            this.f57008b = (MessageType) messagetype.mo23003i(f.NEW_MUTABLE_INSTANCE);
        }

        /* JADX INFO: renamed from: j */
        public static void m23005j(AbstractC17774w abstractC17774w, AbstractC17774w abstractC17774w2) {
            C17735b0 c17735b0 = C17735b0.f56890c;
            c17735b0.getClass();
            c17735b0.m22687a(abstractC17774w.getClass()).mo22668j(abstractC17774w, abstractC17774w2);
        }

        public final Object clone() throws CloneNotSupportedException {
            a aVar = (a) this.f57007a.mo23003i(f.NEW_BUILDER);
            AbstractC17774w abstractC17774wM23007g = m23007g();
            aVar.m23008h();
            m23005j(aVar.f57008b, abstractC17774wM23007g);
            return aVar;
        }

        /* JADX INFO: renamed from: f */
        public final MessageType m23006f() {
            MessageType messagetype = (MessageType) m23007g();
            if (messagetype.m23004l()) {
                return messagetype;
            }
            throw new C17753k0();
        }

        /* JADX INFO: renamed from: g */
        public final MessageType m23007g() {
            if (this.f57009c) {
                return this.f57008b;
            }
            MessageType messagetype = this.f57008b;
            messagetype.getClass();
            C17735b0 c17735b0 = C17735b0.f56890c;
            c17735b0.getClass();
            c17735b0.m22687a(messagetype.getClass()).mo22660b(messagetype);
            this.f57009c = true;
            return this.f57008b;
        }

        /* JADX INFO: renamed from: h */
        public final void m23008h() {
            if (this.f57009c) {
                MessageType messagetype = (MessageType) this.f57008b.mo23003i(f.NEW_MUTABLE_INSTANCE);
                m23005j(messagetype, this.f57008b);
                this.f57008b = messagetype;
                this.f57009c = false;
            }
        }

        /* JADX INFO: renamed from: i */
        public final void m23009i(AbstractC17774w abstractC17774w) {
            m23008h();
            m23005j(this.f57008b, abstractC17774w);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<T extends AbstractC17774w<T, ?>> extends AbstractC17734b<T> {
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends AbstractC17774w<MessageType, BuilderType> implements InterfaceC17723Q {
        protected C17768s<d> extensions = C17768s.f56995d;
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements C17768s.b<d> {
        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            ((d) obj).getClass();
            return 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17768s.b
        /* JADX INFO: renamed from: h */
        public final EnumC17769s0 mo22993h() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e<ContainingType extends InterfaceC17722P, Type> extends AbstractC18125f {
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

    /* JADX INFO: renamed from: j */
    public static <T extends AbstractC17774w<?, ?>> T m22997j(Class<T> cls) {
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
        T t10 = (T) ((AbstractC17774w) C17763p0.m22938a(cls)).mo23003i(f.GET_DEFAULT_INSTANCE);
        if (t10 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t10);
        return t10;
    }

    /* JADX INFO: renamed from: k */
    public static Object m22998k(Method method, InterfaceC17722P interfaceC17722P, Object... objArr) {
        try {
            return method.invoke(interfaceC17722P, objArr);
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

    /* JADX INFO: renamed from: m */
    public static <T extends AbstractC17774w<T, ?>> T m22999m(T t9, AbstractC17746h abstractC17746h, C17760o c17760o) throws C17777z {
        AbstractC17748i.a aVarMo22801r = abstractC17746h.mo22801r();
        T t10 = (T) t9.mo23003i(f.NEW_MUTABLE_INSTANCE);
        try {
            C17735b0 c17735b0 = C17735b0.f56890c;
            c17735b0.getClass();
            InterfaceC17743f0 interfaceC17743f0M22687a = c17735b0.m22687a(t10.getClass());
            C17750j c17750j = aVarMo22801r.f56924c;
            if (c17750j == null) {
                c17750j = new C17750j(aVarMo22801r);
            }
            interfaceC17743f0M22687a.mo22663e(t10, c17750j, c17760o);
            interfaceC17743f0M22687a.mo22660b(t10);
            aVarMo22801r.mo22810a(0);
            if (t10.m23004l()) {
                return t10;
            }
            throw new C17777z(new C17753k0().getMessage());
        } catch (IOException e10) {
            if (e10.getCause() instanceof C17777z) {
                throw ((C17777z) e10.getCause());
            }
            throw new C17777z(e10.getMessage());
        } catch (RuntimeException e11) {
            if (e11.getCause() instanceof C17777z) {
                throw ((C17777z) e11.getCause());
            }
            throw e11;
        }
    }

    /* JADX INFO: renamed from: n */
    public static <T extends AbstractC17774w<T, ?>> T m23000n(T t9, byte[] bArr, C17760o c17760o) throws C17777z {
        int length = bArr.length;
        T t10 = (T) t9.mo23003i(f.NEW_MUTABLE_INSTANCE);
        try {
            C17735b0 c17735b0 = C17735b0.f56890c;
            c17735b0.getClass();
            InterfaceC17743f0 interfaceC17743f0M22687a = c17735b0.m22687a(t10.getClass());
            interfaceC17743f0M22687a.mo22659a(t10, bArr, 0, length, new C17740e.a(c17760o));
            interfaceC17743f0M22687a.mo22660b(t10);
            if (t10.memoizedHashCode != 0) {
                throw new RuntimeException();
            }
            if (t10.m23004l()) {
                return t10;
            }
            throw new C17777z(new C17753k0().getMessage());
        } catch (IOException e10) {
            if (e10.getCause() instanceof C17777z) {
                throw ((C17777z) e10.getCause());
            }
            throw new C17777z(e10.getMessage());
        } catch (IndexOutOfBoundsException unused) {
            throw C17777z.m23021f();
        }
    }

    /* JADX INFO: renamed from: o */
    public static <T extends AbstractC17774w<?, ?>> void m23001o(Class<T> cls, T t9) {
        defaultInstanceMap.put(cls, t9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q
    /* JADX INFO: renamed from: a */
    public final AbstractC17774w mo22630a() {
        return (AbstractC17774w) mo23003i(f.GET_DEFAULT_INSTANCE);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17722P
    /* JADX INFO: renamed from: b */
    public final void mo22627b(AbstractC17752k.a aVar) throws IOException {
        C17735b0 c17735b0 = C17735b0.f56890c;
        c17735b0.getClass();
        InterfaceC17743f0 interfaceC17743f0M22687a = c17735b0.m22687a(getClass());
        C17754l c17754l = aVar.f56960b;
        if (c17754l == null) {
            c17754l = new C17754l(aVar);
        }
        interfaceC17743f0M22687a.mo22666h(this, c17754l);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17722P
    /* JADX INFO: renamed from: c */
    public final a mo22628c() {
        a aVar = (a) mo23003i(f.NEW_BUILDER);
        aVar.m23009i(this);
        return aVar;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17732a
    /* JADX INFO: renamed from: d */
    public final int mo22684d() {
        return this.memoizedSerializedSize;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17722P
    /* JADX INFO: renamed from: e */
    public final a mo22629e() {
        return (a) mo23003i(f.NEW_BUILDER);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((AbstractC17774w) mo23003i(f.GET_DEFAULT_INSTANCE)).getClass().isInstance(obj)) {
            return false;
        }
        C17735b0 c17735b0 = C17735b0.f56890c;
        c17735b0.getClass();
        return c17735b0.m22687a(getClass()).mo22664f(this, (AbstractC17774w) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17732a
    /* JADX INFO: renamed from: g */
    public final void mo22686g(int i10) {
        this.memoizedSerializedSize = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC17722P
    public final int getSerializedSize() {
        if (this.memoizedSerializedSize == -1) {
            C17735b0 c17735b0 = C17735b0.f56890c;
            c17735b0.getClass();
            this.memoizedSerializedSize = c17735b0.m22687a(getClass()).mo22667i(this);
        }
        return this.memoizedSerializedSize;
    }

    /* JADX INFO: renamed from: h */
    public final <MessageType extends AbstractC17774w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType m23002h() {
        return (BuilderType) mo23003i(f.NEW_BUILDER);
    }

    public final int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        C17735b0 c17735b0 = C17735b0.f56890c;
        c17735b0.getClass();
        int iMo22665g = c17735b0.m22687a(getClass()).mo22665g(this);
        this.memoizedHashCode = iMo22665g;
        return iMo22665g;
    }

    /* JADX INFO: renamed from: i */
    public abstract Object mo23003i(f fVar);

    /* JADX INFO: renamed from: l */
    public final boolean m23004l() {
        byte bByteValue = ((Byte) mo23003i(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        C17735b0 c17735b0 = C17735b0.f56890c;
        c17735b0.getClass();
        boolean zMo22661c = c17735b0.m22687a(getClass()).mo22661c(this);
        mo23003i(f.SET_MEMOIZED_IS_INITIALIZED);
        return zMo22661c;
    }

    public final String toString() {
        String string = super.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        C17724S.m22633c(this, sb2, 0);
        return sb2.toString();
    }
}
