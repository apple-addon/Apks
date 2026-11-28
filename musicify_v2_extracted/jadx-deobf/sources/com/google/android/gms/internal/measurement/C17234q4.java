package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17234q4 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f55305a;

    /* JADX INFO: renamed from: b */
    public static final Class<?> f55306b;

    /* JADX INFO: renamed from: c */
    public static final b f55307c;

    /* JADX INFO: renamed from: d */
    public static final boolean f55308d;

    /* JADX INFO: renamed from: e */
    public static final boolean f55309e;

    /* JADX INFO: renamed from: f */
    public static final long f55310f;

    /* JADX INFO: renamed from: g */
    public static final boolean f55311g;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends b {
        @Override // com.google.android.gms.internal.measurement.C17234q4.b
        /* JADX INFO: renamed from: a */
        public final double mo21656a(long j10, Object obj) {
            return Double.longBitsToDouble(m21666k(j10, obj));
        }

        @Override // com.google.android.gms.internal.measurement.C17234q4.b
        /* JADX INFO: renamed from: c */
        public final void mo21657c(Object obj, long j10, byte b10) {
            if (C17234q4.f55311g) {
                C17234q4.m21652g(obj, j10, b10);
            } else {
                C17234q4.m21653h(obj, j10, b10);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C17234q4.b
        /* JADX INFO: renamed from: d */
        public final void mo21658d(Object obj, long j10, double d10) {
            m21664f(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.android.gms.internal.measurement.C17234q4.b
        /* JADX INFO: renamed from: e */
        public final void mo21659e(Object obj, long j10, float f10) {
            m21663b(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // com.google.android.gms.internal.measurement.C17234q4.b
        /* JADX INFO: renamed from: g */
        public final void mo21660g(boolean z10, long j10, Object obj) {
            if (C17234q4.f55311g) {
                C17234q4.m21652g(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                C17234q4.m21653h(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C17234q4.b
        /* JADX INFO: renamed from: h */
        public final float mo21661h(long j10, Object obj) {
            return Float.intBitsToFloat(m21665j(j10, obj));
        }

        @Override // com.google.android.gms.internal.measurement.C17234q4.b
        /* JADX INFO: renamed from: i */
        public final boolean mo21662i(long j10, Object obj) {
            if (C17234q4.f55311g) {
                return ((byte) (C17234q4.f55307c.m21665j((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3)))) != 0;
            }
            return ((byte) (C17234q4.f55307c.m21665j((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3)))) != 0;
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        public final Unsafe f55312a;

        public b(Unsafe unsafe) {
            this.f55312a = unsafe;
        }

        /* JADX INFO: renamed from: a */
        public abstract double mo21656a(long j10, Object obj);

        /* JADX INFO: renamed from: b */
        public final void m21663b(int i10, long j10, Object obj) {
            this.f55312a.putInt(obj, j10, i10);
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo21657c(Object obj, long j10, byte b10);

        /* JADX INFO: renamed from: d */
        public abstract void mo21658d(Object obj, long j10, double d10);

        /* JADX INFO: renamed from: e */
        public abstract void mo21659e(Object obj, long j10, float f10);

        /* JADX INFO: renamed from: f */
        public final void m21664f(Object obj, long j10, long j11) {
            this.f55312a.putLong(obj, j10, j11);
        }

        /* JADX INFO: renamed from: g */
        public abstract void mo21660g(boolean z10, long j10, Object obj);

        /* JADX INFO: renamed from: h */
        public abstract float mo21661h(long j10, Object obj);

        /* JADX INFO: renamed from: i */
        public abstract boolean mo21662i(long j10, Object obj);

        /* JADX INFO: renamed from: j */
        public final int m21665j(long j10, Object obj) {
            return this.f55312a.getInt(obj, j10);
        }

        /* JADX INFO: renamed from: k */
        public final long m21666k(long j10, Object obj) {
            return this.f55312a.getLong(obj, j10);
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends b {
        @Override // com.google.android.gms.internal.measurement.C17234q4.b
        /* JADX INFO: renamed from: a */
        public final double mo21656a(long j10, Object obj) {
            return Double.longBitsToDouble(m21666k(j10, obj));
        }

        @Override // com.google.android.gms.internal.measurement.C17234q4.b
        /* JADX INFO: renamed from: c */
        public final void mo21657c(Object obj, long j10, byte b10) {
            if (C17234q4.f55311g) {
                C17234q4.m21652g(obj, j10, b10);
            } else {
                C17234q4.m21653h(obj, j10, b10);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C17234q4.b
        /* JADX INFO: renamed from: d */
        public final void mo21658d(Object obj, long j10, double d10) {
            m21664f(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.android.gms.internal.measurement.C17234q4.b
        /* JADX INFO: renamed from: e */
        public final void mo21659e(Object obj, long j10, float f10) {
            m21663b(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // com.google.android.gms.internal.measurement.C17234q4.b
        /* JADX INFO: renamed from: g */
        public final void mo21660g(boolean z10, long j10, Object obj) {
            if (C17234q4.f55311g) {
                C17234q4.m21652g(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                C17234q4.m21653h(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C17234q4.b
        /* JADX INFO: renamed from: h */
        public final float mo21661h(long j10, Object obj) {
            return Float.intBitsToFloat(m21665j(j10, obj));
        }

        @Override // com.google.android.gms.internal.measurement.C17234q4.b
        /* JADX INFO: renamed from: i */
        public final boolean mo21662i(long j10, Object obj) {
            if (C17234q4.f55311g) {
                return ((byte) (C17234q4.f55307c.m21665j((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3)))) != 0;
            }
            return ((byte) (C17234q4.f55307c.m21665j((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3)))) != 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0047  */
    /* JADX WARN: Code duplicated, block: B:49:0x0155 A[PHI: r0
      0x0155: PHI (r0v40 java.lang.reflect.Field) = (r0v33 java.lang.reflect.Field), (r0v35 java.lang.reflect.Field) binds: [B:48:0x0153, B:55:0x0163] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0028  */
    static {
        b aVar;
        Unsafe unsafe;
        Field declaredField;
        boolean z10;
        Unsafe unsafe2;
        boolean z11;
        Field declaredField2;
        Field field;
        b bVar;
        Unsafe unsafeM21650e = m21650e();
        f55305a = unsafeM21650e;
        f55306b = C17072U2.f55057a;
        Class<?> cls = Long.TYPE;
        boolean zM21654i = m21654i(cls);
        Class cls2 = Integer.TYPE;
        boolean zM21654i2 = m21654i(cls2);
        if (unsafeM21650e == null) {
            aVar = null;
        } else if (zM21654i) {
            aVar = new c(unsafeM21650e);
        } else if (zM21654i2) {
            aVar = new a(unsafeM21650e);
        } else {
            aVar = null;
        }
        f55307c = aVar;
        if (aVar == null || (unsafe = aVar.f55312a) == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls3 = unsafe.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                try {
                    declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
                } catch (Throwable unused) {
                    declaredField = null;
                }
                if (declaredField == null) {
                    try {
                        declaredField = Buffer.class.getDeclaredField("address");
                    } catch (Throwable unused2) {
                        declaredField = null;
                    }
                    if (declaredField == null || declaredField.getType() != cls) {
                        declaredField = null;
                    }
                }
                if (declaredField == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } catch (Throwable th2) {
                Logger.getLogger(C17234q4.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(String.valueOf(th2)));
            }
        }
        f55308d = z10;
        b bVar2 = f55307c;
        if (bVar2 == null || (unsafe2 = bVar2.f55312a) == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls4 = unsafe2.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z11 = true;
            } catch (Throwable th3) {
                Logger.getLogger(C17234q4.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(String.valueOf(th3)));
                z11 = false;
            }
        }
        f55309e = z11;
        f55310f = m21649d(byte[].class);
        m21649d(boolean[].class);
        m21651f(boolean[].class);
        m21649d(int[].class);
        m21651f(int[].class);
        m21649d(long[].class);
        m21651f(long[].class);
        m21649d(float[].class);
        m21651f(float[].class);
        m21649d(double[].class);
        m21651f(double[].class);
        m21649d(Object[].class);
        m21651f(Object[].class);
        try {
            declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        if (declaredField2 != null) {
            field = declaredField2;
        } else {
            try {
                declaredField2 = Buffer.class.getDeclaredField("address");
            } catch (Throwable unused4) {
                declaredField2 = null;
            }
            if (declaredField2 == null || declaredField2.getType() != cls) {
                field = null;
            } else {
                field = declaredField2;
            }
        }
        if (field != null && (bVar = f55307c) != null) {
            bVar.f55312a.objectFieldOffset(field);
        }
        f55311g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m21646a(Class<T> cls) {
        try {
            return (T) f55305a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m21647b(int i10, long j10, Object obj) {
        f55307c.m21663b(i10, j10, obj);
    }

    /* JADX INFO: renamed from: c */
    public static void m21648c(long j10, Object obj, Object obj2) {
        f55307c.f55312a.putObject(obj, j10, obj2);
    }

    /* JADX INFO: renamed from: d */
    public static int m21649d(Class<?> cls) {
        if (f55309e) {
            return f55307c.f55312a.arrayBaseOffset(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public static Unsafe m21650e() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C17241r4());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m21651f(Class cls) {
        if (f55309e) {
            f55307c.f55312a.arrayIndexScale(cls);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m21652g(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iM21665j = f55307c.m21665j(j11, obj);
        int i10 = ((~((int) j10)) & 3) << 3;
        m21647b(((255 & b10) << i10) | (iM21665j & (~(255 << i10))), j11, obj);
    }

    /* JADX INFO: renamed from: h */
    public static void m21653h(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        m21647b(((255 & b10) << i10) | (f55307c.m21665j(j11, obj) & (~(255 << i10))), j11, obj);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m21654i(Class<?> cls) {
        try {
            Class<?> cls2 = f55306b;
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

    /* JADX INFO: renamed from: j */
    public static Object m21655j(long j10, Object obj) {
        return f55307c.f55312a.getObject(obj, j10);
    }
}
