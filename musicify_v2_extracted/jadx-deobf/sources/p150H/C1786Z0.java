package p150H;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2098c;
import p170I.C2119j;
import p170I.EnumC2116i;
import p170I.InterfaceC2125l;
import p292Nj.InterfaceC4052G;
import p295O1.C4298l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: H.Z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1", m24904f = "AnimationModifier.kt", m24905l = {C13449BR.isPiP}, m24906m = "invokeSuspend", m24907v = 1)
public final class C1786Z0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f5774a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1784Y0.a f5775b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f5776c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1784Y0 f5777d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1786Z0(C1784Y0.a aVar, long j10, C1784Y0 c1784y0, Continuation<? super C1786Z0> continuation) {
        super(2, continuation);
        this.f5775b = aVar;
        this.f5776c = j10;
        this.f5777d = c1784y0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1786Z0(this.f5775b, this.f5776c, this.f5777d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C1786Z0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f5774a;
        C1784Y0.a aVar = this.f5775b;
        C1784Y0 c1784y0 = this.f5777d;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4298l c4298l = new C4298l(this.f5776c);
            InterfaceC2125l<C4298l> interfaceC2125l = c1784y0.f5759L;
            this.f5774a = 1;
            obj = C2098c.m3480c(aVar.f5765a, c4298l, interfaceC2125l, null, this, 12);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        if (((C2119j) obj).f6843b == EnumC2116i.Finished) {
            c1784y0.getClass();
        }
        return Unit.f64582a;
    }
}
