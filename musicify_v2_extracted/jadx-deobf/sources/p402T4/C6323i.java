package p402T4;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: T4.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.CachedPagingDataKt$cachedIn$2", m24904f = "CachedPagingData.kt", m24905l = {104}, m24906m = "invokeSuspend")
public final class C6323i extends AbstractC18781i implements InterfaceC21238q<C6288G<Object>, C6288G<Object>, Continuation<? super C6288G<Object>>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21263a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ C6288G f21264b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ C6288G f21265c;

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(C6288G<Object> c6288g, C6288G<Object> c6288g2, Continuation<? super C6288G<Object>> continuation) {
        C6323i c6323i = new C6323i(3, continuation);
        c6323i.f21264b = c6288g;
        c6323i.f21265c = c6288g2;
        return c6323i.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21263a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C6288G c6288g = this.f21264b;
            C8541r.m11034b(obj);
            return c6288g;
        }
        C8541r.m11034b(obj);
        C6288G c6288g2 = this.f21264b;
        C6288G c6288g3 = this.f21265c;
        this.f21264b = c6288g3;
        this.f21263a = 1;
        c6288g2.f21113b.f33210d.mo6132a(null);
        return Unit.f64582a == enumC18475a ? enumC18475a : c6288g3;
    }
}
