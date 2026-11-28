package p064Ck;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.C4835I;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ck.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "sh.calvin.reorderable.ReorderableLazyCollectionState$moveItems$2$1", m24904f = "ReorderableLazyCollection.kt", m24905l = {654}, m24906m = "invokeSuspend")
public final class C0667O extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f2257a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0663K<Object> f2258b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0667O(C0663K<Object> c0663k, Continuation<? super C0667O> continuation) {
        super(2, continuation);
        this.f2258b = c0663k;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C0667O(this.f2258b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C0667O) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f2257a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4835I c4835iM16668F = C12947Q0.m16668F(this.f2258b.f2236u, 2);
            this.f2257a = 1;
            if (C12947Q0.m16680j(c4835iM16668F, this) == enumC18475a) {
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
