package androidx.glance.appwidget.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9109p0 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f31825a;

    /* JADX INFO: renamed from: b */
    public static final Class<?> f31826b;

    /* JADX INFO: renamed from: c */
    public static final e f31827c;

    /* JADX INFO: renamed from: d */
    public static final boolean f31828d;

    /* JADX INFO: renamed from: e */
    public static final boolean f31829e;

    /* JADX INFO: renamed from: f */
    public static final long f31830f;

    /* JADX INFO: renamed from: g */
    public static final boolean f31831g;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements PrivilegedExceptionAction<Unsafe> {
        /* JADX INFO: renamed from: a */
        public static Unsafe m12696a() throws Exception {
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
            return m12696a();
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.p0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends e {
        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: c */
        public final boolean mo12697c(long j10, Object obj) {
            if (C9109p0.f31831g) {
                return C9109p0.m12687h(j10, obj) != 0;
            }
            return C9109p0.m12688i(j10, obj) != 0;
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: d */
        public final byte mo12698d(long j10, Object obj) {
            return C9109p0.f31831g ? C9109p0.m12687h(j10, obj) : C9109p0.m12688i(j10, obj);
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: e */
        public final double mo12699e(long j10, Object obj) {
            return Double.longBitsToDouble(m12710h(j10, obj));
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: f */
        public final float mo12700f(long j10, Object obj) {
            return Float.intBitsToFloat(m12709g(j10, obj));
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: k */
        public final void mo12701k(boolean z10, long j10, Object obj) {
            if (C9109p0.f31831g) {
                C9109p0.m12691l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                C9109p0.m12692m(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: l */
        public final void mo12702l(Object obj, long j10, byte b10) {
            if (C9109p0.f31831g) {
                C9109p0.m12691l(obj, j10, b10);
            } else {
                C9109p0.m12692m(obj, j10, b10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: m */
        public final void mo12703m(Object obj, long j10, double d10) {
            m12714p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: n */
        public final void mo12704n(Object obj, long j10, float f10) {
            m12713o(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: s */
        public final boolean mo12705s() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.p0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends e {
        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: c */
        public final boolean mo12697c(long j10, Object obj) {
            if (C9109p0.f31831g) {
                return C9109p0.m12687h(j10, obj) != 0;
            }
            return C9109p0.m12688i(j10, obj) != 0;
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: d */
        public final byte mo12698d(long j10, Object obj) {
            return C9109p0.f31831g ? C9109p0.m12687h(j10, obj) : C9109p0.m12688i(j10, obj);
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: e */
        public final double mo12699e(long j10, Object obj) {
            return Double.longBitsToDouble(m12710h(j10, obj));
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: f */
        public final float mo12700f(long j10, Object obj) {
            return Float.intBitsToFloat(m12709g(j10, obj));
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: k */
        public final void mo12701k(boolean z10, long j10, Object obj) {
            if (C9109p0.f31831g) {
                C9109p0.m12691l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                C9109p0.m12692m(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: l */
        public final void mo12702l(Object obj, long j10, byte b10) {
            if (C9109p0.f31831g) {
                C9109p0.m12691l(obj, j10, b10);
            } else {
                C9109p0.m12692m(obj, j10, b10);
            }
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: m */
        public final void mo12703m(Object obj, long j10, double d10) {
            m12714p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: n */
        public final void mo12704n(Object obj, long j10, float f10) {
            m12713o(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: s */
        public final boolean mo12705s() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.p0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends e {
        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: c */
        public final boolean mo12697c(long j10, Object obj) {
            return this.f31832a.getBoolean(obj, j10);
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: d */
        public final byte mo12698d(long j10, Object obj) {
            return this.f31832a.getByte(obj, j10);
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: e */
        public final double mo12699e(long j10, Object obj) {
            return this.f31832a.getDouble(obj, j10);
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: f */
        public final float mo12700f(long j10, Object obj) {
            return this.f31832a.getFloat(obj, j10);
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: k */
        public final void mo12701k(boolean z10, long j10, Object obj) {
            this.f31832a.putBoolean(obj, j10, z10);
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: l */
        public final void mo12702l(Object obj, long j10, byte b10) {
            this.f31832a.putByte(obj, j10, b10);
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: m */
        public final void mo12703m(Object obj, long j10, double d10) {
            this.f31832a.putDouble(obj, j10, d10);
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: n */
        public final void mo12704n(Object obj, long j10, float f10) {
            this.f31832a.putFloat(obj, j10, f10);
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: r */
        public final boolean mo12706r() {
            if (!super.mo12706r()) {
                return false;
            }
            try {
                Class<?> cls = this.f31832a.getClass();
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
                C9109p0.m12680a(th2);
                return false;
            }
        }

        @Override // androidx.glance.appwidget.protobuf.C9109p0.e
        /* JADX INFO: renamed from: s */
        public final boolean mo12705s() {
            Unsafe unsafe = this.f31832a;
            if (unsafe != null) {
                try {
                    Class<?> cls = unsafe.getClass();
                    cls.getMethod("objectFieldOffset", Field.class);
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getLong", Object.class, cls2);
                    if (C9109p0.m12684e() != null) {
                        try {
                            Class<?> cls3 = this.f31832a.getClass();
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
                            C9109p0.m12680a(th2);
                            return false;
                        }
                    }
                } catch (Throwable th3) {
                    C9109p0.m12680a(th3);
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.p0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {

        /* JADX INFO: renamed from: a */
        public final Unsafe f31832a;

        public e(Unsafe unsafe) {
            this.f31832a = unsafe;
        }

        /* JADX INFO: renamed from: a */
        public final int m12707a(Class<?> cls) {
            return this.f31832a.arrayBaseOffset(cls);
        }

        /* JADX INFO: renamed from: b */
        public final int m12708b(Class<?> cls) {
            return this.f31832a.arrayIndexScale(cls);
        }

        /* JADX INFO: renamed from: c */
        public abstract boolean mo12697c(long j10, Object obj);

        /* JADX INFO: renamed from: d */
        public abstract byte mo12698d(long j10, Object obj);

        /* JADX INFO: renamed from: e */
        public abstract double mo12699e(long j10, Object obj);

        /* JADX INFO: renamed from: f */
        public abstract float mo12700f(long j10, Object obj);

        /* JADX INFO: renamed from: g */
        public final int m12709g(long j10, Object obj) {
            return this.f31832a.getInt(obj, j10);
        }

        /* JADX INFO: renamed from: h */
        public final long m12710h(long j10, Object obj) {
            return this.f31832a.getLong(obj, j10);
        }

        /* JADX INFO: renamed from: i */
        public final Object m12711i(long j10, Object obj) {
            return this.f31832a.getObject(obj, j10);
        }

        /* JADX INFO: renamed from: j */
        public final long m12712j(Field field) {
            return this.f31832a.objectFieldOffset(field);
        }

        /* JADX INFO: renamed from: k */
        public abstract void mo12701k(boolean z10, long j10, Object obj);

        /* JADX INFO: renamed from: l */
        public abstract void mo12702l(Object obj, long j10, byte b10);

        /* JADX INFO: renamed from: m */
        public abstract void mo12703m(Object obj, long j10, double d10);

        /* JADX INFO: renamed from: n */
        public abstract void mo12704n(Object obj, long j10, float f10);

        /* JADX INFO: renamed from: o */
        public final void m12713o(int i10, long j10, Object obj) {
            this.f31832a.putInt(obj, j10, i10);
        }

        /* JADX INFO: renamed from: p */
        public final void m12714p(Object obj, long j10, long j11) {
            this.f31832a.putLong(obj, j10, j11);
        }

        /* JADX INFO: renamed from: q */
        public final void m12715q(long j10, Object obj, Object obj2) {
            this.f31832a.putObject(obj, j10, obj2);
        }

        /* JADX INFO: renamed from: r */
        public boolean mo12706r() {
            Unsafe unsafe = this.f31832a;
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
                C9109p0.m12680a(th2);
                return false;
            }
        }

        /* JADX INFO: renamed from: s */
        public abstract boolean mo12705s();
    }

    static {
        Unsafe unsafeM12689j = m12689j();
        f31825a = unsafeM12689j;
        f31826b = C9084d.f31727a;
        boolean zM12685f = m12685f(Long.TYPE);
        boolean zM12685f2 = m12685f(Integer.TYPE);
        e dVar = null;
        if (unsafeM12689j != null) {
            if (!C9084d.m12475a()) {
                dVar = new d(unsafeM12689j);
            } else if (zM12685f) {
                dVar = new c(unsafeM12689j);
            } else if (zM12685f2) {
                dVar = new b(unsafeM12689j);
            }
        }
        f31827c = dVar;
        f31828d = dVar == null ? false : dVar.mo12705s();
        f31829e = dVar == null ? false : dVar.mo12706r();
        f31830f = m12682c(byte[].class);
        m12682c(boolean[].class);
        m12683d(boolean[].class);
        m12682c(int[].class);
        m12683d(int[].class);
        m12682c(long[].class);
        m12683d(long[].class);
        m12682c(float[].class);
        m12683d(float[].class);
        m12682c(double[].class);
        m12683d(double[].class);
        m12682c(Object[].class);
        m12683d(Object[].class);
        Field fieldM12684e = m12684e();
        if (fieldM12684e != null && dVar != null) {
            dVar.m12712j(fieldM12684e);
        }
        f31831g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static void m12680a(Throwable th2) {
        Logger.getLogger(C9109p0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m12681b(Class<T> cls) {
        try {
            return (T) f31825a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m12682c(Class<?> cls) {
        if (f31829e) {
            return f31827c.m12707a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static void m12683d(Class cls) {
        if (f31829e) {
            f31827c.m12708b(cls);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Field m12684e() {
        Field declaredField;
        Field declaredField2;
        if (C9084d.m12475a()) {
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

    /* JADX INFO: renamed from: f */
    public static boolean m12685f(Class<?> cls) {
        if (!C9084d.m12475a()) {
            return false;
        }
        try {
            Class<?> cls2 = f31826b;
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

    /* JADX INFO: renamed from: g */
    public static byte m12686g(byte[] bArr, long j10) {
        return f31827c.mo12698d(f31830f + j10, bArr);
    }

    /* JADX INFO: renamed from: h */
    public static byte m12687h(long j10, Object obj) {
        return (byte) ((f31827c.m12709g((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: i */
    public static byte m12688i(long j10, Object obj) {
        return (byte) ((f31827c.m12709g((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: j */
    public static Unsafe m12689j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m12690k(byte[] bArr, long j10, byte b10) {
        f31827c.mo12702l(bArr, f31830f + j10, b10);
    }

    /* JADX INFO: renamed from: l */
    public static void m12691l(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iM12709g = f31827c.m12709g(j11, obj);
        int i10 = ((~((int) j10)) & 3) << 3;
        m12693n(((255 & b10) << i10) | (iM12709g & (~(255 << i10))), j11, obj);
    }

    /* JADX INFO: renamed from: m */
    public static void m12692m(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        m12693n(((255 & b10) << i10) | (f31827c.m12709g(j11, obj) & (~(255 << i10))), j11, obj);
    }

    /* JADX INFO: renamed from: n */
    public static void m12693n(int i10, long j10, Object obj) {
        f31827c.m12713o(i10, j10, obj);
    }

    /* JADX INFO: renamed from: o */
    public static void m12694o(Object obj, long j10, long j11) {
        f31827c.m12714p(obj, j10, j11);
    }

    /* JADX INFO: renamed from: p */
    public static void m12695p(long j10, Object obj, Object obj2) {
        f31827c.m12715q(j10, obj, obj2);
    }
}
