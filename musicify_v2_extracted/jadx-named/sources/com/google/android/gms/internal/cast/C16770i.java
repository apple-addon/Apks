package com.google.android.gms.internal.cast;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16770i {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f54589a;

    /* JADX INFO: renamed from: b */
    public static final Class f54590b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC16761h f54591c;

    /* JADX INFO: renamed from: d */
    public static final boolean f54592d;

    /* JADX INFO: renamed from: e */
    public static final boolean f54593e;

    /* JADX INFO: renamed from: f */
    public static final long f54594f;

    /* JADX INFO: renamed from: g */
    public static final boolean f54595g;

    /* JADX WARN: Code duplicated, block: B:11:0x004b  */
    /* JADX WARN: Code duplicated, block: B:4:0x001c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0168 A[PHI: r0
      0x0168: PHI (r0v41 java.lang.reflect.Field) = (r0v34 java.lang.reflect.Field), (r0v36 java.lang.reflect.Field) binds: [B:44:0x0158, B:50:0x0166] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        AbstractC16761h c16743f;
        Field declaredField;
        boolean z10;
        boolean z11;
        Field declaredField2;
        Field field;
        AbstractC16761h abstractC16761h;
        Class<Class> cls = Class.class;
        Unsafe unsafeM20563k = m20563k();
        f54589a = unsafeM20563k;
        int i10 = C16813m6.f54648a;
        f54590b = Memory.class;
        Class<?> cls2 = Long.TYPE;
        boolean zM20564l = m20564l(cls2);
        Class cls3 = Integer.TYPE;
        boolean zM20564l2 = m20564l(cls3);
        if (unsafeM20563k == null) {
            c16743f = null;
        } else if (zM20564l) {
            c16743f = new C16752g(unsafeM20563k);
        } else if (zM20564l2) {
            c16743f = new C16743f(unsafeM20563k);
        } else {
            c16743f = null;
        }
        f54591c = c16743f;
        if (c16743f == null) {
            z10 = false;
        } else {
            try {
                Class<?> cls4 = c16743f.f54582a.getClass();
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
                Logger.getLogger(C16770i.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th2.toString()));
            }
        }
        f54592d = z10;
        AbstractC16761h abstractC16761h2 = f54591c;
        if (abstractC16761h2 == null) {
            z11 = false;
        } else {
            try {
                Class<?> cls5 = abstractC16761h2.f54582a.getClass();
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
                Logger.getLogger(C16770i.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th3.toString()));
                z11 = false;
            }
        }
        f54593e = z11;
        f54594f = m20567o(byte[].class);
        m20567o(boolean[].class);
        m20553a(boolean[].class);
        m20567o(int[].class);
        m20553a(int[].class);
        m20567o(long[].class);
        m20553a(long[].class);
        m20567o(float[].class);
        m20553a(float[].class);
        m20567o(double[].class);
        m20553a(double[].class);
        m20567o(Object[].class);
        m20553a(Object[].class);
        int i11 = C16813m6.f54648a;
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
        if (field != null && (abstractC16761h = f54591c) != null) {
            abstractC16761h.f54582a.objectFieldOffset(field);
        }
        f54595g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: a */
    public static void m20553a(Class cls) {
        if (f54593e) {
            f54591c.f54582a.arrayIndexScale(cls);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m20554b(Object obj, long j10, byte b10) {
        Unsafe unsafe = f54591c.f54582a;
        long j11 = (-4) & j10;
        int i10 = unsafe.getInt(obj, j11);
        int i11 = ((~((int) j10)) & 3) << 3;
        unsafe.putInt(obj, j11, ((255 & b10) << i11) | (i10 & (~(255 << i11))));
    }

    /* JADX INFO: renamed from: c */
    public static void m20555c(Object obj, long j10, byte b10) {
        Unsafe unsafe = f54591c.f54582a;
        long j11 = (-4) & j10;
        int i10 = (((int) j10) & 3) << 3;
        unsafe.putInt(obj, j11, ((255 & b10) << i10) | (unsafe.getInt(obj, j11) & (~(255 << i10))));
    }

    /* JADX INFO: renamed from: d */
    public static Object m20556d(Class cls) {
        try {
            return f54589a.allocateInstance(cls);
        } catch (InstantiationException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m20557e(long j10, Object obj) {
        return f54591c.f54582a.getInt(obj, j10);
    }

    /* JADX INFO: renamed from: f */
    public static void m20558f(int i10, long j10, Object obj) {
        f54591c.f54582a.putInt(obj, j10, i10);
    }

    /* JADX INFO: renamed from: g */
    public static long m20559g(long j10, Object obj) {
        return f54591c.f54582a.getLong(obj, j10);
    }

    /* JADX INFO: renamed from: h */
    public static void m20560h(Object obj, long j10, long j11) {
        f54591c.f54582a.putLong(obj, j10, j11);
    }

    /* JADX INFO: renamed from: i */
    public static Object m20561i(long j10, Object obj) {
        return f54591c.f54582a.getObject(obj, j10);
    }

    /* JADX INFO: renamed from: j */
    public static void m20562j(long j10, Object obj, Object obj2) {
        f54591c.f54582a.putObject(obj, j10, obj2);
    }

    /* JADX INFO: renamed from: k */
    public static Unsafe m20563k() {
        try {
            return (Unsafe) AccessController.doPrivileged(new C16734e());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m20564l(Class cls) {
        int i10 = C16813m6.f54648a;
        try {
            Class cls2 = f54590b;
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

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ boolean m20565m(long j10, Object obj) {
        return ((byte) ((f54591c.f54582a.getInt(obj, (-4) & j10) >>> ((int) (((~j10) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ boolean m20566n(long j10, Object obj) {
        return ((byte) ((f54591c.f54582a.getInt(obj, (-4) & j10) >>> ((int) ((j10 & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: o */
    public static int m20567o(Class cls) {
        if (f54593e) {
            return f54591c.f54582a.arrayBaseOffset(cls);
        }
        return -1;
    }
}
