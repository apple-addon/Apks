package p381sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.remoteclient.transport.ProtoTransport$sendWithReply-8Mi8wO0$$inlined$suspendCoroutineWithTimeout-KLykuaI$1", f = "ProtoTransport.kt", l = {51}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf f75558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p381sa.l f75559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.UUID f75560d;

    public n(kotlin.coroutines.Continuation r1, com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r2, p381sa.l r3, java.util.UUID r4) {
            r0 = this;
            r0.f75558b = r2
            r0.f75559c = r3
            r0.f75560d = r4
            r2 = 2
            r0.<init>(r2, r1)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
            r2 = this;
            sa.n r3 = new sa.n
            sa.l r0 = r2.f75559c
            java.util.UUID r1 = r2.f75560d
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r2 = r2.f75558b
            r3.<init>(r4, r2, r0, r1)
            return r3
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            sa.n r0 = (p381sa.n) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f75557a
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            p020ai.r.b(r7)
            return r7
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L15:
            p020ai.r.b(r7)
            r6.f75557a = r2
            Nj.l r7 = new Nj.l
            kotlin.coroutines.Continuation r1 = com.apple.android.music.library3.W.c(r6)
            r7.<init>(r2, r1)
            r7.s()
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r2 = r6.f75558b
            r2.writeDelimitedTo(r1)
            sa.l r2 = r6.f75559c
            monitor-enter(r2)
            sa.l r3 = r6.f75559c     // Catch: java.lang.Throwable -> L6b
            java.util.Map<java.util.UUID, oi.l<com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf, kotlin.Unit>> r3 = r3.f75540f     // Catch: java.lang.Throwable -> L6b
            java.lang.String r4 = "access$getWaitingReply$p(...)"
            kotlin.jvm.internal.l.f(r3, r4)     // Catch: java.lang.Throwable -> L6b
            Ei.G r4 = new Ei.G     // Catch: java.lang.Throwable -> L6b
            r5 = 4
            r4.<init>(r7, r5)     // Catch: java.lang.Throwable -> L6b
            java.util.UUID r5 = r6.f75560d     // Catch: java.lang.Throwable -> L6b
            r3.put(r5, r4)     // Catch: java.lang.Throwable -> L6b
            kotlin.Unit r3 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L6b
            monitor-exit(r2)
            sa.l r6 = r6.f75559c
            wc.b r6 = r6.f75538d
            if (r6 == 0) goto L64
            byte[] r1 = r1.toByteArray()
            java.lang.String r2 = "toByteArray(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r6.a(r1)
            java.lang.Object r6 = r7.r()
            if (r6 != r0) goto L63
            return r0
        L63:
            return r6
        L64:
            java.lang.String r6 = "groupActivities"
            kotlin.jvm.internal.l.m(r6)
            r6 = 0
            throw r6
        L6b:
            r6 = move-exception
            monitor-exit(r2)
            throw r6
    }
}
