package com.apple.android.music.room.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\b'\u0018\u0000 (*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001)B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u0010H&¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\"\u0010\u001d\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/apple/android/music/room/viewmodel/BaseMediaApiRoomViewModel;", "T", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "Lcom/airbnb/epoxy/r;", "epoxyCtrl", "", "onSaveInstanceState", "(Lcom/airbnb/epoxy/r;)V", "onRestoreInstanceState", "", "canLoadContent", "()Z", "Landroidx/lifecycle/H;", "Lcom/apple/android/music/common/T0;", "getLiveResult", "()Landroidx/lifecycle/H;", "load", "reload", "()V", "Landroid/os/Bundle;", "mEpoxyBundle$delegate", "Lai/k;", "getMEpoxyBundle", "()Landroid/os/Bundle;", "mEpoxyBundle", "isAddMusicMode", "Z", "setAddMusicMode", "(Z)V", "", "recommendationId", "Ljava/lang/String;", "getRecommendationId", "()Ljava/lang/String;", "setRecommendationId", "(Ljava/lang/String;)V", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseMediaApiRoomViewModel<T> extends androidx.lifecycle.AndroidViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel.a Companion = null;
    private static final java.util.Map<java.lang.String, java.lang.String> SOCIALPROFILE_ATTRIBUTES_QUERY_PARAMS = null;
    private static final java.util.Map<java.lang.String, java.lang.String> SONG_ATTRIBUTES_QUERY_PARAMS = null;
    private boolean isAddMusicMode;
    private final p020ai.k mEpoxyBundle$delegate;
    private java.lang.String recommendationId;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel$a r0 = new com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel$a
            r0.<init>()
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel.Companion = r0
            kotlin.Pair r0 = new kotlin.Pair
            java.lang.String r1 = "relate[songs]"
            java.lang.String r2 = "artists"
            r0.<init>(r1, r2)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "include[songs]"
            java.lang.String r3 = "albums"
            r1.<init>(r2, r3)
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "extend[albums]"
            java.lang.String r4 = "editorialVideo"
            r2.<init>(r3, r4)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r0, r1, r2}
            java.util.Map r0 = p042bi.H.s(r0)
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel.SONG_ATTRIBUTES_QUERY_PARAMS = r0
            java.lang.String r0 = "with"
            java.lang.String r1 = "lightProfiles"
            java.util.Map r0 = F9.d.a(r0, r1)
            com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel.SOCIALPROFILE_ATTRIBUTES_QUERY_PARAMS = r0
            return
    }

    public BaseMediaApiRoomViewModel(android.app.Application r2) {
            r1 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            Rb.l r2 = new Rb.l
            r0 = 7
            r2.<init>(r0)
            ai.t r2 = p020ai.l.b(r2)
            r1.mEpoxyBundle$delegate = r2
            return
    }

    public static /* synthetic */ android.os.Bundle a() {
            android.os.Bundle r0 = mEpoxyBundle_delegate$lambda$0()
            return r0
    }

    public static final /* synthetic */ java.util.Map access$getSOCIALPROFILE_ATTRIBUTES_QUERY_PARAMS$cp() {
            java.util.Map<java.lang.String, java.lang.String> r0 = com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel.SOCIALPROFILE_ATTRIBUTES_QUERY_PARAMS
            return r0
    }

    public static final /* synthetic */ java.util.Map access$getSONG_ATTRIBUTES_QUERY_PARAMS$cp() {
            java.util.Map<java.lang.String, java.lang.String> r0 = com.apple.android.music.room.viewmodel.BaseMediaApiRoomViewModel.SONG_ATTRIBUTES_QUERY_PARAMS
            return r0
    }

    private final android.os.Bundle getMEpoxyBundle() {
            r0 = this;
            ai.k r0 = r0.mEpoxyBundle$delegate
            java.lang.Object r0 = r0.getValue()
            android.os.Bundle r0 = (android.os.Bundle) r0
            return r0
    }

    private static final android.os.Bundle mEpoxyBundle_delegate$lambda$0() {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            return r0
    }

    public final boolean canLoadContent() {
            r2 = this;
            gc.d r2 = p144gc.d.d()
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            r2.getClass()
            boolean r2 = p144gc.d.f(r0)
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r0 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r0 = r0.getUseCellularData(r1)
            if (r2 == 0) goto L30
            if (r0 != 0) goto L2e
            gc.d r2 = p144gc.d.d()
            r2.getClass()
            boolean r2 = p144gc.d.g()
            if (r2 == 0) goto L30
        L2e:
            r2 = 1
            return r2
        L30:
            r2 = 0
            return r2
    }

    public abstract androidx.lifecycle.H<com.apple.android.music.common.T0<T>> getLiveResult();

    public final java.lang.String getRecommendationId() {
            r0 = this;
            java.lang.String r0 = r0.recommendationId
            return r0
    }

    public final boolean isAddMusicMode() {
            r0 = this;
            boolean r0 = r0.isAddMusicMode
            return r0
    }

    public abstract androidx.lifecycle.H<com.apple.android.music.common.T0<T>> load();

    public final void onRestoreInstanceState(com.airbnb.epoxy.r r3) {
            r2 = this;
            android.os.Bundle r0 = r2.getMEpoxyBundle()
            java.lang.String r1 = "saved_state_view_holders"
            boolean r0 = r0.containsKey(r1)
            if (r0 == 0) goto L15
            if (r3 == 0) goto L15
            android.os.Bundle r2 = r2.getMEpoxyBundle()
            r3.onRestoreInstanceState(r2)
        L15:
            return
    }

    public final void onSaveInstanceState(com.airbnb.epoxy.r r1) {
            r0 = this;
            if (r1 == 0) goto L9
            android.os.Bundle r0 = r0.getMEpoxyBundle()
            r1.onSaveInstanceState(r0)
        L9:
            return
    }

    public final void reload() {
            r0 = this;
            r0.load()
            return
    }

    public final void setAddMusicMode(boolean r1) {
            r0 = this;
            r0.isAddMusicMode = r1
            return
    }

    public final void setRecommendationId(java.lang.String r1) {
            r0 = this;
            r0.recommendationId = r1
            return
    }
}
