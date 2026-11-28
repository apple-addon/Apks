package p712ja;

import ai.C8541r;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ClosedCaptionPreferencesManager$previousCcLanguageFlow$2", m24904f = "ClosedCaptionPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19456q extends AbstractC18781i implements InterfaceC21237p<MediaPlayerTrackInfo, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62483a;

    public C19456q() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19456q c19456q = new C19456q(2, continuation);
        c19456q.f62483a = obj;
        return c19456q;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(MediaPlayerTrackInfo mediaPlayerTrackInfo, Continuation<? super Unit> continuation) {
        return ((C19456q) create(mediaPlayerTrackInfo, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C19446l.f62461j.set(new C19446l.a((MediaPlayerTrackInfo) this.f62483a));
        return Unit.f64582a;
    }
}
