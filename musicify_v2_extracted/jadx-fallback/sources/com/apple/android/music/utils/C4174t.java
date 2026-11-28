package com.apple.android.music.utils;

/* JADX INFO: renamed from: com.apple.android.music.utils.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4174t<T> implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.utils.C4172s f51431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.utils.C4172s.a f51432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f51433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f51434d;

    public C4174t(com.apple.android.music.utils.C4172s r1, com.apple.android.music.utils.C4172s.a r2, long r3, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f51431a = r1
            r0.f51432b = r2
            r0.f51433c = r3
            r0.f51434d = r5
            return
    }

    @Override // Dh.e
    public final void accept(java.lang.Object r5) {
            r4 = this;
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r5 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            com.apple.android.music.utils.s r1 = r4.f51431a
            if (r5 != r0) goto L20
            com.apple.android.music.utils.s$b r5 = com.apple.android.music.utils.C4172s.f51405c
            boolean r5 = r4.f51434d
            com.apple.android.music.utils.s$a r0 = r4.f51432b
            long r2 = r4.f51433c
            r1.e(r0, r2, r5)
            Hh.i r4 = r1.f51409a
            if (r4 == 0) goto L2b
            Eh.b.a(r4)
            return
        L20:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r5 != r4) goto L2b
            Hh.i r4 = r1.f51409a
            if (r4 == 0) goto L2b
            Eh.b.a(r4)
        L2b:
            return
    }
}
