package p958xh;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p293O.C4201c0;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: xh.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.AnchoredDraggableState$draggableState$1$drag$2", m24904f = "AnchoredDraggable.kt", m24905l = {C13449BR.menuAction}, m24906m = "invokeSuspend")
public final class C25176p extends AbstractC18781i implements InterfaceC21238q<InterfaceC25162b, InterfaceC25158Y<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f85945a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25175o.c f85946b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4201c0 f85947c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25176p(C25175o.c cVar, C4201c0 c4201c0, Continuation continuation) {
        super(3, continuation);
        this.f85946b = cVar;
        this.f85947c = c4201c0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC25162b interfaceC25162b, InterfaceC25158Y<Object> interfaceC25158Y, Continuation<? super Unit> continuation) {
        C4201c0 c4201c0 = this.f85947c;
        return new C25176p(this.f85946b, c4201c0, continuation).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f85945a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C25175o.c.a aVar = this.f85946b.f85940a;
            this.f85945a = 1;
            if (this.f85947c.invoke(aVar, this) == enumC18475a) {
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
