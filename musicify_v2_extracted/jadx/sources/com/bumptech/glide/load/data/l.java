package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l<T> implements d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f52448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ContentResolver f52449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f52450c;

    public l(ContentResolver contentResolver, Uri uri) {
        this.f52449b = contentResolver;
        this.f52448a = uri;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
        T t9 = this.f52450c;
        if (t9 != null) {
            try {
                c(t9);
            } catch (IOException unused) {
            }
        }
    }

    public abstract void c(T t9) throws IOException;

    @Override // com.bumptech.glide.load.data.d
    public final Ic.a d() {
        return Ic.a.LOCAL;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Object] */
    @Override // com.bumptech.glide.load.data.d
    public final void e(com.bumptech.glide.g gVar, d.a<? super T> aVar) {
        try {
            ?? r10 = (T) f(this.f52449b, this.f52448a);
            this.f52450c = r10;
            aVar.f(r10);
        } catch (FileNotFoundException e10) {
            Log.isLoggable("LocalUriFetcher", 3);
            aVar.c(e10);
        }
    }

    public abstract Object f(ContentResolver contentResolver, Uri uri) throws FileNotFoundException;

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
    }
}
