package p906v1;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p195J3.C2497f;
import p419U0.C6543c;
import p803oi.InterfaceC21237p;
import p921w1.C24275p;
import p921w1.C24277r;

/* JADX INFO: renamed from: v1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1", m24904f = "ComposeScrollCaptureCallback.android.kt", m24905l = {90}, m24906m = "invokeSuspend", m24907v = 1)
public final class C23626d extends AbstractC18781i implements InterfaceC21237p<Float, Continuation<? super Float>, Object> {

    /* JADX INFO: renamed from: a */
    public int f78926a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ float f78927b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ScrollCaptureCallbackC23623a f78928c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23626d(ScrollCaptureCallbackC23623a scrollCaptureCallbackC23623a, Continuation<? super C23626d> continuation) {
        super(2, continuation);
        this.f78928c = scrollCaptureCallbackC23623a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C23626d c23626d = new C23626d(this.f78928c, continuation);
        c23626d.f78927b = ((Number) obj).floatValue();
        return c23626d;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Float f10, Continuation<? super Float> continuation) {
        return ((C23626d) create(Float.valueOf(f10.floatValue()), continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f78926a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            float f10 = this.f78927b;
            ScrollCaptureCallbackC23623a scrollCaptureCallbackC23623a = this.f78928c;
            InterfaceC21237p interfaceC21237p = (InterfaceC21237p) C24277r.m30491a(scrollCaptureCallbackC23623a.f78904a.f82016d, C24275p.f81982e);
            if (interfaceC21237p == null) {
                throw C2497f.m3983a("Required value was null.");
            }
            C6543c c6543c = new C6543c((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L));
            this.f78926a = 1;
            obj = interfaceC21237p.invoke(c6543c, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return new Float(Float.intBitsToFloat((int) (((C6543c) obj).f22019a & 4294967295L)));
    }
}
