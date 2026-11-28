package com.apple.android.music.player.fragment;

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
import androidx.databinding.C8878g;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.room.RunnableC9460C;
import bi.C10056H;
import bi.C10076o;
import bi.C10085x;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC10918Q;
import com.apple.android.music.commerce.fragments.C11400v;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.EmojiModel;
import com.apple.android.music.common.ReactionsFragment;
import com.apple.android.music.common.actionsheet.ReactionsViewModel;
import com.apple.android.music.common.activity.TopNavigationActivity;
import com.apple.android.music.common.views.C12120Z;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.EmojiKeyboard;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Association;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.metrics.C13330a;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.Playlist;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.player.C13592E0;
import com.apple.android.music.player.C13616P;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13653e;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.player.C13820g1;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton;
import com.apple.android.music.player.viewmodel.EmojiBar;
import com.apple.android.music.player.viewmodel.PlayerCoverArtViewModel;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.C15483B0;
import com.apple.android.music.utils.C15495G;
import com.apple.android.music.utils.C15520S0;
import com.apple.android.music.utils.C15527T0;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.material.card.MaterialCardView;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p028B6.EnumC0244a;
import p032Ba.C0304a0;
import p035Bd.C0354c;
import p118F9.C1363i;
import p138G8.C1584e;
import p138G8.C1592m;
import p196J4.C2544B;
import p196J4.C2594L;
import p196J4.C2628S;
import p196J4.C2775r4;
import p196J4.C2799v4;
import p196J4.C2806x;
import p253M0.C3586s;
import p282N8.C3930b;
import p282N8.C3933e;
import p282N8.InterfaceC3945q;
import p345Q9.C4762f;
import p358R1.RunnableC4922a;
import p368Rb.C5061g;
import p371Re.RunnableC5215U2;
import p377S.C5526E1;
import p505Y7.InterfaceC7942a;
import p505Y7.TextureViewSurfaceTextureListenerC7945d;
import p507Y9.C7956g;
import p533Zf.InterfaceFutureC8297q;
import p658gc.C18715d;
import p671ha.InterfaceC18895e;
import p712ja.C19441i0;
import p712ja.C19465u0;
import p731k8.C19754V;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC21880Aa;
import p829q8.AbstractC22275Xf;
import p829q8.AbstractC22298Z4;
import p829q8.AbstractC22469ie;
import p829q8.AbstractC22519la;
import p829q8.AbstractC22647t2;
import p837qi.C22829a;
import p865s3.AbstractC23015a;
import p910v5.AbstractC23659p;
import p943x2.ViewTreeObserverOnPreDrawListenerC24898t;
import p987z3.C25721W;
import p987z3.C25738q;
import p987z3.C25746y;
import p987z3.InterfaceC25705F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;", "Lcom/apple/android/music/player/fragment/m;", "Lha/e;", "<init>", "()V", "b", "PlayerListener", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlayerSongViewFragment extends AbstractC13790m implements InterfaceC18895e {

    /* JADX INFO: renamed from: t0 */
    public static final String f47959t0 = C0002c.m10d(C19965G.f64588a.mo26494b(PlayerSongViewFragment.class).mo26514h(), ".DO_HANDLE_LYRICS_RETURN");

    /* JADX INFO: renamed from: b0 */
    public AbstractC22519la f47962b0;

    /* JADX INFO: renamed from: c0 */
    public C13592E0 f47963c0;

    /* JADX INFO: renamed from: d0 */
    public BaseContentItem f47964d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f47965e0;

    /* JADX INFO: renamed from: g0 */
    public Matrix f47967g0;

    /* JADX INFO: renamed from: h0 */
    public boolean f47968h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f47969i0;

    /* JADX INFO: renamed from: j0 */
    public boolean f47970j0;

    /* JADX INFO: renamed from: k0 */
    public View[] f47971k0;

    /* JADX INFO: renamed from: m0 */
    public final C9163d0 f47973m0;

    /* JADX INFO: renamed from: n0 */
    public final C9163d0 f47974n0;

    /* JADX INFO: renamed from: o0 */
    public AbstractC22298Z4 f47975o0;

    /* JADX INFO: renamed from: p0 */
    public PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3 f47976p0;

    /* JADX INFO: renamed from: q0 */
    public Animator f47977q0;

    /* JADX INFO: renamed from: r0 */
    public EmojiKeyboard f47978r0;

    /* JADX INFO: renamed from: s0 */
    public final C2628S f47979s0;

    /* JADX INFO: renamed from: Z */
    public final PlayerListener f47960Z = new PlayerListener();

    /* JADX INFO: renamed from: a0 */
    public final C13748b f47961a0 = new C13748b();

    /* JADX INFO: renamed from: f0 */
    public Size f47966f0 = new Size(0, 0);

    /* JADX INFO: renamed from: l0 */
    public final C13749c f47972l0 = new C13749c();

    /* JADX INFO: compiled from: MusicApp */
    public final class PlayerListener implements InterfaceC25705F.c {
        public PlayerListener() {
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r4v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX INFO: renamed from: i */
        public final void m17427i(float f10, int i10, int i11) {
            String str = PlayerSongViewFragment.f47959t0;
            PlayerSongViewFragment playerSongViewFragment = PlayerSongViewFragment.this;
            float playerAspectRatio = playerSongViewFragment.m17414Q1().getPlayerAspectRatio();
            boolean z10 = false;
            boolean z11 = C13820g1.m17455d(playerSongViewFragment.f48090c, playerAspectRatio, EditorialVideo.Flavor.DETAIL_SQUARE) != null;
            boolean z12 = C13820g1.m17455d(playerSongViewFragment.f48090c, playerAspectRatio, EditorialVideo.Flavor.DETAIL_TALL) != null;
            if (playerSongViewFragment.f48090c != null && z11 && !z12) {
                z10 = true;
            }
            if ((i10 <= 0 || i11 <= 0) && z10) {
                return;
            }
            playerSongViewFragment.m17444M1(f10, i10, i11);
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onEvents(InterfaceC25705F player, InterfaceC25705F.b bVar) {
            C19981l.m26525g(player, "player");
            C25738q c25738q = bVar.f88380a;
            boolean zM32148a = c25738q.m32148a(4, 5);
            PlayerSongViewFragment playerSongViewFragment = PlayerSongViewFragment.this;
            if (zM32148a) {
                int iM17309b = C13658f1.m17309b(player.getPlaybackState(), player.getPlayWhenReady());
                C13638Y0 c13638y0 = playerSongViewFragment.f48089b;
                c13638y0.f47577d = iM17309b;
                c13638y0.notifyPropertyChanged(326);
                playerSongViewFragment.m17442K1();
                C13655e1 c13655e1 = playerSongViewFragment.f48088a;
                C13638Y0 c13638y1 = playerSongViewFragment.f48089b;
                c13655e1.f47672V = c13638y1;
                AbstractC22519la abstractC22519la = playerSongViewFragment.f47962b0;
                if (abstractC22519la == null) {
                    C19981l.m26531m("songViewBinding");
                    throw null;
                }
                abstractC22519la.mo28975r0(c13638y1);
                if (iM17309b == 0 || iM17309b == 1) {
                    playerSongViewFragment.f48085V.sendEmptyMessageDelayed(R.id.message_update_progress, 100L);
                }
                C25721W c25721wMo4084O = player.mo4084O();
                C19981l.m26524f(c25721wMo4084O, "getVideoSize(...)");
                m17427i(c25721wMo4084O.f88620c, c25721wMo4084O.f88618a, c25721wMo4084O.f88619b);
                C2806x mediaBrowser = playerSongViewFragment.getMediaBrowser();
                if (mediaBrowser != null) {
                    Bundle bundleM4108g = mediaBrowser.m4108g();
                    C19981l.m26524f(bundleM4108g, "getSessionExtras(...)");
                    playerSongViewFragment.f48089b.m17276k(bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, false));
                    C13638Y0 c13638y2 = playerSongViewFragment.f48089b;
                    bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_CAN_SET_RADIO_LIKE_STATE, false);
                    c13638y2.notifyPropertyChanged(C13449BR.likeEnabled);
                } else {
                    playerSongViewFragment.f48089b.m17276k(false);
                    playerSongViewFragment.f48089b.notifyPropertyChanged(C13449BR.likeEnabled);
                    C13638Y0 c13638y3 = playerSongViewFragment.f48089b;
                    c13638y3.f47567T = -1;
                    c13638y3.notifyPropertyChanged(30);
                    C13638Y0 c13638y4 = playerSongViewFragment.f48089b;
                    c13638y4.f47568U = -1;
                    c13638y4.notifyPropertyChanged(31);
                    C13638Y0 c13638y5 = playerSongViewFragment.f48089b;
                    c13638y5.f47569V = null;
                    c13638y5.notifyPropertyChanged(81);
                    C13638Y0 c13638y6 = playerSongViewFragment.f48089b;
                    c13638y6.f47570W = -1;
                    c13638y6.notifyPropertyChanged(33);
                    C13638Y0 c13638y7 = playerSongViewFragment.f48089b;
                    c13638y7.f47571X = AudioCapability.Undefined.getValue();
                    c13638y7.notifyPropertyChanged(32);
                }
                ComponentCallbacksC9028o parentFragment = playerSongViewFragment.getParentFragment();
                PlayerMainFragment playerMainFragment = parentFragment instanceof PlayerMainFragment ? (PlayerMainFragment) parentFragment : null;
                if (playerMainFragment != null) {
                    playerMainFragment.m17397o1();
                }
            }
            if (c25738q.m32148a(4, 5, 0)) {
                C13658f1.m17317j(player, playerSongViewFragment.f48089b);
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
        @Override // p987z3.InterfaceC25705F.c
        public final void onMediaMetadataChanged(final C25746y mediaMetadata) throws Throwable {
            boolean z10;
            Throwable th2;
            float f10;
            ViewSwitcher viewSwitcher;
            ?? r10;
            ?? r11;
            AbstractC22275Xf abstractC22275XfM17411P1;
            ?? r12;
            boolean z11;
            AbstractC22298Z4 abstractC22298Z4;
            AbstractC22275Xf abstractC22275XfM17411P2;
            boolean z12;
            final ?? r13;
            float f11;
            ?? r14;
            int i10;
            ViewSwitcher viewSwitcher2;
            Object obj;
            Object obj2;
            ViewSwitcher viewSwitcher3;
            C13592E0 c13592e0;
            AbstractC22519la abstractC22519la;
            Bundle bundleM4108g;
            int i11 = 1;
            C19981l.m26525g(mediaMetadata, "mediaMetadata");
            String str = PlayerSongViewFragment.f47959t0;
            final ?? r15 = PlayerSongViewFragment.this;
            float playerAspectRatio = r15.m17414Q1().getPlayerAspectRatio();
            C2806x mediaBrowser = r15.getMediaBrowser();
            if (mediaBrowser != null && (bundleM4108g = mediaBrowser.m4108g()) != null) {
                r15.f48089b.m17276k(bundleM4108g.getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, false));
            }
            if (playerAspectRatio <= 0.0f) {
                final AbstractC9138H playerSizeResult = r15.m17414Q1().getPlayerSizeResult();
                PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3 playerSongViewFragment$PlayerListener$onMediaMetadataChanged$3 = r15.f47976p0;
                if (playerSongViewFragment$PlayerListener$onMediaMetadataChanged$3 != null) {
                    playerSizeResult.removeObserver(playerSongViewFragment$PlayerListener$onMediaMetadataChanged$3);
                }
                ?? r16 = new InterfaceC9141K<Size>() { // from class: com.apple.android.music.player.fragment.PlayerSongViewFragment$PlayerListener$onMediaMetadataChanged$3
                    @Override // androidx.lifecycle.InterfaceC9141K
                    public void onChanged(Size value) throws Throwable {
                        C19981l.m26525g(value, "value");
                        PlayerCoverArtViewModel.INSTANCE.getClass();
                        if (((value.equals(PlayerCoverArtViewModel.PLAYER_SIZE_UNINITIALIZED) || value.getHeight() == 0) ? 0.0f : value.getWidth() / value.getHeight()) > 0.0f) {
                            playerSizeResult.removeObserver(this);
                            r15.f47976p0 = null;
                            this.onMediaMetadataChanged(mediaMetadata);
                        }
                    }
                };
                if (r15.isAdded()) {
                    playerSizeResult.observe(r15.getViewLifecycleOwner(), r16);
                }
                r15.f47976p0 = r16;
                return;
            }
            PlaybackItem playbackItemM17259b = C13616P.m17259b(mediaMetadata);
            if (C13658f1.m17315h(playbackItemM17259b, r15.f48090c) || C13820g1.m17457f(playbackItemM17259b, playerAspectRatio, r15.f48090c)) {
                Size playerSize = r15.m17414Q1().getPlayerSize();
                BaseContentItem baseContentItemM17258a = C13616P.m17258a(mediaMetadata);
                int width = playerSize.getWidth();
                int height = playerSize.getHeight();
                ActivityC9033t activity = r15.getActivity();
                if (activity == null || activity.isDestroyed()) {
                    return;
                }
                C13638Y0 c13638y0 = r15.f48089b;
                Long l = mediaMetadata.f89117h;
                c13638y0.f47576c = l != null ? (int) (l.longValue() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)) : 0;
                c13638y0.notifyPropertyChanged(122);
                c13638y0.notifyPropertyChanged(C13449BR.totalTime);
                c13638y0.notifyPropertyChanged(C13449BR.elapsedTimeFormatted);
                c13638y0.notifyPropertyChanged(C13449BR.totalTimeFormatted);
                C13638Y0 c13638y1 = r15.f48089b;
                Bundle bundle = mediaMetadata.f89108J;
                c13638y1.f47565M = bundle != null ? bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_FROM_CONTINUOUS_PLAYBACK) : false;
                r15.f47964d0 = C13616P.m17258a(mediaMetadata);
                float f12 = width;
                float f13 = f12 / height;
                ?? r17 = r15.f48090c;
                EditorialVideo.Flavor flavor = EditorialVideo.Flavor.DETAIL_TALL;
                String strM17455d = C13820g1.m17455d(r17, f13, flavor);
                ?? r18 = r15.f48090c;
                EditorialVideo.Flavor flavor2 = EditorialVideo.Flavor.DETAIL_SQUARE;
                String strM17455d2 = C13820g1.m17455d(r18, f13, flavor2);
                r15.f48090c = (BaseContentItem) C13658f1.m17311d(mediaMetadata, r15.f48090c, r15.f47979s0);
                C13655e1 c13655e1 = r15.f48088a;
                if (c13655e1 != null) {
                    BaseContentItem baseContentItem = r15.f47964d0;
                    if (bundle != null) {
                        c13655e1.f47677a0 = bundle.getInt(MediaSessionConstants.METADATA_KEY_MEDIA_ITEM_TYPE);
                    }
                    c13655e1.f42895j = baseContentItem;
                    Unit unit = Unit.f64582a;
                }
                AbstractC22519la abstractC22519la2 = r15.f47962b0;
                ?? r19 = r15;
                if (abstractC22519la2 != null) {
                    EmojiBar emojiBar = (EmojiBar) abstractC22519la2.f74590c0.f72678Y.findViewById(R.id.now_playing_emoji_bar_id);
                    if (emojiBar != null) {
                        th2 = null;
                        r15.getChildFragmentManager().f31348k.remove("result_emojikeyboard");
                        AbstractC8989G.m12151M(2);
                        r15.m17417T1(emojiBar);
                        AbstractC22519la abstractC22519la3 = r15.f47962b0;
                        if (abstractC22519la3 == null) {
                            C19981l.m26531m("songViewBinding");
                            throw null;
                        }
                        abstractC22519la3.f74590c0.f72677X.removeView(emojiBar);
                    } else {
                        th2 = null;
                    }
                    EmojiKeyboard emojiKeyboard = r15.f47978r0;
                    if (emojiKeyboard != null) {
                        ExtensionsKt.m19317w(emojiKeyboard);
                        Unit unit2 = Unit.f64582a;
                    }
                    ?? r20 = r15.f47962b0;
                    if (r20 == 0) {
                        Throwable th3 = th2;
                        C19981l.m26531m("songViewBinding");
                        throw th3;
                    }
                    r20.mo28973p0(r15.f48090c);
                    AbstractC22519la abstractC22519la4 = r15.f47962b0;
                    if (abstractC22519la4 == null) {
                        Throwable th4 = th2;
                        C19981l.m26531m("songViewBinding");
                        throw th4;
                    }
                    abstractC22519la4.mo28972o0(baseContentItemM17258a);
                    ?? string = bundle != null ? bundle.getString(MediaSessionConstants.METADATA_KEY_ARTIST_ID) : th2;
                    ?? r21 = r15.f47962b0;
                    if (r21 == 0) {
                        Throwable th5 = th2;
                        C19981l.m26531m("songViewBinding");
                        throw th5;
                    }
                    r21.setArtistId(string);
                    AbstractC22519la abstractC22519la5 = r15.f47962b0;
                    if (abstractC22519la5 == null) {
                        Throwable th6 = th2;
                        C19981l.m26531m("songViewBinding");
                        throw th6;
                    }
                    abstractC22519la5.m11694n();
                    if (r15.m17446h1(3)) {
                        r15.m17435C1();
                    }
                    String strM17455d3 = C13820g1.m17455d(r15.f48090c, f13, flavor);
                    String strM17455d4 = C13820g1.m17455d(r15.f48090c, f13, flavor2);
                    r15.f48090c.getTitle();
                    r15.f48090c.getArtistName();
                    C19960B c19960b = new C19960B();
                    if (r15.getContext() == null) {
                        f10 = 0.0f;
                    } else if (!(strM17455d3 == null && strM17455d4 == null) && r15.canLoadContent()) {
                        f10 = 0.0f;
                        if (strM17455d4 != null && strM17455d3 == null) {
                            String strM17454c = C13820g1.m17454c(r15.f48090c, f13, flavor2);
                            C13592E0 c13592e1 = r15.f47963c0;
                            AbstractC22519la abstractC22519la6 = r15.f47962b0;
                            if (abstractC22519la6 == null) {
                                C19981l.m26531m("songViewBinding");
                                throw th2;
                            }
                            C13820g1.m17460i(strM17454c, c13592e1, abstractC22519la6.f74586Y, r15.f48090c, false, null);
                        } else if (strM17455d != null) {
                            AbstractC22519la abstractC22519la7 = r15.f47962b0;
                            if (abstractC22519la7 == null) {
                                C19981l.m26531m("songViewBinding");
                                throw th2;
                            }
                            if (abstractC22519la7.f74594g0.getAlpha() == 0.0f) {
                                c13592e0 = r15.f47963c0;
                                abstractC22519la = r15.f47962b0;
                                if (abstractC22519la == null) {
                                    C19981l.m26531m("songViewBinding");
                                    throw th2;
                                }
                                r15.m17437F1(c13592e0, abstractC22519la.f74586Y, r15.f48090c);
                            } else if (r15.isHidden()) {
                                c13592e0 = r15.f47963c0;
                                abstractC22519la = r15.f47962b0;
                                if (abstractC22519la == null) {
                                    C19981l.m26531m("songViewBinding");
                                    throw th2;
                                }
                                r15.m17437F1(c13592e0, abstractC22519la.f74586Y, r15.f48090c);
                            } else {
                                c19960b.f64583a = true;
                            }
                        } else if (r15.isHidden()) {
                            c13592e0 = r15.f47963c0;
                            abstractC22519la = r15.f47962b0;
                            if (abstractC22519la == null) {
                                C19981l.m26531m("songViewBinding");
                                throw th2;
                            }
                            r15.m17437F1(c13592e0, abstractC22519la.f74586Y, r15.f48090c);
                        } else {
                            c19960b.f64583a = true;
                        }
                    } else {
                        C13592E0 c13592e2 = r15.f47963c0;
                        AbstractC22519la abstractC22519la8 = r15.f47962b0;
                        if (abstractC22519la8 == null) {
                            C19981l.m26531m("songViewBinding");
                            throw th2;
                        }
                        f10 = 0.0f;
                        r15.m17437F1(c13592e2, abstractC22519la8.f74586Y, r15.f48090c);
                    }
                    if (strM17455d3 == null || !r15.canLoadContent()) {
                        Animator animator = r15.f47977q0;
                        if (animator != null) {
                            animator.cancel();
                        }
                        if (r15.isHidden() || !r15.m17446h1(3)) {
                            AbstractC22298Z4 abstractC22298Z5 = r15.f47975o0;
                            if (abstractC22298Z5 != null && (viewSwitcher = abstractC22298Z5.f73401d0) != null) {
                                viewSwitcher.setAlpha(0.0f);
                            }
                            AbstractC22519la abstractC22519la9 = r15.f47962b0;
                            if (abstractC22519la9 == null) {
                                Throwable th7 = th2;
                                C19981l.m26531m("songViewBinding");
                                throw th7;
                            }
                            abstractC22519la9.f74594g0.setAlpha(1.0f);
                            r15.m17414Q1().enablePlayerBackgroundAnimation(true);
                        } else {
                            AbstractC22298Z4 abstractC22298Z6 = r15.f47975o0;
                            Object obj3 = abstractC22298Z6 != null ? abstractC22298Z6.f73401d0 : th2;
                            Property property = View.ALPHA;
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(obj3, (Property<Object, Float>) property, 0.0f);
                            objectAnimatorOfFloat.setDuration(r15.getResources().getInteger(android.R.integer.config_mediumAnimTime));
                            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                            objectAnimatorOfFloat.addListener(new C13666D0(objectAnimatorOfFloat, r15));
                            AbstractC22519la abstractC22519la10 = r15.f47962b0;
                            if (abstractC22519la10 == null) {
                                C19981l.m26531m("songViewBinding");
                                throw th2;
                            }
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(abstractC22519la10.f74594g0, (Property<MaterialCardView, Float>) property, 1.0f);
                            objectAnimatorOfFloat2.setDuration(r15.getResources().getInteger(android.R.integer.config_longAnimTime));
                            objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                            AnimatorSet animatorSet = new AnimatorSet();
                            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                            animatorSet.addListener(new C13664C0(r15));
                            animatorSet.start();
                        }
                        AbstractC22298Z4 abstractC22298Z7 = r15.f47975o0;
                        C13820g1.m17453b((abstractC22298Z7 == null || (abstractC22275XfM17411P1 = PlayerSongViewFragment.m17411P1(abstractC22298Z7)) == null) ? th2 : abstractC22275XfM17411P1.f73300b0);
                        AbstractC22298Z4 abstractC22298Z8 = r15.f47975o0;
                        if (abstractC22298Z8 == null) {
                            r10 = th2;
                        } else {
                            View nextView = abstractC22298Z8.f73401d0.getNextView();
                            if (nextView != null) {
                                DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
                                r11 = (AbstractC22275Xf) ViewDataBinding.m11676o(nextView);
                            } else {
                                r11 = th2;
                            }
                            if (r11 != 0) {
                                r10 = r11.f73300b0;
                            } else {
                                r10 = th2;
                            }
                        }
                        C13820g1.m17453b(r10);
                        if (strM17455d4 == null || !r15.canLoadContent()) {
                            AbstractC22519la abstractC22519la11 = r15.f47962b0;
                            if (abstractC22519la11 == null) {
                                Throwable th8 = th2;
                                C19981l.m26531m("songViewBinding");
                                throw th8;
                            }
                            abstractC22519la11.f74593f0.setVisibility(0);
                            AbstractC22519la abstractC22519la12 = r15.f47962b0;
                            if (abstractC22519la12 == null) {
                                Throwable th9 = th2;
                                C19981l.m26531m("songViewBinding");
                                throw th9;
                            }
                            C13820g1.m17453b(abstractC22519la12.f74603p0);
                            C2806x mediaBrowser2 = r15.getMediaBrowser();
                            if (mediaBrowser2 != null) {
                                C25721W c25721wMo4084O = mediaBrowser2.mo4084O();
                                C19981l.m26524f(c25721wMo4084O, "getVideoSize(...)");
                                if (c25721wMo4084O.f88618a == 0 || c25721wMo4084O.f88619b == 0) {
                                    r15.m17444M1(0.0f, 0, 0);
                                    r12 = r15;
                                } else {
                                    r12 = r15;
                                }
                            } else {
                                r15.m17444M1(0.0f, 0, 0);
                                Unit unit3 = Unit.f64582a;
                                r12 = r15;
                            }
                        } else {
                            AbstractC22519la abstractC22519la13 = r15.f47962b0;
                            if (abstractC22519la13 == null) {
                                C19981l.m26531m("songViewBinding");
                                throw th2;
                            }
                            abstractC22519la13.f74593f0.setVisibility(8);
                            AbstractC22519la abstractC22519la14 = r15.f47962b0;
                            if (abstractC22519la14 == null) {
                                C19981l.m26531m("songViewBinding");
                                throw th2;
                            }
                            if (C13820g1.m17458g(abstractC22519la14.f74603p0, strM17455d4, strM17455d2)) {
                                r15.m17444M1(0.0f, 0, 0);
                                AbstractC22519la abstractC22519la15 = r15.f47962b0;
                                if (abstractC22519la15 == null) {
                                    C19981l.m26531m("songViewBinding");
                                    throw th2;
                                }
                                C13820g1.m17459h(strM17455d4, abstractC22519la15.f74603p0, r15.m17414Q1().getMotionMgrRegistry(), r15.f48090c.getTitle(), null, new C4762f(r15, 6), null);
                            }
                            if (!r15.isResumed() || r15.isHidden() || !r15.m17446h1(3) || r15.m17414Q1().isThermalThrottled() || C19465u0.m25823e()) {
                                r15.m17421X1(f13);
                            } else {
                                r15.m17422Y1(f13, r15.isHidden());
                            }
                            Unit unit4 = Unit.f64582a;
                            r12 = r15;
                        }
                    } else {
                        AbstractC22519la abstractC22519la16 = r15.f47962b0;
                        if (abstractC22519la16 == null) {
                            C19981l.m26531m("songViewBinding");
                            throw th2;
                        }
                        C13820g1.m17453b(abstractC22519la16.f74603p0);
                        if (strM17455d == null) {
                            abstractC22298Z4 = r15.f47975o0;
                            if (abstractC22298Z4 != null) {
                                abstractC22275XfM17411P2 = PlayerSongViewFragment.m17411P1(abstractC22298Z4);
                                r13 = abstractC22275XfM17411P2;
                                z12 = false;
                            } else {
                                z12 = false;
                                r13 = th2;
                            }
                        } else {
                            AbstractC22298Z4 abstractC22298Z9 = r15.f47975o0;
                            if (C19981l.m26520b((abstractC22298Z9 == null || (viewSwitcher3 = abstractC22298Z9.f73401d0) == null) ? th2 : Float.valueOf(viewSwitcher3.getAlpha()), f10)) {
                                abstractC22298Z4 = r15.f47975o0;
                                if (abstractC22298Z4 != null) {
                                    abstractC22275XfM17411P2 = PlayerSongViewFragment.m17411P1(abstractC22298Z4);
                                    r13 = abstractC22275XfM17411P2;
                                    z12 = false;
                                } else {
                                    z12 = false;
                                    r13 = th2;
                                }
                            } else if (strM17455d3.equals(strM17455d)) {
                                AbstractC22298Z4 abstractC22298Z10 = r15.f47975o0;
                                if (abstractC22298Z10 != null) {
                                    abstractC22275XfM17411P2 = PlayerSongViewFragment.m17411P1(abstractC22298Z10);
                                    r13 = abstractC22275XfM17411P2;
                                    z12 = false;
                                } else {
                                    z12 = false;
                                    r13 = th2;
                                }
                            } else {
                                AbstractC22298Z4 abstractC22298Z11 = r15.f47975o0;
                                if (abstractC22298Z11 != null) {
                                    View nextView2 = abstractC22298Z11.f73401d0.getNextView();
                                    if (nextView2 != null) {
                                        DataBinderMapperImpl dataBinderMapperImpl2 = C8878g.f31038a;
                                        obj2 = (AbstractC22275Xf) ViewDataBinding.m11676o(nextView2);
                                    } else {
                                        obj2 = th2;
                                    }
                                    obj = obj2;
                                } else {
                                    obj = th2;
                                }
                                z12 = true;
                                r13 = obj;
                            }
                        }
                        ?? r22 = r13 != 0 ? r13.f73300b0 : th2;
                        if (r22 != 0 && !r22.isAvailable()) {
                            AbstractC22298Z4 abstractC22298Z12 = r15.f47975o0;
                            if (abstractC22298Z12 == null || (viewSwitcher2 = abstractC22298Z12.f73401d0) == null) {
                                i10 = 0;
                            } else {
                                i10 = 0;
                                viewSwitcher2.setVisibility(0);
                                Unit unit5 = Unit.f64582a;
                            }
                            r13.f31017d.setVisibility(i10);
                            if (strM17455d != null) {
                                r13.f31017d.setAlpha(0.0f);
                            }
                        }
                        final C13686N0 c13686n0 = new C13686N0(z12, r15, r13, f13, c19960b);
                        if (C13820g1.m17458g(r22, strM17455d3, strM17455d)) {
                            final C19964F c19964f = new C19964F();
                            if (r22 == 0 || r22.isAvailable()) {
                                f11 = f13;
                                c19964f.f64587a = r15.m17418U1(r13, f11, c13686n0);
                            } else {
                                View view = r13.f31017d;
                                C19981l.m26524f(view, "getRoot(...)");
                                if (!view.isLaidOut() || view.isLayoutRequested()) {
                                    f11 = f13;
                                    view.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC13684M0(c19964f, r15, r13, f13, c13686n0));
                                } else {
                                    c19964f.f64587a = r15.m17418U1(r13, f13, c13686n0);
                                    f11 = f13;
                                }
                            }
                            InterfaceC7942a motionMgrRegistry = r15.m17414Q1().getMotionMgrRegistry();
                            String title = r15.f48090c.getTitle();
                            Size size = new Size(width, C22829a.m29134b(f12 / flavor.getAspectRatio()));
                            final ?? r23 = r22;
                            InterfaceC21222a interfaceC21222a = new InterfaceC21222a() { // from class: com.apple.android.music.player.fragment.B0
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    PlayerTransitionImageView playerTransitionImageView;
                                    String str2 = PlayerSongViewFragment.f47959t0;
                                    PlayerSongViewFragment playerSongViewFragment = r15;
                                    if (!playerSongViewFragment.isHidden()) {
                                        playerSongViewFragment.m17414Q1().enablePlayerBackgroundAnimation(false);
                                    }
                                    AbstractC22275Xf abstractC22275Xf = r13;
                                    C13820g1.m17452a(r23, abstractC22275Xf != null ? abstractC22275Xf.f73296X : null, abstractC22275Xf != null ? abstractC22275Xf.f73297Y : null, null);
                                    if (abstractC22275Xf != null && (playerTransitionImageView = abstractC22275Xf.f73299a0) != null) {
                                        playerTransitionImageView.setVisibility(8);
                                    }
                                    InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) c19964f.f64587a;
                                    if (interfaceC21222a2 != null) {
                                        interfaceC21222a2.invoke();
                                    }
                                    c13686n0.m17325a();
                                    return Unit.f64582a;
                                }
                            };
                            r14 = r15;
                            C13820g1.m17459h(strM17455d3, r23, motionMgrRegistry, title, size, interfaceC21222a, new C5061g(4));
                        } else {
                            f11 = f13;
                            c13686n0.m17325a();
                            r14 = r15;
                        }
                        if (!r14.isResumed() || r14.isHidden() || !r14.m17446h1(3) || r14.m17414Q1().isThermalThrottled() || C19465u0.m25823e()) {
                            r14.m17421X1(f11);
                        } else {
                            r14.m17422Y1(f11, r14.isHidden());
                        }
                        Unit unit6 = Unit.f64582a;
                        r12 = r14;
                    }
                    ?? ValueOf = bundle != null ? Integer.valueOf(bundle.getInt(MediaSessionConstants.METADATA_KEY_CONTAINER_COLLABORATOR_STATUS)) : th2;
                    if (C15564i.m19437t() && bundle != null && bundle.getBoolean(MediaSessionConstants.METADATA_KEY_IS_PLAYLIST_COLLABORATIVE)) {
                        int iM508a = EnumC0244a.Host.m508a();
                        if (ValueOf == 0 || ValueOf.intValue() != iM508a) {
                            int iM508a2 = EnumC0244a.ActiveCollaborator.m508a();
                            if (ValueOf == 0 || ValueOf.intValue() != iM508a2) {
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
                    if (r12.f48081M || z11) {
                        ?? string2 = bundle != null ? bundle.getString(MediaSessionConstants.METADATA_KEY_SOCIAL_PROFILE) : th2;
                        if (string2 != 0) {
                            SocialProfile socialProfileM19280k = C15483B0.m19280k(string2);
                            ?? r24 = r12.f47962b0;
                            if (r24 == 0) {
                                C19981l.m26531m("songViewBinding");
                                throw th2;
                            }
                            r24.mo28979v0(socialProfileM19280k != null ? socialProfileM19280k.getTitle() : th2);
                            ?? r25 = r12.f47962b0;
                            if (r25 == 0) {
                                C19981l.m26531m("songViewBinding");
                                throw th2;
                            }
                            r25.mo28976s0(socialProfileM19280k != null ? socialProfileM19280k.getImageUrl() : th2);
                        } else {
                            ?? r26 = r12.f47962b0;
                            ?? r27 = th2;
                            if (r26 == 0) {
                                C19981l.m26531m("songViewBinding");
                                throw r27;
                            }
                            r26.mo28979v0(r27);
                            ?? r28 = r12.f47962b0;
                            if (r28 == 0) {
                                C19981l.m26531m("songViewBinding");
                                throw r27;
                            }
                            r28.mo28976s0(r27);
                        }
                    }
                    if (z11) {
                        Bundle bundle2 = new Bundle();
                        if (baseContentItemM17258a instanceof Playlist) {
                            bundle2.putLong("medialibrary_pid", ((Playlist) baseContentItemM17258a).getPersistentId());
                        }
                        bundle2.putSerializable("mediaentity_item", r12.f48090c);
                        bundle2.putLong("medialibrary_playlist_item_pid", r12.f48090c.getPlaylistItemPersistentId());
                        boolean arguments = r12.m17415R1().parseArguments(bundle2);
                        AbstractC22519la abstractC22519la17 = r12.f47962b0;
                        if (abstractC22519la17 == null) {
                            C19981l.m26531m("songViewBinding");
                            throw null;
                        }
                        abstractC22519la17.f74591d0.f71268Y.setVisibility(arguments ? 0 : 8);
                        Unit unit7 = Unit.f64582a;
                        r19 = r12;
                    } else {
                        AbstractC22519la abstractC22519la18 = r12.f47962b0;
                        if (abstractC22519la18 == null) {
                            C19981l.m26531m("songViewBinding");
                            throw null;
                        }
                        abstractC22519la18.mo28979v0(null);
                        AbstractC22519la abstractC22519la19 = r12.f47962b0;
                        if (abstractC22519la19 == null) {
                            C19981l.m26531m("songViewBinding");
                            throw null;
                        }
                        abstractC22519la19.f74591d0.f71268Y.setVisibility(8);
                        r12.m17415R1().parseArguments(new Bundle());
                        r19 = r12;
                    }
                }
                C18715d c18715dM24829d = C18715d.m24829d();
                Context context = r19.getContext();
                c18715dM24829d.getClass();
                boolean zM24828c = C18715d.m24828c(context);
                if (zM24828c) {
                    z10 = false;
                } else {
                    ?? r29 = r19.f48090c;
                    if (r29 != 0 ? r29.hasOfflineLyrics() : false) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                if (r19.getContext() != null) {
                    if ((z10 || zM24828c) && C13658f1.m17316i(r19.f48090c) && C19441i0.m25789a()) {
                        C19441i0.m25803o(false);
                        AbstractC22519la abstractC22519la20 = r19.f47962b0;
                        if (abstractC22519la20 == null) {
                            C19981l.m26531m("songViewBinding");
                            throw null;
                        }
                        if (abstractC22519la20.f74599l0.f75223d0.isSelected()) {
                            r19.f48085V.postDelayed(new RunnableC9460C(r19, i11), 500L);
                        }
                    }
                }
            }
        }

        @Override // p987z3.InterfaceC25705F.c
        public final void onVideoSizeChanged(C25721W videoSize) {
            C19981l.m26525g(videoSize, "videoSize");
            String str = PlayerSongViewFragment.f47959t0;
            m17427i(videoSize.f88620c, videoSize.f88618a, videoSize.f88619b);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerSongViewFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class C13748b implements C2806x.a {
        public C13748b() {
        }

        @Override // p196J4.C2544B.a
        /* JADX INFO: renamed from: i */
        public final InterfaceFutureC8297q<C2799v4> mo4140i(C2544B controller, C2775r4 c2775r4, Bundle args) {
            C19981l.m26525g(controller, "controller");
            C19981l.m26525g(args, "args");
            if (C19981l.m26521c(c2775r4.f9098b, MediaSessionConstants.EVENT_AUDIO_VARIANT_CHANGED)) {
                PlayerSongViewFragment.this.m17441J1(args);
            }
            return C1363i.m2294e(0);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerSongViewFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13749c extends BroadcastReceiver {
        public C13749c() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            float intExtra = (intent != null ? intent.getIntExtra("temperature", 0) : -1) / 10.0f;
            if (intExtra >= 0.0f) {
                PlayerSongViewFragment playerSongViewFragment = PlayerSongViewFragment.this;
                if (playerSongViewFragment.getActivity() == null || !playerSongViewFragment.isAdded()) {
                    return;
                }
                String str = PlayerSongViewFragment.f47959t0;
                playerSongViewFragment.m17414Q1().setBatteryTemperature(intExtra);
                if (playerSongViewFragment.m17414Q1().isThermalThrottled()) {
                    playerSongViewFragment.m17421X1(playerSongViewFragment.m17414Q1().getPlayerAspectRatio());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerSongViewFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13750d extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            C19981l.m26525g(view, "view");
            C19981l.m26525g(outline, "outline");
            float dimension = view.getContext().getResources().getDimension(R.dimen.corner_radius_l);
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), dimension);
            view.setTag(R.id.view_outline_radius, Float.valueOf(dimension));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerSongViewFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13751e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C13751e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return PlayerSongViewFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerSongViewFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13752f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C13752f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return PlayerSongViewFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerSongViewFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13753g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C13753g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = PlayerSongViewFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerSongViewFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13754h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C13754h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return PlayerSongViewFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerSongViewFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13755i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C13755i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return PlayerSongViewFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerSongViewFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C13756j extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C13756j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = PlayerSongViewFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    public PlayerSongViewFragment() {
        C19966H c19966h = C19965G.f64588a;
        this.f47973m0 = C9009a0.m12306a(this, c19966h.mo26494b(PlayerCoverArtViewModel.class), new C13751e(), new C13752f(), new C13753g());
        this.f47974n0 = C9009a0.m12306a(this, c19966h.mo26494b(ReactionsViewModel.class), new C13754h(), new C13755i(), new C13756j());
        this.f47979s0 = new C2628S(this, 9);
    }

    /* JADX INFO: renamed from: P1 */
    public static AbstractC22275Xf m17411P1(AbstractC22298Z4 abstractC22298Z4) {
        View currentView = abstractC22298Z4.f73401d0.getCurrentView();
        if (currentView == null) {
            return null;
        }
        DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
        return (AbstractC22275Xf) ViewDataBinding.m11676o(currentView);
    }

    public static final PlayerSongViewFragment newInstance(Bundle bundle) {
        PlayerSongViewFragment playerSongViewFragment = new PlayerSongViewFragment();
        playerSongViewFragment.setArguments(bundle);
        return playerSongViewFragment;
    }

    @Override // p671ha.InterfaceC18895e
    /* JADX INFO: renamed from: D0 */
    public final List<View> mo16018D0() {
        AbstractC22519la abstractC22519la = this.f47962b0;
        if (abstractC22519la == null) {
            return C10085x.f36819a;
        }
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        View view = abstractC22519la.f74591d0.f31017d;
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        View view2 = abstractC22519la.f74599l0.f31017d;
        if (abstractC22519la != null) {
            return C10076o.m14390t(abstractC22519la.f74596i0, abstractC22519la.f74595h0, view, abstractC22519la.f74588a0, abstractC22519la.f74589b0, abstractC22519la.f74602o0, view2, abstractC22519la.f74593f0);
        }
        C19981l.m26531m("songViewBinding");
        throw null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: D1 */
    public final void mo17326D1() throws Throwable {
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            PlayerListener playerListener = this.f47960Z;
            C13653e.m17284G(playerListener);
            C13653e.m17282E(playerListener);
            C13748b c13748b = this.f47961a0;
            C13653e.m17285H(c13748b);
            C13653e.m17283F(c13748b);
            C13653e c13653e = C13653e.f47630a;
            C25746y c25746yMo4113i0 = mediaBrowser.mo4113i0();
            C19981l.m26524f(c25746yMo4113i0, "getMediaMetadata(...)");
            c13653e.onMediaMetadataChanged(c25746yMo4113i0);
            C25746y c25746yMo4113i1 = mediaBrowser.mo4113i0();
            C19981l.m26524f(c25746yMo4113i1, "getMediaMetadata(...)");
            playerListener.onMediaMetadataChanged(c25746yMo4113i1);
            playerListener.onEvents(mediaBrowser, C13658f1.m17310c(4, 0, 8));
            C25721W c25721wMo4084O = mediaBrowser.mo4084O();
            C19981l.m26524f(c25721wMo4084O, "getVideoSize(...)");
            playerListener.onVideoSizeChanged(c25721wMo4084O);
            m17441J1(mediaBrowser.m4108g());
        }
    }

    /* JADX INFO: renamed from: N1 */
    public final void m17412N1(Context context, View view, FrameLayout frameLayout, List<String> list) {
        frameLayout.addView(new C12120Z(context, new EmojiModel(list, (int) (C15557f1.m19399c(view.getX() + (view.getWidth() / 2), context) - (getResources().getInteger(R.integer.playlist_reactions_emojis_box_size) / 2)), (int) C15557f1.m19399c(view.getY() - view.getHeight(), context)), new C3586s(frameLayout, 8)));
    }

    @Override // p671ha.InterfaceC18895e
    /* JADX INFO: renamed from: O */
    public final Map<View, String> mo16019O(PlayerMainFragment.EnumC13745l destination) {
        C19981l.m26525g(destination, "destination");
        AbstractC22519la abstractC22519la = this.f47962b0;
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        Pair pair = new Pair(abstractC22519la.f74594g0, destination.m17410g(PlayerMainFragment.EnumC13746m.COVER_ART_CONTAINER));
        AbstractC22519la abstractC22519la2 = this.f47962b0;
        if (abstractC22519la2 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        Pair pair2 = new Pair(abstractC22519la2.f74586Y, destination.m17410g(PlayerMainFragment.EnumC13746m.COVER_ART_IMAGE));
        AbstractC22519la abstractC22519la3 = this.f47962b0;
        if (abstractC22519la3 != null) {
            return C10056H.m14324s(pair, pair2, new Pair(abstractC22519la3.f74603p0, destination.m17410g(PlayerMainFragment.EnumC13746m.VIDEO_SURFACE)));
        }
        C19981l.m26531m("songViewBinding");
        throw null;
    }

    /* JADX INFO: renamed from: O1 */
    public final void m17413O1() {
        if (this.f47969i0 || this.f47968h0 || isStateSaved()) {
            isStateSaved();
            this.f47970j0 = true;
        } else {
            if (isHidden()) {
                return;
            }
            this.f47970j0 = false;
            C13655e1 c13655e1 = this.f48088a;
            ActivityC9033t activity = getActivity();
            c13655e1.getClass();
            C13655e1.m17292K0(activity, null);
        }
    }

    /* JADX INFO: renamed from: Q1 */
    public final PlayerCoverArtViewModel m17414Q1() {
        return (PlayerCoverArtViewModel) this.f47973m0.getValue();
    }

    /* JADX INFO: renamed from: R1 */
    public final ReactionsViewModel m17415R1() {
        return (ReactionsViewModel) this.f47974n0.getValue();
    }

    /* JADX INFO: renamed from: S1 */
    public final void m17416S1() {
        Bundle arguments = getArguments();
        boolean zM25789a = C19441i0.m25789a();
        if (arguments != null) {
            String str = C15495G.f52492k;
            if (arguments.containsKey(str)) {
                if (R.string.no_lyrics_message == arguments.getInt(str)) {
                    zM25789a = true;
                }
                arguments.remove(str);
                arguments.remove(C15495G.f52493l);
            }
        }
        AbstractC22519la abstractC22519la = this.f47962b0;
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        abstractC22519la.f74599l0.mo29053r0(Boolean.valueOf(zM25789a));
        AbstractC22519la abstractC22519la2 = this.f47962b0;
        if (abstractC22519la2 != null) {
            abstractC22519la2.f74599l0.f75223d0.setSelected(zM25789a);
        } else {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
    }

    /* JADX INFO: renamed from: T1 */
    public final void m17417T1(EmojiBar emojiBar) {
        if (emojiBar.getVisibility() == 0) {
            AbstractC22519la abstractC22519la = this.f47962b0;
            if (abstractC22519la == null) {
                C19981l.m26531m("songViewBinding");
                throw null;
            }
            abstractC22519la.f74590c0.f31017d.setVisibility(8);
            emojiBar.setVisibility(8);
            AbstractC22519la abstractC22519la2 = this.f47962b0;
            if (abstractC22519la2 != null) {
                abstractC22519la2.f74592e0.setClickable(false);
            } else {
                C19981l.m26531m("songViewBinding");
                throw null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX INFO: renamed from: U1 */
    public final C13817z0 m17418U1(AbstractC22275Xf abstractC22275Xf, float f10, InterfaceC21222a interfaceC21222a) {
        PlayerTransitionImageView playerTransitionImageView;
        PlayerTransitionImageView playerTransitionImageView2;
        if (abstractC22275Xf != null && (playerTransitionImageView2 = abstractC22275Xf.f73299a0) != null) {
            playerTransitionImageView2.m15765k();
        }
        if (abstractC22275Xf != null && (playerTransitionImageView = abstractC22275Xf.f73299a0) != null) {
            playerTransitionImageView.setVisibility(0);
        }
        C19960B c19960b = new C19960B();
        String strM17454c = C13820g1.m17454c(this.f48090c, f10, EditorialVideo.Flavor.DETAIL_TALL);
        C13820g1.m17460i(strM17454c, this.f47963c0, abstractC22275Xf != null ? abstractC22275Xf.f73299a0 : null, this.f48090c, false, new C13676I0(c19960b, abstractC22275Xf, interfaceC21222a));
        return new C13817z0(c19960b, strM17454c, abstractC22275Xf, 0);
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX INFO: renamed from: V1 */
    public final void m17419V1() {
        ActivityC9033t activity = getActivity();
        TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
        if (topNavigationActivity != null) {
            BaseActivityFragment baseActivityFragmentMo15792Y0 = topNavigationActivity.mo15792Y0();
            boolean z10 = true;
            if (baseActivityFragmentMo15792Y0 == null || this.f48090c == null) {
                this.f47965e0 = true;
                return;
            }
            this.f47965e0 = false;
            if (!C19441i0.m25789a() && C13658f1.m17316i(this.f48090c)) {
                z10 = false;
            }
            C13330a c13330a = new C13330a("NowPlaying", z10 ? "LyricsNone" : "undefined", baseActivityFragmentMo15792Y0);
            EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
            C13332c.m16938i(c13330a, null);
        }
    }

    /* JADX INFO: renamed from: W1 */
    public final void m17420W1(EmojiBar emojiBar, String str) {
        m17423Z1(emojiBar);
        if (str != null && str.length() != 0) {
            Context contextRequireContext = requireContext();
            C19981l.m26524f(contextRequireContext, "requireContext(...)");
            AbstractC22519la abstractC22519la = this.f47962b0;
            if (abstractC22519la == null) {
                C19981l.m26531m("songViewBinding");
                throw null;
            }
            FrameLayout editReactionView = abstractC22519la.f74591d0.f71268Y;
            C19981l.m26524f(editReactionView, "editReactionView");
            AbstractC22519la abstractC22519la2 = this.f47962b0;
            if (abstractC22519la2 == null) {
                C19981l.m26531m("songViewBinding");
                throw null;
            }
            FrameLayout emojiContainer = abstractC22519la2.f74592e0;
            C19981l.m26524f(emojiContainer, "emojiContainer");
            m17412N1(contextRequireContext, editReactionView, emojiContainer, C0354c.m568l(str));
        }
        m17415R1().updateReaction(str);
        AbstractC22519la abstractC22519la3 = this.f47962b0;
        if (abstractC22519la3 != null) {
            abstractC22519la3.mo28977t0(str);
        } else {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX INFO: renamed from: X1 */
    public final void m17421X1(float f10) {
        ?? r10 = this.f48090c;
        EditorialVideo.Flavor[] flavorArr = C13820g1.f48201b;
        if (C13820g1.m17455d(r10, f10, (EditorialVideo.Flavor[]) Arrays.copyOf(flavorArr, flavorArr.length)) != null) {
            m17414Q1().getMotionMgrRegistry().mo10403c();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX INFO: renamed from: Y1 */
    public final void m17422Y1(float f10, boolean z10) {
        ?? r10 = this.f48090c;
        EditorialVideo.Flavor[] flavorArr = C13820g1.f48201b;
        if (C13820g1.m17455d(r10, f10, (EditorialVideo.Flavor[]) Arrays.copyOf(flavorArr, flavorArr.length)) == null || !isResumed() || z10 || !m17446h1(3) || m17414Q1().isThermalThrottled() || C19465u0.m25823e()) {
            return;
        }
        m17414Q1().getMotionMgrRegistry().mo10404d();
    }

    /* JADX INFO: renamed from: Z1 */
    public final void m17423Z1(EmojiBar emojiBar) {
        if (emojiBar.getVisibility() == 0) {
            m17417T1(emojiBar);
            return;
        }
        AbstractC22519la abstractC22519la = this.f47962b0;
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        abstractC22519la.f74590c0.f31017d.setVisibility(0);
        emojiBar.setVisibility(0);
        AbstractC22519la abstractC22519la2 = this.f47962b0;
        if (abstractC22519la2 != null) {
            abstractC22519la2.f74592e0.setClickable(true);
        } else {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: f1 */
    public final void mo17341f1() {
        View[] viewArr = this.f47971k0;
        if (viewArr != null) {
            PorterDuff.Mode mode = PorterDuff.Mode.ADD;
            C13658f1.m17318k((View[]) Arrays.copyOf(viewArr, viewArr.length));
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: i1 */
    public final Size mo17424i1(float f10) {
        int width = this.f47966f0.getWidth();
        Size size = f10 > 1.0f ? new Size(width, C22829a.m29134b(width / f10)) : new Size(C22829a.m29134b(width * f10), width);
        AbstractC22519la abstractC22519la = this.f47962b0;
        if (abstractC22519la != null) {
            abstractC22519la.f74603p0.setTransform(this.f47967g0);
            return size;
        }
        C19981l.m26531m("songViewBinding");
        throw null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: m1 */
    public final PlayerTransitionImageView mo17344m1() {
        AbstractC22519la abstractC22519la = this.f47962b0;
        if (abstractC22519la == null) {
            return null;
        }
        if (abstractC22519la != null) {
            return abstractC22519la.f74586Y;
        }
        C19981l.m26531m("songViewBinding");
        throw null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: n1 */
    public final CustomMediaRouteButton mo17345n1() {
        AbstractC22519la abstractC22519la = this.f47962b0;
        if (abstractC22519la != null) {
            return abstractC22519la.f74599l0.f75219Z;
        }
        return null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: o1, reason: from getter */
    public final View[] getF47758D0() {
        return this.f47971k0;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m17416S1();
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.f47970j0 = bundle.getBoolean(f47959t0, false);
        }
        C13655e1 c13655e1 = this.f48088a;
        c13655e1.f47680d0 = PlayerMainFragment.EnumC13745l.SONG;
        c13655e1.f47683g0 = m17415R1();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 8;
        int i11 = 3;
        int i12 = 2;
        C19981l.m26525g(inflater, "inflater");
        postponeEnterTransition(1L, TimeUnit.SECONDS);
        C13592E0 c13592e0 = new C13592E0(null, this.f48088a);
        this.f47963c0 = c13592e0;
        AbstractC22519la abstractC22519la = (AbstractC22519la) C8878g.m11715d(inflater, R.layout.music_player, viewGroup, false, c13592e0);
        this.f47962b0 = abstractC22519la;
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        abstractC22519la.f74586Y.setOnResourceAction(new C2594L(this));
        AbstractC22519la abstractC22519la2 = this.f47962b0;
        if (abstractC22519la2 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        abstractC22519la2.f74586Y.setOnLoadFailedAction(new C1584e(this, i11));
        AbstractC22519la abstractC22519la3 = this.f47962b0;
        if (abstractC22519la3 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        AbstractC21880Aa abstractC21880Aa = abstractC22519la3.f74591d0;
        ImageView imageView = abstractC21880Aa.f71267X;
        AbstractC22469ie abstractC22469ie = abstractC21880Aa.f71269Z;
        this.f47971k0 = new View[]{abstractC22519la3.f74596i0, abstractC22519la3.f74595h0, imageView, abstractC22469ie.f74361Y, abstractC22469ie.f74362Z, abstractC22469ie.f74360X, abstractC22519la3.f74589b0, abstractC22519la3.f74602o0, abstractC22519la3.f74601n0, abstractC22519la3.f74599l0.f31017d};
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(requireContext().getColor(R.color.player_vibrant_primary));
        C19981l.m26524f(colorStateListValueOf, "valueOf(...)");
        AbstractC22519la abstractC22519la4 = this.f47962b0;
        if (abstractC22519la4 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        abstractC22519la4.f74591d0.f71269Z.f74361Y.setImageTintList(colorStateListValueOf);
        AbstractC22519la abstractC22519la5 = this.f47962b0;
        if (abstractC22519la5 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        abstractC22519la5.f74591d0.f71269Z.f74362Z.setImageTintList(colorStateListValueOf);
        AbstractC22519la abstractC22519la6 = this.f47962b0;
        if (abstractC22519la6 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        abstractC22519la6.f74591d0.f71269Z.f74360X.setImageTintList(colorStateListValueOf);
        AbstractC22519la abstractC22519la7 = this.f47962b0;
        if (abstractC22519la7 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        abstractC22519la7.mo28975r0(this.f48089b);
        AbstractC22519la abstractC22519la8 = this.f47962b0;
        if (abstractC22519la8 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        abstractC22519la8.mo28974q0(this.f48088a);
        AbstractC22519la abstractC22519la9 = this.f47962b0;
        if (abstractC22519la9 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        View[] viewArr = {abstractC22519la9.f74586Y, abstractC22519la9.f74603p0};
        for (int i13 = 0; i13 < 2; i13++) {
            View view = viewArr[i13];
            view.setClipToOutline(true);
            view.setOutlineProvider(new C13750d());
        }
        AbstractC22519la abstractC22519la10 = this.f47962b0;
        if (abstractC22519la10 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        this.f47967g0 = abstractC22519la10.f74603p0.getTransform(this.f47967g0);
        requireContext().getColor(R.color.player_vibrant_secondary);
        m17450w1();
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        int i14 = C15527T0.f52568a;
        C13749c receiver = this.f47972l0;
        C19981l.m26525g(receiver, "receiver");
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        AppleMusicApplication.C10541a.m15193a().registerReceiver(receiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        viewLifecycleOwner.getLifecycle().mo12769a(new C15520S0(receiver));
        AbstractC22519la abstractC22519la11 = this.f47962b0;
        if (abstractC22519la11 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        AbstractC22647t2 abstractC22647t2 = abstractC22519la11.f74599l0;
        this.f48089b.addOnPropertyChangedCallback(new C13786k(this, abstractC22647t2.f75224e0, abstractC22647t2.f75229j0, abstractC22647t2.f75217X));
        AbstractC22519la abstractC22519la12 = this.f47962b0;
        if (abstractC22519la12 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        abstractC22519la12.f31017d.post(new Runnable() { // from class: com.apple.android.music.player.fragment.v0
            @Override // java.lang.Runnable
            public final void run() {
                PlayerSongViewFragment playerSongViewFragment = this.f48169a;
                AbstractC22519la abstractC22519la13 = playerSongViewFragment.f47962b0;
                if (abstractC22519la13 == null) {
                    C19981l.m26531m("songViewBinding");
                    throw null;
                }
                FrameLayout artworkContainer = abstractC22519la13.f74585X;
                C19981l.m26524f(artworkContainer, "artworkContainer");
                if (artworkContainer.getWidth() > 0 && artworkContainer.getHeight() > 0) {
                    playerSongViewFragment.f47966f0 = new Size(artworkContainer.getWidth(), artworkContainer.getHeight());
                    return;
                }
                AbstractC22519la abstractC22519la14 = playerSongViewFragment.f47962b0;
                if (abstractC22519la14 != null) {
                    abstractC22519la14.f74585X.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC13678J0(playerSongViewFragment));
                } else {
                    C19981l.m26531m("songViewBinding");
                    throw null;
                }
            }
        });
        AbstractC22519la abstractC22519la13 = this.f47962b0;
        if (abstractC22519la13 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        abstractC22519la13.f74593f0.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.player.fragment.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str = PlayerSongViewFragment.f47959t0;
                Context activity = this.f48171a.getActivity();
                if (activity == null) {
                    AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
                    activity = AppleMusicApplication.C10541a.m15193a();
                }
                Intent intentM2676a = C1592m.m2676a(activity, FullScreenVideoActivity.class, "startEnterTransition", R.anim.activity_fade_in);
                intentM2676a.putExtra("startExitTransition", R.anim.activity_fade_out);
                if (!(activity instanceof Activity)) {
                    activity.startActivity(intentM2676a);
                } else {
                    int i15 = FullScreenVideoActivity.f48494n0;
                    ((Activity) activity).startActivityForResult(intentM2676a, R.id.full_screen_video_activity_request_code);
                }
            }
        });
        AbstractC22519la abstractC22519la14 = this.f47962b0;
        if (abstractC22519la14 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        abstractC22519la14.f74586Y.f47369h0.observe(getViewLifecycleOwner(), new C11400v(this, 1));
        AbstractC22519la abstractC22519la15 = this.f47962b0;
        if (abstractC22519la15 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        abstractC22519la15.f74599l0.mo29054s0(new View.OnClickListener() { // from class: com.apple.android.music.player.fragment.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                String str = PlayerSongViewFragment.f47959t0;
                boolean zM25789a = C19441i0.m25789a();
                PlayerSongViewFragment playerSongViewFragment = this.f48174a;
                if (!zM25789a) {
                    C13655e1 c13655e1 = playerSongViewFragment.f48088a;
                    Context context = view2.getContext();
                    c13655e1.getClass();
                    C13655e1.m17293L0(context);
                    return;
                }
                AbstractC22519la abstractC22519la16 = playerSongViewFragment.f47962b0;
                if (abstractC22519la16 == null) {
                    C19981l.m26531m("songViewBinding");
                    throw null;
                }
                boolean zIsSelected = abstractC22519la16.f74599l0.f75223d0.isSelected();
                AbstractC22519la abstractC22519la17 = playerSongViewFragment.f47962b0;
                if (abstractC22519la17 == null) {
                    C19981l.m26531m("songViewBinding");
                    throw null;
                }
                abstractC22519la17.f74599l0.f75223d0.setSelected(!zIsSelected);
                if (!zIsSelected) {
                    C19441i0.m25803o(false);
                    C13655e1 c13655e2 = playerSongViewFragment.f48088a;
                    Context context2 = view2.getContext();
                    c13655e2.getClass();
                    C13655e1.m17293L0(context2);
                    return;
                }
                AbstractC22519la abstractC22519la18 = playerSongViewFragment.f47962b0;
                if (abstractC22519la18 == null) {
                    C19981l.m26531m("songViewBinding");
                    throw null;
                }
                abstractC22519la18.f74599l0.mo29053r0(Boolean.FALSE);
                AbstractC22519la abstractC22519la19 = playerSongViewFragment.f47962b0;
                if (abstractC22519la19 != null) {
                    abstractC22519la19.f74599l0.f75223d0.setEnabled(false);
                } else {
                    C19981l.m26531m("songViewBinding");
                    throw null;
                }
            }
        });
        Object enterTransition = getEnterTransition();
        AbstractC23659p abstractC23659p = enterTransition instanceof AbstractC23659p ? (AbstractC23659p) enterTransition : null;
        if (abstractC23659p != null) {
            abstractC23659p.m30017a(new C13680K0(this));
        }
        Object sharedElementEnterTransition = getSharedElementEnterTransition();
        AbstractC23659p abstractC23659p2 = sharedElementEnterTransition instanceof AbstractC23659p ? (AbstractC23659p) sharedElementEnterTransition : null;
        if (abstractC23659p2 != null) {
            abstractC23659p2.m30017a(new C13682L0(this));
        }
        AbstractC22519la abstractC22519la16 = this.f47962b0;
        if (abstractC22519la16 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        MaterialCardView fullplayerSongImage = abstractC22519la16.f74594g0;
        C19981l.m26524f(fullplayerSongImage, "fullplayerSongImage");
        ViewTreeObserverOnPreDrawListenerC24898t.m31047a(fullplayerSongImage, new RunnableC5215U2(fullplayerSongImage, i12, this));
        if (C15564i.m19437t()) {
            m17415R1().getMostRecentReactionsListLiveData().observe(getViewLifecycleOwner(), new PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0(new C0304a0(this, i10)));
            m17415R1().getShowEmojiBarLiveData().observe(getViewLifecycleOwner(), new PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0(new InterfaceC21233l() { // from class: com.apple.android.music.player.fragment.y0
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    Attributes attributes;
                    int i15 = 4;
                    Boolean bool = (Boolean) obj;
                    String str = PlayerSongViewFragment.f47959t0;
                    PlayerSongViewFragment playerSongViewFragment = this.f48177a;
                    if (playerSongViewFragment.m17415R1().getReactionList().isEmpty()) {
                        AbstractC22519la abstractC22519la17 = playerSongViewFragment.f47962b0;
                        if (abstractC22519la17 == null) {
                            C19981l.m26531m("songViewBinding");
                            throw null;
                        }
                        EmojiBar emojiBar = (EmojiBar) abstractC22519la17.f74590c0.f72678Y.findViewById(R.id.now_playing_emoji_bar_id);
                        if (emojiBar != null) {
                            playerSongViewFragment.m17423Z1(emojiBar);
                        } else if (bool.booleanValue()) {
                            AbstractC22519la abstractC22519la18 = playerSongViewFragment.f47962b0;
                            if (abstractC22519la18 == null) {
                                C19981l.m26531m("songViewBinding");
                                throw null;
                            }
                            abstractC22519la18.f74590c0.f72678Y.setVisibility(0);
                            Context contextRequireContext = playerSongViewFragment.requireContext();
                            C19981l.m26524f(contextRequireContext, "requireContext(...)");
                            EmojiBar emojiBar2 = new EmojiBar(contextRequireContext);
                            emojiBar2.setId(R.id.now_playing_emoji_bar_id);
                            MediaEntity currentUsersReaction = playerSongViewFragment.m17415R1().getCurrentUsersReaction();
                            emojiBar2.setSelectedEmoji((currentUsersReaction == null || (attributes = currentUsersReaction.getAttributes()) == null) ? null : attributes.getReaction());
                            AbstractC22519la abstractC22519la19 = playerSongViewFragment.f47962b0;
                            if (abstractC22519la19 == null) {
                                C19981l.m26531m("songViewBinding");
                                throw null;
                            }
                            abstractC22519la19.f74590c0.f72677X.addView(emojiBar2);
                            AbstractC22519la abstractC22519la20 = playerSongViewFragment.f47962b0;
                            if (abstractC22519la20 == null) {
                                C19981l.m26531m("songViewBinding");
                                throw null;
                            }
                            MaterialCardView bubbleTipCard = abstractC22519la20.f74590c0.f72677X;
                            C19981l.m26524f(bubbleTipCard, "bubbleTipCard");
                            bubbleTipCard.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC13672G0(playerSongViewFragment));
                            AbstractC22519la abstractC22519la21 = playerSongViewFragment.f47962b0;
                            if (abstractC22519la21 == null) {
                                C19981l.m26531m("songViewBinding");
                                throw null;
                            }
                            abstractC22519la21.f74592e0.setOnClickListener(new ViewOnClickListenerC10918Q(playerSongViewFragment, i15));
                            emojiBar2.getOnEmojiBarEmojiSelectedLiveData().observe(playerSongViewFragment.getViewLifecycleOwner(), new PlayerSongViewFragment$sam$androidx_lifecycle_Observer$0(new C7956g(playerSongViewFragment, i15, emojiBar2)));
                        }
                    } else {
                        ReactionsFragment reactionsFragment = new ReactionsFragment();
                        Bundle bundle2 = new Bundle();
                        bundle2.putSerializable("mediaentity_item", playerSongViewFragment.m17415R1().getTrack());
                        bundle2.putLong("medialibrary_playlist_item_pid", playerSongViewFragment.f48090c.getPlaylistItemPersistentId());
                        bundle2.putLong("medialibrary_pid", playerSongViewFragment.m17415R1().getPlaylistPersistentId());
                        reactionsFragment.setArguments(bundle2);
                        reactionsFragment.show(playerSongViewFragment.getParentFragmentManager(), Association.REACTIONS_ASSOCIATION_KEY);
                        C19754V.m26292e(playerSongViewFragment, "reaction_fragment", new C5526E1(playerSongViewFragment, 1));
                    }
                    return Unit.f64582a;
                }
            }));
        }
        AbstractC22519la abstractC22519la17 = this.f47962b0;
        if (abstractC22519la17 == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        View view2 = abstractC22519la17.f31017d;
        C19981l.m26524f(view2, "getRoot(...)");
        return view2;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        AbstractC22519la abstractC22519la = this.f47962b0;
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        C13820g1.m17453b(abstractC22519la.f74603p0);
        int i10 = C15527T0.f52568a;
        C13749c receiver = this.f47972l0;
        C19981l.m26525g(receiver, "receiver");
        try {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            AppleMusicApplication.C10541a.m15193a().unregisterReceiver(receiver);
        } catch (IllegalArgumentException unused) {
        }
        m17415R1().getMostRecentReactionsListLiveData().removeObservers(getViewLifecycleOwner());
        m17415R1().getShowEmojiBarLiveData().removeObservers(getViewLifecycleOwner());
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    @Override // com.apple.android.music.player.fragment.AbstractC13790m, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        m17414Q1().enablePlayerBackgroundAnimation(!(C13820g1.m17455d(this.f48090c, m17414Q1().getPlayerAspectRatio(), EditorialVideo.Flavor.DETAIL_TALL) != null) || z10);
        if (z10) {
            m17421X1(m17414Q1().getPlayerAspectRatio());
            return;
        }
        m17416S1();
        m17422Y1(m17414Q1().getPlayerAspectRatio(), z10);
        if (m17446h1(3)) {
            m17419V1();
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        m17422Y1(m17414Q1().getPlayerAspectRatio(), isHidden());
        if (this.f47970j0 && !this.f47968h0 && !this.f47969i0) {
            this.f48085V.post(new RunnableC4922a(this, 3));
        } else if (!isHidden() && m17446h1(3) && this.f47965e0) {
            m17419V1();
        }
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean(f47959t0, this.f47970j0);
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        m17421X1(m17414Q1().getPlayerAspectRatio());
        C13653e.m17284G(this.f47960Z);
        C13653e.m17285H(this.f47961a0);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        Object parent = view.getParent();
        C19981l.m26523e(parent, "null cannot be cast to non-null type android.view.View");
        this.f47975o0 = (AbstractC22298Z4) C8878g.m11714c((View) parent);
        m17419V1();
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: p1, reason: from getter */
    public final Size getF47966f0() {
        return this.f47966f0;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: q1 */
    public final C3933e mo17347q1() {
        ActivityC9033t activity = getActivity();
        TopNavigationActivity topNavigationActivity = activity instanceof TopNavigationActivity ? (TopNavigationActivity) activity : null;
        if (topNavigationActivity == null) {
            return null;
        }
        InterfaceC3945q interfaceC3945qMo15792Y0 = topNavigationActivity.mo15792Y0();
        if (interfaceC3945qMo15792Y0 == null) {
            interfaceC3945qMo15792Y0 = new C3930b();
        }
        boolean z10 = C19441i0.m25789a() || !C13658f1.m17316i(this.f48090c);
        return new C3933e(z10 ? "LyricsNone" : "undefined", LocaleUtil.getSystemLyricsLanguage(), Boolean.valueOf(z10), interfaceC3945qMo15792Y0);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: r1 */
    public final SparseArray<Runnable> mo17379r1(Message msg) {
        C19981l.m26525g(msg, "msg");
        return null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: s1 */
    public final CustomTextView mo17348s1() {
        AbstractC22519la abstractC22519la = this.f47962b0;
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        CustomTextView subtitle = abstractC22519la.f74601n0;
        C19981l.m26524f(subtitle, "subtitle");
        return subtitle;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: t1 */
    public final CustomTextView mo17349t1() {
        AbstractC22519la abstractC22519la = this.f47962b0;
        if (abstractC22519la == null) {
            C19981l.m26531m("songViewBinding");
            throw null;
        }
        CustomTextView title = abstractC22519la.f74602o0;
        C19981l.m26524f(title, "title");
        return title;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: u1 */
    public final TextureView mo17350u1() {
        AbstractC22519la abstractC22519la = this.f47962b0;
        if (abstractC22519la != null) {
            boolean zIsAvailable = this.f48093f;
            if (!zIsAvailable && abstractC22519la != null && (abstractC22519la.f74603p0.getSurfaceTextureListener() instanceof TextureViewSurfaceTextureListenerC7945d)) {
                AbstractC22519la abstractC22519la2 = this.f47962b0;
                if (abstractC22519la2 == null) {
                    C19981l.m26531m("songViewBinding");
                    throw null;
                }
                zIsAvailable = abstractC22519la2.f74603p0.isAvailable();
            }
            if (zIsAvailable) {
                AbstractC22519la abstractC22519la3 = this.f47962b0;
                if (abstractC22519la3 != null) {
                    return abstractC22519la3.f74603p0;
                }
                C19981l.m26531m("songViewBinding");
                throw null;
            }
        }
        return null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: v1, reason: from getter */
    public final Matrix getF47967g0() {
        return this.f47967g0;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: x1 */
    public final boolean mo17351x1() {
        return true;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: y1 */
    public final void mo17352y1(int i10) {
        super.mo17352y1(i10);
        m17421X1(m17414Q1().getPlayerAspectRatio());
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: z1 */
    public final void mo17353z1(int i10) {
        super.mo17353z1(i10);
        m17422Y1(m17414Q1().getPlayerAspectRatio(), isHidden());
        if (!isResumed() || isHidden()) {
            return;
        }
        if (!m17415R1().getReactionList().isEmpty()) {
            Context contextRequireContext = requireContext();
            C19981l.m26524f(contextRequireContext, "requireContext(...)");
            AbstractC22519la abstractC22519la = this.f47962b0;
            if (abstractC22519la == null) {
                C19981l.m26531m("songViewBinding");
                throw null;
            }
            FrameLayout editReactionView = abstractC22519la.f74591d0.f71268Y;
            C19981l.m26524f(editReactionView, "editReactionView");
            AbstractC22519la abstractC22519la2 = this.f47962b0;
            if (abstractC22519la2 == null) {
                C19981l.m26531m("songViewBinding");
                throw null;
            }
            FrameLayout emojiContainer = abstractC22519la2.f74592e0;
            C19981l.m26524f(emojiContainer, "emojiContainer");
            m17412N1(contextRequireContext, editReactionView, emojiContainer, m17415R1().getMostRecentReactions(3, null));
        }
        if (this.f47965e0) {
            m17419V1();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerSongViewFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class AnimationAnimationListenerC13747a implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }
    }
}
