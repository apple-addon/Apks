package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class U5 implements java.security.PrivilegedExceptionAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ com.google.android.gms.internal.cast.U5 f53009a = null;

    static {
            com.google.android.gms.internal.cast.U5 r0 = new com.google.android.gms.internal.cast.U5
            r0.<init>()
            com.google.android.gms.internal.cast.U5.f53009a = r0
            return
    }

    @Override // java.security.PrivilegedExceptionAction
    public final /* synthetic */ java.lang.Object run() {
            r6 = this;
            r6 = 1
            sun.misc.Unsafe r0 = com.google.android.gms.internal.cast.R5.f52977a
            java.lang.Class<sun.misc.Unsafe> r0 = sun.misc.Unsafe.class
            java.lang.reflect.Field[] r1 = r0.getDeclaredFields()
            int r2 = r1.length
            r3 = 0
        Lb:
            if (r3 >= r2) goto L26
            r4 = r1[r3]
            r4.setAccessible(r6)
            r5 = 0
            java.lang.Object r4 = r4.get(r5)
            boolean r5 = r0.isInstance(r4)
            if (r5 == 0) goto L24
            java.lang.Object r6 = r0.cast(r4)
            sun.misc.Unsafe r6 = (sun.misc.Unsafe) r6
            return r6
        L24:
            int r3 = r3 + r6
            goto Lb
        L26:
            java.lang.NoSuchFieldError r6 = new java.lang.NoSuchFieldError
            java.lang.String r0 = "the Unsafe"
            r6.<init>(r0)
            throw r6
    }
}
