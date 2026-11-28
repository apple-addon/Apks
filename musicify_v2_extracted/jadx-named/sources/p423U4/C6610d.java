package p423U4;

import ai.C8541r;
import androidx.paging.C9302W;
import androidx.paging.C9307a0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: U4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.paging.compose.LazyPagingItems$collectPagingData$2", m24904f = "LazyPagingItems.kt", m24905l = {C13449BR.hometown}, m24906m = "invokeSuspend")
public final class C6610d extends AbstractC18781i implements InterfaceC21237p<C9302W<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f22344a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f22345b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6611e<Object> f22346c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6610d(C6611e<Object> c6611e, Continuation<? super C6610d> continuation) {
        super(2, continuation);
        this.f22346c = c6611e;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C6610d c6610d = new C6610d(this.f22346c, continuation);
        c6610d.f22345b = obj;
        return c6610d;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C9302W<Object> c9302w, Continuation<? super Unit> continuation) {
        return ((C6610d) create(c9302w, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f22344a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C9302W c9302w = (C9302W) this.f22345b;
            C6611e.a aVar = this.f22346c.f22349c;
            this.f22344a = 1;
            aVar.getClass();
            Object objM8642a = aVar.f33160g.m8642a(0, new C9307a0(aVar, c9302w, null), this);
            if (objM8642a != enumC18475a) {
                objM8642a = Unit.f64582a;
            }
            if (objM8642a == enumC18475a) {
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
