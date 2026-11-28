package com.apple.android.music.player.mediarouter.cast;

import I6.P;
import J4.C1483x;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.event.UpsellEvent;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.model.PlayerRadioMediaItem;
import com.apple.android.music.playback.queue.radio.LiveRadioConstants;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p042bi.n;
import p202ja.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0011J'\u0010\u0017\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u0018J'\u0010\u0019\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J!\u0010\u001c\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSender;", "Lia/a$c;", "", "itemType", "", "isMediaItemTypeAllowedToCast", "(I)Z", "Lcom/apple/android/music/common/activity/BaseActivity;", "activity", "Lw2/a;", "shouldForcePlayLocally", "LW7/d$c;", "action", "", "showCastNotSupported", "(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;LW7/d$c;)V", "preDisconnectFromChromecast", "(Lcom/apple/android/music/common/activity/BaseActivity;)V", "tryConnectToCast", "()Z", "showCannotConnectCastVideo", "showCannotConnectCastLiveRadio", "showCannotConnectCastContent", "showCastVideoNotSupported", "(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V", "showCastRadioNotSupported", "", "message", "showCastErrorMessage", "(Lcom/apple/android/music/common/activity/BaseActivity;Ljava/lang/String;)V", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CastSender extends ia.a.c {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSender$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "NOT_CASTABLE_MEDIA_ITEM_TYPES", "", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG = "CastSender";
        private static final Set<Integer> NOT_CASTABLE_MEDIA_ITEM_TYPES = n.q0(new Integer[]{2, 3, 4, 7, 6});

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static C1483x getMediaBrowser(CastSender castSender) {
            return CastSender.super.getMediaBrowser();
        }

        @Deprecated
        public static void showCannotConnectCastContent(CastSender castSender, BaseActivity activity) {
            l.g(activity, "activity");
            CastSender.super.showCannotConnectCastContent(activity);
        }

        @Deprecated
        public static void showCannotConnectCastLiveRadio(CastSender castSender, BaseActivity activity) {
            l.g(activity, "activity");
            CastSender.super.showCannotConnectCastLiveRadio(activity);
        }

        @Deprecated
        public static void showCannotConnectCastVideo(CastSender castSender, BaseActivity activity) {
            l.g(activity, "activity");
            CastSender.super.showCannotConnectCastVideo(activity);
        }

        @Deprecated
        public static void showCastErrorMessage(CastSender castSender, BaseActivity activity, String str) {
            l.g(activity, "activity");
            CastSender.super.showCastErrorMessage(activity, str);
        }

        @Deprecated
        public static void showCastNotSupported(CastSender castSender, BaseActivity activity, p448w2.a<Boolean> aVar) {
            l.g(activity, "activity");
            CastSender.super.showCastNotSupported(activity, aVar);
        }

        @Deprecated
        public static void showCastRadioNotSupported(CastSender castSender, BaseActivity activity, p448w2.a<Boolean> aVar) {
            l.g(activity, "activity");
            CastSender.super.showCastRadioNotSupported(activity, aVar);
        }

        @Deprecated
        public static void showCastVideoNotSupported(CastSender castSender, BaseActivity activity, p448w2.a<Boolean> aVar) {
            l.g(activity, "activity");
            CastSender.super.showCastVideoNotSupported(activity, aVar);
        }

        @Deprecated
        public static boolean tryConnectToCast(CastSender castSender) {
            return CastSender.super.tryConnectToCast();
        }
    }

    private default boolean isMediaItemTypeAllowedToCast(int itemType) {
        return B.a() || !Companion.NOT_CASTABLE_MEDIA_ITEM_TYPES.contains(Integer.valueOf(itemType));
    }

    private default void preDisconnectFromChromecast(BaseActivity activity) {
        activity.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static void showCastNotSupported$lambda$0(CastSender castSender, BaseActivity baseActivity, p448w2.a aVar, View view) {
        castSender.preDisconnectFromChromecast(baseActivity);
        if (aVar != null) {
            aVar.accept(Boolean.TRUE);
        }
    }

    @Override // ia.a.c
    /* bridge */ /* synthetic */ default C1483x getMediaBrowser() {
        return super.getMediaBrowser();
    }

    default void showCannotConnectCastContent(BaseActivity activity) {
        l.g(activity, "activity");
        View viewY0 = activity.y0();
        W7.d.c cVar = W7.d.c.CHROMECAST_CANT_PLAY_GENERAL;
        W7.d.g(viewY0, cVar.g(0, null), cVar, null, 0);
    }

    default void showCannotConnectCastLiveRadio(BaseActivity activity) {
        l.g(activity, "activity");
        View viewY0 = activity.y0();
        W7.d.c cVar = W7.d.c.CHROMECAST_CANT_PLAY_LIVE_RADIO;
        W7.d.g(viewY0, cVar.g(0, null), cVar, null, 0);
    }

    default void showCannotConnectCastVideo(BaseActivity activity) {
        l.g(activity, "activity");
        View viewY0 = activity.y0();
        W7.d.c cVar = W7.d.c.CHROMECAST_CANT_PLAY_MUSIC_VIDEOS;
        W7.d.g(viewY0, cVar.g(0, null), cVar, null, 0);
    }

    default void showCastErrorMessage(BaseActivity activity, String message) {
        l.g(activity, "activity");
        ArrayList<C3368b.d> arrayList = new ArrayList<>(1);
        C3368b.c cVarD = P.d(arrayList, new C3368b.d(activity.getString(R.string.ok), null));
        cVarD.f40223a = activity.getString(R.string.chromecast_error_title);
        cVarD.f40224b = message;
        cVarD.f40225c = arrayList;
        activity.l0(cVarD);
    }

    default void showCastNotSupported(BaseActivity activity, p448w2.a<Boolean> shouldForcePlayLocally) {
        l.g(activity, "activity");
        showCastNotSupported(activity, shouldForcePlayLocally, W7.d.c.CHROMECAST_ON_CANT_PLAY_GENERAL);
    }

    default void showCastRadioNotSupported(BaseActivity activity, p448w2.a<Boolean> shouldForcePlayLocally) {
        l.g(activity, "activity");
        showCastNotSupported(activity, shouldForcePlayLocally, W7.d.c.CHROMECAST_ON_CANT_PLAY_LIVE_RADIO);
    }

    default void showCastVideoNotSupported(BaseActivity activity, p448w2.a<Boolean> shouldForcePlayLocally) {
        l.g(activity, "activity");
        showCastNotSupported(activity, shouldForcePlayLocally, W7.d.c.CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS);
    }

    default boolean tryConnectToCast() {
        Bundle bundle;
        Qb.a.f15781a.getClass();
        if (!Qb.a.j()) {
            p248lh.b.b().f(new UpsellEvent());
            return false;
        }
        if (!(this instanceof BaseActivity)) {
            String unused = Companion.TAG;
            G.f62970a.b(getClass()).h();
            return false;
        }
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            BaseActivity baseActivity = (BaseActivity) this;
            if (!baseActivity.f41172x0 && (bundle = mediaBrowser.i0().f87167J) != null) {
                String string = bundle.getString(MediaSessionConstants.METADATA_KEY_CURRENT_CONTAINER_ID);
                boolean z10 = bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_LIVE_RADIO_STATION);
                boolean z11 = bundle.getInt(MediaSessionConstants.METADATA_KEY_STREAM_TYPE) == PlayerRadioMediaItem.StreamType.HLS.ordinal();
                boolean z12 = z10 && LiveRadioConstants.isAppleMusicLiveRadio(string);
                boolean z13 = (z10 || z11) ? false : true;
                int i10 = bundle.getInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE);
                if ((!z12 && !z13) || !isMediaItemTypeAllowedToCast(i10)) {
                    if (i10 == 2) {
                        showCannotConnectCastVideo(baseActivity);
                        return false;
                    }
                    if (z10) {
                        showCannotConnectCastLiveRadio(baseActivity);
                        return false;
                    }
                    showCannotConnectCastContent(baseActivity);
                    return false;
                }
            }
        }
        return true;
    }

    private default void showCastNotSupported(final BaseActivity activity, final p448w2.a<Boolean> shouldForcePlayLocally, W7.d.c action) {
        W7.d.f(activity.y0(), action, new View.OnClickListener() { // from class: com.apple.android.music.player.mediarouter.cast.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CastSender.showCastNotSupported$lambda$0(this.f47027a, activity, shouldForcePlayLocally, view);
            }
        });
    }
}
