package com.bumptech.glide.load.data;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import java.io.IOException;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16289h extends AbstractC16283b<AssetFileDescriptor> {
    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: a */
    public final Class<AssetFileDescriptor> mo3227a() {
        return AssetFileDescriptor.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC16283b
    /* JADX INFO: renamed from: c */
    public final void mo20123c(AssetFileDescriptor assetFileDescriptor) throws IOException {
        assetFileDescriptor.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC16283b
    /* JADX INFO: renamed from: f */
    public final AssetFileDescriptor mo20124f(AssetManager assetManager, String str) throws IOException {
        return assetManager.openFd(str);
    }
}
