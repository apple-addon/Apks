package p740l0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p067D1.C0748c;
import p212K.C3039p1;
import p292Nj.InterfaceC4052G;
import p419U0.C6544d;
import p497Y.C7870d;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: l0.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1", m24904f = "TextFieldCoreModifier.kt", m24905l = {504, 510}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20032S0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f64724a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20027P0 f64725b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f64726c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f64727d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C6544d f64728e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20032S0(C20027P0 c20027p0, float f10, boolean z10, C6544d c6544d, Continuation<? super C20032S0> continuation) {
        super(2, continuation);
        this.f64725b = c20027p0;
        this.f64726c = f10;
        this.f64727d = z10;
        this.f64728e = c6544d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20032S0(this.f64725b, this.f64726c, this.f64727d, this.f64728e, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20032S0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        if (r8.mo10315a(r7.f64728e, r7) == r0) goto L27;
     */
    @Override // gi.AbstractC18773a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f64724a;
        C20027P0 c20027p0 = this.f64725b;
        if (i10 != 0) {
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
        C8541r.m11034b(obj);
        C3039p1 c3039p1 = c20027p0.f64704Z;
        float f10 = C20021M0.f64688a;
        float fCeil = this.f64726c;
        if (!Float.isNaN(fCeil) && !Float.isInfinite(fCeil)) {
            fCeil = (float) (fCeil > 0.0f ? Math.ceil(fCeil) : Math.floor(fCeil));
        }
        this.f64724a = 1;
        if (C0748c.m1382w(c3039p1, fCeil, this) != enumC18475a) {
        }
        return enumC18475a;
        if (this.f64727d) {
            C7870d c7870d = c20027p0.f64699U.f64945g;
            this.f64724a = 2;
        }
        return Unit.f64582a;
    }
}
