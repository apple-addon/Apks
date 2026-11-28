package p279N5;

import ai.C8541r;
import android.content.Context;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.utils.C9566j;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: N5.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.work.impl.UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$2", m24904f = "UnfinishedWorkListener.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C3912z extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean f13294a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f13295b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3912z(Context context, Continuation<? super C3912z> continuation) {
        super(2, continuation);
        this.f13295b = context;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3912z c3912z = new C3912z(this.f13295b, continuation);
        c3912z.f13294a = ((Boolean) obj).booleanValue();
        return c3912z;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C3912z) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C9566j.m13954a(this.f13295b, RescheduleReceiver.class, this.f13294a);
        return Unit.f64582a;
    }
}
