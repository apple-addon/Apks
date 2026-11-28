package sa;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.MediaRemoteMessageProtobuf;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4123r;
import p803oi.InterfaceC21237p;
import pa.C21546a;

/* JADX INFO: renamed from: sa.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.remoteclient.transport.ProtoSession$onConnected$1$1", m24904f = "ProtoSession.kt", m24905l = {C13449BR.isGreyedOut, C13449BR.isHidden}, m24906m = "invokeSuspend")
public final class C23140h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f77253a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23138f f77254b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21546a f77255c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23140h(C23138f c23138f, C21546a c21546a, Continuation<? super C23140h> continuation) {
        super(2, continuation);
        this.f77254b = c23138f;
        this.f77255c = c21546a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23140h(this.f77254b, this.f77255c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C23140h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r4.m29459d(r6) == r0) goto L17;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f77253a;
        C23138f c23138f = this.f77254b;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            c23138f.f77247k = null;
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        C21546a c21546a = this.f77255c;
        UUID uuid = c21546a.f69886e;
        String str = c21546a.f69887f;
        this.f77253a = 1;
        obj = C23138f.m29456a(c23138f, uuid, str, c21546a.f69888g, this);
        if (obj != enumC18475a) {
        }
        return enumC18475a;
        if (((Boolean) obj).booleanValue()) {
            c23138f.getClass();
            c23138f.f77244h = 3;
            this.f77253a = 2;
        } else {
            for (Pair pair : c23138f.f77245i) {
                ((MediaRemoteMessageProtobuf) pair.getFirst()).getType().name();
                ((InterfaceC4123r) pair.getSecond()).mo6252t(new RuntimeException("Unable to ReConnect. Cancel any pending commands."));
            }
        }
        c23138f.f77247k = null;
        return Unit.f64582a;
    }
}
