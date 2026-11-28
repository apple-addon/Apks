package com.apple.android.music.songcredits;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R'\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\"\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010!R\u001d\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130#8F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/apple/android/music/songcredits/SongCreditsViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Landroid/os/Bundle;", "arguments", "", "setArguments", "(Landroid/os/Bundle;)V", "loadSongCredits", "Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;", "epoxyController", "onSaveInstanceState", "(Lcom/apple/android/music/songcredits/SongCreditsEpoxyController;)V", "onRestoreInstanceState", "", "songId", "Ljava/lang/String;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "_songCreditsLiveData$delegate", "Lai/k;", "get_songCreditsLiveData", "()Landroidx/lifecycle/MutableLiveData;", "_songCreditsLiveData", "Lw9/a;", "mediaApi$delegate", "getMediaApi", "()Lw9/a;", "mediaApi", "epoxyBundle$delegate", "getEpoxyBundle", "()Landroid/os/Bundle;", "epoxyBundle", "Landroidx/lifecycle/H;", "getSongCreditsLiveData", "()Landroidx/lifecycle/H;", "songCreditsLiveData", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SongCreditsViewModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    public static final com.apple.android.music.songcredits.SongCreditsViewModel.a Companion = null;
    private static final java.lang.String TAG = "SongCreditsViewModel";
    private final p020ai.k _songCreditsLiveData$delegate;
    private final p020ai.k epoxyBundle$delegate;
    private final p020ai.k mediaApi$delegate;
    private java.lang.String songId;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.songcredits.SongCreditsViewModel$loadSongCredits$1$1", f = "SongCreditsViewModel.kt", l = {54, 55}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.mediaapi.repository.MediaApiResponse f50521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.songcredits.SongCreditsViewModel f50523c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50524d;

        public b(com.apple.android.music.songcredits.SongCreditsViewModel r1, java.lang.String r2, kotlin.coroutines.Continuation<? super com.apple.android.music.songcredits.SongCreditsViewModel.b> r3) {
                r0 = this;
                r0.f50523c = r1
                r0.f50524d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.songcredits.SongCreditsViewModel$b r2 = new com.apple.android.music.songcredits.SongCreditsViewModel$b
                com.apple.android.music.songcredits.SongCreditsViewModel r0 = r1.f50523c
                java.lang.String r1 = r1.f50524d
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.songcredits.SongCreditsViewModel$b r0 = (com.apple.android.music.songcredits.SongCreditsViewModel.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r6.f50522b
                com.apple.android.music.songcredits.SongCreditsViewModel r2 = r6.f50523c
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = r6.f50521a
                p020ai.r.b(r7)
                goto L4a
            L14:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1c:
                p020ai.r.b(r7)
                goto L3c
            L20:
                p020ai.r.b(r7)
                w9.a r7 = com.apple.android.music.songcredits.SongCreditsViewModel.access$getMediaApi(r2)
                java.lang.String r1 = "include"
                java.lang.String r5 = "credits"
                java.util.Map r1 = F9.d.a(r1, r5)
                r6.f50522b = r4
                java.lang.String r4 = "songs"
                java.lang.String r5 = r6.f50524d
                java.lang.Object r7 = r7.b0(r6, r4, r5, r1)
                if (r7 != r0) goto L3c
                goto L48
            L3c:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r7 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r7
                r6.f50521a = r7
                r6.f50522b = r3
                java.lang.Object r6 = C9.E.e(r7, r6)
                if (r6 != r0) goto L49
            L48:
                return r0
            L49:
                r6 = r7
            L4a:
                r7 = 0
                if (r6 == 0) goto L5a
                com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getData()
                if (r6 == 0) goto L5a
                java.lang.Object r6 = p042bi.n.S(r6)
                com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
                goto L5b
            L5a:
                r6 = r7
            L5b:
                androidx.lifecycle.MutableLiveData r0 = com.apple.android.music.songcredits.SongCreditsViewModel.access$get_songCreditsLiveData(r2)
                com.apple.android.music.common.T0 r1 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS
                r1.<init>(r2, r6, r7)
                r0.postValue(r1)
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    static {
            com.apple.android.music.songcredits.SongCreditsViewModel$a r0 = new com.apple.android.music.songcredits.SongCreditsViewModel$a
            r0.<init>()
            com.apple.android.music.songcredits.SongCreditsViewModel.Companion = r0
            return
    }

    public SongCreditsViewModel() {
            r2 = this;
            r2.<init>()
            Sa.j r0 = new Sa.j
            r1 = 3
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2._songCreditsLiveData$delegate = r0
            G5.h r0 = new G5.h
            r1 = 6
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.mediaApi$delegate = r0
            M.b r0 = new M.b
            r1 = 4
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.epoxyBundle$delegate = r0
            return
    }

    private static final androidx.lifecycle.MutableLiveData _songCreditsLiveData_delegate$lambda$0() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData a() {
            androidx.lifecycle.MutableLiveData r0 = _songCreditsLiveData_delegate$lambda$0()
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMediaApi(com.apple.android.music.songcredits.SongCreditsViewModel r0) {
            w9.a r0 = r0.getMediaApi()
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_songCreditsLiveData(com.apple.android.music.songcredits.SongCreditsViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = r0.get_songCreditsLiveData()
            return r0
    }

    public static /* synthetic */ p455w9.InterfaceC6589a b() {
            w9.a r0 = mediaApi_delegate$lambda$1()
            return r0
    }

    public static /* synthetic */ android.os.Bundle c() {
            android.os.Bundle r0 = epoxyBundle_delegate$lambda$2()
            return r0
    }

    private static final android.os.Bundle epoxyBundle_delegate$lambda$2() {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            return r0
    }

    private final android.os.Bundle getEpoxyBundle() {
            r0 = this;
            ai.k r0 = r0.epoxyBundle$delegate
            java.lang.Object r0 = r0.getValue()
            android.os.Bundle r0 = (android.os.Bundle) r0
            return r0
    }

    private final p455w9.InterfaceC6589a getMediaApi() {
            r0 = this;
            ai.k r0 = r0.mediaApi$delegate
            java.lang.Object r0 = r0.getValue()
            w9.a r0 = (p455w9.InterfaceC6589a) r0
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity>> get_songCreditsLiveData() {
            r0 = this;
            ai.k r0 = r0._songCreditsLiveData$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private static final p455w9.InterfaceC6589a mediaApi_delegate$lambda$1() {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r0 = r0.getMediaApiWithHTTPCache()
            return r0
    }

    public final androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity>> getSongCreditsLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData r0 = r0.get_songCreditsLiveData()
            return r0
    }

    public final void loadSongCredits() {
            r4 = this;
            java.lang.String r0 = r4.songId
            if (r0 == 0) goto L12
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            com.apple.android.music.songcredits.SongCreditsViewModel$b r2 = new com.apple.android.music.songcredits.SongCreditsViewModel$b
            r3 = 0
            r2.<init>(r4, r0, r3)
            r4 = 3
            Nj.C1699g.c(r1, r3, r3, r2, r4)
        L12:
            return
    }

    public final void onRestoreInstanceState(com.apple.android.music.songcredits.SongCreditsEpoxyController r3) {
            r2 = this;
            android.os.Bundle r0 = r2.getEpoxyBundle()
            java.lang.String r1 = "saved_state_view_holders"
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L15
            if (r3 == 0) goto L15
            android.os.Bundle r2 = r2.getEpoxyBundle()
            r3.onRestoreInstanceState(r2)
        L15:
            return
    }

    public final void onSaveInstanceState(com.apple.android.music.songcredits.SongCreditsEpoxyController r1) {
            r0 = this;
            if (r1 == 0) goto L9
            android.os.Bundle r0 = r0.getEpoxyBundle()
            r1.onSaveInstanceState(r0)
        L9:
            return
    }

    public final void setArguments(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "arguments"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "item_id"
            boolean r1 = r3.containsKey(r0)
            if (r1 == 0) goto L14
            java.lang.String r3 = r3.getString(r0)
            r2.songId = r3
            return
        L14:
            java.lang.String r0 = "adamId"
            java.lang.String r3 = r3.getString(r0)
            r2.songId = r3
            return
    }
}
