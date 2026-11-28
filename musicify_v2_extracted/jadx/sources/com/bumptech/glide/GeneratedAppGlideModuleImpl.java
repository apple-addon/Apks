package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import com.apple.android.music.glidecomponents.ImageGlideModule;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageGlideModule f52341a = new ImageGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        Log.isLoggable("Glide", 3);
    }

    @Override // Yc.c
    public final void a(Context context, c cVar, h hVar) {
        new com.bumptech.glide.integration.okhttp3.a().a(context, cVar, hVar);
        this.f52341a.a(context, cVar, hVar);
    }

    @Override // Yc.a
    public final void b(Context context, d dVar) {
        this.f52341a.b(context, dVar);
    }

    @Override // Yc.a
    public final boolean c() {
        this.f52341a.getClass();
        return false;
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    public final Set<Class<?>> d() {
        return Collections.EMPTY_SET;
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    public final Xc.i.b e() {
        return new a();
    }
}
