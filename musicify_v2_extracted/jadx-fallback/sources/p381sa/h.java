package p381sa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.remoteclient.transport.ProtoSession$onConnected$1$1", f = "ProtoSession.kt", l = {228, 230}, m = "invokeSuspend")
public final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p381sa.f f75521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p320pa.a f75522c;

    public h(p381sa.f r1, p320pa.a r2, kotlin.coroutines.Continuation<? super p381sa.h> r3) {
            r0 = this;
            r0.f75521b = r1
            r0.f75522c = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            sa.h r2 = new sa.h
            sa.f r0 = r1.f75521b
            pa.a r1 = r1.f75522c
            r2.<init>(r0, r1, r3)
            return r2
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            sa.h r0 = (p381sa.h) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f75520a
            r2 = 2
            r3 = 1
            sa.f r4 = r6.f75521b
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            p020ai.r.b(r7)
            goto L79
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L1a:
            p020ai.r.b(r7)
            goto L32
        L1e:
            p020ai.r.b(r7)
            pa.a r7 = r6.f75522c
            java.util.UUID r1 = r7.f68199e
            java.lang.String r5 = r7.f68200f
            r6.f75520a = r3
            java.lang.String r7 = r7.f68201g
            java.lang.Object r7 = p381sa.f.a(r4, r1, r5, r7, r6)
            if (r7 != r0) goto L32
            goto L48
        L32:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L49
            r4.getClass()
            r7 = 3
            r4.f75512h = r7
            r6.f75520a = r2
            java.lang.Object r6 = r4.d(r6)
            if (r6 != r0) goto L79
        L48:
            return r0
        L49:
            java.util.ArrayList r6 = r4.f75513i
            java.util.Iterator r6 = r6.iterator()
        L4f:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L79
            java.lang.Object r7 = r6.next()
            kotlin.Pair r7 = (kotlin.Pair) r7
            java.lang.Object r0 = r7.getFirst()
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf r0 = (com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf) r0
            com.apple.android.music.remoteclient.generated.MediaRemoteMessageType r0 = r0.getType()
            r0.name()
            java.lang.Object r7 = r7.getSecond()
            Nj.r r7 = (Nj.r) r7
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Unable to ReConnect. Cancel any pending commands."
            r0.<init>(r1)
            r7.t(r0)
            goto L4f
        L79:
            r6 = 0
            r4.f75515k = r6
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }
}
