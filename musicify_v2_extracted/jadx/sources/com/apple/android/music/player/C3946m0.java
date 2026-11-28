package com.apple.android.music.player;

import J3.C1352n;
import J4.A1;
import J4.C1373a3;
import J4.C1394f;
import J4.C1436n1;
import J4.C1452q2;
import J4.G2;
import J4.r4;
import J4.s4;
import Nj.C1699g;
import S.o1;
import Uj.C2505d;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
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
import com.apple.android.music.utils.C4177u0;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import kotlin.Unit;
import p031b7.C3064b;
import p038be.C3128q;
import p060ce.AbstractC3209i;
import p060ce.AbstractC3213m;
import p060ce.C3202b;
import p060ce.C3205e;
import p060ce.InterfaceC3211k;
import p509z3.C7059w;

/* JADX INFO: renamed from: com.apple.android.music.player.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3946m0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final /* synthetic */ int f46984A = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f46985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A1.b f46986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C4177u0 f46987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MusicTokenProvider f46988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C3202b f46989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f46990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f46991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public MediaPlayerController f46992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Y9.f f46993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Mf.f f46994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RecentlyPlayedMediaProvider f46995k;
    public final BrowserMediaProvider[] l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArrayList<c> f46996m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Ah.a f46997n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List<C1394f> f46998o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final List<C1394f> f46999p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List<C1394f> f47000q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List<C1394f> f47001r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List<C1394f> f47002s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List<C1394f> f47003t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final List<List<C1394f>> f47004u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final s4 f47005v;
    public final s4 w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C2505d f47006x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Oj.d f47007y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C2505d f47008z;

    /* JADX INFO: renamed from: com.apple.android.music.player.m0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC3211k<C3205e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f47009a = a.class.getSimpleName();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f47010b;

        public a() {
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionEnded(AbstractC3209i abstractC3209i, int i10) {
            C3205e castSession = (C3205e) abstractC3209i;
            kotlin.jvm.internal.l.g(castSession, "castSession");
            C3946m0 c3946m0 = C3946m0.this;
            C1699g.c(c3946m0.f47008z, null, null, new C3938i0(this, c3946m0, null), 3);
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionEnding(AbstractC3209i abstractC3209i) {
            C3205e castSession = (C3205e) abstractC3209i;
            kotlin.jvm.internal.l.g(castSession, "castSession");
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionResumeFailed(AbstractC3209i abstractC3209i, int i10) {
            C3205e castSession = (C3205e) abstractC3209i;
            kotlin.jvm.internal.l.g(castSession, "castSession");
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionResumed(AbstractC3209i abstractC3209i, boolean z10) {
            C3205e castSession = (C3205e) abstractC3209i;
            kotlin.jvm.internal.l.g(castSession, "castSession");
            C3946m0 c3946m0 = C3946m0.this;
            C1699g.c(c3946m0.f47008z, null, null, new C3940j0(this, c3946m0, null), 3);
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionResuming(AbstractC3209i abstractC3209i, String s10) {
            C3205e castSession = (C3205e) abstractC3209i;
            kotlin.jvm.internal.l.g(castSession, "castSession");
            kotlin.jvm.internal.l.g(s10, "s");
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionStartFailed(AbstractC3209i abstractC3209i, int i10) {
            C3205e castSession = (C3205e) abstractC3209i;
            kotlin.jvm.internal.l.g(castSession, "castSession");
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionStarted(AbstractC3209i abstractC3209i, String s10) {
            C3205e castSession = (C3205e) abstractC3209i;
            kotlin.jvm.internal.l.g(castSession, "castSession");
            kotlin.jvm.internal.l.g(s10, "s");
            CastDevice castDeviceJ = castSession.j();
            String str = castDeviceJ != null ? castDeviceJ.f52752d : null;
            C3946m0 c3946m0 = C3946m0.this;
            C1699g.c(c3946m0.f47008z, null, null, new C3942k0(c3946m0, str, null), 3);
            C3946m0.a(c3946m0);
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionStarting(AbstractC3209i abstractC3209i) {
            C3205e castSession = (C3205e) abstractC3209i;
            kotlin.jvm.internal.l.g(castSession, "castSession");
        }

        @Override // p060ce.InterfaceC3211k
        public final void onSessionSuspended(AbstractC3209i abstractC3209i, int i10) {
            C3205e castSession = (C3205e) abstractC3209i;
            kotlin.jvm.internal.l.g(castSession, "castSession");
            C3946m0 c3946m0 = C3946m0.this;
            C1699g.c(c3946m0.f47008z, null, null, new C3944l0(this, c3946m0, null), 3);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.m0$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void d(MediaPlayerController mediaPlayerController, MediaPlayerController mediaPlayerController2);

        void g(Y9.f fVar);
    }

    public C3946m0(MediaPlaybackService mediaPlaybackService, Handler serviceHandler) {
        kotlin.jvm.internal.l.g(serviceHandler, "serviceHandler");
        this.f46985a = serviceHandler;
        this.f46987c = new C4177u0(mediaPlaybackService);
        this.f46988d = new MusicTokenProvider();
        MediaPlayerController mediaPlayerControllerCreateLocalController = MediaPlayerControllerFactory.createLocalController(serviceHandler);
        kotlin.jvm.internal.l.f(mediaPlayerControllerCreateLocalController, "createLocalController(...)");
        this.f46992h = mediaPlayerControllerCreateLocalController;
        Mf.f fVar = new Mf.f();
        ArrayList arrayList = new ArrayList();
        fVar.f12490b = arrayList;
        MediaPlayerController mediaPlayerController = this.f46992h;
        fVar.f12489a = mediaPlayerController;
        if (mediaPlayerController != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((F0) it.next()).a((MediaPlayerController) fVar.f12489a);
            }
        }
        B0 b10 = new B0();
        b10.f45930a = 0L;
        arrayList.add(b10);
        MediaPlayerController mediaPlayerController2 = (MediaPlayerController) fVar.f12489a;
        if (mediaPlayerController2 != null) {
            mediaPlayerController2.removeListener(b10);
            mediaPlayerController2.addListener(b10);
        }
        this.f46994j = fVar;
        C3064b c3064b = new C3064b(mediaPlaybackService);
        RecentlyPlayedMediaProvider recentlyPlayedMediaProvider = new RecentlyPlayedMediaProvider(mediaPlaybackService);
        this.f46995k = recentlyPlayedMediaProvider;
        this.l = new BrowserMediaProvider[]{recentlyPlayedMediaProvider, c3064b};
        this.f46996m = new CopyOnWriteArrayList<>();
        this.f46997n = new Ah.a();
        C1394f.a aVar = new C1394f.a(0);
        aVar.f8556d = R.drawable.media_action_shuffle_off;
        aVar.f8558f = mediaPlaybackService.getString(R.string.shuffle);
        Bundle bundle = Bundle.EMPTY;
        aVar.d(new r4(MediaSessionConstants.ACTION_SHUFFLE, bundle));
        C1394f c1394fA = aVar.a();
        C1394f.a aVar2 = new C1394f.a(0);
        aVar2.f8556d = R.drawable.media_action_shuffle_on;
        aVar2.f8558f = mediaPlaybackService.getString(R.string.shuffle);
        aVar2.d(new r4(MediaSessionConstants.ACTION_SHUFFLE, bundle));
        List<C1394f> listT = p042bi.o.t(c1394fA, aVar2.a());
        this.f46998o = listT;
        C1394f.a aVar3 = new C1394f.a(0);
        aVar3.f8556d = R.drawable.snackbar_favorite;
        aVar3.f8558f = mediaPlaybackService.getString(R.string.favorite_button);
        aVar3.d(new r4(MediaSessionConstants.ACTION_FAVORITE, bundle));
        C1394f c1394fA2 = aVar3.a();
        C1394f.a aVar4 = new C1394f.a(0);
        aVar4.f8556d = R.drawable.snackbar_favorite_filled;
        aVar4.f8558f = mediaPlaybackService.getString(R.string.favorite_button);
        aVar4.d(new r4(MediaSessionConstants.ACTION_FAVORITE, bundle));
        List<C1394f> listT2 = p042bi.o.t(c1394fA2, aVar4.a());
        this.f46999p = listT2;
        C1394f.a aVar5 = new C1394f.a(0);
        aVar5.f8556d = R.drawable.media_action_autoplay_on;
        aVar5.f8558f = mediaPlaybackService.getString(R.string.autoplay);
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK_ARG_ENABLED, false);
        Unit unit = Unit.f62964a;
        aVar5.d(new r4(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK, bundle2));
        C1394f c1394fA3 = aVar5.a();
        C1394f.a aVar6 = new C1394f.a(0);
        aVar6.f8556d = R.drawable.media_action_autoplay_off;
        aVar6.f8558f = mediaPlaybackService.getString(R.string.autoplay);
        Bundle bundle3 = new Bundle();
        bundle3.putBoolean(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK_ARG_ENABLED, true);
        aVar6.d(new r4(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK, bundle3));
        List<C1394f> listT3 = p042bi.o.t(c1394fA3, aVar6.a());
        this.f47000q = listT3;
        C1394f.a aVar7 = new C1394f.a(0);
        aVar7.f8556d = R.drawable.media_action_add_to_library;
        aVar7.f8558f = mediaPlaybackService.getString(R.string.add_to_library);
        aVar7.d(new r4(MediaSessionConstants.ACTION_ADD_TO_LIBRARY, bundle));
        C1394f c1394fA4 = aVar7.a();
        C1394f.a aVar8 = new C1394f.a(0);
        aVar8.f8556d = R.drawable.action_sheet_delete;
        aVar8.f8558f = mediaPlaybackService.getString(R.string.delete_from_library);
        aVar8.d(new r4(MediaSessionConstants.ACTION_REMOVE_FROM_LIBRARY, bundle));
        List<C1394f> listT4 = p042bi.o.t(c1394fA4, aVar8.a());
        this.f47001r = listT4;
        C1394f.a aVar9 = new C1394f.a(0);
        aVar9.f8556d = R.drawable.media_action_create_station;
        aVar9.f8558f = mediaPlaybackService.getString(R.string.create_station);
        aVar9.d(new r4(MediaSessionConstants.ACTION_CREATE_STATION, bundle));
        List<C1394f> listL = Bd.c.l(aVar9.a());
        this.f47002s = listL;
        C1394f.a aVar10 = new C1394f.a(0);
        aVar10.f8556d = R.drawable.media_action_repeat_off;
        aVar10.f8558f = mediaPlaybackService.getString(R.string.repeat);
        aVar10.d(new r4(MediaSessionConstants.ACTION_REPEAT, bundle));
        C1394f c1394fA5 = aVar10.a();
        C1394f.a aVar11 = new C1394f.a(0);
        aVar11.f8556d = R.drawable.media_action_repeat_all_on;
        aVar11.f8558f = mediaPlaybackService.getString(R.string.repeat);
        aVar11.d(new r4(MediaSessionConstants.ACTION_REPEAT, bundle));
        C1394f c1394fA6 = aVar11.a();
        C1394f.a aVar12 = new C1394f.a(0);
        aVar12.f8556d = R.drawable.media_action_repeat_one_on;
        aVar12.f8558f = mediaPlaybackService.getString(R.string.repeat);
        aVar12.d(new r4(MediaSessionConstants.ACTION_REPEAT, bundle));
        List<C1394f> listT5 = p042bi.o.t(c1394fA5, c1394fA6, aVar12.a());
        this.f47003t = listT5;
        List<List<C1394f>> listT6 = p042bi.o.t(listT2, listT, listT3, listT4, listL, listT5);
        this.f47004u = listT6;
        s4 s4Var = C1452q2.c.f8951f;
        s4Var.getClass();
        HashSet<r4> hashSet = new HashSet(s4Var.f9002a);
        Iterator<T> it2 = listT6.iterator();
        while (it2.hasNext()) {
            Iterator it3 = ((List) it2.next()).iterator();
            while (it3.hasNext()) {
                r4 r4Var = ((C1394f) it3.next()).f8543a;
                if (r4Var != null) {
                    hashSet.add(r4Var);
                }
            }
        }
        for (r4 r4Var2 : hashSet) {
            if (r4Var2.f8989a == 50005) {
                hashSet.remove(r4Var2);
                break;
            }
        }
        this.f47005v = new s4(hashSet);
        s4 s4Var2 = C1452q2.c.f8951f;
        s4Var2.getClass();
        HashSet hashSet2 = new HashSet(s4Var2.f9002a);
        Bundle bundle4 = Bundle.EMPTY;
        hashSet2.add(new r4(MediaSessionConstants.ACTION_PLAY_PROVIDER, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.ACTION_ENABLE_CONTINUOUS_PLAYBACK, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.COMMAND_ADD_QUEUE_ITEMS, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.COMMAND_REMOVE_QUEUE_ITEM, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.COMMAND_MOVE_QUEUE_ITEM, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.ACTION_CLEAR_QUEUE_SECTION, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.EVENT_QUEUE_ITEMS_ADDED, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.EVENT_QUEUE_REPLACE_EXCEPTION, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.COMMAND_SET_PAUSE_REASON, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.COMMAND_SET_RADIO_LIKE_STATE, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.EVENT_WRANGLER_SESSION_CONNECTION_STATUS, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.COMMAND_LYRICS_DISPLAYED, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.COMMAND_SET_TEXT_TRACK, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.EVENT_AUDIO_VARIANT_CHANGED, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.ACTION_CROSSFADE_STATE, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.ACTION_SET_CROSSFADE_DURATION, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION, bundle4));
        hashSet2.add(new r4(MediaSessionConstants.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL, bundle4));
        this.w = new s4(hashSet2);
        this.f47006x = Nj.H.b();
        C3960p0 c3960p0 = new C3960p0(Nj.D.a.f13561a);
        Handler handler = this.f46985a;
        int i10 = Oj.f.f15195a;
        Oj.d dVar = new Oj.d(handler, null, false);
        this.f47007y = dVar;
        this.f47008z = Nj.H.a(dVar.plus(Gj.p.c()).plus(c3960p0));
        this.f46992h.addListener(this.f46995k);
        X.a().c(this.f46992h);
        C3202b.d(mediaPlaybackService.getApplicationContext(), Executors.newSingleThreadExecutor()).f(new C1436n1(new o1(this, 7)));
    }

    public static final void a(C3946m0 c3946m0) {
        Ah.a aVar = c3946m0.f46997n;
        aVar.d();
        try {
            MusicTokenProvider musicTokenProvider = c3946m0.f46988d;
            kotlin.jvm.internal.l.d(musicTokenProvider);
            aVar.c(musicTokenProvider.fetchCastBag(false).j(new G5.m(c3946m0), Fh.a.f4432e));
        } catch (Exception e10) {
            e10.getMessage();
            p202ja.T.f(AppPermissionsTypeAdapter.CHROMECAST_APP, null);
        }
    }

    public static void i(C3946m0 c3946m0, boolean z10) {
        c3946m0.getClass();
        C1699g.c(c3946m0.f47008z, null, null, new C3967t0(z10, c3946m0, null, -1, 1, null), 3);
    }

    public final void b() {
        if (!kotlin.jvm.internal.l.c(Looper.myLooper(), this.f46985a.getLooper())) {
            throw new IllegalStateException(F9.j.c("Called on wrong thread: ", Thread.currentThread().getName(), ", expected service handler looper").toString());
        }
    }

    public final ArrayList c() {
        Integer numE;
        PlayerQueueItem currentItem = this.f46992h.getCurrentItem();
        PlayerMediaItem item = currentItem != null ? currentItem.getItem() : null;
        ArrayList arrayList = new ArrayList();
        boolean zF = f();
        if (item != null && (item.getType() == 1 || item.getType() == 2)) {
            Integer numE2 = e(MediaSessionConstants.METADATA_KEY_LIKE_STATE);
            int iE = MediaLibrary.f.Liked.e();
            List<C1394f> list = this.f46999p;
            if (numE2 != null && numE2.intValue() == iE) {
                arrayList.add(list.get(1));
            } else {
                arrayList.add(list.get(0));
            }
        }
        if (this.f46992h.canSetShuffleMode()) {
            int shuffleMode = this.f46992h.getShuffleMode();
            List<C1394f> list2 = this.f46998o;
            if (shuffleMode == 1) {
                arrayList.add(list2.get(1));
            } else {
                arrayList.add(list2.get(0));
            }
        }
        if (this.f46992h.canSetRepeatMode()) {
            int repeatMode = this.f46992h.getRepeatMode();
            List<C1394f> list3 = this.f47003t;
            if (repeatMode == 0) {
                arrayList.add(list3.get(0));
            } else if (repeatMode == 1) {
                arrayList.add(list3.get(2));
            } else if (repeatMode == 2) {
                arrayList.add(list3.get(1));
            }
        }
        if (this.f46992h.canSetContinuousPlaybackMode()) {
            int continuousPlaybackState = this.f46992h.getContinuousPlaybackState();
            List<C1394f> list4 = this.f47000q;
            if (continuousPlaybackState == 2) {
                arrayList.add(list4.get(0));
            } else {
                arrayList.add(list4.get(1));
            }
        }
        if (item != null && item.getSubscriptionStoreId() != null && item.getType() != 6 && (numE = e(MediaSessionConstants.METADATA_KEY_LIBRARY_STATE)) != null && numE.intValue() == 2) {
            arrayList.add(this.f47001r.get(0));
        }
        if (!zF && item != null && item.getSubscriptionStoreId() != null && !item.hasDynamicMetadata()) {
            arrayList.add(this.f47002s.get(0));
        }
        return arrayList;
    }

    public final z3.F.a d() {
        boolean zF = f();
        boolean zCanSkipToNextItem = this.f46992h.canSkipToNextItem();
        boolean z10 = this.f46992h.canSkipToPreviousItem() || this.f46992h.canSeek();
        z3.F.a.C0915a c0915a = new z3.F.a.C0915a();
        c0915a.f86461a.c(z3.F.a.C0915a.f86460b);
        c0915a.c(9, zF || !zCanSkipToNextItem);
        c0915a.c(8, zF || !zCanSkipToNextItem);
        c0915a.c(7, zF || !z10);
        c0915a.c(6, zF || !z10);
        c0915a.c(12, zF);
        c0915a.c(11, zF);
        c0915a.c(15, !this.f46992h.canSetRepeatMode());
        c0915a.c(14, !this.f46992h.canSetShuffleMode());
        return c0915a.b();
    }

    public final Integer e(String str) {
        p509z3.F fC;
        C7059w c7059wC;
        p509z3.y yVar;
        A1.b bVar = this.f46986b;
        Bundle bundle = (bVar == null || (fC = bVar.c()) == null || (c7059wC = fC.c()) == null || (yVar = c7059wC.f86992d) == null) ? null : yVar.f87167J;
        if (bundle == null || !bundle.containsKey(str)) {
            return null;
        }
        return Integer.valueOf(bundle.getInt(str));
    }

    public final boolean f() {
        PlayerMediaItem item;
        PlayerQueueItem currentItem = this.f46992h.getCurrentItem();
        if (currentItem == null || (item = currentItem.getItem()) == null) {
            return false;
        }
        return item.isLiveRadio();
    }

    public final void g() {
        b();
        A1.b bVar = this.f46986b;
        if (bVar != null) {
            z3.F.a aVarD = d();
            ArrayList arrayListC = c();
            G2 g10 = bVar.f8937a;
            Uf.l0<C1452q2.e> l0VarH = g10.h();
            kotlin.jvm.internal.l.f(l0VarH, "getConnectedControllers(...)");
            for (C1452q2.e eVar : l0VarH) {
                if (!g10.o(eVar)) {
                    g10.getClass();
                    if (!eVar.f8957a.f10503a.f10504a.equals("com.google.android.projection.gearhead")) {
                        bVar.d(eVar, this.w, aVarD);
                    }
                }
                Uf.E<C1394f> eY = Uf.E.y(arrayListC);
                if (g10.o(eVar)) {
                    C1373a3 c1373a3 = g10.f8084h;
                    c1373a3.w = eY;
                    c1373a3.M();
                    c1373a3.N(g10.f8095t);
                }
                g10.e(eVar, new C1352n(eY, 3));
                bVar.d(eVar, this.f47005v, aVarD);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0120  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(MediaPlayerController mediaPlayerController, boolean z10, p150gi.c cVar) {
        C3962q0 c3962q0;
        C3946m0 c3946m0;
        boolean z11;
        int i10;
        int i11;
        MediaPlayerController mediaPlayerController2;
        long j10;
        if (cVar instanceof C3962q0) {
            c3962q0 = (C3962q0) cVar;
            int i12 = c3962q0.f47060j;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c3962q0.f47060j = i12 - Integer.MIN_VALUE;
            } else {
                c3962q0 = new C3962q0(this, cVar);
            }
        } else {
            c3962q0 = new C3962q0(this, cVar);
        }
        Object obj = c3962q0.f47058g;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i13 = c3962q0.f47060j;
        if (i13 == 0) {
            p020ai.r.b(obj);
            b();
            mediaPlayerController.getClass();
            this.f46992h.setTimedTextOutputHandler(null, null);
            MediaPlayerController mediaPlayerController3 = this.f46992h;
            boolean z12 = mediaPlayerController3 instanceof Y9.f;
            int playbackState = mediaPlayerController3.getPlaybackState();
            long currentPosition = this.f46992h.getCurrentPosition();
            Xj.c cVar2 = Nj.Y.f13596a;
            Oj.e eVar = Uj.q.f22955a;
            C3963r0 c3963r0 = new C3963r0(this, null);
            c3962q0.f47052a = this;
            c3962q0.f47053b = mediaPlayerController;
            c3962q0.f47054c = z10;
            c3962q0.f47055d = z12 ? 1 : 0;
            c3962q0.f47056e = playbackState;
            c3962q0.f47057f = currentPosition;
            c3962q0.f47060j = 1;
            if (C1699g.f(eVar, c3963r0, c3962q0) == aVar) {
                return aVar;
            }
            c3946m0 = this;
            z11 = z10;
            i10 = playbackState;
            i11 = z12 ? 1 : 0;
            mediaPlayerController2 = mediaPlayerController;
            j10 = currentPosition;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j10 = c3962q0.f47057f;
            i10 = c3962q0.f47056e;
            i11 = c3962q0.f47055d;
            z11 = c3962q0.f47054c;
            mediaPlayerController2 = c3962q0.f47053b;
            c3946m0 = c3962q0.f47052a;
            p020ai.r.b(obj);
        }
        c3946m0.f46992h.stop();
        MediaPlayerController mediaPlayerController4 = c3946m0.f46992h;
        c3946m0.f46992h = mediaPlayerController2;
        X.a().c(c3946m0.f46992h);
        Iterator<c> it = c3946m0.f46996m.iterator();
        while (it.hasNext()) {
            it.next().d(mediaPlayerController4, c3946m0.f46992h);
        }
        A1.b bVar = c3946m0.f46986b;
        if (bVar != null) {
            Bundle bundle = new Bundle();
            bundle.putAll(bVar.f8937a.f8076D);
            bundle.putBoolean(MediaSessionConstants.EXTRA_IS_REMOTE_PLAYBACK, c3946m0.f46992h instanceof CastMediaPlayerController);
            bVar.e(bundle);
        }
        Mf.f fVar = c3946m0.f46994j;
        MediaPlayerController mediaPlayerController5 = c3946m0.f46992h;
        fVar.f12489a = mediaPlayerController5;
        if (mediaPlayerController5 != null) {
            Iterator it2 = ((ArrayList) fVar.f12490b).iterator();
            while (it2.hasNext()) {
                ((F0) it2.next()).a((MediaPlayerController) fVar.f12489a);
            }
        }
        if ((mediaPlayerController2 instanceof Y9.f) || i11 != 0) {
            i10 = 3;
        }
        if (i10 == 0) {
            c3946m0.f46992h.seekToPosition(Math.max(0L, j10));
            c3946m0.f46992h.pause();
        } else if (i10 != 1) {
            if (i10 != 2) {
                Nj.K.c(Log.d("m0", "Default called. Old state is " + i10));
            } else {
                c3946m0.f46992h.seekToPosition(Math.max(0L, j10));
                c3946m0.f46992h.pause();
            }
        } else if (z11) {
            c3946m0.f46992h.play();
            c3946m0.f46992h.seekToPosition(Math.max(0L, j10));
        }
        return Unit.f62964a;
    }

    public final void j(Bundle bundle) {
        b();
        A1.b bVar = this.f46986b;
        if (bVar != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putAll(bVar.f8937a.f8076D);
            bundle2.putBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_PREPEND_TO_QUEUE, this.f46992h.canPrependToPlaybackQueue());
            bundle2.putBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_ADD_TO_QUEUE_SECTION, this.f46992h.canAddToQueueSection());
            bundle2.putBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_EDIT_QUEUE, this.f46992h.canEditPlaybackQueue());
            bundle2.putBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, this.f46992h.isLiveStream());
            bundle2.putBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_SET_RADIO_LIKE_STATE, this.f46992h.canSetRadioLikeState());
            bundle2.putBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_SET_CONTINUOUS_PLAYBACK, this.f46992h.canSetContinuousPlaybackMode());
            bundle2.putInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_IS_CONTINUOUS_PLAYBACK_ON, this.f46992h.getContinuousPlaybackState());
            bundle2.putInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_MODE, this.f46992h.getVocalAttenuationMode());
            bundle2.putInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE, this.f46992h.getVocalAttenuationState());
            bundle2.putFloat(MediaSessionConstants.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_LEVEL, this.f46992h.getVocalAttenuationLevel());
            bundle2.putBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_HAS_MULTIPLE_CONTAINERS, this.f46992h.getQueueHasMultipleContainers());
            bundle2.putString(MediaSessionConstants.PLAYBACK_STATE_EXTRA_SOURCE_CONTAINER_TITLE, this.f46992h.getSourceContainerTitle());
            bundle2.putInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_NUM_REPEATABLE_TRACKS, this.f46992h.getPlaybackQueueRepeatableItemCount());
            bundle2.putInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_AUDIO_VARIANT, this.f46992h.getAudioVariant());
            PlaybackExtras.putPlaybackFormat(bundle2, this.f46992h.getCurrentPlaybackFormat());
            bundle2.putAll(bundle);
            bVar.e(bundle2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.m0$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b extends AbstractC3213m {
        public b() {
        }

        @Override // p060ce.AbstractC3213m
        public final void onTransferred(int i10, C3128q sessionState) {
            kotlin.jvm.internal.l.g(sessionState, "sessionState");
            if (i10 == 1) {
                C3946m0.i(C3946m0.this, true);
            }
        }

        @Override // p060ce.AbstractC3213m
        public final void onTransferring(int i10) {
        }

        @Override // p060ce.AbstractC3213m
        public final void onTransferFailed(int i10, int i11) {
        }
    }
}
