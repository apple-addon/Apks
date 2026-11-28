package androidx.lifecycle;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2150t0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.lifecycle.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.lifecycle.CoroutineLiveDataKt$addDisposableSource$2", m24904f = "CoroutineLiveData.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9168g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C9174j>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ CoroutineLiveData f32022a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9138H<Object> f32023b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9168g(CoroutineLiveData coroutineLiveData, AbstractC9138H abstractC9138H, Continuation continuation) {
        super(2, continuation);
        this.f32022a = coroutineLiveData;
        this.f32023b = abstractC9138H;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9168g(this.f32022a, this.f32023b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C9174j> continuation) {
        return ((C9168g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        CoroutineLiveData coroutineLiveData = this.f32022a;
        CoroutineLiveDataKt$sam$androidx_lifecycle_Observer$0 coroutineLiveDataKt$sam$androidx_lifecycle_Observer$0 = new CoroutineLiveDataKt$sam$androidx_lifecycle_Observer$0(new C2150t0(coroutineLiveData, 2));
        AbstractC9138H<Object> abstractC9138H = this.f32023b;
        coroutineLiveData.addSource(abstractC9138H, coroutineLiveDataKt$sam$androidx_lifecycle_Observer$0);
        return new C9174j(abstractC9138H, coroutineLiveData);
    }
}
