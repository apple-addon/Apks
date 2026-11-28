package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.g2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4767g2 implements java.security.PrivilegedExceptionAction {
    @Override // java.security.PrivilegedExceptionAction
    public final /* bridge */ /* synthetic */ java.lang.Object run() throws java.lang.Exception {
            r6 = this;
            java.lang.Class<sun.misc.Unsafe> r6 = sun.misc.Unsafe.class
            java.lang.reflect.Field[] r0 = r6.getDeclaredFields()
            int r1 = r0.length
            r2 = 0
        L8:
            r3 = 0
            if (r2 >= r1) goto L25
            r4 = r0[r2]
            r5 = 1
            r4.setAccessible(r5)
            java.lang.Object r3 = r4.get(r3)
            boolean r4 = r6.isInstance(r3)
            if (r4 == 0) goto L22
            java.lang.Object r6 = r6.cast(r3)
            sun.misc.Unsafe r6 = (sun.misc.Unsafe) r6
            return r6
        L22:
            int r2 = r2 + 1
            goto L8
        L25:
            return r3
    }
}
