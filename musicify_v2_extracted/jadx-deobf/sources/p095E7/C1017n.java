package p095E7;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p073D7.C0802h;
import p073D7.InterfaceC0810p;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: E7.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.helper.CollectionTrackListHelper$buildTrackListFlow$2$1", m24904f = "CollectionTrackListHelper.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C1017n extends AbstractC18781i implements InterfaceC21237p<C0802h, Continuation<? super InterfaceC0810p>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f3241a;

    public C1017n() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1017n c1017n = new C1017n(2, continuation);
        c1017n.f3241a = obj;
        return c1017n;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C0802h c0802h, Continuation<? super InterfaceC0810p> continuation) {
        return ((C1017n) create(c0802h, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        return new InterfaceC0810p.b((C0802h) this.f3241a);
    }
}
