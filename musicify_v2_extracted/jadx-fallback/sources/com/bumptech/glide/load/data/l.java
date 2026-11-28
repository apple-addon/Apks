package com.bumptech.glide.load.data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class l<T> implements com.bumptech.glide.load.data.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.net.Uri f52448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.ContentResolver f52449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f52450c;

    public l(android.content.ContentResolver r1, android.net.Uri r2) {
            r0 = this;
            r0.<init>()
            r0.f52449b = r1
            r0.f52448a = r2
            return
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
            r1 = this;
            T r0 = r1.f52450c
            if (r0 == 0) goto L7
            r1.c(r0)     // Catch: java.io.IOException -> L7
        L7:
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
            android.net.Uri r2 = r1.f52448a     // Catch: java.io.FileNotFoundException -> Le
            android.content.ContentResolver r0 = r1.f52449b     // Catch: java.io.FileNotFoundException -> Le
            java.lang.Object r2 = r1.f(r0, r2)     // Catch: java.io.FileNotFoundException -> Le
            r1.f52450c = r2     // Catch: java.io.FileNotFoundException -> Le
            r3.f(r2)     // Catch: java.io.FileNotFoundException -> Le
            return
        Le:
            r1 = move-exception
            java.lang.String r2 = "LocalUriFetcher"
            r0 = 3
            android.util.Log.isLoggable(r2, r0)
            r3.c(r1)
            return
    }

    public abstract java.lang.Object f(android.content.ContentResolver r1, android.net.Uri r2) throws java.io.FileNotFoundException;
}
