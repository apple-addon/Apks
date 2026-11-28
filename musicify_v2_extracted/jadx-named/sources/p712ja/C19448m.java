package p712ja;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p296O2.AbstractC4310e;
import p355Qj.C4855b0;
import p355Qj.C4859d0;
import p355Qj.InterfaceC4864g;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ClosedCaptionPreferencesManager$cachedPreviousCcLanguage$initial$1", m24904f = "ClosedCaptionPreferencesManager.kt", m24905l = {C13449BR.isExplanationVisible}, m24906m = "invokeSuspend")
public final class C19448m extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super MediaPlayerTrackInfo>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62471a;

    public C19448m() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19448m(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super MediaPlayerTrackInfo> continuation) {
        return ((C19448m) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62471a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        AbstractC4310e.a<String> aVar = C19446l.f62452a;
        this.f62471a = 1;
        Object objM16692v = C12947Q0.m16692v(new C4855b0(C12947Q0.m16685o(new C4859d0(new InterfaceC4864g[]{C19446l.m25805b().m25678c(C19446l.f62454c, ""), C19446l.m25805b().m25678c(C19446l.f62457f, 4), C19446l.m25805b().m25678c(C19446l.f62458g, 0)}, new C19454p(4, null))), new C19456q(2, null)), this);
        return objM16692v == enumC18475a ? enumC18475a : objM16692v;
    }
}
