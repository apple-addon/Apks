package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17763p0 {

    /* JADX INFO: renamed from: a */
    public static final Logger f56982a = Logger.getLogger(C17763p0.class.getName());

    /* JADX INFO: renamed from: b */
    public static final Unsafe f56983b;

    /* JADX INFO: renamed from: c */
    public static final Class<?> f56984c;

    /* JADX INFO: renamed from: d */
    public static final e f56985d;

    /* JADX INFO: renamed from: e */
    public static final boolean f56986e;

    /* JADX INFO: renamed from: f */
    public static final boolean f56987f;

    /* JADX INFO: renamed from: g */
    public static final long f56988g;

    /* JADX INFO: renamed from: h */
    public static final boolean f56989h;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements PrivilegedExceptionAction<Unsafe> {
        /* JADX INFO: renamed from: a */
        public static Unsafe m22953a() throws Exception {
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
            return m22953a();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends e {
        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: c */
        public final boolean mo22954c(long j10, Object obj) {
            if (C17763p0.f56989h) {
                return C17763p0.m22944g(j10, obj) != 0;
            }
            return C17763p0.m22945h(j10, obj) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: d */
        public final byte mo22955d(long j10, Object obj) {
            return C17763p0.f56989h ? C17763p0.m22944g(j10, obj) : C17763p0.m22945h(j10, obj);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: e */
        public final double mo22956e(long j10, Object obj) {
            return Double.longBitsToDouble(m22965h(j10, obj));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: f */
        public final float mo22957f(long j10, Object obj) {
            return Float.intBitsToFloat(m22964g(j10, obj));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: k */
        public final void mo22958k(boolean z10, long j10, Object obj) {
            if (C17763p0.f56989h) {
                C17763p0.m22948k(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                C17763p0.m22949l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: l */
        public final void mo22959l(Object obj, long j10, byte b10) {
            if (C17763p0.f56989h) {
                C17763p0.m22948k(obj, j10, b10);
            } else {
                C17763p0.m22949l(obj, j10, b10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: m */
        public final void mo22960m(Object obj, long j10, double d10) {
            m22969p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: n */
        public final void mo22961n(Object obj, long j10, float f10) {
            m22968o(Float.floatToIntBits(f10), j10, obj);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends e {
        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: c */
        public final boolean mo22954c(long j10, Object obj) {
            if (C17763p0.f56989h) {
                return C17763p0.m22944g(j10, obj) != 0;
            }
            return C17763p0.m22945h(j10, obj) != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: d */
        public final byte mo22955d(long j10, Object obj) {
            return C17763p0.f56989h ? C17763p0.m22944g(j10, obj) : C17763p0.m22945h(j10, obj);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: e */
        public final double mo22956e(long j10, Object obj) {
            return Double.longBitsToDouble(m22965h(j10, obj));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: f */
        public final float mo22957f(long j10, Object obj) {
            return Float.intBitsToFloat(m22964g(j10, obj));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: k */
        public final void mo22958k(boolean z10, long j10, Object obj) {
            if (C17763p0.f56989h) {
                C17763p0.m22948k(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                C17763p0.m22949l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: l */
        public final void mo22959l(Object obj, long j10, byte b10) {
            if (C17763p0.f56989h) {
                C17763p0.m22948k(obj, j10, b10);
            } else {
                C17763p0.m22949l(obj, j10, b10);
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: m */
        public final void mo22960m(Object obj, long j10, double d10) {
            m22969p(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: n */
        public final void mo22961n(Object obj, long j10, float f10) {
            m22968o(Float.floatToIntBits(f10), j10, obj);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends e {
        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: c */
        public final boolean mo22954c(long j10, Object obj) {
            return this.f56990a.getBoolean(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: d */
        public final byte mo22955d(long j10, Object obj) {
            return this.f56990a.getByte(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: e */
        public final double mo22956e(long j10, Object obj) {
            return this.f56990a.getDouble(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: f */
        public final float mo22957f(long j10, Object obj) {
            return this.f56990a.getFloat(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: k */
        public final void mo22958k(boolean z10, long j10, Object obj) {
            this.f56990a.putBoolean(obj, j10, z10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: l */
        public final void mo22959l(Object obj, long j10, byte b10) {
            this.f56990a.putByte(obj, j10, b10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: m */
        public final void mo22960m(Object obj, long j10, double d10) {
            this.f56990a.putDouble(obj, j10, d10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17763p0.e
        /* JADX INFO: renamed from: n */
        public final void mo22961n(Object obj, long j10, float f10) {
            this.f56990a.putFloat(obj, j10, f10);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.p0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {

        /* JADX INFO: renamed from: a */
        public final Unsafe f56990a;

        public e(Unsafe unsafe) {
            this.f56990a = unsafe;
        }

        /* JADX INFO: renamed from: a */
        public final int m22962a(Class<?> cls) {
            return this.f56990a.arrayBaseOffset(cls);
        }

        /* JADX INFO: renamed from: b */
        public final int m22963b(Class<?> cls) {
            return this.f56990a.arrayIndexScale(cls);
        }

        /* JADX INFO: renamed from: c */
        public abstract boolean mo22954c(long j10, Object obj);

        /* JADX INFO: renamed from: d */
        public abstract byte mo22955d(long j10, Object obj);

        /* JADX INFO: renamed from: e */
        public abstract double mo22956e(long j10, Object obj);

        /* JADX INFO: renamed from: f */
        public abstract float mo22957f(long j10, Object obj);

        /* JADX INFO: renamed from: g */
        public final int m22964g(long j10, Object obj) {
            return this.f56990a.getInt(obj, j10);
        }

        /* JADX INFO: renamed from: h */
        public final long m22965h(long j10, Object obj) {
            return this.f56990a.getLong(obj, j10);
        }

        /* JADX INFO: renamed from: i */
        public final Object m22966i(long j10, Object obj) {
            return this.f56990a.getObject(obj, j10);
        }

        /* JADX INFO: renamed from: j */
        public final long m22967j(Field field) {
            return this.f56990a.objectFieldOffset(field);
        }

        /* JADX INFO: renamed from: k */
        public abstract void mo22958k(boolean z10, long j10, Object obj);

        /* JADX INFO: renamed from: l */
        public abstract void mo22959l(Object obj, long j10, byte b10);

        /* JADX INFO: renamed from: m */
        public abstract void mo22960m(Object obj, long j10, double d10);

        /* JADX INFO: renamed from: n */
        public abstract void mo22961n(Object obj, long j10, float f10);

        /* JADX INFO: renamed from: o */
        public final void m22968o(int i10, long j10, Object obj) {
            this.f56990a.putInt(obj, j10, i10);
        }

        /* JADX INFO: renamed from: p */
        public final void m22969p(Object obj, long j10, long j11) {
            this.f56990a.putLong(obj, j10, j11);
        }

        /* JADX INFO: renamed from: q */
        public final void m22970q(long j10, Object obj, Object obj2) {
            this.f56990a.putObject(obj, j10, obj2);
        }
    }

    static {
        boolean z10;
        boolean z11;
        e eVar;
        Unsafe unsafeM22946i = m22946i();
        f56983b = unsafeM22946i;
        f56984c = C17738d.f56897a;
        Class cls = Long.TYPE;
        boolean zM22942e = m22942e(cls);
        Class cls2 = Integer.TYPE;
        boolean zM22942e2 = m22942e(cls2);
        e dVar = null;
        if (unsafeM22946i != null) {
            if (!C17738d.m22692a()) {
                dVar = new d(unsafeM22946i);
            } else if (zM22942e) {
                dVar = new c(unsafeM22946i);
            } else if (zM22942e2) {
                dVar = new b(unsafeM22946i);
            }
        }
        f56985d = dVar;
        Class cls3 = Byte.TYPE;
        if (unsafeM22946i == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls4 = unsafeM22946i.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("getLong", Object.class, cls);
                if (m22941d() == null) {
                    z10 = false;
                } else {
                    if (!C17738d.m22692a()) {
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
                f56982a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
            }
        }
        f56986e = z10;
        Unsafe unsafe = f56983b;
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
                if (!C17738d.m22692a()) {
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
                f56982a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th3);
                z11 = false;
            }
        }
        f56987f = z11;
        f56988g = m22939b(byte[].class);
        m22939b(boolean[].class);
        m22940c(boolean[].class);
        m22939b(int[].class);
        m22940c(int[].class);
        m22939b(long[].class);
        m22940c(long[].class);
        m22939b(float[].class);
        m22940c(float[].class);
        m22939b(double[].class);
        m22940c(double[].class);
        m22939b(Object[].class);
        m22940c(Object[].class);
        Field fieldM22941d = m22941d();
        if (fieldM22941d != null && (eVar = f56985d) != null) {
            eVar.m22967j(fieldM22941d);
        }
        f56989h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m22938a(Class<T> cls) {
        try {
            return (T) f56983b.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m22939b(Class<?> cls) {
        if (f56987f) {
            return f56985d.m22962a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public static void m22940c(Class cls) {
        if (f56987f) {
            f56985d.m22963b(cls);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Field m22941d() {
        Field declaredField;
        Field declaredField2;
        if (C17738d.m22692a()) {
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

    /* JADX INFO: renamed from: e */
    public static boolean m22942e(Class<?> cls) {
        if (!C17738d.m22692a()) {
            return false;
        }
        try {
            Class<?> cls2 = f56984c;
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

    /* JADX INFO: renamed from: f */
    public static byte m22943f(byte[] bArr, long j10) {
        return f56985d.mo22955d(f56988g + j10, bArr);
    }

    /* JADX INFO: renamed from: g */
    public static byte m22944g(long j10, Object obj) {
        return (byte) ((f56985d.m22964g((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: h */
    public static byte m22945h(long j10, Object obj) {
        return (byte) ((f56985d.m22964g((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: i */
    public static Unsafe m22946i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m22947j(byte[] bArr, long j10, byte b10) {
        f56985d.mo22959l(bArr, f56988g + j10, b10);
    }

    /* JADX INFO: renamed from: k */
    public static void m22948k(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iM22964g = f56985d.m22964g(j11, obj);
        int i10 = ((~((int) j10)) & 3) << 3;
        m22950m(((255 & b10) << i10) | (iM22964g & (~(255 << i10))), j11, obj);
    }

    /* JADX INFO: renamed from: l */
    public static void m22949l(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        m22950m(((255 & b10) << i10) | (f56985d.m22964g(j11, obj) & (~(255 << i10))), j11, obj);
    }

    /* JADX INFO: renamed from: m */
    public static void m22950m(int i10, long j10, Object obj) {
        f56985d.m22968o(i10, j10, obj);
    }

    /* JADX INFO: renamed from: n */
    public static void m22951n(Object obj, long j10, long j11) {
        f56985d.m22969p(obj, j10, j11);
    }

    /* JADX INFO: renamed from: o */
    public static void m22952o(long j10, Object obj, Object obj2) {
        f56985d.m22970q(j10, obj, obj2);
    }
}
