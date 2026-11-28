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
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: w0.U4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.SnackbarHostKt$animatedOpacity$2$1", m24904f = "SnackbarHost.kt", m24905l = {C13449BR.sourceData}, m24906m = "invokeSuspend")
public final class C24008U4 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f80423a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c<Float, C2134o> f80424b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f80425c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC2049E f80426d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC21222a<Unit> f80427e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24008U4(C2098c c2098c, boolean z10, InterfaceC2049E interfaceC2049E, InterfaceC21222a interfaceC21222a, Continuation continuation) {
        super(2, continuation);
        this.f80424b = c2098c;
        this.f80425c = z10;
        this.f80426d = interfaceC2049E;
        this.f80427e = interfaceC21222a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24008U4(this.f80424b, this.f80425c, this.f80426d, this.f80427e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24008U4) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C24008U4 c24008u4;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f80423a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            Float f10 = new Float(this.f80425c ? 1.0f : 0.0f);
            this.f80423a = 1;
            c24008u4 = this;
            if (C2098c.m3480c(this.f80424b, f10, this.f80426d, null, c24008u4, 12) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            c24008u4 = this;
        }
        c24008u4.f80427e.invoke();
        return Unit.f64582a;
    }
}
