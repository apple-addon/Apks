package com.apple.android.music.player;

import ai.C8541r;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import be.C10007q;
import bi.C10076o;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.playback.BrowserMediaProvider;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.PlaybackExtras;
import com.apple.android.music.playback.RecentlyPlayedMediaProvider;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.controller.MediaPlayerControllerFactory;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController;
import com.apple.android.music.player.mediarouter.cast.MusicTokenProvider;
import com.apple.android.music.typeadapter.AppPermissionsTypeAdapter;
import com.apple.android.music.utils.C15590u0;
import com.google.android.gms.cast.CastDevice;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p017Ah.C0135a;
import p035Bd.C0354c;
import p118F9.C1364j;
import p126Fh.C1434a;
import p135G5.C1557m;
import p149Gj.C1725p;
import p195J3.C2513n;
import p196J4.AbstractServiceC2541A1;
import p196J4.C2572G2;
import p196J4.C2672a3;
import p196J4.C2698f;
import p196J4.C2748n1;
import p196J4.C2767q2;
import p196J4.C2775r4;
import p196J4.C2781s4;
import p268Mf.C3726f;
import p292Nj.C4054H;
import p292Nj.C4060K;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p313Oj.AbstractC4538e;
import p313Oj.C4537d;
import p313Oj.C4539f;
import p377S.C5616o1;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p436Uj.C6877d;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p507Y9.C7955f;
import p565b7.C9821b;
import p582ce.AbstractC10316i;
import p582ce.AbstractC10320m;
import p582ce.C10309b;
import p582ce.C10312e;
import p582ce.InterfaceC10318k;
import p712ja.C19402T;
import p987z3.C25744w;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: com.apple.android.music.player.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13834m0 {

    /* JADX INFO: renamed from: A */
    public static final /* synthetic */ int f48259A = 0;

    /* JADX INFO: renamed from: a */
    public final Handler f48260a;

    /* JADX INFO: renamed from: b */
    public AbstractServiceC2541A1.b f48261b;

    /* JADX INFO: renamed from: c */
    public final C15590u0 f48262c;

    /* JADX INFO: renamed from: d */
    public final MusicTokenProvider f48263d;

    /* JADX INFO: renamed from: e */
    public C10309b f48264e;

    /* JADX INFO: renamed from: f */
    public b f48265f;

    /* JADX INFO: renamed from: g */
    public a f48266g;

    /* JADX INFO: renamed from: h */
    public MediaPlayerController f48267h;

    /* JADX INFO: renamed from: i */
    public C7955f f48268i;

    /* JADX INFO: renamed from: j */
    public final C3726f f48269j;

    /* JADX INFO: renamed from: k */
    public final RecentlyPlayedMediaProvider f48270k;

    /* JADX INFO: renamed from: l */
    public final BrowserMediaProvider[] f48271l;

    /* JADX INFO: renamed from: m */
    public final CopyOnWriteArrayList<c> f48272m;

    /* JADX INFO: renamed from: n */
    public final C0135a f48273n;

    /* JADX INFO: renamed from: o */
    public final List<C2698f> f48274o;

    /* JADX INFO: renamed from: p */
    public final List<C2698f> f48275p;

    /* JADX INFO: renamed from: q */
    public final List<C2698f> f48276q;

    /* JADX INFO: renamed from: r */
    public final List<C2698f> f48277r;

    /* JADX INFO: renamed from: s */
    public final List<C2698f> f48278s;

    /* JADX INFO: renamed from: t */
    public final List<C2698f> f48279t;

    /* JADX INFO: renamed from: u */
    public final List<List<C2698f>> f48280u;

    /* JADX INFO: renamed from: v */
    public final C2781s4 f48281v;

    /* JADX INFO: renamed from: w */
    public final C2781s4 f48282w;

    /* JADX INFO: renamed from: x */
    public final C6877d f48283x;

    /* JADX INFO: renamed from: y */
    public final C4537d f48284y;

    /* JADX INFO: renamed from: z */
    public final C6877d f48285z;

    /* JADX INFO: renamed from: com.apple.android.music.player.m0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC10318k<C10312e> {

        /* JADX INFO: renamed from: a */
        public final String f48286a = a.class.getSimpleName();

        /* JADX INFO: renamed from: b */
        public boolean f48287b;

        public a() {
        }

        @Override // p582ce.InterfaceC10318k
        public final void onSessionEnded(AbstractC10316i abstractC10316i, int i10) {
            C10312e castSession = (C10312e) abstractC10316i;
            C19981l.m26525g(castSession, "castSession");
            C13834m0 c13834m0 = C13834m0.this;
            C4101g.m6221c(c13834m0.f48285z, null, null, new C13825i0(this, c13834m0, null), 3);
        }

        @Override // p582ce.InterfaceC10318k
        public final void onSessionEnding(AbstractC10316i abstractC10316i) {
            C10312e castSession = (C10312e) abstractC10316i;
            C19981l.m26525g(castSession, "castSession");
        }

        @Override // p582ce.InterfaceC10318k
        public final void onSessionResumeFailed(AbstractC10316i abstractC10316i, int i10) {
            C10312e castSession = (C10312e) abstractC10316i;
            C19981l.m26525g(castSession, "castSession");
        }

        @Override // p582ce.InterfaceC10318k
        public final void onSessionResumed(AbstractC10316i abstractC10316i, boolean z10) {
            C10312e castSession = (C10312e) abstractC10316i;
            C19981l.m26525g(castSession, "castSession");
            C13834m0 c13834m0 = C13834m0.this;
            C4101g.m6221c(c13834m0.f48285z, null, null, new C13828j0(this, c13834m0, null), 3);
        }

        @Override // p582ce.InterfaceC10318k
        public final void onSessionResuming(AbstractC10316i abstractC10316i, String s10) {
            C10312e castSession = (C10312e) abstractC10316i;
            C19981l.m26525g(castSession, "castSession");
            C19981l.m26525g(s10, "s");
        }

        @Override // p582ce.InterfaceC10318k
        public final void onSessionStartFailed(AbstractC10316i abstractC10316i, int i10) {
            C10312e castSession = (C10312e) abstractC10316i;
            C19981l.m26525g(castSession, "castSession");
        }

        @Override // p582ce.InterfaceC10318k
        public final void onSessionStarted(AbstractC10316i abstractC10316i, String s10) {
            C10312e castSession = (C10312e) abstractC10316i;
            C19981l.m26525g(castSession, "castSession");
            C19981l.m26525g(s10, "s");
            CastDevice castDeviceM14792j = castSession.m14792j();
            String str = castDeviceM14792j != null ? castDeviceM14792j.f54184d : null;
            C13834m0 c13834m0 = C13834m0.this;
            C4101g.m6221c(c13834m0.f48285z, null, null, new C13830k0(c13834m0, str, null), 3);
            C13834m0.m17464a(c13834m0);
        }

        @Override // p582ce.InterfaceC10318k
        public final void onSessionStarting(AbstractC10316i abstractC10316i) {
            C10312e castSession = (C10312e) abstractC10316i;
            C19981l.m26525g(castSession, "castSession");
        }

        @Override // p582ce.InterfaceC10318k
        public final void onSessionSuspended(AbstractC10316i abstractC10316i, int i10) {
            C10312e castSession = (C10312e) abstractC10316i;
            C19981l.m26525g(castSession, "castSession");
            C13834m0 c13834m0 = C13834m0.this;
            C4101g.m6221c(c13834m0.f48285z, null, null, new C13832l0(this, c13834m0, null), 3);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.m0$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: d */
        void mo17264d(MediaPlayerController mediaPlayerController, MediaPlayerController mediaPlayerController2);

        /* JADX INFO: renamed from: g */
        void mo17265g(C7955f c7955f);
    }

    public C13834m0(MediaPlaybackService mediaPlaybackService, Handler serviceHandler) {
        C19981l.m26525g(serviceHandler, "serviceHandler");
        this.f48260a = serviceHandler;
        this.f48262c = new C15590u0(mediaPlaybackService);
        this.f48263d = new MusicTokenProvider();
        MediaPlayerController mediaPlayerControllerCreateLocalController = MediaPlayerControllerFactory.createLocalController(serviceHandler);
        C19981l.m26524f(mediaPlayerControllerCreateLocalController, "createLocalController(...)");
        this.f48267h = mediaPlayerControllerCreateLocalController;
        C3726f c3726f = new C3726f();
        ArrayList arrayList = new ArrayList();
        c3726f.f12643b = arrayList;
        MediaPlayerController mediaPlayerController = this.f48267h;
        c3726f.f12642a = mediaPlayerController;
        if (mediaPlayerController != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((AbstractC13594F0) it.next()).mo17200a((MediaPlayerController) c3726f.f12642a);
            }
        }
        C13586B0 c13586b0 = new C13586B0();
        c13586b0.f47194a = 0L;
        arrayList.add(c13586b0);
        MediaPlayerController mediaPlayerController2 = (MediaPlayerController) c3726f.f12642a;
        if (mediaPlayerController2 != null) {
            mediaPlayerController2.removeListener(c13586b0);
            mediaPlayerController2.addListener(c13586b0);
        }
        this.f48269j = c3726f;
        C9821b c9821b = new C9821b(mediaPlaybackService);
        RecentlyPlayedMediaProvider recentlyPlayedMediaProvider = new RecentlyPlayedMediaProvider(mediaPlaybackService);
        this.f48270k = recentlyPlayedMediaProvider;
        this.f48271l = new BrowserMediaProvider[]{recentlyPlayedMediaProvider, c9821b};
        this.f48272m = new CopyOnWriteArrayList<>();
        this.f48273n = new C0135a();
        C2698f.a aVar = new C2698f.a(0);
        aVar.f8654d = R.drawable.media_action_shuffle_off;
        aVar.f8656f = mediaPlaybackService.getString(R.string.shuffle);
        Bundle bundle = Bundle.EMPTY;
        aVar.m4376d(new C2775r4(MediaSessionConstants.ACTION_SHUFFLE, bundle));
        C2698f c2698fM4373a = aVar.m4373a();
        C2698f.a aVar2 = new C2698f.a(0);
        aVar2.f8654d = R.drawable.media_action_shuffle_on;
        aVar2.f8656f = mediaPlaybackService.getString(R.string.shuffle);
        aVar2.m4376d(new C2775r4(MediaSessionConstants.ACTION_SHUFFLE, bundle));
        List<C2698f> listM14390t = C10076o.m14390t(c2698fM4373a, aVar2.m4373a());
        this.f48274o = listM14390t;
        C2698f.a aVar3 = new C2698f.a(0);
        aVar3.f8654d = R.drawable.snackbar_favorite;
        aVar3.f8656f = mediaPlaybackService.getString(R.string.favorite_button);
        aVar3.m4376d(new C2775r4(MediaSessionConstants.ACTION_FAVORITE, bundle));
        C2698f c2698fM4373a2 = aVar3.m4373a();
        C2698f.a aVar4 = new C2698f.a(0);
        aVar4.f8654d = R.drawable.snackbar_favorite_filled;
        aVar4.f8656f = mediaPlaybackService.getString(R.string.favorite_button);
        aVar4.m4376d(new C2775r4(MediaSessionConstants.ACTION_FAVORITE, bundle));
        List<C2698f> listM14390t2 = C10076o.m14390t(c2698fM4373a2, aVar4.m4373a());
        this.f48275p = listM14390t2;
        C2698f.a aVar5 = new C2698f.a(0);
        aVar5.f8654d = R.drawable.media_action_autoplay_on;
        aVar5.f8656f = mediaPlaybackService.getString(R.string.autoplay);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK_ARG_ENABLED, false);
        Unit unit = Unit.f64582a;
        aVar5.m4376d(new C2775r4(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK, bundle2));
        C2698f c2698fM4373a3 = aVar5.m4373a();
        C2698f.a aVar6 = new C2698f.a(0);
        aVar6.f8654d = R.drawable.media_action_autoplay_off;
        aVar6.f8656f = mediaPlaybackService.getString(R.string.autoplay);
        Bundle bundle3 = new Bundle();
        bundle3.putBoolean(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK_ARG_ENABLED, true);
        aVar6.m4376d(new C2775r4(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK, bundle3));
        List<C2698f> listM14390t3 = C10076o.m14390t(c2698fM4373a3, aVar6.m4373a());
        this.f48276q = listM14390t3;
        C2698f.a aVar7 = new C2698f.a(0);
        aVar7.f8654d = R.drawable.media_action_add_to_library;
        aVar7.f8656f = mediaPlaybackService.getString(R.string.add_to_library);
        aVar7.m4376d(new C2775r4(MediaSessionConstants.ACTION_ADD_TO_LIBRARY, bundle));
        C2698f c2698fM4373a4 = aVar7.m4373a();
        C2698f.a aVar8 = new C2698f.a(0);
        aVar8.f8654d = R.drawable.action_sheet_delete;
        aVar8.f8656f = mediaPlaybackService.getString(R.string.delete_from_library);
        aVar8.m4376d(new C2775r4(MediaSessionConstants.ACTION_REMOVE_FROM_LIBRARY, bundle));
        List<C2698f> listM14390t4 = C10076o.m14390t(c2698fM4373a4, aVar8.m4373a());
        this.f48277r = listM14390t4;
        C2698f.a aVar9 = new C2698f.a(0);
        aVar9.f8654d = R.drawable.media_action_create_station;
        aVar9.f8656f = mediaPlaybackService.getString(R.string.create_station);
        aVar9.m4376d(new C2775r4(MediaSessionConstants.ACTION_CREATE_STATION, bundle));
        List<C2698f> listM568l = C0354c.m568l(aVar9.m4373a());
        this.f48278s = listM568l;
        C2698f.a aVar10 = new C2698f.a(0);
        aVar10.f8654d = R.drawable.media_action_repeat_off;
        aVar10.f8656f = mediaPlaybackService.getString(R.string.repeat);
        aVar10.m4376d(new C2775r4(MediaSessionConstants.ACTION_REPEAT, bundle));
        C2698f c2698fM4373a5 = aVar10.m4373a();
        C2698f.a aVar11 = new C2698f.a(0);
        aVar11.f8654d = R.drawable.media_action_repeat_all_on;
        aVar11.f8656f = mediaPlaybackService.getString(R.string.repeat);
        aVar11.m4376d(new C2775r4(MediaSessionConstants.ACTION_REPEAT, bundle));
        C2698f c2698fM4373a6 = aVar11.m4373a();
        C2698f.a aVar12 = new C2698f.a(0);
        aVar12.f8654d = R.drawable.media_action_repeat_one_on;
        aVar12.f8656f = mediaPlaybackService.getString(R.string.repeat);
        aVar12.m4376d(new C2775r4(MediaSessionConstants.ACTION_REPEAT, bundle));
        List<C2698f> listM14390t5 = C10076o.m14390t(c2698fM4373a5, c2698fM4373a6, aVar12.m4373a());
        this.f48279t = listM14390t5;
        List<List<C2698f>> listM14390t6 = C10076o.m14390t(listM14390t2, listM14390t, listM14390t3, listM14390t4, listM568l, listM14390t5);
        this.f48280u = listM14390t6;
        C2781s4 c2781s4 = C2767q2.c.f9059f;
        c2781s4.getClass();
        HashSet<C2775r4> hashSet = new HashSet(c2781s4.f9110a);
        Iterator<T> it2 = listM14390t6.iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((List) it2.next()).iterator();
            while (it3.hasNext()) {
                C2775r4 c2775r4 = ((C2698f) it3.next()).f8641a;
                if (c2775r4 != null) {
                    hashSet.add(c2775r4);
                }
            }
        }
        for (C2775r4 c2775r5 : hashSet) {
            if (c2775r5.f9097a == 50005) {
                hashSet.remove(c2775r5);
                break;
            }
        }
        this.f48281v = new C2781s4(hashSet);
        C2781s4 c2781s5 = C2767q2.c.f9059f;
        c2781s5.getClass();
        HashSet hashSet2 = new HashSet(c2781s5.f9110a);
        Bundle bundle4 = Bundle.EMPTY;
        hashSet2.add(new C2775r4(MediaSessionConstants.ACTION_PLAY_PROVIDER, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.COMMAND_ADD_QUEUE_ITEMS, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.COMMAND_REMOVE_QUEUE_ITEM, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.COMMAND_MOVE_QUEUE_ITEM, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.ACTION_CLEAR_QUEUE_SECTION, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.EVENT_QUEUE_ITEMS_ADDED, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.EVENT_QUEUE_REPLACE_EXCEPTION, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.COMMAND_SET_PAUSE_REASON, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.COMMAND_SET_RADIO_LIKE_STATE, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.EVENT_WRANGLER_SESSION_CONNECTION_STATUS, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.COMMAND_LYRICS_DISPLAYED, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.COMMAND_SET_TEXT_TRACK, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.EVENT_AUDIO_VARIANT_CHANGED, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.ACTION_CROSSFADE_STATE, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.ACTION_SET_CROSSFADE_DURATION, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION, bundle4));
        hashSet2.add(new C2775r4(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL, bundle4));
        this.f48282w = new C2781s4(hashSet2);
        this.f48283x = C4054H.m6143b();
        C13876p0 c13876p0 = new C13876p0(InterfaceC4046D.a.f13735a);
        Handler handler = this.f48260a;
        int i10 = C4539f.f15384a;
        C4537d c4537d = new C4537d(handler, null, false);
        this.f48284y = c4537d;
        this.f48285z = C4054H.m6142a(c4537d.plus(C1725p.m2943c()).plus(c13876p0));
        this.f48267h.addListener(this.f48270k);
        C13635X.m17273a().m17275c(this.f48267h);
        C10309b.m14778d(mediaPlaybackService.getApplicationContext(), Executors.newSingleThreadExecutor()).mo9666f(new C2748n1(new C5616o1(this, 7)));
    }

    /* JADX INFO: renamed from: a */
    public static final void m17464a(C13834m0 c13834m0) {
        C0135a c0135a = c13834m0.f48273n;
        c0135a.m317d();
        try {
            MusicTokenProvider musicTokenProvider = c13834m0.f48263d;
            C19981l.m26522d(musicTokenProvider);
            c0135a.mo316c(musicTokenProvider.fetchCastBag(false).m32295j(new C1557m(c13834m0), C1434a.f4452e));
        } catch (Exception e10) {
            e10.getMessage();
            C19402T.m25709f(AppPermissionsTypeAdapter.CHROMECAST_APP, null);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m17465i(C13834m0 c13834m0, boolean z10) {
        c13834m0.getClass();
        C4101g.m6221c(c13834m0.f48285z, null, null, new C13884t0(z10, c13834m0, null, -1, 1, null), 3);
    }

    /* JADX INFO: renamed from: b */
    public final void m17466b() {
        if (!C19981l.m26521c(Looper.myLooper(), this.f48260a.getLooper())) {
            throw new IllegalStateException(C1364j.m2297c("Called on wrong thread: ", Thread.currentThread().getName(), ", expected service handler looper").toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m17467c() {
        Integer numM17469e;
        PlayerQueueItem currentItem = this.f48267h.getCurrentItem();
        PlayerMediaItem item = currentItem != null ? currentItem.getItem() : null;
        ArrayList arrayList = new ArrayList();
        boolean zM17470f = m17470f();
        if (item != null && (item.getType() == 1 || item.getType() == 2)) {
            Integer numM17469e2 = m17469e(MediaSessionConstants.METADATA_KEY_LIKE_STATE);
            int iM15110e = MediaLibrary.EnumC10501f.Liked.m15110e();
            List<C2698f> list = this.f48275p;
            if (numM17469e2 != null && numM17469e2.intValue() == iM15110e) {
                arrayList.add(list.get(1));
            } else {
                arrayList.add(list.get(0));
            }
        }
        if (this.f48267h.canSetShuffleMode()) {
            int shuffleMode = this.f48267h.getShuffleMode();
            List<C2698f> list2 = this.f48274o;
            if (shuffleMode == 1) {
                arrayList.add(list2.get(1));
            } else {
                arrayList.add(list2.get(0));
            }
        }
        if (this.f48267h.canSetRepeatMode()) {
            int repeatMode = this.f48267h.getRepeatMode();
            List<C2698f> list3 = this.f48279t;
            if (repeatMode == 0) {
                arrayList.add(list3.get(0));
            } else if (repeatMode == 1) {
                arrayList.add(list3.get(2));
            } else if (repeatMode == 2) {
                arrayList.add(list3.get(1));
            }
        }
        if (this.f48267h.canSetContinuousPlaybackMode()) {
            int continuousPlaybackState = this.f48267h.getContinuousPlaybackState();
            List<C2698f> list4 = this.f48276q;
            if (continuousPlaybackState == 2) {
                arrayList.add(list4.get(0));
            } else {
                arrayList.add(list4.get(1));
            }
        }
        if (item != null && item.getSubscriptionStoreId() != null && item.getType() != 6 && (numM17469e = m17469e(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE)) != null && numM17469e.intValue() == 2) {
            arrayList.add(this.f48277r.get(0));
        }
        if (!zM17470f && item != null && item.getSubscriptionStoreId() != null && !item.hasDynamicMetadata()) {
            arrayList.add(this.f48278s.get(0));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC25705F.a m17468d() {
        boolean zM17470f = m17470f();
        boolean zCanSkipToNextItem = this.f48267h.canSkipToNextItem();
        boolean z10 = this.f48267h.canSkipToPreviousItem() || this.f48267h.canSeek();
        InterfaceC25705F.a.C26306a c26306a = new InterfaceC25705F.a.C26306a();
        c26306a.f88379a.m32152c(InterfaceC25705F.a.C26306a.f88378b);
        c26306a.m32081c(9, zM17470f || !zCanSkipToNextItem);
        c26306a.m32081c(8, zM17470f || !zCanSkipToNextItem);
        c26306a.m32081c(7, zM17470f || !z10);
        c26306a.m32081c(6, zM17470f || !z10);
        c26306a.m32081c(12, zM17470f);
        c26306a.m32081c(11, zM17470f);
        c26306a.m32081c(15, !this.f48267h.canSetRepeatMode());
        c26306a.m32081c(14, !this.f48267h.canSetShuffleMode());
        return c26306a.m32080b();
    }

    /* JADX INFO: renamed from: e */
    public final Integer m17469e(String str) {
        InterfaceC25705F interfaceC25705FM4590c;
        C25744w c25744wMo4100c;
        C25746y c25746y;
        AbstractServiceC2541A1.b bVar = this.f48261b;
        Bundle bundle = (bVar == null || (interfaceC25705FM4590c = bVar.m4590c()) == null || (c25744wMo4100c = interfaceC25705FM4590c.mo4100c()) == null || (c25746y = c25744wMo4100c.f88928d) == null) ? null : c25746y.f89108J;
        if (bundle == null || !bundle.containsKey(str)) {
            return null;
        }
        return Integer.valueOf(bundle.getInt(str));
    }

    /* JADX INFO: renamed from: f */
    public final boolean m17470f() {
        PlayerMediaItem item;
        PlayerQueueItem currentItem = this.f48267h.getCurrentItem();
        if (currentItem == null || (item = currentItem.getItem()) == null) {
            return false;
        }
        return item.isLiveRadio();
    }

    /* JADX INFO: renamed from: g */
    public final void m17471g() {
        m17466b();
        AbstractServiceC2541A1.b bVar = this.f48261b;
        if (bVar != null) {
            InterfaceC25705F.a aVarM17468d = m17468d();
            ArrayList arrayListM17467c = m17467c();
            C2572G2 c2572g2 = bVar.f9044a;
            C6809l0<C2767q2.e> c6809l0Mo4218h = c2572g2.mo4218h();
            C19981l.m26524f(c6809l0Mo4218h, "getConnectedControllers(...)");
            for (C2767q2.e eVar : c6809l0Mo4218h) {
                if (!c2572g2.m4225o(eVar)) {
                    c2572g2.getClass();
                    if (!eVar.f9065a.f10624a.f10625a.equals("com.google.android.projection.gearhead")) {
                        bVar.m4591d(eVar, this.f48282w, aVarM17468d);
                    }
                }
                AbstractC6765E<C2698f> abstractC6765EM9125y = AbstractC6765E.m9125y(arrayListM17467c);
                if (c2572g2.m4225o(eVar)) {
                    C2672a3 c2672a3 = c2572g2.f8175h;
                    c2672a3.f8499w = abstractC6765EM9125y;
                    c2672a3.m4266M();
                    c2672a3.m4267N(c2572g2.f8187t);
                }
                c2572g2.m4215e(eVar, new C2513n(abstractC6765EM9125y, 3));
                bVar.m4591d(eVar, this.f48281v, aVarM17468d);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0120  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m17472h(MediaPlayerController mediaPlayerController, boolean z10, AbstractC18775c abstractC18775c) {
        C13878q0 c13878q0;
        C13834m0 c13834m0;
        boolean z11;
        int i10;
        int i11;
        MediaPlayerController mediaPlayerController2;
        long j10;
        if (abstractC18775c instanceof C13878q0) {
            c13878q0 = (C13878q0) abstractC18775c;
            int i12 = c13878q0.f48338j;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c13878q0.f48338j = i12 - Integer.MIN_VALUE;
            } else {
                c13878q0 = new C13878q0(this, abstractC18775c);
            }
        } else {
            c13878q0 = new C13878q0(this, abstractC18775c);
        }
        Object obj = c13878q0.f48336g;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i13 = c13878q0.f48338j;
        if (i13 == 0) {
            C8541r.m11034b(obj);
            m17466b();
            mediaPlayerController.getClass();
            this.f48267h.setTimedTextOutputHandler(null, null);
            MediaPlayerController mediaPlayerController3 = this.f48267h;
            boolean z12 = mediaPlayerController3 instanceof C7955f;
            int playbackState = mediaPlayerController3.getPlaybackState();
            long currentPosition = this.f48267h.getCurrentPosition();
            C7858c c7858c = C4087Y.f13770a;
            AbstractC4538e abstractC4538e = C6890q.f23247a;
            C13880r0 c13880r0 = new C13880r0(this, null);
            c13878q0.f48330a = this;
            c13878q0.f48331b = mediaPlayerController;
            c13878q0.f48332c = z10;
            c13878q0.f48333d = z12 ? 1 : 0;
            c13878q0.f48334e = playbackState;
            c13878q0.f48335f = currentPosition;
            c13878q0.f48338j = 1;
            if (C4101g.m6224f(abstractC4538e, c13880r0, c13878q0) == enumC18475a) {
                return enumC18475a;
            }
            c13834m0 = this;
            z11 = z10;
            i10 = playbackState;
            i11 = z12 ? 1 : 0;
            mediaPlayerController2 = mediaPlayerController;
            j10 = currentPosition;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = c13878q0.f48335f;
            i10 = c13878q0.f48334e;
            i11 = c13878q0.f48333d;
            z11 = c13878q0.f48332c;
            mediaPlayerController2 = c13878q0.f48331b;
            c13834m0 = c13878q0.f48330a;
            C8541r.m11034b(obj);
        }
        c13834m0.f48267h.stop();
        MediaPlayerController mediaPlayerController4 = c13834m0.f48267h;
        c13834m0.f48267h = mediaPlayerController2;
        C13635X.m17273a().m17275c(c13834m0.f48267h);
        Iterator<c> it = c13834m0.f48272m.iterator();
        while (it.hasNext()) {
            it.next().mo17264d(mediaPlayerController4, c13834m0.f48267h);
        }
        AbstractServiceC2541A1.b bVar = c13834m0.f48261b;
        if (bVar != null) {
            Bundle bundle = new Bundle();
            bundle.putAll(bVar.f9044a.f8167D);
            bundle.putBoolean(MediaSessionConstants.EXTRA_IS_REMOTE_PLAYBACK, c13834m0.f48267h instanceof CastMediaPlayerController);
            bVar.m4592e(bundle);
        }
        C3726f c3726f = c13834m0.f48269j;
        MediaPlayerController mediaPlayerController5 = c13834m0.f48267h;
        c3726f.f12642a = mediaPlayerController5;
        if (mediaPlayerController5 != null) {
            Iterator it2 = ((ArrayList) c3726f.f12643b).iterator();
            while (it2.hasNext()) {
                ((AbstractC13594F0) it2.next()).mo17200a((MediaPlayerController) c3726f.f12642a);
            }
        }
        if ((mediaPlayerController2 instanceof C7955f) || i11 != 0) {
            i10 = 3;
        }
        if (i10 == 0) {
            c13834m0.f48267h.seekToPosition(Math.max(0L, j10));
            c13834m0.f48267h.pause();
        } else if (i10 != 1) {
            if (i10 != 2) {
                C4060K.m6151c(Log.d("m0", "Default called. Old state is " + i10));
            } else {
                c13834m0.f48267h.seekToPosition(Math.max(0L, j10));
                c13834m0.f48267h.pause();
            }
        } else if (z11) {
            c13834m0.f48267h.play();
            c13834m0.f48267h.seekToPosition(Math.max(0L, j10));
        }
        return Unit.f64582a;
    }

    /* JADX INFO: renamed from: j */
    public final void m17473j(Bundle bundle) {
        m17466b();
        AbstractServiceC2541A1.b bVar = this.f48261b;
        if (bVar != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putAll(bVar.f9044a.f8167D);
            bundle2.putBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_PREPEND_TO_QUEUE, this.f48267h.canPrependToPlaybackQueue());
            bundle2.putBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION, this.f48267h.canAddToQueueSection());
            bundle2.putBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_EDIT_QUEUE, this.f48267h.canEditPlaybackQueue());
            bundle2.putBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, this.f48267h.isLiveStream());
            bundle2.putBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_SET_RADIO_LIKE_STATE, this.f48267h.canSetRadioLikeState());
            bundle2.putBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_SET_CONTINUOUS_PLAYBACK, this.f48267h.canSetContinuousPlaybackMode());
            bundle2.putInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_IS_CONTINUOUS_PLAYBACK_ON, this.f48267h.getContinuousPlaybackState());
            bundle2.putInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_MODE, this.f48267h.getVocalAttenuationMode());
            bundle2.putInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE, this.f48267h.getVocalAttenuationState());
            bundle2.putFloat(MediaSessionConstants.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_LEVEL, this.f48267h.getVocalAttenuationLevel());
            bundle2.putBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_HAS_MULTIPLE_CONTAINERS, this.f48267h.getQueueHasMultipleContainers());
            bundle2.putString(MediaSessionConstants.PLAYBACK_STATE_EXTRA_SOURCE_CONTAINER_TITLE, this.f48267h.getSourceContainerTitle());
            bundle2.putInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_NUM_REPEATABLE_TRACKS, this.f48267h.getPlaybackQueueRepeatableItemCount());
            bundle2.putInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_AUDIO_VARIANT, this.f48267h.getAudioVariant());
            PlaybackExtras.putPlaybackFormat(bundle2, this.f48267h.getCurrentPlaybackFormat());
            bundle2.putAll(bundle);
            bVar.m4592e(bundle2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.m0$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends AbstractC10320m {
        public b() {
        }

        @Override // p582ce.AbstractC10320m
        public final void onTransferred(int i10, C10007q sessionState) {
            C19981l.m26525g(sessionState, "sessionState");
            if (i10 == 1) {
                C13834m0.m17465i(C13834m0.this, true);
            }
        }

        @Override // p582ce.AbstractC10320m
        public final void onTransferring(int i10) {
        }

        @Override // p582ce.AbstractC10320m
        public final void onTransferFailed(int i10, int i11) {
        }
    }
}
