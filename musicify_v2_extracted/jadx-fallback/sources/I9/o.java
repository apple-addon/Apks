package I9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$queryAnthemChannel$1$1", f = "MediaApiPlaylistSessionImpl.kt", l = {1745, 186}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Pj.v f7502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Pj.j f7503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Pj.c f7505d;

    public o(Pj.c r1, kotlin.coroutines.Continuation r2) {
            r0 = this;
            r0.f7505d = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
            r0 = this;
            I9.o r1 = new I9.o
            Pj.c r0 = r0.f7505d
            r1.<init>(r0, r2)
            return r1
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            I9.o r0 = (I9.o) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f7504c
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L27
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            Pj.j r1 = r6.f7503b
            Pj.v r4 = r6.f7502a
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L15
        L13:
            r7 = r1
            goto L31
        L15:
            r6 = move-exception
            goto L65
        L17:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1f:
            Pj.j r1 = r6.f7503b
            Pj.v r4 = r6.f7502a
            p020ai.r.b(r7)     // Catch: java.lang.Throwable -> L15
            goto L41
        L27:
            p020ai.r.b(r7)
            Pj.c r4 = r6.f7505d
            Pj.c$a r7 = new Pj.c$a     // Catch: java.lang.Throwable -> L15
            r7.<init>(r4)     // Catch: java.lang.Throwable -> L15
        L31:
            r6.f7502a = r4     // Catch: java.lang.Throwable -> L15
            r6.f7503b = r7     // Catch: java.lang.Throwable -> L15
            r6.f7504c = r3     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = r7.a(r6)     // Catch: java.lang.Throwable -> L15
            if (r1 != r0) goto L3e
            goto L5b
        L3e:
            r5 = r1
            r1 = r7
            r7 = r5
        L41:
            java.lang.Boolean r7 = (java.lang.Boolean) r7     // Catch: java.lang.Throwable -> L15
            boolean r7 = r7.booleanValue()     // Catch: java.lang.Throwable -> L15
            if (r7 == 0) goto L5c
            java.lang.Object r7 = r1.next()     // Catch: java.lang.Throwable -> L15
            Nj.r0 r7 = (Nj.InterfaceC1721r0) r7     // Catch: java.lang.Throwable -> L15
            r6.f7502a = r4     // Catch: java.lang.Throwable -> L15
            r6.f7503b = r1     // Catch: java.lang.Throwable -> L15
            r6.f7504c = r2     // Catch: java.lang.Throwable -> L15
            java.lang.Object r7 = r7.L(r6)     // Catch: java.lang.Throwable -> L15
            if (r7 != r0) goto L13
        L5b:
            return r0
        L5c:
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L15
            r6 = 0
            r4.a(r6)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L65:
            throw r6     // Catch: java.lang.Throwable -> L66
        L66:
            r7 = move-exception
            Ij.b.c(r4, r6)
            throw r7
    }
}
