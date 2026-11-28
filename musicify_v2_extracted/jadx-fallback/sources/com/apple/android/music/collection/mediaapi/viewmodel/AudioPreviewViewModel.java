package com.apple.android.music.collection.mediaapi.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003R*\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040\u001d8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/AudioPreviewViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "progress", "", "updatePreviewPlayProgress", "(F)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "item", "playPreviewForEntity", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "resetPreviewState", "onCleared", "Lz0/t0;", "itemPreviewed", "Lz0/t0;", "getItemPreviewed", "()Lz0/t0;", "setItemPreviewed", "(Lz0/t0;)V", "Lb8/c;", "previewPlayer", "Lb8/c;", "getPreviewPlayer", "()Lb8/c;", "setPreviewPlayer", "(Lb8/c;)V", "LQj/j0;", "_previewProgressStateFlow", "LQj/j0;", "getPreviewProgressStateFlow", "()LQj/j0;", "previewProgressStateFlow", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioPreviewViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    private Qj.j0<java.lang.Float> _previewProgressStateFlow;
    private p506z0.InterfaceC7000t0<com.apple.android.music.mediaapi.models.MediaEntity> itemPreviewed;
    private p032b8.c previewPlayer;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$playPreviewForEntity$1", f = "AudioPreviewViewModel.kt", l = {52, 64}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f39392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel f39393c;

        /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$playPreviewForEntity$1$1", f = "AudioPreviewViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class C0466a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel f39394a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f39395b;

            public C0466a(com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel.a.C0466a> r3) {
                    r0 = this;
                    r0.f39394a = r1
                    r0.f39395b = r2
                    r1 = 2
                    r0.<init>(r1, r3)
                    return
            }

            @Override // p150gi.a
            public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                    r1 = this;
                    com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$a$a r2 = new com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$a$a
                    com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r0 = r1.f39394a
                    java.lang.String r1 = r1.f39395b
                    r2.<init>(r0, r1, r3)
                    return r2
            }

            @Override // p308oi.p
            public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                    r0 = this;
                    Nj.G r1 = (Nj.G) r1
                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                    kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                    com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$a$a r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel.a.C0466a) r0
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    java.lang.Object r0 = r0.invokeSuspend(r1)
                    return r0
            }

            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                    r1 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    p020ai.r.b(r2)
                    com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r2 = r1.f39394a
                    b8.c r2 = r2.getPreviewPlayer()
                    if (r2 == 0) goto L12
                    java.lang.String r1 = r1.f39395b
                    r2.a(r1)
                L12:
                    kotlin.Unit r1 = kotlin.Unit.f62964a
                    return r1
            }
        }

        public a(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel.a> r3) {
                r0 = this;
                r0.f39392b = r1
                r0.f39393c = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$a r2 = new com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$a
                com.apple.android.music.mediaapi.models.MediaEntity r0 = r1.f39392b
                com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r1 = r1.f39393c
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$a r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f39391a
                com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r2 = r9.f39393c
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L21
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                p020ai.r.b(r10)
                goto Ldd
            L14:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1c:
                p020ai.r.b(r10)
                goto L9f
            L21:
                p020ai.r.b(r10)
                com.apple.android.music.mediaapi.models.MediaEntity r10 = r9.f39392b
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r10.getAttributes()
                if (r1 == 0) goto L31
                java.lang.Boolean r6 = java.lang.Boolean.TRUE
                r1.setPreviewPlaying(r6)
            L31:
                z0.t0 r1 = r2.getItemPreviewed()
                r1.setValue(r10)
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r10.getAttributes()
                if (r1 == 0) goto L51
                java.util.List r1 = r1.getPreviews()
                if (r1 == 0) goto L51
                java.lang.Object r1 = p042bi.v.d0(r1)
                com.apple.android.music.mediaapi.models.internals.Preview r1 = (com.apple.android.music.mediaapi.models.internals.Preview) r1
                if (r1 == 0) goto L51
                java.lang.String r1 = r1.getUrl()
                goto L52
            L51:
                r1 = r5
            L52:
                if (r1 == 0) goto L76
                int r1 = r1.length()
                if (r1 != 0) goto L5b
                goto L76
            L5b:
                com.apple.android.music.mediaapi.models.internals.Attributes r10 = r10.getAttributes()
                if (r10 == 0) goto L74
                java.util.List r10 = r10.getPreviews()
                if (r10 == 0) goto L74
                java.lang.Object r10 = p042bi.v.d0(r10)
                com.apple.android.music.mediaapi.models.internals.Preview r10 = (com.apple.android.music.mediaapi.models.internals.Preview) r10
                if (r10 == 0) goto L74
                java.lang.String r10 = r10.getUrl()
                goto Lc9
            L74:
                r10 = r5
                goto Lc9
            L76:
                com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r1 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
                com.apple.android.music.mediaapi.repository.MediaApiRepository r1 = r1.getInstance()
                java.lang.String r6 = r10.getType()
                kotlin.jvm.internal.l.d(r6)
                java.lang.String r10 = r10.catalogId()
                kotlin.jvm.internal.l.d(r10)
                java.util.List r10 = Bd.c.l(r10)
                java.lang.String r7 = "extend[songs]"
                java.lang.String r8 = "preview"
                java.util.Map r7 = F9.d.a(r7, r8)
                r9.f39391a = r4
                java.lang.Object r10 = r1.getEntitiesWithIds(r6, r10, r7, r9)
                if (r10 != r0) goto L9f
                goto Ldc
            L9f:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r10 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r10
                if (r10 == 0) goto L74
                com.apple.android.music.mediaapi.models.MediaEntity[] r10 = r10.getData()
                if (r10 == 0) goto L74
                java.lang.Object r10 = p042bi.n.S(r10)
                com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
                if (r10 == 0) goto L74
                com.apple.android.music.mediaapi.models.internals.Attributes r10 = r10.getAttributes()
                if (r10 == 0) goto L74
                java.util.List r10 = r10.getPreviews()
                if (r10 == 0) goto L74
                java.lang.Object r10 = p042bi.v.d0(r10)
                com.apple.android.music.mediaapi.models.internals.Preview r10 = (com.apple.android.music.mediaapi.models.internals.Preview) r10
                if (r10 == 0) goto L74
                java.lang.String r10 = r10.getUrl()
            Lc9:
                if (r10 == 0) goto Ldd
                Xj.c r1 = Nj.Y.f13596a
                Oj.e r1 = Uj.q.f22955a
                com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$a$a r4 = new com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$a$a
                r4.<init>(r2, r10, r5)
                r9.f39391a = r3
                java.lang.Object r9 = Nj.C1699g.f(r1, r4, r9)
                if (r9 != r0) goto Ldd
            Ldc:
                return r0
            Ldd:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    public AudioPreviewViewModel() {
            r1 = this;
            r1.<init>()
            r0 = 0
            z0.C0 r0 = C4.f.h(r0)
            r1.itemPreviewed = r0
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            Qj.y0 r0 = Qj.z0.a(r0)
            r1._previewProgressStateFlow = r0
            return
    }

    public final p506z0.InterfaceC7000t0<com.apple.android.music.mediaapi.models.MediaEntity> getItemPreviewed() {
            r0 = this;
            z0.t0<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.itemPreviewed
            return r0
    }

    public final p032b8.c getPreviewPlayer() {
            r0 = this;
            b8.c r0 = r0.previewPlayer
            return r0
    }

    public final Qj.j0<java.lang.Float> getPreviewProgressStateFlow() {
            r0 = this;
            Qj.j0<java.lang.Float> r0 = r0._previewProgressStateFlow
            return r0
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
            r3 = this;
            super.onCleared()
            z0.t0<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r3.itemPreviewed
            r1 = 0
            r0.setValue(r1)
            b8.c r0 = r3.previewPlayer
            if (r0 == 0) goto L15
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r2 = r0.f35390b
            r2.stop()
            r0.c()
        L15:
            b8.c r0 = r3.previewPlayer
            if (r0 == 0) goto L1c
            r0.b()
        L1c:
            r3.previewPlayer = r1
            return
    }

    public final void playPreviewForEntity(com.apple.android.music.mediaapi.models.MediaEntity r5) {
            r4 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r5, r0)
            b8.c r0 = r4.previewPlayer
            java.util.Objects.toString(r0)
            z0.t0<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r4.itemPreviewed
            java.lang.Object r0 = r0.getValue()
            r1 = 0
            if (r5 != r0) goto L31
            z0.t0<com.apple.android.music.mediaapi.models.MediaEntity> r5 = r4.itemPreviewed
            r5.setValue(r1)
            Qj.j0 r5 = r4.getPreviewProgressStateFlow()
            r0 = 0
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r5.setValue(r0)
            b8.c r4 = r4.previewPlayer
            if (r4 == 0) goto L30
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r5 = r4.f35390b
            r5.pause()
            r4.c()
        L30:
            return
        L31:
            Qj.j0<java.lang.Float> r0 = r4._previewProgressStateFlow
            r2 = 1008981770(0x3c23d70a, float:0.01)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r0.setValue(r2)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$a r3 = new com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel$a
            r3.<init>(r5, r4, r1)
            r4 = 2
            Nj.C1699g.c(r0, r2, r1, r3, r4)
            return
    }

    public final void resetPreviewState() {
            r2 = this;
            z0.t0<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r2.itemPreviewed
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            if (r0 == 0) goto L15
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L15
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setPreviewPlaying(r1)
        L15:
            z0.t0<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r2.itemPreviewed
            r1 = 0
            r0.setValue(r1)
            b8.c r2 = r2.previewPlayer
            if (r2 == 0) goto L27
            com.apple.android.music.playback.controller.SimpleMediaPlayerController r0 = r2.f35390b
            r0.stop()
            r2.c()
        L27:
            return
    }

    public final void setItemPreviewed(p506z0.InterfaceC7000t0<com.apple.android.music.mediaapi.models.MediaEntity> r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.itemPreviewed = r2
            return
    }

    public final void setPreviewPlayer(p032b8.c r1) {
            r0 = this;
            r0.previewPlayer = r1
            return
    }

    public final void updatePreviewPlayProgress(float r4) {
            r3 = this;
            z0.t0<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r3.itemPreviewed
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            r1 = 100
            if (r0 == 0) goto L1c
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L1c
            float r2 = (float) r1
            float r2 = r4 / r2
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            r0.setPreviewProgress(r2)
        L1c:
            r0 = 0
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 <= 0) goto L2d
            Qj.j0<java.lang.Float> r2 = r3._previewProgressStateFlow
            float r1 = (float) r1
            float r1 = r4 / r1
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r2.setValue(r1)
        L2d:
            r1 = 1120403456(0x42c80000, float:100.0)
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 < 0) goto L5f
            z0.t0<com.apple.android.music.mediaapi.models.MediaEntity> r4 = r3.itemPreviewed
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            if (r4 == 0) goto L48
            com.apple.android.music.mediaapi.models.internals.Attributes r4 = r4.getAttributes()
            if (r4 == 0) goto L48
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r4.setPreviewPlaying(r1)
        L48:
            z0.t0<com.apple.android.music.mediaapi.models.MediaEntity> r3 = r3.itemPreviewed
            java.lang.Object r3 = r3.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            if (r3 == 0) goto L5f
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L5f
            java.lang.Float r4 = java.lang.Float.valueOf(r0)
            r3.setPreviewProgress(r4)
        L5f:
            return
    }
}
