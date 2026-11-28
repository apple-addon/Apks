package com.apple.android.music.medialibrary.actions;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RemoveFromLibraryMLAction extends D9.q {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.String f45401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.apple.android.music.model.BaseContentItem f45402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f45403i;

    /* JADX INFO: compiled from: MusicApp */
    public static class RemoveFromLibraryStartMLEvent extends E9.b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction f45404a;

        public a(com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction r1) {
                r0 = this;
                r0.<init>()
                r0.f45404a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction r0 = r0.f45404a
                com.apple.android.music.model.BaseContentItem r0 = r0.f45402h
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
                F9.o.a(r0, r1)
                return
        }
    }

    public RemoveFromLibraryMLAction(com.apple.android.music.model.BaseContentItem r3) {
            r2 = this;
            r2.<init>()
            r2.f45402h = r3
            long r0 = r3.getPersistentId()
            r2.f45403i = r0
            return
    }

    @Override // D9.e
    public final void e(Dh.e<com.apple.android.medialibrary.results.SVMediaError> r4) {
            r3 = this;
            com.apple.android.music.model.BaseContentItem r0 = r3.f45402h
            int r1 = r0.getContentType()
            r2 = 8
            if (r1 == r2) goto L27
            int r1 = r0.getContentType()
            r2 = 5
            if (r1 == r2) goto L27
            int r0 = r0.getContentType()
            r1 = 7
            if (r0 != r1) goto L19
            goto L27
        L19:
            Mh.l r0 = r3.p()
            C2.b r1 = new C2.b
            r2 = 1
            r1.<init>(r3, r2)
            r0.j(r4, r1)
            return
        L27:
            Mh.l r3 = r3.p()
            com.apple.android.music.common.D0 r0 = new com.apple.android.music.common.D0
            r0.<init>()
            com.apple.android.music.common.D0$a r0 = r0.a()
            r3.j(r4, r0)
            return
    }

    @Override // D9.e
    public final java.lang.Object f() {
            r6 = this;
            r0 = 0
            com.apple.android.music.model.BaseContentItem r1 = r6.f45402h
            r1.setLoading(r0)
            long r2 = r1.getPersistentId()
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L15
            long r2 = r6.f45403i
            r1.setPersistentId(r2)
        L15:
            com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r6 = new com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent
            java.lang.String r0 = r1.getId()
            long r1 = r1.getPersistentId()
            r6.<init>(r0, r1)
            return r6
    }

    @Override // D9.e
    public final java.lang.Object g() {
            r4 = this;
            r0 = 1
            com.apple.android.music.model.BaseContentItem r4 = r4.f45402h
            r4.setLoading(r0)
            com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction$RemoveFromLibraryStartMLEvent r0 = new com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction$RemoveFromLibraryStartMLEvent
            java.lang.String r1 = r4.getId()
            long r2 = r4.getPersistentId()
            int r4 = r4.getContentType()
            r0.<init>(r4, r2, r1)
            return r0
    }

    @Override // D9.e
    public final java.lang.Object h() {
            r6 = this;
            com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r0 = new com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent
            com.apple.android.music.model.BaseContentItem r1 = r6.f45402h
            java.lang.String r2 = r1.getId()
            long r3 = r1.getPersistentId()
            int r5 = r1.getContentType()
            r0.<init>(r5, r3, r2)
            r2 = -1
            r0.f45413d = r2
            r1.getArtistPersistentId()
            int r6 = r6.f2834f
            r0.f45413d = r6
            r6 = 0
            r1.setInLibrary(r6)
            r2 = 0
            r1.setPersistentId(r2)
            r1.setDownloaded(r6)
            r1.setLoading(r6)
            return r0
    }

    @Override // D9.e
    public final int i() {
            r0 = this;
            r0 = 39
            return r0
    }

    @Override // D9.e
    public final int j() {
            r0 = this;
            r0 = 42
            return r0
    }

    @Override // D9.e
    public final int k() {
            r0 = this;
            r0 = 29
            return r0
    }

    @Override // D9.q
    public android.view.View.OnClickListener l() {
            r1 = this;
            com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction$a r0 = new com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction$a
            r0.<init>(r1)
            return r0
    }

    @Override // D9.q
    public final int n() {
            r1 = this;
            com.apple.android.music.model.BaseContentItem r1 = r1.f45402h
            int r1 = r1.getContentType()
            r0 = 1
            if (r1 == r0) goto L41
            r0 = 2
            if (r1 == r0) goto L3d
            r0 = 3
            if (r1 == r0) goto L39
            r0 = 4
            if (r1 == r0) goto L35
            r0 = 5
            if (r1 == r0) goto L39
            r0 = 26
            if (r1 == r0) goto L31
            r0 = 27
            if (r1 == r0) goto L2d
            r0 = 30
            if (r1 == r0) goto L29
            r0 = 33
            if (r1 == r0) goto L31
            r1 = 2132019802(0x7f140a5a, float:1.967795E38)
            return r1
        L29:
            r1 = 2132019803(0x7f140a5b, float:1.9677951E38)
            return r1
        L2d:
            r1 = 2132019807(0x7f140a5f, float:1.967796E38)
            return r1
        L31:
            r1 = 2132019808(0x7f140a60, float:1.9677961E38)
            return r1
        L35:
            r1 = 2132019805(0x7f140a5d, float:1.9677955E38)
            return r1
        L39:
            r1 = 2132019801(0x7f140a59, float:1.9677947E38)
            return r1
        L3d:
            r1 = 2132019804(0x7f140a5c, float:1.9677953E38)
            return r1
        L41:
            r1 = 2132019806(0x7f140a5e, float:1.9677957E38)
            return r1
    }

    public final Mh.l p() {
            r3 = this;
            com.apple.android.music.model.BaseContentItem r0 = r3.f45402h
            M6.d r1 = F9.o.j(r0)
            r2 = 0
            r0.setInLibrary(r2)
            int r3 = r3.f2834f
            if (r3 < 0) goto Lf
            r2 = 1
        Lf:
            com.apple.android.medialibrary.library.MediaLibrary r3 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r3 = (com.apple.android.medialibrary.library.a) r3
            zh.m r3 = r3.m(r1, r2)
            D9.f r0 = new D9.f
            r0.<init>()
            Mh.l r3 = r3.h(r0)
            return r3
    }
}
