package p202ja;

import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.r;

/* JADX INFO: renamed from: ja.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.ClosedCaptionPreferencesManager$previousCcLanguageFlow$1", f = "ClosedCaptionPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5133p extends i implements r<String, Integer, Integer, Continuation<? super MediaPlayerTrackInfo>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ String f60895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ int f60896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ int f60897c;

    @Override // p308oi.r
    public final Object invoke(String str, Integer num, Integer num2, Continuation<? super MediaPlayerTrackInfo> continuation) {
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        C5133p c5133p = new C5133p(4, continuation);
        c5133p.f60895a = str;
        c5133p.f60896b = iIntValue;
        c5133p.f60897c = iIntValue2;
        return c5133p.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        String str = this.f60895a;
        int i10 = this.f60896b;
        int i11 = this.f60897c;
        if (str.length() == 0 || str.equals("disabled")) {
            return null;
        }
        return new MediaPlayerTrackInfo(i10, -1, str, i11);
    }
}
