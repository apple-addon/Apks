package p064Ck;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2098c;
import p170I.C2137p;
import p292Nj.InterfaceC4052G;
import p419U0.C6543c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ck.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "sh.calvin.reorderable.ReorderableLazyCollectionState$onDragStop$1", m24904f = "ReorderableLazyCollection.kt", m24905l = {C13449BR.shuffleActionAllowed}, m24906m = "invokeSuspend")
public final class C0672U extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f2275a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0663K<Object> f2276b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0672U(C0663K<Object> c0663k, Continuation<? super C0672U> continuation) {
        super(2, continuation);
        this.f2276b = c0663k;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0672U(this.f2276b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C0672U) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f2275a;
        C0663K<Object> c0663k = this.f2276b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C2098c<C6543c, C2137p> c2098c = c0663k.f2235t;
            C6543c c6543c = new C6543c(0L);
            this.f2275a = 1;
            if (c2098c.m3482e(c6543c, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        c0663k.f2234s.setValue(null);
        return Unit.f64582a;
    }
}
