package p345Q9;

import ai.C8541r;
import com.apple.android.music.metrics.C13332c;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Q9.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.onboarding.composables.WhatsNewAndGdprDialogKt$WhatsNewAndGdprDialog$1$1", m24904f = "WhatsNewAndGdprDialog.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C4766j extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f15960a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4758b f15961b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4766j(boolean z10, C4758b c4758b, Continuation continuation) {
        super(2, continuation);
        this.f15960a = z10;
        this.f15961b = c4758b;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4766j(this.f15960a, this.f15961b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4766j) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        if (!this.f15960a) {
            C13332c.m16938i(this.f15961b, null);
        }
        return Unit.f64582a;
    }
}
