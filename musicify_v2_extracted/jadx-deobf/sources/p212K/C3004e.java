package p212K;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p335Q.C4706h;
import p335Q.InterfaceC4709k;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.AbstractClickableNode$emitHoverExit$1$1$1", m24904f = "Clickable.kt", m24905l = {1795}, m24906m = "invokeSuspend", m24907v = 1)
public final class C3004e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f9766a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4709k f9767b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4706h f9768c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3004e(InterfaceC4709k interfaceC4709k, C4706h c4706h, Continuation<? super C3004e> continuation) {
        super(2, continuation);
        this.f9767b = interfaceC4709k;
        this.f9768c = c4706h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3004e(this.f9767b, this.f9768c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C3004e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f9766a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f9766a = 1;
            if (this.f9767b.mo6986b(this.f9768c, this) == enumC18475a) {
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
