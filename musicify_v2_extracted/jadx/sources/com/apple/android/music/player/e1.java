package com.apple.android.music.player;

import C9.C1012e;
import J4.C1483x;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.C2853a;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.actionsheet.ReactionsViewModel;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.model.Show;
import com.apple.android.music.model.Song;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.storeapi.model.AccountFlags;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.Objects;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e1 extends com.apple.android.music.common.r implements ia.a.c {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final /* synthetic */ int f46398i0 = 0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public BottomSheetBehavior f46399T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public RecyclerView f46400U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Y0 f46401V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public androidx.recyclerview.widget.p f46402W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f46403X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public com.apple.android.music.player.fragment.Q f46404Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public Runnable f46405Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f46406a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f46407b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f46408c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public PlayerMainFragment.l f46409d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f46410e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f46411f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public ReactionsViewModel f46412g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f46413h0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f46414a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ArrayList f46415b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ View f46416c;

        public a(Runnable runnable, ArrayList arrayList, View view) {
            this.f46414a = runnable;
            this.f46415b = arrayList;
            this.f46416c = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f46414a.run();
            e1.this.a0((CollectionItemView) this.f46415b.get(0), this.f46416c, 0, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f46418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f46419b;

        public b(ArrayList arrayList, View view) {
            this.f46418a = arrayList;
            this.f46419b = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            e1.this.a0((CollectionItemView) this.f46418a.get(0), this.f46419b, 0, null);
        }
    }

    public e1(Context context, Y0 y10) {
        super(context, null);
        this.f46408c0 = false;
        this.f46413h0 = false;
        this.f46400U = null;
        this.f46401V = y10;
    }

    public static void I0(View view, Y0 y10) {
        String string;
        int i10 = y10.f46293H;
        boolean z10 = y10.f46295M || !y10.f46315y;
        int i11 = (i10 != 1 || z10) ? R.drawable.ic_nowplaying_repeat : R.drawable.ic_nowplaying_repeatone;
        if (view instanceof ImageView) {
            ((ImageView) view).setImageResource(i11);
        }
        view.setActivated(!z10);
        view.setSelected(i10 != 0);
        view.setEnabled(!z10);
        if (z10) {
            string = view.getResources().getString(R.string.disabled);
        } else if (i10 == 0) {
            string = view.getResources().getString(R.string.off);
        } else if (i10 == 1) {
            string = view.getResources().getString(R.string.repeat_once);
        } else {
            string = i10 == 2 ? view.getResources().getString(R.string.repeat_all) : "";
        }
        view.setContentDescription(view.getResources().getString(R.string.repeat) + " " + string);
    }

    public static void J0(View view, Y0 y10) {
        String string;
        boolean z10 = y10.f46314x;
        boolean z11 = y10.f46295M || !y10.l;
        view.setActivated(!z11);
        view.setSelected(z10);
        view.setEnabled(!z11);
        if (view instanceof ImageView) {
            ((ImageView) view).setImageResource(R.drawable.ic_nowplaying_shuffle);
        }
        if (z11) {
            string = view.getResources().getString(R.string.disabled);
        } else {
            string = z10 ? view.getResources().getString(R.string.on) : view.getResources().getString(R.string.off);
        }
        view.setContentDescription(view.getResources().getString(R.string.shuffle) + " " + string);
    }

    public static void K0(Context context, Bundle bundle) {
        PlayerMainFragment playerMainFragmentQ1;
        if (context instanceof PlayerActivity) {
            PlayerMainFragment playerMainFragmentZ0 = ((PlayerActivity) context).Z0();
            if (playerMainFragmentZ0 != null) {
                playerMainFragmentZ0.s1(PlayerMainFragment.l.LYRICS, bundle);
                return;
            }
            return;
        }
        MusicContentFragment musicContentFragmentX0 = x0(context);
        if (musicContentFragmentX0 == null || (playerMainFragmentQ1 = musicContentFragmentX0.q1()) == null) {
            return;
        }
        playerMainFragmentQ1.s1(PlayerMainFragment.l.LYRICS, bundle);
    }

    public static void L0(Context context) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(com.apple.android.music.utils.G.f51115m, true);
        K0(context, bundle);
    }

    public static void M0(Context context) {
        PlayerMainFragment playerMainFragmentQ1;
        Bundle bundle = new Bundle();
        bundle.putBoolean(com.apple.android.music.utils.G.f51116n, true);
        if (context instanceof PlayerActivity) {
            PlayerMainFragment playerMainFragmentZ0 = ((PlayerActivity) context).Z0();
            if (playerMainFragmentZ0 != null) {
                playerMainFragmentZ0.s1(PlayerMainFragment.l.QUEUE, bundle);
                return;
            }
            return;
        }
        MusicContentFragment musicContentFragmentX0 = x0(context);
        if (musicContentFragmentX0 == null || (playerMainFragmentQ1 = musicContentFragmentX0.q1()) == null) {
            return;
        }
        playerMainFragmentQ1.s1(PlayerMainFragment.l.QUEUE, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    public static boolean N0(int i10, BaseContentItem baseContentItem, Y0 y10) {
        boolean z10;
        int contentType = baseContentItem != null ? baseContentItem.getContentType() : 0;
        boolean z11 = y10 != null ? y10.f46304a : false;
        int i11 = y10 != null ? y10.f46306c : 0;
        if (baseContentItem != null) {
            baseContentItem.getNameRaw();
            baseContentItem.getContentType();
            if (baseContentItem instanceof RadioStation) {
                RadioStation radioStation = (RadioStation) baseContentItem;
                if (radioStation.getStreamType() == RadioStation.StreamType.Other) {
                    radioStation.isLiveRadio();
                    Objects.toString(radioStation.getStreamType());
                    z10 = true;
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return i10 == 3 || i10 == 4 || (i10 == 6 && i11 > 300) || ((i10 == 5 && i11 > 300) || (contentType == 9 && !z11 && i11 > 300 && !z10));
    }

    public static void w0(ImageView imageView, boolean z10, int i10) {
        int i11;
        int i12;
        if (i10 == 0) {
            return;
        }
        if (i10 != 1) {
            i11 = R.drawable.ic_nowplaying_mp_play;
            i12 = R.string.play_button;
        } else if (z10) {
            i11 = R.drawable.ic_nowplaying_mp_stop;
            i12 = R.string.stop_button;
        } else {
            i11 = R.drawable.ic_nowplaying_mp_pause;
            i12 = R.string.pause_button;
        }
        imageView.setImageDrawable(imageView.getContext().getDrawable(i11));
        imageView.setContentDescription(imageView.getResources().getString(i12));
    }

    public static MusicContentFragment x0(Context context) {
        ComponentCallbacksC2867o componentCallbacksC2867oD;
        if (!(context instanceof MainActivity) || (componentCallbacksC2867oD = ((MainActivity) context).M().D(R.id.nav_host_fragment_activity_main)) == null) {
            return null;
        }
        ComponentCallbacksC2867o componentCallbacksC2867o = componentCallbacksC2867oD.getChildFragmentManager().f30903y;
        if (componentCallbacksC2867o instanceof MusicContentFragment) {
            return (MusicContentFragment) componentCallbacksC2867o;
        }
        return null;
    }

    public static String y0(PlaybackItem playbackItem) {
        if (playbackItem == null) {
            return null;
        }
        if (playbackItem.getContentType() == 1 && ((Song) playbackItem).isShowComposer()) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getResources().getString(R.string.classical_subtitle__by_composer_artist, playbackItem.getDescription(), playbackItem.getSubTitle());
        }
        if (playbackItem.getContentType() != 9 || playbackItem.getNowPlayingSubtitle() == null) {
            return playbackItem.getNowPlayingSubtitle();
        }
        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.a().getResources().getString(R.string.radio_provider_name_format, playbackItem.getNowPlayingSubtitle());
    }

    public final void A0(Context context, CollectionItemView collectionItemView) {
        if (com.apple.android.medialibrary.library.a.d0() == null || !((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).isReady()) {
            com.apple.android.music.common.r.u0(I());
            return;
        }
        if (!(context instanceof ActivityC2871t) || collectionItemView == null) {
            return;
        }
        if (collectionItemView.getLikeState() == 2) {
            collectionItemView.getTitle();
            collectionItemView.getId();
            com.apple.android.music.metrics.b.S(context, C1012e.i(collectionItemView), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
            F9.o.v((BaseContentItem) collectionItemView, MediaLibrary.f.a(1), 1, true);
            return;
        }
        com.apple.android.music.metrics.b.A(context, C1012e.i(collectionItemView), com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
        collectionItemView.getTitle();
        collectionItemView.getId();
        F9.o.v((BaseContentItem) collectionItemView, MediaLibrary.f.a(2), 2, true);
    }

    public final void B0(Context context, CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        if (context instanceof ActivityC2871t) {
            ActivityC2871t activityC2871t = (ActivityC2871t) context;
            if (collectionItemView != null) {
                U(activityC2871t, collectionItemView, collectionItemView2, -1, false, null);
                if (context instanceof PlayerActivity) {
                    com.apple.android.music.metrics.b.v(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "showContextMenu", N(collectionItemView, 0, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, null, null, null));
                }
            }
        }
    }

    public final void C0(CollectionItemView collectionItemView) {
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            this.f46408c0 = false;
            if (N0(this.f46406a0, this.f41702j, this.f46401V)) {
                mediaBrowser.seekTo(Math.min(this.f46407b0 + 30000, ((long) this.f46401V.f46306c) * 1000));
            } else {
                mediaBrowser.y();
            }
            if (collectionItemView != null) {
                com.apple.android.music.metrics.b.t(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SKIP, collectionItemView.getId(), collectionItemView.getUrl(), null, null);
            }
        }
    }

    public final void D0(CollectionItemView collectionItemView) {
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            this.f46408c0 = false;
            if (mediaBrowser.getPlayWhenReady()) {
                mediaBrowser.pause();
                if (collectionItemView != null) {
                    com.apple.android.music.metrics.b.t(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.PAUSE, collectionItemView.getId(), collectionItemView.getUrl(), null, null);
                    return;
                }
                return;
            }
            mediaBrowser.play();
            if (collectionItemView != null) {
                com.apple.android.music.metrics.b.t(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.PLAY, collectionItemView.getId(), collectionItemView.getUrl(), null, null);
            }
        }
    }

    public final void E0(CollectionItemView collectionItemView) {
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            this.f46408c0 = true;
            if (N0(this.f46406a0, this.f41702j, this.f46401V)) {
                mediaBrowser.seekTo(Math.max(0L, this.f46407b0 - 30000));
            } else {
                mediaBrowser.w();
            }
            if (collectionItemView != null) {
                com.apple.android.music.metrics.b.t(K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.BACK, collectionItemView.getId(), collectionItemView.getUrl(), null, null);
            }
        }
    }

    public final void F0(C7059w c7059w) {
        Bundle bundle;
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null || (bundle = c7059w.f86992d.f87167J) == null) {
            return;
        }
        int iB = mediaBrowser.getCurrentTimeline().b(Long.valueOf(bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID)));
        if (iB != -1) {
            mediaBrowser.seekToDefaultPosition(iB);
        }
    }

    public final void G0(PlaybackItem playbackItem, CollectionItemView collectionItemView, String str, Context context, View view) {
        if (playbackItem == null) {
            return;
        }
        if (playbackItem.getContentType() == 1) {
            if (playbackItem.getCollectionId() == null && playbackItem.getPersistentId() == 0 && str == null && collectionItemView.getContentType() != 4) {
                return;
            }
        } else if (playbackItem.getContentType() == 2 && playbackItem.getCollectionId() == null && collectionItemView.getId() == null && str == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(3);
        if (str != null && !"0".equals(str) && playbackItem.getContentType() != 30 && playbackItem.getContentType() != 27) {
            ArtistCollectionItem artistCollectionItem = new ArtistCollectionItem();
            artistCollectionItem.setArtistId(str);
            artistCollectionItem.setId(str);
            artistCollectionItem.setTitle(playbackItem.getArtistName());
            arrayList.add(artistCollectionItem);
        }
        if (playbackItem.getCollectionId() != null && !"0".equals(playbackItem.getCollectionId()) && playbackItem.getContentType() != 30 && playbackItem.getContentType() != 27) {
            AlbumCollectionItem albumCollectionItem = new AlbumCollectionItem();
            albumCollectionItem.setId(playbackItem.getCollectionId());
            albumCollectionItem.setInLibrary(playbackItem.isInLibrary());
            albumCollectionItem.setTitle(playbackItem.getCollectionName());
            arrayList.add(albumCollectionItem);
        }
        if (collectionItemView.getContentType() == 4) {
            PlaylistCollectionItem playlistCollectionItem = new PlaylistCollectionItem();
            playlistCollectionItem.setId(collectionItemView.getId());
            playlistCollectionItem.setInLibrary(collectionItemView.getPersistentId() != 0);
            playlistCollectionItem.setPersistentId(collectionItemView.getPersistentId());
            playlistCollectionItem.setTitle(collectionItemView.getTitle());
            playlistCollectionItem.setArtworkToken(collectionItemView.getArtworkToken());
            arrayList.add(playlistCollectionItem);
        }
        if (playbackItem.getContentType() == 30) {
            Movie movie = (Movie) playbackItem;
            ArtistCollectionItem artistCollectionItem2 = new ArtistCollectionItem();
            artistCollectionItem2.setId(movie.getArtistId());
            artistCollectionItem2.setPersistentId(movie.getArtistPersistentId());
            artistCollectionItem2.setTitle(movie.getArtistName());
            arrayList.add(artistCollectionItem2);
        }
        if (playbackItem.getContentType() == 27) {
            Show show = new Show();
            show.setId(playbackItem.getCollectionId());
            show.setTitle(playbackItem.getArtistName());
            show.setInLibrary(playbackItem.isInLibrary());
            show.setPersistentId(playbackItem.getCollectionPersistentId());
            arrayList.add(show);
        }
        if (arrayList.size() <= 1) {
            if (arrayList.size() == 1) {
                Runnable runnable = this.f46405Z;
                this.f46405Z = runnable != null ? new a(runnable, arrayList, view) : new b(arrayList, view);
                this.f46399T.M(4);
                return;
            }
            return;
        }
        if (context instanceof BaseActivity) {
            V9.a aVar = new V9.a();
            aVar.f23522a = arrayList;
            C0 c10 = new C0();
            Bundle bundle = new Bundle();
            bundle.putSerializable("dataSource", aVar);
            c10.setArguments(bundle);
            androidx.fragment.app.H hM = ((BaseActivity) context).M();
            hM.getClass();
            C2853a c2853a = new C2853a(hM);
            c2853a.d(0, c10, "playeractionsheet", 1);
            c2853a.h(true);
        }
    }

    public final void H0(long j10, boolean z10) {
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.seekTo(j10);
            if (!z10 || mediaBrowser.getPlayWhenReady()) {
                return;
            }
            D0(null);
        }
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0.a
    public final PlayerMainFragment.l c() {
        return this.f46409d0;
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void h(View view) {
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null) {
            return;
        }
        androidx.recyclerview.widget.p pVar = this.f46402W;
        if (pVar instanceof C3884b) {
            C3884b c3884b = (C3884b) pVar;
            if (c3884b.f46336C != null && c3884b.f46336C.l) {
                return;
            }
        }
        ClickEvent.ClickActionType clickActionType = null;
        int i10 = 0;
        switch (view.getId()) {
            case R.id.button_autoplay /* 2131362204 */:
                int i11 = this.f46401V.f46294L;
                if (i11 == 2) {
                    L0.P(view.getContext(), false);
                    Y0 y10 = this.f46401V;
                    y10.f46294L = 1;
                    y10.notifyPropertyChanged(327);
                    this.f46401V.notifyChange();
                    clickActionType = ClickEvent.ClickActionType.DEACTIVATE;
                } else if (i11 == 1) {
                    L0.P(view.getContext(), true);
                    Y0 y11 = this.f46401V;
                    y11.f46294L = 2;
                    y11.notifyPropertyChanged(327);
                    this.f46401V.notifyChange();
                    clickActionType = ClickEvent.ClickActionType.ACTIVATE;
                }
                ClickEvent.ClickActionType clickActionType2 = clickActionType;
                if (clickActionType2 != null) {
                    if (K() instanceof TopNavigationActivity) {
                        ((TopNavigationActivity) K()).Y0();
                    }
                    com.apple.android.music.metrics.b.u(K(), ClickEvent.ClickTargetType.button, clickActionType2, AccountFlags.FlagAutoPlay, null, null, null, null, null);
                }
                break;
            case R.id.button_repeat /* 2131362220 */:
                Y0 y12 = this.f46401V;
                if (!y12.f46295M && y12.f46315y) {
                    int i12 = y12.f46293H;
                    if (i12 == 0) {
                        i10 = 2;
                    } else if (i12 != 1) {
                        i10 = i12 != 2 ? i12 : 1;
                    }
                    mediaBrowser.setRepeatMode(i10);
                } else {
                    View rootView = view.getRootView();
                    W7.d.c cVar = W7.d.c.REPEAT_UNAVAILABLE;
                    Context context = W7.d.f24797a;
                    if (rootView != null) {
                        W7.d.g(rootView, rootView.getResources().getText(cVar.string).toString(), cVar, null, -1);
                    }
                }
                break;
            case R.id.button_shuffle /* 2131362221 */:
                Y0 y13 = this.f46401V;
                if (!y13.f46295M && y13.l) {
                    mediaBrowser.setShuffleModeEnabled(!y13.f46314x);
                } else {
                    View rootView2 = view.getRootView();
                    W7.d.c cVar2 = W7.d.c.SHUFFLE_UNAVAILABLE;
                    Context context2 = W7.d.f24797a;
                    if (rootView2 != null) {
                        W7.d.g(rootView2, rootView2.getResources().getText(cVar2.string).toString(), cVar2, null, -1);
                    }
                }
                break;
        }
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0.a
    public final boolean r() {
        return this.f46411f0;
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0.a
    public final boolean v() {
        return this.f46410e0;
    }

    public final void z0() {
        BottomSheetBehavior bottomSheetBehavior = this.f46399T;
        int i10 = bottomSheetBehavior.f54409n0;
        if (i10 == 3) {
            bottomSheetBehavior.M(4);
        } else if (i10 == 4) {
            bottomSheetBehavior.M(3);
        }
    }
}
