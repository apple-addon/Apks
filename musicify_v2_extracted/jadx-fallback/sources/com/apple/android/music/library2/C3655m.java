package com.apple.android.music.library2;

/* JADX INFO: renamed from: com.apple.android.music.library2.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3655m extends com.apple.android.music.common.C3492t0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ int f44269b0 = 0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final androidx.lifecycle.C f44270Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.apple.android.music.library2.LibraryViewModel f44271a0;

    /* JADX INFO: renamed from: com.apple.android.music.library2.m$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library2.LibraryMediaEntityViewController$onItemLongClicked$1", f = "LibraryMediaEntityViewController.kt", l = {85}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.library2.C3655m f44273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f44274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ android.view.View f44275d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f44276e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ android.os.Bundle f44277f;

        public a(com.apple.android.music.library2.C3655m r1, com.apple.android.music.mediaapi.models.MediaEntity r2, android.view.View r3, int r4, android.os.Bundle r5, kotlin.coroutines.Continuation<? super com.apple.android.music.library2.C3655m.a> r6) {
                r0 = this;
                r0.f44273b = r1
                r0.f44274c = r2
                r0.f44275d = r3
                r0.f44276e = r4
                r0.f44277f = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.android.music.library2.m$a r0 = new com.apple.android.music.library2.m$a
                int r4 = r7.f44276e
                android.os.Bundle r5 = r7.f44277f
                com.apple.android.music.library2.m r1 = r7.f44273b
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r7.f44274c
                android.view.View r3 = r7.f44275d
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library2.m$a r0 = (com.apple.android.music.library2.C3655m.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f44272a
                com.apple.android.music.mediaapi.models.MediaEntity r2 = r5.f44274c
                r3 = 1
                com.apple.android.music.library2.m r4 = r5.f44273b
                if (r1 == 0) goto L19
                if (r1 != r3) goto L11
                p020ai.r.b(r6)
                goto L2a
            L11:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L19:
                p020ai.r.b(r6)
                com.apple.android.music.library2.LibraryViewModel r6 = r4.f44271a0
                r1 = r2
                com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
                r5.f44272a = r3
                java.lang.Object r6 = r6.queryRepresentativeAlbumContent$app_fuseRelease(r1, r5)
                if (r6 != r0) goto L2a
                return r0
            L2a:
                com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
                int r0 = r5.f44276e
                android.view.View r1 = r5.f44275d
                if (r6 == 0) goto L36
                r4.s(r0, r1, r6)
                goto L3b
            L36:
                android.os.Bundle r5 = r5.f44277f
                com.apple.android.music.library2.C3655m.G0(r4, r2, r1, r0, r5)
            L3b:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public C3655m(android.content.Context r2, androidx.lifecycle.C r3, com.apple.android.music.library2.LibraryViewModel r4) {
            r1 = this;
            java.lang.String r0 = "ctx"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "viewLifecycleOwner"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "viewModel"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1.<init>(r2, r0)
            r1.f44270Z = r3
            r1.f44271a0 = r4
            return
    }

    public static kotlin.Unit F0(com.apple.android.music.library2.C3655m r0, com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2, int r3, android.os.Bundle r4, boolean r5) {
            if (r5 != 0) goto L5
            super.j(r1, r2, r3, r4)
        L5:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    public static final /* synthetic */ void G0(com.apple.android.music.library2.C3655m r0, com.apple.android.music.mediaapi.models.MediaEntity r1, android.view.View r2, int r3, android.os.Bundle r4) {
            super.q(r1, r2, r3, r4)
            return
    }

    @Override // com.apple.android.music.common.C3492t0, com.apple.android.music.common.S0
    public final void j(com.apple.android.music.mediaapi.models.MediaEntity r13, android.view.View r14, int r15, android.os.Bundle r16) {
            r12 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r14, r0)
            r5 = r16
            com.apple.android.music.model.CollectionItemView r0 = r13.toCollectionItemView(r5)
            int r4 = r13.getContentType()
            r6 = 26
            if (r4 != r6) goto L26
            boolean r4 = r0 instanceof com.apple.android.music.model.BaseShow
            if (r4 == 0) goto L26
            com.apple.android.music.model.BaseShow r0 = (com.apple.android.music.model.BaseShow) r0
            com.apple.android.music.common.activity.BaseActivity r2 = r12.K()
            r12.f0(r0, r2, r14)
            return
        L26:
            int r4 = r13.getContentType()
            r6 = 33
            r7 = 0
            if (r4 != r6) goto L37
            com.apple.android.music.common.activity.BaseActivity r2 = r12.K()
            r12.g0(r0, r2, r7, r14)
            return
        L37:
            boolean r0 = r13 instanceof com.apple.android.music.mediaapi.models.Album
            if (r0 == 0) goto Lb0
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r13.getLibraryAttributes()
            boolean r4 = r0 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            r6 = 0
            if (r4 == 0) goto L47
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r0
            goto L48
        L47:
            r0 = r6
        L48:
            if (r0 == 0) goto L4e
            int r7 = r0.getAlbumMediaType()
        L4e:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r13.getLibraryAttributes()
            boolean r4 = r0 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r4 == 0) goto L59
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r0
            goto L5a
        L59:
            r0 = r6
        L5a:
            r8 = 0
            if (r0 == 0) goto L63
            long r10 = r0.getRepresentativeItemPersistentId()
            goto L64
        L63:
            r10 = r8
        L64:
            com.apple.android.music.library2.LibraryViewModel r0 = r12.f44271a0
            com.apple.android.music.library.model.LibraryState r0 = r0.getCurrentLibraryState()
            com.apple.android.music.library.model.LibraryStateInterpretor$State r0 = com.apple.android.music.library.model.LibraryStateInterpretor.generateState(r0)
            boolean r0 = r0.isAddMusicMode()
            if (r0 == 0) goto L78
            super.j(r13, r14, r15, r16)
            return
        L78:
            int r0 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r0 <= 0) goto Lac
            r0 = 4
            if (r7 == r0) goto L82
            r0 = 1
            if (r7 != r0) goto Lac
        L82:
            com.apple.android.music.common.activity.BaseActivity r7 = r12.K()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            r8 = r13
            com.apple.android.music.mediaapi.models.Album r8 = (com.apple.android.music.mediaapi.models.Album) r8
            com.apple.android.music.library2.l r0 = new com.apple.android.music.library2.l
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.lifecycle.C r2 = r12.f44270Z
            androidx.lifecycle.x r9 = E.a.g(r2)
            r3 = r0
            com.apple.android.music.library2.n r0 = new com.apple.android.music.library2.n
            r5 = 0
            r1 = r12
            r4 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = 3
            Nj.C1699g.c(r9, r6, r6, r0, r1)
            return
        Lac:
            super.j(r13, r14, r15, r16)
            return
        Lb0:
            super.j(r13, r14, r15, r16)
            return
    }

    @Override // com.apple.android.music.common.C3492t0, com.apple.android.music.common.S0
    public final boolean q(com.apple.android.music.mediaapi.models.MediaEntity r11, android.view.View r12, int r13, android.os.Bundle r14) {
            r10 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r12, r0)
            boolean r0 = r11 instanceof com.apple.android.music.mediaapi.models.Album
            if (r0 == 0) goto L6e
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r0 = r11.getLibraryAttributes()
            boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            r2 = 0
            if (r1 == 0) goto L1a
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r0 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r0
            goto L1b
        L1a:
            r0 = r2
        L1b:
            if (r0 == 0) goto L22
            int r0 = r0.getAlbumMediaType()
            goto L23
        L22:
            r0 = 0
        L23:
            com.apple.android.music.mediaapi.models.internals.LibraryAttributes r1 = r11.getLibraryAttributes()
            boolean r3 = r1 instanceof com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes
            if (r3 == 0) goto L2e
            com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes r1 = (com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes) r1
            goto L2f
        L2e:
            r1 = r2
        L2f:
            r3 = 0
            if (r1 == 0) goto L38
            long r5 = r1.getRepresentativeItemPersistentId()
            goto L39
        L38:
            r5 = r3
        L39:
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 <= 0) goto L4c
            if (r0 != 0) goto L52
            java.lang.String r0 = r11.catalogId()
            java.lang.String r1 = "0"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L4c
            goto L52
        L4c:
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            goto L69
        L52:
            androidx.lifecycle.C r0 = r10.f44270Z
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.library2.m$a r3 = new com.apple.android.music.library2.m$a
            r9 = 0
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = 3
            Nj.C1699g.c(r0, r2, r2, r3, r10)
            r10 = 1
            return r10
        L69:
            boolean r10 = super.q(r5, r6, r7, r8)
            return r10
        L6e:
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            boolean r10 = super.q(r5, r6, r7, r8)
            return r10
    }
}
