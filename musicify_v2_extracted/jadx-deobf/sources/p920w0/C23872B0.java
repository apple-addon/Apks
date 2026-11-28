package p920w0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4075S;
import p292Nj.InterfaceC4052G;
import p398T0.C6219A;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: w0.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.DateInputKt$DateInputTextField$4$1", m24904f = "DateInput.kt", m24905l = {C13449BR.isItemSelected}, m24906m = "invokeSuspend")
public final class C23872B0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f79738a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6219A f79739b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23872B0(C6219A c6219a, Continuation<? super C23872B0> continuation) {
        super(2, continuation);
        this.f79739b = c6219a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23872B0(this.f79739b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C23872B0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f79738a;
        C6219A c6219a = this.f79739b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            if (c6219a != null) {
                this.f79738a = 1;
                if (C4075S.m6178b(300L, this) == enumC18475a) {
                    return enumC18475a;
                }
            }
            return Unit.f64582a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        C6219A.m8502a(c6219a);
        return Unit.f64582a;
    }
}
