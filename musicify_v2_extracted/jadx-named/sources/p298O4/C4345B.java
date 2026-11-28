package p298O4;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.os.Build;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import com.apple.android.music.common.views.EmojiKeyboard;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.mediaapi.cache.MediaApiCache_Impl;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p170I.C2098c;
import p262M9.C3671p;
import p457W.C7349r0;
import p520Z2.C8133l;
import p803oi.InterfaceC21222a;
import p815p9.C21545l;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: O4.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4345B implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14781a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14782b;

    public /* synthetic */ C4345B(Object obj, int i10) {
        this.f14781a = i10;
        this.f14782b = obj;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [ai.k, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws PendingIntent.CanceledException {
        Object obj = this.f14782b;
        switch (this.f14781a) {
            case 0:
                Pair pair = (Pair) ((C4348E) obj).f14802j.getValue();
                if (pair != null) {
                    return (String) pair.getSecond();
                }
                return null;
            case 1:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 2:
                return Float.valueOf(((Number) ((C2098c) obj).m3481d()).floatValue());
            case 3:
                return Float.valueOf(((C7349r0) obj).f24890M.mo8775b());
            case 4:
                ((C8133l) obj).f28193j.getValue();
                return Unit.f64582a;
            case 5:
                ((InterfaceC25623t0) obj).setValue(Boolean.TRUE);
                return Unit.f64582a;
            case 6:
                ((InterfaceC25617r0) obj).mo31949f(-1);
                return Unit.f64582a;
            case 7:
                EmojiKeyboard emojiKeyboard = (EmojiKeyboard) obj;
                if (emojiKeyboard.getParentFragment() == null) {
                    return emojiKeyboard;
                }
                ComponentCallbacksC9028o componentCallbacksC9028oRequireParentFragment = emojiKeyboard.requireParentFragment();
                C19981l.m26522d(componentCallbacksC9028oRequireParentFragment);
                return componentCallbacksC9028oRequireParentFragment;
            case 8:
                return ((Exception) obj).getMessage();
            case 9:
                int i10 = SettingsFragment.f50859Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                C3671p.m5699p(C0953M.m1666g(settingsFragment), R.id.settings_audio_quality, null, settingsFragment.f50872d, null, 10);
                return Unit.f64582a;
            case 10:
                return "blockProfile failed for profileId=" + ((String) obj);
            case 11:
                PendingIntent actionIntent = ((RemoteAction) obj).getActionIntent();
                if (Build.VERSION.SDK_INT >= 34) {
                    try {
                        actionIntent.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
                    } catch (PendingIntent.CanceledException e10) {
                        Objects.toString(actionIntent);
                        e10.toString();
                    }
                    break;
                } else {
                    actionIntent.send();
                }
                return Unit.f64582a;
            case 12:
                int i11 = ConcertHubLocationPickerFragment.f43969b;
                ConcertHubLocationPickerFragment concertHubLocationPickerFragment = (ConcertHubLocationPickerFragment) obj;
                if (concertHubLocationPickerFragment.isAdded()) {
                    C0953M.m1666g(concertHubLocationPickerFragment).m6721f();
                }
                return Unit.f64582a;
            default:
                return new C21545l((MediaApiCache_Impl) obj);
        }
    }
}
