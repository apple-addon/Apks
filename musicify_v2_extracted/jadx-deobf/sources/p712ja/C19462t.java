package p712ja;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.C4855b0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ConcertsPreferencesManager$cachedIsConcertTooltipDismissed$2$initial$1", m24904f = "ConcertsPreferencesManager.kt", m24905l = {C13449BR.isCloudIdUniversal}, m24906m = "invokeSuspend")
public final class C19462t extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62523a;

    public C19462t() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19462t(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Boolean> continuation) {
        return ((C19462t) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62523a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        C19458r.f62485a.getClass();
        C4855b0 c4855b0 = new C4855b0(C19458r.m25810f().m25678c(C19458r.f62498n, Boolean.FALSE), new C19474z(2, null));
        this.f62523a = 1;
        Object objM16692v = C12947Q0.m16692v(c4855b0, this);
        return objM16692v == enumC18475a ? enumC18475a : objM16692v;
    }
}
