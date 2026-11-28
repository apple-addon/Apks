package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f55806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?> f55807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f55808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f55809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f55810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f55811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f55812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f55813h;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements PrivilegedExceptionAction<Unsafe> {
        public static Unsafe a() throws Exception {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }

        @Override // java.security.PrivilegedExceptionAction
        public final /* bridge */ /* synthetic */ Unsafe run() throws Exception {
            return a();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends e {
        @Override // com.google.protobuf.R0.e
        public final void c(long j10, byte[] bArr, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.R0.e
        public final boolean d(long j10, Object obj) {
            if (R0.f55813h) {
                return R0.h(j10, obj) != 0;
            }
            return R0.i(j10, obj) != 0;
        }

        @Override // com.google.protobuf.R0.e
        public final byte e(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.R0.e
        public final byte f(long j10, Object obj) {
            return R0.f55813h ? R0.h(j10, obj) : R0.i(j10, obj);
        }

        @Override // com.google.protobuf.R0.e
        public final double g(long j10, Object obj) {
            return Double.longBitsToDouble(j(j10, obj));
        }

        @Override // com.google.protobuf.R0.e
        public final float h(long j10, Object obj) {
            return Float.intBitsToFloat(i(j10, obj));
        }

        @Override // com.google.protobuf.R0.e
        public final Object l(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // com.google.protobuf.R0.e
        public final void n(boolean z10, long j10, Object obj) {
            if (R0.f55813h) {
                R0.l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                R0.m(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.protobuf.R0.e
        public final void o(Object obj, long j10, byte b10) {
            if (R0.f55813h) {
                R0.l(obj, j10, b10);
            } else {
                R0.m(obj, j10, b10);
            }
        }

        @Override // com.google.protobuf.R0.e
        public final void p(Object obj, long j10, double d10) {
            s(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.protobuf.R0.e
        public final void q(Object obj, long j10, float f10) {
            r(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // com.google.protobuf.R0.e
        public final boolean v() {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends e {
        @Override // com.google.protobuf.R0.e
        public final void c(long j10, byte[] bArr, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.R0.e
        public final boolean d(long j10, Object obj) {
            if (R0.f55813h) {
                return R0.h(j10, obj) != 0;
            }
            return R0.i(j10, obj) != 0;
        }

        @Override // com.google.protobuf.R0.e
        public final byte e(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.R0.e
        public final byte f(long j10, Object obj) {
            return R0.f55813h ? R0.h(j10, obj) : R0.i(j10, obj);
        }

        @Override // com.google.protobuf.R0.e
        public final double g(long j10, Object obj) {
            return Double.longBitsToDouble(j(j10, obj));
        }

        @Override // com.google.protobuf.R0.e
        public final float h(long j10, Object obj) {
            return Float.intBitsToFloat(i(j10, obj));
        }

        @Override // com.google.protobuf.R0.e
        public final Object l(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // com.google.protobuf.R0.e
        public final void n(boolean z10, long j10, Object obj) {
            if (R0.f55813h) {
                R0.l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                R0.m(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.protobuf.R0.e
        public final void o(Object obj, long j10, byte b10) {
            if (R0.f55813h) {
                R0.l(obj, j10, b10);
            } else {
                R0.m(obj, j10, b10);
            }
        }

        @Override // com.google.protobuf.R0.e
        public final void p(Object obj, long j10, double d10) {
            s(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.protobuf.R0.e
        public final void q(Object obj, long j10, float f10) {
            r(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // com.google.protobuf.R0.e
        public final boolean v() {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends e {
        @Override // com.google.protobuf.R0.e
        public final void c(long j10, byte[] bArr, long j11, long j12) {
            this.f55814a.copyMemory((Object) null, j10, bArr, R0.f55811f + j11, j12);
        }

        @Override // com.google.protobuf.R0.e
        public final boolean d(long j10, Object obj) {
            return this.f55814a.getBoolean(obj, j10);
        }

        @Override // com.google.protobuf.R0.e
        public final byte e(long j10) {
            return this.f55814a.getByte(j10);
        }

        @Override // com.google.protobuf.R0.e
        public final byte f(long j10, Object obj) {
            return this.f55814a.getByte(obj, j10);
        }

        @Override // com.google.protobuf.R0.e
        public final double g(long j10, Object obj) {
            return this.f55814a.getDouble(obj, j10);
        }

        @Override // com.google.protobuf.R0.e
        public final float h(long j10, Object obj) {
            return this.f55814a.getFloat(obj, j10);
        }

        @Override // com.google.protobuf.R0.e
        public final Object l(Field field) {
            return k(this.f55814a.staticFieldOffset(field), this.f55814a.staticFieldBase(field));
        }

        @Override // com.google.protobuf.R0.e
        public final void n(boolean z10, long j10, Object obj) {
            this.f55814a.putBoolean(obj, j10, z10);
        }

        @Override // com.google.protobuf.R0.e
        public final void o(Object obj, long j10, byte b10) {
            this.f55814a.putByte(obj, j10, b10);
        }

        @Override // com.google.protobuf.R0.e
        public final void p(Object obj, long j10, double d10) {
            this.f55814a.putDouble(obj, j10, d10);
        }

        @Override // com.google.protobuf.R0.e
        public final void q(Object obj, long j10, float f10) {
            this.f55814a.putFloat(obj, j10, f10);
        }

        @Override // com.google.protobuf.R0.e
        public final boolean u() {
            if (!super.u()) {
                return false;
            }
            try {
                Class<?> cls = this.f55814a.getClass();
                Class cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th2) {
                R0.a(th2);
                return false;
            }
        }

        @Override // com.google.protobuf.R0.e
        public final boolean v() {
            Unsafe unsafe = this.f55814a;
            if (unsafe != null) {
                try {
                    Class<?> cls = unsafe.getClass();
                    cls.getMethod("objectFieldOffset", Field.class);
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getLong", Object.class, cls2);
                    if (R0.e() != null) {
                        try {
                            Class<?> cls3 = this.f55814a.getClass();
                            cls3.getMethod("getByte", cls2);
                            cls3.getMethod("putByte", cls2, Byte.TYPE);
                            cls3.getMethod("getInt", cls2);
                            cls3.getMethod("putInt", cls2, Integer.TYPE);
                            cls3.getMethod("getLong", cls2);
                            cls3.getMethod("putLong", cls2, cls2);
                            cls3.getMethod("copyMemory", cls2, cls2, cls2);
                            cls3.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                            return true;
                        } catch (Throwable th2) {
                            R0.a(th2);
                            return false;
                        }
                    }
                } catch (Throwable th3) {
                    R0.a(th3);
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Unsafe f55814a;

        public e(Unsafe unsafe) {
            this.f55814a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f55814a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f55814a.arrayIndexScale(cls);
        }

        public abstract void c(long j10, byte[] bArr, long j11, long j12);

        public abstract boolean d(long j10, Object obj);

        public abstract byte e(long j10);

        public abstract byte f(long j10, Object obj);

        public abstract double g(long j10, Object obj);

        public abstract float h(long j10, Object obj);

        public final int i(long j10, Object obj) {
            return this.f55814a.getInt(obj, j10);
        }

        public final long j(long j10, Object obj) {
            return this.f55814a.getLong(obj, j10);
        }

        public final Object k(long j10, Object obj) {
            return this.f55814a.getObject(obj, j10);
        }

        public abstract Object l(Field field);

        public final long m(Field field) {
            return this.f55814a.objectFieldOffset(field);
        }

        public abstract void n(boolean z10, long j10, Object obj);

        public abstract void o(Object obj, long j10, byte b10);

        public abstract void p(Object obj, long j10, double d10);

        public abstract void q(Object obj, long j10, float f10);

        public final void r(int i10, long j10, Object obj) {
            this.f55814a.putInt(obj, j10, i10);
        }

        public final void s(Object obj, long j10, long j11) {
            this.f55814a.putLong(obj, j10, j11);
        }

        public final void t(long j10, Object obj, Object obj2) {
            this.f55814a.putObject(obj, j10, obj2);
        }

        public boolean u() {
            Unsafe unsafe = this.f55814a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th2) {
                R0.a(th2);
                return false;
            }
        }

        public abstract boolean v();
    }

    static {
        Unsafe unsafeJ = j();
        f55806a = unsafeJ;
        f55807b = C4884e.f55849a;
        boolean zF = f(Long.TYPE);
        boolean zF2 = f(Integer.TYPE);
        e dVar = null;
        if (unsafeJ != null) {
            if (!C4884e.a()) {
                dVar = new d(unsafeJ);
            } else if (zF) {
                dVar = new c(unsafeJ);
            } else if (zF2) {
                dVar = new b(unsafeJ);
            }
        }
        f55808c = dVar;
        f55809d = dVar == null ? false : dVar.v();
        f55810e = dVar == null ? false : dVar.u();
        f55811f = c(byte[].class);
        c(boolean[].class);
        d(boolean[].class);
        c(int[].class);
        d(int[].class);
        c(long[].class);
        d(long[].class);
        c(float[].class);
        d(float[].class);
        c(double[].class);
        d(double[].class);
        c(Object[].class);
        d(Object[].class);
        Field fieldE = e();
        f55812g = (fieldE == null || dVar == null) ? -1L : dVar.m(fieldE);
        f55813h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th2) {
        Logger.getLogger(R0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    public static <T> T b(Class<T> cls) {
        try {
            return (T) f55806a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int c(Class<?> cls) {
        if (f55810e) {
            return f55808c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (f55810e) {
            f55808c.b(cls);
        }
    }

    public static Field e() {
        Field declaredField;
        Field declaredField2;
        if (C4884e.a()) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                declaredField2 = null;
            }
            if (declaredField2 != null) {
                return declaredField2;
            }
        }
        try {
            declaredField = Buffer.class.getDeclaredField("address");
        } catch (Throwable unused2) {
            declaredField = null;
        }
        if (declaredField == null || declaredField.getType() != Long.TYPE) {
            return null;
        }
        return declaredField;
    }

    public static boolean f(Class<?> cls) {
        if (!C4884e.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f55807b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static byte g(byte[] bArr, long j10) {
        return f55808c.f(f55811f + j10, bArr);
    }

    public static byte h(long j10, Object obj) {
        return (byte) ((f55808c.i((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    public static byte i(long j10, Object obj) {
        return (byte) ((f55808c.i((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(byte[] bArr, long j10, byte b10) {
        f55808c.o(bArr, f55811f + j10, b10);
    }

    public static void l(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = f55808c.i(j11, obj);
        int i11 = ((~((int) j10)) & 3) << 3;
        n(((255 & b10) << i11) | (i10 & (~(255 << i11))), j11, obj);
    }

    public static void m(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        n(((255 & b10) << i10) | (f55808c.i(j11, obj) & (~(255 << i10))), j11, obj);
    }

    public static void n(int i10, long j10, Object obj) {
        f55808c.r(i10, j10, obj);
    }

    public static void o(Object obj, long j10, long j11) {
        f55808c.s(obj, j10, j11);
    }

    public static void p(long j10, Object obj, Object obj2) {
        f55808c.t(j10, obj, obj2);
    }
}
