package p972y9;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: y9.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.retrofit.LoggingInterceptor$handleMachineProvisioning$anisetteSignature$1", m24904f = "MediaApiOkHttp.kt", m24905l = {C13449BR.hideDescription}, m24906m = "invokeSuspend")
public final class C25340f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C25338d.a>, Object> {

    /* JADX INFO: renamed from: a */
    public int f87004a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25338d f87005b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25340f(C25338d c25338d, Continuation<? super C25340f> continuation) {
        super(2, continuation);
        this.f87005b = c25338d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C25340f(this.f87005b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C25338d.a> continuation) {
        return ((C25340f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f87004a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        this.f87004a = 1;
        Object objM31384b = this.f87005b.m31384b(this);
        return objM31384b == enumC18475a ? enumC18475a : objM31384b;
    }
}
