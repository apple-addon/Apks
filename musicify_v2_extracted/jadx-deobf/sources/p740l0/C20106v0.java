package p740l0;

import ai.C8531h;
import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p808p1.C21411R0;

/* JADX INFO: renamed from: l0.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1", m24904f = "LegacyAdaptingPlatformTextInputModifierNode.kt", m24905l = {C13449BR.explicit}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20106v0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f65005a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20108w0 f65006b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20050b f65007c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20106v0(C20108w0 c20108w0, C20050b c20050b, Continuation continuation) {
        super(2, continuation);
        this.f65006b = c20108w0;
        this.f65007c = c20050b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20106v0(this.f65006b, this.f65007c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20106v0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f65005a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f65005a = 1;
            if (C21411R0.m28155a(this.f65006b, this.f65007c, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        throw new C8531h();
    }
}
