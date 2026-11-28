package p408Ta;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4125s;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Ta.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.shaders.MetalShaderAnimationManager$waitForAnimationToLaunch$2$result$1", m24904f = "MetalShaderAnimationManager.kt", m24905l = {C13449BR.seekable}, m24906m = "invokeSuspend")
public final class C6374C extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f21444a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4125s f21445b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6374C(C4125s c4125s, Continuation continuation) {
        super(2, continuation);
        this.f21445b = c4125s;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6374C(this.f21445b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6374C) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f21444a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f21444a = 1;
            if (this.f21445b.m6278O(this) == enumC18475a) {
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
