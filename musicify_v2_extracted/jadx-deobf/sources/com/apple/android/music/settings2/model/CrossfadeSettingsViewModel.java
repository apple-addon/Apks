package com.apple.android.music.settings2.model;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import bi.C10076o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.player.C13606L0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p093E5.C0999a;
import p118F9.C1360f;
import p138G8.C1592m;
import p196J4.C2775r4;
import p196J4.C2806x;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p388Sa.C5810o;
import p388Sa.C5811p;
import p692ia.C19132a;
import p712ja.C19374E0;
import p803oi.InterfaceC21233l;
import p902ui.C23535f;
import p902ui.C23539j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "newState", "", "setCrossFadeState", "(I)V", "seconds", "setCrossFadeDuration", "", "durationLabel", "(I)Ljava/lang/String;", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "()Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;", "getMediaPlaybackPreferences", "()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;", "mediaPlaybackPreferences", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CrossfadeSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final InterfaceC4871j0<C15027a> _state;
    private final C19374E0 settingsManager;
    private final InterfaceC4899x0<C15027a> state;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15027a {

        /* JADX INFO: renamed from: a */
        public final int f51074a;

        /* JADX INFO: renamed from: b */
        public final int f51075b;

        public C15027a(int i10, int i11) {
            this.f51074a = i10;
            this.f51075b = i11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15027a)) {
                return false;
            }
            C15027a c15027a = (C15027a) obj;
            return this.f51074a == c15027a.f51074a && this.f51075b == c15027a.f51075b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f51075b) + (Integer.hashCode(this.f51074a) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CrossfadeUiState(crossFadeState=");
            sb2.append(this.f51074a);
            sb2.append(", durationSeconds=");
            return C1592m.m2677b(this.f51075b, ")", sb2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.CrossfadeSettingsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15028b extends C19980k implements InterfaceC21233l<Integer, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Integer num) {
            ((CrossfadeSettingsViewModel) this.receiver).setCrossFadeDuration(num.intValue());
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossfadeSettingsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C15027a(getMediaPlaybackPreferences().getCrossFadeState(), getMediaPlaybackPreferences().getCrossFadeDuration()));
        this._state = c4901y0M7132a;
        this.state = C12947Q0.m16676f(c4901y0M7132a);
        if (((C15027a) c4901y0M7132a.getValue()).f51074a == 1) {
            C13606L0.m17222Q(((C15027a) c4901y0M7132a.getValue()).f51075b);
        }
    }

    private final String durationLabel(int seconds) {
        String quantityString = getApplication().getApplicationContext().getResources().getQuantityString(R.plurals.second, seconds, Integer.valueOf(seconds));
        C19981l.m26524f(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    private final MediaPlaybackPreferences getMediaPlaybackPreferences() {
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        C19981l.m26524f(mediaPlaybackPreferences, "getInstance(...)");
        return mediaPlaybackPreferences;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$0(CrossfadeSettingsViewModel crossfadeSettingsViewModel) {
        crossfadeSettingsViewModel.setCrossFadeState(0);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$1(CrossfadeSettingsViewModel crossfadeSettingsViewModel) {
        crossfadeSettingsViewModel.setCrossFadeState(1);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$2(CrossfadeSettingsViewModel crossfadeSettingsViewModel) {
        crossfadeSettingsViewModel.setCrossFadeState(2);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCrossFadeDuration(int seconds) {
        C15027a value;
        int i10;
        int iM29860h = C23539j.m29860h(seconds, 1, 12);
        if (iM29860h == this._state.getValue().f51075b) {
            return;
        }
        getMediaPlaybackPreferences().setCrossFadeDuration(iM29860h);
        C13606L0.m17222Q(iM29860h);
        InterfaceC4871j0<C15027a> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            C15027a c15027a = value;
            i10 = c15027a.f51074a;
            c15027a.getClass();
        } while (!interfaceC4871j0.compareAndSet(value, new C15027a(i10, iM29860h)));
    }

    private final void setCrossFadeState(int newState) {
        C15027a value;
        int i10;
        if (newState == this._state.getValue().f51074a) {
            return;
        }
        getMediaPlaybackPreferences().setCrossFadeState(newState);
        C13606L0 c13606l0 = C13606L0.f47246a;
        Bundle bundleM2287b = C1360f.m2287b(newState, MediaSessionConstants.ACTION_CROSSFADE_STATE_ARG);
        C2775r4 c2775r4 = new C2775r4(MediaSessionConstants.ACTION_CROSSFADE_STATE, bundleM2287b);
        C2806x c2806x = C19132a.f61314f;
        if (c2806x != null) {
            C19981l.m26522d(c2806x.m4128q0(c2775r4, bundleM2287b));
        }
        InterfaceC4871j0<C15027a> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            C15027a c15027a = value;
            i10 = c15027a.f51075b;
            c15027a.getClass();
        } while (!interfaceC4871j0.compareAndSet(value, new C15027a(newState, i10)));
        if (newState == 1) {
            C13606L0.m17222Q(this._state.getValue().f51075b);
        }
    }

    public final List<AbstractC15100b> getPreferenceItems() {
        String string;
        String str;
        int i10;
        int i11 = 0;
        int i12 = 1;
        C15027a value = this._state.getValue();
        Context applicationContext = getApplication().getApplicationContext();
        boolean z10 = value.f51074a == 1;
        String string2 = applicationContext.getString(R.string.settings_crossfade_automatic_preference_title);
        C19981l.m26524f(string2, "getString(...)");
        String string3 = applicationContext.getString(R.string.settings_crossfade_automatic_preference_summary);
        int i13 = value.f51074a;
        AbstractC15100b.b.g gVar = new AbstractC15100b.b.g(string2, i13 == 0, string3, false, false, new C0999a(this, i12), 24);
        String string4 = applicationContext.getString(R.string.settings_crossfade_manual_preference_title);
        C19981l.m26524f(string4, "getString(...)");
        int i14 = value.f51075b;
        if (z10) {
            string = durationLabel(i14);
        } else {
            string = applicationContext.getString(R.string.settings_crossfade_manual_preference_summary);
            C19981l.m26522d(string);
        }
        ArrayList arrayListM14392v = C10076o.m14392v(gVar, new AbstractC15100b.b.g(string4, z10, string, false, !z10, new C5810o(this, i11), 8));
        if (z10) {
            i10 = i13;
            str = "getString(...)";
            arrayListM14392v.add(new AbstractC15100b.b.h(value.f51075b, new C23535f(1, 12, 1), applicationContext.getResources().getQuantityString(R.plurals.crossfade_seconds, 1, 1), applicationContext.getResources().getQuantityString(R.plurals.crossfade_seconds, 12, 12), applicationContext.getString(R.string.setting_enable_crossfade_title), durationLabel(i14), new C15028b(1, this, CrossfadeSettingsViewModel.class, "setCrossFadeDuration", "setCrossFadeDuration(I)V", 0)));
        } else {
            str = "getString(...)";
            i10 = i13;
        }
        String string5 = applicationContext.getString(R.string.settings_crossfade_off_preference_title);
        C19981l.m26524f(string5, str);
        arrayListM14392v.add(new AbstractC15100b.b.g(string5, i10 == 2, null, false, false, new C5811p(this, i11), 28));
        return C0354c.m568l(new AbstractC15100b.a(null, arrayListM14392v, null, 59));
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final InterfaceC4899x0<C15027a> getState() {
        return this.state;
    }
}
