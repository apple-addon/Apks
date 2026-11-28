package com.apple.android.music.glidecomponents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ImageGlideModule extends Yc.a {
    public ImageGlideModule() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // Yc.c
    public final void a(android.content.Context r3, com.bumptech.glide.c r4, com.bumptech.glide.h r5) {
            r2 = this;
            jk.y$a r2 = new jk.y$a
            r2.<init>()
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS
            r0 = 15
            r2.b(r0, r3)
            r2.a(r0, r3)
            I.k1 r3 = new I.k1
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MINUTES
            r0 = 15
            r3.<init>(r0, r4)
            r2.f61524b = r3
            jk.y r3 = new jk.y
            r3.<init>(r2)
            com.bumptech.glide.integration.okhttp3.b$a r2 = new com.bumptech.glide.integration.okhttp3.b$a
            r2.<init>(r3)
            r5.j(r2)
            com.apple.android.music.glidecomponents.a$a r2 = new com.apple.android.music.glidecomponents.a$a
            r2.<init>()
            java.lang.Class<V8.d> r3 = V8.d.class
            java.lang.Class<java.io.InputStream> r4 = java.io.InputStream.class
            r5.c(r3, r4, r2)
            com.apple.android.music.glidecomponents.b$a r2 = new com.apple.android.music.glidecomponents.b$a
            r2.<init>()
            java.lang.Class<V8.e> r3 = V8.e.class
            r5.c(r3, r4, r2)
            return
    }

    @Override // Yc.a
    public final void b(android.content.Context r1, com.bumptech.glide.d r2) {
            r0 = this;
            Nc.a r0 = Nc.a.a()
            r2.f52357g = r0
            return
    }
}
