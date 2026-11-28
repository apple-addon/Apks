package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.DownloadPreferencesManager$setDownloadedAssetMetadataMigrationCompletedBlocking$1", m24904f = "DownloadPreferencesManager.kt", m24905l = {192}, m24906m = "invokeSuspend")
public final class C19379H extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62044a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f62045b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19379H(boolean z10, Continuation<? super C19379H> continuation) {
        super(2, continuation);
        this.f62045b = z10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19379H(this.f62045b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C19379H) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62044a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C19383J.f62054a.getClass();
            C19374E0 c19374e0M25691g = C19383J.m25691g();
            AbstractC4310e.a<Boolean> aVar = C19383J.f62058e;
            Boolean boolValueOf = Boolean.valueOf(this.f62045b);
            this.f62044a = 1;
            if (c19374e0M25691g.m25682g(aVar, boolValueOf, this) == enumC18475a) {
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
