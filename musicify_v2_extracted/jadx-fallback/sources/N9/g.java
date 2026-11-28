package N9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.navigation.deeplink.handlers.LyricsShareDeepLinkHandler$queueSongPaused$2", f = "LyricsShareDeepLinkHandler.kt", l = {179, 183}, m = "invokeSuspend")
public final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super java.lang.String>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J4.C1483x f13342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f13343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f13344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.fragment.app.ActivityC2871t f13345e;

    public g(J4.C1483x r1, com.apple.android.music.model.CollectionItemView r2, int r3, androidx.fragment.app.ActivityC2871t r4, kotlin.coroutines.Continuation<? super N9.g> r5) {
            r0 = this;
            r0.f13342b = r1
            r0.f13343c = r2
            r0.f13344d = r3
            r0.f13345e = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r7, kotlin.coroutines.Continuation<?> r8) {
            r6 = this;
            N9.g r0 = new N9.g
            int r3 = r6.f13344d
            androidx.fragment.app.t r4 = r6.f13345e
            J4.x r1 = r6.f13342b
            com.apple.android.music.model.CollectionItemView r2 = r6.f13343c
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super java.lang.String> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            N9.g r0 = (N9.g) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            r8 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r8.f13341a
            J4.x r2 = r8.f13342b
            r3 = 0
            r4 = 2
            r5 = 1
            com.apple.android.music.model.CollectionItemView r6 = r8.f13343c
            if (r1 == 0) goto L21
            if (r1 == r5) goto L1d
            if (r1 != r4) goto L15
            p020ai.r.b(r9)
            goto L56
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1d:
            p020ai.r.b(r9)
            goto L38
        L21:
            p020ai.r.b(r9)
            N9.f r9 = new N9.f
            int r1 = r8.f13344d
            androidx.fragment.app.t r7 = r8.f13345e
            r9.<init>(r6, r1, r7)
            r8.f13341a = r5
            java.lang.String r1 = "com.apple.android.music.playback.event.QUEUE_ITEMS_ADDED"
            java.lang.Object r9 = com.apple.android.music.common.views.G.f(r1, r9, r8)
            if (r9 != r0) goto L38
            goto L55
        L38:
            z3.w r9 = r2.c()
            if (r9 == 0) goto L41
            java.lang.String r9 = r9.f86989a
            goto L42
        L41:
            r9 = r3
        L42:
            java.lang.String r1 = r6.getId()
            boolean r1 = kotlin.jvm.internal.l.c(r1, r9)
            if (r1 == 0) goto L4d
            goto L58
        L4d:
            r8.f13341a = r4
            java.lang.Object r9 = com.apple.android.music.common.views.G.a(r2, r8)
            if (r9 != r0) goto L56
        L55:
            return r0
        L56:
            java.lang.String r9 = (java.lang.String) r9
        L58:
            java.lang.String r8 = r6.getId()
            boolean r8 = kotlin.jvm.internal.l.c(r8, r9)
            if (r8 != 0) goto L65
            N9.h r8 = N9.h.f13346a
            return r3
        L65:
            return r9
    }
}
