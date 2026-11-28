package p740l0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p756m0.C20448q;
import p803oi.InterfaceC21233l;
import p807p0.InterfaceC21358s;

/* JADX INFO: renamed from: l0.Q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$1", m24904f = "TextFieldCoreModifier.kt", m24905l = {C13449BR.isCloudIdUniversal, C13449BR.isCollaborative}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20029Q0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f64721a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20027P0 f64722b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20029Q0(C20027P0 c20027p0, Continuation<? super C20029Q0> continuation) {
        super(1, continuation);
        this.f64722b = c20027p0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C20029Q0(this.f64722b, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C20029Q0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
    
        if (r8.mo28132c(r1, r5, r7) == r0) goto L17;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f64721a;
        C20027P0 c20027p0 = this.f64722b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C20448q c20448q = c20027p0.f64701W;
            this.f64721a = 1;
            if (c20448q.m26983y() != enumC18475a) {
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
        }
        C20448q c20448q2 = c20027p0.f64701W;
        c20448q2.f66408u.setValue(Boolean.TRUE);
        return Unit.f64582a;
        InterfaceC21358s interfaceC21358s = c20027p0.f64707c0;
        if (interfaceC21358s != null) {
            CharSequence charSequence = c20027p0.f64701W.f66388a.m26627d().f63340c;
            long j10 = c20027p0.f64701W.f66388a.m26627d().f63341d;
            this.f64721a = 2;
        }
        C20448q c20448q3 = c20027p0.f64701W;
        c20448q3.f66408u.setValue(Boolean.TRUE);
        return Unit.f64582a;
    }
}
