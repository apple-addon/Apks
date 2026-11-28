package p712ja;

import ai.C8541r;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.SearchPreferencesManager$getRecentSearchesMediaEntityBlocking$1", m24904f = "SearchPreferencesManager.kt", m24905l = {C13449BR.isFirst}, m24906m = "invokeSuspend")
public final class C19396P0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super List<? extends MediaEntity>>, Object> {

    /* JADX INFO: renamed from: a */
    public int f62121a;

    public C19396P0() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C19396P0(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super List<? extends MediaEntity>> continuation) {
        return ((C19396P0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f62121a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        C19390M0 c19390m0 = C19390M0.f62101a;
        this.f62121a = 1;
        Serializable serializableM25703a = C19390M0.m25703a(c19390m0, this);
        return serializableM25703a == enumC18475a ? enumC18475a : serializableM25703a;
    }
}
