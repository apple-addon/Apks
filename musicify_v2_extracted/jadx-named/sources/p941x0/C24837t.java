package p941x0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p293O.C4201c0;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: x0.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.internal.AnchoredDraggableState$draggableState$1$drag$2", m24904f = "AnchoredDraggable.kt", m24905l = {C13449BR.loading}, m24906m = "invokeSuspend")
public final class C24837t extends AbstractC18781i implements InterfaceC21238q<InterfaceC24815i, InterfaceC24794V<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f84550a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24839u f84551b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4201c0 f84552c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24837t(C24839u c24839u, C4201c0 c4201c0, Continuation continuation) {
        super(3, continuation);
        this.f84551b = c24839u;
        this.f84552c = c4201c0;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC24815i interfaceC24815i, InterfaceC24794V<Object> interfaceC24794V, Continuation<? super Unit> continuation) {
        C4201c0 c4201c0 = this.f84552c;
        return new C24837t(this.f84551b, c4201c0, continuation).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f84550a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C24839u.a aVar = this.f84551b.f84553a;
            this.f84550a = 1;
            if (this.f84552c.invoke(aVar, this) == enumC18475a) {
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
