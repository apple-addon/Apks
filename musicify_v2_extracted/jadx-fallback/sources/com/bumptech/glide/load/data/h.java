package com.bumptech.glide.load.data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends com.bumptech.glide.load.data.b<android.content.res.AssetFileDescriptor> {
    @Override // com.bumptech.glide.load.data.d
    public final java.lang.Class<android.content.res.AssetFileDescriptor> a() {
            r0 = this;
            java.lang.Class<android.content.res.AssetFileDescriptor> r0 = android.content.res.AssetFileDescriptor.class
            return r0
    }

    @Override // com.bumptech.glide.load.data.b
    public final void c(android.content.res.AssetFileDescriptor r1) throws java.io.IOException {
            r0 = this;
            android.content.res.AssetFileDescriptor r1 = (android.content.res.AssetFileDescriptor) r1
            r1.close()
            return
    }

    @Override // com.bumptech.glide.load.data.b
    public final android.content.res.AssetFileDescriptor f(android.content.res.AssetManager r1, java.lang.String r2) throws java.io.IOException {
            r0 = this;
            android.content.res.AssetFileDescriptor r0 = r1.openFd(r2)
            return r0
    }
}
