package com.apple.android.music.room.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001eB#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b0\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R/\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f0\u000b0\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, d2 = {"Lcom/apple/android/music/room/viewmodel/PidRoomViewModel;", "Lcom/apple/android/music/room/viewmodel/IdRoomViewModel;", "Landroid/app/Application;", "application", "", "pid", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/app/Application;JLandroid/os/Bundle;)V", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getLiveResult", "()Landroidx/lifecycle/H;", "load", "J", "getPid", "()J", "Landroid/os/Bundle;", "getArgs", "()Landroid/os/Bundle;", "Landroidx/lifecycle/MutableLiveData;", "mSeeAllResult$delegate", "Lai/k;", "getMSeeAllResult", "()Landroidx/lifecycle/MutableLiveData;", "mSeeAllResult", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PidRoomViewModel extends com.apple.android.music.room.viewmodel.IdRoomViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.room.viewmodel.PidRoomViewModel.a Companion = null;
    private static final java.lang.String TAG = "PidRoomViewModel";
    private final android.os.Bundle args;
    private final p020ai.k mSeeAllResult$delegate;
    private final long pid;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.viewmodel.PidRoomViewModel f48656a;

        public b(com.apple.android.music.room.viewmodel.PidRoomViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f48656a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.room.viewmodel.PidRoomViewModel.access$getTAG$cp()
                com.apple.android.music.room.viewmodel.PidRoomViewModel r2 = r2.f48656a
                r2.getPid()
                androidx.lifecycle.MutableLiveData r2 = com.apple.android.music.room.viewmodel.PidRoomViewModel.access$getMSeeAllResult(r2)
                com.apple.android.music.common.T0 r3 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r0 = com.apple.android.music.common.U0.FAIL
                r1 = 0
                r3.<init>(r0, r1, r4)
                r2.postValue(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.room.viewmodel.PidRoomViewModel$load$2", f = "PidRoomViewModel.kt", l = {69}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48657a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.viewmodel.PidRoomViewModel f48658b;

        public c(com.apple.android.music.room.viewmodel.PidRoomViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.room.viewmodel.PidRoomViewModel.c> r2) {
                r0 = this;
                r0.f48658b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.room.viewmodel.PidRoomViewModel$c r1 = new com.apple.android.music.room.viewmodel.PidRoomViewModel$c
                com.apple.android.music.room.viewmodel.PidRoomViewModel r0 = r0.f48658b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.room.viewmodel.PidRoomViewModel$c r0 = (com.apple.android.music.room.viewmodel.PidRoomViewModel.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                r9 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r9.f48657a
                com.apple.android.music.room.viewmodel.PidRoomViewModel r2 = r9.f48658b
                r3 = 0
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L19
                if (r1 != r4) goto L11
                p020ai.r.b(r10)
                goto L67
            L11:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L19:
                p020ai.r.b(r10)
                android.os.Bundle r10 = r2.getArgs()
                if (r10 == 0) goto L29
                java.lang.String r1 = "profileViewRelationShipKey"
                java.lang.String r10 = r10.getString(r1)
                goto L2a
            L29:
                r10 = r5
            L2a:
                java.lang.String r1 = "collaborators"
                boolean r1 = kotlin.jvm.internal.l.c(r10, r1)
                if (r1 == 0) goto L93
                com.apple.android.music.AppleMusicApplication r10 = com.apple.android.music.AppleMusicApplication.f37873Q
                com.apple.android.music.AppleMusicApplication r10 = com.apple.android.music.AppleMusicApplication.a.c()
                r1 = 2132017997(0x7f14034d, float:1.9674288E38)
                java.lang.String r10 = r10.getString(r1)
                r2.setPageTitle(r10)
                com.apple.android.medialibrary.library.MediaLibrary$e r10 = com.apple.android.medialibrary.library.MediaLibrary.e.EntityTypeContainer
                M6.d$b r1 = M6.d.b.ID_TYPE_PID
                long r6 = r2.getPid()
                M6.d r8 = new M6.d
                r8.<init>(r10, r1, r6)
                com.apple.android.medialibrary.library.MediaLibrary r10 = com.apple.android.medialibrary.library.a.d0()
                if (r10 != 0) goto L58
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
            L58:
                com.apple.android.medialibrary.library.a r10 = (com.apple.android.medialibrary.library.a) r10
                zh.m r10 = r10.m0(r8, r3)
                r9.f48657a = r4
                java.lang.Object r10 = p515z9.j.b(r10, r9)
                if (r10 != r0) goto L67
                return r0
            L67:
                java.lang.String r9 = "toSuspendable(...)"
                kotlin.jvm.internal.l.f(r10, r9)
                com.apple.android.medialibrary.results.l r10 = (com.apple.android.medialibrary.results.l) r10
                r9 = 6
                com.apple.android.music.mediaapi.repository.MediaApiResponse r9 = C9.G.p(r10, r3, r5, r9)     // Catch: java.lang.Throwable -> L7a
                if (r9 == 0) goto L7c
                com.apple.android.music.mediaapi.models.MediaEntity[] r9 = r9.getData()     // Catch: java.lang.Throwable -> L7a
                goto L7d
            L7a:
                r9 = move-exception
                goto L8f
            L7c:
                r9 = r5
            L7d:
                r10.release()
                androidx.lifecycle.MutableLiveData r10 = com.apple.android.music.room.viewmodel.PidRoomViewModel.access$getMSeeAllResult(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
                r0.<init>(r1, r9, r5)
                r10.postValue(r0)
                goto Lac
            L8f:
                r10.release()
                throw r9
            L93:
                java.lang.String r9 = com.apple.android.music.room.viewmodel.PidRoomViewModel.access$getTAG$cp()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DEV ERROR! to implement load room from ML for relationship "
                r0.<init>(r1)
                r0.append(r10)
                java.lang.String r10 = r0.toString()
                int r9 = android.util.Log.e(r9, r10)
                Nj.K.c(r9)
            Lac:
                kotlin.Unit r9 = kotlin.Unit.f62964a
                return r9
        }
    }

    static {
            com.apple.android.music.room.viewmodel.PidRoomViewModel$a r0 = new com.apple.android.music.room.viewmodel.PidRoomViewModel$a
            r0.<init>()
            com.apple.android.music.room.viewmodel.PidRoomViewModel.Companion = r0
            return
    }

    public PidRoomViewModel(android.app.Application r2, long r3, android.os.Bundle r5) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            r1.pid = r3
            r1.args = r5
            N5.U r2 = new N5.U
            r3 = 7
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            r1.mSeeAllResult$delegate = r2
            return
    }

    public /* synthetic */ PidRoomViewModel(android.app.Application r1, long r2, android.os.Bundle r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r0 = this;
            r5 = r5 & 4
            if (r5 == 0) goto L5
            r4 = 0
        L5:
            r0.<init>(r1, r2, r4)
            return
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$getMSeeAllResult(com.apple.android.music.room.viewmodel.PidRoomViewModel r0) {
            androidx.lifecycle.MutableLiveData r0 = r0.getMSeeAllResult()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.room.viewmodel.PidRoomViewModel.TAG
            return r0
    }

    public static /* synthetic */ androidx.lifecycle.MutableLiveData c() {
            androidx.lifecycle.MutableLiveData r0 = mSeeAllResult_delegate$lambda$0()
            return r0
    }

    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity[]>> getMSeeAllResult() {
            r0 = this;
            ai.k r0 = r0.mSeeAllResult$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.MutableLiveData r0 = (androidx.lifecycle.MutableLiveData) r0
            return r0
    }

    private static final androidx.lifecycle.MutableLiveData mSeeAllResult_delegate$lambda$0() {
            androidx.lifecycle.MutableLiveData r0 = new androidx.lifecycle.MutableLiveData
            r0.<init>()
            return r0
    }

    public final android.os.Bundle getArgs() {
            r0 = this;
            android.os.Bundle r0 = r0.args
            return r0
    }

    @Override // com.apple.android.music.room.viewmodel.IdRoomViewModel, com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity[]>> getLiveResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData r0 = r0.getMSeeAllResult()
            return r0
    }

    public final long getPid() {
            r2 = this;
            long r0 = r2.pid
            return r0
    }

    @Override // com.apple.android.music.room.viewmodel.IdRoomViewModel, com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel
    public androidx.lifecycle.H<com.apple.android.music.common.T0<com.apple.android.music.mediaapi.models.MediaEntity[]>> load() {
            r5 = this;
            com.apple.android.music.room.viewmodel.PidRoomViewModel$b r0 = new com.apple.android.music.room.viewmodel.PidRoomViewModel$b
            r0.<init>(r5)
            u3.a r1 = androidx.lifecycle.c0.a(r5)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.room.viewmodel.PidRoomViewModel$c r2 = new com.apple.android.music.room.viewmodel.PidRoomViewModel$c
            r3 = 0
            r2.<init>(r5, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            androidx.lifecycle.MutableLiveData r5 = r5.getMSeeAllResult()
            return r5
    }
}
