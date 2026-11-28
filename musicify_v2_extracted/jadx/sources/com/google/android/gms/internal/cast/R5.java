package com.google.android.gms.internal.cast;

import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class R5 extends L5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Unsafe f52977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f52978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f52979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f52980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f52981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f52982f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(U5.f53009a);
            }
            try {
                f52979c = unsafe.objectFieldOffset(T5.class.getDeclaredField("d"));
                f52978b = unsafe.objectFieldOffset(T5.class.getDeclaredField("c"));
                f52980d = unsafe.objectFieldOffset(T5.class.getDeclaredField("b"));
                f52981e = unsafe.objectFieldOffset(S5.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID));
                f52982f = unsafe.objectFieldOffset(S5.class.getDeclaredField("b"));
                f52977a = unsafe;
            } catch (NoSuchFieldException e10) {
                throw new RuntimeException(e10);
            }
        } catch (PrivilegedActionException e11) {
            throw new RuntimeException("Could not initialize intrinsics", e11.getCause());
        }
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final void a(S5 s10, Thread thread) {
        f52977a.putObject(s10, f52981e, thread);
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final void b(S5 s10, S5 s11) {
        f52977a.putObject(s10, f52982f, s11);
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean c(T5 t9, S5 s10, S5 s11) {
        return Q5.a(f52977a, t9, f52979c, s10, s11);
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean d(K5 k10, I5 i10, I5 i11) {
        return P5.a(f52977a, k10, f52978b, i10, i11);
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final S5 e(K5 k10) {
        S5 s10;
        S5 s11 = S5.f52986c;
        do {
            s10 = k10.f52998d;
            if (s11 == s10) {
                break;
            }
        } while (!c(k10, s10, s11));
        return s10;
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final I5 f(K5 k10, I5 i10) {
        I5 i11;
        do {
            i11 = k10.f52997c;
            if (i10 == i11) {
                break;
            }
        } while (!d(k10, i11, i10));
        return i11;
    }

    @Override // com.google.android.gms.internal.cast.L5
    public final boolean g(T5 t9, Object obj, Object obj2) {
        return O5.a(f52977a, t9, f52980d, obj, obj2);
    }
}
