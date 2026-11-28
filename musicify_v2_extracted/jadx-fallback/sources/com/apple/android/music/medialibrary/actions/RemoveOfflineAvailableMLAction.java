package com.apple.android.music.medialibrary.actions;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoveOfflineAvailableMLAction extends D9.q {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f45405m = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.apple.android.music.model.BaseContentItem f45406g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.String f45407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f45408i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f45409j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f45410k;
    public final java.lang.String l;

    /* JADX INFO: compiled from: MusicApp */
    public static class RemoveOfflineAvailableFailedMLEvent extends E9.b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends E9.b {
    }

    public RemoveOfflineAvailableMLAction(com.apple.android.music.model.BaseContentItem r6, boolean r7, boolean r8, boolean r9, com.apple.android.medialibrary.library.MediaLibrary.e r10, int r11, long r12) {
            r5 = this;
            r5.<init>()
            r0 = 0
            r5.f2831c = r0
            r5.f2832d = r0
            r1 = -1
            r5.f2834f = r1
            r5.f2833e = r7
            r5.f45406g = r6
            long r1 = r6.getPersistentId()
            r3 = 0
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r7 <= 0) goto L1a
            r0 = 1
        L1a:
            r5.f45408i = r0
            if (r0 == 0) goto L27
            long r0 = r6.getPersistentId()
            java.lang.String r7 = java.lang.String.valueOf(r0)
            goto L2b
        L27:
            java.lang.String r7 = r6.getId()
        L2b:
            r5.f45407h = r7
            int r7 = r6.getContentType()
            r5.f45409j = r7
            r5.f2805a = r8
            r5.f45410k = r9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RemoveOfflineAvailableMLAction type "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = " DownloadProxyCallback:"
            r0.append(r7)
            r0.append(r8)
            java.lang.String r7 = " InLibraryMode:"
            r0.append(r7)
            r0.append(r9)
            java.lang.String r7 = " contentType: "
            r0.append(r7)
            r0.append(r10)
            java.lang.String r7 = " playlistEntityChangedEvent: "
            r0.append(r7)
            r0.append(r11)
            java.lang.String r7 = " entityPID: "
            r0.append(r7)
            r0.append(r12)
            java.lang.String r7 = " title: "
            r0.append(r7)
            java.lang.String r6 = r6.getTitle()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r5.l = r6
            return
    }

    @Override // D9.q, D9.e
    public final void a() {
            r2 = this;
            super.a()
            java.lang.String r0 = "RemoveOfflineAvailableMLAction9 ERROR while removing an entity "
            com.apple.android.music.model.BaseContentItem r1 = r2.f45406g
            r2.q(r1, r0)
            return
    }

    @Override // D9.e
    public final void e(Dh.e<com.apple.android.medialibrary.results.SVMediaError> r7) {
            r6 = this;
            boolean r7 = r6.f45408i     // Catch: java.lang.Exception -> L2c
            int r3 = r6.f45409j
            java.lang.String r0 = r6.f45407h
            if (r7 != 0) goto L1a
            zh.m r7 = F9.o.m(r3, r0)     // Catch: java.lang.Exception -> L2c
            C2.f r0 = new C2.f     // Catch: java.lang.Exception -> L2c
            r0.<init>(r6)     // Catch: java.lang.Exception -> L2c
            C2.g r1 = new C2.g     // Catch: java.lang.Exception -> L2c
            r1.<init>(r6)     // Catch: java.lang.Exception -> L2c
            r7.j(r0, r1)     // Catch: java.lang.Exception -> L2c
            return
        L1a:
            r7 = r0
            android.content.Context r0 = r6.f2806b     // Catch: java.lang.Exception -> L2c
            long r1 = java.lang.Long.parseLong(r7)     // Catch: java.lang.Exception -> L2c
            D9.n r5 = new D9.n     // Catch: java.lang.Exception -> L2c
            r5.<init>(r6)     // Catch: java.lang.Exception -> L2c
            java.lang.String r4 = r6.l     // Catch: java.lang.Exception -> L2c
            p379s8.j.b(r0, r1, r3, r4, r5)     // Catch: java.lang.Exception -> L2c
            return
        L2c:
            r6.a()
            return
    }

    @Override // D9.e
    public final java.lang.Object f() {
            r4 = this;
            r0 = 0
            com.apple.android.music.model.BaseContentItem r1 = r4.f45406g
            r1.setLoading(r0)
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1.setProgress(r0)
            r0 = 1
            r1.setDownloaded(r0)
            boolean r0 = r4.f45408i
            java.lang.String r4 = r4.f45407h
            if (r0 == 0) goto L28
            com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent r0 = new com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction$RemoveOfflineAvailableFailedMLEvent
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            long r2 = r4.longValue()
            int r4 = r1.getContentType()
            r1 = 0
            r0.<init>(r4, r2, r1)
            return r0
        L28:
            com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction$a r0 = new com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction$a
            int r1 = r1.getContentType()
            r2 = 0
            r0.<init>(r1, r2, r4)
            return r0
    }

    @Override // D9.e
    public final java.lang.Object g() {
            r4 = this;
            boolean r0 = r4.f2805a
            com.apple.android.music.model.BaseContentItem r1 = r4.f45406g
            if (r0 != 0) goto La
            r0 = 1
            r1.setLoading(r0)
        La:
            boolean r0 = r4.f45408i
            java.lang.String r4 = r4.f45407h
            if (r0 == 0) goto L23
            com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction$a r0 = new com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction$a
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            long r2 = r4.longValue()
            int r4 = r1.getContentType()
            r1 = 0
            r0.<init>(r4, r2, r1)
            return r0
        L23:
            com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction$a r0 = new com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction$a
            int r1 = r1.getContentType()
            r2 = 0
            r0.<init>(r1, r2, r4)
            return r0
    }

    @Override // D9.e
    public final java.lang.Object h() {
            r5 = this;
            com.apple.android.music.model.BaseContentItem r0 = r5.f45406g
            r1 = 0
            r0.setLoading(r1)
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.setProgress(r2)
            r0.setDownloaded(r1)
            boolean r1 = r5.f45408i
            java.lang.String r5 = r5.f45407h
            if (r1 == 0) goto L2a
            com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r1 = new com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent
            java.lang.String r2 = r0.getId()
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            long r3 = r5.longValue()
            int r5 = r0.getContentType()
            r1.<init>(r5, r3, r2)
            goto L2f
        L2a:
            com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r1 = new com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent
            r1.<init>(r5)
        L2f:
            r0.getCollectionPersistentId()
            return r1
    }

    @Override // D9.e
    public final int i() {
            r0 = this;
            r0 = 37
            return r0
    }

    @Override // D9.e
    public final int j() {
            r0 = this;
            r0 = 43
            return r0
    }

    @Override // D9.e
    public final int k() {
            r0 = this;
            r0 = 44
            return r0
    }

    @Override // D9.q
    public final int n() {
            r1 = this;
            com.apple.android.music.model.BaseContentItem r1 = r1.f45406g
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
            r1 = 2132019792(0x7f140a50, float:1.9677929E38)
            return r1
        L29:
            r1 = 2132019793(0x7f140a51, float:1.967793E38)
            return r1
        L2d:
            r1 = 2132019798(0x7f140a56, float:1.9677941E38)
            return r1
        L31:
            r1 = 2132019799(0x7f140a57, float:1.9677943E38)
            return r1
        L35:
            r1 = 2132019796(0x7f140a54, float:1.9677937E38)
            return r1
        L39:
            r1 = 2132019791(0x7f140a4f, float:1.9677927E38)
            return r1
        L3d:
            r1 = 2132019794(0x7f140a52, float:1.9677933E38)
            return r1
        L41:
            r1 = 2132019797(0x7f140a55, float:1.967794E38)
            return r1
    }

    public final void p(M6.d r4, boolean r5) {
            r3 = this;
            com.apple.android.medialibrary.library.MediaLibrary$d r0 = com.apple.android.medialibrary.library.MediaLibrary.d.SourceLibraryPage
            r1 = 3
            int r2 = r3.f45409j
            if (r2 == r1) goto La
            r1 = 5
            if (r2 != r1) goto L10
        La:
            boolean r1 = r3.f45410k
            if (r1 != 0) goto L10
            com.apple.android.medialibrary.library.MediaLibrary$d r0 = com.apple.android.medialibrary.library.MediaLibrary.d.SourceStorePage
        L10:
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            if (r1 != 0) goto L31
            r3.a()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "RemoveOfflineAvailableMLAction clearItemDownloadState skipped: MediaLibrary instance is null for entity with type "
            r5.<init>(r0)
            com.apple.android.medialibrary.library.MediaLibrary$e r4 = r4.c()
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            com.apple.android.music.model.BaseContentItem r5 = r3.f45406g
            r3.q(r5, r4)
            return
        L31:
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            zh.m r0 = r1.u(r4, r0)
            D9.l r1 = new D9.l
            r1.<init>(r3, r5, r4)
            D9.m r5 = new D9.m
            r5.<init>(r3, r4)
            r0.j(r1, r5)
            return
    }

    public final void q(com.apple.android.music.model.BaseContentItem r6, java.lang.String r7) {
            r5 = this;
            java.lang.String r0 = ""
            if (r6 == 0) goto L9
            java.lang.String r1 = r6.getTitle()
            goto La
        L9:
            r1 = r0
        La:
            if (r6 == 0) goto L10
            java.lang.String r0 = r6.getId()
        L10:
            if (r6 == 0) goto L17
            long r2 = r6.getPersistentId()
            goto L19
        L17:
            r2 = -1
        L19:
            if (r6 == 0) goto L23
            boolean r6 = r6.isDownloaded()
            if (r6 == 0) goto L23
            r6 = 1
            goto L24
        L23:
            r6 = 0
        L24:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r7)
            java.lang.String r7 = ", Title: "
            r4.append(r7)
            r4.append(r1)
            java.lang.String r7 = " id: "
            r4.append(r7)
            r4.append(r0)
            java.lang.String r7 = " pid "
            java.lang.String r0 = " downloaded: "
            J3.B.c(r4, r7, r2, r0)
            r4.append(r6)
            java.lang.String r6 = " reason: "
            r4.append(r6)
            java.lang.String r5 = r5.l
            r4.append(r5)
            java.lang.String r5 = r4.toString()
            p080dc.c.e(r5)
            return
    }
}
