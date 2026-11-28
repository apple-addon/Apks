package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p146ge.C4993b f52907a = null;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "CastDynamiteModule"
            r0.<init>(r2, r1)
            com.google.android.gms.internal.cast.G.f52907a = r0
            return
    }

    public static com.google.android.gms.internal.cast.L a(android.content.Context r3) throws p060ce.C3206f {
            java.lang.String r0 = "com.google.android.gms.cast.framework.internal.ICastDynamiteModule"
            com.google.android.gms.dynamite.b r1 = com.google.android.gms.dynamite.DynamiteModule.f52844b     // Catch: com.google.android.gms.dynamite.DynamiteModule.a -> L25
            java.lang.String r2 = "com.google.android.gms.cast.framework.dynamite"
            com.google.android.gms.dynamite.DynamiteModule r3 = com.google.android.gms.dynamite.DynamiteModule.c(r3, r1, r2)     // Catch: com.google.android.gms.dynamite.DynamiteModule.a -> L25
            java.lang.String r1 = "com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl"
            android.os.IBinder r3 = r3.b(r1)     // Catch: com.google.android.gms.dynamite.DynamiteModule.a -> L25
            if (r3 != 0) goto L14
            r3 = 0
            return r3
        L14:
            android.os.IInterface r1 = r3.queryLocalInterface(r0)     // Catch: com.google.android.gms.dynamite.DynamiteModule.a -> L25
            boolean r2 = r1 instanceof com.google.android.gms.internal.cast.L     // Catch: com.google.android.gms.dynamite.DynamiteModule.a -> L25
            if (r2 == 0) goto L1f
            com.google.android.gms.internal.cast.L r1 = (com.google.android.gms.internal.cast.L) r1     // Catch: com.google.android.gms.dynamite.DynamiteModule.a -> L25
            return r1
        L1f:
            com.google.android.gms.internal.cast.K r1 = new com.google.android.gms.internal.cast.K     // Catch: com.google.android.gms.dynamite.DynamiteModule.a -> L25
            r1.<init>(r3, r0)     // Catch: com.google.android.gms.dynamite.DynamiteModule.a -> L25
            return r1
        L25:
            r3 = move-exception
            ce.f r0 = new ce.f
            r0.<init>(r3)
            throw r0
    }
}
