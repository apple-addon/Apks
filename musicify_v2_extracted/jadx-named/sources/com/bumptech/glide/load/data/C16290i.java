package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import java.io.IOException;
import p195J3.C2448C;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16290i extends AbstractC16293l<ParcelFileDescriptor> {
    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: a */
    public final Class<ParcelFileDescriptor> mo3227a() {
        return ParcelFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC16293l
    /* JADX INFO: renamed from: c */
    public final void mo20121c(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        parcelFileDescriptor.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC16293l
    /* JADX INFO: renamed from: f */
    public final Object mo20122f(ContentResolver contentResolver, Uri uri) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
        if (assetFileDescriptorOpenAssetFileDescriptor != null) {
            return assetFileDescriptorOpenAssetFileDescriptor.getParcelFileDescriptor();
        }
        throw new FileNotFoundException(C2448C.m3856e(uri, "FileDescriptor is null for: "));
    }
}
