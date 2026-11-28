package com.google.protobuf;

import com.google.android.exoplayer2.util.Log;
import com.google.protobuf.H;
import com.google.protobuf.H.a;
import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class H<MessageType extends H<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC4878b<MessageType, BuilderType> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f55696c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55697a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public N0 f55698b = N0.f55791f;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<MessageType extends H<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC4878b.a<MessageType, BuilderType> {
        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4889g0 build() {
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public final InterfaceC4889g0 buildPartial() {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public final AbstractC4878b.a mo29clone() {
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final /* bridge */ /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType() {
            return null;
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        public final AbstractC4878b.a internalMergeFrom(AbstractC4878b abstractC4878b) {
            throw null;
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public final AbstractC4878b.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone, reason: collision with other method in class */
        public final InterfaceC4889g0.a mo29clone() {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public final AbstractC4878b.a mo542mergeFrom(byte[] bArr, int i10, int i11, C4919x c4919x) throws L {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public final Object mo29clone() throws CloneNotSupportedException {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public final InterfaceC4889g0.a mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
        public final InterfaceC4889g0.a mo542mergeFrom(byte[] bArr, int i10, int i11, C4919x c4919x) throws L {
            throw null;
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom */
        public final AbstractC4878b.a mo541mergeFrom(byte[] bArr, int i10, int i11) throws L {
            C4919x.a();
            throw null;
        }

        @Override // com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: mergeFrom, reason: collision with other method in class */
        public final InterfaceC4889g0.a mo541mergeFrom(byte[] bArr, int i10, int i11) throws L {
            C4919x.a();
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b<MessageType extends b<MessageType, BuilderType>, BuilderType> extends H<MessageType, BuilderType> implements InterfaceC4891h0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public D<c> f55699d = D.f55636d;

        @Override // com.google.protobuf.H, com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final InterfaceC4889g0 getDefaultInstanceForType() {
            return (H) a();
        }

        @Override // com.google.protobuf.H, com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a newBuilderForType() {
            return (a) a();
        }

        @Override // com.google.protobuf.H, com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public final InterfaceC4889g0.a toBuilder() {
            ((a) a()).getClass();
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements D.c<c> {
        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            ((c) obj).getClass();
            return 0;
        }

        @Override // com.google.protobuf.D.c
        public final int getNumber() {
            return 0;
        }

        @Override // com.google.protobuf.D.c
        public final T0.c h() {
            throw null;
        }

        @Override // com.google.protobuf.D.c
        public final boolean i() {
            return false;
        }

        @Override // com.google.protobuf.D.c
        public final T0.b j() {
            return null;
        }

        @Override // com.google.protobuf.D.c
        public final boolean k() {
            return false;
        }

        @Override // com.google.protobuf.D.c
        public final InterfaceC4889g0.a l(InterfaceC4889g0.a aVar, InterfaceC4889g0 interfaceC4889g0) {
            ((a) aVar).getClass();
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d<ContainingType extends InterfaceC4889g0, Type> extends AbstractC4915u<ContainingType, Type> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f55700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f55701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f55702c;

        public e(I i10) {
            Class<?> cls = i10.getClass();
            this.f55700a = cls;
            this.f55701b = cls.getName();
            this.f55702c = i10.toByteArray();
        }

        public Object readResolve() throws ObjectStreamException {
            Class<?> cls = this.f55700a;
            byte[] bArr = this.f55702c;
            String str = this.f55701b;
            try {
                try {
                    Field declaredField = cls.getDeclaredField("DEFAULT_INSTANCE");
                    declaredField.setAccessible(true);
                    return ((InterfaceC4889g0) declaredField.get(null)).newBuilderForType().mergeFrom(bArr).buildPartial();
                } catch (L e10) {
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
            } catch (L e15) {
                throw new RuntimeException("Unable to understand proto buffer", e15);
            } catch (ClassNotFoundException e16) {
                throw new RuntimeException("Unable to find proto buffer class: ".concat(str), e16);
            } catch (IllegalAccessException e17) {
                throw new RuntimeException("Unable to call parsePartialFrom", e17);
            } catch (NoSuchFieldException unused) {
                Field declaredField2 = cls.getDeclaredField("defaultInstance");
                declaredField2.setAccessible(true);
                return ((InterfaceC4889g0) declaredField2.get(null)).newBuilderForType().mergeFrom(bArr).buildPartial();
            } catch (SecurityException e18) {
                throw new RuntimeException("Unable to call DEFAULT_INSTANCE in ".concat(str), e18);
            }
        }
    }

    public static <T extends H<?, ?>> T b(Class<T> cls) {
        ConcurrentHashMap concurrentHashMap = f55696c;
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
        T t10 = (T) ((H) R0.b(cls)).a();
        if (t10 == null) {
            throw new IllegalStateException();
        }
        concurrentHashMap.put(cls, t10);
        return t10;
    }

    public static Object c(Method method, InterfaceC4889g0 interfaceC4889g0, Object... objArr) {
        try {
            return method.invoke(interfaceC4889g0, objArr);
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

    public abstract Object a();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        v0 v0Var = v0.f56475c;
        v0Var.getClass();
        return v0Var.a(getClass()).i(this, (H) obj);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public InterfaceC4889g0 getDefaultInstanceForType() {
        return (H) a();
    }

    @Override // com.google.protobuf.AbstractC4878b
    public final int getMemoizedSerializedSize() {
        return this.f55697a & Log.LOG_LEVEL_OFF;
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final InterfaceC4912s0<MessageType> getParserForType() {
        return (InterfaceC4912s0) a();
    }

    @Override // com.google.protobuf.AbstractC4878b
    public final int getSerializedSize(A0 a10) {
        int iF;
        int iF2;
        if ((this.f55697a & Integer.MIN_VALUE) != 0) {
            if (a10 == null) {
                v0 v0Var = v0.f56475c;
                v0Var.getClass();
                iF2 = v0Var.a(getClass()).f(this);
            } else {
                iF2 = a10.f(this);
            }
            if (iF2 >= 0) {
                return iF2;
            }
            throw new IllegalStateException(F9.c.a(iF2, "serialized size must be non-negative, was "));
        }
        if (getMemoizedSerializedSize() != Integer.MAX_VALUE) {
            return getMemoizedSerializedSize();
        }
        if (a10 == null) {
            v0 v0Var2 = v0.f56475c;
            v0Var2.getClass();
            iF = v0Var2.a(getClass()).f(this);
        } else {
            iF = a10.f(this);
        }
        setMemoizedSerializedSize(iF);
        return iF;
    }

    public final int hashCode() {
        if ((this.f55697a & Integer.MIN_VALUE) != 0) {
            v0 v0Var = v0.f56475c;
            v0Var.getClass();
            return v0Var.a(getClass()).h(this);
        }
        if (this.memoizedHashCode == 0) {
            v0 v0Var2 = v0.f56475c;
            v0Var2.getClass();
            this.memoizedHashCode = v0Var2.a(getClass()).h(this);
        }
        return this.memoizedHashCode;
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
        byte bByteValue = ((Byte) a()).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        v0 v0Var = v0.f56475c;
        v0Var.getClass();
        boolean zC = v0Var.a(getClass()).c(this);
        a();
        return zC;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public InterfaceC4889g0.a newBuilderForType() {
        return (a) a();
    }

    @Override // com.google.protobuf.AbstractC4878b
    public final void setMemoizedSerializedSize(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(F9.c.a(i10, "serialized size must be non-negative, was "));
        }
        this.f55697a = (i10 & Log.LOG_LEVEL_OFF) | (this.f55697a & Integer.MIN_VALUE);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public InterfaceC4889g0.a toBuilder() {
        ((a) a()).getClass();
        throw null;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = C4893i0.f55888a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("# ");
        sb2.append(string);
        C4893i0.c(this, sb2, 0);
        return sb2.toString();
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        v0 v0Var = v0.f56475c;
        v0Var.getClass();
        A0 a0A = v0Var.a(getClass());
        C4898l c4898l = abstractC4896k.f55895a;
        if (c4898l == null) {
            c4898l = new C4898l(abstractC4896k);
        }
        a0A.e(this, c4898l);
    }

    @Override // com.google.protobuf.InterfaceC4889g0
    public final int getSerializedSize() {
        return getSerializedSize(null);
    }
}
