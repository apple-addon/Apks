package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$initializeAnthem$2", f = "MediaApiPlaylistSessionImpl.kt", l = {1188}, m = "invokeSuspend")
public final class m extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f7492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I9.d f7495d;

    public m(I9.d r1, kotlin.coroutines.Continuation<? super I9.m> r2) {
            r0 = this;
            r0.f7495d = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            I9.m r0 = new I9.m
            I9.d r1 = r1.f7495d
            r0.<init>(r1, r3)
            r0.f7494c = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            I9.m r0 = (I9.m) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            r11 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r11.f7493b
            I9.d r2 = r11.f7495d
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            java.lang.String r0 = r11.f7492a
            java.lang.Object r11 = r11.f7494c
            Nj.G r11 = (Nj.G) r11
            p020ai.r.b(r12)
            goto L61
        L15:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L1d:
            p020ai.r.b(r12)
            java.lang.Object r12 = r11.f7494c
            Nj.G r12 = (Nj.G) r12
            java.lang.String r1 = r2.f7402g
            I9.y r1 = r2.f7403h
            java.lang.String r4 = "playlist_id_key"
            java.lang.String r6 = r1.e(r4)
            I9.y r1 = r2.f7403h
            java.lang.String r4 = "playlist_name_key"
            java.lang.String r1 = r1.e(r4)
            if (r1 != 0) goto L3a
            java.lang.String r1 = ""
        L3a:
            r7 = r1
            I9.y r1 = r2.f7403h
            java.lang.String r4 = "playlist_version_hash_key"
            java.lang.String r8 = r1.e(r4)
            G9.g r5 = r2.f7417x
            I9.y r1 = r2.f7403h
            K9.h r1 = r1.f7547a
            o8.b<K9.g> r1 = r1.f10723b
            java.util.List r9 = r1.b()
            r11.f7494c = r12
            r11.f7492a = r7
            r11.f7493b = r3
            r10 = r11
            java.lang.Object r11 = r5.e(r6, r7, r8, r9, r10)
            if (r11 != r0) goto L5d
            return r0
        L5d:
            r0 = r12
            r12 = r11
            r11 = r0
            r0 = r7
        L61:
            G9.a r12 = (G9.a) r12
            java.lang.String r1 = r2.f7402g
            G9.b r1 = r12.f5145a
            if (r1 == 0) goto L87
            ci.c r12 = r2.P(r0, r12)
            I9.y r0 = r2.f7403h     // Catch: java.lang.Exception -> L73
            r0.i(r12)     // Catch: java.lang.Exception -> L73
            goto L7f
        L73:
            r0 = move-exception
            r12 = r0
            ei.e r11 = r11.getCoroutineContext()
            Nj.C1727u0.i(r11)
            r12.toString()
        L7f:
            K9.a r11 = K9.a.INIT
            I9.d.K(r2, r11, r1)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L87:
            I9.d.H(r2, r12, r0)
            K9.b r11 = K9.b.INITIALIZE
            r12 = 14
            r0 = 0
            I9.d.X(r2, r11, r0, r0, r12)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
