package p822q0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2075R0;
import p170I.C2098c;
import p170I.C2134o;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: q0.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material.SnackbarHostKt$animatedOpacity$2$1", m24904f = "SnackbarHost.kt", m24905l = {C13449BR.progressContentItem}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21752L0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f70676a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c<Float, C2134o> f70677b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f70678c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2075R0 f70679d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21222a<Unit> f70680e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21752L0(C2098c c2098c, boolean z10, C2075R0 c2075r0, InterfaceC21222a interfaceC21222a, Continuation continuation) {
        super(2, continuation);
        this.f70677b = c2098c;
        this.f70678c = z10;
        this.f70679d = c2075r0;
        this.f70680e = interfaceC21222a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21752L0(this.f70677b, this.f70678c, this.f70679d, this.f70680e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21752L0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C21752L0 c21752l0;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f70676a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Float f10 = new Float(this.f70678c ? 1.0f : 0.0f);
            this.f70676a = 1;
            c21752l0 = this;
            if (C2098c.m3480c(this.f70677b, f10, this.f70679d, null, c21752l0, 12) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            c21752l0 = this;
        }
        c21752l0.f70680e.invoke();
        return Unit.f64582a;
    }
}
