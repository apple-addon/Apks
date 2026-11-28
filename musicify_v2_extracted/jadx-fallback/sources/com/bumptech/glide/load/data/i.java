package com.bumptech.glide.load.data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends com.bumptech.glide.load.data.l<android.os.ParcelFileDescriptor> {
    @Override // com.bumptech.glide.load.data.d
    public final java.lang.Class<android.os.ParcelFileDescriptor> a() {
            r0 = this;
            java.lang.Class<android.os.ParcelFileDescriptor> r0 = android.os.ParcelFileDescriptor.class
            return r0
    }

    @Override // com.bumptech.glide.load.data.l
    public final void c(android.os.ParcelFileDescriptor r1) throws java.io.IOException {
            r0 = this;
            android.os.ParcelFileDescriptor r1 = (android.os.ParcelFileDescriptor) r1
            r1.close()
            return
    }

    @Override // com.bumptech.glide.load.data.l
    public final java.lang.Object f(android.content.ContentResolver r1, android.net.Uri r2) throws java.io.FileNotFoundException {
            r0 = this;
            java.lang.String r0 = "r"
            android.content.res.AssetFileDescriptor r0 = r1.openAssetFileDescriptor(r2, r0)
            if (r0 == 0) goto Ld
            android.os.ParcelFileDescriptor r0 = r0.getParcelFileDescriptor()
            return r0
        Ld:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException
            java.lang.String r1 = "FileDescriptor is null for: "
            java.lang.String r1 = J3.C.e(r2, r1)
            r0.<init>(r1)
            throw r0
    }
}
