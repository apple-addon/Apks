package com.apple.android.music.settings2.model;

import F9.f;
import G8.m;
import J4.C1483x;
import J4.r4;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Sa.C2141o;
import Sa.C2142p;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.player.L0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p042bi.o;
import p202ja.E0;
import p308oi.l;
import p425ui.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006'"}, d2 = {"Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "newState", "", "setCrossFadeState", "(I)V", "seconds", "setCrossFadeDuration", "", "durationLabel", "(I)Ljava/lang/String;", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "()Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "Lcom/apple/android/music/settings2/model/CrossfadeSettingsViewModel$a;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;", "getMediaPlaybackPreferences", "()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;", "mediaPlaybackPreferences", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CrossfadeSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final j0<a> _state;
    private final E0 settingsManager;
    private final x0<a> state;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49703a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f49704b;

        public a(int i10, int i11) {
            this.f49703a = i10;
            this.f49704b = i11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f49703a == aVar.f49703a && this.f49704b == aVar.f49704b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f49704b) + (Integer.hashCode(this.f49703a) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CrossfadeUiState(crossFadeState=");
            sb2.append(this.f49703a);
            sb2.append(", durationSeconds=");
            return m.b(this.f49704b, ")", sb2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends C5267k implements l<Integer, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Integer num) {
            ((CrossfadeSettingsViewModel) this.receiver).setCrossFadeDuration(num.intValue());
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CrossfadeSettingsViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).e();
        y0 y0VarA = z0.a(new a(getMediaPlaybackPreferences().getCrossFadeState(), getMediaPlaybackPreferences().getCrossFadeDuration()));
        this._state = y0VarA;
        this.state = Q0.f(y0VarA);
        if (((a) y0VarA.getValue()).f49703a == 1) {
            L0.Q(((a) y0VarA.getValue()).f49704b);
        }
    }

    private final String durationLabel(int seconds) {
        String quantityString = getApplication().getApplicationContext().getResources().getQuantityString(R.plurals.second, seconds, Integer.valueOf(seconds));
        kotlin.jvm.internal.l.f(quantityString, "getQuantityString(...)");
        return quantityString;
    }

    private final MediaPlaybackPreferences getMediaPlaybackPreferences() {
        MediaPlaybackPreferences mediaPlaybackPreferences = MediaPlaybackPreferences.getInstance();
        kotlin.jvm.internal.l.f(mediaPlaybackPreferences, "getInstance(...)");
        return mediaPlaybackPreferences;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$0(CrossfadeSettingsViewModel crossfadeSettingsViewModel) {
        crossfadeSettingsViewModel.setCrossFadeState(0);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$1(CrossfadeSettingsViewModel crossfadeSettingsViewModel) {
        crossfadeSettingsViewModel.setCrossFadeState(1);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$2(CrossfadeSettingsViewModel crossfadeSettingsViewModel) {
        crossfadeSettingsViewModel.setCrossFadeState(2);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCrossFadeDuration(int seconds) {
        a value;
        int i10;
        int iH = j.h(seconds, 1, 12);
        if (iH == this._state.getValue().f49704b) {
            return;
        }
        getMediaPlaybackPreferences().setCrossFadeDuration(iH);
        L0.Q(iH);
        j0<a> j0Var = this._state;
        do {
            value = j0Var.getValue();
            a aVar = value;
            i10 = aVar.f49703a;
            aVar.getClass();
        } while (!j0Var.compareAndSet(value, new a(i10, iH)));
    }

    private final void setCrossFadeState(int newState) {
        a value;
        int i10;
        if (newState == this._state.getValue().f49703a) {
            return;
        }
        getMediaPlaybackPreferences().setCrossFadeState(newState);
        L0 l10 = L0.f45981a;
        Bundle bundleB = f.b(newState, MediaSessionConstants.ACTION_CROSSFADE_STATE_ARG);
        r4 r4Var = new r4(MediaSessionConstants.ACTION_CROSSFADE_STATE, bundleB);
        C1483x c1483x = p182ia.a.f59746f;
        if (c1483x != null) {
            kotlin.jvm.internal.l.d(c1483x.q0(r4Var, bundleB));
        }
        j0<a> j0Var = this._state;
        do {
            value = j0Var.getValue();
            a aVar = value;
            i10 = aVar.f49704b;
            aVar.getClass();
        } while (!j0Var.compareAndSet(value, new a(newState, i10)));
        if (newState == 1) {
            L0.Q(this._state.getValue().f49704b);
        }
    }

    public final List<com.apple.android.music.settings2.model.b> getPreferenceItems() {
        String string;
        String str;
        int i10;
        int i11 = 0;
        int i12 = 1;
        a value = this._state.getValue();
        Context applicationContext = getApplication().getApplicationContext();
        boolean z10 = value.f49703a == 1;
        String string2 = applicationContext.getString(R.string.settings_crossfade_automatic_preference_title);
        kotlin.jvm.internal.l.f(string2, "getString(...)");
        String string3 = applicationContext.getString(R.string.settings_crossfade_automatic_preference_summary);
        int i13 = value.f49703a;
        com.apple.android.music.settings2.model.b.AbstractC0601b.g gVar = new com.apple.android.music.settings2.model.b.AbstractC0601b.g(string2, i13 == 0, string3, false, false, new E5.a(this, i12), 24);
        String string4 = applicationContext.getString(R.string.settings_crossfade_manual_preference_title);
        kotlin.jvm.internal.l.f(string4, "getString(...)");
        int i14 = value.f49704b;
        if (z10) {
            string = durationLabel(i14);
        } else {
            string = applicationContext.getString(R.string.settings_crossfade_manual_preference_summary);
            kotlin.jvm.internal.l.d(string);
        }
        ArrayList arrayListV = o.v(gVar, new com.apple.android.music.settings2.model.b.AbstractC0601b.g(string4, z10, string, false, !z10, new C2141o(this, i11), 8));
        if (z10) {
            i10 = i13;
            str = "getString(...)";
            arrayListV.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.h(value.f49704b, new p425ui.f(1, 12, 1), applicationContext.getResources().getQuantityString(R.plurals.crossfade_seconds, 1, 1), applicationContext.getResources().getQuantityString(R.plurals.crossfade_seconds, 12, 12), applicationContext.getString(R.string.setting_enable_crossfade_title), durationLabel(i14), new b(1, this, CrossfadeSettingsViewModel.class, "setCrossFadeDuration", "setCrossFadeDuration(I)V", 0)));
        } else {
            str = "getString(...)";
            i10 = i13;
        }
        String string5 = applicationContext.getString(R.string.settings_crossfade_off_preference_title);
        kotlin.jvm.internal.l.f(string5, str);
        arrayListV.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.g(string5, i10 == 2, null, false, false, new C2142p(this, i11), 28));
        return Bd.c.l(new com.apple.android.music.settings2.model.b.a(null, arrayListV, null, 59));
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final x0<a> getState() {
        return this.state;
    }
}
