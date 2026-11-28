package com.google.android.gms.internal.cast;

import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.R5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16632R5 extends AbstractC16585L5 {

    /* JADX INFO: renamed from: a */
    public static final Unsafe f54413a;

    /* JADX INFO: renamed from: b */
    public static final long f54414b;

    /* JADX INFO: renamed from: c */
    public static final long f54415c;

    /* JADX INFO: renamed from: d */
    public static final long f54416d;

    /* JADX INFO: renamed from: e */
    public static final long f54417e;

    /* JADX INFO: renamed from: f */
    public static final long f54418f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(C16656U5.f54445a);
            }
            try {
                f54415c = unsafe.objectFieldOffset(AbstractC16648T5.class.getDeclaredField("d"));
                f54414b = unsafe.objectFieldOffset(AbstractC16648T5.class.getDeclaredField("c"));
                f54416d = unsafe.objectFieldOffset(AbstractC16648T5.class.getDeclaredField("b"));
                f54417e = unsafe.objectFieldOffset(C16640S5.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID));
                f54418f = unsafe.objectFieldOffset(C16640S5.class.getDeclaredField("b"));
                f54413a = unsafe;
            } catch (NoSuchFieldException e10) {
                throw new RuntimeException(e10);
            }
        } catch (PrivilegedActionException e11) {
            throw new RuntimeException("Could not initialize intrinsics", e11.getCause());
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: a */
    public final void mo20426a(C16640S5 c16640s5, Thread thread) {
        f54413a.putObject(c16640s5, f54417e, thread);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: b */
    public final void mo20427b(C16640S5 c16640s5, C16640S5 c16640s6) {
        f54413a.putObject(c16640s5, f54418f, c16640s6);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: c */
    public final boolean mo20428c(AbstractC16648T5 abstractC16648T5, C16640S5 c16640s5, C16640S5 c16640s6) {
        return C16625Q5.m20453a(f54413a, abstractC16648T5, f54415c, c16640s5, c16640s6);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: d */
    public final boolean mo20429d(AbstractC16577K5 abstractC16577K5, C16561I5 c16561i5, C16561I5 c16561i6) {
        return C16617P5.m20450a(f54413a, abstractC16577K5, f54414b, c16561i5, c16561i6);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: e */
    public final C16640S5 mo20430e(AbstractC16577K5 abstractC16577K5) {
        C16640S5 c16640s5;
        C16640S5 c16640s6 = C16640S5.f54422c;
        do {
            c16640s5 = abstractC16577K5.f54434d;
            if (c16640s6 == c16640s5) {
                break;
            }
        } while (!mo20428c(abstractC16577K5, c16640s5, c16640s6));
        return c16640s5;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: f */
    public final C16561I5 mo20431f(AbstractC16577K5 abstractC16577K5, C16561I5 c16561i5) {
        C16561I5 c16561i6;
        do {
            c16561i6 = abstractC16577K5.f54433c;
            if (c16561i5 == c16561i6) {
                break;
            }
        } while (!mo20429d(abstractC16577K5, c16561i6, c16561i5));
        return c16561i6;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC16585L5
    /* JADX INFO: renamed from: g */
    public final boolean mo20432g(AbstractC16648T5 abstractC16648T5, Object obj, Object obj2) {
        return C16609O5.m20448a(f54413a, abstractC16648T5, f54416d, obj, obj2);
    }
}
