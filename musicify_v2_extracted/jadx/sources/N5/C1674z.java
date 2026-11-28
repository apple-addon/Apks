package N5;

import android.content.Context;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: N5.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$2", f = "UnfinishedWorkListener.kt", l = {}, m = "invokeSuspend")
public final class C1674z extends p150gi.i implements p308oi.p<Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f13129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f13130b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1674z(Context context, Continuation<? super C1674z> continuation) {
        super(2, continuation);
        this.f13130b = context;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1674z c1674z = new C1674z(this.f13130b, continuation);
        c1674z.f13129a = ((Boolean) obj).booleanValue();
        return c1674z;
    }

    @Override // p308oi.p
    public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C1674z) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        androidx.work.impl.utils.j.a(this.f13130b, RescheduleReceiver.class, this.f13129a);
        return Unit.f62964a;
    }
}
