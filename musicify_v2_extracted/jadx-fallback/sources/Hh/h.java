package Hh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h<T> implements p522zh.k<T>, Ah.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.k<? super T> f6323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Fh.a.e f6324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.common.views.C3555n0 f6325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ah.b f6326d;

    public h(p522zh.k r1, Fh.a.e r2, com.apple.android.music.common.views.C3555n0 r3) {
            r0 = this;
            r0.<init>()
            r0.f6323a = r1
            r0.f6324b = r2
            r0.f6325c = r3
            return
    }

    @Override // p522zh.k
    public final void a(Ah.b r3) {
            r2 = this;
            zh.k<? super T> r0 = r2.f6323a
            Fh.a$e r1 = r2.f6324b     // Catch: java.lang.Throwable -> L15
            r1.getClass()     // Catch: java.lang.Throwable -> L15
            Ah.b r1 = r2.f6326d
            boolean r1 = Eh.b.p(r1, r3)
            if (r1 == 0) goto L28
            r2.f6326d = r3
            r0.a(r2)
            return
        L15:
            r1 = move-exception
            Bh.b.j(r1)
            r3.dispose()
            Eh.b r3 = Eh.b.DISPOSED
            r2.f6326d = r3
            Eh.c r2 = Eh.c.INSTANCE
            r0.a(r2)
            r0.onError(r1)
        L28:
            return
    }

    @Override // p522zh.k
    public final void b() {
            r2 = this;
            Ah.b r0 = r2.f6326d
            Eh.b r1 = Eh.b.DISPOSED
            if (r0 == r1) goto Ld
            r2.f6326d = r1
            zh.k<? super T> r2 = r2.f6323a
            r2.b()
        Ld:
            return
    }

    @Override // p522zh.k
    public final void c(T r1) {
            r0 = this;
            zh.k<? super T> r0 = r0.f6323a
            r0.c(r1)
            return
    }

    @Override // Ah.b
    public final void dispose() {
            r2 = this;
            Ah.b r0 = r2.f6326d
            Eh.b r1 = Eh.b.DISPOSED
            if (r0 == r1) goto L18
            r2.f6326d = r1
            com.apple.android.music.common.views.n0 r2 = r2.f6325c     // Catch: java.lang.Throwable -> Le
            r2.run()     // Catch: java.lang.Throwable -> Le
            goto L15
        Le:
            r2 = move-exception
            Bh.b.j(r2)
            Vh.a.a(r2)
        L15:
            r0.dispose()
        L18:
            return
    }

    @Override // Ah.b
    public final boolean e() {
            r0 = this;
            Ah.b r0 = r0.f6326d
            boolean r0 = r0.e()
            return r0
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r3) {
            r2 = this;
            Ah.b r0 = r2.f6326d
            Eh.b r1 = Eh.b.DISPOSED
            if (r0 == r1) goto Le
            r2.f6326d = r1
            zh.k<? super T> r2 = r2.f6323a
            r2.onError(r3)
            return
        Le:
            Vh.a.a(r3)
            return
    }
}
