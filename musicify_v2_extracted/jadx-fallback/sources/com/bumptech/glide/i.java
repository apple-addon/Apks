package com.bumptech.glide;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements p103ed.g<com.bumptech.glide.h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f52389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.bumptech.glide.c f52390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.List f52391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Yc.a f52392d;

    public i(com.bumptech.glide.c r1, java.util.List r2, Yc.a r3) {
            r0 = this;
            r0.<init>()
            r0.f52390b = r1
            r0.f52391c = r2
            r0.f52392d = r3
            return
    }

    @Override // p103ed.g
    public final com.bumptech.glide.h get() {
            r4 = this;
            boolean r0 = r4.f52389a
            if (r0 != 0) goto L24
            java.lang.String r0 = "Glide registry"
            p415u5.a.b(r0)
            r0 = 1
            r4.f52389a = r0
            r0 = 0
            com.bumptech.glide.c r1 = r4.f52390b     // Catch: java.lang.Throwable -> L1d
            java.util.List r2 = r4.f52391c     // Catch: java.lang.Throwable -> L1d
            Yc.a r3 = r4.f52392d     // Catch: java.lang.Throwable -> L1d
            com.bumptech.glide.h r1 = com.bumptech.glide.j.a(r1, r2, r3)     // Catch: java.lang.Throwable -> L1d
            r4.f52389a = r0
            android.os.Trace.endSection()
            return r1
        L1d:
            r1 = move-exception
            r4.f52389a = r0
            android.os.Trace.endSection()
            throw r1
        L24:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!"
            r4.<init>(r0)
            throw r4
    }
}
