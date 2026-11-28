package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8945o0 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f31196a;

    /* JADX INFO: renamed from: b */
    public static final Class<?> f31197b;

    /* JADX INFO: renamed from: c */
    public static final e f31198c;

    /* JADX INFO: renamed from: d */
    public static final boolean f31199d;

    /* JADX INFO: renamed from: e */
    public static final boolean f31200e;

    /* JADX INFO: renamed from: f */
    public static final long f31201f;

    /* JADX INFO: renamed from: g */
    public static final boolean f31202g;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements PrivilegedExceptionAction<Unsafe> {
        /* JADX INFO: renamed from: a */
        public static Unsafe m12019a() throws Exception {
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
            return m12019a();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends e {
        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: c */
        public final boolean mo12020c(long j10, Object obj) {
            return C8945o0.f31202g ? C8945o0.m12005b(j10, obj) : C8945o0.m12006c(j10, obj);
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: d */
        public final double mo12021d(long j10, Object obj) {
            return Double.longBitsToDouble(m12032g(j10, obj));
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: e */
        public final float mo12022e(long j10, Object obj) {
            return Float.intBitsToFloat(m12031f(j10, obj));
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: j */
        public final void mo12023j(boolean z10, long j10, Object obj) {
            if (C8945o0.f31202g) {
                C8945o0.m12014k(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                C8945o0.m12015l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: k */
        public final void mo12024k(Object obj, long j10, byte b10) {
            if (C8945o0.f31202g) {
                C8945o0.m12014k(obj, j10, b10);
            } else {
                C8945o0.m12015l(obj, j10, b10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: l */
        public final void mo12025l(Object obj, long j10, double d10) {
            m12036o(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: m */
        public final void mo12026m(Object obj, long j10, float f10) {
            m12035n(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: r */
        public final boolean mo12027r() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends e {
        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: c */
        public final boolean mo12020c(long j10, Object obj) {
            return C8945o0.f31202g ? C8945o0.m12005b(j10, obj) : C8945o0.m12006c(j10, obj);
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: d */
        public final double mo12021d(long j10, Object obj) {
            return Double.longBitsToDouble(m12032g(j10, obj));
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: e */
        public final float mo12022e(long j10, Object obj) {
            return Float.intBitsToFloat(m12031f(j10, obj));
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: j */
        public final void mo12023j(boolean z10, long j10, Object obj) {
            if (C8945o0.f31202g) {
                C8945o0.m12014k(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                C8945o0.m12015l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: k */
        public final void mo12024k(Object obj, long j10, byte b10) {
            if (C8945o0.f31202g) {
                C8945o0.m12014k(obj, j10, b10);
            } else {
                C8945o0.m12015l(obj, j10, b10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: l */
        public final void mo12025l(Object obj, long j10, double d10) {
            m12036o(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: m */
        public final void mo12026m(Object obj, long j10, float f10) {
            m12035n(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: r */
        public final boolean mo12027r() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends e {
        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: c */
        public final boolean mo12020c(long j10, Object obj) {
            return this.f31203a.getBoolean(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: d */
        public final double mo12021d(long j10, Object obj) {
            return this.f31203a.getDouble(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: e */
        public final float mo12022e(long j10, Object obj) {
            return this.f31203a.getFloat(obj, j10);
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: j */
        public final void mo12023j(boolean z10, long j10, Object obj) {
            this.f31203a.putBoolean(obj, j10, z10);
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: k */
        public final void mo12024k(Object obj, long j10, byte b10) {
            this.f31203a.putByte(obj, j10, b10);
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: l */
        public final void mo12025l(Object obj, long j10, double d10) {
            this.f31203a.putDouble(obj, j10, d10);
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: m */
        public final void mo12026m(Object obj, long j10, float f10) {
            this.f31203a.putFloat(obj, j10, f10);
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: q */
        public final boolean mo12028q() {
            if (!super.mo12028q()) {
                return false;
            }
            try {
                Class<?> cls = this.f31203a.getClass();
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
                C8945o0.m12004a(th2);
                return false;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.C8945o0.e
        /* JADX INFO: renamed from: r */
        public final boolean mo12027r() {
            Unsafe unsafe = this.f31203a;
            if (unsafe != null) {
                try {
                    Class<?> cls = unsafe.getClass();
                    cls.getMethod("objectFieldOffset", Field.class);
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getLong", Object.class, cls2);
                    if (C8945o0.m12010g() != null) {
                        try {
                            Class<?> cls3 = this.f31203a.getClass();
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
                            C8945o0.m12004a(th2);
                            return false;
                        }
                    }
                } catch (Throwable th3) {
                    C8945o0.m12004a(th3);
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.o0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {

        /* JADX INFO: renamed from: a */
        public final Unsafe f31203a;

        public e(Unsafe unsafe) {
            this.f31203a = unsafe;
        }

        /* JADX INFO: renamed from: a */
        public final int m12029a(Class<?> cls) {
            return this.f31203a.arrayBaseOffset(cls);
        }

        /* JADX INFO: renamed from: b */
        public final int m12030b(Class<?> cls) {
            return this.f31203a.arrayIndexScale(cls);
        }

        /* JADX INFO: renamed from: c */
        public abstract boolean mo12020c(long j10, Object obj);

        /* JADX INFO: renamed from: d */
        public abstract double mo12021d(long j10, Object obj);

        /* JADX INFO: renamed from: e */
        public abstract float mo12022e(long j10, Object obj);

        /* JADX INFO: renamed from: f */
        public final int m12031f(long j10, Object obj) {
            return this.f31203a.getInt(obj, j10);
        }

        /* JADX INFO: renamed from: g */
        public final long m12032g(long j10, Object obj) {
            return this.f31203a.getLong(obj, j10);
        }

        /* JADX INFO: renamed from: h */
        public final Object m12033h(long j10, Object obj) {
            return this.f31203a.getObject(obj, j10);
        }

        /* JADX INFO: renamed from: i */
        public final long m12034i(Field field) {
            return this.f31203a.objectFieldOffset(field);
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo12023j(boolean z10, long j10, Object obj);

        /* JADX INFO: renamed from: k */
        public abstract void mo12024k(Object obj, long j10, byte b10);

        /* JADX INFO: renamed from: l */
        public abstract void mo12025l(Object obj, long j10, double d10);

        /* JADX INFO: renamed from: m */
        public abstract void mo12026m(Object obj, long j10, float f10);

        /* JADX INFO: renamed from: n */
        public final void m12035n(int i10, long j10, Object obj) {
            this.f31203a.putInt(obj, j10, i10);
        }

        /* JADX INFO: renamed from: o */
        public final void m12036o(Object obj, long j10, long j11) {
            this.f31203a.putLong(obj, j10, j11);
        }

        /* JADX INFO: renamed from: p */
        public final void m12037p(long j10, Object obj, Object obj2) {
            this.f31203a.putObject(obj, j10, obj2);
        }

        /* JADX INFO: renamed from: q */
        public boolean mo12028q() {
            Unsafe unsafe = this.f31203a;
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
                C8945o0.m12004a(th2);
                return false;
            }
        }

        /* JADX INFO: renamed from: r */
        public abstract boolean mo12027r();
    }

    static {
        Unsafe unsafeM12012i = m12012i();
        f31196a = unsafeM12012i;
        f31197b = C8922d.f31105a;
        boolean zM12011h = m12011h(Long.TYPE);
        boolean zM12011h2 = m12011h(Integer.TYPE);
        e dVar = null;
        if (unsafeM12012i != null) {
            if (!C8922d.m11809a()) {
                dVar = new d(unsafeM12012i);
            } else if (zM12011h) {
                dVar = new c(unsafeM12012i);
            } else if (zM12011h2) {
                dVar = new b(unsafeM12012i);
            }
        }
        f31198c = dVar;
        f31199d = dVar == null ? false : dVar.mo12027r();
        f31200e = dVar == null ? false : dVar.mo12028q();
        f31201f = m12008e(byte[].class);
        m12008e(boolean[].class);
        m12009f(boolean[].class);
        m12008e(int[].class);
        m12009f(int[].class);
        m12008e(long[].class);
        m12009f(long[].class);
        m12008e(float[].class);
        m12009f(float[].class);
        m12008e(double[].class);
        m12009f(double[].class);
        m12008e(Object[].class);
        m12009f(Object[].class);
        Field fieldM12010g = m12010g();
        if (fieldM12010g != null && dVar != null) {
            dVar.m12034i(fieldM12010g);
        }
        f31202g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static void m12004a(Throwable th2) {
        Logger.getLogger(C8945o0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m12005b(long j10, Object obj) {
        return ((byte) ((f31198c.m12031f((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m12006c(long j10, Object obj) {
        return ((byte) ((f31198c.m12031f((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: d */
    public static <T> T m12007d(Class<T> cls) {
        try {
            return (T) f31196a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m12008e(Class<?> cls) {
        if (f31200e) {
            return f31198c.m12029a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static void m12009f(Class cls) {
        if (f31200e) {
            f31198c.m12030b(cls);
        }
    }

    /* JADX INFO: renamed from: g */
    public static Field m12010g() {
        Field declaredField;
        Field declaredField2;
        if (C8922d.m11809a()) {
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

    /* JADX INFO: renamed from: h */
    public static boolean m12011h(Class<?> cls) {
        if (!C8922d.m11809a()) {
            return false;
        }
        try {
            Class<?> cls2 = f31197b;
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

    /* JADX INFO: renamed from: i */
    public static Unsafe m12012i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m12013j(byte[] bArr, long j10, byte b10) {
        f31198c.mo12024k(bArr, f31201f + j10, b10);
    }

    /* JADX INFO: renamed from: k */
    public static void m12014k(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iM12031f = f31198c.m12031f(j11, obj);
        int i10 = ((~((int) j10)) & 3) << 3;
        m12016m(((255 & b10) << i10) | (iM12031f & (~(255 << i10))), j11, obj);
    }

    /* JADX INFO: renamed from: l */
    public static void m12015l(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        m12016m(((255 & b10) << i10) | (f31198c.m12031f(j11, obj) & (~(255 << i10))), j11, obj);
    }

    /* JADX INFO: renamed from: m */
    public static void m12016m(int i10, long j10, Object obj) {
        f31198c.m12035n(i10, j10, obj);
    }

    /* JADX INFO: renamed from: n */
    public static void m12017n(Object obj, long j10, long j11) {
        f31198c.m12036o(obj, j10, j11);
    }

    /* JADX INFO: renamed from: o */
    public static void m12018o(long j10, Object obj, Object obj2) {
        f31198c.m12037p(j10, obj, obj2);
    }
}
