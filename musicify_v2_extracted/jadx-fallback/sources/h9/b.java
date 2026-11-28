package h9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Dh.g<com.apple.android.medialibrary.results.SVMediaError, p522zh.m<com.apple.android.mediaservices.utils.b<com.apple.android.medialibrary.results.l>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M6.d f59085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h9.c f59086b;

    public b(h9.c r1, M6.d r2) {
            r0 = this;
            r0.<init>()
            r0.f59086b = r1
            r0.f59085a = r2
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final p522zh.m<com.apple.android.mediaservices.utils.b<com.apple.android.medialibrary.results.l>> mo3apply(com.apple.android.medialibrary.results.SVMediaError r3) throws java.lang.Throwable {
            r2 = this;
            com.apple.android.medialibrary.results.SVMediaError r3 = (com.apple.android.medialibrary.results.SVMediaError) r3
            com.apple.android.medialibrary.results.SVMediaError$a r3 = r3.code()
            com.apple.android.medialibrary.results.SVMediaError$a r0 = com.apple.android.medialibrary.results.SVMediaError.a.NoError
            r1 = 0
            if (r3 != r0) goto L3d
            N6.f$a r3 = new N6.f$a
            r3.<init>()
            h9.c r0 = r2.f59086b
            boolean r0 = r0.f41701h
            r3.f13181f = r0
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            if (r0 != 0) goto L26
            com.apple.android.mediaservices.utils.b r2 = new com.apple.android.mediaservices.utils.b
            r2.<init>(r1)
            Mh.k r2 = p522zh.m.g(r2)
            return r2
        L26:
            N6.f r1 = new N6.f
            r1.<init>(r3)
            M6.d r2 = r2.f59085a
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r2 = r0.e(r2, r1)
            C3.c0 r3 = new C3.c0
            r3.<init>()
            Mh.l r2 = r2.h(r3)
            return r2
        L3d:
            com.apple.android.mediaservices.utils.b r2 = new com.apple.android.mediaservices.utils.b
            r2.<init>(r1)
            Mh.k r2 = p522zh.m.g(r2)
            return r2
    }
}
