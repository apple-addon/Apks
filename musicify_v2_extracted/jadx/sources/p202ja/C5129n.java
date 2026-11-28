package p202ja;

import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.r;

/* JADX INFO: renamed from: ja.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.ClosedCaptionPreferencesManager$ccLanguageFlow$1", f = "ClosedCaptionPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5129n extends i implements r<String, Integer, Integer, Continuation<? super MediaPlayerTrackInfo>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ String f60889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ int f60890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f60891c;

    @Override // p308oi.r
    public final Object invoke(String str, Integer num, Integer num2, Continuation<? super MediaPlayerTrackInfo> continuation) {
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        C5129n c5129n = new C5129n(4, continuation);
        c5129n.f60889a = str;
        c5129n.f60890b = iIntValue;
        c5129n.f60891c = iIntValue2;
        return c5129n.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        String str = this.f60889a;
        int i10 = this.f60890b;
        int i11 = this.f60891c;
        if (str.length() == 0 || str.equals("disabled")) {
            return null;
        }
        return new MediaPlayerTrackInfo(i10, -1, str, i11);
    }
}
