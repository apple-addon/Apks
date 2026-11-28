package com.apple.android.music.search.fragments.viewpager;

/* JADX INFO: renamed from: com.apple.android.music.search.fragments.viewpager.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4064c extends Sh.a<com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment f49003b;

    public C4064c(com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r1) {
            r0 = this;
            r0.f49003b = r1
            r0.<init>()
            return
    }

    @Override // p522zh.k
    public final void b() {
            r0 = this;
            int r0 = com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.f48885o0
            return
    }

    @Override // p522zh.k
    public final void c(java.lang.Object r3) {
            r2 = this;
            com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r3 = (com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent) r3
            java.lang.String r0 = "t"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.f48885o0
            com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment r2 = r2.f49003b
            int r3 = r3.f37761a
            r0 = 22
            if (r3 == r0) goto L4d
            r0 = 50
            if (r3 == r0) goto L21
            r0 = 30
            if (r3 == r0) goto L4d
            r0 = 31
            if (r3 == r0) goto L4d
            switch(r3) {
                case 60: goto L4d;
                case 61: goto L4d;
                case 62: goto L4d;
                default: goto L20;
            }
        L20:
            return
        L21:
            r2.y1()
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            r0 = 0
            if (r3 == 0) goto L33
            r1 = r3
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            boolean r1 = r1.E()
            goto L34
        L33:
            r1 = r0
        L34:
            if (r3 == 0) goto L3d
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            boolean r3 = r3.r()
            goto L3e
        L3d:
            r3 = r0
        L3e:
            if (r1 != 0) goto L49
            if (r3 == 0) goto L43
            goto L49
        L43:
            com.apple.android.music.library.LibraryBaseViewModel r2 = r2.f43790M
            r2.showErrorView(r0)
            return
        L49:
            r2.L1()
            return
        L4d:
            com.apple.android.music.common.views.Loader r3 = r2.f43792y
            if (r3 == 0) goto L54
            r3.b()
        L54:
            r2.y1()
            r3 = 1
            p202ja.Y.x(r3)
            r2.L1()
            return
    }

    @Override // p522zh.k
    public final void onError(java.lang.Throwable r1) {
            r0 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment.f48885o0
            return
    }
}
