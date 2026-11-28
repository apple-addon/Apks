package lb;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.Bag;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: lb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.api.StoreApi$getBagDeferred$1", m24904f = "StoreApi.kt", m24905l = {C13449BR.likeEnabled}, m24906m = "invokeSuspend")
public final class C20308c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Bag>, Object> {

    /* JADX INFO: renamed from: a */
    public int f65957a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20307b f65958b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20307b.a f65959c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20308c(C20307b c20307b, C20307b.a aVar, Continuation<? super C20308c> continuation) {
        super(2, continuation);
        this.f65958b = c20307b;
        this.f65959c = aVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20308c(this.f65958b, this.f65959c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Bag> continuation) {
        return ((C20308c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Exception {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f65957a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        this.f65957a = 1;
        Object objM26789b = C20307b.m26789b(this.f65958b, this.f65959c, this, 2);
        return objM26789b == enumC18475a ? enumC18475a : objM26789b;
    }
}
