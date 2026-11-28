package androidx.glance.appwidget.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f31360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?> f31361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f31362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f31363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f31364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f31365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f31366g;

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
        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final boolean c(long j10, Object obj) {
            if (p0.f31366g) {
                return p0.h(j10, obj) != 0;
            }
            return p0.i(j10, obj) != 0;
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final byte d(long j10, Object obj) {
            return p0.f31366g ? p0.h(j10, obj) : p0.i(j10, obj);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final double e(long j10, Object obj) {
            return Double.longBitsToDouble(h(j10, obj));
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final float f(long j10, Object obj) {
            return Float.intBitsToFloat(g(j10, obj));
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void k(boolean z10, long j10, Object obj) {
            if (p0.f31366g) {
                p0.l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                p0.m(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void l(Object obj, long j10, byte b10) {
            if (p0.f31366g) {
                p0.l(obj, j10, b10);
            } else {
                p0.m(obj, j10, b10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void m(Object obj, long j10, double d10) {
            p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void n(Object obj, long j10, float f10) {
            o(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final boolean s() {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends e {
        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final boolean c(long j10, Object obj) {
            if (p0.f31366g) {
                return p0.h(j10, obj) != 0;
            }
            return p0.i(j10, obj) != 0;
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final byte d(long j10, Object obj) {
            return p0.f31366g ? p0.h(j10, obj) : p0.i(j10, obj);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final double e(long j10, Object obj) {
            return Double.longBitsToDouble(h(j10, obj));
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final float f(long j10, Object obj) {
            return Float.intBitsToFloat(g(j10, obj));
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void k(boolean z10, long j10, Object obj) {
            if (p0.f31366g) {
                p0.l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                p0.m(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void l(Object obj, long j10, byte b10) {
            if (p0.f31366g) {
                p0.l(obj, j10, b10);
            } else {
                p0.m(obj, j10, b10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void m(Object obj, long j10, double d10) {
            p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void n(Object obj, long j10, float f10) {
            o(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final boolean s() {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends e {
        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final boolean c(long j10, Object obj) {
            return this.f31367a.getBoolean(obj, j10);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final byte d(long j10, Object obj) {
            return this.f31367a.getByte(obj, j10);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final double e(long j10, Object obj) {
            return this.f31367a.getDouble(obj, j10);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final float f(long j10, Object obj) {
            return this.f31367a.getFloat(obj, j10);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void k(boolean z10, long j10, Object obj) {
            this.f31367a.putBoolean(obj, j10, z10);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void l(Object obj, long j10, byte b10) {
            this.f31367a.putByte(obj, j10, b10);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void m(Object obj, long j10, double d10) {
            this.f31367a.putDouble(obj, j10, d10);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final void n(Object obj, long j10, float f10) {
            this.f31367a.putFloat(obj, j10, f10);
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final boolean r() {
            if (!super.r()) {
                return false;
            }
            try {
                Class<?> cls = this.f31367a.getClass();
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
                p0.a(th2);
                return false;
            }
        }

        @Override // androidx.glance.appwidget.protobuf.p0.e
        public final boolean s() {
            Unsafe unsafe = this.f31367a;
            if (unsafe != null) {
                try {
                    Class<?> cls = unsafe.getClass();
                    cls.getMethod("objectFieldOffset", Field.class);
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getLong", Object.class, cls2);
                    if (p0.e() != null) {
                        try {
                            Class<?> cls3 = this.f31367a.getClass();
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
                            p0.a(th2);
                            return false;
                        }
                    }
                } catch (Throwable th3) {
                    p0.a(th3);
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Unsafe f31367a;

        public e(Unsafe unsafe) {
            this.f31367a = unsafe;
        }

        public final int a(Class<?> cls) {
            return this.f31367a.arrayBaseOffset(cls);
        }

        public final int b(Class<?> cls) {
            return this.f31367a.arrayIndexScale(cls);
        }

        public abstract boolean c(long j10, Object obj);

        public abstract byte d(long j10, Object obj);

        public abstract double e(long j10, Object obj);

        public abstract float f(long j10, Object obj);

        public final int g(long j10, Object obj) {
            return this.f31367a.getInt(obj, j10);
        }

        public final long h(long j10, Object obj) {
            return this.f31367a.getLong(obj, j10);
        }

        public final Object i(long j10, Object obj) {
            return this.f31367a.getObject(obj, j10);
        }

        public final long j(Field field) {
            return this.f31367a.objectFieldOffset(field);
        }

        public abstract void k(boolean z10, long j10, Object obj);

        public abstract void l(Object obj, long j10, byte b10);

        public abstract void m(Object obj, long j10, double d10);

        public abstract void n(Object obj, long j10, float f10);

        public final void o(int i10, long j10, Object obj) {
            this.f31367a.putInt(obj, j10, i10);
        }

        public final void p(Object obj, long j10, long j11) {
            this.f31367a.putLong(obj, j10, j11);
        }

        public final void q(long j10, Object obj, Object obj2) {
            this.f31367a.putObject(obj, j10, obj2);
        }

        public boolean r() {
            Unsafe unsafe = this.f31367a;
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
                p0.a(th2);
                return false;
            }
        }

        public abstract boolean s();
    }

    static {
        Unsafe unsafeJ = j();
        f31360a = unsafeJ;
        f31361b = C2881d.f31263a;
        boolean zF = f(Long.TYPE);
        boolean zF2 = f(Integer.TYPE);
        e dVar = null;
        if (unsafeJ != null) {
            if (!C2881d.a()) {
                dVar = new d(unsafeJ);
            } else if (zF) {
                dVar = new c(unsafeJ);
            } else if (zF2) {
                dVar = new b(unsafeJ);
            }
        }
        f31362c = dVar;
        f31363d = dVar == null ? false : dVar.s();
        f31364e = dVar == null ? false : dVar.r();
        f31365f = c(byte[].class);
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
        if (fieldE != null && dVar != null) {
            dVar.j(fieldE);
        }
        f31366g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Throwable th2) {
        Logger.getLogger(p0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    public static <T> T b(Class<T> cls) {
        try {
            return (T) f31360a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int c(Class<?> cls) {
        if (f31364e) {
            return f31362c.a(cls);
        }
        return -1;
    }

    public static void d(Class cls) {
        if (f31364e) {
            f31362c.b(cls);
        }
    }

    public static Field e() {
        Field declaredField;
        Field declaredField2;
        if (C2881d.a()) {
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
        if (!C2881d.a()) {
            return false;
        }
        try {
            Class<?> cls2 = f31361b;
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
        return f31362c.d(f31365f + j10, bArr);
    }

    public static byte h(long j10, Object obj) {
        return (byte) ((f31362c.g((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    public static byte i(long j10, Object obj) {
        return (byte) ((f31362c.g((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    public static Unsafe j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void k(byte[] bArr, long j10, byte b10) {
        f31362c.l(bArr, f31365f + j10, b10);
    }

    public static void l(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iG = f31362c.g(j11, obj);
        int i10 = ((~((int) j10)) & 3) << 3;
        n(((255 & b10) << i10) | (iG & (~(255 << i10))), j11, obj);
    }

    public static void m(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        n(((255 & b10) << i10) | (f31362c.g(j11, obj) & (~(255 << i10))), j11, obj);
    }

    public static void n(int i10, long j10, Object obj) {
        f31362c.o(i10, j10, obj);
    }

    public static void o(Object obj, long j10, long j11) {
        f31362c.p(obj, j10, j11);
    }

    public static void p(long j10, Object obj, Object obj2) {
        f31362c.q(j10, obj, obj2);
    }
}
