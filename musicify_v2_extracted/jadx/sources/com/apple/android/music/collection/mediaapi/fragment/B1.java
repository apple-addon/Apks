package com.apple.android.music.collection.mediaapi.fragment;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$onClickNextButton$1", f = "PlaylistEditFragment.kt", l = {1086, 1094}, m = "invokeSuspend")
public final class B1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Boolean, Unit> f38675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Nj.J0 f38676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f38677d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$onClickNextButton$1$1", f = "PlaylistEditFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Boolean, Unit> f38678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PlaylistEditFragment f38679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f38680c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p308oi.l<? super Boolean, Unit> lVar, PlaylistEditFragment playlistEditFragment, long j10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f38678a = lVar;
            this.f38679b = playlistEditFragment;
            this.f38680c = j10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f38678a, this.f38679b, this.f38680c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            p020ai.r.b(obj);
            this.f38678a.invoke(Boolean.FALSE);
            PlaylistEditFragment playlistEditFragment = this.f38679b;
            playlistEditFragment.onBackPressed();
            playlistEditFragment.E1(this.f38680c);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B1(p308oi.l lVar, Nj.J0 j10, PlaylistEditFragment playlistEditFragment, Continuation continuation) {
        super(2, continuation);
        this.f38675b = lVar;
        this.f38676c = j10;
        this.f38677d = playlistEditFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new B1(this.f38675b, this.f38676c, this.f38677d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((B1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r13.L(r12) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006f, code lost:
    
        if (Nj.C1699g.f(r13, r6, r12) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
    
        return r1;
     */
    @Override // p150gi.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Exception {
        /*
            r12 = this;
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r12.f38674a
            oi.l<java.lang.Boolean, kotlin.Unit> r2 = r12.f38675b
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L21
            if (r0 == r4) goto L1a
            if (r0 != r3) goto L12
            p020ai.r.b(r13)
            goto L72
        L12:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L1a:
            p020ai.r.b(r13)     // Catch: java.lang.Exception -> L1e
            goto L3d
        L1e:
            r0 = move-exception
            r13 = r0
            goto L34
        L21:
            p020ai.r.b(r13)
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            r2.invoke(r13)
            Nj.J0 r13 = r12.f38676c     // Catch: java.lang.Exception -> L1e
            r12.f38674a = r4     // Catch: java.lang.Exception -> L1e
            java.lang.Object r13 = r13.L(r12)     // Catch: java.lang.Exception -> L1e
            if (r13 != r1) goto L3d
            goto L71
        L34:
            boolean r0 = r13 instanceof java.util.concurrent.CancellationException
            if (r0 != 0) goto L75
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            r2.invoke(r13)
        L3d:
            java.util.HashMap<java.lang.String, java.lang.String> r13 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r13 = r12.f38677d
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r13.A1()
            J9.a r0 = r0.getPlaylistEditSession()
            if (r0 == 0) goto L51
            long r4 = r0.playlistPersistentID()
        L4f:
            r9 = r4
            goto L54
        L51:
            r4 = 0
            goto L4f
        L54:
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r13 = r13.A1()
            r13.endSession()
            Xj.c r13 = Nj.Y.f13596a
            Oj.e r13 = Uj.q.f22955a
            com.apple.android.music.collection.mediaapi.fragment.B1$a r6 = new com.apple.android.music.collection.mediaapi.fragment.B1$a
            r11 = 0
            oi.l<java.lang.Boolean, kotlin.Unit> r7 = r12.f38675b
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r8 = r12.f38677d
            r6.<init>(r7, r8, r9, r11)
            r12.f38674a = r3
            java.lang.Object r12 = Nj.C1699g.f(r13, r6, r12)
            if (r12 != r1) goto L72
        L71:
            return r1
        L72:
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L75:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.fragment.B1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
