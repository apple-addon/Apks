package p402T4;

import ai.C8541r;
import androidx.paging.C9294N;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: T4.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PageFetcherSnapshotState$consumePrependGenerationIdAsFlow$1", m24904f = "PageFetcherSnapshotState.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C6301U extends AbstractC18781i implements InterfaceC21237p<InterfaceC4866h<? super Integer>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C9294N<Object, Object> f21173a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6301U(C9294N<Object, Object> c9294n, Continuation<? super C6301U> continuation) {
        super(2, continuation);
        this.f21173a = c9294n;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6301U(this.f21173a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4866h<? super Integer> interfaceC4866h, Continuation<? super Unit> continuation) {
        return ((C6301U) create(interfaceC4866h, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C9294N<Object, Object> c9294n = this.f21173a;
        c9294n.f33084i.mo6950e(new Integer(c9294n.f33082g));
        return Unit.f64582a;
    }
}
