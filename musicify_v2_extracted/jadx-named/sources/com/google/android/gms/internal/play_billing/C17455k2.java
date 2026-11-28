package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.k2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17455k2 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f55565a;

    /* JADX INFO: renamed from: b */
    public static final Class f55566b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC17450j2 f55567c;

    /* JADX INFO: renamed from: d */
    public static final boolean f55568d;

    /* JADX INFO: renamed from: e */
    public static final boolean f55569e;

    /* JADX WARN: Code duplicated, block: B:44:0x014f A[PHI: r0
      0x014f: PHI (r0v25 java.lang.reflect.Field) = (r0v18 java.lang.reflect.Field), (r0v20 java.lang.reflect.Field) binds: [B:37:0x013f, B:43:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:4:0x001c  */
    static {
        AbstractC17450j2 c17440h2;
        boolean z10;
        Field declaredField;
        Field field;
        AbstractC17450j2 abstractC17450j2;
        Field declaredField2;
        Field declaredField3;
        Unsafe unsafeM22093e = m22093e();
        f55565a = unsafeM22093e;
        int i10 = C17348M0.f55421a;
        f55566b = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean zM22101m = m22101m(cls);
        Class cls2 = Integer.TYPE;
        boolean zM22101m2 = m22101m(cls2);
        if (unsafeM22093e == null) {
            c17440h2 = null;
        } else if (zM22101m) {
            c17440h2 = new C17445i2(unsafeM22093e);
        } else if (zM22101m2) {
            c17440h2 = new C17440h2(unsafeM22093e);
        } else {
            c17440h2 = null;
        }
        f55567c = c17440h2;
        if (c17440h2 != null) {
            try {
                Class<?> cls3 = c17440h2.f55563a.getClass();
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
                Logger.getLogger(C17455k2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
            }
        }
        AbstractC17450j2 abstractC17450j3 = f55567c;
        if (abstractC17450j3 == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls4 = abstractC17450j3.f55563a.getClass();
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
                Logger.getLogger(C17455k2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th3.toString()));
                z10 = false;
            }
        }
        f55568d = z10;
        m22102n(byte[].class);
        m22102n(boolean[].class);
        m22103o(boolean[].class);
        m22102n(int[].class);
        m22103o(int[].class);
        m22102n(long[].class);
        m22103o(long[].class);
        m22102n(float[].class);
        m22103o(float[].class);
        m22102n(double[].class);
        m22103o(double[].class);
        m22102n(Object[].class);
        m22103o(Object[].class);
        int i11 = C17348M0.f55421a;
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
        if (field != null && (abstractC17450j2 = f55567c) != null) {
            abstractC17450j2.f55563a.objectFieldOffset(field);
        }
        f55569e = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static int m22089a(long j10, Object obj) {
        return f55567c.f55563a.getInt(obj, j10);
    }

    /* JADX INFO: renamed from: b */
    public static long m22090b(long j10, Object obj) {
        return f55567c.f55563a.getLong(obj, j10);
    }

    /* JADX INFO: renamed from: c */
    public static Object m22091c(Class cls) {
        try {
            return f55565a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static Object m22092d(long j10, Object obj) {
        return f55567c.f55563a.getObject(obj, j10);
    }

    /* JADX INFO: renamed from: e */
    public static Unsafe m22093e() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new C17435g2());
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
            Logger.getLogger(C17455k2.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m22094f(boolean z10, long j10, Object obj) {
        Unsafe unsafe = f55567c.f55563a;
        long j11 = (-4) & j10;
        int i10 = unsafe.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        unsafe.putInt(obj, j11, ((z10 ? 1 : 0) << i11) | ((~(255 << i11)) & i10));
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m22095g(boolean z10, long j10, Object obj) {
        Unsafe unsafe = f55567c.f55563a;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        unsafe.putInt(obj, j11, ((z10 ? 1 : 0) << i10) | ((~(255 << i10)) & unsafe.getInt(obj, j11)));
    }

    /* JADX INFO: renamed from: h */
    public static void m22096h(int i10, long j10, Object obj) {
        f55567c.f55563a.putInt(obj, j10, i10);
    }

    /* JADX INFO: renamed from: i */
    public static void m22097i(Object obj, long j10, long j11) {
        f55567c.f55563a.putLong(obj, j10, j11);
    }

    /* JADX INFO: renamed from: j */
    public static void m22098j(long j10, Object obj, Object obj2) {
        f55567c.f55563a.putObject(obj, j10, obj2);
    }

    /* JADX INFO: renamed from: k */
    public static /* bridge */ /* synthetic */ boolean m22099k(long j10, Object obj) {
        return ((byte) ((f55567c.f55563a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: l */
    public static /* bridge */ /* synthetic */ boolean m22100l(long j10, Object obj) {
        return ((byte) ((f55567c.f55563a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m22101m(Class cls) {
        int i10 = C17348M0.f55421a;
        try {
            Class cls2 = f55566b;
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

    /* JADX INFO: renamed from: n */
    public static void m22102n(Class cls) {
        if (f55568d) {
            f55567c.f55563a.arrayBaseOffset(cls);
        }
    }

    /* JADX INFO: renamed from: o */
    public static void m22103o(Class cls) {
        if (f55568d) {
            f55567c.f55563a.arrayIndexScale(cls);
        }
    }
}
