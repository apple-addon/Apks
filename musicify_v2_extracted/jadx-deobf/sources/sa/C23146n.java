package sa;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.ByteArrayOutputStream;
import java.util.Map;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1111G;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p932wc.InterfaceC24677b;

/* JADX INFO: renamed from: sa.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.transport.ProtoTransport$sendWithReply-8Mi8wO0$$inlined$suspendCoroutineWithTimeout-KLykuaI$1", m24904f = "ProtoTransport.kt", m24905l = {51}, m24906m = "invokeSuspend")
public final class C23146n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaRemoteMessageProtobuf>, Object> {

    /* JADX INFO: renamed from: a */
    public int f77290a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaRemoteMessageProtobuf f77291b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23144l f77292c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ UUID f77293d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23146n(Continuation continuation, MediaRemoteMessageProtobuf mediaRemoteMessageProtobuf, C23144l c23144l, UUID uuid) {
        super(2, continuation);
        this.f77291b = mediaRemoteMessageProtobuf;
        this.f77292c = c23144l;
        this.f77293d = uuid;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23146n(continuation, this.f77291b, this.f77292c, this.f77293d);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaRemoteMessageProtobuf> continuation) {
        return ((C23146n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f77290a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        this.f77290a = 1;
        C4111l c4111l = new C4111l(1, C12957W.m16698c(this));
        c4111l.m6245s();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.f77291b.writeDelimitedTo(byteArrayOutputStream);
        synchronized (this.f77292c) {
            Map<UUID, InterfaceC21233l<MediaRemoteMessageProtobuf, Unit>> map = this.f77292c.f77273f;
            C19981l.m26524f(map, "access$getWaitingReply$p(...)");
            map.put(this.f77293d, new C1111G(c4111l, 4));
            Unit unit = Unit.f64582a;
        }
        InterfaceC24677b interfaceC24677b = this.f77292c.f77271d;
        if (interfaceC24677b == null) {
            C19981l.m26531m("groupActivities");
            throw null;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C19981l.m26524f(byteArray, "toByteArray(...)");
        interfaceC24677b.mo30685a(byteArray);
        Object objM6244r = c4111l.m6244r();
        return objM6244r == enumC18475a ? enumC18475a : objM6244r;
    }
}
