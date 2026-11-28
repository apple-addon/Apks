package p807p0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p419U0.C6543c;
import p803oi.InterfaceC21237p;
import p985z1.C25664W;

/* JADX INFO: renamed from: p0.h0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$contextMenuAreaModifier$1", m24904f = "TextFieldSelectionManager.kt", m24905l = {C13449BR.isGreyedOut, C13449BR.isHidden}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21337h0 extends AbstractC18781i implements InterfaceC21237p<C6543c, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f69297a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ long f69298b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C21353p0 f69299c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21337h0(C21353p0 c21353p0, Continuation<? super C21337h0> continuation) {
        super(2, continuation);
        this.f69299c = c21353p0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C21337h0 c21337h0 = new C21337h0(this.f69299c, continuation);
        c21337h0.f69298b = ((C6543c) obj).f22019a;
        return c21337h0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(C6543c c6543c, Continuation<? super Unit> continuation) {
        long j10 = c6543c.f22019a;
        C21337h0 c21337h0 = new C21337h0(this.f69299c, continuation);
        c21337h0.f69298b = j10;
        return c21337h0.invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004c, code lost:
    
        if (r8.mo28130a(r1, r4, r7) == r0) goto L19;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69297a;
        C21353p0 c21353p0 = this.f69299c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f69298b = this.f69298b;
            this.f69297a = 1;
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
        return Unit.f64582a;
        Pair pairM28108a = C21353p0.m28108a(c21353p0);
        if (pairM28108a != null) {
            String str = (String) pairM28108a.component1();
            long j10 = ((C25664W) pairM28108a.component2()).f88247a;
            InterfaceC21358s interfaceC21358s = c21353p0.f69348j;
            if (interfaceC21358s != null) {
                this.f69297a = 2;
            }
        }
        return Unit.f64582a;
    }
}
