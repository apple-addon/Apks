package androidx.paging;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.paging.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.PagedList$Companion$create$resolvedInitialPage$1", m24904f = "PagedList.kt", m24905l = {C13449BR.highlighted}, m24906m = "invokeSuspend")
public final class C9300U extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super AbstractC9309b0.b.C26106b<Object, Object>>, Object> {

    /* JADX INFO: renamed from: a */
    public int f33124a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9309b0<Object, Object> f33125b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC9309b0.a.c<Object> f33126c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9300U(AbstractC9309b0<Object, Object> abstractC9309b0, AbstractC9309b0.a.c<Object> cVar, Continuation<? super C9300U> continuation) {
        super(2, continuation);
        this.f33125b = abstractC9309b0;
        this.f33126c = cVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9300U(this.f33125b, this.f33126c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super AbstractC9309b0.b.C26106b<Object, Object>> continuation) {
        return ((C9300U) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f33124a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f33124a = 1;
            obj = this.f33125b.mo1458d(this.f33126c, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        AbstractC9309b0.b bVar = (AbstractC9309b0.b) obj;
        if (bVar instanceof AbstractC9309b0.b.C26106b) {
            return (AbstractC9309b0.b.C26106b) bVar;
        }
        if (!(bVar instanceof AbstractC9309b0.b.a)) {
            throw new C8537n();
        }
        ((AbstractC9309b0.b.a) bVar).getClass();
        throw null;
    }
}
