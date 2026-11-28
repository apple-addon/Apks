package p807p0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p089E1.C0944D;
import p089E1.C0953M;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4052G;
import p356R.C4904a;
import p558b0.EnumC9600G0;
import p803oi.InterfaceC21237p;
import p808p1.C21456j0;
import p808p1.InterfaceC21462l0;
import p985z1.C25664W;
import p985z1.C25672c;

/* JADX INFO: renamed from: p0.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$copy$1", m24904f = "TextFieldSelectionManager.kt", m24905l = {886}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21343k0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f69314a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C21353p0 f69315b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f69316c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21343k0(C21353p0 c21353p0, boolean z10, Continuation<? super C21343k0> continuation) {
        super(2, continuation);
        this.f69315b = c21353p0;
        this.f69316c = z10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C21343k0(this.f69315b, this.f69316c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C21343k0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        C25672c c25672cM1667h;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f69314a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C21353p0 c21353p0 = this.f69315b;
            if (C25664W.m31988d(c21353p0.m28121n().f3075b) || (c21353p0.f69344f instanceof C0944D)) {
                c25672cM1667h = null;
            } else {
                c25672cM1667h = C0953M.m1667h(c21353p0.m28121n());
                if (this.f69316c) {
                    int iM31990f = C25664W.m31990f(c21353p0.m28121n().f3075b);
                    c21353p0.f69341c.invoke(C21353p0.m28111e(c21353p0.m28121n().f3074a, C4130u0.m6260d(iM31990f, iM31990f)));
                    c21353p0.m28124q(EnumC9600G0.None);
                }
            }
            if (c25672cM1667h == null) {
                return Unit.f64582a;
            }
            InterfaceC21462l0 interfaceC21462l0 = c21353p0.f69346h;
            if (interfaceC21462l0 != null) {
                C21456j0 c21456j0M7133a = C4904a.m7133a(c25672cM1667h);
                this.f69314a = 1;
                if (interfaceC21462l0.mo28187a(c21456j0M7133a) == enumC18475a) {
                    return enumC18475a;
                }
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
