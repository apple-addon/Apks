package p712ja;

import ai.C8541r;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: ja.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ClosedCaptionPreferencesManager$previousCcLanguageFlow$1", m24904f = "ClosedCaptionPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19454p extends AbstractC18781i implements InterfaceC21239r<String, Integer, Integer, Continuation<? super MediaPlayerTrackInfo>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ String f62479a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ int f62480b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ int f62481c;

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(String str, Integer num, Integer num2, Continuation<? super MediaPlayerTrackInfo> continuation) {
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        C19454p c19454p = new C19454p(4, continuation);
        c19454p.f62479a = str;
        c19454p.f62480b = iIntValue;
        c19454p.f62481c = iIntValue2;
        return c19454p.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        String str = this.f62479a;
        int i10 = this.f62480b;
        int i11 = this.f62481c;
        if (str.length() == 0 || str.equals("disabled")) {
            return null;
        }
        return new MediaPlayerTrackInfo(i10, -1, str, i11);
    }
}
