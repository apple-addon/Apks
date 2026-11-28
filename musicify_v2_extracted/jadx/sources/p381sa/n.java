package p381sa;

import Nj.C1709l;
import Nj.G;
import com.apple.android.music.library3.W;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import java.io.ByteArrayOutputStream;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;
import p458wc.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.remoteclient.transport.ProtoTransport$sendWithReply-8Mi8wO0$$inlined$suspendCoroutineWithTimeout-KLykuaI$1", f = "ProtoTransport.kt", l = {51}, m = "invokeSuspend")
public final class n extends i implements p<G, Continuation<? super MediaRemoteMessageProtobuf>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaRemoteMessageProtobuf f75558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f75559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UUID f75560d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Continuation continuation, MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf, l lVar, UUID uuid) {
        super(2, continuation);
        this.f75558b = mediaRemoteMessageProtobuf;
        this.f75559c = lVar;
        this.f75560d = uuid;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n(continuation, this.f75558b, this.f75559c, this.f75560d);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaRemoteMessageProtobuf> continuation) {
        return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f75557a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        this.f75557a = 1;
        C1709l c1709l = new C1709l(1, W.c(this));
        c1709l.s();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f75558b.writeDelimitedTo(byteArrayOutputStream);
        synchronized (this.f75559c) {
            Map<UUID, l<MediaRemoteMessageProtobuf, Unit>> map = this.f75559c.f75540f;
            kotlin.jvm.internal.l.f(map, "access$getWaitingReply$p(...)");
            map.put(this.f75560d, new Ei.G(c1709l, 4));
            Unit unit = Unit.f62964a;
        }
        b bVar = this.f75559c.f75538d;
        if (bVar == null) {
            kotlin.jvm.internal.l.m("groupActivities");
            throw null;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.l.f(byteArray, "toByteArray(...)");
        bVar.a(byteArray);
        Object objR = c1709l.r();
        return objR == aVar ? aVar : objR;
    }
}
