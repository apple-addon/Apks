package F9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements Dh.g<java.lang.Boolean, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p522zh.k<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> f4130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p522zh.k<com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState> f4131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p522zh.k f4132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p522zh.k f4133d;

    public p(p522zh.k r1, p522zh.k r2) {
            r0 = this;
            r0.<init>()
            r0.f4132c = r1
            r0.f4133d = r2
            r0.f4130a = r1
            r0.f4131b = r2
            return
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public final java.lang.Boolean mo3apply(java.lang.Boolean r8) throws java.lang.Throwable {
            r7 = this;
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r0 = r8.booleanValue()
            if (r0 == 0) goto L86
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            zh.k<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> r1 = r7.f4130a
            boolean r2 = r1 instanceof Sh.a
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L1e
            Sh.a r1 = (Sh.a) r1
            boolean r1 = r1.e()
            if (r1 == 0) goto L1e
            r1 = r4
            goto L1f
        L1e:
            r1 = r3
        L1f:
            zh.k<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> r2 = r7.f4130a
            r5 = 0
            if (r2 == 0) goto L49
            if (r1 != 0) goto L49
            r1 = r0
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            Xh.c r1 = r1.f37787q
            zh.l r2 = p502yh.a.a()
            Kh.p r1 = r1.i(r2)
            com.apple.android.music.common.D0 r2 = new com.apple.android.music.common.D0
            r2.<init>()
            com.apple.android.music.common.D0$a r2 = r2.a()
            Kh.e r6 = new Kh.e
            r6.<init>(r1, r2)
            zh.k<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> r1 = r7.f4130a
            r6.d(r1)
            r7.f4130a = r5
            goto L4c
        L49:
            java.util.Objects.toString(r2)
        L4c:
            zh.k<com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState> r1 = r7.f4131b
            boolean r2 = r1 instanceof Sh.a
            if (r2 == 0) goto L5b
            Sh.a r1 = (Sh.a) r1
            boolean r1 = r1.e()
            if (r1 == 0) goto L5b
            r3 = r4
        L5b:
            zh.k<com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState> r1 = r7.f4131b
            if (r1 == 0) goto L83
            if (r3 != 0) goto L83
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            Xh.c r0 = r0.f37786p
            zh.l r1 = p502yh.a.a()
            Kh.p r0 = r0.i(r1)
            com.apple.android.music.common.D0 r1 = new com.apple.android.music.common.D0
            r1.<init>()
            com.apple.android.music.common.D0$a r1 = r1.a()
            Kh.e r2 = new Kh.e
            r2.<init>(r0, r1)
            zh.k<com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState> r0 = r7.f4131b
            r2.d(r0)
            r7.f4131b = r5
            return r8
        L83:
            java.util.Objects.toString(r1)
        L86:
            return r8
    }
}
