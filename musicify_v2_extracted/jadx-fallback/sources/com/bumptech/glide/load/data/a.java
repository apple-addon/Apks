package com.bumptech.glide.load.data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends com.bumptech.glide.load.data.l<android.content.res.AssetFileDescriptor> {
    @Override // com.bumptech.glide.load.data.d
    public final java.lang.Class<android.content.res.AssetFileDescriptor> a() {
            r0 = this;
            java.lang.Class<android.content.res.AssetFileDescriptor> r0 = android.content.res.AssetFileDescriptor.class
            return r0
    }

    @Override // com.bumptech.glide.load.data.l
    public final void c(android.content.res.AssetFileDescriptor r1) throws java.io.IOException {
            r0 = this;
            android.content.res.AssetFileDescriptor r1 = (android.content.res.AssetFileDescriptor) r1
            r1.close()
            return
    }

    @Override // com.bumptech.glide.load.data.l
    public final java.lang.Object f(android.content.ContentResolver r1, android.net.Uri r2) throws java.io.FileNotFoundException {
            r0 = this;
            java.lang.String r0 = "r"
            android.content.res.AssetFileDescriptor r0 = r1.openAssetFileDescriptor(r2, r0)
            if (r0 == 0) goto L9
            return r0
        L9:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException
            java.lang.String r1 = "FileDescriptor is null for: "
            java.lang.String r1 = J3.C.e(r2, r1)
            r0.<init>(r1)
            throw r0
    }
}
