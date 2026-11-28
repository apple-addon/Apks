package p453w7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.composables.playlist.PlaylistEditMainSheetViewKt$PlaylistEditListItemHeader$7$1", f = "PlaylistEditMainSheetView.kt", l = {}, m = "invokeSuspend")
public final class D extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f80356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f80357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC6998s0 f80358c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection2.composables.playlist.PlaylistEditMainSheetViewKt$PlaylistEditListItemHeader$7$1$1", f = "PlaylistEditMainSheetView.kt", l = {452}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p506z0.InterfaceC6998s0 f80359a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f80360b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel f80361c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC6998s0 f80362d;

        public a(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, p506z0.InterfaceC6998s0 r2, kotlin.coroutines.Continuation<? super w7.D.a> r3) {
                r0 = this;
                r0.f80361c = r1
                r0.f80362d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                w7.D$a r2 = new w7.D$a
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r0 = r1.f80361c
                z0.s0 r1 = r1.f80362d
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                w7.D$a r0 = (w7.D.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f80360b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                z0.s0 r4 = r4.f80359a
                p020ai.r.b(r5)
                goto L2c
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                z0.s0 r5 = r4.f80362d
                r4.f80359a = r5
                r4.f80360b = r2
                com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1 = r4.f80361c
                java.lang.Object r4 = r1.getPlaylistDuration(r4)
                if (r4 != r0) goto L29
                return r0
            L29:
                r3 = r5
                r5 = r4
                r4 = r3
            L2c:
                java.lang.Number r5 = (java.lang.Number) r5
                long r0 = r5.longValue()
                r4.r(r0)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    public D(com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1, p506z0.InterfaceC6998s0 r2, kotlin.coroutines.Continuation<? super p453w7.D> r3) {
            r0 = this;
            r0.f80357b = r1
            r0.f80358c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            w7.D r0 = new w7.D
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r1 = r2.f80357b
            z0.s0 r2 = r2.f80358c
            r0.<init>(r1, r2, r4)
            r0.f80356a = r3
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            w7.D r0 = (p453w7.D) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r5)
            java.lang.Object r5 = r4.f80356a
            Nj.G r5 = (Nj.G) r5
            Xj.c r0 = Nj.Y.f13596a
            w7.D$a r1 = new w7.D$a
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r2 = r4.f80357b
            z0.s0 r4 = r4.f80358c
            r3 = 0
            r1.<init>(r2, r4, r3)
            r4 = 2
            Nj.C1699g.c(r5, r0, r3, r1, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
