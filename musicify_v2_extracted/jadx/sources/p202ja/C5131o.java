package p202ja;

import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.ClosedCaptionPreferencesManager$ccLanguageFlow$2", f = "ClosedCaptionPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5131o extends i implements p<MediaPlayerTrackInfo, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60893a;

    public C5131o() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5131o c5131o = new C5131o(2, continuation);
        c5131o.f60893a = obj;
        return c5131o;
    }

    @Override // p308oi.p
    public final Object invoke(MediaPlayerTrackInfo mediaPlayerTrackInfo, Continuation<? super Unit> continuation) {
        return ((C5131o) create(mediaPlayerTrackInfo, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        C5125l.f60875h.set(new C5125l.a((MediaPlayerTrackInfo) this.f60893a));
        return Unit.f62964a;
    }
}
