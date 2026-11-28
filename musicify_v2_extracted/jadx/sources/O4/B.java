package O4;

import I.C1231c;
import W.r0;
import Z2.C2764l;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.RemoteAction;
import android.os.Build;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import com.apple.android.music.common.views.EmojiKeyboard;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import com.apple.android.music.mediaapi.cache.MediaApiCache_Impl;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14596b;

    public /* synthetic */ B(Object obj, int i10) {
        this.f14595a = i10;
        this.f14596b = obj;
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final Object invoke() throws PendingIntent.CanceledException {
        Object obj = this.f14596b;
        switch (this.f14595a) {
            case 0:
                Pair pair = (Pair) ((E) obj).f14616j.getValue();
                if (pair != null) {
                    return (String) pair.getSecond();
                }
                return null;
            case 1:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 2:
                return Float.valueOf(((Number) ((C1231c) obj).d()).floatValue());
            case 3:
                return Float.valueOf(((r0) obj).f24569M.b());
            case 4:
                ((C2764l) obj).f27801j.getValue();
                return Unit.f62964a;
            case 5:
                ((InterfaceC7000t0) obj).setValue(Boolean.TRUE);
                return Unit.f62964a;
            case 6:
                ((InterfaceC6996r0) obj).f(-1);
                return Unit.f62964a;
            case 7:
                EmojiKeyboard emojiKeyboard = (EmojiKeyboard) obj;
                if (emojiKeyboard.getParentFragment() == null) {
                    return emojiKeyboard;
                }
                ComponentCallbacksC2867o componentCallbacksC2867oRequireParentFragment = emojiKeyboard.requireParentFragment();
                kotlin.jvm.internal.l.d(componentCallbacksC2867oRequireParentFragment);
                return componentCallbacksC2867oRequireParentFragment;
            case 8:
                return ((Exception) obj).getMessage();
            case 9:
                int i10 = SettingsFragment.f49489Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                M9.p.p(E1.M.g(settingsFragment), R.id.settings_audio_quality, null, settingsFragment.f49502d, null, 10);
                return Unit.f62964a;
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
                return Unit.f62964a;
            case 12:
                int i11 = ConcertHubLocationPickerFragment.f42762b;
                ConcertHubLocationPickerFragment concertHubLocationPickerFragment = (ConcertHubLocationPickerFragment) obj;
                if (concertHubLocationPickerFragment.isAdded()) {
                    E1.M.g(concertHubLocationPickerFragment).f();
                }
                return Unit.f62964a;
            default:
                return new p319p9.l((MediaApiCache_Impl) obj);
        }
    }
}
