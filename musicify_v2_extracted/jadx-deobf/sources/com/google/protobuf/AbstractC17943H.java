package com.google.protobuf;

import com.google.android.exoplayer2.util.Log;
import com.google.protobuf.AbstractC17943H;
import com.google.protobuf.AbstractC17943H.a;
import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import p118F9.C1357c;

/* JADX INFO: renamed from: com.google.protobuf.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17943H<MessageType extends AbstractC17943H<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC17977b<MessageType, BuilderType> {

    /* JADX INFO: renamed from: c */
    public static final ConcurrentHashMap f57173c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public int f57174a = -1;

    /* JADX INFO: renamed from: b */
    public C17956N0 f57175b = C17956N0.f57269f;

    /* JADX INFO: renamed from: com.google.protobuf.H$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends AbstractC17943H<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC17977b.a<MessageType, BuilderType> {
        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17988g0 build() {
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public final InterfaceC17988g0 buildPartial() {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public final AbstractC17977b.a mo32334clone() {
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final /* bridge */ /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType() {
            return null;
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        public final AbstractC17977b.a internalMergeFrom(AbstractC17977b abstractC17977b) {
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
        public final AbstractC17977b.a mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone, reason: collision with other method in class */
        public final InterfaceC17988g0.a mo32334clone() {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: mergeFrom */
        public final AbstractC17977b.a mo32845mergeFrom(byte[] bArr, int i10, int i11, C18021x c18021x) throws C17951L {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public final Object mo32334clone() throws CloneNotSupportedException {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
        public final InterfaceC17988g0.a mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
        public final InterfaceC17988g0.a mo32845mergeFrom(byte[] bArr, int i10, int i11, C18021x c18021x) throws C17951L {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: mergeFrom */
        public final AbstractC17977b.a mo32844mergeFrom(byte[] bArr, int i10, int i11) throws C17951L {
            C18021x.m23992a();
            throw null;
        }

        @Override // com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
        public final InterfaceC17988g0.a mo32844mergeFrom(byte[] bArr, int i10, int i11) throws C17951L {
            C18021x.m23992a();
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.H$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<MessageType extends b<MessageType, BuilderType>, BuilderType> extends AbstractC17943H<MessageType, BuilderType> implements InterfaceC17990h0 {

        /* JADX INFO: renamed from: d */
        public C17935D<c> f57176d = C17935D.f57113d;

        @Override // com.google.protobuf.AbstractC17943H, com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC17988g0 getDefaultInstanceForType() {
            return (AbstractC17943H) m23240a();
        }

        @Override // com.google.protobuf.AbstractC17943H, com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public final InterfaceC17988g0.a newBuilderForType() {
            return (a) m23240a();
        }

        @Override // com.google.protobuf.AbstractC17943H, com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public final InterfaceC17988g0.a toBuilder() {
            ((a) m23240a()).getClass();
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.H$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements C17935D.c<c> {
        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            ((c) obj).getClass();
            return 0;
        }

        @Override // com.google.protobuf.C17935D.c
        public final int getNumber() {
            return 0;
        }

        @Override // com.google.protobuf.C17935D.c
        /* JADX INFO: renamed from: h */
        public final C17967T0.c mo23195h() {
            throw null;
        }

        @Override // com.google.protobuf.C17935D.c
        /* JADX INFO: renamed from: i */
        public final boolean mo23196i() {
            return false;
        }

        @Override // com.google.protobuf.C17935D.c
        /* JADX INFO: renamed from: j */
        public final C17967T0.b mo23197j() {
            return null;
        }

        @Override // com.google.protobuf.C17935D.c
        /* JADX INFO: renamed from: k */
        public final boolean mo23198k() {
            return false;
        }

        @Override // com.google.protobuf.C17935D.c
        /* JADX INFO: renamed from: l */
        public final InterfaceC17988g0.a mo23199l(InterfaceC17988g0.a aVar, InterfaceC17988g0 interfaceC17988g0) {
            ((a) aVar).getClass();
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.H$d */
    /* JADX INFO: compiled from: MusicApp */
    public static class d<ContainingType extends InterfaceC17988g0, Type> extends AbstractC18015u<ContainingType, Type> {
    }

    /* JADX INFO: renamed from: com.google.protobuf.H$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a */
        public final Class<?> f57177a;

        /* JADX INFO: renamed from: b */
        public final String f57178b;

        /* JADX INFO: renamed from: c */
        public final byte[] f57179c;

        public e(AbstractC17945I abstractC17945I) {
            Class<?> cls = abstractC17945I.getClass();
            this.f57177a = cls;
            this.f57178b = cls.getName();
            this.f57179c = abstractC17945I.toByteArray();
        }

        public Object readResolve() throws ObjectStreamException {
            Class<?> cls = this.f57177a;
            byte[] bArr = this.f57179c;
            String str = this.f57178b;
            try {
                try {
                    Field declaredField = cls.getDeclaredField("DEFAULT_INSTANCE");
                    declaredField.setAccessible(true);
                    return ((InterfaceC17988g0) declaredField.get(null)).newBuilderForType().mergeFrom(bArr).buildPartial();
                } catch (C17951L e10) {
                    throw new RuntimeException("Unable to understand proto buffer", e10);
                } catch (ClassNotFoundException e11) {
                    throw new RuntimeException("Unable to find proto buffer class: ".concat(str), e11);
                } catch (IllegalAccessException e12) {
                    throw new RuntimeException("Unable to call parsePartialFrom", e12);
                } catch (NoSuchFieldException e13) {
                    throw new RuntimeException("Unable to find defaultInstance in ".concat(str), e13);
                } catch (SecurityException e14) {
                    throw new RuntimeException("Unable to call defaultInstance in ".concat(str), e14);
                }
            } catch (C17951L e15) {
                throw new RuntimeException("Unable to understand proto buffer", e15);
            } catch (ClassNotFoundException e16) {
                throw new RuntimeException("Unable to find proto buffer class: ".concat(str), e16);
            } catch (IllegalAccessException e17) {
                throw new RuntimeException("Unable to call parsePartialFrom", e17);
            } catch (NoSuchFieldException unused) {
                Field declaredField2 = cls.getDeclaredField("defaultInstance");
                declaredField2.setAccessible(true);
                return ((InterfaceC17988g0) declaredField2.get(null)).newBuilderForType().mergeFrom(bArr).buildPartial();
            } catch (SecurityException e18) {
                throw new RuntimeException("Unable to call DEFAULT_INSTANCE in ".concat(str), e18);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static <T extends AbstractC17943H<?, ?>> T m23238b(Class<T> cls) {
        ConcurrentHashMap concurrentHashMap = f57173c;
        T t9 = (T) concurrentHashMap.get(cls);
        if (t9 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t9 = (T) concurrentHashMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (t9 != null) {
            return t9;
        }
        T t10 = (T) ((AbstractC17943H) C17963R0.m23341b(cls)).m23240a();
        if (t10 == null) {
            throw new IllegalStateException();
        }
        concurrentHashMap.put(cls, t10);
        return t10;
    }

    /* JADX INFO: renamed from: c */
    public static Object m23239c(Method method, InterfaceC17988g0 interfaceC17988g0, Object... objArr) {
        try {
            return method.invoke(interfaceC17988g0, objArr);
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

    /* JADX INFO: renamed from: a */
    public abstract Object m23240a();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C18018v0 c18018v0 = C18018v0.f57972c;
        c18018v0.getClass();
        return c18018v0.m23991a(getClass()).mo23093i(this, (AbstractC17943H) obj);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public InterfaceC17988g0 getDefaultInstanceForType() {
        return (AbstractC17943H) m23240a();
    }

    @Override // com.google.protobuf.AbstractC17977b
    public final int getMemoizedSerializedSize() {
        return this.f57174a & Log.LOG_LEVEL_OFF;
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public final InterfaceC18012s0<MessageType> getParserForType() {
        return (InterfaceC18012s0) m23240a();
    }

    @Override // com.google.protobuf.AbstractC17977b
    public final int getSerializedSize(InterfaceC17930A0 interfaceC17930A0) {
        int iMo23090f;
        int iMo23090f2;
        if ((this.f57174a & Integer.MIN_VALUE) != 0) {
            if (interfaceC17930A0 == null) {
                C18018v0 c18018v0 = C18018v0.f57972c;
                c18018v0.getClass();
                iMo23090f2 = c18018v0.m23991a(getClass()).mo23090f(this);
            } else {
                iMo23090f2 = interfaceC17930A0.mo23090f(this);
            }
            if (iMo23090f2 >= 0) {
                return iMo23090f2;
            }
            throw new IllegalStateException(C1357c.m2282a(iMo23090f2, "serialized size must be non-negative, was "));
        }
        if (getMemoizedSerializedSize() != Integer.MAX_VALUE) {
            return getMemoizedSerializedSize();
        }
        if (interfaceC17930A0 == null) {
            C18018v0 c18018v1 = C18018v0.f57972c;
            c18018v1.getClass();
            iMo23090f = c18018v1.m23991a(getClass()).mo23090f(this);
        } else {
            iMo23090f = interfaceC17930A0.mo23090f(this);
        }
        setMemoizedSerializedSize(iMo23090f);
        return iMo23090f;
    }

    public final int hashCode() {
        if ((this.f57174a & Integer.MIN_VALUE) != 0) {
            C18018v0 c18018v0 = C18018v0.f57972c;
            c18018v0.getClass();
            return c18018v0.m23991a(getClass()).mo23092h(this);
        }
        if (this.memoizedHashCode == 0) {
            C18018v0 c18018v1 = C18018v0.f57972c;
            c18018v1.getClass();
            this.memoizedHashCode = c18018v1.m23991a(getClass()).mo23092h(this);
        }
        return this.memoizedHashCode;
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
        byte bByteValue = ((Byte) m23240a()).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        C18018v0 c18018v0 = C18018v0.f57972c;
        c18018v0.getClass();
        boolean zMo23087c = c18018v0.m23991a(getClass()).mo23087c(this);
        m23240a();
        return zMo23087c;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public InterfaceC17988g0.a newBuilderForType() {
        return (a) m23240a();
    }

    @Override // com.google.protobuf.AbstractC17977b
    public final void setMemoizedSerializedSize(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(C1357c.m2282a(i10, "serialized size must be non-negative, was "));
        }
        this.f57174a = (i10 & Log.LOG_LEVEL_OFF) | (this.f57174a & Integer.MIN_VALUE);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public InterfaceC17988g0.a toBuilder() {
        ((a) m23240a()).getClass();
        throw null;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = C17992i0.f57368a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        C17992i0.m23511c(this, sb2, 0);
        return sb2.toString();
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public final void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        C18018v0 c18018v0 = C18018v0.f57972c;
        c18018v0.getClass();
        InterfaceC17930A0 interfaceC17930A0M23991a = c18018v0.m23991a(getClass());
        C17997l c17997l = abstractC17995k.f57375a;
        if (c17997l == null) {
            c17997l = new C17997l(abstractC17995k);
        }
        interfaceC17930A0M23991a.mo23089e(this, c17997l);
    }

    @Override // com.google.protobuf.InterfaceC17988g0
    public final int getSerializedSize() {
        return getSerializedSize(null);
    }
}
