package p822q0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p293O.C4201c0;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: q0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.AnchoredDraggableState$draggableState$1$drag$2", m24904f = "AnchoredDraggable.kt", m24905l = {C13449BR.maskCornerRadiusTop}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21801h extends AbstractC18781i implements InterfaceC21238q<InterfaceC21783b, InterfaceC21747J<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f70876a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21804i f70877b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4201c0 f70878c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21801h(C21804i c21804i, C4201c0 c4201c0, Continuation continuation) {
        super(3, continuation);
        this.f70877b = c21804i;
        this.f70878c = c4201c0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC21783b interfaceC21783b, InterfaceC21747J<Object> interfaceC21747J, Continuation<? super Unit> continuation) {
        C4201c0 c4201c0 = this.f70878c;
        return new C21801h(this.f70877b, c4201c0, continuation).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f70876a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C21804i.a aVar = this.f70877b.f70893a;
            this.f70876a = 1;
            if (this.f70878c.invoke(aVar, this) == enumC18475a) {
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
