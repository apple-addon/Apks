package p558b0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p089E1.C0952L;
import p089E1.InterfaceC0942B;
import p292Nj.InterfaceC4052G;
import p419U0.C6544d;
import p497Y.InterfaceC7867a;
import p803oi.InterfaceC21237p;
import p985z1.C25659Q;
import p985z1.C25664W;

/* JADX INFO: renamed from: b0.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$focusModifier$1$1$1$1", m24904f = "CoreTextField.kt", m24905l = {C13449BR.queueItem}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9732x0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f35286a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC7867a f35287b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0952L f35288c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9641U0 f35289d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9625O1 f35290e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC0942B f35291f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9732x0(InterfaceC7867a interfaceC7867a, C0952L c0952l, C9641U0 c9641u0, C9625O1 c9625o1, InterfaceC0942B interfaceC0942B, Continuation<? super C9732x0> continuation) {
        super(2, continuation);
        this.f35287b = interfaceC7867a;
        this.f35288c = c0952l;
        this.f35289d = c9641u0;
        this.f35290e = c9625o1;
        this.f35291f = interfaceC0942B;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9732x0(this.f35287b, this.f35288c, this.f35289d, this.f35290e, this.f35291f, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9732x0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C6544d c6544d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f35286a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C9694k1 c9694k1 = this.f35289d.f34917a;
            C25659Q c25659q = this.f35290e.f34860a;
            this.f35286a = 1;
            int iMo1645b = this.f35291f.mo1645b(C25664W.m31990f(this.f35288c.f3075b));
            if (iMo1645b < c25659q.f88231a.f88221a.f88265b.length()) {
                c6544d = c25659q.m31971b(iMo1645b);
            } else if (iMo1645b != 0) {
                c6544d = c25659q.m31971b(iMo1645b - 1);
            } else {
                c6544d = new C6544d(0.0f, 0.0f, 1.0f, (int) (C9724u1.m14039a(c9694k1.f35097b, c9694k1.f35102g, c9694k1.f35103h, C9724u1.f35229a, 1) & 4294967295L));
            }
            Object objMo10315a = this.f35287b.mo10315a(c6544d, this);
            if (objMo10315a != enumC18475a) {
                objMo10315a = Unit.f64582a;
            }
            if (objMo10315a == enumC18475a) {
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
