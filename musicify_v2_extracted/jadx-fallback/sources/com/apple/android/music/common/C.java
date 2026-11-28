package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C<T> implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.B f40402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p452w6.c, kotlin.Unit> f40403b;

    public C(com.apple.android.music.common.B r1, p308oi.l<? super p452w6.c, kotlin.Unit> r2) {
            r0 = this;
            r0.<init>()
            r0.f40402a = r1
            r0.f40403b = r2
            return
    }

    @Override // Dh.e
    public final void accept(java.lang.Object r4) {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r4 = (com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState) r4
            java.lang.String r0 = "mediaLibraryState"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.IMPORT_IN_PROGRESS
            if (r4 == r0) goto L16
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.RESET_SYNC_IMPORT_IN_PROGRESS
            if (r4 == r0) goto L16
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r4 != r0) goto L14
            goto L16
        L14:
            r0 = 0
            goto L17
        L16:
            r0 = 1
        L17:
            com.apple.android.music.common.B r1 = r3.f40402a
            java.lang.String r2 = r1.f40332d
            r4.toString()
            if (r0 == 0) goto L55
            com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
            oi.l<w6.c, kotlin.Unit> r3 = r3.f40403b
            if (r4 != 0) goto L2d
            r4 = 0
            r3.invoke(r4)
            goto L4d
        L2d:
            com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
            zh.l r0 = p502yh.a.a()
            Xh.b r4 = r4.f37788r
            Kh.p r4 = r4.i(r0)
            com.apple.android.music.common.A r0 = new com.apple.android.music.common.A
            r0.<init>(r1, r3)
            com.apple.android.music.common.D0 r3 = new com.apple.android.music.common.D0
            r3.<init>()
            com.apple.android.music.common.D0$a r3 = r3.a()
            Hh.i r3 = r4.j(r0, r3)
            r1.f40330b = r3
        L4d:
            Hh.i r3 = r1.f40329a
            if (r3 == 0) goto L60
            Eh.b.a(r3)
            return
        L55:
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r3 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.ERROR
            if (r3 != r4) goto L60
            Hh.i r3 = r1.f40329a
            if (r3 == 0) goto L60
            Eh.b.a(r3)
        L60:
            return
    }
}
