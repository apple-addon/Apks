package com.bumptech.glide.load.data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m extends com.bumptech.glide.load.data.b<java.io.InputStream> {
    @Override // com.bumptech.glide.load.data.d
    public final java.lang.Class<java.io.InputStream> a() {
            r0 = this;
            java.lang.Class<java.io.InputStream> r0 = java.io.InputStream.class
            return r0
    }

    @Override // com.bumptech.glide.load.data.b
    public final void c(java.io.InputStream r1) throws java.io.IOException {
            r0 = this;
            java.io.InputStream r1 = (java.io.InputStream) r1
            r1.close()
            return
    }

    @Override // com.bumptech.glide.load.data.b
    public final java.io.InputStream f(android.content.res.AssetManager r1, java.lang.String r2) throws java.io.IOException {
            r0 = this;
            java.io.InputStream r0 = r1.open(r2)
            return r0
    }
}
