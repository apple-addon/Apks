package com.google.crypto.tink.shaded.protobuf;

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
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f55508a = Logger.getLogger(p0.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Unsafe f55509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class<?> f55510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f55511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f55512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f55513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f55514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f55515h;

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
        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final boolean c(long j10, Object obj) {
            if (p0.f55515h) {
                return p0.g(j10, obj) != 0;
            }
            return p0.h(j10, obj) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final byte d(long j10, Object obj) {
            return p0.f55515h ? p0.g(j10, obj) : p0.h(j10, obj);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final double e(long j10, Object obj) {
            return Double.longBitsToDouble(h(j10, obj));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final float f(long j10, Object obj) {
            return Float.intBitsToFloat(g(j10, obj));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void k(boolean z10, long j10, Object obj) {
            if (p0.f55515h) {
                p0.k(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                p0.l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void l(Object obj, long j10, byte b10) {
            if (p0.f55515h) {
                p0.k(obj, j10, b10);
            } else {
                p0.l(obj, j10, b10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void m(Object obj, long j10, double d10) {
            p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void n(Object obj, long j10, float f10) {
            o(Float.floatToIntBits(f10), j10, obj);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends e {
        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final boolean c(long j10, Object obj) {
            if (p0.f55515h) {
                return p0.g(j10, obj) != 0;
            }
            return p0.h(j10, obj) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final byte d(long j10, Object obj) {
            return p0.f55515h ? p0.g(j10, obj) : p0.h(j10, obj);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final double e(long j10, Object obj) {
            return Double.longBitsToDouble(h(j10, obj));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final float f(long j10, Object obj) {
            return Float.intBitsToFloat(g(j10, obj));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void k(boolean z10, long j10, Object obj) {
            if (p0.f55515h) {
                p0.k(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                p0.l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void l(Object obj, long j10, byte b10) {
            if (p0.f55515h) {
                p0.k(obj, j10, b10);
            } else {
                p0.l(obj, j10, b10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void m(Object obj, long j10, double d10) {
            p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void n(Object obj, long j10, float f10) {
            o(Float.floatToIntBits(f10), j10, obj);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends e {
        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final boolean c(long j10, Object obj) {
            return this.f55516a.getBoolean(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final byte d(long j10, Object obj) {
            return this.f55516a.getByte(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final double e(long j10, Object obj) {
            return this.f55516a.getDouble(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final float f(long j10, Object obj) {
            return this.f55516a.getFloat(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void k(boolean z10, long j10, Object obj) {
            this.f55516a.putBoolean(obj, j10, z10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void l(Object obj, long j10, byte b10) {
            this.f55516a.putByte(obj, j10, b10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void m(Object obj, long j10, double d10) {
            this.f55516a.putDouble(obj, j10, d10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.p0.e
        public final void n(Object obj, long j10, float f10) {
            this.f55516a.putFloat(obj, j10, f10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Unsafe f55516a;

        public e(Unsafe unsafe) {
            this.f55516a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f55516a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f55516a.arrayIndexScale(cls);
        }

        public abstract boolean c(long j10, Object obj);

        public abstract byte d(long j10, Object obj);

        public abstract double e(long j10, Object obj);

        public abstract float f(long j10, Object obj);

        public final int g(long j10, Object obj) {
            return this.f55516a.getInt(obj, j10);
        }

        public final long h(long j10, Object obj) {
            return this.f55516a.getLong(obj, j10);
        }

        public final Object i(long j10, Object obj) {
            return this.f55516a.getObject(obj, j10);
        }

        public final long j(Field field) {
            return this.f55516a.objectFieldOffset(field);
        }

        public abstract void k(boolean z10, long j10, Object obj);

        public abstract void l(Object obj, long j10, byte b10);

        public abstract void m(Object obj, long j10, double d10);

        public abstract void n(Object obj, long j10, float f10);

        public final void o(int i10, long j10, Object obj) {
            this.f55516a.putInt(obj, j10, i10);
        }

        public final void p(Object obj, long j10, long j11) {
            this.f55516a.putLong(obj, j10, j11);
        }

        public final void q(long j10, Object obj, Object obj2) {
            this.f55516a.putObject(obj, j10, obj2);
        }
    }

    static {
        boolean z10;
        boolean z11;
        e eVar;
        Unsafe unsafeI = i();
        f55509b = unsafeI;
        f55510c = C4853d.f55423a;
        Class cls = Long.TYPE;
        boolean zE = e(cls);
        Class cls2 = Integer.TYPE;
        boolean zE2 = e(cls2);
        e dVar = null;
        if (unsafeI != null) {
            if (!C4853d.a()) {
                dVar = new d(unsafeI);
            } else if (zE) {
                dVar = new c(unsafeI);
            } else if (zE2) {
                dVar = new b(unsafeI);
            }
        }
        f55511d = dVar;
        Class cls3 = Byte.TYPE;
        if (unsafeI == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls4 = unsafeI.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("getLong", Object.class, cls);
                if (d() == null) {
                    z10 = false;
                } else {
                    if (!C4853d.a()) {
                        cls4.getMethod("getByte", cls);
                        cls4.getMethod("putByte", cls, cls3);
                        cls4.getMethod("getInt", cls);
                        cls4.getMethod("putInt", cls, cls2);
                        cls4.getMethod("getLong", cls);
                        cls4.getMethod("putLong", cls, cls);
                        cls4.getMethod("copyMemory", cls, cls, cls);
                        cls4.getMethod("copyMemory", Object.class, cls, Object.class, cls, cls);
                    }
                    z10 = true;
                }
            } catch (Throwable th2) {
                f55508a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
            }
        }
        f55512e = z10;
        Unsafe unsafe = f55509b;
        if (unsafe == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls5 = unsafe.getClass();
                cls5.getMethod("objectFieldOffset", Field.class);
                cls5.getMethod("arrayBaseOffset", Class.class);
                cls5.getMethod("arrayIndexScale", Class.class);
                cls5.getMethod("getInt", Object.class, cls);
                cls5.getMethod("putInt", Object.class, cls, cls2);
                cls5.getMethod("getLong", Object.class, cls);
                cls5.getMethod("putLong", Object.class, cls, cls);
                cls5.getMethod("getObject", Object.class, cls);
                cls5.getMethod("putObject", Object.class, cls, Object.class);
                if (!C4853d.a()) {
                    cls5.getMethod("getByte", Object.class, cls);
                    cls5.getMethod("putByte", Object.class, cls, cls3);
                    cls5.getMethod("getBoolean", Object.class, cls);
                    cls5.getMethod("putBoolean", Object.class, cls, Boolean.TYPE);
                    cls5.getMethod("getFloat", Object.class, cls);
                    cls5.getMethod("putFloat", Object.class, cls, Float.TYPE);
                    cls5.getMethod("getDouble", Object.class, cls);
                    cls5.getMethod("putDouble", Object.class, cls, Double.TYPE);
                }
                z11 = true;
            } catch (Throwable th3) {
                f55508a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th3);
                z11 = false;
            }
        }
        f55513f = z11;
        f55514g = b(byte[].class);
        b(boolean[].class);
        c(boolean[].class);
        b(int[].class);
        c(int[].class);
        b(long[].class);
        c(long[].class);
        b(float[].class);
        c(float[].class);
        b(double[].class);
        c(double[].class);
        b(Object[].class);
        c(Object[].class);
        Field fieldD = d();
        if (fieldD != null && (eVar = f55511d) != null) {
            eVar.j(fieldD);
        }
        f55515h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static <T> T a(Class<T> cls) {
        try {
            return (T) f55509b.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int b(Class<?> cls) {
        if (f55513f) {
            return f55511d.a(cls);
        }
        return -1;
    }

    public static void c(Class cls) {
        if (f55513f) {
            f55511d.b(cls);
        }
    }

    public static Field d() {
        Field declaredField;
        Field declaredField2;
        if (C4853d.a()) {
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

    public static boolean e(Class<?> cls) {
        if (!C4853d.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f55510c;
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

    public static byte f(byte[] bArr, long j10) {
        return f55511d.d(f55514g + j10, bArr);
    }

    public static byte g(long j10, Object obj) {
        return (byte) ((f55511d.g((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    public static byte h(long j10, Object obj) {
        return (byte) ((f55511d.g((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    public static Unsafe i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void j(byte[] bArr, long j10, byte b10) {
        f55511d.l(bArr, f55514g + j10, b10);
    }

    public static void k(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iG = f55511d.g(j11, obj);
        int i10 = ((~((int) j10)) & 3) << 3;
        m(((255 & b10) << i10) | (iG & (~(255 << i10))), j11, obj);
    }

    public static void l(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        m(((255 & b10) << i10) | (f55511d.g(j11, obj) & (~(255 << i10))), j11, obj);
    }

    public static void m(int i10, long j10, Object obj) {
        f55511d.o(i10, j10, obj);
    }

    public static void n(Object obj, long j10, long j11) {
        f55511d.p(obj, j10, j11);
    }

    public static void o(long j10, Object obj, Object obj2) {
        f55511d.q(j10, obj, obj2);
    }
}
