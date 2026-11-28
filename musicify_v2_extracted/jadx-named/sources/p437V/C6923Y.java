package p437V;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p212K.EnumC2970O0;
import p292Nj.InterfaceC4052G;
import p293O.C4170N0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: V.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.grid.LazyGridState$requestScrollToItem$1", m24904f = "LazyGridState.kt", m24905l = {C13449BR.translation}, m24906m = "invokeSuspend", m24907v = 1)
public final class C6923Y extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f23373a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6924Z f23374b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6923Y(C6924Z c6924z, Continuation<? super C6923Y> continuation) {
        super(2, continuation);
        this.f23374b = c6924z;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6923Y(this.f23374b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6923Y) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f23373a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f23373a = 1;
            Object objMo4863a = this.f23374b.mo4863a(EnumC2970O0.Default, new C4170N0(2, null), this);
            if (objMo4863a != enumC18475a) {
                objMo4863a = Unit.f64582a;
            }
            if (objMo4863a == enumC18475a) {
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
