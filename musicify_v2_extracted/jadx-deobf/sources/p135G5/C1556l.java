package p135G5;

import ai.C8541r;
import android.app.Activity;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p156H5.InterfaceC1899a;
import p334Pj.C4692r;
import p334Pj.InterfaceC4694t;
import p544a5.ExecutorC8417i;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: G5.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$2", m24904f = "WindowInfoTrackerImpl.kt", m24905l = {62}, m24906m = "invokeSuspend")
public final class C1556l extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super C1558n>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f5085a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f5086b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1557m f5087c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Activity f5088d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1556l(C1557m c1557m, Activity activity, Continuation<? super C1556l> continuation) {
        super(2, continuation);
        this.f5087c = c1557m;
        this.f5088d = activity;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C1556l c1556l = new C1556l(this.f5087c, this.f5088d, continuation);
        c1556l.f5086b = obj;
        return c1556l;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4694t<? super C1558n> interfaceC4694t, Continuation<? super Unit> continuation) {
        return ((C1556l) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f5085a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4694t interfaceC4694t = (InterfaceC4694t) this.f5086b;
            C1554j c1554j = new C1554j(interfaceC4694t);
            C1557m c1557m = this.f5087c;
            ((InterfaceC1899a) c1557m.f5089a).mo3204a(this.f5088d, new ExecutorC8417i(), c1554j);
            C1555k c1555k = new C1555k(c1557m, 0, c1554j);
            this.f5085a = 1;
            if (C4692r.m6982a(interfaceC4694t, c1555k, this) == enumC18475a) {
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
