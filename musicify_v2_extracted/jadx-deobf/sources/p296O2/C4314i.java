package p296O2;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O2.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", m24904f = "Preferences.kt", m24905l = {C13449BR.releaseDate}, m24906m = "invokeSuspend")
public final class C4314i extends AbstractC18781i implements InterfaceC21237p<AbstractC4310e, Continuation<? super AbstractC4310e>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14608a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14609b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC18781i f14610c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4314i(InterfaceC21237p<? super C4306a, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super C4314i> continuation) {
        super(2, continuation);
        this.f14610c = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4314i c4314i = new C4314i(this.f14610c, continuation);
        c4314i.f14609b = obj;
        return c4314i;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(AbstractC4310e abstractC4310e, Continuation<? super AbstractC4310e> continuation) {
        return ((C4314i) create(abstractC4310e, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14608a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C4306a c4306a = (C4306a) this.f14609b;
            C8541r.m11034b(obj);
            return c4306a;
        }
        C8541r.m11034b(obj);
        C4306a c4306aM6539d = ((AbstractC4310e) this.f14609b).m6539d();
        this.f14609b = c4306aM6539d;
        this.f14608a = 1;
        return this.f14610c.invoke(c4306aM6539d, this) == enumC18475a ? enumC18475a : c4306aM6539d;
    }
}
