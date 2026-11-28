package p064Ck;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ck.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "sh.calvin.reorderable.ReorderableLazyCollectionState$onDrag$isScrollingStarted$2", m24904f = "ReorderableLazyCollection.kt", m24905l = {C13449BR.videoAssetUrl}, m24906m = "invokeSuspend")
public final class C0669Q extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f2263a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0663K<Object> f2264b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0669Q(C0663K<Object> c0663k, Continuation<? super C0669Q> continuation) {
        super(1, continuation);
        this.f2264b = c0663k;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C0669Q(this.f2264b, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C0669Q) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f2263a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C0719u0.a aVar = C0719u0.a.BACKWARD;
            this.f2263a = 1;
            if (C0663K.m1253a(this.f2264b, aVar, this) == enumC18475a) {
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
