package p031B9;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: B9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getDeveloperTokenAsync$1", m24904f = "MediaApiTokenProviderImpl.kt", m24905l = {C13449BR.elapsedTimeFormatted}, m24906m = "invokeSuspend")
public final class C0273d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a */
    public int f953a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0277h f954b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0273d(C0277h c0277h, Continuation<? super C0273d> continuation) {
        super(2, continuation);
        this.f954b = c0277h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0273d(this.f954b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
        return ((C0273d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f953a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        this.f953a = 1;
        Object objMo524b = this.f954b.mo524b(this);
        return objMo524b == enumC18475a ? enumC18475a : objMo524b;
    }
}
