package com.apple.android.music.room.viewmodel;

import F9.d;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.AndroidViewModel;
import com.airbnb.epoxy.r;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.T0;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p020ai.k;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\b'\u0018\u0000 (*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001)B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u0010H&¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "T", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "Lcom/airbnb/epoxy/r;", "epoxyCtrl", "", "onSaveInstanceState", "(Lcom/airbnb/epoxy/r;)V", "onRestoreInstanceState", "", "canLoadContent", "()Z", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "getLiveResult", "()Landroidx/lifecycle/H;", "load", "reload", "()V", "Landroid/os/Bundle;", "mEpoxyBundle$delegate", "Lai/k;", "getMEpoxyBundle", "()Landroid/os/Bundle;", "mEpoxyBundle", "isAddMusicMode", "Z", "setAddMusicMode", "(Z)V", "", "recommendationId", "Ljava/lang/String;", "getRecommendationId", "()Ljava/lang/String;", "setRecommendationId", "(Ljava/lang/String;)V", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseMediaApiRoomViewModel<T> extends AndroidViewModel {
    public static final int $stable = 8;
    private boolean isAddMusicMode;

    /* JADX INFO: renamed from: mEpoxyBundle$delegate, reason: from kotlin metadata */
    private final k mEpoxyBundle;
    private String recommendationId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final Map<String, String> SONG_ATTRIBUTES_QUERY_PARAMS = H.s(new Pair("relate[songs]", Relationship.ARTISTS_RELATIONSHIP_KEY), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY), new Pair("extend[albums]", "editorialVideo"));
    private static final Map<String, String> SOCIALPROFILE_ATTRIBUTES_QUERY_PARAMS = d.a("with", "lightProfiles");

    /* JADX INFO: renamed from: com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMediaApiRoomViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.mEpoxyBundle = p020ai.l.b(new Rb.l(7));
    }

    private final Bundle getMEpoxyBundle() {
        return (Bundle) this.mEpoxyBundle.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle mEpoxyBundle_delegate$lambda$0() {
        return new Bundle();
    }

    public final boolean canLoadContent() {
        p144gc.d dVarD = p144gc.d.d();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        dVarD.getClass();
        boolean zF = p144gc.d.f(contextA);
        boolean useCellularData = MediaPlaybackPreferences.getInstance().getUseCellularData(AppleMusicApplication.a.a());
        if (!zF) {
            return false;
        }
        if (useCellularData) {
            return true;
        }
        p144gc.d.d().getClass();
        return p144gc.d.g();
    }

    public abstract androidx.lifecycle.H<T0<T>> getLiveResult();

    public final String getRecommendationId() {
        return this.recommendationId;
    }

    /* JADX INFO: renamed from: isAddMusicMode, reason: from getter */
    public final boolean getIsAddMusicMode() {
        return this.isAddMusicMode;
    }

    public abstract androidx.lifecycle.H<T0<T>> load();

    public final void onRestoreInstanceState(r epoxyCtrl) {
        if (!getMEpoxyBundle().containsKey("saved_state_view_holders") || epoxyCtrl == null) {
            return;
        }
        epoxyCtrl.onRestoreInstanceState(getMEpoxyBundle());
    }

    public final void onSaveInstanceState(r epoxyCtrl) {
        if (epoxyCtrl != null) {
            epoxyCtrl.onSaveInstanceState(getMEpoxyBundle());
        }
    }

    public final void reload() {
        load();
    }

    public final void setAddMusicMode(boolean z10) {
        this.isAddMusicMode = z10;
    }

    public final void setRecommendationId(String str) {
        this.recommendationId = str;
    }
}
