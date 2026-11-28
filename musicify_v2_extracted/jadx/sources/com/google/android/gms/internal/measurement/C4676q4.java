package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4676q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f53860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?> f53861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f53862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f53863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f53864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f53865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f53866g;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends b {
        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final double a(long j10, Object obj) {
            return Double.longBitsToDouble(k(j10, obj));
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void c(Object obj, long j10, byte b10) {
            if (C4676q4.f53866g) {
                C4676q4.g(obj, j10, b10);
            } else {
                C4676q4.h(obj, j10, b10);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void d(Object obj, long j10, double d10) {
            f(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void e(Object obj, long j10, float f10) {
            b(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void g(boolean z10, long j10, Object obj) {
            if (C4676q4.f53866g) {
                C4676q4.g(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                C4676q4.h(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final float h(long j10, Object obj) {
            return Float.intBitsToFloat(j(j10, obj));
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final boolean i(long j10, Object obj) {
            if (C4676q4.f53866g) {
                return ((byte) (C4676q4.f53862c.j((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3)))) != 0;
            }
            return ((byte) (C4676q4.f53862c.j((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3)))) != 0;
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4$b */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Unsafe f53867a;

        public b(Unsafe unsafe) {
            this.f53867a = unsafe;
        }

        public abstract double a(long j10, Object obj);

        public final void b(int i10, long j10, Object obj) {
            this.f53867a.putInt(obj, j10, i10);
        }

        public abstract void c(Object obj, long j10, byte b10);

        public abstract void d(Object obj, long j10, double d10);

        public abstract void e(Object obj, long j10, float f10);

        public final void f(Object obj, long j10, long j11) {
            this.f53867a.putLong(obj, j10, j11);
        }

        public abstract void g(boolean z10, long j10, Object obj);

        public abstract float h(long j10, Object obj);

        public abstract boolean i(long j10, Object obj);

        public final int j(long j10, Object obj) {
            return this.f53867a.getInt(obj, j10);
        }

        public final long k(long j10, Object obj) {
            return this.f53867a.getLong(obj, j10);
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q4$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends b {
        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final double a(long j10, Object obj) {
            return Double.longBitsToDouble(k(j10, obj));
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void c(Object obj, long j10, byte b10) {
            if (C4676q4.f53866g) {
                C4676q4.g(obj, j10, b10);
            } else {
                C4676q4.h(obj, j10, b10);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void d(Object obj, long j10, double d10) {
            f(obj, j10, Double.doubleToLongBits(d10));
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void e(Object obj, long j10, float f10) {
            b(Float.floatToIntBits(f10), j10, obj);
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final void g(boolean z10, long j10, Object obj) {
            if (C4676q4.f53866g) {
                C4676q4.g(obj, j10, z10 ? (byte) 1 : (byte) 0);
            } else {
                C4676q4.h(obj, j10, z10 ? (byte) 1 : (byte) 0);
            }
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final float h(long j10, Object obj) {
            return Float.intBitsToFloat(j(j10, obj));
        }

        @Override // com.google.android.gms.internal.measurement.C4676q4.b
        public final boolean i(long j10, Object obj) {
            if (C4676q4.f53866g) {
                return ((byte) (C4676q4.f53862c.j((-4) & j10, obj) >>> ((int) (((~j10) & 3) << 3)))) != 0;
            }
            return ((byte) (C4676q4.f53862c.j((-4) & j10, obj) >>> ((int) ((j10 & 3) << 3)))) != 0;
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
        Unsafe unsafeE = e();
        f53860a = unsafeE;
        f53861b = U2.f53614a;
        Class<?> cls = Long.TYPE;
        boolean zI = i(cls);
        Class cls2 = Integer.TYPE;
        boolean zI2 = i(cls2);
        if (unsafeE == null) {
            aVar = null;
        } else if (zI) {
            aVar = new c(unsafeE);
        } else if (zI2) {
            aVar = new a(unsafeE);
        } else {
            aVar = null;
        }
        f53862c = aVar;
        if (aVar == null || (unsafe = aVar.f53867a) == null) {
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
                Logger.getLogger(C4676q4.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(String.valueOf(th2)));
            }
        }
        f53863d = z10;
        b bVar2 = f53862c;
        if (bVar2 == null || (unsafe2 = bVar2.f53867a) == null) {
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
                Logger.getLogger(C4676q4.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(String.valueOf(th3)));
                z11 = false;
            }
        }
        f53864e = z11;
        f53865f = d(byte[].class);
        d(boolean[].class);
        f(boolean[].class);
        d(int[].class);
        f(int[].class);
        d(long[].class);
        f(long[].class);
        d(float[].class);
        f(float[].class);
        d(double[].class);
        f(double[].class);
        d(Object[].class);
        f(Object[].class);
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
        if (field != null && (bVar = f53862c) != null) {
            bVar.f53867a.objectFieldOffset(field);
        }
        f53866g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static <T> T a(Class<T> cls) {
        try {
            return (T) f53860a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static void b(int i10, long j10, Object obj) {
        f53862c.b(i10, j10, obj);
    }

    public static void c(long j10, Object obj, Object obj2) {
        f53862c.f53867a.putObject(obj, j10, obj2);
    }

    public static int d(Class<?> cls) {
        if (f53864e) {
            return f53862c.f53867a.arrayBaseOffset(cls);
        }
        return -1;
    }

    public static Unsafe e() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C4682r4());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void f(Class cls) {
        if (f53864e) {
            f53862c.f53867a.arrayIndexScale(cls);
        }
    }

    public static void g(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int iJ = f53862c.j(j11, obj);
        int i10 = ((~((int) j10)) & 3) << 3;
        b(((255 & b10) << i10) | (iJ & (~(255 << i10))), j11, obj);
    }

    public static void h(Object obj, long j10, byte b10) {
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        b(((255 & b10) << i10) | (f53862c.j(j11, obj) & (~(255 << i10))), j11, obj);
    }

    public static boolean i(Class<?> cls) {
        try {
            Class<?> cls2 = f53861b;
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

    public static Object j(long j10, Object obj) {
        return f53862c.f53867a.getObject(obj, j10);
    }
}
