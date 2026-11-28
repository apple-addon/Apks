package p920w0;

import ai.C8541r;
import androidx.compose.p555ui.input.pointer.PointerInputEventHandler;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p212K.C3033n1;
import p293O.C4235n1;
import p293O.EnumC4150D0;
import p293O.InterfaceC4152E0;
import p419U0.C6543c;
import p683i1.InterfaceC19043E;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: w0.K4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23939K4 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23953M4 f80115a;

    /* JADX INFO: renamed from: w0.K4$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.SliderKt$sliderTapModifier$1$1", m24904f = "Slider.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21238q<InterfaceC4152E0, C6543c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ long f80116a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C23953M4 f80117b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C23953M4 c23953m4, Continuation<? super a> continuation) {
            super(3, continuation);
            this.f80117b = c23953m4;
        }

        @Override // p803oi.InterfaceC21238q
        public final Object invoke(InterfaceC4152E0 interfaceC4152E0, C6543c c6543c, Continuation<? super Unit> continuation) {
            long j10 = c6543c.f22019a;
            a aVar = new a(this.f80117b, continuation);
            aVar.f80116a = j10;
            return aVar.invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            float fMo31950p;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            long j10 = this.f80116a;
            C23953M4 c23953m4 = this.f80117b;
            if (c23953m4.f80173m == EnumC4150D0.Vertical) {
                fMo31950p = Float.intBitsToFloat((int) (j10 & 4294967295L));
            } else {
                fMo31950p = c23953m4.f80170j ? c23953m4.f80168h.mo31950p() - Float.intBitsToFloat((int) (j10 >> 32)) : Float.intBitsToFloat((int) (j10 >> 32));
            }
            c23953m4.f80177q.mo31896o(fMo31950p - c23953m4.f80176p.mo31756a());
            return Unit.f64582a;
        }
    }

    public C23939K4(C23953M4 c23953m4) {
        this.f80115a = c23953m4;
    }

    @Override // androidx.compose.p555ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC19043E interfaceC19043E, Continuation<? super Unit> continuation) {
        C23953M4 c23953m4 = this.f80115a;
        Object objM6399e = C4235n1.m6399e(interfaceC19043E, null, new a(c23953m4, null), new C3033n1(c23953m4, 9), continuation, 3);
        return objM6399e == EnumC18475a.COROUTINE_SUSPENDED ? objM6399e : Unit.f64582a;
    }
}
