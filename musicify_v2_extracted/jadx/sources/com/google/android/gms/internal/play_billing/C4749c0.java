package com.google.android.gms.internal.play_billing;

import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4749c0 extends Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f54080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f54081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f54082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f54083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f54084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f54085f;

    static {
        Unsafe unsafeH;
        try {
            try {
                unsafeH = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                try {
                    unsafeH = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, new C4769h0());
                } catch (Exception unused2) {
                    unsafeH = h();
                    Unsafe unsafe = unsafeH;
                }
            }
            try {
                f54082c = unsafeH.objectFieldOffset(AbstractC4757e0.class.getDeclaredField("c"));
                f54081b = unsafeH.objectFieldOffset(AbstractC4757e0.class.getDeclaredField("b"));
                f54083d = unsafeH.objectFieldOffset(AbstractC4757e0.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID));
                f54084e = unsafeH.objectFieldOffset(C4753d0.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID));
                f54085f = unsafeH.objectFieldOffset(C4753d0.class.getDeclaredField("b"));
                f54080a = unsafeH;
            } catch (NoSuchFieldException e10) {
                throw new RuntimeException(e10);
            }
        } catch (Exception e11) {
            throw new RuntimeException("Could not initialize intrinsics", e11);
        }
    }

    public static /* synthetic */ Unsafe h() throws Exception {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final W a(Y y10, W w) {
        W w10;
        do {
            w10 = y10.f54098b;
            if (w == w10) {
                break;
            }
        } while (!e(y10, w10, w));
        return w10;
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final C4753d0 b(Y y10) {
        C4753d0 c4753d0;
        C4753d0 c4753d1 = C4753d0.f54089c;
        do {
            c4753d0 = y10.f54099c;
            if (c4753d1 == c4753d0) {
                break;
            }
        } while (!g(y10, c4753d0, c4753d1));
        return c4753d0;
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final void c(C4753d0 c4753d0, C4753d0 c4753d1) {
        f54080a.putObject(c4753d0, f54085f, c4753d1);
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final void d(C4753d0 c4753d0, Thread thread) {
        f54080a.putObject(c4753d0, f54084e, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean e(Y y10, W w, W w10) {
        return C4765g0.a(f54080a, y10, f54081b, w, w10);
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean f(AbstractC4757e0 abstractC4757e0, Object obj, Object obj2) {
        return C4765g0.a(f54080a, abstractC4757e0, f54083d, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.Z
    public final boolean g(AbstractC4757e0 abstractC4757e0, C4753d0 c4753d0, C4753d0 c4753d1) {
        return C4765g0.a(f54080a, abstractC4757e0, f54082c, c4753d0, c4753d1);
    }
}
