package p095E7;

import ai.C8541r;
import androidx.paging.C9284F;
import androidx.paging.C9302W;
import com.apple.android.music.library3.C12947Q0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p073D7.C0802h;
import p355Qj.InterfaceC4866h;
import p402T4.C6308a0;
import p402T4.C6310b0;
import p803oi.InterfaceC21238q;
import p902ui.C23539j;

/* JADX INFO: renamed from: E7.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.collection2.helper.CollectionTrackListHelper$buildTrackListFlow$$inlined$flatMapLatest$1", m24904f = "CollectionTrackListHelper.kt", m24905l = {189}, m24906m = "invokeSuspend")
public final class C1013j extends AbstractC18781i implements InterfaceC21238q<InterfaceC4866h<? super C9302W<C0802h>>, List<? extends C0802h>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f3230a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ InterfaceC4866h f3231b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f3232c;

    @Override // p803oi.InterfaceC21238q
    public final Object invoke(InterfaceC4866h<? super C9302W<C0802h>> interfaceC4866h, List<? extends C0802h> list, Continuation<? super Unit> continuation) {
        C1013j c1013j = new C1013j(3, continuation);
        c1013j.f3231b = interfaceC4866h;
        c1013j.f3232c = list;
        return c1013j.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f3230a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4866h interfaceC4866h = this.f3231b;
            List list = (List) this.f3232c;
            C9284F c9284f = new C9284F(new C6308a0(new C1016m(list, 0), null), new C6310b0(false, C23539j.m29860h(list.size(), 1, 100), 0, 0, 58));
            this.f3230a = 1;
            if (C12947Q0.m16687q(interfaceC4866h, c9284f.f32987e, this) == enumC18475a) {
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
