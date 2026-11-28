package com.google.android.gms.internal.cast;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4416i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f53150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class f53151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AbstractC4408h f53152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f53153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f53154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f53155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f53156g;

    /* JADX WARN: Code duplicated, block: B:11:0x004b  */
    /* JADX WARN: Code duplicated, block: B:4:0x001c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0168 A[PHI: r0
      0x0168: PHI (r0v41 java.lang.reflect.Field) = (r0v34 java.lang.reflect.Field), (r0v36 java.lang.reflect.Field) binds: [B:44:0x0158, B:50:0x0166] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        AbstractC4408h c4392f;
        Field declaredField;
        boolean z10;
        boolean z11;
        Field declaredField2;
        Field field;
        AbstractC4408h abstractC4408h;
        Class<Class> cls = Class.class;
        Unsafe unsafeK = k();
        f53150a = unsafeK;
        int i10 = C4455m6.f53209a;
        f53151b = Memory.class;
        Class<?> cls2 = Long.TYPE;
        boolean zL = l(cls2);
        Class cls3 = Integer.TYPE;
        boolean zL2 = l(cls3);
        if (unsafeK == null) {
            c4392f = null;
        } else if (zL) {
            c4392f = new C4400g(unsafeK);
        } else if (zL2) {
            c4392f = new C4392f(unsafeK);
        } else {
            c4392f = null;
        }
        f53152c = c4392f;
        if (c4392f == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls4 = c4392f.f53143a.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("getLong", Object.class, cls2);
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
                    if (declaredField == null || declaredField.getType() != cls2) {
                        declaredField = null;
                    }
                }
                if (declaredField == null) {
                    z10 = false;
                } else {
                    cls = cls;
                    z10 = true;
                }
            } catch (Throwable th2) {
                Logger.getLogger(C4416i.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
            }
        }
        f53153d = z10;
        AbstractC4408h abstractC4408h2 = f53152c;
        if (abstractC4408h2 == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls5 = abstractC4408h2.f53143a.getClass();
                cls5.getMethod("objectFieldOffset", Field.class);
                cls5.getMethod("arrayBaseOffset", cls);
                cls5.getMethod("arrayIndexScale", cls);
                cls5.getMethod("getInt", Object.class, cls2);
                cls5.getMethod("putInt", Object.class, cls2, cls3);
                cls5.getMethod("getLong", Object.class, cls2);
                cls5.getMethod("putLong", Object.class, cls2, cls2);
                cls5.getMethod("getObject", Object.class, cls2);
                cls5.getMethod("putObject", Object.class, cls2, Object.class);
                z11 = true;
            } catch (Throwable th3) {
                Logger.getLogger(C4416i.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th3.toString()));
                z11 = false;
            }
        }
        f53154e = z11;
        f53155f = o(byte[].class);
        o(boolean[].class);
        a(boolean[].class);
        o(int[].class);
        a(int[].class);
        o(long[].class);
        a(long[].class);
        o(float[].class);
        a(float[].class);
        o(double[].class);
        a(double[].class);
        o(Object[].class);
        a(Object[].class);
        int i11 = C4455m6.f53209a;
        try {
            declaredField2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        if (declaredField2 == null) {
            try {
                declaredField2 = Buffer.class.getDeclaredField("address");
            } catch (Throwable unused4) {
                declaredField2 = null;
            }
            if (declaredField2 == null || declaredField2.getType() != cls2) {
                field = null;
            } else {
                field = declaredField2;
            }
        } else {
            field = declaredField2;
        }
        if (field != null && (abstractC4408h = f53152c) != null) {
            abstractC4408h.f53143a.objectFieldOffset(field);
        }
        f53156g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    public static void a(Class cls) {
        if (f53154e) {
            f53152c.f53143a.arrayIndexScale(cls);
        }
    }

    public static void b(Object obj, long j10, byte b10) {
        Unsafe unsafe = f53152c.f53143a;
        long j11 = (-4) & j10;
        int i10 = unsafe.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        unsafe.putInt(obj, j11, ((255 & b10) << i11) | (i10 & (~(255 << i11))));
    }

    public static void c(Object obj, long j10, byte b10) {
        Unsafe unsafe = f53152c.f53143a;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        unsafe.putInt(obj, j11, ((255 & b10) << i10) | (unsafe.getInt(obj, j11) & (~(255 << i10))));
    }

    public static Object d(Class cls) {
        try {
            return f53150a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public static int e(long j10, Object obj) {
        return f53152c.f53143a.getInt(obj, j10);
    }

    public static void f(int i10, long j10, Object obj) {
        f53152c.f53143a.putInt(obj, j10, i10);
    }

    public static long g(long j10, Object obj) {
        return f53152c.f53143a.getLong(obj, j10);
    }

    public static void h(Object obj, long j10, long j11) {
        f53152c.f53143a.putLong(obj, j10, j11);
    }

    public static Object i(long j10, Object obj) {
        return f53152c.f53143a.getObject(obj, j10);
    }

    public static void j(long j10, Object obj, Object obj2) {
        f53152c.f53143a.putObject(obj, j10, obj2);
    }

    public static Unsafe k() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C4384e());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean l(Class cls) {
        int i10 = C4455m6.f53209a;
        try {
            Class cls2 = f53151b;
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

    public static /* synthetic */ boolean m(long j10, Object obj) {
        return ((byte) ((f53152c.f53143a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    public static /* synthetic */ boolean n(long j10, Object obj) {
        return ((byte) ((f53152c.f53143a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    public static int o(Class cls) {
        if (f53154e) {
            return f53152c.f53143a.arrayBaseOffset(cls);
        }
        return -1;
    }
}
