package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AssetManager f52428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f52429c;

    public b(AssetManager assetManager, String str) {
        this.f52428b = assetManager;
        this.f52427a = str;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
        T t9 = this.f52429c;
        if (t9 == null) {
            return;
        }
        try {
            c(t9);
        } catch (IOException unused) {
        }
    }

    public abstract void c(T t9) throws IOException;

    @Override // com.bumptech.glide.load.data.d
    public final Ic.a d() {
        return Ic.a.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(com.bumptech.glide.g gVar, d.a<? super T> aVar) {
        try {
            T tF = f(this.f52428b, this.f52427a);
            this.f52429c = tF;
            aVar.f(tF);
        } catch (IOException e10) {
            Log.isLoggable("AssetPathFetcher", 3);
            aVar.c(e10);
        }
    }

    public abstract T f(AssetManager assetManager, String str) throws IOException;

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
    }
}
