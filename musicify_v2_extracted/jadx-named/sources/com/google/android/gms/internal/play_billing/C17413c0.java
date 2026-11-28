package com.google.android.gms.internal.play_billing;

import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17413c0 extends AbstractC17398Z {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f55525a;

    /* JADX INFO: renamed from: b */
    public static final long f55526b;

    /* JADX INFO: renamed from: c */
    public static final long f55527c;

    /* JADX INFO: renamed from: d */
    public static final long f55528d;

    /* JADX INFO: renamed from: e */
    public static final long f55529e;

    /* JADX INFO: renamed from: f */
    public static final long f55530f;

    static {
        Unsafe unsafeM22032h;
        try {
            try {
                unsafeM22032h = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                try {
                    unsafeM22032h = (Unsafe) Class.forName("java.security.AccessController").getMethod("doPrivileged", PrivilegedExceptionAction.class).invoke(null, new C17438h0());
                } catch (Exception unused2) {
                    unsafeM22032h = m22032h();
                    Unsafe unsafe = unsafeM22032h;
                }
            }
            try {
                f55527c = unsafeM22032h.objectFieldOffset(AbstractC17423e0.class.getDeclaredField("c"));
                f55526b = unsafeM22032h.objectFieldOffset(AbstractC17423e0.class.getDeclaredField("b"));
                f55528d = unsafeM22032h.objectFieldOffset(AbstractC17423e0.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID));
                f55529e = unsafeM22032h.objectFieldOffset(C17418d0.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID));
                f55530f = unsafeM22032h.objectFieldOffset(C17418d0.class.getDeclaredField("b"));
                f55525a = unsafeM22032h;
            } catch (NoSuchFieldException e10) {
                throw new RuntimeException(e10);
            }
        } catch (Exception e11) {
            throw new RuntimeException("Could not initialize intrinsics", e11);
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Unsafe m22032h() throws Exception {
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: a */
    public final C17386W mo22010a(AbstractC17394Y abstractC17394Y, C17386W c17386w) {
        C17386W c17386w2;
        do {
            c17386w2 = abstractC17394Y.f55543b;
            if (c17386w == c17386w2) {
                break;
            }
        } while (!mo22014e(abstractC17394Y, c17386w2, c17386w));
        return c17386w2;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: b */
    public final C17418d0 mo22011b(AbstractC17394Y abstractC17394Y) {
        C17418d0 c17418d0;
        C17418d0 c17418d1 = C17418d0.f55534c;
        do {
            c17418d0 = abstractC17394Y.f55544c;
            if (c17418d1 == c17418d0) {
                break;
            }
        } while (!mo22016g(abstractC17394Y, c17418d0, c17418d1));
        return c17418d0;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: c */
    public final void mo22012c(C17418d0 c17418d0, C17418d0 c17418d1) {
        f55525a.putObject(c17418d0, f55530f, c17418d1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: d */
    public final void mo22013d(C17418d0 c17418d0, Thread thread) {
        f55525a.putObject(c17418d0, f55529e, thread);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: e */
    public final boolean mo22014e(AbstractC17394Y abstractC17394Y, C17386W c17386w, C17386W c17386w2) {
        return C17433g0.m22059a(f55525a, abstractC17394Y, f55526b, c17386w, c17386w2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: f */
    public final boolean mo22015f(AbstractC17423e0 abstractC17423e0, Object obj, Object obj2) {
        return C17433g0.m22059a(f55525a, abstractC17423e0, f55528d, obj, obj2);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17398Z
    /* JADX INFO: renamed from: g */
    public final boolean mo22016g(AbstractC17423e0 abstractC17423e0, C17418d0 c17418d0, C17418d0 c17418d1) {
        return C17433g0.m22059a(f55525a, abstractC17423e0, f55527c, c17418d0, c17418d1);
    }
}
