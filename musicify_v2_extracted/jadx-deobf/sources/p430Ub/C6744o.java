package p430Ub;

import ai.C8541r;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2065M;
import p170I.C2098c;
import p170I.C2134o;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p985z1.C25672c;

/* JADX INFO: renamed from: Ub.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.effects.AnimatedTextEffectsKt$AnimatedTextShimmer$1$1", m24904f = "AnimatedTextEffects.kt", m24905l = {96, 99}, m24906m = "invokeSuspend")
public final class C6744o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f22892a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f22893b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25672c f22894c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2098c<Float, C2134o> f22895d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C2065M f22896e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6744o(boolean z10, C25672c c25672c, C2098c c2098c, C2065M c2065m, Continuation continuation) {
        super(2, continuation);
        this.f22893b = z10;
        this.f22894c = c25672c;
        this.f22895d = c2098c;
        this.f22896e = c2065m;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6744o(this.f22893b, this.f22894c, this.f22895d, this.f22896e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6744o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (p170I.C2098c.m3480c(r11.f22895d, r6, r11.f22896e, null, r11, 12) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0070, code lost:
    
        if (r11.f22895d.m3482e(r11, r11) == r0) goto L17;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f22892a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            boolean z10 = this.f22893b;
            C25672c c25672c = this.f22894c;
            if (z10) {
                Log.m20250d("ShimmerAnimation", "Starting text shimmer animation - text " + ((Object) c25672c));
                Float f10 = new Float(1.0f);
                this.f22892a = 1;
            } else {
                Log.m20250d("ShimmerAnimation", "Stopping text shimmer animation - text " + ((Object) c25672c));
                Float f11 = new Float(0.0f);
                this.f22892a = 2;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            Unit unit = Unit.f64582a;
        }
        return Unit.f64582a;
    }
}
