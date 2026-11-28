package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4783k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f54120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f54121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AbstractC4779j2 f54122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f54123d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f54124e;

    /* JADX WARN: Code duplicated, block: B:44:0x014f A[PHI: r0
      0x014f: PHI (r0v25 java.lang.reflect.Field) = (r0v18 java.lang.reflect.Field), (r0v20 java.lang.reflect.Field) binds: [B:37:0x013f, B:43:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:4:0x001c  */
    static {
        AbstractC4779j2 c4771h2;
        boolean z10;
        Field declaredField;
        Field field;
        AbstractC4779j2 abstractC4779j2;
        Field declaredField2;
        Field declaredField3;
        Unsafe unsafeE = e();
        f54120a = unsafeE;
        int i10 = M0.f53976a;
        f54121b = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean zM = m(cls);
        Class cls2 = Integer.TYPE;
        boolean zM2 = m(cls2);
        if (unsafeE == null) {
            c4771h2 = null;
        } else if (zM) {
            c4771h2 = new C4775i2(unsafeE);
        } else if (zM2) {
            c4771h2 = new C4771h2(unsafeE);
        } else {
            c4771h2 = null;
        }
        f54122c = c4771h2;
        if (c4771h2 != null) {
            try {
                Class<?> cls3 = c4771h2.f54118a.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                try {
                    declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
                } catch (Throwable unused) {
                    declaredField2 = null;
                }
                if (declaredField2 == null) {
                    try {
                        declaredField3 = Buffer.class.getDeclaredField("address");
                    } catch (Throwable unused2) {
                        declaredField3 = null;
                    }
                    if (declaredField3 != null) {
                        declaredField3.getType();
                    }
                }
            } catch (Throwable th2) {
                Logger.getLogger(C4783k2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
            }
        }
        AbstractC4779j2 abstractC4779j3 = f54122c;
        if (abstractC4779j3 == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls4 = abstractC4779j3.f54118a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", r1);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z10 = true;
            } catch (Throwable th3) {
                Logger.getLogger(C4783k2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th3.toString()));
                z10 = false;
            }
        }
        f54123d = z10;
        n(byte[].class);
        n(boolean[].class);
        o(boolean[].class);
        n(int[].class);
        o(int[].class);
        n(long[].class);
        o(long[].class);
        n(float[].class);
        o(float[].class);
        n(double[].class);
        o(double[].class);
        n(Object[].class);
        o(Object[].class);
        int i11 = M0.f53976a;
        try {
            declaredField = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused3) {
            declaredField = null;
        }
        if (declaredField == null) {
            try {
                declaredField = Buffer.class.getDeclaredField("address");
            } catch (Throwable unused4) {
                declaredField = null;
            }
            if (declaredField == null || declaredField.getType() != cls) {
                field = null;
            } else {
                field = declaredField;
            }
        } else {
            field = declaredField;
        }
        if (field != null && (abstractC4779j2 = f54122c) != null) {
            abstractC4779j2.f54118a.objectFieldOffset(field);
        }
        f54124e = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static int a(long j10, Object obj) {
        return f54122c.f54118a.getInt(obj, j10);
    }

    public static long b(long j10, Object obj) {
        return f54122c.f54118a.getLong(obj, j10);
    }

    public static Object c(Class cls) {
        try {
            return f54120a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static Object d(long j10, Object obj) {
        return f54122c.f54118a.getObject(obj, j10);
    }

    public static Unsafe e() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new C4767g2());
        } catch (Throwable unused) {
            unsafe = null;
        }
        if (unsafe == null) {
            return null;
        }
        try {
            unsafe.arrayBaseOffset(byte[].class);
            return unsafe;
        } catch (Exception unused2) {
            Logger.getLogger(C4783k2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    public static /* synthetic */ void f(boolean z10, long j10, Object obj) {
        Unsafe unsafe = f54122c.f54118a;
        long j11 = (-4) & j10;
        int i10 = unsafe.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        unsafe.putInt(obj, j11, ((z10 ? 1 : 0) << i11) | ((~(255 << i11)) & i10));
    }

    public static /* synthetic */ void g(boolean z10, long j10, Object obj) {
        Unsafe unsafe = f54122c.f54118a;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        unsafe.putInt(obj, j11, ((z10 ? 1 : 0) << i10) | ((~(255 << i10)) & unsafe.getInt(obj, j11)));
    }

    public static void h(int i10, long j10, Object obj) {
        f54122c.f54118a.putInt(obj, j10, i10);
    }

    public static void i(Object obj, long j10, long j11) {
        f54122c.f54118a.putLong(obj, j10, j11);
    }

    public static void j(long j10, Object obj, Object obj2) {
        f54122c.f54118a.putObject(obj, j10, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean k(long j10, Object obj) {
        return ((byte) ((f54122c.f54118a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean l(long j10, Object obj) {
        return ((byte) ((f54122c.f54118a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    public static boolean m(Class cls) {
        int i10 = M0.f53976a;
        try {
            Class cls2 = f54121b;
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

    public static void n(Class cls) {
        if (f54123d) {
            f54122c.f54118a.arrayBaseOffset(cls);
        }
    }

    public static void o(Class cls) {
        if (f54123d) {
            f54122c.f54118a.arrayIndexScale(cls);
        }
    }
}
