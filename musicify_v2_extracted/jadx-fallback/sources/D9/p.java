package D9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends D9.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f2824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.apple.android.medialibrary.library.MediaLibrary.f f2826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f2827f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f2828g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.apple.android.music.model.BaseContentItem f2829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2830i;

    public p(com.apple.android.music.model.BaseContentItem r3, com.apple.android.medialibrary.library.MediaLibrary.f r4, int r5) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f2828g = r0
            java.lang.String r0 = r3.getId()
            r2.f2824c = r0
            r2.f2826e = r4
            int r4 = r3.getContentType()
            r2.f2825d = r4
            r2.f2829h = r3
            r2.f2827f = r5
            boolean r4 = r3 instanceof com.apple.android.music.model.BasePlaybackItem
            if (r4 == 0) goto L26
            r4 = r3
            com.apple.android.music.model.BasePlaybackItem r4 = (com.apple.android.music.model.BasePlaybackItem) r4
            int r4 = r4.getPlaybackEndpointType()
            r5 = 2
            if (r4 == r5) goto L37
        L26:
            int r4 = r3.getContentType()
            r5 = 6
            if (r4 != r5) goto L44
            long r4 = r3.getPersistentId()
            r0 = 0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 <= 0) goto L44
        L37:
            r4 = 1
            r2.f2828g = r4
            long r3 = r3.getPersistentId()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r2.f2824c = r3
        L44:
            return
    }

    @Override // D9.e
    public final void e(Dh.e<com.apple.android.medialibrary.results.SVMediaError> r4) {
            r3 = this;
            java.lang.String r4 = r3.f2824c
            boolean r0 = r3.f2828g
            int r1 = r3.f2825d
            com.apple.android.music.model.BaseContentItem r2 = r3.f2829h
            M6.d r4 = F9.o.k(r4, r1, r0, r2)
            if (r4 == 0) goto L1d
            com.apple.android.medialibrary.library.MediaLibrary$f r0 = r3.f2826e
            int r0 = r0.e()
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNativePtr r1 = r4.f12307a
            com.apple.android.medialibrary.javanative.medialibrary.query.SVItemInfo$SVItemInfoNative r1 = r1.get()
            r1.setLikeState(r0)
        L1d:
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            java.util.List r4 = java.util.Collections.singletonList(r4)
            java.util.List r1 = java.util.Collections.singletonList(r2)
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            zh.m r4 = r0.b(r4, r1)
            D9.o r0 = new D9.o
            r1 = 0
            r0.<init>(r3, r1)
            com.apple.android.music.common.D0 r3 = new com.apple.android.music.common.D0
            r3.<init>()
            com.apple.android.music.common.D0$a r3 = r3.a()
            r4.j(r0, r3)
            return
    }

    @Override // D9.e
    public final java.lang.Object f() {
            r1 = this;
            E9.a r0 = new E9.a
            java.lang.String r1 = r1.f2824c
            r0.<init>(r1)
            return r0
    }

    @Override // D9.e
    public final java.lang.Object h() {
            r6 = this;
            com.apple.android.music.model.BaseContentItem r0 = r6.f2829h
            r0.getTitle()
            r0.getId()
            int r1 = r6.f2827f
            r0.setLikeState(r1)
            r2 = 1
            if (r1 == r2) goto L63
            r2 = 2
            if (r1 == r2) goto L3d
            r2 = 3
            if (r1 == r2) goto L17
            goto L8c
        L17:
            lh.b r1 = p248lh.b.b()
            com.apple.android.music.events.SnackBarEvent r3 = new com.apple.android.music.events.SnackBarEvent
            W7.d$c r4 = W7.d.c.SUGGEST_LESS
            int r5 = r0.getContentType()
            r3.<init>(r4, r5)
            r1.f(r3)
            com.apple.android.music.common.v0 r1 = new com.apple.android.music.common.v0
            java.lang.String r0 = r0.getId()
            r1.<init>(r0, r2)
            Qj.k0 r0 = com.apple.android.music.common.activity.F.f41212a
            P9.c r0 = new P9.c
            r0.<init>(r1)
            P9.f.a(r0)
            goto L8c
        L3d:
            lh.b r1 = p248lh.b.b()
            com.apple.android.music.events.SnackBarEvent r3 = new com.apple.android.music.events.SnackBarEvent
            W7.d$c r4 = W7.d.c.FAVORITE
            int r5 = r0.getContentType()
            r3.<init>(r4, r5)
            r1.f(r3)
            com.apple.android.music.common.v0 r1 = new com.apple.android.music.common.v0
            java.lang.String r0 = r0.getId()
            r1.<init>(r0, r2)
            Qj.k0 r0 = com.apple.android.music.common.activity.F.f41212a
            P9.c r0 = new P9.c
            r0.<init>(r1)
            P9.f.a(r0)
            goto L8c
        L63:
            boolean r1 = r6.f2830i
            if (r1 == 0) goto L79
            lh.b r1 = p248lh.b.b()
            com.apple.android.music.events.SnackBarEvent r3 = new com.apple.android.music.events.SnackBarEvent
            W7.d$c r4 = W7.d.c.UNDO_FAVORITE
            int r5 = r0.getContentType()
            r3.<init>(r4, r5)
            r1.f(r3)
        L79:
            com.apple.android.music.common.v0 r1 = new com.apple.android.music.common.v0
            java.lang.String r0 = r0.getId()
            r1.<init>(r0, r2)
            Qj.k0 r0 = com.apple.android.music.common.activity.F.f41212a
            P9.c r0 = new P9.c
            r0.<init>(r1)
            P9.f.a(r0)
        L8c:
            com.apple.android.music.medialibrary.events.ItemLoveSuccessMLEvent r0 = new com.apple.android.music.medialibrary.events.ItemLoveSuccessMLEvent
            com.apple.android.medialibrary.library.MediaLibrary$f r1 = r6.f2826e
            java.lang.String r6 = r6.f2824c
            r0.<init>(r6, r1)
            return r0
    }

    @Override // D9.e
    public final int i() {
            r0 = this;
            r0 = 86
            return r0
    }

    @Override // D9.e
    public final int k() {
            r0 = this;
            r0 = 33
            return r0
    }
}
