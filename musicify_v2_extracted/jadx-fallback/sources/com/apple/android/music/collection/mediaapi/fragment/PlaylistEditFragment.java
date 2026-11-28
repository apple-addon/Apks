package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006%²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\t\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000b\u001a\u0004\u0018\u00010\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\f\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000e\u001a\u00020\r8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010\u0018\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001a\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\u001a\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001d8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u0004\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u001f\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010!\u001a\u0004\u0018\u00010 8\nX\u008a\u0084\u0002²\u0006\f\u0010\"\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;", "LYb/f;", "<init>", "()V", "", "isKeyboardOpen", "", "title", "dataLoaded", "showSavingLoader", "Lcom/apple/android/medialibrary/playlist/events/b;", "errorEvent", "selectMode", "Lq7/l;", "tracksMultiSelectMode", "LTa/n0;", "shaderState", "Lcom/apple/android/music/collection/mediaapi/viewmodel/j;", "editPlaylistState", "LV0/y;", "firstTrackColor", "refreshPlaylist", "", "numOfItemsInSession", "hideUndoRedoButtons", "hideAllToolbarButtons", "showLongPressMenuForPosition", "rationale", "backPressed", "Lkotlin/Pair;", "trackMovementIndexes", "isMotionEnabled", "LK6/b;", "safetyMessage", "hasRationale", "hasSafetyMessage", "hasHeader", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaylistEditFragment extends Yb.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.util.HashMap<java.lang.String, java.lang.String> f38861e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.HashMap<java.lang.String, java.lang.String> f38862f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f38864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Integer f38865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.k f38866d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$PlaylistEditView$1$1", f = "PlaylistEditFragment.kt", l = {449}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38867a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f38868b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f38869a;

            public a(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f38869a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                    r8 = this;
                    com.apple.android.music.collection.mediaapi.viewmodel.t r9 = (com.apple.android.music.collection.mediaapi.viewmodel.t) r9
                    if (r9 == 0) goto L84
                    java.util.HashMap<java.lang.String, java.lang.String> r10 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r0 = r8.f38869a
                    r0.getClass()
                    int[] r8 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.j.f38904b
                    K9.a r10 = r9.f39644b
                    int r10 = r10.ordinal()
                    r8 = r8[r10]
                    r10 = 1
                    if (r8 == r10) goto L5f
                    java.util.HashMap<java.lang.String, java.lang.String> r6 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
                    r9 = 2
                    if (r8 == r9) goto L51
                    r9 = 3
                    if (r8 == r9) goto L43
                    r9 = 4
                    if (r8 == r9) goto L35
                    r9 = 5
                    if (r8 == r9) goto L27
                    goto L84
                L27:
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
                    java.lang.String r4 = "generateTitle"
                    r7 = 236(0xec, float:3.31E-43)
                    r3 = 0
                    r5 = 0
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r0, r1, r2, r3, r4, r5, r6, r7)
                    goto L84
                L35:
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
                    java.lang.String r4 = "smartReorder"
                    r7 = 236(0xec, float:3.31E-43)
                    r3 = 0
                    r5 = 0
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r0, r1, r2, r3, r4, r5, r6, r7)
                    goto L84
                L43:
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REFRESH
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
                    java.lang.String r4 = "refreshAllSongs"
                    r7 = 236(0xec, float:3.31E-43)
                    r3 = 0
                    r5 = 0
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r0, r1, r2, r3, r4, r5, r6, r7)
                    goto L84
                L51:
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
                    java.lang.String r4 = "add10Songs"
                    r7 = 236(0xec, float:3.31E-43)
                    r3 = 0
                    r5 = 0
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r0, r1, r2, r3, r4, r5, r6, r7)
                    goto L84
                L5f:
                    java.lang.Integer r8 = r9.f39645c
                    if (r8 == 0) goto L75
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.suggestion
                    java.lang.String r4 = r8.toString()
                    java.lang.String r3 = ""
                    r7 = 488(0x1e8, float:6.84E-43)
                    r5 = 0
                    r6 = 0
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r0, r1, r2, r3, r4, r5, r6, r7)
                    goto L84
                L75:
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SUBMIT
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
                    java.lang.String r4 = "go"
                    r7 = 488(0x1e8, float:6.84E-43)
                    java.lang.String r3 = "searchSheet"
                    r5 = 0
                    r6 = 0
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r0, r1, r2, r3, r4, r5, r6, r7)
                L84:
                    kotlin.Unit r8 = kotlin.Unit.f62964a
                    return r8
            }
        }

        public b(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.b> r2) {
                r0 = this;
                r0.f38868b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$b r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$b
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r0 = r0.f38868b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$b r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f38867a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L11:
                p020ai.r.b(r5)
                goto L32
            L15:
                p020ai.r.b(r5)
                java.util.HashMap<java.lang.String, java.lang.String> r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r5 = r4.f38868b
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1 = r5.A1()
                Qj.x0 r1 = r1.getQueryEventForMetrics()
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$b$a r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$b$a
                r3.<init>(r5)
                r4.f38867a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L32
                return r0
            L32:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$PlaylistEditView$2$1", f = "PlaylistEditFragment.kt", l = {457}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f38871b;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f38872a;

            public a(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f38872a = r1
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r19, kotlin.coroutines.Continuation r20) {
                    r18 = this;
                    r0 = r18
                    r1 = r19
                    com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
                    if (r1 != 0) goto L19
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REFRESH
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
                    java.lang.String r6 = "refreshSuggestedSongs"
                    r9 = 492(0x1ec, float:6.9E-43)
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = r0.f38872a
                    r5 = 0
                    r7 = 0
                    r8 = 0
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r2, r3, r4, r5, r6, r7, r8, r9)
                    goto L38
                L19:
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r12 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD
                    java.lang.String r14 = r1.getId()
                    com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r11 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
                    java.util.HashMap<java.lang.String, java.lang.String> r2 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = r0.f38872a
                    r2.getClass()
                    java.lang.String r2 = "SuggestedSongs"
                    java.util.ArrayList r15 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.z1(r1, r11, r2)
                    r13 = 0
                    r17 = 364(0x16c, float:5.1E-43)
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r10 = r0.f38872a
                    r16 = 0
                    com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r10, r11, r12, r13, r14, r15, r16, r17)
                L38:
                    kotlin.Unit r0 = kotlin.Unit.f62964a
                    return r0
            }
        }

        public c(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.c> r2) {
                r0 = this;
                r0.f38871b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$c r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$c
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r0 = r0.f38871b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$c r0 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f38870a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 == r2) goto L11
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L11:
                p020ai.r.b(r5)
                goto L32
            L15:
                p020ai.r.b(r5)
                java.util.HashMap<java.lang.String, java.lang.String> r5 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r5 = r4.f38871b
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1 = r5.A1()
                Qj.n0 r1 = r1.getSuggestedSongsMetrics()
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$c$a r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$c$a
                r3.<init>(r5)
                r4.f38870a = r2
                java.lang.Object r4 = r1.collect(r3, r4)
                if (r4 != r0) goto L32
                return r0
            L32:
                ai.h r4 = new ai.h
                r4.<init>()
                throw r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.a<V0.C2558y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f38873a;

        public d(p506z0.InterfaceC7000t0 r1) {
                r0 = this;
                r0.<init>()
                r0.f38873a = r1
                return
        }

        @Override // p308oi.a
        public final V0.C2558y invoke() {
                r2 = this;
                java.util.HashMap<java.lang.String, java.lang.String> r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
                z0.t0 r2 = r2.f38873a
                java.lang.Object r2 = r2.getValue()
                V0.y r2 = (V0.C2558y) r2
                long r0 = r2.f23313a
                V0.y r2 = new V0.y
                r2.<init>(r0)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<p337q7.l> f38874H;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public final /* synthetic */ int f38875L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6996r0 f38876M;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public final /* synthetic */ Nj.G f38877Q;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f38878T;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f38879U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f38880V;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f38881W;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        public final /* synthetic */ int f38882X;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public final /* synthetic */ int f38883Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public final /* synthetic */ float f38884Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38885a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f38886b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.ui.modal.Y0 f38887c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6996r0 f38888d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Ta.C2392q f38889e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Ta.r f38890f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ Ta.C2389n f38891g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ Ta.C2388m f38892h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ float f38893j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ p312p1.InterfaceC5645a1 f38894k;
        public final /* synthetic */ T0.InterfaceC2347o l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ boolean f38895x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f38896y;

        public e(java.lang.Object r1, com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2, com.apple.android.music.ui.modal.Y0 r3, p506z0.InterfaceC6996r0 r4, Ta.C2392q r5, Ta.r r6, Ta.C2389n r7, Ta.C2388m r8, float r9, p312p1.InterfaceC5645a1 r10, T0.InterfaceC2347o r11, boolean r12, p506z0.InterfaceC7000t0 r13, p506z0.InterfaceC7000t0 r14, int r15, p506z0.InterfaceC6996r0 r16, Nj.G r17, p506z0.InterfaceC7000t0 r18, p506z0.InterfaceC7000t0 r19, p506z0.InterfaceC7000t0 r20, p506z0.InterfaceC7000t0 r21, int r22, int r23, float r24) {
                r0 = this;
                r0.<init>()
                r0.f38885a = r1
                r0.f38886b = r2
                r0.f38887c = r3
                r0.f38888d = r4
                r0.f38889e = r5
                r0.f38890f = r6
                r0.f38891g = r7
                r0.f38892h = r8
                r0.f38893j = r9
                r0.f38894k = r10
                r0.l = r11
                r0.f38895x = r12
                r0.f38896y = r13
                r0.f38874H = r14
                r0.f38875L = r15
                r1 = r16
                r0.f38876M = r1
                r1 = r17
                r0.f38877Q = r1
                r1 = r18
                r0.f38878T = r1
                r1 = r19
                r0.f38879U = r1
                r1 = r20
                r0.f38880V = r1
                r1 = r21
                r0.f38881W = r1
                r1 = r22
                r0.f38882X = r1
                r1 = r23
                r0.f38883Y = r1
                r1 = r24
                r0.f38884Z = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r28, java.lang.Integer r29) {
                r27 = this;
                r0 = r27
                r1 = r28
                z0.n r1 = (p506z0.InterfaceC6988n) r1
                r2 = r29
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r2 = r2 & 3
                r3 = 2
                if (r2 != r3) goto L1f
                boolean r2 = r1.j()
                if (r2 != 0) goto L1a
                goto L1f
            L1a:
                r1.I()
                goto L94
            L1f:
                z0.E1 r2 = Ta.T.f21236a
                Ta.m0 r3 = new Ta.m0
                r3.<init>()
                z0.P0 r2 = r2.b(r3)
                z0.T r3 = p393t3.a.f75870a
                java.lang.Object r3 = r0.f38885a
                androidx.lifecycle.g0 r3 = (androidx.lifecycle.g0) r3
                z0.T r4 = p393t3.a.f75870a
                z0.P0 r3 = r4.b(r3)
                z0.P0[] r2 = new p506z0.P0[]{r2, r3}
                com.apple.android.music.collection.mediaapi.fragment.i1 r3 = new com.apple.android.music.collection.mediaapi.fragment.i1
                com.apple.android.music.ui.modal.Y0 r5 = r0.f38887c
                T0.o r13 = r0.l
                z0.t0 r4 = r0.f38880V
                int r6 = r0.f38883Y
                float r7 = r0.f38884Z
                r22 = r4
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r4 = r0.f38886b
                r25 = r6
                z0.r0 r6 = r0.f38888d
                r26 = r7
                Ta.q r7 = r0.f38889e
                Ta.r r8 = r0.f38890f
                Ta.n r9 = r0.f38891g
                Ta.m r10 = r0.f38892h
                float r11 = r0.f38893j
                p1.a1 r12 = r0.f38894k
                boolean r14 = r0.f38895x
                z0.t0<java.lang.Boolean> r15 = r0.f38896y
                r28 = r3
                z0.t0<q7.l> r3 = r0.f38874H
                r16 = r3
                int r3 = r0.f38875L
                r17 = r3
                z0.r0 r3 = r0.f38876M
                r18 = r3
                Nj.G r3 = r0.f38877Q
                r19 = r3
                z0.t0<java.lang.Boolean> r3 = r0.f38878T
                r20 = r3
                z0.t0<java.lang.Boolean> r3 = r0.f38879U
                r21 = r3
                z0.t0<java.lang.Boolean> r3 = r0.f38881W
                int r0 = r0.f38882X
                r24 = r0
                r23 = r3
                r3 = r28
                r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
                r0 = 1583811006(0x5e6709be, float:4.1620116E18)
                r4 = 1
                H0.h r0 = H0.i.c(r0, r4, r3, r1)
                r3 = 56
                p506z0.F.b(r2, r0, r1, r3)
            L94:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.D1<java.lang.Boolean> f38897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f38898b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p506z0.D1<java.lang.Boolean> f38899c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f38900d;

        public h(p506z0.D1 r1, p506z0.InterfaceC7000t0 r2, p506z0.D1 r3, p506z0.InterfaceC7000t0 r4) {
                r0 = this;
                r0.<init>()
                r0.f38897a = r1
                r0.f38898b = r2
                r0.f38899c = r3
                r0.f38900d = r4
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r9 = this;
                r6 = r10
                z0.n r6 = (p506z0.InterfaceC6988n) r6
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                r10 = r10 & 3
                r11 = 2
                if (r10 != r11) goto L19
                boolean r10 = r6.j()
                if (r10 != 0) goto L15
                goto L19
            L15:
                r6.I()
                goto L48
            L19:
                java.util.HashMap<java.lang.String, java.lang.String> r10 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
                z0.D1<java.lang.Boolean> r10 = r9.f38897a
                java.lang.Object r10 = r10.getValue()
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r0 = r10.booleanValue()
                H.N0 r2 = Ta.C2385j.f21309a
                H.P0 r3 = Ta.C2385j.f21310b
                com.apple.android.music.collection.mediaapi.fragment.k1 r10 = new com.apple.android.music.collection.mediaapi.fragment.k1
                z0.t0 r11 = r9.f38898b
                z0.D1<java.lang.Boolean> r1 = r9.f38899c
                z0.t0 r9 = r9.f38900d
                r10.<init>(r11, r9, r1)
                r9 = 267478802(0xff16712, float:2.3804136E-29)
                r11 = 1
                H0.h r5 = H0.i.c(r9, r11, r10, r6)
                r7 = 200064(0x30d80, float:2.8035E-40)
                r8 = 18
                r1 = 0
                r4 = 0
                H.S.d(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            L48:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f38901a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.D1<java.lang.Boolean> f38902b;

        public i(p506z0.InterfaceC7000t0 r1, p506z0.D1 r2) {
                r0 = this;
                r0.<init>()
                r0.f38901a = r1
                r0.f38902b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r7 = this;
                z0.n r8 = (p506z0.InterfaceC6988n) r8
                java.lang.Number r9 = (java.lang.Number) r9
                int r9 = r9.intValue()
                r9 = r9 & 3
                r0 = 2
                if (r9 != r0) goto L18
                boolean r9 = r8.j()
                if (r9 != 0) goto L14
                goto L18
            L14:
                r8.I()
                goto L49
            L18:
                java.util.HashMap<java.lang.String, java.lang.String> r9 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
                z0.t0 r9 = r7.f38901a
                java.lang.Object r9 = r9.getValue()
                K6.b r9 = (K6.b) r9
                if (r9 != 0) goto L25
                goto L49
            L25:
                O0.i$a r0 = O0.i.a.f14365a
                float r1 = com.apple.android.music.ui.modal.L.f50721j
                z0.D1<java.lang.Boolean> r7 = r7.f38902b
                java.lang.Object r7 = r7.getValue()
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                r6 = 0
                if (r7 == 0) goto L3b
                float r7 = (float) r6
            L39:
                r2 = r7
                goto L3e
            L3b:
                float r7 = com.apple.android.music.ui.modal.L.f50716e
                goto L39
            L3e:
                r4 = 0
                r5 = 8
                r3 = r1
                O0.i r7 = S.O0.j(r0, r1, r2, r3, r4, r5)
                p378s7.J.a(r7, r9, r8, r6)
            L49:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38903a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f38904b = null;

        static {
                K6.a[] r0 = K6.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                K6.a r2 = K6.a.SESSION     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                K6.a r3 = K6.a.ANTHEM_INIT     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                K6.a r4 = K6.a.ANTHEM_QUICK_ACTION_ADD     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                r4 = 4
                K6.a r5 = K6.a.ANTHEM_QUICK_ACTION_REFRESH     // Catch: java.lang.NoSuchFieldError -> L2b
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r0[r5] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                r5 = 5
                K6.a r6 = K6.a.ANTHEM_QUICK_ACTION_REORDER     // Catch: java.lang.NoSuchFieldError -> L34
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r0[r6] = r5     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                K6.a r6 = K6.a.ANTHEM_QUICK_ACTION_TITLE     // Catch: java.lang.NoSuchFieldError -> L3d
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r7 = 6
                r0[r6] = r7     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                K6.a r6 = K6.a.ANTHEM_QUERY     // Catch: java.lang.NoSuchFieldError -> L46
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r7 = 7
                r0[r6] = r7     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                K6.a r6 = K6.a.ANTHEM_NETWORK     // Catch: java.lang.NoSuchFieldError -> L50
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r7 = 8
                r0[r6] = r7     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.j.f38903a = r0
                K9.a[] r0 = K9.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                K9.a r6 = K9.a.QUERY     // Catch: java.lang.NoSuchFieldError -> L61
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L61
                r0[r6] = r1     // Catch: java.lang.NoSuchFieldError -> L61
            L61:
                K9.a r1 = K9.a.ADD     // Catch: java.lang.NoSuchFieldError -> L69
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L69
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L69
            L69:
                K9.a r1 = K9.a.REFRESH     // Catch: java.lang.NoSuchFieldError -> L71
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L71
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> L71
            L71:
                K9.a r1 = K9.a.REORDER     // Catch: java.lang.NoSuchFieldError -> L79
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L79
                r0[r1] = r4     // Catch: java.lang.NoSuchFieldError -> L79
            L79:
                K9.a r1 = K9.a.TITLE     // Catch: java.lang.NoSuchFieldError -> L81
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L81
                r0[r1] = r5     // Catch: java.lang.NoSuchFieldError -> L81
            L81:
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.j.f38904b = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements b8.c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f38905a;

        public k(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f38905a = r1
                return
        }

        @Override // b8.c.a
        public final void a(float r2) {
                r1 = this;
                java.util.HashMap<java.lang.String, java.lang.String> r0 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1 = r1.f38905a
                com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r1 = r1.y1()
                r1.updatePreviewPlayProgress(r2)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l implements p308oi.a<O4.C1808s> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f38906a;

        public l(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f38906a = r1
                return
        }

        @Override // p308oi.a
        public final O4.C1808s invoke() {
                r1 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1 = r1.f38906a
                O4.w r1 = E1.M.g(r1)
                R4.m r1 = r1.f14735b
                r0 = 2131361920(0x7f0a0080, float:1.8343606E38)
                O4.s r1 = r1.e(r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p020ai.t f38907a;

        public m(p020ai.t r1) {
                r0 = this;
                r0.<init>()
                r0.f38907a = r1
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                ai.t r0 = r0.f38907a
                java.lang.Object r0 = r0.getValue()
                O4.s r0 = (O4.C1808s) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p020ai.t f38908a;

        public n(p020ai.t r1) {
                r0 = this;
                r0.<init>()
                r0.f38908a = r1
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r0 = this;
                ai.t r0 = r0.f38908a
                java.lang.Object r0 = r0.getValue()
                O4.s r0 = (O4.C1808s) r0
                s3.a r0 = r0.getDefaultViewModelCreationExtras()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p020ai.t f38909a;

        public o(p020ai.t r1) {
                r0 = this;
                r0.<init>()
                r0.f38909a = r1
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r0 = this;
                ai.t r0 = r0.f38909a
                java.lang.Object r0 = r0.getValue()
                O4.s r0 = (O4.C1808s) r0
                R4.c r0 = r0.f14727h
                androidx.lifecycle.W r0 = r0.l
                return r0
        }
    }


    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f38910a;

        public p(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1) {
                r0 = this;
                r0.f38910a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r0 = r0.f38910a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.p f38911a;

        public q(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.p r1) {
                r0 = this;
                r0.f38911a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$p r0 = r0.f38911a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38912a;

        public r(p020ai.k r1) {
                r0 = this;
                r0.f38912a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f38912a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38913a;

        public s(p020ai.k r1) {
                r0 = this;
                r0.f38913a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f38913a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class t extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment f38914a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f38915b;

        public t(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f38914a = r1
                r0.f38915b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f38915b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = r2.f38914a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    static {
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "Picker"
            java.lang.String r2 = "pageType"
            r0.<init>(r2, r1)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r3 = "pageDisplayType"
            java.lang.String r4 = "cardView"
            r1.<init>(r3, r4)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1}
            java.util.HashMap r0 = p042bi.H.r(r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e = r0
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "ContentEditor"
            r0.<init>(r2, r1)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0}
            java.util.HashMap r0 = p042bi.H.r(r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38862f = r0
            return
    }

    public PlaylistEditFragment() {
            r6 = this;
            r6.<init>()
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$l r0 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$l
            r0.<init>(r6)
            ai.t r0 = p020ai.l.b(r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$m r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$m
            r1.<init>(r0)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r3 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            vi.d r3 = r2.b(r3)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$n r4 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$n
            r4.<init>(r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$o r5 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$o
            r5.<init>(r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r6, r3, r1, r4, r5)
            r6.f38863a = r0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$p r0 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$p
            r0.<init>(r6)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$q r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$q
            r3.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r3)
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel> r1 = com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel.class
            vi.d r1 = r2.b(r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$r r2 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$r
            r2.<init>(r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$s r3 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$s
            r3.<init>(r0)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$t r4 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$t
            r4.<init>(r6, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r6, r1, r2, r3, r4)
            r6.f38864b = r0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$k r0 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$k
            r0.<init>(r6)
            r6.f38866d = r0
            return
    }

    public static p506z0.InterfaceC7000t0 B1(p506z0.InterfaceC6988n r2) {
            r0 = 1975474882(0x75bf5ac2, float:4.8514135E32)
            r2.P(r0)
            java.util.WeakHashMap<android.view.View, S.w1> r0 = S.w1.f18866x
            S.w1 r0 = S.w1.a.c(r2)
            z0.E1 r1 = p312p1.C5675o0.f67966h
            java.lang.Object r1 = r2.y(r1)
            O1.c r1 = (O1.c) r1
            S.b r0 = r0.f18869c
            n2.b r0 = r0.e()
            int r0 = r0.f65673d
            if (r0 <= 0) goto L20
            r0 = 1
            goto L21
        L20:
            r0 = 0
        L21:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            z0.t0 r0 = C4.f.j(r0, r2)
            r2.J()
            return r0
    }

    public static void C1(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r13, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r14, com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType r15, java.lang.String r16, java.lang.String r17, java.util.ArrayList r18, java.util.HashMap r19, int r20) {
            r0 = r20
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto L9
            r11 = r2
            goto Lb
        L9:
            r11 = r16
        Lb:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L11
            r8 = r2
            goto L13
        L11:
            r8 = r18
        L13:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L19
            r12 = r2
            goto L1b
        L19:
            r12 = r19
        L1b:
            r13.getClass()
            java.util.Objects.toString(r15)
            java.util.Objects.toString(r14)
            r7 = 0
            r9 = 0
            r10 = 0
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r17
            com.apple.android.music.metrics.c.g(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public static final p337q7.j x1(com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r4, com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r5, p506z0.InterfaceC6988n r6) {
            r4.getClass()
            r0 = 956297704(0x38fff1e8, float:1.2204406E-4)
            r6.P(r0)
            z0.E1 r0 = p312p1.C5675o0.f67967i
            java.lang.Object r0 = r6.y(r0)
            T0.o r0 = (T0.InterfaceC2347o) r0
            r1 = 118915813(0x71682e5, float:1.1323212E-34)
            r6.P(r1)
            java.lang.Object r1 = r6.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L28
            com.apple.android.music.collection.mediaapi.fragment.O0 r1 = new com.apple.android.music.collection.mediaapi.fragment.O0
            r3 = 0
            r1.<init>(r0, r5, r4, r3)
            r6.t(r1)
        L28:
            oi.l r1 = (p308oi.l) r1
            r6.J()
            z0.t0 r4 = r5.getItemPreviewed()
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            r0 = 118944373(0x716f275, float:1.1355997E-34)
            r6.P(r0)
            boolean r4 = r6.O(r4)
            java.lang.Object r0 = r6.A()
            if (r4 != 0) goto L49
            if (r0 != r2) goto L5f
        L49:
            z0.t0 r4 = r5.getItemPreviewed()
            java.lang.Object r4 = r4.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity r4 = (com.apple.android.music.mediaapi.models.MediaEntity) r4
            Qj.j0 r5 = r5.getPreviewProgressStateFlow()
            q7.j r0 = new q7.j
            r0.<init>(r1, r5, r4)
            r6.t(r0)
        L5f:
            q7.j r0 = (p337q7.j) r0
            r6.J()
            r6.J()
            return r0
    }

    public static java.util.ArrayList z1(com.apple.android.music.mediaapi.models.MediaEntity r4, com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType r5, java.lang.String r6) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            if (r4 == 0) goto Ld
            java.lang.String r4 = r4.getId()
            if (r4 != 0) goto Lf
        Ld:
            java.lang.String r4 = ""
        Lf:
            java.lang.String r5 = r5.getTargetName()
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "locationType"
            r1.<init>(r2, r5)
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r3 = "id"
            r5.<init>(r3, r4)
            kotlin.Pair[] r4 = new kotlin.Pair[]{r1, r5}
            java.util.Map r4 = p042bi.H.s(r4)
            r0.add(r4)
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r5 = "Shelf"
            r4.<init>(r2, r5)
            kotlin.Pair[] r4 = new kotlin.Pair[]{r4}
            java.util.LinkedHashMap r4 = p042bi.H.t(r4)
            if (r6 == 0) goto L45
            java.lang.String r5 = "name"
            java.lang.Object r5 = r4.put(r5, r6)
            java.lang.String r5 = (java.lang.String) r5
        L45:
            r0.add(r4)
            return r0
    }

    public final com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel A1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f38863a
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r0
            return r0
    }

    public final void D1() {
            r2 = this;
            r0 = 0
            r1 = 1
            Yb.f.dismissModalBottomSheet$default(r2, r0, r1, r0)
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r2 = r2.y1()
            r2.resetPreviewState()
            return
    }

    public final void E1(long r10) {
            r9 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r9.A1()
            com.apple.android.music.utils.w0 r0 = r0.getLaunchMode()
            com.apple.android.music.utils.w0 r1 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST
            if (r0 == r1) goto L1a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r9.A1()
            com.apple.android.music.utils.w0 r0 = r0.getLaunchMode()
            com.apple.android.music.utils.w0 r1 = com.apple.android.music.utils.EnumC4181w0.NEW_PLAYLIST_WITH_TRACKS
            if (r0 != r1) goto L19
            goto L1a
        L19:
            return
        L1a:
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r0 = "launchMode"
            r1 = 1
            r4.putInt(r0, r1)
            java.lang.String r0 = "medialibrary_pid"
            r4.putLong(r0, r10)
            com.apple.android.music.navigation.deeplink.b r2 = new com.apple.android.music.navigation.deeplink.b
            com.apple.android.music.common.z r5 = com.apple.android.music.common.EnumC3570z.LIBRARY
            r6 = 0
            r7 = 0
            r3 = 2131361925(0x7f0a0085, float:1.8343616E38)
            r8 = 24
            r2.<init>(r3, r4, r5, r6, r7, r8)
            Pj.c r10 = M9.p.f12363f
            r10.e(r2)
            O4.w r9 = E1.M.g(r9)
            r10 = 0
            r11 = 2131361927(0x7f0a0087, float:1.834362E38)
            r9.e(r11, r10, r10, r10)
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r7, int r8) {
            r6 = this;
            r0 = 789042951(0x2f07d707, float:1.2354572E-10)
            r7.P(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r1 = -1915452592(0xffffffff8dd48350, float:-1.3097121E-30)
            r7.P(r1)
            boolean r1 = r7.C(r6)
            java.lang.Object r2 = r7.A()
            if (r1 != 0) goto L1c
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r1) goto L25
        L1c:
            Sb.F5 r2 = new Sb.F5
            r1 = 6
            r2.<init>(r6, r1)
            r7.t(r2)
        L25:
            oi.l r2 = (p308oi.l) r2
            r7.J()
            p506z0.V.c(r0, r2, r7)
            O0.i$a r0 = O0.i.a.f14365a
            r1 = 1065353216(0x3f800000, float:1.0)
            O0.i r0 = S.C2062f1.d(r0, r1)
            long r1 = V0.C2558y.f23304b
            V0.a0$a r3 = V0.a0.f23213a
            O0.i r0 = K.C1565w.b(r0, r1, r3)
            java.util.WeakHashMap<android.view.View, S.w1> r1 = S.w1.f18866x
            S.w1 r1 = S.w1.a.c(r7)
            S.w1 r2 = S.w1.a.c(r7)
            S.H r3 = new S.H
            S.b r1 = r1.f18869c
            S.b r2 = r2.f18871e
            r3.<init>(r1, r2)
            O0.i r0 = S.y1.c(r0, r3)
            O0.e r1 = O0.c.a.f14339a
            r2 = 0
            m1.a0 r1 = S.C2076l.d(r1, r2)
            long r2 = r7.m()
            int r2 = java.lang.Long.hashCode(r2)
            z0.J0 r3 = r7.q()
            O0.i r0 = O0.h.c(r0, r7)
            o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
            r4.getClass()
            o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r5 = r7.k()
            if (r5 == 0) goto Lb1
            r7.G()
            boolean r5 = r7.g()
            if (r5 == 0) goto L85
            r7.H(r4)
            goto L88
        L85:
            r7.r()
        L88:
            o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r4, r7)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r3, r1, r7)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            o1.g$a$b r2 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r7, r1, r2)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r7, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r1, r7)
            r8 = r8 & 14
            r6.u1(r7, r8)
            r7.u()
            r7.J()
            return
        Lb1:
            Nj.K.g()
            r6 = 0
            throw r6
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r0.A1()
            java.lang.String r0 = r0.getMetricsPageId()
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "ContentEditor"
            return r0
    }

    @Override // Yb.f
    public final boolean isDarkTheme(p506z0.InterfaceC6988n r1, int r2) {
            r0 = this;
            r0 = -486577316(0xffffffffe2ff6b5c, float:-2.3558279E21)
            r1.P(r0)
            r1.J()
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final void observeChangesForNavigationFragment() {
            r3 = this;
            super.observeChangesForNavigationFragment()
            com.apple.android.music.viewmodel.d r0 = r3.observeChangesFromActivity
            if (r0 == 0) goto L15
            androidx.lifecycle.C r1 = r3.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$observeChangesForNavigationFragment$1 r2 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$observeChangesForNavigationFragment$1
            r2.<init>(r3, r1)
            r3 = 88
            r0.observeEvent(r3, r2)
        L15:
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a
    public final boolean onBackPressed() {
            r6 = this;
            boolean r0 = super.onBackPressed()
            r1 = 1
            if (r0 != 0) goto L83
            boolean r0 = r6.isMetricEnabled()
            if (r0 == 0) goto L16
            android.content.Context r0 = r6.getContext()
            N8.d r2 = r6.impressionLogger
            com.apple.android.music.metrics.b.B(r0, r2)
        L16:
            android.content.res.Resources r0 = r6.getResources()
            r2 = 2131427466(0x7f0b008a, float:1.847655E38)
            int r0 = r0.getInteger(r2)
            Ta.s r2 = Ta.C2393s.f21386a
            androidx.lifecycle.x r3 = E.a.g(r6)
            long r4 = (long) r0
            r2.getClass()
            Ta.C2393s.g(r3, r4)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r6.A1()
            r0.endSession()
            android.os.Bundle r0 = r6.getArguments()
            if (r0 == 0) goto L42
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.c(r0)
            if (r0 != r1) goto L42
            goto L83
        L42:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r6.A1()
            boolean r0 = r0.getEndTriggeredExternally()
            if (r0 != 0) goto L80
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r6.A1()
            Qj.x0 r0 = r0.getEditState()
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r2 = com.apple.android.music.collection.mediaapi.viewmodel.j.GENERATING
            if (r0 != r2) goto L80
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r6.A1()
            Qj.x0 r0 = r0.getShaderState()
            java.lang.Object r0 = r0.getValue()
            Ta.n0 r0 = (Ta.n0) r0
            r0.getClass()
            boolean r0 = r0 instanceof Ta.n0.b
            if (r0 == 0) goto L80
            androidx.lifecycle.x r0 = E.a.g(r6)
            com.apple.android.music.collection.mediaapi.fragment.D1 r2 = new com.apple.android.music.collection.mediaapi.fragment.D1
            r3 = 0
            r2.<init>(r6, r3)
            r6 = 3
            Nj.C1699g.c(r0, r3, r3, r2, r6)
            return r1
        L80:
            r6.finish()
        L83:
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
            r2 = this;
            super.onDestroyView()
            androidx.fragment.app.t r0 = r2.getActivity()
            if (r0 == 0) goto L1d
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L1d
            java.lang.Integer r1 = r2.f38865c
            if (r1 == 0) goto L18
            int r1 = r1.intValue()
            goto L1a
        L18:
            r1 = 32
        L1a:
            r0.setSoftInputMode(r1)
        L1d:
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r0 = r2.y1()
            r0.resetPreviewState()
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r0 = r2.y1()
            b8.c r0 = r0.getPreviewPlayer()
            if (r0 == 0) goto L31
            r0.b()
        L31:
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r2 = r2.y1()
            r0 = 0
            r2.setPreviewPlayer(r0)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
            r0 = this;
            super.onPause()
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r0 = r0.y1()
            r0.resetPreviewState()
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r2.getFloatingElementsViewModel()
            long r0 = V0.C2558y.f23310h
            int r4 = F3.m.L(r0)
            r3.setContainerGradientsBaseColor(r4)
            com.apple.android.music.viewmodel.FloatingElementsViewModel r3 = r2.getFloatingElementsViewModel()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = r2.A1()
            long r0 = r4.m16getInitialBackgroundColor0d7_KjU()
            int r4 = F3.m.L(r0)
            r3.setContainerBottomGradientOverlayColor(r4)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r2.A1()
            androidx.lifecycle.H r3 = r3.getStartEditSessionLiveData()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            K.P r0 = new K.P
            r1 = 5
            r0.<init>(r2, r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r2.A1()
            androidx.lifecycle.H r3 = r3.getEndEditSessionLiveData()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            bb.a r0 = new bb.a
            r1 = 1
            r0.<init>(r2, r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$sam$androidx_lifecycle_Observer$0 r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$sam$androidx_lifecycle_Observer$0
            r1.<init>(r0)
            r3.observe(r4, r1)
            com.apple.android.music.viewmodel.a r3 = r2.getActivityLevelAttributesReaderInterface()
            r4 = 0
            if (r3 == 0) goto L6e
            r0 = 32
            java.lang.Class<J9.a> r1 = J9.a.class
            java.lang.Object r3 = r3.getAttributeValue(r0, r1)
            J9.a r3 = (J9.a) r3
            goto L6f
        L6e:
            r3 = r4
        L6f:
            if (r3 == 0) goto L98
            J9.a$c r3 = r3.y()
            J9.a$c r0 = J9.a.c.IDLE
            if (r3 == r0) goto L98
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r2.A1()
            J9.a r3 = r3.getPlaylistSession()
            if (r3 == 0) goto L88
            long r3 = r3.playlistPersistentID()
            goto L8a
        L88:
            r3 = 0
        L8a:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r2.A1()
            r0.endSession()
            r2.onBackPressed()
            r2.E1(r3)
            return
        L98:
            androidx.fragment.app.t r3 = r2.getActivity()
            if (r3 == 0) goto Lb0
            android.view.Window r3 = r3.getWindow()
            if (r3 == 0) goto Lb0
            android.view.WindowManager$LayoutParams r3 = r3.getAttributes()
            if (r3 == 0) goto Lb0
            int r3 = r3.softInputMode
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
        Lb0:
            r2.f38865c = r4
            androidx.fragment.app.t r3 = r2.getActivity()
            if (r3 == 0) goto Lc3
            android.view.Window r3 = r3.getWindow()
            if (r3 == 0) goto Lc3
            r4 = 48
            r3.setSoftInputMode(r4)
        Lc3:
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r3 = r2.y1()
            b8.c r4 = new b8.c
            androidx.fragment.app.t r0 = r2.requireActivity()
            java.lang.String r1 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$k r2 = r2.f38866d
            r4.<init>(r0, r2)
            r3.setPreviewPlayer(r4)
            return
    }

    public final void s1(com.apple.android.medialibrary.playlist.events.b r14, p308oi.a<kotlin.Unit> r15, p506z0.InterfaceC6988n r16, int r17) {
            r13 = this;
            r0 = r17
            r1 = -621056610(0xffffffffdafb6d9e, float:-3.5385372E16)
            r2 = r16
            z0.q r10 = r2.i(r1)
            r1 = r0 & 6
            if (r1 != 0) goto L1a
            boolean r1 = r10.C(r14)
            if (r1 == 0) goto L17
            r1 = 4
            goto L18
        L17:
            r1 = 2
        L18:
            r1 = r1 | r0
            goto L1b
        L1a:
            r1 = r0
        L1b:
            r2 = r0 & 48
            if (r2 != 0) goto L2b
            boolean r2 = r10.C(r15)
            if (r2 == 0) goto L28
            r2 = 32
            goto L2a
        L28:
            r2 = 16
        L2a:
            r1 = r1 | r2
        L2b:
            r2 = r0 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3b
            boolean r2 = r10.C(r13)
            if (r2 == 0) goto L38
            r2 = 256(0x100, float:3.59E-43)
            goto L3a
        L38:
            r2 = 128(0x80, float:1.8E-43)
        L3a:
            r1 = r1 | r2
        L3b:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L4d
            boolean r2 = r10.j()
            if (r2 != 0) goto L48
            goto L4d
        L48:
            r10.I()
            goto L13f
        L4d:
            K6.a r2 = r14.f37811c
            java.util.Objects.toString(r2)
            r3 = 2132017600(0x7f1401c0, float:1.9673483E38)
            java.lang.String r3 = r13.getString(r3)
            java.lang.String r4 = "getString(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r5 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r5 = r13.getString(r5)
            kotlin.jvm.internal.l.f(r5, r4)
            int[] r4 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.j.f38903a
            int r2 = r2.ordinal()
            r2 = r4[r2]
            java.lang.String r4 = r14.f37810b
            switch(r2) {
                case 1: goto L123;
                case 2: goto L123;
                case 3: goto L11a;
                case 4: goto Lf1;
                case 5: goto Le9;
                case 6: goto Le1;
                case 7: goto Lad;
                case 8: goto L7b;
                default: goto L75;
            }
        L75:
            ai.n r13 = new ai.n
            r13.<init>()
            throw r13
        L7b:
            java.lang.String r2 = "client_network"
            boolean r2 = kotlin.jvm.internal.l.c(r4, r2)
            if (r2 == 0) goto L97
            r2 = 2132017602(0x7f1401c2, float:1.9673487E38)
            java.lang.String r3 = r13.getString(r2)
            r2 = 2132017601(0x7f1401c1, float:1.9673485E38)
            java.lang.String r2 = r13.getString(r2)
        L91:
            r4 = r3
            r3 = r2
            r2 = r4
        L94:
            r4 = r5
            goto L127
        L97:
            r2 = 2132017605(0x7f1401c5, float:1.9673493E38)
            java.lang.String r3 = r13.getString(r2)
            r2 = 2132017603(0x7f1401c3, float:1.967349E38)
            java.lang.String r2 = r13.getString(r2)
            r4 = 2132017604(0x7f1401c4, float:1.9673491E38)
            java.lang.String r5 = r13.getString(r4)
            goto L91
        Lad:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r13.A1()
            boolean r2 = r2.isNewPlaylist()
            r3 = 2132018073(0x7f140399, float:1.9674442E38)
            if (r2 == 0) goto Lce
            r2 = 2132017609(0x7f1401c9, float:1.9673501E38)
            java.lang.String r2 = r13.getString(r2)
            r4 = 2132017607(0x7f1401c7, float:1.9673497E38)
            java.lang.String r4 = r13.getString(r4)
            java.lang.String r5 = r13.getString(r3)
        Lcc:
            r3 = r4
            goto L94
        Lce:
            r2 = 2132017608(0x7f1401c8, float:1.96735E38)
            java.lang.String r2 = r13.getString(r2)
            r4 = 2132017606(0x7f1401c6, float:1.9673495E38)
            java.lang.String r4 = r13.getString(r4)
            java.lang.String r5 = r13.getString(r3)
            goto Lcc
        Le1:
            r2 = 2132017610(0x7f1401ca, float:1.9673503E38)
            java.lang.String r2 = r13.getString(r2)
            goto L91
        Le9:
            r2 = 2132017615(0x7f1401cf, float:1.9673513E38)
            java.lang.String r2 = r13.getString(r2)
            goto L91
        Lf1:
            java.lang.String r2 = "no_min_count_to_refresh"
            boolean r2 = kotlin.jvm.internal.l.c(r4, r2)
            if (r2 == 0) goto L111
            r2 = 2132017614(0x7f1401ce, float:1.9673511E38)
            java.lang.String r3 = r13.getString(r2)
            r2 = 1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r4 = 2132017613(0x7f1401cd, float:1.967351E38)
            java.lang.String r2 = r13.getString(r4, r2)
            goto L91
        L111:
            r2 = 2132017612(0x7f1401cc, float:1.9673507E38)
            java.lang.String r2 = r13.getString(r2)
            goto L91
        L11a:
            r2 = 2132017611(0x7f1401cb, float:1.9673505E38)
            java.lang.String r2 = r13.getString(r2)
            goto L91
        L123:
            java.lang.String r2 = ""
            goto L91
        L127:
            int r5 = r1 << 15
            r6 = 3670016(0x380000, float:5.142788E-39)
            r5 = r5 & r6
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            int r1 = r1 << 18
            r6 = 29360128(0x1c00000, float:7.052966E-38)
            r1 = r1 & r6
            r11 = r5 | r1
            r6 = 0
            r9 = 0
            r5 = 0
            r12 = 296(0x128, float:4.15E-43)
            r8 = r15
            r7 = r15
            com.apple.android.music.ui.modal.C4135z.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L13f:
            z0.S0 r1 = r10.a0()
            if (r1 == 0) goto L14c
            com.apple.android.music.collection.mediaapi.fragment.I0 r2 = new com.apple.android.music.collection.mediaapi.fragment.I0
            r2.<init>(r13, r14, r15, r0)
            r1.f85921d = r2
        L14c:
            return
    }

    public final void t1(p337q7.k r41, int r42, p308oi.a<kotlin.Unit> r43, p506z0.InterfaceC6988n r44, int r45) {
            r40 = this;
            r1 = r40
            r2 = r41
            r3 = r42
            r0 = 1464723208(0x574de708, float:2.2639216E14)
            r4 = r44
            z0.q r6 = r4.i(r0)
            boolean r0 = r6.C(r2)
            if (r0 == 0) goto L17
            r0 = 4
            goto L18
        L17:
            r0 = 2
        L18:
            r0 = r45 | r0
            boolean r4 = r6.e(r3)
            r8 = 32
            if (r4 == 0) goto L24
            r4 = r8
            goto L26
        L24:
            r4 = 16
        L26:
            r0 = r0 | r4
            boolean r4 = r6.C(r1)
            if (r4 == 0) goto L30
            r4 = 2048(0x800, float:2.87E-42)
            goto L32
        L30:
            r4 = 1024(0x400, float:1.435E-42)
        L32:
            r0 = r0 | r4
            r4 = r0 & 1171(0x493, float:1.641E-42)
            r5 = 1170(0x492, float:1.64E-42)
            if (r4 != r5) goto L47
            boolean r4 = r6.j()
            if (r4 != 0) goto L40
            goto L47
        L40:
            r6.I()
            r4 = r43
            goto L253
        L47:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r4 = r1.A1()
            J9.a r4 = r4.getPlaylistSession()
            if (r4 == 0) goto L57
            com.apple.android.music.mediaapi.models.MediaEntity r4 = r4.k(r3)
            r5 = r4
            goto L58
        L57:
            r5 = 0
        L58:
            float r17 = com.apple.android.music.ui.modal.H.f50686g
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r10 = r6.y(r4)
            bc.a r10 = (p036bc.a) r10
            long r10 = r10.f35667z
            com.apple.android.music.ui.modal.X r20 = new com.apple.android.music.ui.modal.X
            r12 = 2131231531(0x7f08032b, float:1.8079146E38)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r23 = 0
            r24 = 0
            r15 = r10
            r11 = r12
            r12 = 0
            r13 = 0
            r14 = 0
            r18 = 0
            r19 = 0
            r10 = r20
            r20 = 0
            r21 = 0
            r22 = 0
            r25 = 1048526(0xfffce, float:1.469298E-39)
            r10.<init>(r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r11 = 2132019462(0x7f140906, float:1.967726E38)
            r12 = 6
            com.apple.android.music.ui.modal.c0 r21 = com.apple.android.music.ui.modal.a1.a(r11, r6, r12)
            r11 = 1608878194(0x5fe58872, float:3.307919E19)
            r6.P(r11)
            boolean r11 = r6.C(r2)
            r13 = r0 & 112(0x70, float:1.57E-43)
            r14 = 0
            r15 = 1
            if (r13 != r8) goto La2
            r0 = r15
            goto La3
        La2:
            r0 = r14
        La3:
            r0 = r0 | r11
            boolean r11 = r6.C(r1)
            r0 = r0 | r11
            boolean r11 = r6.C(r5)
            r0 = r0 | r11
            java.lang.Object r11 = r6.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != 0) goto Lbc
            if (r11 != r9) goto Lb9
            goto Lbc
        Lb9:
            r0 = r11
            r11 = r4
            goto Ld1
        Lbc:
            com.apple.android.music.collection.mediaapi.fragment.L0 r0 = new com.apple.android.music.collection.mediaapi.fragment.L0
            r11 = r3
            r3 = r1
            r1 = r2
            r2 = r11
            r11 = r4
            r4 = r43
            r0.<init>(r1, r2, r3, r4, r5)
            r38 = r2
            r2 = r1
            r1 = r3
            r3 = r38
            r6.t(r0)
        Ld1:
            r22 = r0
            oi.a r22 = (p308oi.a) r22
            r6.Y(r14)
            com.apple.android.music.ui.modal.Z r18 = new com.apple.android.music.ui.modal.Z
            r23 = 0
            java.lang.String r19 = "select"
            r20 = r10
            r18.<init>(r19, r20, r21, r22, r23)
            r0 = r18
            java.lang.Object r4 = r6.y(r11)
            bc.a r4 = (p036bc.a) r4
            r16 = r13
            long r12 = r4.f35667z
            com.apple.android.music.ui.modal.X r20 = new com.apple.android.music.ui.modal.X
            r4 = 2131231549(0x7f08033d, float:1.8079182E38)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r23 = 0
            r24 = 0
            r18 = r15
            r38 = r12
            r13 = r16
            r15 = r38
            r12 = 0
            r19 = r13
            r13 = 0
            r21 = r14
            r14 = 0
            r22 = r18
            r18 = 0
            r25 = r19
            r19 = 0
            r10 = r20
            r26 = 6
            r20 = 0
            r27 = r21
            r21 = 0
            r28 = r22
            r22 = 0
            r29 = r25
            r25 = 1048526(0xfffce, float:1.469298E-39)
            r30 = r11
            r7 = r26
            r11 = r4
            r4 = r29
            r10.<init>(r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r11 = 2132019323(0x7f14087b, float:1.9676978E38)
            com.apple.android.music.ui.modal.c0 r21 = com.apple.android.music.ui.modal.a1.a(r11, r6, r7)
            r7 = 1608906642(0x5fe5f792, float:3.3141748E19)
            r6.P(r7)
            boolean r7 = r6.C(r2)
            if (r4 != r8) goto L145
            r14 = 1
            goto L146
        L145:
            r14 = 0
        L146:
            r4 = r7 | r14
            boolean r7 = r6.C(r1)
            r4 = r4 | r7
            java.lang.Object r7 = r6.A()
            if (r4 != 0) goto L159
            if (r7 != r9) goto L156
            goto L159
        L156:
            r4 = r43
            goto L163
        L159:
            com.apple.android.music.collection.mediaapi.fragment.M0 r7 = new com.apple.android.music.collection.mediaapi.fragment.M0
            r4 = r43
            r7.<init>(r2, r3, r1, r4)
            r6.t(r7)
        L163:
            r22 = r7
            oi.a r22 = (p308oi.a) r22
            r7 = 0
            r6.Y(r7)
            com.apple.android.music.ui.modal.Z r18 = new com.apple.android.music.ui.modal.Z
            r23 = 0
            java.lang.String r19 = "remove"
            r20 = r10
            r18.<init>(r19, r20, r21, r22, r23)
            r7 = r18
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r9.add(r0)
            r9.add(r7)
            if (r5 != 0) goto L188
            r12 = 0
            goto L247
        L188:
            r0 = 1208552154(0x48090ada, float:140331.4)
            r6.P(r0)
            r0 = 80
            float r0 = (float) r0
            O0.i$a r7 = O0.i.a.f14365a
            O0.i r7 = S.C2062f1.f(r7, r0)
            float r8 = r5.getImageAspectRatio()
            r10 = 0
            O0.i r7 = S.J0.a(r7, r8, r10)
            r8 = 1
            float r8 = (float) r8
            a0.g r8 = p003a0.h.a(r8)
            O0.i r14 = Kf.f.f(r7, r8)
            int r7 = r5.getContentType()
            r8 = 2
            if (r7 != r8) goto L1ba
            j7.a r7 = p199j7.a.BOUNDED_BOX
            java.lang.String r7 = r7.a()
        L1b7:
            r19 = r7
            goto L1c1
        L1ba:
            j7.a r7 = p199j7.a.SPECIFIC_RECTANGLE
            java.lang.String r7 = r7.a()
            goto L1b7
        L1c1:
            int r7 = r5.getContentType()
            if (r7 != r8) goto L1cc
            m1.k$a$a r7 = p252m1.InterfaceC5453k.a.f64979a
        L1c9:
            r23 = r7
            goto L1cf
        L1cc:
            m1.k$a$e r7 = p252m1.InterfaceC5453k.a.f64980b
            goto L1c9
        L1cf:
            com.apple.android.music.ui.modal.X r10 = new com.apple.android.music.ui.modal.X
            r21 = 0
            r25 = 229175(0x37f37, float:3.21143E-40)
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            r20 = 0
            r22 = 0
            r18 = r0
            r24 = r5
            r10.<init>(r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            java.lang.String r13 = r5.getSubtitle()
            z0.E1 r0 = Rb.n.f17010e
            java.lang.Object r7 = r6.y(r0)
            bc.g r7 = (p036bc.g) r7
            g8.a r7 = r7.f35716t
            z1.X r16 = r7.d(r6)
            r7 = 2131100716(0x7f06042c, float:1.7813821E38)
            long r14 = p411u1.a.a(r6, r7)
            com.apple.android.music.ui.modal.c0 r11 = new com.apple.android.music.ui.modal.c0
            r12 = 0
            r18 = 81
            r17 = 1
            r11.<init>(r12, r13, r14, r16, r17, r18)
            java.lang.String r14 = r5.getTitle()
            r5 = r30
            java.lang.Object r5 = r6.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r7 = r5.f35667z
            java.lang.Object r0 = r6.y(r0)
            bc.g r0 = (p036bc.g) r0
            g8.a r0 = r0.f35709m
            z1.X r17 = r0.d(r6)
            com.apple.android.music.ui.modal.c0 r12 = new com.apple.android.music.ui.modal.c0
            r13 = 0
            r19 = 81
            r18 = 2
            r15 = r7
            r12.<init>(r13, r14, r15, r17, r18, r19)
            com.apple.android.music.ui.modal.b1 r31 = new com.apple.android.music.ui.modal.b1
            r36 = 0
            r37 = 20
            r34 = 0
            r32 = r10
            r35 = r11
            r33 = r12
            r31.<init>(r32, r33, r34, r35, r36, r37)
            r10 = 0
            r6.Y(r10)
            r12 = r31
        L247:
            com.apple.android.music.ui.modal.O0 r8 = new com.apple.android.music.ui.modal.O0
            r10 = 0
            r11 = 0
            r13 = 22
            r8.<init>(r9, r10, r11, r12, r13)
            r1.showModalBottomSheet(r8)
        L253:
            z0.S0 r6 = r6.a0()
            if (r6 == 0) goto L262
            com.apple.android.music.collection.mediaapi.fragment.N0 r0 = new com.apple.android.music.collection.mediaapi.fragment.N0
            r5 = r45
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f85921d = r0
        L262:
            return
    }

    @android.annotation.SuppressLint({"ConfigurationScreenWidthHeight"})
    public final void u1(p506z0.InterfaceC6988n r64, int r65) {
            r63 = this;
            r2 = r63
            r0 = 0
            r3 = 0
            r6 = 3
            r7 = 980029108(0x3a6a0eb4, float:8.9285825E-4)
            r8 = r64
            z0.q r12 = r8.i(r7)
            r7 = r65 & 6
            r8 = 2
            if (r7 != 0) goto L1f
            boolean r7 = r12.C(r2)
            if (r7 == 0) goto L1b
            r7 = 4
            goto L1c
        L1b:
            r7 = r8
        L1c:
            r7 = r65 | r7
            goto L21
        L1f:
            r7 = r65
        L21:
            r9 = r7 & 3
            if (r9 != r8) goto L33
            boolean r9 = r12.j()
            if (r9 != 0) goto L2c
            goto L33
        L2c:
            r12.I()
            r0 = r3
            r9 = r12
            goto Lca5
        L33:
            java.lang.Object r9 = r12.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r9 != r14) goto L45
            z0.S r9 = p506z0.V.f85954a
            ei.e r9 = r12.p()
            z0.e1 r9 = I.B0.f(r9, r12)
        L45:
            r17 = r9
            Nj.G r17 = (Nj.G) r17
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9 = r2.A1()
            Qj.x0 r9 = r9.getData()
            z0.t0 r9 = C4.f.c(r9, r12)
            r10 = 619949496(0x24f3adb8, float:1.0567874E-16)
            r12.P(r10)
            java.lang.Object r10 = r12.A()
            if (r10 != r14) goto L6a
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            z0.C0 r10 = C4.f.h(r10)
            r12.t(r10)
        L6a:
            r21 = r10
            z0.t0 r21 = (p506z0.InterfaceC7000t0) r21
            r12.Y(r3)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r10 = r2.A1()
            Qj.x0 r10 = r10.getErrorEventFlow()
            z0.t0 r10 = C4.f.c(r10, r12)
            r11 = 619953624(0x24f3bdd8, float:1.0570606E-16)
            r12.P(r11)
            java.lang.Object r11 = r12.A()
            if (r11 != r14) goto L92
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            z0.C0 r11 = C4.f.h(r11)
            r12.t(r11)
        L92:
            r15 = r11
            z0.t0 r15 = (p506z0.InterfaceC7000t0) r15
            r11 = 619955949(0x24f3c6ed, float:1.05721445E-16)
            java.lang.Object r11 = J3.C.d(r11, r12, r3)
            if (r11 != r14) goto La7
            q7.l r11 = p337q7.l.NONE
            z0.C0 r11 = C4.f.h(r11)
            r12.t(r11)
        La7:
            r16 = r11
            z0.t0 r16 = (p506z0.InterfaceC7000t0) r16
            r12.Y(r3)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            r13 = 619958846(0x24f3d23e, float:1.05740615E-16)
            r12.P(r13)
            boolean r13 = r12.C(r2)
            java.lang.Object r1 = r12.A()
            if (r13 != 0) goto Lc2
            if (r1 != r14) goto Lca
        Lc2:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$b r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$b
            r1.<init>(r2, r0)
            r12.t(r1)
        Lca:
            oi.p r1 = (p308oi.p) r1
            r12.Y(r3)
            p506z0.V.g(r11, r1, r12)
            r1 = 619966808(0x24f3f158, float:1.05793303E-16)
            r12.P(r1)
            boolean r1 = r12.C(r2)
            java.lang.Object r13 = r12.A()
            if (r1 != 0) goto Le4
            if (r13 != r14) goto Lec
        Le4:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$c r13 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$c
            r13.<init>(r2, r0)
            r12.t(r13)
        Lec:
            oi.p r13 = (p308oi.p) r13
            r12.Y(r3)
            p506z0.V.g(r11, r13, r12)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1 = r2.A1()
            Qj.x0 r1 = r1.getShaderState()
            z0.t0 r1 = C4.f.c(r1, r12)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r11 = r2.A1()
            Qj.x0 r11 = r11.getEditState()
            z0.t0 r11 = C4.f.c(r11, r12)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r13 = r2.A1()
            Qj.x0 r13 = r13.getFirstTrackColor()
            z0.t0 r13 = C4.f.c(r13, r12)
            z0.E1 r8 = p312p1.C5675o0.f67966h
            java.lang.Object r8 = r12.y(r8)
            O1.c r8 = (O1.c) r8
            z0.E1 r0 = p312p1.C5675o0.f67977t
            java.lang.Object r0 = r12.y(r0)
            p1.r1 r0 = (p312p1.r1) r0
            long r22 = r0.a()
            r24 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r22 & r24
            int r3 = (int) r3
            z0.T r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29971a
            java.lang.Object r22 = r12.y(r4)
            r0 = r22
            android.content.res.Configuration r0 = (android.content.res.Configuration) r0
            int r0 = r0.screenHeightDp
            java.lang.Object r4 = r12.y(r4)
            android.content.res.Configuration r4 = (android.content.res.Configuration) r4
            int r4 = r4.screenWidthDp
            kotlin.Pair r6 = new kotlin.Pair
            float r5 = (float) r4
            float r5 = com.apple.android.music.utils.ExtensionsKt.B(r5, r12)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r25 = r1
            float r1 = (float) r0
            float r1 = com.apple.android.music.utils.ExtensionsKt.B(r1, r12)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r6.<init>(r5, r1)
            W8.e r1 = W8.e.f24820a
            r1.getClass()
            W8.a r1 = W8.e.a(r12)
            z0.E1 r5 = Ta.T.f21236a
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r1, r5)
            int[] r5 = Ta.T.a.f21237a
            int r1 = r1.ordinal()
            r1 = r5[r1]
            switch(r1) {
                case 1: goto L186;
                case 2: goto L186;
                case 3: goto L184;
                case 4: goto L184;
                case 5: goto L182;
                case 6: goto L182;
                default: goto L17c;
            }
        L17c:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L182:
            r1 = 5
            goto L187
        L184:
            r1 = 3
            goto L187
        L186:
            r1 = 1
        L187:
            r5 = 620015810(0x24f4b0c2, float:1.0611757E-16)
            r12.P(r5)
            java.lang.Object r5 = r25.getValue()
            Ta.n0 r5 = (Ta.n0) r5
            r26 = r0
            Ta.n0$b r0 = Ta.n0.b.f21362a
            boolean r5 = kotlin.jvm.internal.l.c(r5, r0)
            r27 = r3
            r28 = 1063675494(0x3f666666, float:0.9)
            r29 = 1056964608(0x3f000000, float:0.5)
            java.lang.String r3 = "density"
            r31 = r4
            r4 = 31
            if (r5 == 0) goto L286
            int r5 = android.os.Build.VERSION.SDK_INT
            if (r5 < r4) goto L286
            r5 = 620019138(0x24f4bdc2, float:1.06139594E-16)
            r12.P(r5)
            boolean r5 = r12.O(r6)
            boolean r32 = r12.O(r8)
            r5 = r5 | r32
            boolean r32 = r12.e(r1)
            r5 = r5 | r32
            java.lang.Object r4 = r12.A()
            if (r5 != 0) goto L1d1
            if (r4 != r14) goto L1cd
            goto L1d1
        L1cd:
            r44 = r7
            goto L27f
        L1d1:
            float r4 = Ta.r.f21375j
            kotlin.jvm.internal.l.g(r8, r3)
            java.lang.Object r4 = r6.getFirst()
            java.lang.Number r4 = (java.lang.Number) r4
            float r34 = r4.floatValue()
            java.lang.Object r4 = r6.getSecond()
            java.lang.Number r4 = (java.lang.Number) r4
            float r35 = r4.floatValue()
            r4 = 1061997773(0x3f4ccccd, float:0.8)
            r5 = 1
            if (r1 == r5) goto L1f6
            r5 = 3
            if (r1 == r5) goto L1f6
            r5 = 5
            if (r1 == r5) goto L1f9
        L1f6:
            float r4 = r4 * r34
            goto L1fd
        L1f9:
            r4 = 1060320051(0x3f333333, float:0.7)
            goto L1f6
        L1fd:
            r5 = 1
            r33 = 1053609165(0x3ecccccd, float:0.4)
            if (r1 == r5) goto L209
            r5 = 3
            if (r1 == r5) goto L20f
            r5 = 5
            if (r1 == r5) goto L20c
        L209:
            float r5 = r35 * r33
            goto L211
        L20c:
            float r5 = r35 * r28
            goto L211
        L20f:
            float r5 = r35 * r29
        L211:
            r33 = 1069547520(0x3fc00000, float:1.5)
            float r36 = r5 / r35
            float r36 = r36 + r33
            float r37 = r36 * r35
            r33 = -1077936128(0xffffffffbfc00000, float:-1.5)
            float r38 = r35 * r33
            r33 = 1058642330(0x3f19999a, float:0.6)
            r36 = r4
            r4 = 1
            if (r1 == r4) goto L233
            r4 = 3
            if (r1 == r4) goto L22e
            r4 = 5
            if (r1 == r4) goto L22f
        L22b:
            r39 = r33
            goto L235
        L22e:
            r4 = 5
        L22f:
            r33 = 1050253722(0x3e99999a, float:0.3)
            goto L22b
        L233:
            r4 = 5
            goto L22b
        L235:
            r33 = 1055286886(0x3ee66666, float:0.45)
            r4 = 1
            if (r1 == r4) goto L241
            r4 = 3
            if (r1 == r4) goto L244
            r4 = 5
            if (r1 == r4) goto L244
        L241:
            r40 = r33
            goto L246
        L244:
            r40 = 1048576000(0x3e800000, float:0.25)
        L246:
            float r4 = Ta.r.f21375j
            float r4 = r8.A1(r4)
            r33 = r5
            android.graphics.Shader$TileMode r5 = android.graphics.Shader.TileMode.CLAMP
            V0.n r41 = Ta.a0.c(r4, r5)
            float r4 = Ta.r.f21376k
            float r4 = r8.A1(r4)
            android.graphics.Shader$TileMode r5 = android.graphics.Shader.TileMode.MIRROR
            V0.n r42 = Ta.a0.c(r4, r5)
            r5 = r33
            Ta.r r33 = new Ta.r
            kotlin.Pair r4 = new kotlin.Pair
            r43 = r5
            java.lang.Float r5 = java.lang.Float.valueOf(r36)
            r44 = r7
            java.lang.Float r7 = java.lang.Float.valueOf(r43)
            r4.<init>(r5, r7)
            r36 = r4
            r33.<init>(r34, r35, r36, r37, r38, r39, r40, r41, r42)
            r4 = r33
            r12.t(r4)
        L27f:
            Ta.r r4 = (Ta.r) r4
            r5 = 0
            r12.Y(r5)
            goto L28a
        L286:
            r44 = r7
            r5 = 0
            r4 = 0
        L28a:
            r12.Y(r5)
            r23 = r26
            z0.E1 r7 = Rb.n.f17008c
            java.lang.Object r7 = r12.y(r7)
            bc.l r7 = (p036bc.l) r7
            float r7 = r7.f35832r
            boolean r7 = java.lang.Float.isNaN(r7)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r26 = r2.A1()
            boolean r5 = r26.isAnthemEnabled()
            r26 = r4
            r4 = 620035597(0x24f4fe0d, float:1.0624851E-16)
            r12.P(r4)
            boolean r4 = r12.c(r7)
            boolean r5 = r12.c(r5)
            r4 = r4 | r5
            boolean r5 = r12.O(r8)
            r4 = r4 | r5
            java.lang.Object r5 = r12.A()
            r34 = r4
            if (r34 != 0) goto L2c5
            if (r5 != r14) goto L2e0
        L2c5:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r5 = r2.A1()
            boolean r5 = r5.isAnthemEnabled()
            if (r5 == 0) goto L2d8
            if (r7 == 0) goto L2d8
            float r5 = com.apple.android.music.ui.modal.C4117p0.f50994b
            float r5 = r8.A1(r5)
            goto L2d9
        L2d8:
            r5 = 0
        L2d9:
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r12.t(r5)
        L2e0:
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            r4 = 0
            r34 = 0
            r12.Y(r4)
            z0.E1 r4 = Ta.T.f21236a
            java.lang.Object r4 = r12.y(r4)
            Ta.m0 r4 = (Ta.m0) r4
            r35 = r9
            r9 = 620047719(0x24f52d67, float:1.0632873E-16)
            r12.P(r9)
            java.lang.Object r9 = r25.getValue()
            Ta.n0 r9 = (Ta.n0) r9
            boolean r0 = kotlin.jvm.internal.l.c(r9, r0)
            r36 = 1062836634(0x3f59999a, float:0.85)
            r37 = 1059481190(0x3f266666, float:0.65)
            r38 = 1073741824(0x40000000, float:2.0)
            if (r0 == 0) goto L4f1
            int r0 = android.os.Build.VERSION.SDK_INT
            r9 = 31
            r39 = 1065353216(0x3f800000, float:1.0)
            if (r0 < r9) goto L4e7
            r0 = 620051047(0x24f53a67, float:1.0635075E-16)
            r12.P(r0)
            boolean r0 = r12.O(r6)
            boolean r9 = r12.O(r8)
            r0 = r0 | r9
            boolean r9 = r12.e(r1)
            r0 = r0 | r9
            boolean r9 = r12.d(r5)
            r0 = r0 | r9
            java.lang.Object r9 = r12.A()
            if (r0 != 0) goto L344
            if (r9 != r14) goto L33a
            goto L344
        L33a:
            r43 = r3
            r41 = r10
            r42 = r11
            r11 = 1048576000(0x3e800000, float:0.25)
            goto L4de
        L344:
            float r0 = Ta.C2389n.f21350g
            kotlin.jvm.internal.l.g(r8, r3)
            java.lang.String r0 = "colors"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.Object r0 = r6.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            java.lang.Object r6 = r6.getSecond()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            float r9 = java.lang.Math.min(r0, r6)
            r40 = 1064514355(0x3f733333, float:0.95)
            float r9 = r9 * r40
            float r41 = java.lang.Math.max(r0, r6)
            float r41 = r41 * r29
            int r42 = (r9 > r41 ? 1 : (r9 == r41 ? 0 : -1))
            if (r42 <= 0) goto L378
            r48 = r41
            goto L37a
        L378:
            r48 = r9
        L37a:
            float r5 = r5 / r38
            float r5 = -r5
            r9 = 1
            if (r1 == r9) goto L3aa
            r9 = 3
            if (r1 == r9) goto L3aa
            r9 = 5
            if (r1 == r9) goto L397
            float r9 = Ta.C2389n.f21350g
            float r9 = r8.A1(r9)
            r46 = r0
            android.graphics.Shader$TileMode r0 = android.graphics.Shader.TileMode.CLAMP
            V0.n r0 = Ta.a0.c(r9, r0)
        L394:
            r50 = r0
            goto L3b9
        L397:
            r46 = r0
            float r0 = Ta.C2389n.f21350g
            r9 = 1070805811(0x3fd33333, float:1.65)
            float r0 = r0 * r9
            float r0 = r8.A1(r0)
            android.graphics.Shader$TileMode r9 = android.graphics.Shader.TileMode.CLAMP
            V0.n r0 = Ta.a0.c(r0, r9)
            goto L394
        L3aa:
            r46 = r0
            float r0 = Ta.C2389n.f21350g
            float r0 = r8.A1(r0)
            android.graphics.Shader$TileMode r9 = android.graphics.Shader.TileMode.CLAMP
            V0.n r0 = Ta.a0.c(r0, r9)
            goto L394
        L3b9:
            java.lang.Float r0 = java.lang.Float.valueOf(r34)
            V0.y r9 = new V0.y
            r49 = r5
            r47 = r6
            long r5 = r4.f21336a
            r9.<init>(r5)
            r41 = r10
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r0, r9)
            r0 = 1041865114(0x3e19999a, float:0.15)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r51 = r10
            long r9 = r4.f21340e
            r42 = r11
            r11 = 1051931443(0x3eb33333, float:0.35)
            r43 = r3
            long r2 = V0.C2558y.b(r9, r11)
            r45 = r11
            V0.y r11 = new V0.y
            r11.<init>(r2)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r11)
            java.lang.Float r0 = java.lang.Float.valueOf(r45)
            r52 = r2
            long r2 = r4.f21347m
            r11 = 1045220557(0x3e4ccccd, float:0.2)
            long r2 = V0.C2558y.b(r2, r11)
            V0.y r11 = new V0.y
            r11.<init>(r2)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r11)
            java.lang.Float r0 = java.lang.Float.valueOf(r29)
            r3 = r45
            long r9 = V0.C2558y.b(r9, r3)
            V0.y r3 = new V0.y
            r3.<init>(r9)
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r0, r3)
            java.lang.Float r0 = java.lang.Float.valueOf(r37)
            V0.y r3 = new V0.y
            r3.<init>(r5)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r0, r3)
            java.lang.Float r0 = java.lang.Float.valueOf(r36)
            r53 = r2
            long r2 = r4.l
            r54 = r9
            r55 = r10
            r11 = 1048576000(0x3e800000, float:0.25)
            long r9 = V0.C2558y.b(r2, r11)
            V0.y r11 = new V0.y
            r11.<init>(r9)
            kotlin.Pair r9 = new kotlin.Pair
            r9.<init>(r0, r11)
            java.lang.Float r0 = java.lang.Float.valueOf(r28)
            long r10 = r4.f21348n
            r4 = 1052770304(0x3ec00000, float:0.375)
            long r10 = V0.C2558y.b(r10, r4)
            V0.y r4 = new V0.y
            r4.<init>(r10)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r0, r4)
            java.lang.Float r0 = java.lang.Float.valueOf(r40)
            r11 = 1048576000(0x3e800000, float:0.25)
            long r2 = V0.C2558y.b(r2, r11)
            V0.y r4 = new V0.y
            r4.<init>(r2)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r4)
            java.lang.Float r0 = java.lang.Float.valueOf(r39)
            V0.y r3 = new V0.y
            r3.<init>(r5)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r0, r3)
            r58 = r2
            r59 = r4
            r56 = r9
            r57 = r10
            kotlin.Pair[] r0 = new kotlin.Pair[]{r51, r52, r53, r54, r55, r56, r57, r58, r59}
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 9
            r2.<init>(r3)
            r4 = 0
        L494:
            if (r4 >= r3) goto L4ad
            r5 = r0[r4]
            java.lang.Object r5 = r5.getSecond()
            V0.y r5 = (V0.C2558y) r5
            long r5 = r5.f23313a
            V0.y r9 = new V0.y
            r9.<init>(r5)
            r2.add(r9)
            r24 = 1
            int r4 = r4 + 1
            goto L494
        L4ad:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>(r3)
            r5 = 0
        L4b3:
            if (r5 >= r3) goto L4cd
            r6 = r0[r5]
            java.lang.Object r6 = r6.getFirst()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            r4.add(r6)
            r24 = 1
            int r5 = r5 + 1
            goto L4b3
        L4cd:
            V0.j0 r0 = new V0.j0
            r0.<init>(r2, r4)
            Ta.n r45 = new Ta.n
            r51 = r0
            r45.<init>(r46, r47, r48, r49, r50, r51)
            r9 = r45
            r12.t(r9)
        L4de:
            r0 = r9
            Ta.n r0 = (Ta.C2389n) r0
            r5 = 0
            r12.Y(r5)
            r2 = r0
            goto L4f5
        L4e7:
            r43 = r3
            r41 = r10
            r42 = r11
            r5 = 0
            r11 = 1048576000(0x3e800000, float:0.25)
            goto L4f4
        L4f1:
            r39 = 1065353216(0x3f800000, float:1.0)
            goto L4e7
        L4f4:
            r2 = 0
        L4f5:
            r12.Y(r5)
            r3 = 620065622(0x24f57356, float:1.064472E-16)
            r12.P(r3)
            java.lang.Object r3 = r25.getValue()
            Ta.n0 r3 = (Ta.n0) r3
            Ta.n0$b r4 = Ta.n0.b.f21362a
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L5cd
            int r3 = android.os.Build.VERSION.SDK_INT
            r9 = 31
            if (r3 < r9) goto L5cd
            r3 = 620068950(0x24f58056, float:1.0646922E-16)
            r12.P(r3)
            boolean r3 = r12.O(r8)
            boolean r5 = r12.e(r1)
            r3 = r3 | r5
            java.lang.Object r5 = r12.A()
            if (r3 != 0) goto L529
            if (r5 != r14) goto L52c
        L529:
            r3 = r43
            goto L530
        L52c:
            r3 = r43
            goto L5c6
        L530:
            kotlin.jvm.internal.l.g(r8, r3)
            r5 = 1127481344(0x43340000, float:180.0)
            r9 = 1
            if (r1 == r9) goto L553
            r9 = 3
            if (r1 == r9) goto L549
            r9 = 5
            if (r1 == r9) goto L549
            ui.a r6 = new ui.a
            r9 = r34
            r6.<init>(r9, r5)
        L545:
            r46 = r6
            r5 = 1
            goto L55b
        L549:
            r9 = r34
            ui.a r6 = new ui.a
            r5 = 1124204544(0x43020000, float:130.0)
            r6.<init>(r9, r5)
            goto L545
        L553:
            r9 = r34
            ui.a r6 = new ui.a
            r6.<init>(r9, r5)
            goto L545
        L55b:
            if (r1 == r5) goto L56b
            r9 = 3
            if (r1 == r9) goto L569
            r6 = 5
            if (r1 == r6) goto L566
        L563:
            r47 = 2
            goto L56f
        L566:
            r47 = r9
            goto L56f
        L569:
            r6 = 5
            goto L563
        L56b:
            r6 = 5
            r9 = 3
            r47 = r5
        L56f:
            if (r1 == r5) goto L575
            if (r1 == r9) goto L575
            if (r1 == r6) goto L578
        L575:
            r48 = r11
            goto L57a
        L578:
            r48 = r29
        L57a:
            if (r1 == r5) goto L580
            if (r1 == r9) goto L583
            if (r1 == r6) goto L583
        L580:
            r49 = r37
            goto L585
        L583:
            r49 = r36
        L585:
            if (r1 == r5) goto L593
            if (r1 == r9) goto L58b
            if (r1 == r6) goto L58e
        L58b:
            r50 = r38
            goto L595
        L58e:
            r10 = 1074790400(0x40100000, float:2.25)
            r50 = r10
            goto L595
        L593:
            r50 = r39
        L595:
            if (r1 == r5) goto L5b0
            if (r1 == r9) goto L5a9
            if (r1 == r6) goto L5a2
            float r5 = Ta.C2391p.f21366a
            float r5 = r8.A1(r5)
            goto L5b6
        L5a2:
            float r5 = Ta.C2391p.f21368c
            float r5 = r8.A1(r5)
            goto L5b6
        L5a9:
            float r5 = Ta.C2391p.f21367b
            float r5 = r8.A1(r5)
            goto L5b6
        L5b0:
            float r5 = Ta.C2391p.f21366a
            float r5 = r8.A1(r5)
        L5b6:
            Ta.q r45 = new Ta.q
            android.graphics.Shader$TileMode r6 = android.graphics.Shader.TileMode.CLAMP
            V0.n r51 = Ta.a0.c(r5, r6)
            r45.<init>(r46, r47, r48, r49, r50, r51)
            r5 = r45
            r12.t(r5)
        L5c6:
            Ta.q r5 = (Ta.C2392q) r5
            r0 = 0
            r12.Y(r0)
            goto L5d1
        L5cd:
            r3 = r43
            r0 = 0
            r5 = 0
        L5d1:
            r12.Y(r0)
            r6 = 620077244(0x24f5a0bc, float:1.0652411E-16)
            r12.P(r6)
            java.lang.Object r6 = r25.getValue()
            Ta.n0 r6 = (Ta.n0) r6
            boolean r4 = kotlin.jvm.internal.l.c(r6, r4)
            if (r4 == 0) goto L640
            int r4 = android.os.Build.VERSION.SDK_INT
            r9 = 31
            if (r4 < r9) goto L640
            r4 = 620080572(0x24f5adbc, float:1.0654613E-16)
            r12.P(r4)
            boolean r4 = r12.O(r8)
            boolean r6 = r12.e(r1)
            r4 = r4 | r6
            java.lang.Object r6 = r12.A()
            if (r4 != 0) goto L603
            if (r6 != r14) goto L638
        L603:
            kotlin.jvm.internal.l.g(r8, r3)
            r4 = 1
            if (r1 == r4) goto L624
            r9 = 3
            if (r1 == r9) goto L61d
            r4 = 5
            if (r1 == r4) goto L616
            float r1 = Ta.C2387l.f21328a
            float r1 = r8.A1(r1)
            goto L62a
        L616:
            float r1 = Ta.C2387l.f21330c
            float r1 = r8.A1(r1)
            goto L62a
        L61d:
            float r1 = Ta.C2387l.f21329b
            float r1 = r8.A1(r1)
            goto L62a
        L624:
            float r1 = Ta.C2387l.f21328a
            float r1 = r8.A1(r1)
        L62a:
            Ta.m r6 = new Ta.m
            android.graphics.Shader$TileMode r3 = android.graphics.Shader.TileMode.CLAMP
            V0.n r1 = Ta.a0.c(r1, r3)
            r6.<init>(r1)
            r12.t(r6)
        L638:
            r1 = r6
            Ta.m r1 = (Ta.C2388m) r1
            r0 = 0
            r12.Y(r0)
            goto L642
        L640:
            r0 = 0
            r1 = 0
        L642:
            r12.Y(r0)
            java.lang.Object r3 = r41.getValue()
            com.apple.android.medialibrary.playlist.events.b r3 = (com.apple.android.medialibrary.playlist.events.b) r3
            r4 = 620088213(0x24f5cb95, float:1.06596694E-16)
            r12.P(r4)
            if (r3 != 0) goto L657
            r4 = r63
            r0 = 0
            goto L683
        L657:
            r4 = -84830601(0xfffffffffaf19677, float:-6.2719767E35)
            r12.P(r4)
            r4 = r63
            boolean r6 = r12.C(r4)
            java.lang.Object r8 = r12.A()
            if (r6 != 0) goto L66b
            if (r8 != r14) goto L674
        L66b:
            F7.j r8 = new F7.j
            r9 = 3
            r8.<init>(r4, r9)
            r12.t(r8)
        L674:
            oi.a r8 = (p308oi.a) r8
            r0 = 0
            r12.Y(r0)
            int r6 = r44 << 6
            r6 = r6 & 896(0x380, float:1.256E-42)
            r4.s1(r3, r8, r12, r6)
            kotlin.Unit r3 = kotlin.Unit.f62964a
        L683:
            r12.Y(r0)
            r3 = 620117086(0x24f63c5e, float:1.0678776E-16)
            r12.P(r3)
            java.lang.Object r3 = r35.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto Lc8e
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r4.A1()
            long r8 = r3.getPid()
            java.lang.Long r3 = java.lang.Long.valueOf(r8)
            r6 = 620099407(0x24f5f74f, float:1.0667077E-16)
            r12.P(r6)
            boolean r6 = r12.C(r4)
            java.lang.Object r8 = r12.A()
            if (r6 != 0) goto L6b6
            if (r8 != r14) goto L6bf
        L6b6:
            D1.g r8 = new D1.g
            r9 = 5
            r8.<init>(r4, r9)
            r12.t(r8)
        L6bf:
            oi.l r8 = (p308oi.l) r8
            r0 = 0
            r12.Y(r0)
            p506z0.V.c(r3, r8, r12)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r4.A1()
            J9.a r3 = r3.getPlaylistSession()
            if (r3 != 0) goto L6d4
            goto Lc8e
        L6d4:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r4.A1()
            Qj.x0 r3 = r3.getAnthemUpdate()
            z0.t0 r3 = p333q3.b.c(r3, r12)
            java.lang.Object r3 = r3.getValue()
            java.lang.String r3 = (java.lang.String) r3
            r6 = -84811896(0xfffffffffaf1df88, float:-6.2793865E35)
            r12.P(r6)
            boolean r6 = r12.C(r4)
            java.lang.Object r8 = r12.A()
            if (r6 != 0) goto L6fb
            if (r8 != r14) goto L6f9
            goto L6fb
        L6f9:
            r6 = 1
            goto L704
        L6fb:
            S.g0 r8 = new S.g0
            r6 = 1
            r8.<init>(r4, r6)
            r12.t(r8)
        L704:
            oi.l r8 = (p308oi.l) r8
            r0 = 0
            r12.Y(r0)
            p506z0.V.c(r3, r8, r12)
            r3 = -84806950(0xfffffffffaf1f2da, float:-6.2813458E35)
            r12.P(r3)
            java.lang.Object r3 = r12.A()
            if (r3 != r14) goto L721
            z0.A0 r3 = new z0.A0
            r3.<init>(r0)
            r12.t(r3)
        L721:
            z0.r0 r3 = (p506z0.InterfaceC6996r0) r3
            r8 = -84796838(0xfffffffffaf21a5a, float:-6.2853516E35)
            java.lang.Object r8 = J3.C.d(r8, r12, r0)
            if (r8 != r14) goto L734
            z0.A0 r8 = new z0.A0
            r8.<init>(r0)
            r12.t(r8)
        L734:
            z0.r0 r8 = (p506z0.InterfaceC6996r0) r8
            r12.Y(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r9 = r4.A1()
            Qj.x0 r9 = r9.getNumOfItemsInSession()
            z0.t0 r24 = C4.f.c(r9, r12)
            z0.E1 r9 = Rb.n.f17008c
            java.lang.Object r10 = r12.y(r9)
            bc.l r10 = (p036bc.l) r10
            float r10 = r10.f35833s
            java.lang.Object r9 = r12.y(r9)
            bc.l r9 = (p036bc.l) r9
            float r9 = r9.w
            z0.E1 r11 = p312p1.C5675o0.f67973p
            java.lang.Object r11 = r12.y(r11)
            r25 = r11
            p1.a1 r25 = (p312p1.InterfaceC5645a1) r25
            z0.E1 r11 = p312p1.C5675o0.f67967i
            java.lang.Object r11 = r12.y(r11)
            T0.o r11 = (T0.InterfaceC2347o) r11
            java.lang.Object r28 = r24.getValue()
            java.lang.Number r28 = (java.lang.Number) r28
            int r0 = r28.intValue()
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r28 = r4.A1()
            J9.a r28 = r28.getPlaylistSession()
            if (r28 == 0) goto L788
            boolean r28 = r28.B()
            java.lang.Boolean r28 = java.lang.Boolean.valueOf(r28)
            r6 = r28
            goto L789
        L788:
            r6 = 0
        L789:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r29 = r4.A1()
            J9.a r29 = r29.getPlaylistSession()
            if (r29 == 0) goto L7a4
            boolean r29 = r29.p()
            java.lang.Boolean r29 = java.lang.Boolean.valueOf(r29)
            r30 = r29
            r29 = r1
            r1 = r30
        L7a1:
            r30 = r2
            goto L7a8
        L7a4:
            r29 = r1
            r1 = 0
            goto L7a1
        L7a8:
            r2 = -84770960(0xfffffffffaf27f70, float:-6.295603E35)
            r12.P(r2)
            boolean r0 = r12.e(r0)
            boolean r2 = r12.O(r6)
            r0 = r0 | r2
            boolean r1 = r12.O(r1)
            r0 = r0 | r1
            java.lang.Object r1 = r12.A()
            if (r0 != 0) goto L7c4
            if (r1 != r14) goto L7d7
        L7c4:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r4.A1()
            boolean r0 = r0.hideUndoRedoButtons()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            z0.C0 r1 = C4.f.h(r0)
            r12.t(r1)
        L7d7:
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r0 = 0
            r12.Y(r0)
            java.lang.Object r2 = r42.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r2 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r2
            r6 = -84762583(0xfffffffffaf2a029, float:-6.2989214E35)
            r12.P(r6)
            boolean r2 = r12.O(r2)
            java.lang.Object r6 = r12.A()
            if (r2 != 0) goto L7f5
            if (r6 != r14) goto L80a
        L7f5:
            java.lang.Object r2 = r42.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r2 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r2
            boolean r2 = Ta.a0.d(r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            z0.C0 r6 = C4.f.h(r2)
            r12.t(r6)
        L80a:
            z0.t0 r6 = (p506z0.InterfaceC7000t0) r6
            r0 = 0
            r12.Y(r0)
            z0.t0 r2 = B1(r12)
            O4.w r0 = E1.M.g(r4)
            r32 = r1
            R4.m r1 = r0.f14735b
            bi.l<O4.s> r1 = r1.f16894f
            java.lang.Object r1 = r1.u()
            O4.s r1 = (O4.C1808s) r1
            r34 = r2
            r2 = -84751809(0xfffffffffaf2ca3f, float:-6.3031894E35)
            r12.P(r2)
            boolean r1 = r12.O(r1)
            java.lang.Object r2 = r12.A()
            if (r1 != 0) goto L83c
            if (r2 != r14) goto L839
            goto L83c
        L839:
            r1 = r2
            r0 = 0
            goto L84c
        L83c:
            R4.m r0 = r0.f14735b     // Catch: java.lang.Exception -> L847
            r1 = 2131361920(0x7f0a0080, float:1.8343606E38)
            O4.s r0 = r0.e(r1)     // Catch: java.lang.Exception -> L847
            r2 = r0
            goto L848
        L847:
            r2 = r4
        L848:
            r12.t(r2)
            goto L839
        L84c:
            r12.Y(r0)
            r2 = r1
            androidx.lifecycle.g0 r2 = (androidx.lifecycle.g0) r2
            java.lang.Object r33 = r34.getValue()
            r0 = r33
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r33 = r13
            boolean r13 = r0.booleanValue()
            r40 = r1
            r1 = -84725093(0xfffffffffaf3329b, float:-6.3137727E35)
            r12.P(r1)
            java.lang.Object r1 = r12.A()
            if (r1 != r14) goto L87a
            F7.l r1 = new F7.l
            r41 = r5
            r5 = 5
            r1.<init>(r8, r5)
            r12.t(r1)
            goto L87c
        L87a:
            r41 = r5
        L87c:
            oi.a r1 = (p308oi.a) r1
            r5 = 0
            r12.Y(r5)
            float r34 = com.apple.android.music.ui.modal.C4117p0.f50993a
            java.lang.String r5 = "viewModelStoreOwner"
            kotlin.jvm.internal.l.g(r2, r5)
            java.lang.String r5 = "toolbarHeightInPx"
            kotlin.jvm.internal.l.g(r3, r5)
            java.lang.String r5 = "focusManager"
            kotlin.jvm.internal.l.g(r11, r5)
            r5 = -1693707757(0xffffffff9b0c1213, float:-1.1586369E-22)
            r12.P(r5)
            z0.E1 r5 = p312p1.C5675o0.f67966h
            java.lang.Object r5 = r12.y(r5)
            O1.c r5 = (O1.c) r5
            r42 = r6
            boolean r6 = r2 instanceof androidx.lifecycle.InterfaceC2919q
            if (r6 == 0) goto L8b1
            r6 = r2
            androidx.lifecycle.q r6 = (androidx.lifecycle.InterfaceC2919q) r6
            s3.a r6 = r6.getDefaultViewModelCreationExtras()
        L8ae:
            r35 = r8
            goto L8b4
        L8b1:
            s3.a$a r6 = p374s3.a.C0822a.f75177b
            goto L8ae
        L8b4:
            kotlin.jvm.internal.H r8 = kotlin.jvm.internal.G.f62970a
            r36 = r9
            java.lang.Class<com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel> r9 = com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel.class
            vi.d r8 = r8.b(r9)
            androidx.lifecycle.b0 r2 = p393t3.b.a(r8, r2, r6, r12)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = (com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel) r2
            r6 = 0
            boolean r34 = r2.isEmptyState(r12, r6)
            boolean r8 = r2.isAnthemEnabled()
            Qj.x0 r9 = r2.getEditState()
            z0.t0 r9 = C4.f.c(r9, r12)
            Qj.x0 r2 = r2.getAnthemUpdate()
            z0.t0 r2 = p333q3.b.c(r2, r12)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            r38 = r8
            r8 = -1864985151(0xffffffff90d695c1, float:-8.463885E-29)
            r12.P(r8)
            boolean r8 = r12.c(r13)
            boolean r39 = r12.C(r11)
            r8 = r8 | r39
            r39 = r8
            java.lang.Object r8 = r12.A()
            if (r39 != 0) goto L8ff
            if (r8 != r14) goto L8fc
            goto L8ff
        L8fc:
            r39 = r10
            goto L90a
        L8ff:
            com.apple.android.music.ui.modal.l0 r8 = new com.apple.android.music.ui.modal.l0
            r39 = r10
            r10 = 0
            r8.<init>(r13, r11, r10)
            r12.t(r8)
        L90a:
            oi.p r8 = (p308oi.p) r8
            r12.J()
            p506z0.V.g(r6, r8, r12)
            r6 = -1864976784(0xffffffff90d6b670, float:-8.4689206E-29)
            r12.P(r6)
            java.lang.Object r6 = r12.A()
            if (r6 != r14) goto L931
            if (r38 == 0) goto L925
            if (r7 == 0) goto L925
            float r6 = com.apple.android.music.ui.modal.C4117p0.f50994b
            goto L928
        L925:
            r6 = 0
            float r8 = (float) r6
            r6 = r8
        L928:
            O1.f r8 = new O1.f
            r8.<init>(r6)
            r12.t(r8)
            r6 = r8
        L931:
            O1.f r6 = (O1.f) r6
            float r6 = r6.f14397a
            r12.J()
            java.util.WeakHashMap<android.view.View, S.w1> r8 = S.w1.f18866x
            S.w1 r8 = S.w1.a.c(r12)
            S.b r8 = r8.f18871e
            n2.b r8 = r8.e()
            int r8 = r8.f65673d
            r37 = r11
            r10 = 0
            java.lang.Object[] r11 = new java.lang.Object[r10]
            r10 = -1864964207(0xffffffff90d6e791, float:-8.47649E-29)
            r12.P(r10)
            java.lang.Object r10 = r12.A()
            if (r10 != r14) goto L963
            Sa.F r10 = new Sa.F
            r43 = r15
            r15 = 3
            r10.<init>(r15)
            r12.t(r10)
            goto L965
        L963:
            r43 = r15
        L965:
            oi.a r10 = (p308oi.a) r10
            r12.J()
            r15 = 48
            java.lang.Object r10 = L0.d.d(r11, r10, r12, r15)
            z0.t0 r10 = (p506z0.InterfaceC7000t0) r10
            com.apple.android.music.ui.modal.u0 r11 = com.apple.android.music.ui.modal.EnumC4126u0.COLLAPSED
            r15 = -1864959383(0xffffffff90d6fa69, float:-8.4793935E-29)
            r12.P(r15)
            boolean r15 = r12.O(r5)
            boolean r45 = r12.e(r8)
            r15 = r15 | r45
            r45 = r11
            java.lang.Object r11 = r12.A()
            if (r15 != 0) goto L98e
            if (r11 != r14) goto L996
        L98e:
            com.apple.android.music.ui.modal.d0 r11 = new com.apple.android.music.ui.modal.d0
            r11.<init>(r5, r6, r1, r8)
            r12.t(r11)
        L996:
            oi.a r11 = (p308oi.a) r11
            r12.J()
            r1 = -1864944484(0xffffffff90d7349c, float:-8.4883605E-29)
            r12.P(r1)
            boolean r1 = r12.O(r5)
            java.lang.Object r6 = r12.A()
            if (r1 != 0) goto L9ad
            if (r6 != r14) goto L9b6
        L9ad:
            b9.i r6 = new b9.i
            r15 = 3
            r6.<init>(r5, r15, r3)
            r12.t(r6)
        L9b6:
            oi.a r6 = (p308oi.a) r6
            r12.J()
            r1 = -1864940342(0xffffffff90d744ca, float:-8.4908534E-29)
            r12.P(r1)
            boolean r1 = r12.c(r13)
            java.lang.Object r5 = r12.A()
            if (r1 != 0) goto L9cd
            if (r5 != r14) goto L9d5
        L9cd:
            com.apple.android.music.ui.modal.e0 r5 = new com.apple.android.music.ui.modal.e0
            r5.<init>(r13)
            r12.t(r5)
        L9d5:
            oi.a r5 = (p308oi.a) r5
            r12.J()
            r1 = -1864938732(0xffffffff90d74b14, float:-8.4918223E-29)
            r12.P(r1)
            boolean r1 = r12.O(r10)
            boolean r8 = r12.O(r9)
            r1 = r1 | r8
            java.lang.Object r8 = r12.A()
            if (r1 != 0) goto L9f1
            if (r8 != r14) goto L9f9
        L9f1:
            b9.j r8 = new b9.j
            r8.<init>(r10, r9)
            r12.t(r8)
        L9f9:
            oi.a r8 = (p308oi.a) r8
            r12.J()
            java.lang.String r1 = "expandedHeight"
            kotlin.jvm.internal.l.g(r6, r1)
            r1 = 940054238(0x380816de, float:3.2446223E-5)
            r12.P(r1)
            java.lang.Object r1 = r11.invoke()
            O1.f r1 = (O1.f) r1
            float r1 = r1.f14397a
            java.lang.Object r6 = r6.invoke()
            O1.f r6 = (O1.f) r6
            float r6 = r6.f14397a
            java.lang.Object r8 = r8.invoke()
            z0.t0 r8 = C4.f.j(r8, r12)
            java.lang.Object r5 = r5.invoke()
            z0.t0 r5 = C4.f.j(r5, r12)
            r11 = -406972586(0xffffffffe7be1756, float:-1.7953602E24)
            r12.P(r11)
            java.lang.Object r11 = r12.A()
            if (r11 != r14) goto La3c
            z0.C0 r11 = C4.f.h(r45)
            r12.t(r11)
        La3c:
            r15 = r11
            z0.t0 r15 = (p506z0.InterfaceC7000t0) r15
            r12.J()
            O1.f r11 = new O1.f
            r11.<init>(r1)
            r22 = r3
            O1.f r3 = new O1.f
            r3.<init>(r6)
            r45 = r9
            z0.k1 r9 = r12.f86127G
            r46 = r10
            int r10 = r9.f86055g
            r47 = r13
            int r13 = r9.f86056h
            if (r10 >= r13) goto La63
            int[] r13 = r9.f86050b
            java.lang.Object r9 = r9.p(r10, r13)
            goto La64
        La63:
            r9 = 0
        La64:
            java.lang.Object r9 = p506z0.C7001u.d(r9, r11, r3)
            if (r9 != 0) goto La6f
            z0.d0 r9 = new z0.d0
            r9.<init>(r11, r3)
        La6f:
            r3 = -406969900(0xffffffffe7be21d4, float:-1.7957473E24)
            r12.F(r3, r9)
            java.lang.Object r3 = r15.getValue()
            com.apple.android.music.ui.modal.u0 r3 = (com.apple.android.music.ui.modal.EnumC4126u0) r3
            I.C r9 = I.D.f6597d
            r10 = 250(0xfa, float:3.5E-43)
            r11 = 2
            r13 = 0
            I.R0 r10 = I.C1251m.f(r10, r13, r9, r11)
            r9 = -406965257(0xffffffffe7be33f7, float:-1.7964164E24)
            r12.P(r9)
            boolean r9 = r12.d(r1)
            boolean r11 = r12.d(r6)
            r9 = r9 | r11
            java.lang.Object r11 = r12.A()
            if (r9 != 0) goto La9c
            if (r11 != r14) goto Laa4
        La9c:
            com.apple.android.music.ui.modal.g0 r11 = new com.apple.android.music.ui.modal.g0
            r11.<init>(r1, r6)
            r12.t(r11)
        Laa4:
            r9 = r11
            oi.l r9 = (p308oi.l) r9
            r12.J()
            r1 = -406956587(0xffffffffe7be55d5, float:-1.7976659E24)
            r12.P(r1)
            boolean r1 = r12.O(r8)
            boolean r6 = r12.O(r5)
            r1 = r1 | r6
            java.lang.Object r6 = r12.A()
            if (r1 != 0) goto Lac1
            if (r6 != r14) goto Laca
        Lac1:
            com.apple.android.music.ui.modal.h0 r6 = new com.apple.android.music.ui.modal.h0
            r13 = 0
            r6.<init>(r8, r13, r5)
            r12.t(r6)
        Laca:
            r11 = r6
            oi.p r11 = (p308oi.p) r11
            r12.J()
            r13 = 12
            r8 = r3
            r20 = r24
            r1 = r33
            r24 = r36
            r6 = r39
            r64 = r45
            r3 = r46
            r5 = r47
            r46 = r16
            r16 = r35
            r45 = r37
            r35 = 5
            xh.Q r8 = O2.j.k(r8, r9, r10, r11, r12, r13)
            r9 = r12
            r10 = -406943669(0xffffffffe7be884b, float:-1.7995276E24)
            r9.P(r10)
            boolean r10 = r9.O(r8)
            java.lang.Object r11 = r9.A()
            if (r10 != 0) goto Lb00
            if (r11 != r14) goto Lb09
        Lb00:
            com.apple.android.music.ui.modal.k0 r11 = new com.apple.android.music.ui.modal.k0
            r10 = 0
            r11.<init>(r8, r15, r10)
            r9.t(r11)
        Lb09:
            oi.p r11 = (p308oi.p) r11
            r9.J()
            p506z0.V.g(r8, r11, r9)
            r9.M()
            r9.J()
            java.lang.Object r10 = r64.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.j r10 = (com.apple.android.music.collection.mediaapi.viewmodel.j) r10
            r11 = -1864927956(0xffffffff90d7752c, float:-8.498308E-29)
            r9.P(r11)
            r11 = r64
            boolean r12 = r9.O(r11)
            boolean r13 = r9.O(r8)
            r12 = r12 | r13
            boolean r13 = r9.O(r3)
            r12 = r12 | r13
            java.lang.Object r13 = r9.A()
            if (r12 != 0) goto Lb3b
            if (r13 != r14) goto Lb44
        Lb3b:
            com.apple.android.music.ui.modal.m0 r13 = new com.apple.android.music.ui.modal.m0
            r12 = 0
            r13.<init>(r8, r3, r11, r12)
            r9.t(r13)
        Lb44:
            oi.p r13 = (p308oi.p) r13
            r9.J()
            p506z0.V.g(r10, r13, r9)
            z0.t0 r10 = C4.f.j(r8, r9)
            r13 = 0
            java.lang.Object[] r11 = new java.lang.Object[r13]
            r12 = -1864905423(0xffffffff90d7cd31, float:-8.5118695E-29)
            r9.P(r12)
            java.lang.Object r12 = r9.A()
            if (r12 != r14) goto Lb69
            F7.k r12 = new F7.k
            r15 = r35
            r12.<init>(r15)
            r9.t(r12)
        Lb69:
            oi.a r12 = (p308oi.a) r12
            r9.J()
            r15 = 48
            java.lang.Object r11 = L0.d.d(r11, r12, r9, r15)
            z0.t0 r11 = (p506z0.InterfaceC7000t0) r11
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r34)
            java.lang.Object r15 = r2.getValue()
            java.lang.String r15 = (java.lang.String) r15
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r7)
            r44 = r6
            r6 = -1864901621(0xffffffff90d7dc0b, float:-8.514158E-29)
            r9.P(r6)
            r6 = r34
            boolean r33 = r9.c(r6)
            boolean r34 = r9.O(r2)
            r33 = r33 | r34
            boolean r34 = r9.c(r7)
            r33 = r33 | r34
            boolean r34 = r9.O(r11)
            r33 = r33 | r34
            boolean r34 = r9.O(r10)
            r33 = r33 | r34
            r37 = r2
            java.lang.Object r2 = r9.A()
            if (r33 != 0) goto Lbb9
            if (r2 != r14) goto Lbb5
            goto Lbb9
        Lbb5:
            r35 = r7
            r6 = r10
            goto Lbcf
        Lbb9:
            com.apple.android.music.ui.modal.n0 r33 = new com.apple.android.music.ui.modal.n0
            r39 = 0
            r34 = r6
            r35 = r7
            r38 = r10
            r36 = r11
            r33.<init>(r34, r35, r36, r37, r38, r39)
            r2 = r33
            r6 = r38
            r9.t(r2)
        Lbcf:
            oi.p r2 = (p308oi.p) r2
            r9.J()
            p506z0.V.e(r12, r15, r13, r2, r9)
            r2 = -1864885181(0xffffffff90d81c43, float:-8.524052E-29)
            r9.P(r2)
            boolean r2 = r9.c(r5)
            boolean r7 = r9.O(r6)
            r2 = r2 | r7
            java.lang.Object r7 = r9.A()
            if (r2 != 0) goto Lbf1
            if (r7 != r14) goto Lbef
            goto Lbf1
        Lbef:
            r10 = 0
            goto Lbfa
        Lbf1:
            com.apple.android.music.ui.modal.o0 r7 = new com.apple.android.music.ui.modal.o0
            r10 = 0
            r7.<init>(r5, r6, r10)
            r9.t(r7)
        Lbfa:
            oi.p r7 = (p308oi.p) r7
            r9.J()
            p506z0.V.g(r0, r7, r9)
            com.apple.android.music.ui.modal.Y0 r2 = new com.apple.android.music.ui.modal.Y0
            r2.<init>(r8, r3)
            r9.J()
            r0 = -84720870(0xfffffffffaf3431a, float:-6.3154456E35)
            r9.P(r0)
            boolean r0 = r9.C(r4)
            java.lang.Object r3 = r9.A()
            if (r0 != 0) goto Lc1c
            if (r3 != r14) goto Lc25
        Lc1c:
            F7.m r3 = new F7.m
            r0 = 4
            r3.<init>(r4, r0)
            r9.t(r3)
        Lc25:
            oi.a r3 = (p308oi.a) r3
            r0 = 0
            r9.Y(r0)
            r5 = -84718584(0xfffffffffaf34c08, float:-6.316351E35)
            r9.P(r5)
            boolean r5 = r9.O(r1)
            java.lang.Object r6 = r9.A()
            if (r5 != 0) goto Lc3d
            if (r6 != r14) goto Lc45
        Lc3d:
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$d r6 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$d
            r6.<init>(r1)
            r9.t(r6)
        Lc45:
            oi.a r6 = (p308oi.a) r6
            r0 = 0
            r9.Y(r0)
            r5 = r0
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$e r0 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$e
            r61 = r3
            r62 = r6
            r60 = r9
            r10 = r25
            r6 = r26
            r15 = r27
            r8 = r29
            r7 = r30
            r18 = r32
            r12 = r35
            r1 = r40
            r5 = r41
            r19 = r42
            r13 = r43
            r9 = r44
            r11 = r45
            r14 = r46
            r3 = r2
            r2 = r4
            r4 = r22
            r22 = r31
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            r1 = 104789630(0x63ef67e, float:3.5916122E-35)
            r9 = r60
            r4 = 1
            H0.h r0 = H0.i.c(r1, r4, r0, r9)
            r1 = 384(0x180, float:5.38E-43)
            r3 = r61
            r6 = r62
            Ua.X.b(r3, r6, r0, r9, r1)
        Lc8c:
            r0 = 0
            goto Lc92
        Lc8e:
            r2 = r4
            r9 = r12
            r4 = 1
            goto Lc8c
        Lc92:
            r9.Y(r0)
            java.lang.Object r1 = r21.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Lca5
            r10 = 0
            Sb.E1.a(r10, r9, r0, r4)
        Lca5:
            z0.S0 r1 = r9.a0()
            if (r1 == 0) goto Lcb4
            com.apple.android.music.collection.mediaapi.fragment.V0 r3 = new com.apple.android.music.collection.mediaapi.fragment.V0
            r4 = r65
            r3.<init>(r4, r0, r2)
            r1.f85921d = r3
        Lcb4:
            return
    }

    public final void v1(p308oi.l<? super java.lang.String, kotlin.Unit> r10, int r11, p506z0.InterfaceC6988n r12, int r13) {
            r9 = this;
            r0 = -1620170861(0xffffffff9f6e2793, float:-5.0431195E-20)
            z0.q r7 = r12.i(r0)
            boolean r12 = r7.C(r10)
            if (r12 == 0) goto Lf
            r12 = 4
            goto L10
        Lf:
            r12 = 2
        L10:
            r12 = r12 | r13
            boolean r0 = r7.e(r11)
            if (r0 == 0) goto L1a
            r0 = 32
            goto L1c
        L1a:
            r0 = 16
        L1c:
            r12 = r12 | r0
            boolean r0 = r7.C(r9)
            if (r0 == 0) goto L26
            r0 = 256(0x100, float:3.59E-43)
            goto L28
        L26:
            r0 = 128(0x80, float:1.8E-43)
        L28:
            r12 = r12 | r0
            r0 = r12 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L3d
            boolean r0 = r7.j()
            if (r0 != 0) goto L36
            goto L3d
        L36:
            r7.I()
            r3 = r10
            r2 = r11
            goto L101
        L3d:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r9.A1()
            Qj.x0 r0 = r0.getRationaleState()
            z0.t0 r0 = C4.f.c(r0, r7)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1 = r9.A1()
            Qj.x0 r1 = r1.getEditState()
            z0.t0 r1 = C4.f.c(r1, r7)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r9.A1()
            Qj.x0 r2 = r2.getMotionEnabled()
            z0.t0 r2 = C4.f.c(r2, r7)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r3 = r9.A1()
            Qj.x0 r3 = r3.getSafetyMessage()
            z0.t0 r3 = C4.f.c(r3, r7)
            r4 = -1773325364(0xffffffff964d33cc, float:-1.6576112E-25)
            r7.P(r4)
            java.lang.Object r4 = r7.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r5) goto L87
            com.apple.android.music.collection.mediaapi.fragment.S0 r4 = new com.apple.android.music.collection.mediaapi.fragment.S0
            r4.<init>(r1, r0)
            z0.M r4 = C4.f.f(r4)
            r7.t(r4)
        L87:
            z0.D1 r4 = (p506z0.D1) r4
            r1 = 0
            r7.Y(r1)
            java.lang.Object r6 = r3.getValue()
            K6.b r6 = (K6.b) r6
            r8 = -1773314827(0xffffffff964d5cf5, float:-1.65891E-25)
            r7.P(r8)
            boolean r6 = r7.O(r6)
            java.lang.Object r8 = r7.A()
            if (r6 != 0) goto La5
            if (r8 != r5) goto Lb2
        La5:
            Sb.x1 r6 = new Sb.x1
            r8 = 1
            r6.<init>(r3, r8)
            z0.M r8 = C4.f.f(r6)
            r7.t(r8)
        Lb2:
            z0.D1 r8 = (p506z0.D1) r8
            r6 = -1773311183(0xffffffff964d6b31, float:-1.6593592E-25)
            java.lang.Object r6 = J3.C.d(r6, r7, r1)
            if (r6 != r5) goto Lc9
            com.apple.android.music.collection.mediaapi.fragment.T0 r5 = new com.apple.android.music.collection.mediaapi.fragment.T0
            r5.<init>(r4, r8)
            z0.M r6 = C4.f.f(r5)
            r7.t(r6)
        Lc9:
            z0.D1 r6 = (p506z0.D1) r6
            r7.Y(r1)
            java.lang.Object r1 = r6.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r6 = r1.booleanValue()
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$h r1 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$h
            r1.<init>(r4, r0, r8, r2)
            r0 = 1561452090(0x5d11de3a, float:6.569314E17)
            r2 = 1
            H0.h r1 = H0.i.c(r0, r2, r1, r7)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$i r0 = new com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$i
            r0.<init>(r3, r4)
            r3 = 768349309(0x2dcc147d, float:2.3201214E-11)
            H0.h r4 = H0.i.c(r3, r2, r0, r7)
            r0 = r12 & 112(0x70, float:1.57E-43)
            r0 = r0 | 3078(0xc06, float:4.313E-42)
            int r12 = r12 << 6
            r12 = r12 & 896(0x380, float:1.256E-42)
            r8 = r0 | r12
            r5 = 0
            r3 = r10
            r2 = r11
            p453w7.C.c(r1, r2, r3, r4, r5, r6, r7, r8)
        L101:
            z0.S0 r10 = r7.a0()
            if (r10 == 0) goto L10e
            b0.X r11 = new b0.X
            r11.<init>(r9, r3, r2, r13)
            r10.f85921d = r11
        L10e:
            return
    }

    public final void w1(boolean r56, p308oi.l r57, Nj.G r58, boolean r59, boolean r60, int r61, p308oi.l r62, p308oi.l r63, p308oi.l r64, p308oi.a r65, p506z0.InterfaceC6988n r66, int r67) {
            r55 = this;
            r1 = r55
            r6 = r56
            r7 = r57
            r3 = r58
            r8 = r59
            r9 = r60
            r10 = r61
            r11 = r63
            r12 = r65
            r4 = -440690157(0xffffffffe5bb9a13, float:-1.1074059E23)
            r5 = r66
            z0.q r4 = r5.i(r4)
            boolean r5 = r4.c(r6)
            if (r5 == 0) goto L23
            r5 = 4
            goto L24
        L23:
            r5 = 2
        L24:
            r5 = r67 | r5
            boolean r16 = r4.C(r3)
            if (r16 == 0) goto L2f
            r16 = 256(0x100, float:3.59E-43)
            goto L31
        L2f:
            r16 = 128(0x80, float:1.8E-43)
        L31:
            r5 = r5 | r16
            boolean r16 = r4.c(r8)
            if (r16 == 0) goto L3c
            r16 = 2048(0x800, float:2.87E-42)
            goto L3e
        L3c:
            r16 = 1024(0x400, float:1.435E-42)
        L3e:
            r5 = r5 | r16
            boolean r16 = r4.c(r9)
            if (r16 == 0) goto L49
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L4b
        L49:
            r16 = 8192(0x2000, float:1.148E-41)
        L4b:
            r5 = r5 | r16
            boolean r16 = r4.e(r10)
            if (r16 == 0) goto L56
            r16 = 131072(0x20000, float:1.83671E-40)
            goto L58
        L56:
            r16 = 65536(0x10000, float:9.1835E-41)
        L58:
            r5 = r5 | r16
            boolean r16 = r4.C(r11)
            if (r16 == 0) goto L63
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L65
        L63:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L65:
            r5 = r5 | r16
            boolean r16 = r4.C(r12)
            if (r16 == 0) goto L70
            r16 = 4
            goto L72
        L70:
            r16 = 2
        L72:
            boolean r18 = r4.C(r1)
            if (r18 == 0) goto L7b
            r18 = 32
            goto L7d
        L7b:
            r18 = 16
        L7d:
            r16 = r16 | r18
            r18 = 306783379(0x12492493, float:6.34695E-28)
            r2 = r5 & r18
            r0 = 306783378(0x12492492, float:6.3469493E-28)
            if (r2 != r0) goto L9c
            r0 = r16 & 19
            r2 = 18
            if (r0 != r2) goto L9c
            boolean r0 = r4.j()
            if (r0 != 0) goto L96
            goto L9c
        L96:
            r4.I()
            r6 = r4
            goto L615
        L9c:
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            z0.t0 r2 = B1(r4)
            z0.E1 r14 = p312p1.C5675o0.f67973p
            java.lang.Object r14 = r4.y(r14)
            p1.a1 r14 = (p312p1.InterfaceC5645a1) r14
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r20 = r1.A1()
            Qj.x0 r13 = r20.getTitleToShow()
            z0.t0 r13 = C4.f.c(r13, r4)
            if (r6 != 0) goto L499
            r5 = 1871939578(0x6f9387fa, float:9.131736E28)
            r4.P(r5)
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r15 = 476030319(0x1c5fa56f, float:7.399833E-22)
            r4.P(r15)
            if (r8 != 0) goto Lcd
            if (r9 == 0) goto Ld0
        Lcd:
            r21 = r2
            goto L11f
        Ld0:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r15 = r1.A1()
            J9.a r15 = r15.getPlaylistSession()
            if (r15 == 0) goto Le7
            boolean r15 = r15.p()
            r21 = r2
            r2 = 1
            if (r15 != r2) goto Le5
            r15 = r2
            goto Leb
        Le5:
            r15 = 0
            goto Leb
        Le7:
            r21 = r2
            r2 = 1
            goto Le5
        Leb:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r17 = r1.A1()
            J9.a r17 = r17.getPlaylistSession()
            if (r17 == 0) goto Lfd
            boolean r6 = r17.B()
            if (r6 != r2) goto Lfd
            r6 = r2
            goto Lfe
        Lfd:
            r6 = 0
        Lfe:
            com.apple.android.music.collection.mediaapi.fragment.m1 r2 = new com.apple.android.music.collection.mediaapi.fragment.m1
            r2.<init>(r6, r1)
            r6 = 21131550(0x142711e, float:3.571333E-38)
            r8 = 1
            H0.h r2 = H0.i.c(r6, r8, r2, r4)
            r5.add(r2)
            com.apple.android.music.collection.mediaapi.fragment.n1 r2 = new com.apple.android.music.collection.mediaapi.fragment.n1
            r2.<init>(r15, r1)
            r6 = -1951967481(0xffffffff8ba75707, float:-6.4457004E-32)
            H0.h r2 = H0.i.c(r6, r8, r2, r4)
            r5.add(r2)
        L11d:
            r2 = 0
            goto L122
        L11f:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            goto L11d
        L122:
            r4.Y(r2)
            java.lang.Object r2 = r13.getValue()
            java.lang.String r2 = (java.lang.String) r2
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r1.A1()
            z0.t0 r2 = r2.getPlaylistPublicSwitchState()
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r6 = 476075388(0x1c60557c, float:7.422587E-22)
            r4.P(r6)
            java.lang.Object r6 = r4.A()
            if (r6 != r0) goto L152
            N5.P r6 = new N5.P
            r8 = 4
            r6.<init>(r7, r8)
            r4.t(r6)
        L152:
            oi.a r6 = (p308oi.a) r6
            r8 = 0
            r4.Y(r8)
            r8 = -1758820766(0xffffffff972a8662, float:-5.5099578E-25)
            r4.P(r8)
            if (r10 != 0) goto L162
            r8 = 1
            goto L163
        L162:
            r8 = 0
        L163:
            r13 = 1214726613(0x486741d5, float:236807.33)
            r4.P(r13)
            boolean r13 = r4.C(r1)
            java.lang.Object r15 = r4.A()
            if (r13 != 0) goto L175
            if (r15 != r0) goto L17e
        L175:
            I.A0 r15 = new I.A0
            r13 = 7
            r15.<init>(r1, r13)
            r4.t(r15)
        L17e:
            r28 = r15
            oi.a r28 = (p308oi.a) r28
            r13 = 0
            r4.Y(r13)
            r13 = 1214739313(0x48677371, float:237005.77)
            r4.P(r13)
            boolean r13 = r4.O(r6)
            boolean r15 = r4.C(r1)
            r13 = r13 | r15
            java.lang.Object r15 = r4.A()
            if (r13 != 0) goto L19d
            if (r15 != r0) goto L1a6
        L19d:
            androidx.work.impl.utils.n r15 = new androidx.work.impl.utils.n
            r13 = 1
            r15.<init>(r6, r13, r1)
            r4.t(r15)
        L1a6:
            r33 = r15
            oi.a r33 = (p308oi.a) r33
            r13 = 0
            r4.Y(r13)
            r6 = 1214752416(0x4867a6a0, float:237210.5)
            r4.P(r6)
            boolean r6 = r4.C(r1)
            boolean r13 = r4.C(r3)
            r6 = r6 | r13
            java.lang.Object r13 = r4.A()
            if (r6 != 0) goto L1c8
            if (r13 != r0) goto L1c6
            goto L1c8
        L1c6:
            r6 = 0
            goto L1d1
        L1c8:
            com.apple.android.music.collection.mediaapi.fragment.U0 r13 = new com.apple.android.music.collection.mediaapi.fragment.U0
            r6 = 0
            r13.<init>(r1, r6, r3)
            r4.t(r13)
        L1d1:
            oi.a r13 = (p308oi.a) r13
            r4.Y(r6)
            r6 = 1214776792(0x486805d8, float:237591.38)
            r4.P(r6)
            boolean r6 = r4.C(r1)
            boolean r13 = r4.C(r3)
            r6 = r6 | r13
            java.lang.Object r13 = r4.A()
            if (r6 != 0) goto L1ed
            if (r13 != r0) goto L1f6
        L1ed:
            X.g r13 = new X.g
            r6 = 1
            r13.<init>(r1, r6, r3)
            r4.t(r13)
        L1f6:
            oi.a r13 = (p308oi.a) r13
            r13 = 0
            r4.Y(r13)
            r6 = 1214791901(0x486840dd, float:237827.45)
            r4.P(r6)
            boolean r6 = r4.C(r3)
            boolean r13 = r4.C(r1)
            r6 = r6 | r13
            java.lang.Object r13 = r4.A()
            if (r6 != 0) goto L213
            if (r13 != r0) goto L21c
        L213:
            I.F0 r13 = new I.F0
            r6 = 1
            r13.<init>(r3, r6, r1)
            r4.t(r13)
        L21c:
            oi.l r13 = (p308oi.l) r13
            r6 = 0
            r4.Y(r6)
            r6 = 1214808086(0x48688016, float:238080.34)
            r4.P(r6)
            boolean r6 = r4.C(r1)
            java.lang.Object r15 = r4.A()
            if (r6 != 0) goto L234
            if (r15 != r0) goto L23d
        L234:
            K.K0 r15 = new K.K0
            r6 = 4
            r15.<init>(r1, r6)
            r4.t(r15)
        L23d:
            r38 = r15
            oi.a r38 = (p308oi.a) r38
            r6 = 0
            r4.Y(r6)
            r6 = 355117286(0x152aa8e6, float:3.4464464E-26)
            r4.P(r6)
            com.apple.android.music.ui.modal.Z r24 = new com.apple.android.music.ui.modal.Z
            float r46 = com.apple.android.music.ui.modal.H.f50686g
            z0.E1 r6 = Rb.n.f17009d
            java.lang.Object r15 = r4.y(r6)
            bc.a r15 = (p036bc.a) r15
            r66 = r8
            long r8 = r15.f35667z
            com.apple.android.music.ui.modal.X r39 = new com.apple.android.music.ui.modal.X
            r15 = 2131231541(0x7f080335, float:1.8079166E38)
            java.lang.Integer r40 = java.lang.Integer.valueOf(r15)
            r52 = 0
            r53 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r54 = 1048526(0xfffce, float:1.469298E-39)
            r44 = r8
            r39.<init>(r40, r41, r42, r43, r44, r46, r47, r48, r49, r50, r51, r52, r53, r54)
            r8 = 2132019183(0x7f1407ef, float:1.9676694E38)
            r9 = 6
            com.apple.android.music.ui.modal.c0 r27 = com.apple.android.music.ui.modal.a1.a(r8, r4, r9)
            r29 = 0
            java.lang.String r25 = "add_songs"
            r26 = r39
            r24.<init>(r25, r26, r27, r28, r29)
            r8 = r24
            com.apple.android.music.ui.modal.Z r29 = new com.apple.android.music.ui.modal.Z
            java.lang.Object r9 = r4.y(r6)
            bc.a r9 = (p036bc.a) r9
            r22 = r14
            long r14 = r9.f35667z
            com.apple.android.music.ui.modal.X r39 = new com.apple.android.music.ui.modal.X
            r9 = 2131231531(0x7f08032b, float:1.8079146E38)
            java.lang.Integer r40 = java.lang.Integer.valueOf(r9)
            r52 = 0
            r53 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r54 = 1048526(0xfffce, float:1.469298E-39)
            r44 = r14
            r39.<init>(r40, r41, r42, r43, r44, r46, r47, r48, r49, r50, r51, r52, r53, r54)
            r9 = 2132019218(0x7f140812, float:1.9676765E38)
            r14 = 6
            com.apple.android.music.ui.modal.c0 r32 = com.apple.android.music.ui.modal.a1.a(r9, r4, r14)
            r34 = 0
            java.lang.String r30 = "select"
            r31 = r39
            r29.<init>(r30, r31, r32, r33, r34)
            r9 = r29
            java.lang.Object r14 = r4.y(r6)
            bc.a r14 = (p036bc.a) r14
            long r14 = r14.f35667z
            com.apple.android.music.ui.modal.X r39 = new com.apple.android.music.ui.modal.X
            r17 = 2131231543(0x7f080337, float:1.807917E38)
            java.lang.Integer r40 = java.lang.Integer.valueOf(r17)
            r52 = 0
            r53 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r54 = 1048526(0xfffce, float:1.469298E-39)
            r44 = r14
            r39.<init>(r40, r41, r42, r43, r44, r46, r47, r48, r49, r50, r51, r52, r53, r54)
            r14 = 2132019216(0x7f140810, float:1.967676E38)
            r15 = 6
            com.apple.android.music.ui.modal.a1.a(r14, r4, r15)
            java.lang.Object r14 = r4.y(r6)
            bc.a r14 = (p036bc.a) r14
            long r14 = r14.f35667z
            com.apple.android.music.ui.modal.X r39 = new com.apple.android.music.ui.modal.X
            r17 = 2131231555(0x7f080343, float:1.8079194E38)
            java.lang.Integer r40 = java.lang.Integer.valueOf(r17)
            r52 = 0
            r53 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r54 = 1048526(0xfffce, float:1.469298E-39)
            r44 = r14
            r39.<init>(r40, r41, r42, r43, r44, r46, r47, r48, r49, r50, r51, r52, r53, r54)
            r14 = 2132019217(0x7f140811, float:1.9676763E38)
            r15 = 6
            com.apple.android.music.ui.modal.a1.a(r14, r4, r15)
            java.lang.Object r14 = r4.y(r6)
            bc.a r14 = (p036bc.a) r14
            long r14 = r14.f35667z
            com.apple.android.music.ui.modal.X r39 = new com.apple.android.music.ui.modal.X
            r17 = 2131231535(0x7f08032f, float:1.8079154E38)
            java.lang.Integer r40 = java.lang.Integer.valueOf(r17)
            r52 = 0
            r53 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r54 = 1048526(0xfffce, float:1.469298E-39)
            r44 = r14
            r39.<init>(r40, r41, r42, r43, r44, r46, r47, r48, r49, r50, r51, r52, r53, r54)
            if (r2 == 0) goto L373
            r14 = 2132018594(0x7f1405a2, float:1.96755E38)
        L371:
            r15 = 0
            goto L377
        L373:
            r14 = 2132019219(0x7f140813, float:1.9676767E38)
            goto L371
        L377:
            com.apple.android.music.ui.modal.a1.a(r14, r4, r15)
            r14 = 1756235491(0x68ae06e3, float:6.5745504E24)
            r4.P(r14)
            boolean r14 = r4.O(r13)
            boolean r15 = r4.c(r2)
            r14 = r14 | r15
            java.lang.Object r15 = r4.A()
            if (r14 != 0) goto L391
            if (r15 != r0) goto L399
        L391:
            com.apple.android.music.ui.modal.Z0 r15 = new com.apple.android.music.ui.modal.Z0
            r15.<init>(r13, r2)
            r4.t(r15)
        L399:
            oi.a r15 = (p308oi.a) r15
            r13 = 0
            r4.Y(r13)
            com.apple.android.music.ui.modal.Z r34 = new com.apple.android.music.ui.modal.Z
            java.lang.Object r2 = r4.y(r6)
            bc.a r2 = (p036bc.a) r2
            long r13 = r2.f35667z
            com.apple.android.music.ui.modal.X r36 = new com.apple.android.music.ui.modal.X
            r2 = 2131231955(0x7f0804d3, float:1.8080006E38)
            java.lang.Integer r40 = java.lang.Integer.valueOf(r2)
            r52 = 0
            r53 = 0
            r41 = 0
            r42 = 0
            r43 = 0
            r47 = 0
            r48 = 0
            r49 = 0
            r50 = 0
            r51 = 0
            r54 = 1048526(0xfffce, float:1.469298E-39)
            r44 = r13
            r39 = r36
            r39.<init>(r40, r41, r42, r43, r44, r46, r47, r48, r49, r50, r51, r52, r53, r54)
            r2 = 2132019254(0x7f140836, float:1.9676838E38)
            r15 = 6
            com.apple.android.music.ui.modal.c0 r37 = com.apple.android.music.ui.modal.a1.a(r2, r4, r15)
            r39 = 0
            java.lang.String r35 = "report_concern"
            r34.<init>(r35, r36, r37, r38, r39)
            r2 = r34
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r6.add(r8)
            if (r66 != 0) goto L3ee
            r6.add(r9)
        L3ee:
            r6.add(r2)
            com.apple.android.music.ui.modal.O0 r24 = new com.apple.android.music.ui.modal.O0
            r27 = 0
            r28 = 0
            r26 = 0
            r29 = 30
            r25 = r6
            r24.<init>(r25, r26, r27, r28, r29)
            r2 = r24
            r13 = 0
            r4.Y(r13)
            r4.Y(r13)
            r6 = 476077784(0x1c605ed8, float:7.4237966E-22)
            r4.P(r6)
            if (r60 != 0) goto L440
            com.apple.android.music.collection.mediaapi.fragment.p1 r6 = new com.apple.android.music.collection.mediaapi.fragment.p1
            r6.<init>(r1, r2)
            r2 = 554188336(0x21083e30, float:4.6160897E-19)
            r8 = 1
            H0.h r2 = H0.i.c(r2, r8, r6, r4)
            r5.add(r2)
            r2 = r0
            com.apple.android.music.collection.mediaapi.fragment.r1 r0 = new com.apple.android.music.collection.mediaapi.fragment.r1
            r17 = r5
            r5 = 0
            r9 = r2
            r6 = r4
            r14 = r17
            r13 = r21
            r2 = r22
            r4 = r64
            r0.<init>(r1, r2, r3, r4, r5)
            r4 = -2126116967(0xffffffff81460799, float:-3.6372308E-38)
            H0.h r0 = H0.i.c(r4, r8, r0, r6)
            r14.add(r0)
        L43e:
            r8 = 0
            goto L448
        L440:
            r9 = r0
            r6 = r4
            r14 = r5
            r13 = r21
            r2 = r22
            goto L43e
        L448:
            r6.Y(r8)
            r0 = r16
            H0.h r16 = com.apple.android.music.collection.mediaapi.fragment.I.f38741a
            r4 = 476111532(0x1c60e2ac, float:7.440835E-22)
            r6.P(r4)
            boolean r4 = r6.O(r13)
            boolean r5 = r6.O(r2)
            r4 = r4 | r5
            r0 = r0 & 14
            r8 = 4
            if (r0 != r8) goto L465
            r15 = 1
            goto L466
        L465:
            r15 = 0
        L466:
            r0 = r4 | r15
            boolean r4 = r6.C(r1)
            r0 = r0 | r4
            java.lang.Object r4 = r6.A()
            if (r0 != 0) goto L475
            if (r4 != r9) goto L47d
        L475:
            com.apple.android.music.collection.mediaapi.fragment.P0 r4 = new com.apple.android.music.collection.mediaapi.fragment.P0
            r4.<init>(r2, r12, r1, r13)
            r6.t(r4)
        L47d:
            r19 = r4
            oi.a r19 = (p308oi.a) r19
            r13 = 0
            r6.Y(r13)
            r23 = 0
            r18 = 1
            r22 = 24966(0x6186, float:3.4985E-41)
            r20 = r62
            r21 = r6
            r17 = r14
            Sb.E.a(r16, r17, r18, r19, r20, r21, r22, r23)
            r6.Y(r13)
            goto L615
        L499:
            r9 = r0
            r6 = r4
            r0 = 1875109204(0x6fc3e554, float:1.21253635E29)
            r6.P(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r1.A1()
            Qj.j0 r0 = r0.getNumTrackSelectedForDeletion()
            z0.t0 r0 = C4.f.c(r0, r6)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.Object r4 = r0.getValue()
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r4 >= r10) goto L4c0
            r4 = 1
            goto L4c1
        L4c0:
            r4 = 0
        L4c1:
            r8 = 476143288(0x1c615eb8, float:7.4568676E-22)
            r6.P(r8)
            r8 = 234881024(0xe000000, float:1.5777218E-30)
            r5 = r5 & r8
            r8 = 67108864(0x4000000, float:1.5046328E-36)
            if (r5 != r8) goto L4d0
            r5 = 1
            goto L4d1
        L4d0:
            r5 = 0
        L4d1:
            boolean r8 = r6.c(r4)
            r5 = r5 | r8
            boolean r8 = r6.C(r1)
            r5 = r5 | r8
            java.lang.Object r8 = r6.A()
            if (r5 != 0) goto L4e3
            if (r8 != r9) goto L4eb
        L4e3:
            com.apple.android.music.collection.mediaapi.fragment.Q0 r8 = new com.apple.android.music.collection.mediaapi.fragment.Q0
            r8.<init>(r11, r4, r1)
            r6.t(r8)
        L4eb:
            oi.l r8 = (p308oi.l) r8
            r13 = 0
            r6.Y(r13)
            r5 = 1722800718(0x66afda4e, float:4.1522057E23)
            r6.P(r5)
            float r31 = com.apple.android.music.ui.modal.H.f50686g
            z0.E1 r5 = Rb.n.f17009d
            java.lang.Object r5 = r6.y(r5)
            bc.a r5 = (p036bc.a) r5
            long r13 = r5.f35667z
            com.apple.android.music.ui.modal.X r24 = new com.apple.android.music.ui.modal.X
            r5 = 2131231552(0x7f080340, float:1.8079188E38)
            java.lang.Integer r25 = java.lang.Integer.valueOf(r5)
            r36 = 0
            r39 = 1048526(0xfffce, float:1.469298E-39)
            r26 = 0
            r27 = 0
            r28 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r37 = 0
            r38 = 0
            r29 = r13
            r24.<init>(r25, r26, r27, r28, r29, r31, r32, r33, r34, r35, r36, r37, r38, r39)
            if (r4 == 0) goto L52f
            r5 = 2132019194(0x7f1407fa, float:1.9676716E38)
        L52d:
            r13 = 0
            goto L533
        L52f:
            r5 = 2132019191(0x7f1407f7, float:1.967671E38)
            goto L52d
        L533:
            com.apple.android.music.ui.modal.c0 r27 = com.apple.android.music.ui.modal.a1.a(r5, r6, r13)
            r5 = 583972754(0x22ceb792, float:5.6030775E-18)
            r6.P(r5)
            boolean r5 = r6.O(r8)
            boolean r13 = r6.c(r4)
            r5 = r5 | r13
            java.lang.Object r13 = r6.A()
            if (r5 != 0) goto L54e
            if (r13 != r9) goto L557
        L54e:
            b9.c r13 = new b9.c
            r5 = 1
            r13.<init>(r5, r8, r4)
            r6.t(r13)
        L557:
            r28 = r13
            oi.a r28 = (p308oi.a) r28
            r13 = 0
            r6.Y(r13)
            r26 = r24
            com.apple.android.music.ui.modal.Z r24 = new com.apple.android.music.ui.modal.Z
            r29 = 0
            java.lang.String r25 = "multiselect"
            r24.<init>(r25, r26, r27, r28, r29)
            r4 = r24
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r5.add(r4)
            com.apple.android.music.ui.modal.O0 r24 = new com.apple.android.music.ui.modal.O0
            r27 = 0
            r29 = 30
            r26 = 0
            r28 = 0
            r25 = r5
            r24.<init>(r25, r26, r27, r28, r29)
            r4 = r24
            r13 = 0
            r6.Y(r13)
            com.apple.android.music.collection.mediaapi.fragment.s1 r5 = new com.apple.android.music.collection.mediaapi.fragment.s1
            r5.<init>(r1, r4)
            r4 = -1274061927(0xffffffffb40f5b99, float:-1.3351236E-7)
            r8 = 1
            H0.h r4 = H0.i.c(r4, r8, r5, r6)
            r2.add(r4)
            com.apple.android.music.collection.mediaapi.fragment.w1 r4 = new com.apple.android.music.collection.mediaapi.fragment.w1
            r4.<init>(r1, r0, r3, r7)
            r5 = 1551229122(0x5c75e0c2, float:2.7683397E17)
            H0.h r4 = H0.i.c(r5, r8, r4, r6)
            r2.add(r4)
            r4 = 476208285(0x1c625c9d, float:7.4896827E-22)
            r6.P(r4)
            java.lang.Object r4 = r6.A()
            if (r4 != r9) goto L5b8
            r6.t(r2)
            goto L5b9
        L5b8:
            r2 = r4
        L5b9:
            java.util.List r2 = (java.util.List) r2
            r13 = 0
            r6.Y(r13)
            com.apple.android.music.collection.mediaapi.fragment.l1 r4 = new com.apple.android.music.collection.mediaapi.fragment.l1
            r4.<init>(r1, r0)
            r0 = 77510792(0x49eb888, float:3.7315087E-36)
            r8 = 1
            H0.h r16 = H0.i.c(r0, r8, r4, r6)
            r0 = 476211485(0x1c62691d, float:7.4912983E-22)
            r6.P(r0)
            boolean r0 = r6.C(r1)
            java.lang.Object r4 = r6.A()
            if (r0 != 0) goto L5de
            if (r4 != r9) goto L5e7
        L5de:
            Ck.z0 r4 = new Ck.z0
            r0 = 2
            r4.<init>(r1, r0, r7)
            r6.t(r4)
        L5e7:
            r19 = r4
            oi.a r19 = (p308oi.a) r19
            r0 = 476210184(0x1c626408, float:7.4906415E-22)
            r13 = 0
            java.lang.Object r0 = J3.C.d(r0, r6, r13)
            if (r0 != r9) goto L5fe
            K.a0 r0 = new K.a0
            r15 = 6
            r0.<init>(r15)
            r6.t(r0)
        L5fe:
            r20 = r0
            oi.l r20 = (p308oi.l) r20
            r6.Y(r13)
            r23 = 4
            r18 = 0
            r22 = 24582(0x6006, float:3.4447E-41)
            r17 = r2
            r21 = r6
            Sb.E.a(r16, r17, r18, r19, r20, r21, r22, r23)
            r6.Y(r13)
        L615:
            z0.S0 r13 = r6.a0()
            if (r13 == 0) goto L633
            com.apple.android.music.collection.mediaapi.fragment.R0 r0 = new com.apple.android.music.collection.mediaapi.fragment.R0
            r2 = r56
            r5 = r59
            r6 = r60
            r8 = r62
            r4 = r3
            r3 = r7
            r7 = r10
            r9 = r11
            r11 = r12
            r10 = r64
            r12 = r67
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r13.f85921d = r0
        L633:
            return
    }

    public final com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel y1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f38864b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r0 = (com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel) r0
            return r0
    }
}
