package p920w0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2098c;
import p170I.C2134o;
import p170I.InterfaceC2049E;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: w0.V4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.SnackbarHostKt$animatedScale$1$1", m24904f = "SnackbarHost.kt", m24905l = {C13449BR.statusMessage}, m24906m = "invokeSuspend")
public final class C24015V4 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f80487a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c<Float, C2134o> f80488b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f80489c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC2049E f80490d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24015V4(C2098c c2098c, boolean z10, InterfaceC2049E interfaceC2049E, Continuation continuation) {
        super(2, continuation);
        this.f80488b = c2098c;
        this.f80489c = z10;
        this.f80490d = interfaceC2049E;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24015V4(this.f80488b, this.f80489c, this.f80490d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24015V4) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f80487a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Float f10 = new Float(this.f80489c ? 1.0f : 0.8f);
            this.f80487a = 1;
            if (C2098c.m3480c(this.f80488b, f10, this.f80490d, null, this, 12) == enumC18475a) {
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
