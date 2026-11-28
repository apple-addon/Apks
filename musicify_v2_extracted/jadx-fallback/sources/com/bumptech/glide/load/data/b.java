package com.bumptech.glide.load.data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> implements com.bumptech.glide.load.data.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f52427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.res.AssetManager f52428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f52429c;

    public b(android.content.res.AssetManager r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f52428b = r1
            r0.f52427a = r2
            return
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
            r1 = this;
            T r0 = r1.f52429c
            if (r0 != 0) goto L5
            goto L8
        L5:
            r1.c(r0)     // Catch: java.io.IOException -> L8
        L8:
            return
    }

    public abstract void c(T r1) throws java.io.IOException;

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
            r0 = this;
            return
    }

    @Override // com.bumptech.glide.load.data.d
    public final Ic.a d() {
            r0 = this;
            Ic.a r0 = Ic.a.LOCAL
            return r0
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(com.bumptech.glide.g r2, com.bumptech.glide.load.data.d.a<? super T> r3) {
            r1 = this;
            android.content.res.AssetManager r2 = r1.f52428b     // Catch: java.io.IOException -> Le
            java.lang.String r0 = r1.f52427a     // Catch: java.io.IOException -> Le
            java.lang.Object r2 = r1.f(r2, r0)     // Catch: java.io.IOException -> Le
            r1.f52429c = r2     // Catch: java.io.IOException -> Le
            r3.f(r2)     // Catch: java.io.IOException -> Le
            return
        Le:
            r1 = move-exception
            java.lang.String r2 = "AssetPathFetcher"
            r0 = 3
            android.util.Log.isLoggable(r2, r0)
            r3.c(r1)
            return
    }

    public abstract T f(android.content.res.AssetManager r1, java.lang.String r2) throws java.io.IOException;
}
