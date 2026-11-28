package com.google.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.protobuf.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17963R0 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f57284a;

    /* JADX INFO: renamed from: b */
    public static final Class<?> f57285b;

    /* JADX INFO: renamed from: c */
    public static final e f57286c;

    /* JADX INFO: renamed from: d */
    public static final boolean f57287d;

    /* JADX INFO: renamed from: e */
    public static final boolean f57288e;

    /* JADX INFO: renamed from: f */
    public static final long f57289f;

    /* JADX INFO: renamed from: g */
    public static final long f57290g;

    /* JADX INFO: renamed from: h */
    public static final boolean f57291h;

    /* JADX INFO: renamed from: com.google.protobuf.R0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements PrivilegedExceptionAction<Unsafe> {
        /* JADX INFO: renamed from: a */
        public static Unsafe m23356a() throws Exception {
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
            return m23356a();
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.R0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends e {
        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: c */
        public final void mo23357c(long j10, byte[] bArr, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: d */
        public final boolean mo23358d(long j10, Object obj) {
            if (C17963R0.f57291h) {
                return C17963R0.m23347h(j10, obj) != 0;
            }
            return C17963R0.m23348i(j10, obj) != 0;
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: e */
        public final byte mo23359e(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: f */
        public final byte mo23360f(long j10, Object obj) {
            return C17963R0.f57291h ? C17963R0.m23347h(j10, obj) : C17963R0.m23348i(j10, obj);
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: g */
        public final double mo23361g(long j10, Object obj) {
            return Double.longBitsToDouble(m23373j(j10, obj));
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: h */
        public final float mo23362h(long j10, Object obj) {
            return Float.intBitsToFloat(m23372i(j10, obj));
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: l */
        public final Object mo23363l(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: n */
        public final void mo23364n(boolean z10, long j10, Object obj) {
            if (C17963R0.f57291h) {
                C17963R0.m23351l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                C17963R0.m23352m(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: o */
        public final void mo23365o(Object obj, long j10, byte b10) {
            if (C17963R0.f57291h) {
                C17963R0.m23351l(obj, j10, b10);
            } else {
                C17963R0.m23352m(obj, j10, b10);
            }
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: p */
        public final void mo23366p(Object obj, long j10, double d10) {
            m23377s(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: q */
        public final void mo23367q(Object obj, long j10, float f10) {
            m23376r(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: v */
        public final boolean mo23368v() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.R0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends e {
        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: c */
        public final void mo23357c(long j10, byte[] bArr, long j11, long j12) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: d */
        public final boolean mo23358d(long j10, Object obj) {
            if (C17963R0.f57291h) {
                return C17963R0.m23347h(j10, obj) != 0;
            }
            return C17963R0.m23348i(j10, obj) != 0;
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: e */
        public final byte mo23359e(long j10) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: f */
        public final byte mo23360f(long j10, Object obj) {
            return C17963R0.f57291h ? C17963R0.m23347h(j10, obj) : C17963R0.m23348i(j10, obj);
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: g */
        public final double mo23361g(long j10, Object obj) {
            return Double.longBitsToDouble(m23373j(j10, obj));
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: h */
        public final float mo23362h(long j10, Object obj) {
            return Float.intBitsToFloat(m23372i(j10, obj));
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: l */
        public final Object mo23363l(Field field) {
            try {
                return field.get(null);
            } catch (IllegalAccessException unused) {
                return null;
            }
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: n */
        public final void mo23364n(boolean z10, long j10, Object obj) {
            if (C17963R0.f57291h) {
                C17963R0.m23351l(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                C17963R0.m23352m(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: o */
        public final void mo23365o(Object obj, long j10, byte b10) {
            if (C17963R0.f57291h) {
                C17963R0.m23351l(obj, j10, b10);
            } else {
                C17963R0.m23352m(obj, j10, b10);
            }
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: p */
        public final void mo23366p(Object obj, long j10, double d10) {
            m23377s(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: q */
        public final void mo23367q(Object obj, long j10, float f10) {
            m23376r(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: v */
        public final boolean mo23368v() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.R0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends e {
        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: c */
        public final void mo23357c(long j10, byte[] bArr, long j11, long j12) {
            this.f57292a.copyMemory((Object) null, j10, bArr, C17963R0.f57289f + j11, j12);
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: d */
        public final boolean mo23358d(long j10, Object obj) {
            return this.f57292a.getBoolean(obj, j10);
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: e */
        public final byte mo23359e(long j10) {
            return this.f57292a.getByte(j10);
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: f */
        public final byte mo23360f(long j10, Object obj) {
            return this.f57292a.getByte(obj, j10);
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: g */
        public final double mo23361g(long j10, Object obj) {
            return this.f57292a.getDouble(obj, j10);
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: h */
        public final float mo23362h(long j10, Object obj) {
            return this.f57292a.getFloat(obj, j10);
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: l */
        public final Object mo23363l(Field field) {
            return m23374k(this.f57292a.staticFieldOffset(field), this.f57292a.staticFieldBase(field));
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: n */
        public final void mo23364n(boolean z10, long j10, Object obj) {
            this.f57292a.putBoolean(obj, j10, z10);
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: o */
        public final void mo23365o(Object obj, long j10, byte b10) {
            this.f57292a.putByte(obj, j10, b10);
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: p */
        public final void mo23366p(Object obj, long j10, double d10) {
            this.f57292a.putDouble(obj, j10, d10);
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: q */
        public final void mo23367q(Object obj, long j10, float f10) {
            this.f57292a.putFloat(obj, j10, f10);
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: u */
        public final boolean mo23369u() {
            if (!super.mo23369u()) {
                return false;
            }
            try {
                Class<?> cls = this.f57292a.getClass();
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
                C17963R0.m23340a(th2);
                return false;
            }
        }

        @Override // com.google.protobuf.C17963R0.e
        /* JADX INFO: renamed from: v */
        public final boolean mo23368v() {
            Unsafe unsafe = this.f57292a;
            if (unsafe != null) {
                try {
                    Class<?> cls = unsafe.getClass();
                    cls.getMethod("objectFieldOffset", Field.class);
                    Class cls2 = Long.TYPE;
                    cls.getMethod("getLong", Object.class, cls2);
                    if (C17963R0.m23344e() != null) {
                        try {
                            Class<?> cls3 = this.f57292a.getClass();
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
                            C17963R0.m23340a(th2);
                            return false;
                        }
                    }
                } catch (Throwable th3) {
                    C17963R0.m23340a(th3);
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.R0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e {

        /* JADX INFO: renamed from: a */
        public final Unsafe f57292a;

        public e(Unsafe unsafe) {
            this.f57292a = unsafe;
        }

        /* JADX INFO: renamed from: a */
        public final int m23370a(Class<?> cls) {
            return this.f57292a.arrayBaseOffset(cls);
        }

        /* JADX INFO: renamed from: b */
        public final int m23371b(Class<?> cls) {
            return this.f57292a.arrayIndexScale(cls);
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo23357c(long j10, byte[] bArr, long j11, long j12);

        /* JADX INFO: renamed from: d */
        public abstract boolean mo23358d(long j10, Object obj);

        /* JADX INFO: renamed from: e */
        public abstract byte mo23359e(long j10);

        /* JADX INFO: renamed from: f */
        public abstract byte mo23360f(long j10, Object obj);

        /* JADX INFO: renamed from: g */
        public abstract double mo23361g(long j10, Object obj);

        /* JADX INFO: renamed from: h */
        public abstract float mo23362h(long j10, Object obj);

        /* JADX INFO: renamed from: i */
        public final int m23372i(long j10, Object obj) {
            return this.f57292a.getInt(obj, j10);
        }

        /* JADX INFO: renamed from: j */
        public final long m23373j(long j10, Object obj) {
            return this.f57292a.getLong(obj, j10);
        }

        /* JADX INFO: renamed from: k */
        public final Object m23374k(long j10, Object obj) {
            return this.f57292a.getObject(obj, j10);
        }

        /* JADX INFO: renamed from: l */
        public abstract Object mo23363l(Field field);

        /* JADX INFO: renamed from: m */
        public final long m23375m(Field field) {
            return this.f57292a.objectFieldOffset(field);
        }

        /* JADX INFO: renamed from: n */
        public abstract void mo23364n(boolean z10, long j10, Object obj);

        /* JADX INFO: renamed from: o */
        public abstract void mo23365o(Object obj, long j10, byte b10);

        /* JADX INFO: renamed from: p */
        public abstract void mo23366p(Object obj, long j10, double d10);

        /* JADX INFO: renamed from: q */
        public abstract void mo23367q(Object obj, long j10, float f10);

        /* JADX INFO: renamed from: r */
        public final void m23376r(int i10, long j10, Object obj) {
            this.f57292a.putInt(obj, j10, i10);
        }

        /* JADX INFO: renamed from: s */
        public final void m23377s(Object obj, long j10, long j11) {
            this.f57292a.putLong(obj, j10, j11);
        }

        /* JADX INFO: renamed from: t */
        public final void m23378t(long j10, Object obj, Object obj2) {
            this.f57292a.putObject(obj, j10, obj2);
        }

        /* JADX INFO: renamed from: u */
        public boolean mo23369u() {
            Unsafe unsafe = this.f57292a;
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
                C17963R0.m23340a(th2);
                return false;
            }
        }

        /* JADX INFO: renamed from: v */
        public abstract boolean mo23368v();
    }

    static {
        Unsafe unsafeM23349j = m23349j();
        f57284a = unsafeM23349j;
        f57285b = C17983e.f57327a;
        boolean zM23345f = m23345f(Long.TYPE);
        boolean zM23345f2 = m23345f(Integer.TYPE);
        e dVar = null;
        if (unsafeM23349j != null) {
            if (!C17983e.m23430a()) {
                dVar = new d(unsafeM23349j);
            } else if (zM23345f) {
                dVar = new c(unsafeM23349j);
            } else if (zM23345f2) {
                dVar = new b(unsafeM23349j);
            }
        }
        f57286c = dVar;
        f57287d = dVar == null ? false : dVar.mo23368v();
        f57288e = dVar == null ? false : dVar.mo23369u();
        f57289f = m23342c(byte[].class);
        m23342c(boolean[].class);
        m23343d(boolean[].class);
        m23342c(int[].class);
        m23343d(int[].class);
        m23342c(long[].class);
        m23343d(long[].class);
        m23342c(float[].class);
        m23343d(float[].class);
        m23342c(double[].class);
        m23343d(double[].class);
        m23342c(Object[].class);
        m23343d(Object[].class);
        Field fieldM23344e = m23344e();
        f57290g = (fieldM23344e == null || dVar == null) ? -1L : dVar.m23375m(fieldM23344e);
        f57291h = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static void m23340a(Throwable th2) {
        Logger.getLogger(C17963R0.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th2);
    }

    /* JADX INFO: renamed from: b */
    public static <T> T m23341b(Class<T> cls) {
        try {
            return (T) f57284a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m23342c(Class<?> cls) {
        if (f57288e) {
            return f57286c.m23370a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static void m23343d(Class cls) {
        if (f57288e) {
            f57286c.m23371b(cls);
        }
    }

    /* JADX INFO: renamed from: e */
    public static Field m23344e() {
        Field declaredField;
        Field declaredField2;
        if (C17983e.m23430a()) {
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
    public static boolean m23345f(Class<?> cls) {
        if (!C17983e.m23430a()) {
            return false;
        }
        try {
            Class<?> cls2 = f57285b;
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
    public static byte m23346g(byte[] bArr, long j10) {
        return f57286c.mo23360f(f57289f + j10, bArr);
    }

    /* JADX INFO: renamed from: h */
    public static byte m23347h(long j10, Object obj) {
        return (byte) ((f57286c.m23372i((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: i */
    public static byte m23348i(long j10, Object obj) {
        return (byte) ((f57286c.m23372i((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: j */
    public static Unsafe m23349j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new a());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m23350k(byte[] bArr, long j10, byte b10) {
        f57286c.mo23365o(bArr, f57289f + j10, b10);
    }

    /* JADX INFO: renamed from: l */
    public static void m23351l(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iM23372i = f57286c.m23372i(j11, obj);
        int i10 = ((~((int) j10)) & 3) << 3;
        m23353n(((255 & b10) << i10) | (iM23372i & (~(255 << i10))), j11, obj);
    }

    /* JADX INFO: renamed from: m */
    public static void m23352m(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        m23353n(((255 & b10) << i10) | (f57286c.m23372i(j11, obj) & (~(255 << i10))), j11, obj);
    }

    /* JADX INFO: renamed from: n */
    public static void m23353n(int i10, long j10, Object obj) {
        f57286c.m23376r(i10, j10, obj);
    }

    /* JADX INFO: renamed from: o */
    public static void m23354o(Object obj, long j10, long j11) {
        f57286c.m23377s(obj, j10, j11);
    }

    /* JADX INFO: renamed from: p */
    public static void m23355p(long j10, Object obj, Object obj2) {
        f57286c.m23378t(j10, obj, obj2);
    }
}
