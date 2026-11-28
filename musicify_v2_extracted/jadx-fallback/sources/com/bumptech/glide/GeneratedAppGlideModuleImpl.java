package com.bumptech.glide;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
final class GeneratedAppGlideModuleImpl extends com.bumptech.glide.GeneratedAppGlideModule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.glidecomponents.ImageGlideModule f52341a;

    public GeneratedAppGlideModuleImpl(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            com.apple.android.music.glidecomponents.ImageGlideModule r1 = new com.apple.android.music.glidecomponents.ImageGlideModule
            r1.<init>()
            r0.f52341a = r1
            java.lang.String r0 = "Glide"
            r1 = 3
            android.util.Log.isLoggable(r0, r1)
            return
    }

    @Override // Yc.c
    public final void a(android.content.Context r2, com.bumptech.glide.c r3, com.bumptech.glide.h r4) {
            r1 = this;
            com.bumptech.glide.integration.okhttp3.a r0 = new com.bumptech.glide.integration.okhttp3.a
            r0.<init>()
            r0.a(r2, r3, r4)
            com.apple.android.music.glidecomponents.ImageGlideModule r1 = r1.f52341a
            r1.a(r2, r3, r4)
            return
    }

    @Override // Yc.a
    public final void b(android.content.Context r1, com.bumptech.glide.d r2) {
            r0 = this;
            com.apple.android.music.glidecomponents.ImageGlideModule r0 = r0.f52341a
            r0.b(r1, r2)
            return
    }

    @Override // Yc.a
    public final boolean c() {
            r0 = this;
            com.apple.android.music.glidecomponents.ImageGlideModule r0 = r0.f52341a
            r0.getClass()
            r0 = 0
            return r0
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    public final java.util.Set<java.lang.Class<?>> d() {
            r0 = this;
            java.util.Set r0 = java.util.Collections.EMPTY_SET
            return r0
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    public final Xc.i.b e() {
            r0 = this;
            com.bumptech.glide.a r0 = new com.bumptech.glide.a
            r0.<init>()
            return r0
    }
}
