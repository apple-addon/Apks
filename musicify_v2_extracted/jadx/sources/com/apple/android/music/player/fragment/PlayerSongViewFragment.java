package com.apple.android.music.player.fragment;

import J4.C1483x;
import J4.r4;
import J4.v4;
import Rb.C1878g;
import Re.U2;
import S.E1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.Message;
import android.util.Property;
import android.util.Size;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ViewSwitcher;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3387v;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.EmojiModel;
import com.apple.android.music.common.ReactionsFragment;
import com.apple.android.music.common.actionsheet.ReactionsViewModel;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.EmojiKeyboard;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Association;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.player.C3890e;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.apple.android.music.player.f1;
import com.apple.android.music.player.g1;
import com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton;
import com.apple.android.music.player.viewmodel.EmojiBar;
import com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.S0;
import com.apple.android.music.utils.T0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.material.card.MaterialCardView;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import p202ja.C5120i0;
import p202ja.C5143u0;
import p338q8.Aa;
import p338q8.AbstractC5949ie;
import p338q8.AbstractC5995la;
import p338q8.AbstractC6122t2;
import p338q8.Xf;
import p338q8.Z4;
import p468x2.ViewTreeObserverOnPreDrawListenerC6775t;
import p509z3.C7054q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;", "Lcom/apple/android/music/player/fragment/m;", "Lha/e;", "<init>", "()V", "b", "PlayerListener", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerSongViewFragment extends AbstractC3918m implements p161ha.e {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final String f46687t0 = A.c.d(kotlin.jvm.internal.G.f62970a.b(PlayerSongViewFragment.class).h(), ".DO_HANDLE_LYRICS_RETURN");

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public AbstractC5995la f46690b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public com.apple.android.music.player.E0 f46691c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public BaseContentItem f46692d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f46693e0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Matrix f46695g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f46696h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f46697i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f46698j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public View[] f46699k0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f46701m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final androidx.lifecycle.d0 f46702n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public Z4 f46703o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3 f46704p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public Animator f46705q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public EmojiKeyboard f46706r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public final J4.S f46707s0;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final PlayerListener f46688Z = new PlayerListener();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final b f46689a0 = new b();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Size f46694f0 = new Size(0, 0);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final c f46700l0 = new c();

    /* JADX INFO: compiled from: MusicApp */
    public final class PlayerListener implements z3.F.c {
        public PlayerListener() {
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r4v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        public final void i(float f10, int i10, int i11) {
            String str = PlayerSongViewFragment.f46687t0;
            PlayerSongViewFragment playerSongViewFragment = PlayerSongViewFragment.this;
            float playerAspectRatio = playerSongViewFragment.Q1().getPlayerAspectRatio();
            boolean z10 = false;
            boolean z11 = g1.d(playerSongViewFragment.f46818c, playerAspectRatio, EditorialVideo.Flavor.DETAIL_SQUARE) != null;
            boolean z12 = g1.d(playerSongViewFragment.f46818c, playerAspectRatio, EditorialVideo.Flavor.DETAIL_TALL) != null;
            if (playerSongViewFragment.f46818c != null && z11 && !z12) {
                z10 = true;
            }
            if ((i10 <= 0 || i11 <= 0) && z10) {
                return;
            }
            playerSongViewFragment.M1(f10, i10, i11);
        }

        @Override // z3.F.c
        public final void onEvents(p509z3.F player, z3.F.b bVar) {
            kotlin.jvm.internal.l.g(player, "player");
            C7054q c7054q = bVar.f86462a;
            boolean zA = c7054q.a(4, 5);
            PlayerSongViewFragment playerSongViewFragment = PlayerSongViewFragment.this;
            if (zA) {
                int iB = f1.b(player.getPlaybackState(), player.getPlayWhenReady());
                Y0 y10 = playerSongViewFragment.f46817b;
                y10.f46307d = iB;
                y10.notifyPropertyChanged(326);
                playerSongViewFragment.K1();
                e1 e1Var = playerSongViewFragment.f46816a;
                Y0 y11 = playerSongViewFragment.f46817b;
                e1Var.f46401V = y11;
                AbstractC5995la abstractC5995la = playerSongViewFragment.f46690b0;
                if (abstractC5995la == null) {
                    kotlin.jvm.internal.l.m("songViewBinding");
                    throw null;
                }
                abstractC5995la.r0(y11);
                if (iB == 0 || iB == 1) {
                    playerSongViewFragment.f46813V.sendEmptyMessageDelayed(R.id.message_update_progress, 100L);
                }
                p509z3.W wO = player.O();
                kotlin.jvm.internal.l.f(wO, "getVideoSize(...)");
                i(wO.f86694c, wO.f86692a, wO.f86693b);
                C1483x mediaBrowser = playerSongViewFragment.getMediaBrowser();
                if (mediaBrowser != null) {
                    Bundle bundleG = mediaBrowser.g();
                    kotlin.jvm.internal.l.f(bundleG, "getSessionExtras(...)");
                    playerSongViewFragment.f46817b.k(bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, false));
                    Y0 y12 = playerSongViewFragment.f46817b;
                    bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_SET_RADIO_LIKE_STATE, false);
                    y12.notifyPropertyChanged(BR.likeEnabled);
                } else {
                    playerSongViewFragment.f46817b.k(false);
                    playerSongViewFragment.f46817b.notifyPropertyChanged(BR.likeEnabled);
                    Y0 y13 = playerSongViewFragment.f46817b;
                    y13.f46297T = -1;
                    y13.notifyPropertyChanged(30);
                    Y0 y14 = playerSongViewFragment.f46817b;
                    y14.f46298U = -1;
                    y14.notifyPropertyChanged(31);
                    Y0 y15 = playerSongViewFragment.f46817b;
                    y15.f46299V = null;
                    y15.notifyPropertyChanged(81);
                    Y0 y16 = playerSongViewFragment.f46817b;
                    y16.f46300W = -1;
                    y16.notifyPropertyChanged(33);
                    Y0 y17 = playerSongViewFragment.f46817b;
                    y17.f46301X = AudioCapability.Undefined.getValue();
                    y17.notifyPropertyChanged(32);
                }
                ComponentCallbacksC2867o parentFragment = playerSongViewFragment.getParentFragment();
                PlayerMainFragment playerMainFragment = parentFragment instanceof PlayerMainFragment ? (PlayerMainFragment) parentFragment : null;
                if (playerMainFragment != null) {
                    playerMainFragment.o1();
                }
            }
            if (c7054q.a(4, 5, 0)) {
                f1.j(player, playerSongViewFragment.f46817b);
            }
        }

        /* JADX WARN: Code duplicated, block: B:118:0x023a  */
        /* JADX WARN: Code duplicated, block: B:128:0x025b  */
        /* JADX WARN: Code duplicated, block: B:130:0x025f  */
        /* JADX WARN: Code duplicated, block: B:214:0x0428  */
        /* JADX WARN: Code duplicated, block: B:281:0x0531  */
        /* JADX WARN: Code duplicated, block: B:359:0x064c  */
        /* JADX WARN: Code duplicated, block: B:86:0x01dc  */
        /* JADX WARN: Code duplicated, block: B:88:0x01e2  */
        /* JADX WARN: Code duplicated, block: B:90:0x01e8  */
        /* JADX WARN: Code duplicated, block: B:91:0x01f0  */
        /* JADX WARN: Code duplicated, block: B:93:0x01f4  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v110, types: [T, com.apple.android.music.player.fragment.z0] */
        /* JADX WARN: Type inference failed for: r0v116, types: [T, com.apple.android.music.player.fragment.z0] */
        /* JADX WARN: Type inference failed for: r0v118 */
        /* JADX WARN: Type inference failed for: r0v119 */
        /* JADX WARN: Type inference failed for: r0v12, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r0v120 */
        /* JADX WARN: Type inference failed for: r0v121 */
        /* JADX WARN: Type inference failed for: r0v122 */
        /* JADX WARN: Type inference failed for: r0v123 */
        /* JADX WARN: Type inference failed for: r0v28 */
        /* JADX WARN: Type inference failed for: r0v29, types: [android.view.TextureView] */
        /* JADX WARN: Type inference failed for: r0v31 */
        /* JADX WARN: Type inference failed for: r0v32, types: [android.view.TextureView] */
        /* JADX WARN: Type inference failed for: r0v61 */
        /* JADX WARN: Type inference failed for: r0v62, types: [q8.Xf] */
        /* JADX WARN: Type inference failed for: r0v75 */
        /* JADX WARN: Type inference failed for: r0v76, types: [java.lang.Integer] */
        /* JADX WARN: Type inference failed for: r0v78 */
        /* JADX WARN: Type inference failed for: r0v79, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r0v8, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r0v80, types: [q8.la] */
        /* JADX WARN: Type inference failed for: r0v81, types: [q8.la] */
        /* JADX WARN: Type inference failed for: r0v83 */
        /* JADX WARN: Type inference failed for: r0v84, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r11v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r11v4, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r11v6, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r1v15, types: [q8.la] */
        /* JADX WARN: Type inference failed for: r1v19 */
        /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r1v33, types: [java.lang.String, java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r1v34, types: [q8.la] */
        /* JADX WARN: Type inference failed for: r1v35, types: [q8.la] */
        /* JADX WARN: Type inference failed for: r1v58 */
        /* JADX WARN: Type inference failed for: r1v59, types: [android.view.TextureView] */
        /* JADX WARN: Type inference failed for: r1v64 */
        /* JADX WARN: Type inference failed for: r1v65, types: [java.lang.Float] */
        /* JADX WARN: Type inference failed for: r1v84 */
        /* JADX WARN: Type inference failed for: r1v85 */
        /* JADX WARN: Type inference failed for: r1v86 */
        /* JADX WARN: Type inference failed for: r1v9, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r2v27 */
        /* JADX WARN: Type inference failed for: r2v4, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r2v5, types: [q8.la] */
        /* JADX WARN: Type inference failed for: r2v7, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r3v2, types: [androidx.lifecycle.K, com.apple.android.music.player.fragment.PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3] */
        /* JADX WARN: Type inference failed for: r3v42, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r6v31, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r7v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r7v18, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r7v9, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r8v0, types: [androidx.fragment.app.o, com.apple.android.music.common.fragment.a, com.apple.android.music.player.fragment.PlayerSongViewFragment, com.apple.android.music.player.fragment.m, ia.a$c, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v1, types: [androidx.fragment.app.o, com.apple.android.music.player.fragment.PlayerSongViewFragment, com.apple.android.music.player.fragment.m, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r8v10 */
        /* JADX WARN: Type inference failed for: r8v11 */
        /* JADX WARN: Type inference failed for: r8v12 */
        /* JADX WARN: Type inference failed for: r8v13 */
        /* JADX WARN: Type inference failed for: r8v14 */
        /* JADX WARN: Type inference failed for: r8v2, types: [com.apple.android.music.player.fragment.PlayerSongViewFragment, com.apple.android.music.player.fragment.m] */
        /* JADX WARN: Type inference failed for: r8v3, types: [androidx.fragment.app.o, com.apple.android.music.player.fragment.PlayerSongViewFragment, com.apple.android.music.player.fragment.m] */
        /* JADX WARN: Type inference failed for: r8v4, types: [android.view.TextureView] */
        /* JADX WARN: Type inference failed for: r8v5 */
        /* JADX WARN: Type inference failed for: r8v6 */
        /* JADX WARN: Type inference failed for: r8v7 */
        /* JADX WARN: Type inference failed for: r8v8 */
        /* JADX WARN: Type inference failed for: r8v9 */
        /* JADX WARN: Type inference failed for: r9v22 */
        /* JADX WARN: Type inference failed for: r9v23, types: [androidx.databinding.ViewDataBinding, q8.Xf] */
        /* JADX WARN: Type inference failed for: r9v24 */
        /* JADX WARN: Type inference failed for: r9v28, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r9v29, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r9v36 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // z3.F.c
        public final void onMediaMetadataChanged(final p509z3.y mediaMetadata) throws Throwable {
            boolean z10;
            Throwable th2;
            float f10;
            ViewSwitcher viewSwitcher;
            ?? r10;
            ?? r11;
            Xf xfP1;
            ?? r12;
            boolean z11;
            Z4 z12;
            Xf xfP2;
            boolean z13;
            final ?? r13;
            float f11;
            ?? r14;
            int i10;
            ViewSwitcher viewSwitcher2;
            Object obj;
            Object obj2;
            ViewSwitcher viewSwitcher3;
            com.apple.android.music.player.E0 e10;
            AbstractC5995la abstractC5995la;
            Bundle bundleG;
            int i11 = 1;
            kotlin.jvm.internal.l.g(mediaMetadata, "mediaMetadata");
            String str = PlayerSongViewFragment.f46687t0;
            final ?? r15 = PlayerSongViewFragment.this;
            float playerAspectRatio = r15.Q1().getPlayerAspectRatio();
            C1483x mediaBrowser = r15.getMediaBrowser();
            if (mediaBrowser != null && (bundleG = mediaBrowser.g()) != null) {
                r15.f46817b.k(bundleG.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, false));
            }
            if (playerAspectRatio <= 0.0f) {
                final androidx.lifecycle.H playerSizeResult = r15.Q1().getPlayerSizeResult();
                PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3 playerSongViewFragment$PlayerListener$onMediaMetadataChanged$3 = r15.f46704p0;
                if (playerSongViewFragment$PlayerListener$onMediaMetadataChanged$3 != null) {
                    playerSizeResult.removeObserver(playerSongViewFragment$PlayerListener$onMediaMetadataChanged$3);
                }
                ?? r16 = new androidx.lifecycle.K<Size>() { // from class: com.apple.android.music.player.fragment.PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3
                    @Override // androidx.lifecycle.K
                    public void onChanged(Size value) throws Throwable {
                        kotlin.jvm.internal.l.g(value, "value");
                        PlayerCoverArtViewModel.INSTANCE.getClass();
                        if (((value.equals(PlayerCoverArtViewModel.PLAYER_SIZE_UNINITIALIZED) || value.getHeight() == 0) ? 0.0f : value.getWidth() / value.getHeight()) > 0.0f) {
                            playerSizeResult.removeObserver(this);
                            r15.f46704p0 = null;
                            this.onMediaMetadataChanged(mediaMetadata);
                        }
                    }
                };
                if (r15.isAdded()) {
                    playerSizeResult.observe(r15.getViewLifecycleOwner(), r16);
                }
                r15.f46704p0 = r16;
                return;
            }
            PlaybackItem playbackItemB = com.apple.android.music.player.P.b(mediaMetadata);
            if (f1.h(playbackItemB, r15.f46818c) || g1.f(playbackItemB, playerAspectRatio, r15.f46818c)) {
                Size playerSize = r15.Q1().getPlayerSize();
                BaseContentItem baseContentItemA = com.apple.android.music.player.P.a(mediaMetadata);
                int width = playerSize.getWidth();
                int height = playerSize.getHeight();
                ActivityC2871t activity = r15.getActivity();
                if (activity == null || activity.isDestroyed()) {
                    return;
                }
                Y0 y10 = r15.f46817b;
                Long l = mediaMetadata.f87176h;
                y10.f46306c = l != null ? (int) (l.longValue() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)) : 0;
                y10.notifyPropertyChanged(122);
                y10.notifyPropertyChanged(BR.totalTime);
                y10.notifyPropertyChanged(BR.elapsedTimeFormatted);
                y10.notifyPropertyChanged(BR.totalTimeFormatted);
                Y0 y11 = r15.f46817b;
                Bundle bundle = mediaMetadata.f87167J;
                y11.f46295M = bundle != null ? bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK) : false;
                r15.f46692d0 = com.apple.android.music.player.P.a(mediaMetadata);
                float f12 = width;
                float f13 = f12 / height;
                ?? r17 = r15.f46818c;
                EditorialVideo.Flavor flavor = EditorialVideo.Flavor.DETAIL_TALL;
                String strD = g1.d(r17, f13, flavor);
                ?? r18 = r15.f46818c;
                EditorialVideo.Flavor flavor2 = EditorialVideo.Flavor.DETAIL_SQUARE;
                String strD2 = g1.d(r18, f13, flavor2);
                r15.f46818c = (BaseContentItem) f1.d(mediaMetadata, r15.f46818c, r15.f46707s0);
                e1 e1Var = r15.f46816a;
                if (e1Var != null) {
                    BaseContentItem baseContentItem = r15.f46692d0;
                    if (bundle != null) {
                        e1Var.f46406a0 = bundle.getInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE);
                    }
                    e1Var.f41702j = baseContentItem;
                    Unit unit = Unit.f62964a;
                }
                AbstractC5995la abstractC5995la2 = r15.f46690b0;
                ?? r19 = r15;
                if (abstractC5995la2 != null) {
                    EmojiBar emojiBar = (EmojiBar) abstractC5995la2.f72882c0.f70970Y.findViewById(R.id.now_playing_emoji_bar_id);
                    if (emojiBar != null) {
                        th2 = null;
                        r15.getChildFragmentManager().f30891k.remove("result_emojikeyboard");
                        androidx.fragment.app.G.M(2);
                        r15.T1(emojiBar);
                        AbstractC5995la abstractC5995la3 = r15.f46690b0;
                        if (abstractC5995la3 == null) {
                            kotlin.jvm.internal.l.m("songViewBinding");
                            throw null;
                        }
                        abstractC5995la3.f72882c0.f70969X.removeView(emojiBar);
                    } else {
                        th2 = null;
                    }
                    EmojiKeyboard emojiKeyboard = r15.f46706r0;
                    if (emojiKeyboard != null) {
                        ExtensionsKt.w(emojiKeyboard);
                        Unit unit2 = Unit.f62964a;
                    }
                    ?? r20 = r15.f46690b0;
                    if (r20 == 0) {
                        Throwable th3 = th2;
                        kotlin.jvm.internal.l.m("songViewBinding");
                        throw th3;
                    }
                    r20.p0(r15.f46818c);
                    AbstractC5995la abstractC5995la4 = r15.f46690b0;
                    if (abstractC5995la4 == null) {
                        Throwable th4 = th2;
                        kotlin.jvm.internal.l.m("songViewBinding");
                        throw th4;
                    }
                    abstractC5995la4.o0(baseContentItemA);
                    ?? string = bundle != null ? bundle.getString(MediaSessionConstants.METADATA_KEY_ARTIST_ID) : th2;
                    ?? r21 = r15.f46690b0;
                    if (r21 == 0) {
                        Throwable th5 = th2;
                        kotlin.jvm.internal.l.m("songViewBinding");
                        throw th5;
                    }
                    r21.setArtistId(string);
                    AbstractC5995la abstractC5995la5 = r15.f46690b0;
                    if (abstractC5995la5 == null) {
                        Throwable th6 = th2;
                        kotlin.jvm.internal.l.m("songViewBinding");
                        throw th6;
                    }
                    abstractC5995la5.n();
                    if (r15.h1(3)) {
                        r15.C1();
                    }
                    String strD3 = g1.d(r15.f46818c, f13, flavor);
                    String strD4 = g1.d(r15.f46818c, f13, flavor2);
                    r15.f46818c.getTitle();
                    r15.f46818c.getArtistName();
                    kotlin.jvm.internal.B b10 = new kotlin.jvm.internal.B();
                    if (r15.getContext() == null) {
                        f10 = 0.0f;
                    } else if (!(strD3 == null && strD4 == null) && r15.canLoadContent()) {
                        f10 = 0.0f;
                        if (strD4 != null && strD3 == null) {
                            String strC = g1.c(r15.f46818c, f13, flavor2);
                            com.apple.android.music.player.E0 e11 = r15.f46691c0;
                            AbstractC5995la abstractC5995la6 = r15.f46690b0;
                            if (abstractC5995la6 == null) {
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw th2;
                            }
                            g1.i(strC, e11, abstractC5995la6.f72878Y, r15.f46818c, false, null);
                        } else if (strD != null) {
                            AbstractC5995la abstractC5995la7 = r15.f46690b0;
                            if (abstractC5995la7 == null) {
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw th2;
                            }
                            if (abstractC5995la7.f72886g0.getAlpha() == 0.0f) {
                                e10 = r15.f46691c0;
                                abstractC5995la = r15.f46690b0;
                                if (abstractC5995la == null) {
                                    kotlin.jvm.internal.l.m("songViewBinding");
                                    throw th2;
                                }
                                r15.F1(e10, abstractC5995la.f72878Y, r15.f46818c);
                            } else if (r15.isHidden()) {
                                e10 = r15.f46691c0;
                                abstractC5995la = r15.f46690b0;
                                if (abstractC5995la == null) {
                                    kotlin.jvm.internal.l.m("songViewBinding");
                                    throw th2;
                                }
                                r15.F1(e10, abstractC5995la.f72878Y, r15.f46818c);
                            } else {
                                b10.f62965a = true;
                            }
                        } else if (r15.isHidden()) {
                            e10 = r15.f46691c0;
                            abstractC5995la = r15.f46690b0;
                            if (abstractC5995la == null) {
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw th2;
                            }
                            r15.F1(e10, abstractC5995la.f72878Y, r15.f46818c);
                        } else {
                            b10.f62965a = true;
                        }
                    } else {
                        com.apple.android.music.player.E0 e12 = r15.f46691c0;
                        AbstractC5995la abstractC5995la8 = r15.f46690b0;
                        if (abstractC5995la8 == null) {
                            kotlin.jvm.internal.l.m("songViewBinding");
                            throw th2;
                        }
                        f10 = 0.0f;
                        r15.F1(e12, abstractC5995la8.f72878Y, r15.f46818c);
                    }
                    if (strD3 == null || !r15.canLoadContent()) {
                        Animator animator = r15.f46705q0;
                        if (animator != null) {
                            animator.cancel();
                        }
                        if (r15.isHidden() || !r15.h1(3)) {
                            Z4 z14 = r15.f46703o0;
                            if (z14 != null && (viewSwitcher = z14.f71693d0) != null) {
                                viewSwitcher.setAlpha(0.0f);
                            }
                            AbstractC5995la abstractC5995la9 = r15.f46690b0;
                            if (abstractC5995la9 == null) {
                                Throwable th7 = th2;
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw th7;
                            }
                            abstractC5995la9.f72886g0.setAlpha(1.0f);
                            r15.Q1().enablePlayerBackgroundAnimation(true);
                        } else {
                            Z4 z15 = r15.f46703o0;
                            Object obj3 = z15 != null ? z15.f71693d0 : th2;
                            Property property = View.ALPHA;
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(obj3, (Property<Object, Float>) property, 0.0f);
                            objectAnimatorOfFloat.setDuration(r15.getResources().getInteger(android.R.integer.config_mediumAnimTime));
                            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                            objectAnimatorOfFloat.addListener(new D0(objectAnimatorOfFloat, r15));
                            AbstractC5995la abstractC5995la10 = r15.f46690b0;
                            if (abstractC5995la10 == null) {
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw th2;
                            }
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(abstractC5995la10.f72886g0, (Property<MaterialCardView, Float>) property, 1.0f);
                            objectAnimatorOfFloat2.setDuration(r15.getResources().getInteger(android.R.integer.config_longAnimTime));
                            objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                            animatorSet.addListener(new C0(r15));
                            animatorSet.start();
                        }
                        Z4 z16 = r15.f46703o0;
                        g1.b((z16 == null || (xfP1 = PlayerSongViewFragment.P1(z16)) == null) ? th2 : xfP1.f71592b0);
                        Z4 z17 = r15.f46703o0;
                        if (z17 == null) {
                            r10 = th2;
                        } else {
                            View nextView = z17.f71693d0.getNextView();
                            if (nextView != null) {
                                DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.g.f30584a;
                                r11 = (Xf) ViewDataBinding.o(nextView);
                            } else {
                                r11 = th2;
                            }
                            if (r11 != 0) {
                                r10 = r11.f71592b0;
                            } else {
                                r10 = th2;
                            }
                        }
                        g1.b(r10);
                        if (strD4 == null || !r15.canLoadContent()) {
                            AbstractC5995la abstractC5995la11 = r15.f46690b0;
                            if (abstractC5995la11 == null) {
                                Throwable th8 = th2;
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw th8;
                            }
                            abstractC5995la11.f72885f0.setVisibility(0);
                            AbstractC5995la abstractC5995la12 = r15.f46690b0;
                            if (abstractC5995la12 == null) {
                                Throwable th9 = th2;
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw th9;
                            }
                            g1.b(abstractC5995la12.f72895p0);
                            C1483x mediaBrowser2 = r15.getMediaBrowser();
                            if (mediaBrowser2 != null) {
                                p509z3.W wO = mediaBrowser2.O();
                                kotlin.jvm.internal.l.f(wO, "getVideoSize(...)");
                                if (wO.f86692a == 0 || wO.f86693b == 0) {
                                    r15.M1(0.0f, 0, 0);
                                    r12 = r15;
                                } else {
                                    r12 = r15;
                                }
                            } else {
                                r15.M1(0.0f, 0, 0);
                                Unit unit3 = Unit.f62964a;
                                r12 = r15;
                            }
                        } else {
                            AbstractC5995la abstractC5995la13 = r15.f46690b0;
                            if (abstractC5995la13 == null) {
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw th2;
                            }
                            abstractC5995la13.f72885f0.setVisibility(8);
                            AbstractC5995la abstractC5995la14 = r15.f46690b0;
                            if (abstractC5995la14 == null) {
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw th2;
                            }
                            if (g1.g(abstractC5995la14.f72895p0, strD4, strD2)) {
                                r15.M1(0.0f, 0, 0);
                                AbstractC5995la abstractC5995la15 = r15.f46690b0;
                                if (abstractC5995la15 == null) {
                                    kotlin.jvm.internal.l.m("songViewBinding");
                                    throw th2;
                                }
                                g1.h(strD4, abstractC5995la15.f72895p0, r15.Q1().getMotionMgrRegistry(), r15.f46818c.getTitle(), null, new Q9.f(r15, 6), null);
                            }
                            if (!r15.isResumed() || r15.isHidden() || !r15.h1(3) || r15.Q1().isThermalThrottled() || C5143u0.e()) {
                                r15.X1(f13);
                            } else {
                                r15.Y1(f13, r15.isHidden());
                            }
                            Unit unit4 = Unit.f62964a;
                            r12 = r15;
                        }
                    } else {
                        AbstractC5995la abstractC5995la16 = r15.f46690b0;
                        if (abstractC5995la16 == null) {
                            kotlin.jvm.internal.l.m("songViewBinding");
                            throw th2;
                        }
                        g1.b(abstractC5995la16.f72895p0);
                        if (strD == null) {
                            z12 = r15.f46703o0;
                            if (z12 != null) {
                                xfP2 = PlayerSongViewFragment.P1(z12);
                                r13 = xfP2;
                                z13 = false;
                            } else {
                                z13 = false;
                                r13 = th2;
                            }
                        } else {
                            Z4 z18 = r15.f46703o0;
                            if (kotlin.jvm.internal.l.b((z18 == null || (viewSwitcher3 = z18.f71693d0) == null) ? th2 : Float.valueOf(viewSwitcher3.getAlpha()), f10)) {
                                z12 = r15.f46703o0;
                                if (z12 != null) {
                                    xfP2 = PlayerSongViewFragment.P1(z12);
                                    r13 = xfP2;
                                    z13 = false;
                                } else {
                                    z13 = false;
                                    r13 = th2;
                                }
                            } else if (strD3.equals(strD)) {
                                Z4 z19 = r15.f46703o0;
                                if (z19 != null) {
                                    xfP2 = PlayerSongViewFragment.P1(z19);
                                    r13 = xfP2;
                                    z13 = false;
                                } else {
                                    z13 = false;
                                    r13 = th2;
                                }
                            } else {
                                Z4 z20 = r15.f46703o0;
                                if (z20 != null) {
                                    View nextView2 = z20.f71693d0.getNextView();
                                    if (nextView2 != null) {
                                        DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.g.f30584a;
                                        obj2 = (Xf) ViewDataBinding.o(nextView2);
                                    } else {
                                        obj2 = th2;
                                    }
                                    obj = obj2;
                                } else {
                                    obj = th2;
                                }
                                z13 = true;
                                r13 = obj;
                            }
                        }
                        ?? r22 = r13 != 0 ? r13.f71592b0 : th2;
                        if (r22 != 0 && !r22.isAvailable()) {
                            Z4 z21 = r15.f46703o0;
                            if (z21 == null || (viewSwitcher2 = z21.f71693d0) == null) {
                                i10 = 0;
                            } else {
                                i10 = 0;
                                viewSwitcher2.setVisibility(0);
                                Unit unit5 = Unit.f62964a;
                            }
                            r13.f30564d.setVisibility(i10);
                            if (strD != null) {
                                r13.f30564d.setAlpha(0.0f);
                            }
                        }
                        final N0 n10 = new N0(z13, r15, r13, f13, b10);
                        if (g1.g(r22, strD3, strD)) {
                            final kotlin.jvm.internal.F f14 = new kotlin.jvm.internal.F();
                            if (r22 == 0 || r22.isAvailable()) {
                                f11 = f13;
                                f14.f62969a = r15.U1(r13, f11, n10);
                            } else {
                                View view = r13.f30564d;
                                kotlin.jvm.internal.l.f(view, "getRoot(...)");
                                if (!view.isLaidOut() || view.isLayoutRequested()) {
                                    f11 = f13;
                                    view.addOnLayoutChangeListener(new M0(f14, r15, r13, f13, n10));
                                } else {
                                    f14.f62969a = r15.U1(r13, f13, n10);
                                    f11 = f13;
                                }
                            }
                            Y7.a motionMgrRegistry = r15.Q1().getMotionMgrRegistry();
                            String title = r15.f46818c.getTitle();
                            Size size = new Size(width, p347qi.a.b(f12 / flavor.getAspectRatio()));
                            final ?? r23 = r22;
                            p308oi.a aVar = new p308oi.a() { // from class: com.apple.android.music.player.fragment.B0
                                @Override // p308oi.a
                                public final Object invoke() {
                                    PlayerTransitionImageView playerTransitionImageView;
                                    String str2 = PlayerSongViewFragment.f46687t0;
                                    PlayerSongViewFragment playerSongViewFragment = r15;
                                    if (!playerSongViewFragment.isHidden()) {
                                        playerSongViewFragment.Q1().enablePlayerBackgroundAnimation(false);
                                    }
                                    Xf xf2 = r13;
                                    g1.a(r23, xf2 != null ? xf2.f71588X : null, xf2 != null ? xf2.f71589Y : null, null);
                                    if (xf2 != null && (playerTransitionImageView = xf2.f71591a0) != null) {
                                        playerTransitionImageView.setVisibility(8);
                                    }
                                    p308oi.a aVar2 = (p308oi.a) f14.f62969a;
                                    if (aVar2 != null) {
                                        aVar2.invoke();
                                    }
                                    n10.a();
                                    return Unit.f62964a;
                                }
                            };
                            r14 = r15;
                            g1.h(strD3, r23, motionMgrRegistry, title, size, aVar, new C1878g(4));
                        } else {
                            f11 = f13;
                            n10.a();
                            r14 = r15;
                        }
                        if (!r14.isResumed() || r14.isHidden() || !r14.h1(3) || r14.Q1().isThermalThrottled() || C5143u0.e()) {
                            r14.X1(f11);
                        } else {
                            r14.Y1(f11, r14.isHidden());
                        }
                        Unit unit6 = Unit.f62964a;
                        r12 = r14;
                    }
                    ?? ValueOf = bundle != null ? Integer.valueOf(bundle.getInt(MediaSessionConstants.METADATA_KEY_CONTAINER_COLLABORATOR_STATUS)) : th2;
                    if (C4153i.t() && bundle != null && bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_PLAYLIST_COLLABORATIVE)) {
                        int iA = B6.a.Host.a();
                        if (ValueOf == 0 || ValueOf.intValue() != iA) {
                            int iA2 = B6.a.ActiveCollaborator.a();
                            if (ValueOf == 0 || ValueOf.intValue() != iA2) {
                                z11 = false;
                            }
                        }
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (bundle != null) {
                        bundle.getLong(MediaSessionConstants.METADATA_KEY_IS_PLAYLIST_COLLABORATIVE);
                    }
                    if (r12.f46809M || z11) {
                        ?? string2 = bundle != null ? bundle.getString(MediaSessionConstants.METADATA_KEY_SOCIAL_PROFILE) : th2;
                        if (string2 != 0) {
                            SocialProfile socialProfileK = com.apple.android.music.utils.B0.k(string2);
                            ?? r24 = r12.f46690b0;
                            if (r24 == 0) {
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw th2;
                            }
                            r24.v0(socialProfileK != null ? socialProfileK.getTitle() : th2);
                            ?? r25 = r12.f46690b0;
                            if (r25 == 0) {
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw th2;
                            }
                            r25.s0(socialProfileK != null ? socialProfileK.getImageUrl() : th2);
                        } else {
                            ?? r26 = r12.f46690b0;
                            ?? r27 = th2;
                            if (r26 == 0) {
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw r27;
                            }
                            r26.v0(r27);
                            ?? r28 = r12.f46690b0;
                            if (r28 == 0) {
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw r27;
                            }
                            r28.s0(r27);
                        }
                    }
                    if (z11) {
                        Bundle bundle2 = new Bundle();
                        if (baseContentItemA instanceof Playlist) {
                            bundle2.putLong("medialibrary_pid", ((Playlist) baseContentItemA).getPersistentId());
                        }
                        bundle2.putSerializable("mediaentity_item", r12.f46818c);
                        bundle2.putLong("medialibrary_playlist_item_pid", r12.f46818c.getPlaylistItemPersistentId());
                        boolean arguments = r12.R1().parseArguments(bundle2);
                        AbstractC5995la abstractC5995la17 = r12.f46690b0;
                        if (abstractC5995la17 == null) {
                            kotlin.jvm.internal.l.m("songViewBinding");
                            throw null;
                        }
                        abstractC5995la17.f72883d0.f69560Y.setVisibility(arguments ? 0 : 8);
                        Unit unit7 = Unit.f62964a;
                        r19 = r12;
                    } else {
                        AbstractC5995la abstractC5995la18 = r12.f46690b0;
                        if (abstractC5995la18 == null) {
                            kotlin.jvm.internal.l.m("songViewBinding");
                            throw null;
                        }
                        abstractC5995la18.v0(null);
                        AbstractC5995la abstractC5995la19 = r12.f46690b0;
                        if (abstractC5995la19 == null) {
                            kotlin.jvm.internal.l.m("songViewBinding");
                            throw null;
                        }
                        abstractC5995la19.f72883d0.f69560Y.setVisibility(8);
                        r12.R1().parseArguments(new Bundle());
                        r19 = r12;
                    }
                }
                p144gc.d dVarD = p144gc.d.d();
                Context context = r19.getContext();
                dVarD.getClass();
                boolean zC = p144gc.d.c(context);
                if (zC) {
                    z10 = false;
                } else {
                    ?? r29 = r19.f46818c;
                    if (r29 != 0 ? r29.hasOfflineLyrics() : false) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                if (r19.getContext() != null) {
                    if ((z10 || zC) && f1.i(r19.f46818c) && C5120i0.a()) {
                        C5120i0.o(false);
                        AbstractC5995la abstractC5995la20 = r19.f46690b0;
                        if (abstractC5995la20 == null) {
                            kotlin.jvm.internal.l.m("songViewBinding");
                            throw null;
                        }
                        if (abstractC5995la20.f72891l0.f73515d0.isSelected()) {
                            r19.f46813V.postDelayed(new androidx.room.C(r19, i11), 500L);
                        }
                    }
                }
            }
        }

        @Override // z3.F.c
        public final void onVideoSizeChanged(p509z3.W videoSize) {
            kotlin.jvm.internal.l.g(videoSize, "videoSize");
            String str = PlayerSongViewFragment.f46687t0;
            i(videoSize.f86694c, videoSize.f86692a, videoSize.f86693b);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements C1483x.a {
        public b() {
        }

        @Override // J4.B.a
        public final Zf.q<v4> i(J4.B controller, r4 r4Var, Bundle args) {
            kotlin.jvm.internal.l.g(controller, "controller");
            kotlin.jvm.internal.l.g(args, "args");
            if (kotlin.jvm.internal.l.c(r4Var.f8990b, MediaSessionConstants.EVENT_AUDIO_VARIANT_CHANGED)) {
                PlayerSongViewFragment.this.J1(args);
            }
            return F9.i.e(0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            float intExtra = (intent != null ? intent.getIntExtra("temperature", 0) : -1) / 10.0f;
            if (intExtra >= 0.0f) {
                PlayerSongViewFragment playerSongViewFragment = PlayerSongViewFragment.this;
                if (playerSongViewFragment.getActivity() == null || !playerSongViewFragment.isAdded()) {
                    return;
                }
                String str = PlayerSongViewFragment.f46687t0;
                playerSongViewFragment.Q1().setBatteryTemperature(intExtra);
                if (playerSongViewFragment.Q1().isThermalThrottled()) {
                    playerSongViewFragment.X1(playerSongViewFragment.Q1().getPlayerAspectRatio());
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            kotlin.jvm.internal.l.g(view, "view");
            kotlin.jvm.internal.l.g(outline, "outline");
            float dimension = view.getContext().getResources().getDimension(R.dimen.corner_radius_l);
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), dimension);
            view.setTag(R.id.view_outline_radius, Float.valueOf(dimension));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public e() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return PlayerSongViewFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public f() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return PlayerSongViewFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public g() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = PlayerSongViewFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {
        public h() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
            return PlayerSongViewFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {
        public i() {
            super(0);
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
            return PlayerSongViewFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
            androidx.lifecycle.e0.c defaultViewModelProviderFactory = PlayerSongViewFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public PlayerSongViewFragment() {
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        this.f46701m0 = androidx.fragment.app.a0.a(this, h3.b(PlayerCoverArtViewModel.class), new e(), new f(), new g());
        this.f46702n0 = androidx.fragment.app.a0.a(this, h3.b(ReactionsViewModel.class), new h(), new i(), new j());
        this.f46707s0 = new J4.S(this, 9);
    }

    public static Xf P1(Z4 z10) {
        View currentView = z10.f71693d0.getCurrentView();
        if (currentView == null) {
            return null;
        }
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.g.f30584a;
        return (Xf) ViewDataBinding.o(currentView);
    }

    public static final PlayerSongViewFragment newInstance(Bundle bundle) {
        PlayerSongViewFragment playerSongViewFragment = new PlayerSongViewFragment();
        playerSongViewFragment.setArguments(bundle);
        return playerSongViewFragment;
    }

    @Override // p161ha.e
    public final List<View> D0() {
        AbstractC5995la abstractC5995la = this.f46690b0;
        if (abstractC5995la == null) {
            return p042bi.x.f36258a;
        }
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        View view = abstractC5995la.f72883d0.f30564d;
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        View view2 = abstractC5995la.f72891l0.f30564d;
        if (abstractC5995la != null) {
            return p042bi.o.t(abstractC5995la.f72888i0, abstractC5995la.f72887h0, view, abstractC5995la.f72880a0, abstractC5995la.f72881b0, abstractC5995la.f72894o0, view2, abstractC5995la.f72885f0);
        }
        kotlin.jvm.internal.l.m("songViewBinding");
        throw null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void D1() throws Throwable {
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            PlayerListener playerListener = this.f46688Z;
            C3890e.G(playerListener);
            C3890e.E(playerListener);
            b bVar = this.f46689a0;
            C3890e.H(bVar);
            C3890e.F(bVar);
            C3890e c3890e = C3890e.f46359a;
            p509z3.y yVarI0 = mediaBrowser.i0();
            kotlin.jvm.internal.l.f(yVarI0, "getMediaMetadata(...)");
            c3890e.onMediaMetadataChanged(yVarI0);
            p509z3.y yVarI1 = mediaBrowser.i0();
            kotlin.jvm.internal.l.f(yVarI1, "getMediaMetadata(...)");
            playerListener.onMediaMetadataChanged(yVarI1);
            playerListener.onEvents(mediaBrowser, f1.c(4, 0, 8));
            p509z3.W wO = mediaBrowser.O();
            kotlin.jvm.internal.l.f(wO, "getVideoSize(...)");
            playerListener.onVideoSizeChanged(wO);
            J1(mediaBrowser.g());
        }
    }

    public final void N1(Context context, View view, FrameLayout frameLayout, List<String> list) {
        frameLayout.addView(new com.apple.android.music.common.views.Z(context, new EmojiModel(list, (int) (com.apple.android.music.utils.f1.c(view.getX() + (view.getWidth() / 2), context) - (getResources().getInteger(R.integer.playlist_reactions_emojis_box_size) / 2)), (int) com.apple.android.music.utils.f1.c(view.getY() - view.getHeight(), context)), new M0.s(frameLayout, 8)));
    }

    @Override // p161ha.e
    public final Map<View, String> O(PlayerMainFragment.l destination) {
        kotlin.jvm.internal.l.g(destination, "destination");
        AbstractC5995la abstractC5995la = this.f46690b0;
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        Pair pair = new Pair(abstractC5995la.f72886g0, destination.g(PlayerMainFragment.m.COVER_ART_CONTAINER));
        AbstractC5995la abstractC5995la2 = this.f46690b0;
        if (abstractC5995la2 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        Pair pair2 = new Pair(abstractC5995la2.f72878Y, destination.g(PlayerMainFragment.m.COVER_ART_IMAGE));
        AbstractC5995la abstractC5995la3 = this.f46690b0;
        if (abstractC5995la3 != null) {
            return p042bi.H.s(pair, pair2, new Pair(abstractC5995la3.f72895p0, destination.g(PlayerMainFragment.m.VIDEO_SURFACE)));
        }
        kotlin.jvm.internal.l.m("songViewBinding");
        throw null;
    }

    public final void O1() {
        if (this.f46697i0 || this.f46696h0 || isStateSaved()) {
            isStateSaved();
            this.f46698j0 = true;
        } else {
            if (isHidden()) {
                return;
            }
            this.f46698j0 = false;
            e1 e1Var = this.f46816a;
            ActivityC2871t activity = getActivity();
            e1Var.getClass();
            e1.K0(activity, null);
        }
    }

    public final PlayerCoverArtViewModel Q1() {
        return (PlayerCoverArtViewModel) this.f46701m0.getValue();
    }

    public final ReactionsViewModel R1() {
        return (ReactionsViewModel) this.f46702n0.getValue();
    }

    public final void S1() {
        Bundle arguments = getArguments();
        boolean zA = C5120i0.a();
        if (arguments != null) {
            String str = com.apple.android.music.utils.G.f51114k;
            if (arguments.containsKey(str)) {
                if (R.string.no_lyrics_message == arguments.getInt(str)) {
                    zA = true;
                }
                arguments.remove(str);
                arguments.remove(com.apple.android.music.utils.G.l);
            }
        }
        AbstractC5995la abstractC5995la = this.f46690b0;
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        abstractC5995la.f72891l0.r0(Boolean.valueOf(zA));
        AbstractC5995la abstractC5995la2 = this.f46690b0;
        if (abstractC5995la2 != null) {
            abstractC5995la2.f72891l0.f73515d0.setSelected(zA);
        } else {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
    }

    public final void T1(EmojiBar emojiBar) {
        if (emojiBar.getVisibility() == 0) {
            AbstractC5995la abstractC5995la = this.f46690b0;
            if (abstractC5995la == null) {
                kotlin.jvm.internal.l.m("songViewBinding");
                throw null;
            }
            abstractC5995la.f72882c0.f30564d.setVisibility(8);
            emojiBar.setVisibility(8);
            AbstractC5995la abstractC5995la2 = this.f46690b0;
            if (abstractC5995la2 != null) {
                abstractC5995la2.f72884e0.setClickable(false);
            } else {
                kotlin.jvm.internal.l.m("songViewBinding");
                throw null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    public final z0 U1(Xf xf2, float f10, p308oi.a aVar) {
        PlayerTransitionImageView playerTransitionImageView;
        PlayerTransitionImageView playerTransitionImageView2;
        if (xf2 != null && (playerTransitionImageView2 = xf2.f71591a0) != null) {
            playerTransitionImageView2.k();
        }
        if (xf2 != null && (playerTransitionImageView = xf2.f71591a0) != null) {
            playerTransitionImageView.setVisibility(0);
        }
        kotlin.jvm.internal.B b10 = new kotlin.jvm.internal.B();
        String strC = g1.c(this.f46818c, f10, EditorialVideo.Flavor.DETAIL_TALL);
        g1.i(strC, this.f46691c0, xf2 != null ? xf2.f71591a0 : null, this.f46818c, false, new I0(b10, xf2, aVar));
        return new z0(b10, strC, xf2, 0);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    public final void V1() {
        ActivityC2871t activity = getActivity();
        TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
        if (topNavigationActivity != null) {
            BaseActivityFragment baseActivityFragmentY0 = topNavigationActivity.Y0();
            boolean z10 = true;
            if (baseActivityFragmentY0 == null || this.f46818c == null) {
                this.f46693e0 = true;
                return;
            }
            this.f46693e0 = false;
            if (!C5120i0.a() && f1.i(this.f46818c)) {
                z10 = false;
            }
            com.apple.android.music.metrics.a aVar = new com.apple.android.music.metrics.a("NowPlaying", z10 ? "LyricsNone" : "undefined", baseActivityFragmentY0);
            com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
            com.apple.android.music.metrics.c.i(aVar, null);
        }
    }

    public final void W1(EmojiBar emojiBar, String str) {
        Z1(emojiBar);
        if (str != null && str.length() != 0) {
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
            AbstractC5995la abstractC5995la = this.f46690b0;
            if (abstractC5995la == null) {
                kotlin.jvm.internal.l.m("songViewBinding");
                throw null;
            }
            FrameLayout editReactionView = abstractC5995la.f72883d0.f69560Y;
            kotlin.jvm.internal.l.f(editReactionView, "editReactionView");
            AbstractC5995la abstractC5995la2 = this.f46690b0;
            if (abstractC5995la2 == null) {
                kotlin.jvm.internal.l.m("songViewBinding");
                throw null;
            }
            FrameLayout emojiContainer = abstractC5995la2.f72884e0;
            kotlin.jvm.internal.l.f(emojiContainer, "emojiContainer");
            N1(contextRequireContext, editReactionView, emojiContainer, Bd.c.l(str));
        }
        R1().updateReaction(str);
        AbstractC5995la abstractC5995la3 = this.f46690b0;
        if (abstractC5995la3 != null) {
            abstractC5995la3.t0(str);
        } else {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    public final void X1(float f10) {
        ?? r10 = this.f46818c;
        EditorialVideo.Flavor[] flavorArr = g1.f46927b;
        if (g1.d(r10, f10, (EditorialVideo.Flavor[]) Arrays.copyOf(flavorArr, flavorArr.length)) != null) {
            Q1().getMotionMgrRegistry().c();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    public final void Y1(float f10, boolean z10) {
        ?? r10 = this.f46818c;
        EditorialVideo.Flavor[] flavorArr = g1.f46927b;
        if (g1.d(r10, f10, (EditorialVideo.Flavor[]) Arrays.copyOf(flavorArr, flavorArr.length)) == null || !isResumed() || z10 || !h1(3) || Q1().isThermalThrottled() || C5143u0.e()) {
            return;
        }
        Q1().getMotionMgrRegistry().d();
    }

    public final void Z1(EmojiBar emojiBar) {
        if (emojiBar.getVisibility() == 0) {
            T1(emojiBar);
            return;
        }
        AbstractC5995la abstractC5995la = this.f46690b0;
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        abstractC5995la.f72882c0.f30564d.setVisibility(0);
        emojiBar.setVisibility(0);
        AbstractC5995la abstractC5995la2 = this.f46690b0;
        if (abstractC5995la2 != null) {
            abstractC5995la2.f72884e0.setClickable(true);
        } else {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void f1() {
        View[] viewArr = this.f46699k0;
        if (viewArr != null) {
            PorterDuff.Mode mode = PorterDuff.Mode.ADD;
            f1.k((View[]) Arrays.copyOf(viewArr, viewArr.length));
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final Size i1(float f10) {
        int width = this.f46694f0.getWidth();
        Size size = f10 > 1.0f ? new Size(width, p347qi.a.b(width / f10)) : new Size(p347qi.a.b(width * f10), width);
        AbstractC5995la abstractC5995la = this.f46690b0;
        if (abstractC5995la != null) {
            abstractC5995la.f72895p0.setTransform(this.f46695g0);
            return size;
        }
        kotlin.jvm.internal.l.m("songViewBinding");
        throw null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final PlayerTransitionImageView m1() {
        AbstractC5995la abstractC5995la = this.f46690b0;
        if (abstractC5995la == null) {
            return null;
        }
        if (abstractC5995la != null) {
            return abstractC5995la.f72878Y;
        }
        kotlin.jvm.internal.l.m("songViewBinding");
        throw null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final CustomMediaRouteButton n1() {
        AbstractC5995la abstractC5995la = this.f46690b0;
        if (abstractC5995la != null) {
            return abstractC5995la.f72891l0.f73511Z;
        }
        return null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    /* JADX INFO: renamed from: o1, reason: from getter */
    public final View[] getF46487D0() {
        return this.f46699k0;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        S1();
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f46698j0 = bundle.getBoolean(f46687t0, false);
        }
        e1 e1Var = this.f46816a;
        e1Var.f46409d0 = PlayerMainFragment.l.SONG;
        e1Var.f46412g0 = R1();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 8;
        int i11 = 3;
        int i12 = 2;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        postponeEnterTransition(1L, TimeUnit.SECONDS);
        com.apple.android.music.player.E0 e10 = new com.apple.android.music.player.E0(null, this.f46816a);
        this.f46691c0 = e10;
        AbstractC5995la abstractC5995la = (AbstractC5995la) androidx.databinding.g.d(inflater, R.layout.music_player, viewGroup, false, e10);
        this.f46690b0 = abstractC5995la;
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        abstractC5995la.f72878Y.setOnResourceAction(new J4.L(this));
        AbstractC5995la abstractC5995la2 = this.f46690b0;
        if (abstractC5995la2 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        abstractC5995la2.f72878Y.setOnLoadFailedAction(new G8.e(this, i11));
        AbstractC5995la abstractC5995la3 = this.f46690b0;
        if (abstractC5995la3 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        Aa aa2 = abstractC5995la3.f72883d0;
        ImageView imageView = aa2.f69559X;
        AbstractC5949ie abstractC5949ie = aa2.f69561Z;
        this.f46699k0 = new View[]{abstractC5995la3.f72888i0, abstractC5995la3.f72887h0, imageView, abstractC5949ie.f72653Y, abstractC5949ie.f72654Z, abstractC5949ie.f72652X, abstractC5995la3.f72881b0, abstractC5995la3.f72894o0, abstractC5995la3.f72893n0, abstractC5995la3.f72891l0.f30564d};
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(requireContext().getColor(R.color.player_vibrant_primary));
        kotlin.jvm.internal.l.f(colorStateListValueOf, "valueOf(...)");
        AbstractC5995la abstractC5995la4 = this.f46690b0;
        if (abstractC5995la4 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        abstractC5995la4.f72883d0.f69561Z.f72653Y.setImageTintList(colorStateListValueOf);
        AbstractC5995la abstractC5995la5 = this.f46690b0;
        if (abstractC5995la5 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        abstractC5995la5.f72883d0.f69561Z.f72654Z.setImageTintList(colorStateListValueOf);
        AbstractC5995la abstractC5995la6 = this.f46690b0;
        if (abstractC5995la6 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        abstractC5995la6.f72883d0.f69561Z.f72652X.setImageTintList(colorStateListValueOf);
        AbstractC5995la abstractC5995la7 = this.f46690b0;
        if (abstractC5995la7 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        abstractC5995la7.r0(this.f46817b);
        AbstractC5995la abstractC5995la8 = this.f46690b0;
        if (abstractC5995la8 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        abstractC5995la8.q0(this.f46816a);
        AbstractC5995la abstractC5995la9 = this.f46690b0;
        if (abstractC5995la9 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        View[] viewArr = {abstractC5995la9.f72878Y, abstractC5995la9.f72895p0};
        for (int i13 = 0; i13 < 2; i13++) {
            View view = viewArr[i13];
            view.setClipToOutline(true);
            view.setOutlineProvider(new d());
        }
        AbstractC5995la abstractC5995la10 = this.f46690b0;
        if (abstractC5995la10 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        this.f46695g0 = abstractC5995la10.f72895p0.getTransform(this.f46695g0);
        requireContext().getColor(R.color.player_vibrant_secondary);
        w1();
        androidx.lifecycle.C viewLifecycleOwner = getViewLifecycleOwner();
        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        int i14 = T0.f51187a;
        c receiver = this.f46700l0;
        kotlin.jvm.internal.l.g(receiver, "receiver");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        AppleMusicApplication.a.a().registerReceiver(receiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        viewLifecycleOwner.getLifecycle().a(new S0(receiver));
        AbstractC5995la abstractC5995la11 = this.f46690b0;
        if (abstractC5995la11 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        AbstractC6122t2 abstractC6122t2 = abstractC5995la11.f72891l0;
        this.f46817b.addOnPropertyChangedCallback(new C3914k(this, abstractC6122t2.f73516e0, abstractC6122t2.f73521j0, abstractC6122t2.f73509X));
        AbstractC5995la abstractC5995la12 = this.f46690b0;
        if (abstractC5995la12 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        abstractC5995la12.f30564d.post(new Runnable() { // from class: com.apple.android.music.player.fragment.v0
            @Override // java.lang.Runnable
            public final void run() {
                PlayerSongViewFragment playerSongViewFragment = this.f46895a;
                AbstractC5995la abstractC5995la13 = playerSongViewFragment.f46690b0;
                if (abstractC5995la13 == null) {
                    kotlin.jvm.internal.l.m("songViewBinding");
                    throw null;
                }
                FrameLayout artworkContainer = abstractC5995la13.f72877X;
                kotlin.jvm.internal.l.f(artworkContainer, "artworkContainer");
                if (artworkContainer.getWidth() > 0 && artworkContainer.getHeight() > 0) {
                    playerSongViewFragment.f46694f0 = new Size(artworkContainer.getWidth(), artworkContainer.getHeight());
                    return;
                }
                AbstractC5995la abstractC5995la14 = playerSongViewFragment.f46690b0;
                if (abstractC5995la14 != null) {
                    abstractC5995la14.f72877X.getViewTreeObserver().addOnGlobalLayoutListener(new J0(playerSongViewFragment));
                } else {
                    kotlin.jvm.internal.l.m("songViewBinding");
                    throw null;
                }
            }
        });
        AbstractC5995la abstractC5995la13 = this.f46690b0;
        if (abstractC5995la13 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        abstractC5995la13.f72885f0.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.player.fragment.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str = PlayerSongViewFragment.f46687t0;
                Context activity = this.f46897a.getActivity();
                if (activity == null) {
                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
                    activity = AppleMusicApplication.a.a();
                }
                Intent intentA = G8.m.a(activity, FullScreenVideoActivity.class, "startEnterTransition", R.anim.activity_fade_in);
                intentA.putExtra("startExitTransition", R.anim.activity_fade_out);
                if (!(activity instanceof Activity)) {
                    activity.startActivity(intentA);
                } else {
                    int i15 = FullScreenVideoActivity.f47214n0;
                    ((Activity) activity).startActivityForResult(intentA, R.id.full_screen_video_activity_request_code);
                }
            }
        });
        AbstractC5995la abstractC5995la14 = this.f46690b0;
        if (abstractC5995la14 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        abstractC5995la14.f72878Y.f46101h0.observe(getViewLifecycleOwner(), new C3387v(this, 1));
        AbstractC5995la abstractC5995la15 = this.f46690b0;
        if (abstractC5995la15 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        abstractC5995la15.f72891l0.s0(new View.OnClickListener() { // from class: com.apple.android.music.player.fragment.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str = PlayerSongViewFragment.f46687t0;
                boolean zA = C5120i0.a();
                PlayerSongViewFragment playerSongViewFragment = this.f46900a;
                if (!zA) {
                    e1 e1Var = playerSongViewFragment.f46816a;
                    Context context = view2.getContext();
                    e1Var.getClass();
                    e1.L0(context);
                    return;
                }
                AbstractC5995la abstractC5995la16 = playerSongViewFragment.f46690b0;
                if (abstractC5995la16 == null) {
                    kotlin.jvm.internal.l.m("songViewBinding");
                    throw null;
                }
                boolean zIsSelected = abstractC5995la16.f72891l0.f73515d0.isSelected();
                AbstractC5995la abstractC5995la17 = playerSongViewFragment.f46690b0;
                if (abstractC5995la17 == null) {
                    kotlin.jvm.internal.l.m("songViewBinding");
                    throw null;
                }
                abstractC5995la17.f72891l0.f73515d0.setSelected(!zIsSelected);
                if (!zIsSelected) {
                    C5120i0.o(false);
                    e1 e1Var2 = playerSongViewFragment.f46816a;
                    Context context2 = view2.getContext();
                    e1Var2.getClass();
                    e1.L0(context2);
                    return;
                }
                AbstractC5995la abstractC5995la18 = playerSongViewFragment.f46690b0;
                if (abstractC5995la18 == null) {
                    kotlin.jvm.internal.l.m("songViewBinding");
                    throw null;
                }
                abstractC5995la18.f72891l0.r0(Boolean.FALSE);
                AbstractC5995la abstractC5995la19 = playerSongViewFragment.f46690b0;
                if (abstractC5995la19 != null) {
                    abstractC5995la19.f72891l0.f73515d0.setEnabled(false);
                } else {
                    kotlin.jvm.internal.l.m("songViewBinding");
                    throw null;
                }
            }
        });
        Object enterTransition = getEnterTransition();
        p433v5.p pVar = enterTransition instanceof p433v5.p ? (p433v5.p) enterTransition : null;
        if (pVar != null) {
            pVar.a(new K0(this));
        }
        Object sharedElementEnterTransition = getSharedElementEnterTransition();
        p433v5.p pVar2 = sharedElementEnterTransition instanceof p433v5.p ? (p433v5.p) sharedElementEnterTransition : null;
        if (pVar2 != null) {
            pVar2.a(new L0(this));
        }
        AbstractC5995la abstractC5995la16 = this.f46690b0;
        if (abstractC5995la16 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        MaterialCardView fullplayerSongImage = abstractC5995la16.f72886g0;
        kotlin.jvm.internal.l.f(fullplayerSongImage, "fullplayerSongImage");
        ViewTreeObserverOnPreDrawListenerC6775t.a(fullplayerSongImage, new U2(fullplayerSongImage, i12, this));
        if (C4153i.t()) {
            R1().getMostRecentReactionsListLiveData().observe(getViewLifecycleOwner(), new PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0(new Ba.a0(this, i10)));
            R1().getShowEmojiBarLiveData().observe(getViewLifecycleOwner(), new PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0(new p308oi.l() { // from class: com.apple.android.music.player.fragment.y0
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    Attributes attributes;
                    int i15 = 4;
                    Boolean bool = (Boolean) obj;
                    String str = PlayerSongViewFragment.f46687t0;
                    PlayerSongViewFragment playerSongViewFragment = this.f46903a;
                    if (playerSongViewFragment.R1().getReactionList().isEmpty()) {
                        AbstractC5995la abstractC5995la17 = playerSongViewFragment.f46690b0;
                        if (abstractC5995la17 == null) {
                            kotlin.jvm.internal.l.m("songViewBinding");
                            throw null;
                        }
                        EmojiBar emojiBar = (EmojiBar) abstractC5995la17.f72882c0.f70970Y.findViewById(R.id.now_playing_emoji_bar_id);
                        if (emojiBar != null) {
                            playerSongViewFragment.Z1(emojiBar);
                        } else if (bool.booleanValue()) {
                            AbstractC5995la abstractC5995la18 = playerSongViewFragment.f46690b0;
                            if (abstractC5995la18 == null) {
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw null;
                            }
                            abstractC5995la18.f72882c0.f70970Y.setVisibility(0);
                            Context contextRequireContext = playerSongViewFragment.requireContext();
                            kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                            EmojiBar emojiBar2 = new EmojiBar(contextRequireContext);
                            emojiBar2.setId(R.id.now_playing_emoji_bar_id);
                            MediaEntity currentUsersReaction = playerSongViewFragment.R1().getCurrentUsersReaction();
                            emojiBar2.setSelectedEmoji((currentUsersReaction == null || (attributes = currentUsersReaction.getAttributes()) == null) ? null : attributes.getReaction());
                            AbstractC5995la abstractC5995la19 = playerSongViewFragment.f46690b0;
                            if (abstractC5995la19 == null) {
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw null;
                            }
                            abstractC5995la19.f72882c0.f70969X.addView(emojiBar2);
                            AbstractC5995la abstractC5995la20 = playerSongViewFragment.f46690b0;
                            if (abstractC5995la20 == null) {
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw null;
                            }
                            MaterialCardView bubbleTipCard = abstractC5995la20.f72882c0.f70969X;
                            kotlin.jvm.internal.l.f(bubbleTipCard, "bubbleTipCard");
                            bubbleTipCard.addOnLayoutChangeListener(new G0(playerSongViewFragment));
                            AbstractC5995la abstractC5995la21 = playerSongViewFragment.f46690b0;
                            if (abstractC5995la21 == null) {
                                kotlin.jvm.internal.l.m("songViewBinding");
                                throw null;
                            }
                            abstractC5995la21.f72884e0.setOnClickListener(new com.apple.android.music.collection.mediaapi.fragment.Q(playerSongViewFragment, i15));
                            emojiBar2.getOnEmojiBarEmojiSelectedLiveData().observe(playerSongViewFragment.getViewLifecycleOwner(), new PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0(new Y9.g(playerSongViewFragment, i15, emojiBar2)));
                        }
                    } else {
                        ReactionsFragment reactionsFragment = new ReactionsFragment();
                        Bundle bundle2 = new Bundle();
                        bundle2.putSerializable("mediaentity_item", playerSongViewFragment.R1().getTrack());
                        bundle2.putLong("medialibrary_playlist_item_pid", playerSongViewFragment.f46818c.getPlaylistItemPersistentId());
                        bundle2.putLong("medialibrary_pid", playerSongViewFragment.R1().getPlaylistPersistentId());
                        reactionsFragment.setArguments(bundle2);
                        reactionsFragment.show(playerSongViewFragment.getParentFragmentManager(), Association.REACTIONS_ASSOCIATION_KEY);
                        p221k8.V.e(playerSongViewFragment, "reaction_fragment", new E1(playerSongViewFragment, 1));
                    }
                    return Unit.f62964a;
                }
            }));
        }
        AbstractC5995la abstractC5995la17 = this.f46690b0;
        if (abstractC5995la17 == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        View view2 = abstractC5995la17.f30564d;
        kotlin.jvm.internal.l.f(view2, "getRoot(...)");
        return view2;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC5995la abstractC5995la = this.f46690b0;
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        g1.b(abstractC5995la.f72895p0);
        int i10 = T0.f51187a;
        c receiver = this.f46700l0;
        kotlin.jvm.internal.l.g(receiver, "receiver");
        try {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            AppleMusicApplication.a.a().unregisterReceiver(receiver);
        } catch (IllegalArgumentException unused) {
        }
        R1().getMostRecentReactionsListLiveData().removeObservers(getViewLifecycleOwner());
        R1().getShowEmojiBarLiveData().removeObservers(getViewLifecycleOwner());
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    @Override // com.apple.android.music.player.fragment.AbstractC3918m, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        Q1().enablePlayerBackgroundAnimation(!(g1.d(this.f46818c, Q1().getPlayerAspectRatio(), EditorialVideo.Flavor.DETAIL_TALL) != null) || z10);
        if (z10) {
            X1(Q1().getPlayerAspectRatio());
            return;
        }
        S1();
        Y1(Q1().getPlayerAspectRatio(), z10);
        if (h1(3)) {
            V1();
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        Y1(Q1().getPlayerAspectRatio(), isHidden());
        if (this.f46698j0 && !this.f46696h0 && !this.f46697i0) {
            this.f46813V.post(new R1.a(this, 3));
        } else if (!isHidden() && h1(3) && this.f46693e0) {
            V1();
        }
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle outState) {
        kotlin.jvm.internal.l.g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean(f46687t0, this.f46698j0);
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
        super.onStop();
        X1(Q1().getPlayerAspectRatio());
        C3890e.G(this.f46688Z);
        C3890e.H(this.f46689a0);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        Object parent = view.getParent();
        kotlin.jvm.internal.l.e(parent, "null cannot be cast to non-null type android.view.View");
        this.f46703o0 = (Z4) androidx.databinding.g.c((View) parent);
        V1();
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    /* JADX INFO: renamed from: p1, reason: from getter */
    public final Size getF46694f0() {
        return this.f46694f0;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final N8.e q1() {
        ActivityC2871t activity = getActivity();
        TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
        if (topNavigationActivity == null) {
            return null;
        }
        N8.q qVarY0 = topNavigationActivity.Y0();
        if (qVarY0 == null) {
            qVarY0 = new N8.b();
        }
        boolean z10 = C5120i0.a() || !f1.i(this.f46818c);
        return new N8.e(z10 ? "LyricsNone" : "undefined", LocaleUtil.getSystemLyricsLanguage(), Boolean.valueOf(z10), qVarY0);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final SparseArray<Runnable> r1(Message msg) {
        kotlin.jvm.internal.l.g(msg, "msg");
        return null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final CustomTextView s1() {
        AbstractC5995la abstractC5995la = this.f46690b0;
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        CustomTextView subtitle = abstractC5995la.f72893n0;
        kotlin.jvm.internal.l.f(subtitle, "subtitle");
        return subtitle;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final CustomTextView t1() {
        AbstractC5995la abstractC5995la = this.f46690b0;
        if (abstractC5995la == null) {
            kotlin.jvm.internal.l.m("songViewBinding");
            throw null;
        }
        CustomTextView title = abstractC5995la.f72894o0;
        kotlin.jvm.internal.l.f(title, "title");
        return title;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final TextureView u1() {
        AbstractC5995la abstractC5995la = this.f46690b0;
        if (abstractC5995la != null) {
            boolean zIsAvailable = this.f46821f;
            if (!zIsAvailable && abstractC5995la != null && (abstractC5995la.f72895p0.getSurfaceTextureListener() instanceof Y7.d)) {
                AbstractC5995la abstractC5995la2 = this.f46690b0;
                if (abstractC5995la2 == null) {
                    kotlin.jvm.internal.l.m("songViewBinding");
                    throw null;
                }
                zIsAvailable = abstractC5995la2.f72895p0.isAvailable();
            }
            if (zIsAvailable) {
                AbstractC5995la abstractC5995la3 = this.f46690b0;
                if (abstractC5995la3 != null) {
                    return abstractC5995la3.f72895p0;
                }
                kotlin.jvm.internal.l.m("songViewBinding");
                throw null;
            }
        }
        return null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    /* JADX INFO: renamed from: v1, reason: from getter */
    public final Matrix getF46695g0() {
        return this.f46695g0;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final boolean x1() {
        return true;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void y1(int i10) {
        super.y1(i10);
        X1(Q1().getPlayerAspectRatio());
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void z1(int i10) {
        super.z1(i10);
        Y1(Q1().getPlayerAspectRatio(), isHidden());
        if (!isResumed() || isHidden()) {
            return;
        }
        if (!R1().getReactionList().isEmpty()) {
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
            AbstractC5995la abstractC5995la = this.f46690b0;
            if (abstractC5995la == null) {
                kotlin.jvm.internal.l.m("songViewBinding");
                throw null;
            }
            FrameLayout editReactionView = abstractC5995la.f72883d0.f69560Y;
            kotlin.jvm.internal.l.f(editReactionView, "editReactionView");
            AbstractC5995la abstractC5995la2 = this.f46690b0;
            if (abstractC5995la2 == null) {
                kotlin.jvm.internal.l.m("songViewBinding");
                throw null;
            }
            FrameLayout emojiContainer = abstractC5995la2.f72884e0;
            kotlin.jvm.internal.l.f(emojiContainer, "emojiContainer");
            N1(contextRequireContext, editReactionView, emojiContainer, R1().getMostRecentReactions(3, null));
        }
        if (this.f46693e0) {
            V1();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }
    }
}
