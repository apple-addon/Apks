package p807p0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;
import p985z1.C25664W;

/* JADX INFO: renamed from: p0.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$2", m24904f = "TextFieldSelectionManager.kt", m24905l = {C13449BR.isPageHeader, C13449BR.isPlayerVisible}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21339i0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f69304a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21353p0 f69305b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21339i0(C21353p0 c21353p0, Continuation<? super C21339i0> continuation) {
        super(1, continuation);
        this.f69305b = c21353p0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C21339i0(this.f69305b, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C21339i0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        if (r8.mo28132c(r1, r5, r7) == r0) goto L19;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69304a;
        C21353p0 c21353p0 = this.f69305b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f69304a = 1;
            if (c21353p0.m28126s(this) != enumC18475a) {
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
        c21353p0.f69338C = true;
        return Unit.f64582a;
        Pair pairM28108a = C21353p0.m28108a(c21353p0);
        if (pairM28108a != null) {
            String str = (String) pairM28108a.component1();
            long j10 = ((C25664W) pairM28108a.component2()).f88247a;
            InterfaceC21358s interfaceC21358s = c21353p0.f69348j;
            if (interfaceC21358s != null) {
                this.f69304a = 2;
            }
        }
        c21353p0.f69338C = true;
        return Unit.f64582a;
    }
}
