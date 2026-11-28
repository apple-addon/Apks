package p792o7;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.C4881o0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: o7.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection.mediaapi.controller.PlaylistHeaderEditTextHelper$typingFinishedOrPaused$1$1", m24904f = "PlaylistHeaderEditTextHelper.kt", m24905l = {40}, m24906m = "invokeSuspend")
public final class C21070M extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f68573a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21071N f68574b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21070M(C21071N c21071n, Continuation<? super C21070M> continuation) {
        super(2, continuation);
        this.f68574b = c21071n;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21070M(this.f68574b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21070M) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Object objEmit;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f68573a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C21071N c21071n = this.f68574b;
            String str = c21071n.f68579e;
            if (str == null) {
                str = "";
            }
            this.f68573a = 1;
            C4881o0 c4881o0 = c21071n.f68577c;
            if (c4881o0 == null || (objEmit = c4881o0.emit(str, this)) != enumC18475a) {
                objEmit = Unit.f64582a;
            }
            if (objEmit == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
