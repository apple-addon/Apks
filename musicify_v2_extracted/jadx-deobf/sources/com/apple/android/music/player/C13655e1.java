package com.apple.android.music.player;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.recyclerview.widget.C9447p;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.actionsheet.ReactionsViewModel;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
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
import com.apple.android.music.player.fragment.C13757Q;
import com.apple.android.music.player.fragment.PlayerMainFragment;
import com.apple.android.music.storeapi.model.AccountFlags;
import com.apple.android.music.utils.C15495G;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.Objects;
import p053C9.C0589e;
import p118F9.C1369o;
import p196J4.C2806x;
import p447V9.C7056a;
import p465W7.C7422d;
import p692ia.C19132a;
import p987z3.C25744w;

/* JADX INFO: renamed from: com.apple.android.music.player.e1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13655e1 extends C11931r implements C19132a.c {

    /* JADX INFO: renamed from: i0 */
    public static final /* synthetic */ int f47669i0 = 0;

    /* JADX INFO: renamed from: T */
    public BottomSheetBehavior f47670T;

    /* JADX INFO: renamed from: U */
    public RecyclerView f47671U;

    /* JADX INFO: renamed from: V */
    public C13638Y0 f47672V;

    /* JADX INFO: renamed from: W */
    public C9447p f47673W;

    /* JADX INFO: renamed from: X */
    public boolean f47674X;

    /* JADX INFO: renamed from: Y */
    public C13757Q f47675Y;

    /* JADX INFO: renamed from: Z */
    public Runnable f47676Z;

    /* JADX INFO: renamed from: a0 */
    public int f47677a0;

    /* JADX INFO: renamed from: b0 */
    public long f47678b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f47679c0;

    /* JADX INFO: renamed from: d0 */
    public PlayerMainFragment.EnumC13745l f47680d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f47681e0;

    /* JADX INFO: renamed from: f0 */
    public boolean f47682f0;

    /* JADX INFO: renamed from: g0 */
    public ReactionsViewModel f47683g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f47684h0;

    /* JADX INFO: renamed from: com.apple.android.music.player.e1$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f47685a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f47686b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ View f47687c;

        public a(Runnable runnable, ArrayList arrayList, View view) {
            this.f47685a = runnable;
            this.f47686b = arrayList;
            this.f47687c = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f47685a.run();
            C13655e1.this.m16077a0((CollectionItemView) this.f47686b.get(0), this.f47687c, 0, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.e1$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f47689a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ View f47690b;

        public b(ArrayList arrayList, View view) {
            this.f47689a = arrayList;
            this.f47690b = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C13655e1.this.m16077a0((CollectionItemView) this.f47689a.get(0), this.f47690b, 0, null);
        }
    }

    public C13655e1(Context context, C13638Y0 c13638y0) {
        super(context, null);
        this.f47679c0 = false;
        this.f47684h0 = false;
        this.f47671U = null;
        this.f47672V = c13638y0;
    }

    /* JADX INFO: renamed from: I0 */
    public static void m17290I0(View view, C13638Y0 c13638y0) {
        String string;
        int i10 = c13638y0.f47563H;
        boolean z10 = c13638y0.f47565M || !c13638y0.f47586y;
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

    /* JADX INFO: renamed from: J0 */
    public static void m17291J0(View view, C13638Y0 c13638y0) {
        String string;
        boolean z10 = c13638y0.f47585x;
        boolean z11 = c13638y0.f47565M || !c13638y0.f47584l;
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

    /* JADX INFO: renamed from: K0 */
    public static void m17292K0(Context context, Bundle bundle) {
        PlayerMainFragment playerMainFragmentM16029q1;
        if (context instanceof PlayerActivity) {
            PlayerMainFragment playerMainFragmentM15988Z0 = ((PlayerActivity) context).m15988Z0();
            if (playerMainFragmentM15988Z0 != null) {
                playerMainFragmentM15988Z0.m17401s1(PlayerMainFragment.EnumC13745l.LYRICS, bundle);
                return;
            }
            return;
        }
        MusicContentFragment musicContentFragmentM17297x0 = m17297x0(context);
        if (musicContentFragmentM17297x0 == null || (playerMainFragmentM16029q1 = musicContentFragmentM17297x0.m16029q1()) == null) {
            return;
        }
        playerMainFragmentM16029q1.m17401s1(PlayerMainFragment.EnumC13745l.LYRICS, bundle);
    }

    /* JADX INFO: renamed from: L0 */
    public static void m17293L0(Context context) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(C15495G.f52494m, true);
        m17292K0(context, bundle);
    }

    /* JADX INFO: renamed from: M0 */
    public static void m17294M0(Context context) {
        PlayerMainFragment playerMainFragmentM16029q1;
        Bundle bundle = new Bundle();
        bundle.putBoolean(C15495G.f52495n, true);
        if (context instanceof PlayerActivity) {
            PlayerMainFragment playerMainFragmentM15988Z0 = ((PlayerActivity) context).m15988Z0();
            if (playerMainFragmentM15988Z0 != null) {
                playerMainFragmentM15988Z0.m17401s1(PlayerMainFragment.EnumC13745l.QUEUE, bundle);
                return;
            }
            return;
        }
        MusicContentFragment musicContentFragmentM17297x0 = m17297x0(context);
        if (musicContentFragmentM17297x0 == null || (playerMainFragmentM16029q1 = musicContentFragmentM17297x0.m16029q1()) == null) {
            return;
        }
        playerMainFragmentM16029q1.m17401s1(PlayerMainFragment.EnumC13745l.QUEUE, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX INFO: renamed from: N0 */
    public static boolean m17295N0(int i10, BaseContentItem baseContentItem, C13638Y0 c13638y0) {
        boolean z10;
        int contentType = baseContentItem != null ? baseContentItem.getContentType() : 0;
        boolean z11 = c13638y0 != null ? c13638y0.f47574a : false;
        int i11 = c13638y0 != null ? c13638y0.f47576c : 0;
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

    /* JADX INFO: renamed from: w0 */
    public static void m17296w0(ImageView imageView, boolean z10, int i10) {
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

    /* JADX INFO: renamed from: x0 */
    public static MusicContentFragment m17297x0(Context context) {
        ComponentCallbacksC9028o componentCallbacksC9028oM12157D;
        if (!(context instanceof MainActivity) || (componentCallbacksC9028oM12157D = ((MainActivity) context).m12337M().m12157D(R.id.nav_host_fragment_activity_main)) == null) {
            return null;
        }
        ComponentCallbacksC9028o componentCallbacksC9028o = componentCallbacksC9028oM12157D.getChildFragmentManager().f31362y;
        if (componentCallbacksC9028o instanceof MusicContentFragment) {
            return (MusicContentFragment) componentCallbacksC9028o;
        }
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public static String m17298y0(PlaybackItem playbackItem) {
        if (playbackItem == null) {
            return null;
        }
        if (playbackItem.getContentType() == 1 && ((Song) playbackItem).isShowComposer()) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            return AppleMusicApplication.C10541a.m15193a().getResources().getString(R.string.classical_subtitle__by_composer_artist, playbackItem.getDescription(), playbackItem.getSubTitle());
        }
        if (playbackItem.getContentType() != 9 || playbackItem.getNowPlayingSubtitle() == null) {
            return playbackItem.getNowPlayingSubtitle();
        }
        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15193a().getResources().getString(R.string.radio_provider_name_format, playbackItem.getNowPlayingSubtitle());
    }

    /* JADX INFO: renamed from: A0 */
    public final void m17299A0(Context context, CollectionItemView collectionItemView) {
        if (C10503a.m15114d0() == null || !((C10503a) C10503a.m15114d0()).isReady()) {
            C11931r.m16059u0(m16066I());
            return;
        }
        if (!(context instanceof ActivityC9033t) || collectionItemView == null) {
            return;
        }
        if (collectionItemView.getLikeState() == 2) {
            collectionItemView.getTitle();
            collectionItemView.getId();
            EnumC13331b.m16912S(context, C0589e.m1173i(collectionItemView), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
            C1369o.m2325v((BaseContentItem) collectionItemView, MediaLibrary.EnumC10501f.m15109a(1), 1, true);
            return;
        }
        EnumC13331b.m16894A(context, C0589e.m1173i(collectionItemView), EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
        collectionItemView.getTitle();
        collectionItemView.getId();
        C1369o.m2325v((BaseContentItem) collectionItemView, MediaLibrary.EnumC10501f.m15109a(2), 2, true);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m17300B0(Context context, CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        if (context instanceof ActivityC9033t) {
            ActivityC9033t activityC9033t = (ActivityC9033t) context;
            if (collectionItemView != null) {
                m16072U(activityC9033t, collectionItemView, collectionItemView2, -1, false, null);
                if (context instanceof PlayerActivity) {
                    EnumC13331b.m16923v(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "showContextMenu", m16069N(collectionItemView, 0, EnumC13331b.ACTION_CONTEXT_BUTTON, null, null, null));
                }
            }
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m17301C0(CollectionItemView collectionItemView) {
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            this.f47679c0 = false;
            if (m17295N0(this.f47677a0, this.f42895j, this.f47672V)) {
                mediaBrowser.seekTo(Math.min(this.f47678b0 + 30000, ((long) this.f47672V.f47576c) * 1000));
            } else {
                mediaBrowser.mo4137y();
            }
            if (collectionItemView != null) {
                EnumC13331b.m16921t(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SKIP, collectionItemView.getId(), collectionItemView.getUrl(), null, null);
            }
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m17302D0(CollectionItemView collectionItemView) {
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            this.f47679c0 = false;
            if (mediaBrowser.getPlayWhenReady()) {
                mediaBrowser.pause();
                if (collectionItemView != null) {
                    EnumC13331b.m16921t(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.PAUSE, collectionItemView.getId(), collectionItemView.getUrl(), null, null);
                    return;
                }
                return;
            }
            mediaBrowser.play();
            if (collectionItemView != null) {
                EnumC13331b.m16921t(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.PLAY, collectionItemView.getId(), collectionItemView.getUrl(), null, null);
            }
        }
    }

    /* JADX INFO: renamed from: E0 */
    public final void m17303E0(CollectionItemView collectionItemView) {
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            this.f47679c0 = true;
            if (m17295N0(this.f47677a0, this.f42895j, this.f47672V)) {
                mediaBrowser.seekTo(Math.max(0L, this.f47678b0 - 30000));
            } else {
                mediaBrowser.mo4135w();
            }
            if (collectionItemView != null) {
                EnumC13331b.m16921t(m16067K(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.BACK, collectionItemView.getId(), collectionItemView.getUrl(), null, null);
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m17304F0(C25744w c25744w) {
        Bundle bundle;
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null || (bundle = c25744w.f88928d.f89108J) == null) {
            return;
        }
        int iMo3564b = mediaBrowser.getCurrentTimeline().mo3564b(Long.valueOf(bundle.getLong(MediaSessionConstants.METADATA_KEY_ITEM_QUEUE_ID)));
        if (iMo3564b != -1) {
            mediaBrowser.seekToDefaultPosition(iMo3564b);
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m17305G0(PlaybackItem playbackItem, CollectionItemView collectionItemView, String str, Context context, View view) {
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
                Runnable runnable = this.f47676Z;
                this.f47676Z = runnable != null ? new a(runnable, arrayList, view) : new b(arrayList, view);
                this.f47670T.m22239M(4);
                return;
            }
            return;
        }
        if (context instanceof BaseActivity) {
            C7056a c7056a = new C7056a();
            c7056a.f23826a = arrayList;
            C13588C0 c13588c0 = new C13588C0();
            Bundle bundle = new Bundle();
            bundle.putSerializable("dataSource", c7056a);
            c13588c0.setArguments(bundle);
            C8990H c8990hM12337M = ((BaseActivity) context).m12337M();
            c8990hM12337M.getClass();
            C9008a c9008a = new C9008a(c8990hM12337M);
            c9008a.mo12268d(0, c13588c0, "playeractionsheet", 1);
            c9008a.m12297h(true);
        }
    }

    /* JADX INFO: renamed from: H0 */
    public final void m17306H0(long j10, boolean z10) {
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            mediaBrowser.seekTo(j10);
            if (!z10 || mediaBrowser.getPlayWhenReady()) {
                return;
            }
            m17302D0(null);
        }
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: c */
    public final PlayerMainFragment.EnumC13745l mo15849c() {
        return this.f47680d0;
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: h */
    public final void mo15842h(View view) {
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null) {
            return;
        }
        C9447p c9447p = this.f47673W;
        if (c9447p instanceof C13644b) {
            C13644b c13644b = (C13644b) c9447p;
            if (c13644b.f47607C != null && c13644b.f47607C.f48461l) {
                return;
            }
        }
        ClickEvent.ClickActionType clickActionType = null;
        int i10 = 0;
        switch (view.getId()) {
            case R.id.button_autoplay /* 2131362204 */:
                int i11 = this.f47672V.f47564L;
                if (i11 == 2) {
                    C13606L0.m17221P(view.getContext(), false);
                    C13638Y0 c13638y0 = this.f47672V;
                    c13638y0.f47564L = 1;
                    c13638y0.notifyPropertyChanged(327);
                    this.f47672V.notifyChange();
                    clickActionType = ClickEvent.ClickActionType.DEACTIVATE;
                } else if (i11 == 1) {
                    C13606L0.m17221P(view.getContext(), true);
                    C13638Y0 c13638y1 = this.f47672V;
                    c13638y1.f47564L = 2;
                    c13638y1.notifyPropertyChanged(327);
                    this.f47672V.notifyChange();
                    clickActionType = ClickEvent.ClickActionType.ACTIVATE;
                }
                ClickEvent.ClickActionType clickActionType2 = clickActionType;
                if (clickActionType2 != null) {
                    if (m16067K() instanceof TopNavigationActivity) {
                        ((TopNavigationActivity) m16067K()).mo15792Y0();
                    }
                    EnumC13331b.m16922u(m16067K(), ClickEvent.ClickTargetType.button, clickActionType2, AccountFlags.FlagAutoPlay, null, null, null, null, null);
                }
                break;
            case R.id.button_repeat /* 2131362220 */:
                C13638Y0 c13638y2 = this.f47672V;
                if (!c13638y2.f47565M && c13638y2.f47586y) {
                    int i12 = c13638y2.f47563H;
                    if (i12 == 0) {
                        i10 = 2;
                    } else if (i12 != 1) {
                        i10 = i12 != 2 ? i12 : 1;
                    }
                    mediaBrowser.setRepeatMode(i10);
                } else {
                    View rootView = view.getRootView();
                    C7422d.c cVar = C7422d.c.REPEAT_UNAVAILABLE;
                    Context context = C7422d.f25127a;
                    if (rootView != null) {
                        C7422d.m9868g(rootView, rootView.getResources().getText(cVar.string).toString(), cVar, null, -1);
                    }
                }
                break;
            case R.id.button_shuffle /* 2131362221 */:
                C13638Y0 c13638y3 = this.f47672V;
                if (!c13638y3.f47565M && c13638y3.f47584l) {
                    mediaBrowser.setShuffleModeEnabled(!c13638y3.f47585x);
                } else {
                    View rootView2 = view.getRootView();
                    C7422d.c cVar2 = C7422d.c.SHUFFLE_UNAVAILABLE;
                    Context context2 = C7422d.f25127a;
                    if (rootView2 != null) {
                        C7422d.m9868g(rootView2, rootView2.getResources().getText(cVar2.string).toString(), cVar2, null, -1);
                    }
                }
                break;
        }
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: r */
    public final boolean mo15851r() {
        return this.f47682f0;
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0.a
    /* JADX INFO: renamed from: v */
    public final boolean mo15852v() {
        return this.f47681e0;
    }

    /* JADX INFO: renamed from: z0 */
    public final void m17307z0() {
        BottomSheetBehavior bottomSheetBehavior = this.f47670T;
        int i10 = bottomSheetBehavior.f55859n0;
        if (i10 == 3) {
            bottomSheetBehavior.m22239M(4);
        } else if (i10 == 4) {
            bottomSheetBehavior.m22239M(3);
        }
    }
}
