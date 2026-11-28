package com.apple.android.music.songcredits2.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001cB\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R#\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/songcredits2/viewmodel/SongCreditsViewModel;", "Landroidx/lifecycle/b0;", "", "songId", "Lgb/b;", "dataSource", "<init>", "(Ljava/lang/String;Lgb/b;)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getSongCreditsData", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Ljava/lang/String;", "LPj/h;", "", "loadPage", "LPj/h;", "songCredits", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "LQj/x0;", "Lcom/apple/android/music/songcredits2/viewmodel/a;", "songCreditsUiState", "LQj/x0;", "getSongCreditsUiState", "()LQj/x0;", "getSongCreditsUiState$annotations", "()V", "Companion", "a", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SongCreditsViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    public static final com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel.a Companion = null;
    private static final java.lang.String TAG = "SongCreditsViewModel";
    private final Pj.h<kotlin.Unit> loadPage;
    private com.apple.android.music.mediaapi.models.MediaEntity songCredits;
    private final Qj.x0<com.apple.android.music.songcredits2.viewmodel.a> songCreditsUiState;
    private final java.lang.String songId;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements androidx.lifecycle.e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f50535a;

        public b(java.lang.String r1) {
                r0 = this;
                r0.<init>()
                r0.f50535a = r1
                return
        }

        @Override // androidx.lifecycle.e0.c
        public final <T extends androidx.lifecycle.b0> T a(java.lang.Class<T> r3) {
                r2 = this;
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r3 = new com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel
                r0 = 2
                java.lang.String r2 = r2.f50535a
                r1 = 0
                r3.<init>(r2, r1, r0, r1)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$songCreditsUiState$1", f = "SongCreditsViewModel.kt", l = {65}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<? super kotlin.Unit>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel f50537b;

        public c(com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel.c> r2) {
                r0 = this;
                r0.f50537b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$c r1 = new com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$c
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r0 = r0.f50537b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super kotlin.Unit> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Qj.h r1 = (Qj.InterfaceC1833h) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$c r0 = (com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f50536a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L29
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r4 = r3.f50537b
                Pj.h r4 = com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel.access$getLoadPage$p(r4)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                r3.f50536a = r2
                java.lang.Object r3 = r4.I(r1, r3)
                if (r3 != r0) goto L29
                return r0
            L29:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$songCreditsUiState$2$1", f = "SongCreditsViewModel.kt", l = {}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<com.apple.android.music.mediaapi.repository.MediaApiResponse, kotlin.coroutines.Continuation<? super com.apple.android.music.songcredits2.viewmodel.a>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel f50539b;

        public d(com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel.d> r2) {
                r0 = this;
                r0.f50539b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$d r0 = new com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$d
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r1 = r1.f50539b
                r0.<init>(r1, r3)
                r0.f50538a = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, kotlin.coroutines.Continuation<? super com.apple.android.music.songcredits2.viewmodel.a> r2) {
                r0 = this;
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$d r0 = (com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
                r24 = this;
                r0 = r24
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r25)
                java.lang.Object r1 = r0.f50538a
                com.apple.android.music.mediaapi.repository.MediaApiResponse r1 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r1
                r2 = 0
                if (r1 == 0) goto L1b
                com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r1.getData()
                if (r3 == 0) goto L1b
                java.lang.Object r3 = p042bi.n.S(r3)
                com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
                goto L1c
            L1b:
                r3 = r2
            L1c:
                if (r1 == 0) goto L28
                com.apple.android.music.mediaapi.models.Error[] r4 = r1.getErrors()
                if (r4 == 0) goto L2b
                int r4 = r4.length
                if (r4 != 0) goto L28
                goto L2b
            L28:
                r6 = r2
                goto L2a0
            L2b:
                if (r3 != 0) goto L2e
                goto L28
            L2e:
                java.lang.String r6 = r3.getImageUrl()
                java.lang.String r1 = r3.getArtworkBGColor()
                if (r1 == 0) goto L47
                int r1 = com.apple.android.music.utils.F.o(r1)
                long r4 = F3.m.c(r1)
                V0.y r1 = new V0.y
                r1.<init>(r4)
                r7 = r1
                goto L48
            L47:
                r7 = r2
            L48:
                java.lang.String r8 = r3.getTitle()
                java.lang.String r9 = r3.getSubtitle()
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r3.getAttributes()
                if (r1 == 0) goto L5c
                java.lang.String r1 = r1.getAlbumName()
                r10 = r1
                goto L5d
            L5c:
                r10 = r2
            L5d:
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r3.getAttributes()
                if (r1 == 0) goto L69
                java.util.Date r1 = r1.getReleaseDate()
                r11 = r1
                goto L6a
            L69:
                r11 = r2
            L6a:
                ib.d r5 = new ib.d
                r5.<init>(r6, r7, r8, r9, r10, r11)
                java.util.Map r1 = r3.getRelationships()
                if (r1 == 0) goto L8a
                java.lang.String r4 = "credits"
                java.lang.Object r1 = r1.get(r4)
                com.apple.android.music.mediaapi.models.internals.Relationship r1 = (com.apple.android.music.mediaapi.models.internals.Relationship) r1
                if (r1 == 0) goto L8a
                com.apple.android.music.mediaapi.models.MediaEntity[] r1 = r1.getEntities()
                if (r1 == 0) goto L8a
                java.util.List r1 = p042bi.n.m0(r1)
                goto L8b
            L8a:
                r1 = r2
            L8b:
                com.apple.android.music.mediaapi.models.internals.Attributes r4 = r3.getAttributes()
                if (r4 == 0) goto L9c
                java.lang.Boolean r4 = r4.getHasLyrics()
                if (r4 == 0) goto L9c
                boolean r4 = r4.booleanValue()
                goto L9d
            L9c:
                r4 = 0
            L9d:
                com.apple.android.music.mediaapi.models.internals.Attributes r7 = r3.getAttributes()
                if (r7 == 0) goto La8
                java.lang.Integer r7 = r7.getAudioTraits()
                goto La9
            La8:
                r7 = r2
            La9:
                com.apple.android.music.mediaapi.models.internals.Attributes r8 = r3.getAttributes()
                if (r8 == 0) goto Lb4
                com.apple.android.music.mediaapi.models.internals.AiTrait[] r8 = r8.getAiTraits()
                goto Lb5
            Lb4:
                r8 = r2
            Lb5:
                java.lang.String r12 = r3.getId()
                if (r12 != 0) goto Lc1
                com.apple.android.music.songcredits2.viewmodel.a$a r0 = new com.apple.android.music.songcredits2.viewmodel.a$a
                r0.<init>(r2)
                return r0
            Lc1:
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r0 = r0.f50539b
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel.access$setSongCredits$p(r0, r3)
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                if (r1 == 0) goto L1cf
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                java.util.Iterator r1 = r1.iterator()
            Ld3:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L1cf
                java.lang.Object r3 = r1.next()
                com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
                com.apple.android.music.mediaapi.models.internals.Attributes r9 = r3.getAttributes()
                if (r9 == 0) goto Leb
                java.lang.String r9 = r9.getTitleInTitleCase()
                if (r9 != 0) goto Lfd
            Leb:
                com.apple.android.music.mediaapi.models.internals.Attributes r9 = r3.getAttributes()
                if (r9 == 0) goto Lfc
                com.apple.android.music.mediaapi.models.internals.Title r9 = r9.getTitle()
                if (r9 == 0) goto Lfc
                java.lang.String r9 = r9.getStringForDisplay()
                goto Lfd
            Lfc:
                r9 = r2
            Lfd:
                java.util.Map r3 = r3.getRelationships()
                if (r3 == 0) goto L118
                java.lang.String r10 = "credit-artists"
                java.lang.Object r3 = r3.get(r10)
                com.apple.android.music.mediaapi.models.internals.Relationship r3 = (com.apple.android.music.mediaapi.models.internals.Relationship) r3
                if (r3 == 0) goto L118
                com.apple.android.music.mediaapi.models.MediaEntity[] r3 = r3.getEntities()
                if (r3 == 0) goto L118
                java.util.List r3 = p042bi.n.m0(r3)
                goto L119
            L118:
                r3 = r2
            L119:
                if (r3 == 0) goto L1bf
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.ArrayList r10 = new java.util.ArrayList
                r11 = 10
                int r11 = p042bi.p.A(r3, r11)
                r10.<init>(r11)
                java.util.Iterator r3 = r3.iterator()
            L12c:
                boolean r11 = r3.hasNext()
                if (r11 == 0) goto L1ba
                java.lang.Object r11 = r3.next()
                com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
                java.util.Map r13 = r11.getRelationships()
                if (r13 == 0) goto L156
                java.lang.String r14 = "artists"
                java.lang.Object r13 = r13.get(r14)
                com.apple.android.music.mediaapi.models.internals.Relationship r13 = (com.apple.android.music.mediaapi.models.internals.Relationship) r13
                if (r13 == 0) goto L156
                com.apple.android.music.mediaapi.models.MediaEntity[] r13 = r13.getEntities()
                if (r13 == 0) goto L156
                java.lang.Object r13 = p042bi.n.S(r13)
                com.apple.android.music.mediaapi.models.MediaEntity r13 = (com.apple.android.music.mediaapi.models.MediaEntity) r13
            L154:
                r14 = r10
                goto L158
            L156:
                r13 = r2
                goto L154
            L158:
                java.lang.String r10 = r11.getId()
                r15 = r13
                java.lang.String r13 = r11.getImageUrl()
                java.lang.String r16 = r11.getArtworkBGColor()
                if (r16 == 0) goto L17b
                int r16 = com.apple.android.music.utils.F.o(r16)
                r17 = r7
                long r6 = F3.m.c(r16)
                V0.y r2 = new V0.y
                r2.<init>(r6)
                r6 = r14
                r14 = r2
                r2 = r6
            L179:
                r6 = r15
                goto L180
            L17b:
                r17 = r7
                r2 = r14
                r14 = 0
                goto L179
            L180:
                java.lang.String r15 = r11.getTitle()
                boolean r7 = r11 instanceof com.apple.android.music.mediaapi.models.CreditArtist
                if (r7 == 0) goto L18c
                r7 = r11
                com.apple.android.music.mediaapi.models.CreditArtist r7 = (com.apple.android.music.mediaapi.models.CreditArtist) r7
                goto L18d
            L18c:
                r7 = 0
            L18d:
                if (r7 == 0) goto L1a7
                java.lang.String[] r18 = r7.getRoleNames()
                if (r18 == 0) goto L1a7
                r21 = 0
                r22 = 0
                java.lang.String r19 = ", "
                r20 = 0
                r23 = 62
                java.lang.String r7 = p042bi.n.b0(r18, r19, r20, r21, r22, r23)
                r16 = r7
            L1a5:
                r7 = r9
                goto L1aa
            L1a7:
                r16 = 0
                goto L1a5
            L1aa:
                ib.b$c r9 = new ib.b$c
                r11 = r6
                r9.<init>(r10, r11, r12, r13, r14, r15, r16)
                r2.add(r9)
                r10 = r2
                r9 = r7
                r7 = r17
                r2 = 0
                goto L12c
            L1ba:
                r2 = r10
            L1bb:
                r17 = r7
                r7 = r9
                goto L1c1
            L1bf:
                r10 = 0
                goto L1bb
            L1c1:
                ib.c r2 = new ib.c
                r3 = 0
                r2.<init>(r7, r10, r3)
                r0.add(r2)
                r7 = r17
                r2 = 0
                goto Ld3
            L1cf:
                r17 = r7
                if (r17 == 0) goto L251
                ib.c r1 = new ib.c
                com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
                r3 = 2132017690(0x7f14021a, float:1.9673666E38)
                java.lang.String r2 = r2.getString(r3)
                java.util.ArrayList r3 = new java.util.ArrayList
                r3.<init>()
                com.apple.android.music.model.AudioCapability r6 = com.apple.android.music.model.AudioCapability.HiResLossless
                r7 = r17
                boolean r6 = com.apple.android.music.util.AudioDeviceCapabilities.a(r7, r6)
                r9 = 2131232831(0x7f08083f, float:1.8081782E38)
                if (r6 == 0) goto L203
                ib.b$b r6 = new ib.b$b
                r10 = 2132019176(0x7f1407e8, float:1.967668E38)
                r11 = 2132019246(0x7f14082e, float:1.9676821E38)
                r6.<init>(r9, r10, r11)
                r3.add(r6)
                goto L219
            L203:
                com.apple.android.music.model.AudioCapability r6 = com.apple.android.music.model.AudioCapability.Lossless
                boolean r6 = com.apple.android.music.util.AudioDeviceCapabilities.a(r7, r6)
                if (r6 == 0) goto L219
                ib.b$b r6 = new ib.b$b
                r10 = 2132019177(0x7f1407e9, float:1.9676682E38)
                r11 = 2132019248(0x7f140830, float:1.9676826E38)
                r6.<init>(r9, r10, r11)
                r3.add(r6)
            L219:
                com.apple.android.music.model.AudioCapability r6 = com.apple.android.music.model.AudioCapability.DolbyAtmos
                boolean r6 = com.apple.android.music.util.AudioDeviceCapabilities.a(r7, r6)
                r9 = 2131232830(0x7f08083e, float:1.808178E38)
                if (r6 == 0) goto L234
                ib.b$b r6 = new ib.b$b
                r7 = 2132019242(0x7f14082a, float:1.9676813E38)
                r10 = 2132019241(0x7f140829, float:1.9676811E38)
                r6.<init>(r9, r7, r10)
                r3.add(r6)
            L232:
                r6 = 0
                goto L24b
            L234:
                com.apple.android.music.model.AudioCapability r6 = com.apple.android.music.model.AudioCapability.Surround
                boolean r6 = com.apple.android.music.util.AudioDeviceCapabilities.a(r7, r6)
                if (r6 == 0) goto L232
                ib.b$b r6 = new ib.b$b
                r7 = 2132019244(0x7f14082c, float:1.9676817E38)
                r10 = 2132019243(0x7f14082b, float:1.9676815E38)
                r6.<init>(r9, r7, r10)
                r3.add(r6)
                goto L232
            L24b:
                r1.<init>(r2, r3, r6)
                r0.add(r1)
            L251:
                if (r8 == 0) goto L29a
                int r1 = r8.length
                if (r1 != 0) goto L257
                goto L29a
            L257:
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
                r2 = 2132017545(0x7f140189, float:1.9673371E38)
                java.lang.String r1 = r1.getString(r2)
                android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
                r3 = 2132017544(0x7f140188, float:1.967337E38)
                java.lang.String r2 = r2.getString(r3)
                java.util.ArrayList r3 = new java.util.ArrayList
                int r6 = r8.length
                r3.<init>(r6)
                int r6 = r8.length
                r7 = 0
            L277:
                if (r7 >= r6) goto L292
                r9 = r8[r7]
                ib.b$a r10 = new ib.b$a
                java.lang.String r11 = r9.getKind()
                java.lang.String r13 = r9.getName()
                java.lang.String r9 = r9.getDescription()
                r10.<init>(r11, r13, r9)
                r3.add(r10)
                int r7 = r7 + 1
                goto L277
            L292:
                ib.c r6 = new ib.c
                r6.<init>(r1, r3, r2)
                r0.add(r6)
            L29a:
                com.apple.android.music.songcredits2.viewmodel.a$c r1 = new com.apple.android.music.songcredits2.viewmodel.a$c
                r1.<init>(r5, r4, r0, r12)
                return r1
            L2a0:
                com.apple.android.music.songcredits2.viewmodel.a$a r0 = new com.apple.android.music.songcredits2.viewmodel.a$a
                if (r1 == 0) goto L2af
                com.apple.android.music.mediaapi.models.Error[] r1 = r1.getErrors()
                if (r1 == 0) goto L2af
                java.util.List r2 = p042bi.n.m0(r1)
                goto L2b0
            L2af:
                r2 = r6
            L2b0:
                r0.<init>(r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$songCreditsUiState$3", f = "SongCreditsViewModel.kt", l = {108}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.songcredits2.viewmodel.a>, java.lang.Throwable, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f50541b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Throwable f50542c;

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.songcredits2.viewmodel.a> r2, java.lang.Throwable r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
                r1 = this;
                Qj.h r2 = (Qj.InterfaceC1833h) r2
                java.lang.Throwable r3 = (java.lang.Throwable) r3
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$e r1 = new com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$e
                r0 = 3
                r1.<init>(r0, r4)
                r1.f50541b = r2
                r1.f50542c = r3
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r1 = r1.invokeSuspend(r2)
                return r1
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f50540a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r5)
                goto L30
            Ld:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L15:
                p020ai.r.b(r5)
                Qj.h r5 = r4.f50541b
                java.lang.Throwable r1 = r4.f50542c
                r1.printStackTrace()
                com.apple.android.music.songcredits2.viewmodel.a$a r1 = new com.apple.android.music.songcredits2.viewmodel.a$a
                r3 = 0
                r1.<init>(r3)
                r4.f50541b = r3
                r4.f50540a = r2
                java.lang.Object r4 = r5.emit(r1, r4)
                if (r4 != r0) goto L30
                return r0
            L30:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$special$$inlined$flatMapLatest$1", f = "SongCreditsViewModel.kt", l = {189}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p308oi.q<Qj.InterfaceC1833h<? super com.apple.android.music.songcredits2.viewmodel.a>, kotlin.Unit, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Qj.InterfaceC1833h f50544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50545c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p143gb.b f50546d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel f50547e;

        public f(kotlin.coroutines.Continuation r1, p143gb.b r2, com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r3) {
                r0 = this;
                r0.f50546d = r2
                r0.f50547e = r3
                r2 = 3
                r0.<init>(r2, r1)
                return
        }

        @Override // p308oi.q
        public final java.lang.Object invoke(Qj.InterfaceC1833h<? super com.apple.android.music.songcredits2.viewmodel.a> r3, kotlin.Unit r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
                r2 = this;
                Qj.h r3 = (Qj.InterfaceC1833h) r3
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$f r0 = new com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$f
                gb.b r1 = r2.f50546d
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r2 = r2.f50547e
                r0.<init>(r5, r1, r2)
                r0.f50544b = r3
                r0.f50545c = r4
                kotlin.Unit r2 = kotlin.Unit.f62964a
                java.lang.Object r2 = r0.invokeSuspend(r2)
                return r2
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f50543a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r7)
                goto L49
            Ld:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L15:
                p020ai.r.b(r7)
                Qj.h r7 = r6.f50544b
                java.lang.Object r1 = r6.f50545c
                kotlin.Unit r1 = (kotlin.Unit) r1
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r1 = r6.f50547e
                java.lang.String r3 = com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel.access$getSongId$p(r1)
                gb.a r4 = new gb.a
                r5 = 0
                r4.<init>(r3, r5)
                Qj.m0 r3 = new Qj.m0
                r3.<init>(r4)
                Xj.c r4 = Nj.Y.f13596a
                Xj.b r4 = Xj.b.f26480b
                Qj.g r3 = com.apple.android.music.library3.Q0.z(r3, r4)
                com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$d r4 = new com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$d
                r4.<init>(r1, r5)
                Rj.k r1 = com.apple.android.music.library3.Q0.C(r3, r4)
                r6.f50543a = r2
                java.lang.Object r6 = com.apple.android.music.library3.Q0.q(r7, r1, r6)
                if (r6 != r0) goto L49
                return r0
            L49:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$a r0 = new com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$a
            r0.<init>()
            com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel.Companion = r0
            return
    }

    public SongCreditsViewModel(java.lang.String r4, p143gb.b r5) {
            r3 = this;
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.l.g(r5, r0)
            r3.<init>()
            r3.songId = r4
            r4 = -1
            r0 = 0
            r1 = 6
            Pj.c r4 = Pj.k.a(r4, r1, r0)
            r3.loadPage = r4
            Qj.c r4 = com.apple.android.music.library3.Q0.D(r4)
            com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$c r1 = new com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$c
            r1.<init>(r3, r0)
            Qj.y r2 = new Qj.y
            r2.<init>(r4, r1)
            com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$f r4 = new com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$f
            r4.<init>(r0, r5, r3)
            Rj.k r4 = com.apple.android.music.library3.Q0.H(r2, r4)
            com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$e r5 = new com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel$e
            r1 = 3
            r5.<init>(r1, r0)
            Qj.z r0 = new Qj.z
            r0.<init>(r4, r5)
            u3.a r4 = androidx.lifecycle.c0.a(r3)
            r5 = 2
            Qj.w0 r5 = Qj.u0.a.a(r5)
            com.apple.android.music.songcredits2.viewmodel.a$b r1 = com.apple.android.music.songcredits2.viewmodel.a.b.f50549a
            Qj.l0 r4 = com.apple.android.music.library3.Q0.E(r0, r4, r5, r1)
            r3.songCreditsUiState = r4
            return
    }

    public SongCreditsViewModel(java.lang.String r1, p143gb.b r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L9
            gb.b r2 = new gb.b
            r2.<init>()
        L9:
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ Pj.h access$getLoadPage$p(com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r0) {
            Pj.h<kotlin.Unit> r0 = r0.loadPage
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getSongId$p(com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r0) {
            java.lang.String r0 = r0.songId
            return r0
    }

    public static final /* synthetic */ void access$setSongCredits$p(com.apple.android.music.songcredits2.viewmodel.SongCreditsViewModel r0, com.apple.android.music.mediaapi.models.MediaEntity r1) {
            r0.songCredits = r1
            return
    }

    public static /* synthetic */ void getSongCreditsUiState$annotations() {
            return
    }

    public final com.apple.android.music.mediaapi.models.MediaEntity getSongCreditsData() {
            r0 = this;
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.songCredits
            return r0
    }

    public final Qj.x0<com.apple.android.music.songcredits2.viewmodel.a> getSongCreditsUiState() {
            r0 = this;
            Qj.x0<com.apple.android.music.songcredits2.viewmodel.a> r0 = r0.songCreditsUiState
            return r0
    }
}
