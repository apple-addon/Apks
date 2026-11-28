package p402T4;

import ai.C8541r;
import androidx.paging.C9302W;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21238q;
import p890u3.C23408a;

/* JADX INFO: renamed from: T4.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.CachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1", m24904f = "CachedPagingData.kt", m24905l = {105}, m24906m = "invokeSuspend")
public final class C6321h extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super C6288G<Object>>, C9302W<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21254a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC4866h f21255b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f21256c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C23408a f21257d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6321h(Continuation continuation, C23408a c23408a) {
        super(3, continuation);
        this.f21257d = c23408a;
    }

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4866h<? super C6288G<Object>> interfaceC4866h, C9302W<Object> c9302w, Continuation<? super Unit> continuation) {
        C6321h c6321h = new C6321h(continuation, this.f21257d);
        c6321h.f21255b = interfaceC4866h;
        c6321h.f21256c = c9302w;
        return c6321h.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21254a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4866h interfaceC4866h = this.f21255b;
            C6288G c6288g = new C6288G(this.f21257d, (C9302W) this.f21256c);
            this.f21254a = 1;
            if (interfaceC4866h.emit(c6288g, this) == enumC18475a) {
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
