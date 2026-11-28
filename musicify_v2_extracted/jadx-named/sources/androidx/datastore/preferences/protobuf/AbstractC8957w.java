package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC8957w;
import androidx.datastore.preferences.protobuf.AbstractC8957w.a;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p118F9.C1357c;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8957w<MessageType extends AbstractC8957w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC8916a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC8957w<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected C8941m0 unknownFields = C8941m0.f31184f;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends AbstractC8957w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC8916a.a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a */
        public final MessageType f31220a;

        /* JADX INFO: renamed from: b */
        public MessageType f31221b;

        public a(MessageType messagetype) {
            this.f31220a = messagetype;
            if (messagetype.m12073j()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f31221b = (MessageType) messagetype.m12075l();
        }

        /* JADX INFO: renamed from: c */
        public final MessageType m12076c() {
            MessageType messagetype = (MessageType) m12077e();
            messagetype.getClass();
            if (AbstractC8957w.m12071i(messagetype, true)) {
                return messagetype;
            }
            throw new C8937k0();
        }

        public final Object clone() throws CloneNotSupportedException {
            a aVar = (a) this.f31220a.mo5782f(f.NEW_BUILDER);
            aVar.f31221b = (MessageType) m12077e();
            return aVar;
        }

        /* JADX INFO: renamed from: e */
        public final MessageType m12077e() {
            if (!this.f31221b.m12073j()) {
                return this.f31221b;
            }
            MessageType messagetype = this.f31221b;
            messagetype.getClass();
            C8921c0 c8921c0 = C8921c0.f31102c;
            c8921c0.getClass();
            c8921c0.m11808a(messagetype.getClass()).mo11778b(messagetype);
            messagetype.m12074k();
            return this.f31221b;
        }

        /* JADX INFO: renamed from: f */
        public final void m12078f() {
            if (this.f31221b.m12073j()) {
                return;
            }
            MessageType messagetype = (MessageType) this.f31220a.m12075l();
            MessageType messagetype2 = this.f31221b;
            C8921c0 c8921c0 = C8921c0.f31102c;
            c8921c0.getClass();
            c8921c0.m11808a(messagetype.getClass()).mo11777a(messagetype, messagetype2);
            this.f31221b = messagetype;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<T extends AbstractC8957w<T, ?>> extends AbstractC8918b<T> {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends AbstractC8957w<MessageType, BuilderType> implements InterfaceC8908S {
        protected C8952s<d> extensions = C8952s.f31208d;

        @Override // androidx.datastore.preferences.protobuf.AbstractC8957w, androidx.datastore.preferences.protobuf.InterfaceC8908S
        /* JADX INFO: renamed from: a */
        public final AbstractC8957w mo11753a() {
            return (AbstractC8957w) mo5782f(f.GET_DEFAULT_INSTANCE);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC8957w, androidx.datastore.preferences.protobuf.InterfaceC8907Q
        public final a newBuilderForType() {
            return (a) mo5782f(f.NEW_BUILDER);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements C8952s.b<d> {
        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            ((d) obj).getClass();
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.C8952s.b
        /* JADX INFO: renamed from: h */
        public final EnumC8951r0 mo12065h() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e<ContainingType extends InterfaceC8907Q, Type> extends AbstractC8926f {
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

    /* JADX INFO: renamed from: g */
    public static <T extends AbstractC8957w<?, ?>> T m12069g(Class<T> cls) {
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
        T t10 = (T) ((AbstractC8957w) C8945o0.m12007d(cls)).mo5782f(f.GET_DEFAULT_INSTANCE);
        if (t10 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t10);
        return t10;
    }

    /* JADX INFO: renamed from: h */
    public static Object m12070h(Method method, InterfaceC8907Q interfaceC8907Q, Object... objArr) {
        try {
            return method.invoke(interfaceC8907Q, objArr);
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

    /* JADX INFO: renamed from: i */
    public static final <T extends AbstractC8957w<T, ?>> boolean m12071i(T t9, boolean z10) {
        byte bByteValue = ((Byte) t9.mo5782f(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        C8921c0 c8921c0 = C8921c0.f31102c;
        c8921c0.getClass();
        boolean zMo11779c = c8921c0.m11808a(t9.getClass()).mo11779c(t9);
        if (z10) {
            t9.mo5782f(f.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zMo11779c;
    }

    /* JADX INFO: renamed from: m */
    public static <T extends AbstractC8957w<?, ?>> void m12072m(Class<T> cls, T t9) {
        t9.m12074k();
        defaultInstanceMap.put(cls, t9);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8908S
    /* JADX INFO: renamed from: a */
    public AbstractC8957w mo11753a() {
        return (AbstractC8957w) mo5782f(f.GET_DEFAULT_INSTANCE);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8907Q
    /* JADX INFO: renamed from: b */
    public final void mo11752b(AbstractC8936k abstractC8936k) throws IOException {
        C8921c0 c8921c0 = C8921c0.f31102c;
        c8921c0.getClass();
        InterfaceC8927f0 interfaceC8927f0M11808a = c8921c0.m11808a(getClass());
        C8938l c8938l = abstractC8936k.f31173a;
        if (c8938l == null) {
            c8938l = new C8938l(abstractC8936k);
        }
        interfaceC8927f0M11808a.mo11784h(this, c8938l);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8916a
    /* JADX INFO: renamed from: c */
    public final int mo11802c() {
        return this.memoizedSerializedSize & Log.LOG_LEVEL_OFF;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8916a
    /* JADX INFO: renamed from: d */
    public final int mo11803d(InterfaceC8927f0 interfaceC8927f0) {
        int iMo11781e;
        int iMo11781e2;
        if (m12073j()) {
            if (interfaceC8927f0 == null) {
                C8921c0 c8921c0 = C8921c0.f31102c;
                c8921c0.getClass();
                iMo11781e2 = c8921c0.m11808a(getClass()).mo11781e(this);
            } else {
                iMo11781e2 = interfaceC8927f0.mo11781e(this);
            }
            if (iMo11781e2 >= 0) {
                return iMo11781e2;
            }
            throw new IllegalStateException(C1357c.m2282a(iMo11781e2, "serialized size must be non-negative, was "));
        }
        if (mo11802c() != Integer.MAX_VALUE) {
            return mo11802c();
        }
        if (interfaceC8927f0 == null) {
            C8921c0 c8921c1 = C8921c0.f31102c;
            c8921c1.getClass();
            iMo11781e = c8921c1.m11808a(getClass()).mo11781e(this);
        } else {
            iMo11781e = interfaceC8927f0.mo11781e(this);
        }
        mo11804e(iMo11781e);
        return iMo11781e;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8916a
    /* JADX INFO: renamed from: e */
    public final void mo11804e(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(C1357c.m2282a(i10, "serialized size must be non-negative, was "));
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
        C8921c0 c8921c0 = C8921c0.f31102c;
        c8921c0.getClass();
        return c8921c0.m11808a(getClass()).mo11785i(this, (AbstractC8957w) obj);
    }

    /* JADX INFO: renamed from: f */
    public abstract Object mo5782f(f fVar);

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8907Q
    public final int getSerializedSize() {
        return mo11803d(null);
    }

    public final int hashCode() {
        if (m12073j()) {
            C8921c0 c8921c0 = C8921c0.f31102c;
            c8921c0.getClass();
            return c8921c0.m11808a(getClass()).mo11783g(this);
        }
        if (this.memoizedHashCode == 0) {
            C8921c0 c8921c1 = C8921c0.f31102c;
            c8921c1.getClass();
            this.memoizedHashCode = c8921c1.m11808a(getClass()).mo11783g(this);
        }
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m12073j() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: k */
    public final void m12074k() {
        this.memoizedSerializedSize &= Log.LOG_LEVEL_OFF;
    }

    /* JADX INFO: renamed from: l */
    public final MessageType m12075l() {
        return (MessageType) mo5782f(f.NEW_MUTABLE_INSTANCE);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8907Q
    public a newBuilderForType() {
        return (a) mo5782f(f.NEW_BUILDER);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = C8909T.f31077a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        C8909T.m11756c(this, sb2, 0);
        return sb2.toString();
    }
}
