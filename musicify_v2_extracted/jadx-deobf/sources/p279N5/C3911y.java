package p279N5;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p258M5.AbstractC3639r;
import p292Nj.C4075S;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: N5.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.work.impl.UnfinishedWorkListenerKt$maybeLaunchUnfinishedWorkListener$1", m24904f = "UnfinishedWorkListener.kt", m24905l = {59}, m24906m = "invokeSuspend")
public final class C3911y extends AbstractC18781i implements InterfaceC21239r<InterfaceC4866h<? super Boolean>, Throwable, Long, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a */
    public int f13292a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ long f13293b;

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(InterfaceC4866h<? super Boolean> interfaceC4866h, Throwable th2, Long l, Continuation<? super Boolean> continuation) {
        long jLongValue = l.longValue();
        C3911y c3911y = new C3911y(4, continuation);
        c3911y.f13293b = jLongValue;
        return c3911y.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f13292a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            long j10 = this.f13293b;
            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
            int i11 = C3846A.f13137b;
            abstractC3639rM5643a.getClass();
            long jMin = Math.min(j10 * ((long) 30000), C3846A.f13136a);
            this.f13292a = 1;
            if (C4075S.m6178b(jMin, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Boolean.TRUE;
    }
}
