package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16294m extends AbstractC16283b<InputStream> {
    @Override // com.bumptech.glide.load.data.InterfaceC16285d
    /* JADX INFO: renamed from: a */
    public final Class<InputStream> mo3227a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.AbstractC16283b
    /* JADX INFO: renamed from: c */
    public final void mo20123c(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC16283b
    /* JADX INFO: renamed from: f */
    public final InputStream mo20124f(AssetManager assetManager, String str) throws IOException {
        return assetManager.open(str);
    }
}
