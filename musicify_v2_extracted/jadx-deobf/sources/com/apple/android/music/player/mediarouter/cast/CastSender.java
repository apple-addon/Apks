package com.apple.android.music.player.mediarouter.cast;

import android.os.Bundle;
import android.view.View;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.event.UpsellEvent;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.model.PlayerRadioMediaItem;
import com.apple.android.music.playback.queue.radio.LiveRadioConstants;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p177I6.C2282P;
import p196J4.C2806x;
import p347Qb.C4777a;
import p465W7.C7422d;
import p692ia.C19132a;
import p712ja.C19367B;
import p753lh.C20390b;
import p922w2.InterfaceC24286a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0011J'\u0010\u0017\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u0018J'\u0010\u0019\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0018J!\u0010\u001c\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001fÀ\u0006\u0003"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSender;", "Lia/a$c;", "", "itemType", "", "isMediaItemTypeAllowedToCast", "(I)Z", "Lcom/apple/android/music/common/activity/BaseActivity;", "activity", "Lw2/a;", "shouldForcePlayLocally", "LW7/d$c;", "action", "", "showCastNotSupported", "(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;LW7/d$c;)V", "preDisconnectFromChromecast", "(Lcom/apple/android/music/common/activity/BaseActivity;)V", "tryConnectToCast", "()Z", "showCannotConnectCastVideo", "showCannotConnectCastLiveRadio", "showCannotConnectCastContent", "showCastVideoNotSupported", "(Lcom/apple/android/music/common/activity/BaseActivity;Lw2/a;)V", "showCastRadioNotSupported", "", "message", "showCastErrorMessage", "(Lcom/apple/android/music/common/activity/BaseActivity;Ljava/lang/String;)V", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface CastSender extends C19132a.c {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastSender$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "NOT_CASTABLE_MEDIA_ITEM_TYPES", "", "", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG = "CastSender";
        private static final Set<Integer> NOT_CASTABLE_MEDIA_ITEM_TYPES = C10075n.m14383q0(new Integer[]{2, 3, 4, 7, 6});

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static C2806x getMediaBrowser(CastSender castSender) {
            return CastSender.super.getMediaBrowser();
        }

        @Deprecated
        public static void showCannotConnectCastContent(CastSender castSender, BaseActivity activity) {
            C19981l.m26525g(activity, "activity");
            CastSender.super.showCannotConnectCastContent(activity);
        }

        @Deprecated
        public static void showCannotConnectCastLiveRadio(CastSender castSender, BaseActivity activity) {
            C19981l.m26525g(activity, "activity");
            CastSender.super.showCannotConnectCastLiveRadio(activity);
        }

        @Deprecated
        public static void showCannotConnectCastVideo(CastSender castSender, BaseActivity activity) {
            C19981l.m26525g(activity, "activity");
            CastSender.super.showCannotConnectCastVideo(activity);
        }

        @Deprecated
        public static void showCastErrorMessage(CastSender castSender, BaseActivity activity, String str) {
            C19981l.m26525g(activity, "activity");
            CastSender.super.showCastErrorMessage(activity, str);
        }

        @Deprecated
        public static void showCastNotSupported(CastSender castSender, BaseActivity activity, InterfaceC24286a<Boolean> interfaceC24286a) {
            C19981l.m26525g(activity, "activity");
            CastSender.super.showCastNotSupported(activity, interfaceC24286a);
        }

        @Deprecated
        public static void showCastRadioNotSupported(CastSender castSender, BaseActivity activity, InterfaceC24286a<Boolean> interfaceC24286a) {
            C19981l.m26525g(activity, "activity");
            CastSender.super.showCastRadioNotSupported(activity, interfaceC24286a);
        }

        @Deprecated
        public static void showCastVideoNotSupported(CastSender castSender, BaseActivity activity, InterfaceC24286a<Boolean> interfaceC24286a) {
            C19981l.m26525g(activity, "activity");
            CastSender.super.showCastVideoNotSupported(activity, interfaceC24286a);
        }

        @Deprecated
        public static boolean tryConnectToCast(CastSender castSender) {
            return CastSender.super.tryConnectToCast();
        }
    }

    private default boolean isMediaItemTypeAllowedToCast(int itemType) {
        return C19367B.m25673a() || !Companion.NOT_CASTABLE_MEDIA_ITEM_TYPES.contains(Integer.valueOf(itemType));
    }

    private default void preDisconnectFromChromecast(BaseActivity activity) {
        activity.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static void showCastNotSupported$lambda$0(CastSender castSender, BaseActivity baseActivity, InterfaceC24286a interfaceC24286a, View view) {
        castSender.preDisconnectFromChromecast(baseActivity);
        if (interfaceC24286a != null) {
            interfaceC24286a.accept(Boolean.TRUE);
        }
    }

    @Override // p692ia.C19132a.c
    /* bridge */ /* synthetic */ default C2806x getMediaBrowser() {
        return super.getMediaBrowser();
    }

    default void showCannotConnectCastContent(BaseActivity activity) {
        C19981l.m26525g(activity, "activity");
        View viewMo15807y0 = activity.mo15807y0();
        C7422d.c cVar = C7422d.c.CHROMECAST_CANT_PLAY_GENERAL;
        C7422d.m9868g(viewMo15807y0, cVar.m9871g(0, null), cVar, null, 0);
    }

    default void showCannotConnectCastLiveRadio(BaseActivity activity) {
        C19981l.m26525g(activity, "activity");
        View viewMo15807y0 = activity.mo15807y0();
        C7422d.c cVar = C7422d.c.CHROMECAST_CANT_PLAY_LIVE_RADIO;
        C7422d.m9868g(viewMo15807y0, cVar.m9871g(0, null), cVar, null, 0);
    }

    default void showCannotConnectCastVideo(BaseActivity activity) {
        C19981l.m26525g(activity, "activity");
        View viewMo15807y0 = activity.mo15807y0();
        C7422d.c cVar = C7422d.c.CHROMECAST_CANT_PLAY_MUSIC_VIDEOS;
        C7422d.m9868g(viewMo15807y0, cVar.m9871g(0, null), cVar, null, 0);
    }

    default void showCastErrorMessage(BaseActivity activity, String message) {
        C19981l.m26525g(activity, "activity");
        ArrayList<C11378b.d> arrayList = new ArrayList<>(1);
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, new C11378b.d(activity.getString(R.string.ok), null));
        cVarM3638d.f41406a = activity.getString(R.string.chromecast_error_title);
        cVarM3638d.f41407b = message;
        cVarM3638d.f41408c = arrayList;
        activity.mo15647l0(cVarM3638d);
    }

    default void showCastNotSupported(BaseActivity activity, InterfaceC24286a<Boolean> shouldForcePlayLocally) {
        C19981l.m26525g(activity, "activity");
        showCastNotSupported(activity, shouldForcePlayLocally, C7422d.c.CHROMECAST_ON_CANT_PLAY_GENERAL);
    }

    default void showCastRadioNotSupported(BaseActivity activity, InterfaceC24286a<Boolean> shouldForcePlayLocally) {
        C19981l.m26525g(activity, "activity");
        showCastNotSupported(activity, shouldForcePlayLocally, C7422d.c.CHROMECAST_ON_CANT_PLAY_LIVE_RADIO);
    }

    default void showCastVideoNotSupported(BaseActivity activity, InterfaceC24286a<Boolean> shouldForcePlayLocally) {
        C19981l.m26525g(activity, "activity");
        showCastNotSupported(activity, shouldForcePlayLocally, C7422d.c.CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS);
    }

    default boolean tryConnectToCast() {
        Bundle bundle;
        C4777a.f15977a.getClass();
        if (!C4777a.m7056j()) {
            C20390b.m26863b().m26867f(new UpsellEvent());
            return false;
        }
        if (!(this instanceof BaseActivity)) {
            String unused = Companion.TAG;
            C19965G.f64588a.mo26494b(getClass()).mo26514h();
            return false;
        }
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            BaseActivity baseActivity = (BaseActivity) this;
            if (!baseActivity.f42364x0 && (bundle = mediaBrowser.mo4113i0().f89108J) != null) {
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

    private default void showCastNotSupported(final BaseActivity activity, final InterfaceC24286a<Boolean> shouldForcePlayLocally, C7422d.c action) {
        C7422d.m9867f(activity.mo15807y0(), action, new View.OnClickListener() { // from class: com.apple.android.music.player.mediarouter.cast.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CastSender.showCastNotSupported$lambda$0(this.f48305a, activity, shouldForcePlayLocally, view);
            }
        });
    }
}
