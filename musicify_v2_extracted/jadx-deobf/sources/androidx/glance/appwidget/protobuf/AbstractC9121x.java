package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.AbstractC9121x;
import androidx.glance.appwidget.protobuf.AbstractC9121x.a;
import com.google.android.exoplayer2.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p118F9.C1357c;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9121x<MessageType extends AbstractC9121x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC9078a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC9121x<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected C9105n0 unknownFields = C9105n0.f31813f;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends AbstractC9121x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC9078a.a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a */
        public final MessageType f31849a;

        /* JADX INFO: renamed from: b */
        public MessageType f31850b;

        public a(MessageType messagetype) {
            this.f31849a = messagetype;
            if (messagetype.m12754m()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f31850b = (MessageType) messagetype.m12756o();
        }

        /* JADX INFO: renamed from: g */
        public static <MessageType> void m12757g(MessageType messagetype, MessageType messagetype2) {
            C9085d0 c9085d0 = C9085d0.f31729c;
            c9085d0.getClass();
            c9085d0.m12476a(messagetype.getClass()).mo12442a(messagetype, messagetype2);
        }

        /* JADX INFO: renamed from: c */
        public final MessageType m12758c() {
            MessageType messagetype = (MessageType) m12759e();
            messagetype.getClass();
            if (AbstractC9121x.m12750l(messagetype, true)) {
                return messagetype;
            }
            throw new C9101l0();
        }

        public final Object clone() throws CloneNotSupportedException {
            a aVar = (a) this.f31849a.mo12753i(f.NEW_BUILDER);
            aVar.f31850b = (MessageType) m12759e();
            return aVar;
        }

        /* JADX INFO: renamed from: e */
        public final MessageType m12759e() {
            if (!this.f31850b.m12754m()) {
                return this.f31850b;
            }
            MessageType messagetype = this.f31850b;
            messagetype.getClass();
            C9085d0 c9085d0 = C9085d0.f31729c;
            c9085d0.getClass();
            c9085d0.m12476a(messagetype.getClass()).mo12443b(messagetype);
            messagetype.m12755n();
            return this.f31850b;
        }

        /* JADX INFO: renamed from: f */
        public final void m12760f() {
            if (this.f31850b.m12754m()) {
                return;
            }
            MessageType messagetype = (MessageType) this.f31849a.m12756o();
            m12757g(messagetype, this.f31850b);
            this.f31850b = messagetype;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b<T extends AbstractC9121x<T, ?>> extends AbstractC9080b<T> {
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$c */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends AbstractC9121x<MessageType, BuilderType> implements InterfaceC9071T {
        protected C9116t<d> extensions = C9116t.f31837d;

        @Override // androidx.glance.appwidget.protobuf.AbstractC9121x, androidx.glance.appwidget.protobuf.InterfaceC9071T
        /* JADX INFO: renamed from: a */
        public final AbstractC9121x mo12411a() {
            return (AbstractC9121x) mo12753i(f.GET_DEFAULT_INSTANCE);
        }

        @Override // androidx.glance.appwidget.protobuf.AbstractC9121x, androidx.glance.appwidget.protobuf.InterfaceC9070S
        public final a newBuilderForType() {
            return (a) mo12753i(f.NEW_BUILDER);
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements C9116t.b<d> {
        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            ((d) obj).getClass();
            return 0;
        }

        @Override // androidx.glance.appwidget.protobuf.C9116t.b
        /* JADX INFO: renamed from: h */
        public final EnumC9115s0 mo12744h() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.x$e */
    /* JADX INFO: compiled from: MusicApp */
    public static class e<ContainingType extends InterfaceC9070S, Type> extends AbstractC9090g {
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

    /* JADX INFO: renamed from: j */
    public static <T extends AbstractC9121x<?, ?>> T m12748j(Class<T> cls) {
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
        T t10 = (T) ((AbstractC9121x) C9109p0.m12681b(cls)).mo12753i(f.GET_DEFAULT_INSTANCE);
        if (t10 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t10);
        return t10;
    }

    /* JADX INFO: renamed from: k */
    public static Object m12749k(Method method, InterfaceC9070S interfaceC9070S, Object... objArr) {
        try {
            return method.invoke(interfaceC9070S, objArr);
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

    /* JADX INFO: renamed from: l */
    public static final <T extends AbstractC9121x<T, ?>> boolean m12750l(T t9, boolean z10) {
        byte bByteValue = ((Byte) t9.mo12753i(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        C9085d0 c9085d0 = C9085d0.f31729c;
        c9085d0.getClass();
        boolean zMo12444c = c9085d0.m12476a(t9.getClass()).mo12444c(t9);
        if (z10) {
            t9.mo12753i(f.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zMo12444c;
    }

    /* JADX INFO: renamed from: p */
    public static <T extends AbstractC9121x<?, ?>> void m12751p(Class<T> cls, T t9) {
        t9.m12755n();
        defaultInstanceMap.put(cls, t9);
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9071T
    /* JADX INFO: renamed from: a */
    public AbstractC9121x mo12411a() {
        return (AbstractC9121x) mo12753i(f.GET_DEFAULT_INSTANCE);
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9070S
    /* JADX INFO: renamed from: b */
    public final void mo12410b(AbstractC9100l abstractC9100l) throws IOException {
        C9085d0 c9085d0 = C9085d0.f31729c;
        c9085d0.getClass();
        InterfaceC9091g0 interfaceC9091g0M12476a = c9085d0.m12476a(getClass());
        C9102m c9102m = abstractC9100l.f31802a;
        if (c9102m == null) {
            c9102m = new C9102m(abstractC9100l);
        }
        interfaceC9091g0M12476a.mo12447f(this, c9102m);
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9078a
    /* JADX INFO: renamed from: d */
    public final int mo12468d() {
        return this.memoizedSerializedSize & Log.LOG_LEVEL_OFF;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9078a
    /* JADX INFO: renamed from: e */
    public final int mo12469e(InterfaceC9091g0 interfaceC9091g0) {
        int iMo12450i;
        int iMo12450i2;
        if (m12754m()) {
            if (interfaceC9091g0 == null) {
                C9085d0 c9085d0 = C9085d0.f31729c;
                c9085d0.getClass();
                iMo12450i2 = c9085d0.m12476a(getClass()).mo12450i(this);
            } else {
                iMo12450i2 = interfaceC9091g0.mo12450i(this);
            }
            if (iMo12450i2 >= 0) {
                return iMo12450i2;
            }
            throw new IllegalStateException(C1357c.m2282a(iMo12450i2, "serialized size must be non-negative, was "));
        }
        if (mo12468d() != Integer.MAX_VALUE) {
            return mo12468d();
        }
        if (interfaceC9091g0 == null) {
            C9085d0 c9085d1 = C9085d0.f31729c;
            c9085d1.getClass();
            iMo12450i = c9085d1.m12476a(getClass()).mo12450i(this);
        } else {
            iMo12450i = interfaceC9091g0.mo12450i(this);
        }
        mo12471g(iMo12450i);
        return iMo12450i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C9085d0 c9085d0 = C9085d0.f31729c;
        c9085d0.getClass();
        return c9085d0.m12476a(getClass()).mo12451j(this, (AbstractC9121x) obj);
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9078a
    /* JADX INFO: renamed from: g */
    public final void mo12471g(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(C1357c.m2282a(i10, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i10 & Log.LOG_LEVEL_OFF) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9070S
    public final int getSerializedSize() {
        return mo12469e(null);
    }

    /* JADX INFO: renamed from: h */
    public final <MessageType extends AbstractC9121x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType m12752h() {
        return (BuilderType) mo12753i(f.NEW_BUILDER);
    }

    public final int hashCode() {
        if (m12754m()) {
            C9085d0 c9085d0 = C9085d0.f31729c;
            c9085d0.getClass();
            return c9085d0.m12476a(getClass()).mo12448g(this);
        }
        if (this.memoizedHashCode == 0) {
            C9085d0 c9085d1 = C9085d0.f31729c;
            c9085d1.getClass();
            this.memoizedHashCode = c9085d1.m12476a(getClass()).mo12448g(this);
        }
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: i */
    public abstract Object mo12753i(f fVar);

    /* JADX INFO: renamed from: m */
    public final boolean m12754m() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: n */
    public final void m12755n() {
        this.memoizedSerializedSize &= Log.LOG_LEVEL_OFF;
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9070S
    public a newBuilderForType() {
        return (a) mo12753i(f.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: o */
    public final MessageType m12756o() {
        return (MessageType) mo12753i(f.NEW_MUTABLE_INSTANCE);
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = C9072U.f31702a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        C9072U.m12414c(this, sb2, 0);
        return sb2.toString();
    }
}
