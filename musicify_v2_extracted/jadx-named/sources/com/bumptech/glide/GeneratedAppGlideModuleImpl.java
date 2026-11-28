package com.bumptech.glide;

import android.content.Context;
import android.util.Log;
import com.apple.android.music.glidecomponents.ImageGlideModule;
import com.bumptech.glide.integration.okhttp3.C16274a;
import java.util.Collections;
import java.util.Set;
import p489Xc.C7802i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
final class GeneratedAppGlideModuleImpl extends GeneratedAppGlideModule {

    /* JADX INFO: renamed from: a */
    public final ImageGlideModule f53755a = new ImageGlideModule();

    public GeneratedAppGlideModuleImpl(Context context) {
        Log.isLoggable("Glide", 3);
    }

    @Override // p509Yc.AbstractC7979c
    /* JADX INFO: renamed from: a */
    public final void mo10425a(Context context, ComponentCallbacks2C16267c componentCallbacks2C16267c, C16272h c16272h) {
        new C16274a().mo10425a(context, componentCallbacks2C16267c, c16272h);
        this.f53755a.mo10425a(context, componentCallbacks2C16267c, c16272h);
    }

    @Override // p509Yc.AbstractC7977a
    /* JADX INFO: renamed from: b */
    public final void mo10422b(Context context, C16268d c16268d) {
        this.f53755a.mo10422b(context, c16268d);
    }

    @Override // p509Yc.AbstractC7977a
    /* JADX INFO: renamed from: c */
    public final boolean mo10423c() {
        this.f53755a.getClass();
        return false;
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* JADX INFO: renamed from: d */
    public final Set<Class<?>> mo20089d() {
        return Collections.EMPTY_SET;
    }

    @Override // com.bumptech.glide.GeneratedAppGlideModule
    /* JADX INFO: renamed from: e */
    public final C7802i.b mo20090e() {
        return new C16265a();
    }
}
