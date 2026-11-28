package p242la;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.profiles2.ArtistContentKt$ArtistContent$1$2$1", f = "ArtistContent.kt", l = {}, m = "invokeSuspend")
public final class B extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.controller.b f63473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.models.MediaEntity f63474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.profiles2.ArtistViewModel f63475c;

    public B(com.apple.android.music.collection.mediaapi.controller.b r1, com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.profiles2.ArtistViewModel r3, kotlin.coroutines.Continuation<? super p242la.B> r4) {
            r0 = this;
            r0.f63473a = r1
            r0.f63474b = r2
            r0.f63475c = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            la.B r3 = new la.B
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r2.f63474b
            com.apple.android.music.profiles2.ArtistViewModel r1 = r2.f63475c
            com.apple.android.music.collection.mediaapi.controller.b r2 = r2.f63473a
            r3.<init>(r2, r0, r1, r4)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            la.B r0 = (p242la.B) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            r4 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            p020ai.r.b(r5)
            com.apple.android.music.collection.mediaapi.controller.b r5 = r4.f63473a
            r5.getClass()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r4.f63474b
            java.lang.String r1 = "item"
            kotlin.jvm.internal.l.g(r0, r1)
            int r1 = p242la.C5319a.f63843k
            com.apple.android.music.collection.mediaapi.controller.b$a r1 = r5.s(r0)
            r2 = 0
            if (r1 == 0) goto L1d
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r1.f38576a
            goto L1e
        L1d:
            r1 = r2
        L1e:
            if (r1 == 0) goto L25
            java.lang.String r1 = r1.getBgColor()
            goto L26
        L25:
            r1 = r2
        L26:
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
            if (r0 == 0) goto L30
            java.lang.String r2 = r0.getKeyColor()
        L30:
            com.apple.android.music.utils.F r0 = com.apple.android.music.utils.F.f51085a
            r0.getClass()
            if (r2 != 0) goto L38
            goto L4b
        L38:
            r0 = 0
            java.lang.String r3 = "#"
            boolean r0 = Gj.w.E(r2, r3, r0)
            if (r0 == 0) goto L42
            goto L46
        L42:
            java.lang.String r2 = r3.concat(r2)
        L46:
            int r0 = android.graphics.Color.parseColor(r2)     // Catch: java.lang.IllegalArgumentException -> L4b
            goto L4c
        L4b:
            r0 = -1
        L4c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            android.content.Context r5 = r5.f38570a
            la.a r5 = p242la.C5319a.C0757a.a(r5, r1, r0)
            com.apple.android.music.profiles2.ArtistViewModel r4 = r4.f63475c
            r4.updateColorScheme(r5)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
