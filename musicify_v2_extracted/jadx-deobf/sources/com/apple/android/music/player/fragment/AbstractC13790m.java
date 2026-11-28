package com.apple.android.music.player.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import android.util.Property;
import android.util.Size;
import android.util.SparseArray;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.databinding.C8878g;
import androidx.databinding.C8882k;
import androidx.databinding.InterfaceC8879h;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.fragment.C11883a;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.events.ConnectedToNetworkEvent;
import com.apple.android.music.events.NoNetworkEvent;
import com.apple.android.music.events.PlayerFragmentCollapsedEvent;
import com.apple.android.music.events.PlayerFragmentExpandedEvent;
import com.apple.android.music.events.PlayerFragmentSlideEvent;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.PlaybackExtras;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.player.PlaybackFormat;
import com.apple.android.music.player.C13635X;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.player.C13820g1;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.mediarouter.cast.ChromecastHelper;
import com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.PlayerActivityViewModel;
import com.google.android.gms.internal.cast.C16873t3;
import com.google.android.gms.internal.cast.EnumC16598N2;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import ge.C18732b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.C19981l;
import ne.C20856m;
import ni.C20883a;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25927m;
import p105Eh.EnumC1101b;
import p118F9.C1369o;
import p167Hh.C1973f;
import p196J4.C2806x;
import p230Kh.C3339t;
import p259M6.C3651d;
import p278N4.C3831l;
import p278N4.C3832m;
import p282N8.C3933e;
import p468Wa.C7434d;
import p494Xh.C7847c;
import p527Z9.InterfaceC8251a;
import p582ce.C10308a;
import p582ce.C10309b;
import p689i7.C19116a;
import p689i7.C19120e;
import p689i7.EnumC19121f;
import p692ia.C19132a;
import p722k.ActivityC19609d;
import p753lh.C20390b;
import p829q8.AbstractC22647t2;
import p829q8.InterfaceC22696w0;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import p910v5.AbstractC23659p;
import p911v6.C23670a;
import p932wc.C24676a;
import p979yh.C25431a;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC13790m extends C11883a implements C19132a.c {

    /* JADX INFO: renamed from: Y */
    public static final LinkedList f48078Y = new LinkedList();

    /* JADX INFO: renamed from: H */
    public AbstractC22647t2 f48079H;

    /* JADX INFO: renamed from: L */
    public boolean f48080L;

    /* JADX INFO: renamed from: M */
    public boolean f48081M;

    /* JADX INFO: renamed from: Q */
    public Size f48082Q;

    /* JADX INFO: renamed from: T */
    public AnimatorSet f48083T;

    /* JADX INFO: renamed from: U */
    public boolean f48084U;

    /* JADX INFO: renamed from: V */
    public Handler f48085V;

    /* JADX INFO: renamed from: W */
    public j f48086W;

    /* JADX INFO: renamed from: X */
    public a f48087X;

    /* JADX INFO: renamed from: a */
    public C13655e1 f48088a;

    /* JADX INFO: renamed from: b */
    public C13638Y0 f48089b;

    /* JADX INFO: renamed from: c */
    public BaseContentItem f48090c;

    /* JADX INFO: renamed from: d */
    public C3832m f48091d;

    /* JADX INFO: renamed from: e */
    public C13792n f48092e;

    /* JADX INFO: renamed from: f */
    public boolean f48093f;

    /* JADX INFO: renamed from: g */
    public final C8882k f48094g;

    /* JADX INFO: renamed from: h */
    public e f48095h;

    /* JADX INFO: renamed from: j */
    public f f48096j;

    /* JADX INFO: renamed from: k */
    public g f48097k;

    /* JADX INFO: renamed from: l */
    public h f48098l;

    /* JADX INFO: renamed from: x */
    public i f48099x;

    /* JADX INFO: renamed from: y */
    public C1973f f48100y;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC8251a.a {

        /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC26175a implements Runnable {
            public RunnableC26175a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC13790m.this.m17434B1();
            }
        }

        public a() {
        }

        @Override // p527Z9.InterfaceC8251a.a
        /* JADX INFO: renamed from: a */
        public final void mo9878a() {
            AbstractC13790m abstractC13790m = AbstractC13790m.this;
            if (abstractC13790m.getActivity() != null) {
                abstractC13790m.getActivity().runOnUiThread(new RunnableC26175a());
            }
        }

        @Override // p527Z9.InterfaceC8251a.a
        /* JADX INFO: renamed from: b */
        public final void mo9879b(C24676a[] c24676aArr, C24676a[] c24676aArr2) {
            AbstractC13790m.this.m17443L1(c24676aArr2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ PlayerTransitionImageView f48103a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f48104b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Size f48105c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f48106d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TextureView f48107e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f48108f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ int f48109g;

        public b(PlayerTransitionImageView playerTransitionImageView, int i10, Size size, int i11, TextureView textureView, int i12, int i13) {
            this.f48103a = playerTransitionImageView;
            this.f48104b = i10;
            this.f48105c = size;
            this.f48106d = i11;
            this.f48107e = textureView;
            this.f48108f = i12;
            this.f48109g = i13;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            PlayerTransitionImageView playerTransitionImageView = this.f48103a;
            ViewGroup.LayoutParams layoutParams = playerTransitionImageView.getLayoutParams();
            int i10 = this.f48104b;
            Size size = this.f48105c;
            layoutParams.width = Math.round(((size.getWidth() - i10) * animatedFraction) + i10);
            int i11 = this.f48106d;
            layoutParams.height = Math.round(((size.getHeight() - i11) * animatedFraction) + i11);
            playerTransitionImageView.setLayoutParams(layoutParams);
            TextureView textureView = this.f48107e;
            ViewGroup.LayoutParams layoutParams2 = textureView.getLayoutParams();
            int i12 = this.f48108f;
            layoutParams2.width = Math.round(((size.getWidth() - i12) * animatedFraction) + i12);
            int i13 = this.f48109g;
            layoutParams2.height = Math.round((animatedFraction * (size.getHeight() - i13)) + i13);
            textureView.setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public boolean f48110a = false;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f48111b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ PlayerTransitionImageView f48112c;

        public c(boolean z10, PlayerTransitionImageView playerTransitionImageView) {
            this.f48111b = z10;
            this.f48112c = playerTransitionImageView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f48110a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f48111b && !this.f48110a) {
                this.f48112c.setVisibility(4);
            }
            AbstractC13790m.this.f48083T = null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends InterfaceC8879h.a {
        public d() {
        }

        @Override // androidx.databinding.InterfaceC8879h.a
        /* JADX INFO: renamed from: a */
        public final void mo11701a(int i10, InterfaceC8879h interfaceC8879h) {
            AbstractC13790m abstractC13790m = AbstractC13790m.this;
            if (abstractC13790m.f48094g.f31042a == 0) {
                interfaceC8879h.removeOnPropertyChangedCallback(this);
                abstractC13790m.startPostponedEnterTransition();
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e {
        public e() {
        }

        public void onEventMainThread(PlayerFragmentExpandedEvent playerFragmentExpandedEvent) {
            AbstractC13790m.this.mo17353z1(playerFragmentExpandedEvent.f44296a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f {
        public f() {
        }

        public void onEventMainThread(PlayerFragmentCollapsedEvent playerFragmentCollapsedEvent) {
            AbstractC13790m.this.mo17352y1(playerFragmentCollapsedEvent.f44295a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g {
        public g() {
        }

        public void onEventMainThread(PlayerFragmentSlideEvent playerFragmentSlideEvent) {
            AbstractC13790m.this.onBottomSheetSlide(playerFragmentSlideEvent.f44297a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h {
        public h() {
        }

        public void onEventMainThread(ConnectedToNetworkEvent connectedToNetworkEvent) {
            AbstractC13790m.this.mo17360A1(true);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$i */
    /* JADX INFO: compiled from: MusicApp */
    public class i {
        public i() {
        }

        public void onEventMainThread(NoNetworkEvent noNetworkEvent) {
            AbstractC13790m.this.mo17360A1(false);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$j */
    /* JADX INFO: compiled from: MusicApp */
    public class j implements CustomTextView.InterfaceC12053e {
        public j() {
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$k */
    /* JADX INFO: compiled from: MusicApp */
    public class k implements Handler.Callback {
        public k() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            Runnable runnable;
            AbstractC13790m abstractC13790m = AbstractC13790m.this;
            SparseArray<Runnable> sparseArrayMo17379r1 = abstractC13790m.mo17379r1(message);
            if (sparseArrayMo17379r1 != null && (runnable = sparseArrayMo17379r1.get(message.what)) != null) {
                runnable.run();
                return true;
            }
            int i10 = message.what;
            if (i10 == R.id.check_title_marquee) {
                CustomTextView customTextViewMo17349t1 = abstractC13790m.mo17349t1();
                CustomTextView customTextViewMo17348s1 = abstractC13790m.mo17348s1();
                if ((customTextViewMo17349t1.m16116h() && !customTextViewMo17349t1.m16118j()) || (customTextViewMo17348s1.m16116h() && !customTextViewMo17348s1.m16118j())) {
                    return true;
                }
                abstractC13790m.m17439H1();
                abstractC13790m.m17438G1();
                return true;
            }
            if (i10 != R.id.message_update_progress) {
                if (i10 != R.id.start_title_marquee) {
                    return false;
                }
                abstractC13790m.m17438G1();
                return true;
            }
            C2806x mediaBrowser = abstractC13790m.getMediaBrowser();
            if (mediaBrowser == null || !mediaBrowser.isPlaying() || !abstractC13790m.getLifecycle().mo12770b().m12827a(AbstractC9187u.b.STARTED)) {
                return false;
            }
            abstractC13790m.m17442K1();
            abstractC13790m.f48085V.sendEmptyMessageDelayed(R.id.message_update_progress, 1000L);
            return true;
        }
    }

    public AbstractC13790m() {
        C8882k c8882k = new C8882k(2);
        this.f48094g = c8882k;
        c8882k.addOnPropertyChangedCallback(new d());
        this.f48084U = true;
    }

    /* JADX INFO: renamed from: A1 */
    public void mo17360A1(boolean z10) {
        AbstractC22647t2 abstractC22647t2 = this.f48079H;
        if (abstractC22647t2 != null) {
            abstractC22647t2.mo29053r0(abstractC22647t2.f75238s0);
            this.f48079H.m11694n();
        }
    }

    /* JADX INFO: renamed from: B1 */
    public final void m17434B1() {
        InterfaceC8251a interfaceC8251aM17274b;
        C7434d c7434d;
        this.f48079H.mo29055t0(null);
        C13655e1 c13655e1 = this.f48088a;
        Context context = getContext();
        c13655e1.getClass();
        if (context instanceof ActivityC19609d) {
            ActivityC19609d activityC19609d = (ActivityC19609d) context;
            if (!activityC19609d.isFinishing() && (c7434d = (C7434d) activityC19609d.m12337M().m12158E("SharePlaySessionManagerFragment")) != null) {
                ExtensionsKt.m19317w(c7434d);
            }
        }
        this.f48081M = false;
        if (this.f48087X != null && (interfaceC8251aM17274b = C13635X.m17273a().m17274b()) != null) {
            interfaceC8251aM17274b.mo10798f(this.f48087X);
            this.f48087X = null;
        }
        m17440I1(ChromecastHelper.isChromecastEnabled());
    }

    /* JADX INFO: renamed from: C1 */
    public final void m17435C1() {
        m17439H1();
        this.f48085V.sendEmptyMessageDelayed(R.id.start_title_marquee, 3000L);
    }

    /* JADX INFO: renamed from: D1 */
    public abstract void mo17326D1();

    /* JADX INFO: renamed from: E1 */
    public final void m17436E1(boolean z10, Size size) {
        Size size2;
        if (this.f48080L == z10 && (size == (size2 = this.f48082Q) || size.equals(size2))) {
            return;
        }
        this.f48080L = z10;
        this.f48082Q = size;
        TextureView textureViewMo17350u1 = mo17350u1();
        PlayerTransitionImageView playerTransitionImageViewMo17344m1 = mo17344m1();
        if (textureViewMo17350u1 == null || playerTransitionImageViewMo17344m1 == null) {
            return;
        }
        int width = playerTransitionImageViewMo17344m1.getWidth();
        int height = playerTransitionImageViewMo17344m1.getHeight();
        int width2 = textureViewMo17350u1.getWidth();
        int height2 = textureViewMo17350u1.getHeight();
        boolean z11 = (width == size.getWidth() && height == size.getHeight() && width2 == size.getWidth() && height2 == size.getHeight()) ? false : true;
        if (this.f48084U || !z11) {
            ViewGroup.LayoutParams layoutParams = playerTransitionImageViewMo17344m1.getLayoutParams();
            layoutParams.width = size.getWidth();
            layoutParams.height = size.getHeight();
            playerTransitionImageViewMo17344m1.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = textureViewMo17350u1.getLayoutParams();
            layoutParams2.width = size.getWidth();
            layoutParams2.height = size.getHeight();
            textureViewMo17350u1.setLayoutParams(layoutParams2);
            playerTransitionImageViewMo17344m1.setVisibility(z10 ? 4 : 0);
            playerTransitionImageViewMo17344m1.setAlpha(z10 ? 0.0f : 1.0f);
            textureViewMo17350u1.setAlpha(z10 ? 1.0f : 0.0f);
            return;
        }
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(playerTransitionImageViewMo17344m1, (Property<PlayerTransitionImageView, Float>) property, z10 ? 0.0f : 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textureViewMo17350u1, (Property<TextureView, Float>) property, z10 ? 1.0f : 0.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(playerTransitionImageViewMo17344m1, width, size, height, textureViewMo17350u1, width2, height2));
        if (z10) {
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        } else {
            playerTransitionImageViewMo17344m1.setVisibility(0);
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, valueAnimatorOfFloat);
        animatorSet.addListener(new c(z10, playerTransitionImageViewMo17344m1));
        AnimatorSet animatorSet2 = this.f48083T;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.f48083T = animatorSet;
        animatorSet.start();
    }

    /* JADX INFO: renamed from: F1 */
    public final void m17437F1(final InterfaceC22696w0 interfaceC22696w0, final PlayerTransitionImageView playerTransitionImageView, final PlaybackItem playbackItem) {
        ActivityC9033t activity = getActivity();
        if (activity == null || activity.isDestroyed()) {
            return;
        }
        playerTransitionImageView.m15765k();
        final String imageUrl = playbackItem.getImageUrl();
        long collectionPersistentId = playbackItem.getCollectionPersistentId();
        if (imageUrl == null || !imageUrl.startsWith("content://") || EnumC19121f.INSTANCE.m25353g(collectionPersistentId) != null || C19116a.m25331i(collectionPersistentId)) {
            C13820g1.m17460i(imageUrl, interfaceC22696w0, playerTransitionImageView, playbackItem, true, null);
            return;
        }
        C1973f c1973f = this.f48100y;
        if (c1973f != null) {
            EnumC1101b.m1809a(c1973f);
        }
        playerTransitionImageView.setImageDrawable(null);
        this.f48100y = m17449l1(playbackItem.getContentType(), playbackItem.getPersistentId()).m32294i(C25431a.m31570a()).m32295j(new InterfaceC0873e() { // from class: com.apple.android.music.player.fragment.f
            /* JADX WARN: Type inference failed for: r3v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
            @Override // p083Dh.InterfaceC0873e
            public final void accept(Object obj) {
                Pair pair = (Pair) obj;
                AbstractC13790m abstractC13790m = this.f48043a;
                if (abstractC13790m.f48090c != null && ((Long) pair.second).longValue() == abstractC13790m.f48090c.getPersistentId()) {
                    C13820g1.m17460i((String) pair.first, interfaceC22696w0, playerTransitionImageView, playbackItem, true, null);
                }
                C1973f c1973f2 = abstractC13790m.f48100y;
                c1973f2.getClass();
                EnumC1101b.m1809a(c1973f2);
                abstractC13790m.f48100y = null;
            }
        }, new InterfaceC0873e() { // from class: com.apple.android.music.player.fragment.g
            @Override // p083Dh.InterfaceC0873e
            public final void accept(Object obj) {
                AbstractC13790m abstractC13790m = this.f48048a;
                abstractC13790m.getClass();
                ((Throwable) obj).getMessage();
                C13820g1.m17460i(imageUrl, interfaceC22696w0, playerTransitionImageView, playbackItem, true, null);
                C1973f c1973f2 = abstractC13790m.f48100y;
                c1973f2.getClass();
                EnumC1101b.m1809a(c1973f2);
                abstractC13790m.f48100y = null;
            }
        });
    }

    /* JADX INFO: renamed from: G1 */
    public final void m17438G1() {
        CustomTextView customTextViewMo17349t1 = mo17349t1();
        CustomTextView customTextViewMo17348s1 = mo17348s1();
        customTextViewMo17349t1.setBlockAccessibilityAnnounceForMarquee(true);
        customTextViewMo17348s1.setBlockAccessibilityAnnounceForMarquee(true);
        customTextViewMo17349t1.setSelected(true);
        customTextViewMo17348s1.setSelected(true);
        customTextViewMo17349t1.setBlockAccessibilityAnnounceForMarquee(false);
        customTextViewMo17348s1.setBlockAccessibilityAnnounceForMarquee(false);
        customTextViewMo17349t1.setMarqueeListener(this.f48086W);
        customTextViewMo17348s1.setMarqueeListener(this.f48086W);
    }

    /* JADX INFO: renamed from: H1 */
    public final void m17439H1() {
        CustomTextView customTextViewMo17349t1 = mo17349t1();
        CustomTextView customTextViewMo17348s1 = mo17348s1();
        customTextViewMo17349t1.setMarqueeListener(null);
        customTextViewMo17348s1.setMarqueeListener(null);
        this.f48085V.removeMessages(R.id.start_title_marquee);
        this.f48085V.removeMessages(R.id.check_title_marquee);
        customTextViewMo17349t1.setSelected(false);
        customTextViewMo17348s1.setSelected(false);
    }

    /* JADX INFO: renamed from: I1 */
    public final void m17440I1(boolean z10) {
        if (mo17345n1() != null) {
            int i10 = 4;
            if (!this.f48081M && z10) {
                i10 = 0;
            }
            mo17345n1().setVisibility(i10);
        }
    }

    /* JADX INFO: renamed from: J1 */
    public final void m17441J1(Bundle bundle) {
        PlaybackFormat playbackFormat = PlaybackExtras.readPlaybackFormat(bundle);
        int bitDepth = playbackFormat != null ? playbackFormat.getBitDepth() : -1;
        int sampleRate = playbackFormat != null ? playbackFormat.getSampleRate() : -1;
        String codecMimeType = playbackFormat != null ? playbackFormat.getCodecMimeType() : null;
        int i10 = bundle.getInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_AUDIO_VARIANT, -1);
        AudioCapability audioCapability = AudioCapability.Undefined;
        int value = audioCapability.getValue();
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null && mediaBrowser.mo4113i0().f89108J != null) {
            value = mediaBrowser.mo4113i0().f89108J.getInt(MediaSessionConstants.METADATA_KEY_AUDIO_FLAVOR, audioCapability.getValue());
        }
        C13638Y0 c13638y0 = this.f48089b;
        c13638y0.f47567T = bitDepth;
        c13638y0.notifyPropertyChanged(30);
        C13638Y0 c13638y1 = this.f48089b;
        c13638y1.f47568U = sampleRate;
        c13638y1.notifyPropertyChanged(31);
        C13638Y0 c13638y2 = this.f48089b;
        c13638y2.f47569V = codecMimeType;
        c13638y2.notifyPropertyChanged(81);
        C13638Y0 c13638y3 = this.f48089b;
        c13638y3.f47570W = i10;
        c13638y3.notifyPropertyChanged(33);
        C13638Y0 c13638y4 = this.f48089b;
        c13638y4.f47571X = value;
        c13638y4.notifyPropertyChanged(32);
        this.f48089b.notifyChange();
    }

    /* JADX INFO: renamed from: K1 */
    public final void m17442K1() {
        C13655e1 c13655e1;
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null || mediaBrowser.m4108g().getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, false) || (c13655e1 = this.f48088a) == null) {
            return;
        }
        long currentPosition = mediaBrowser.getCurrentPosition();
        if (c13655e1.f47674X) {
            return;
        }
        c13655e1.f47678b0 = currentPosition;
        C13638Y0 c13638y0 = c13655e1.f47672V;
        c13638y0.f47575b = ((int) currentPosition) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        c13638y0.notifyPropertyChanged(122);
        c13638y0.notifyPropertyChanged(C13449BR.totalTime);
        c13638y0.notifyPropertyChanged(C13449BR.elapsedTimeFormatted);
        c13638y0.notifyPropertyChanged(C13449BR.totalTimeFormatted);
    }

    /* JADX INFO: renamed from: L1 */
    public final void m17443L1(C24676a[] c24676aArr) {
        int length = c24676aArr.length;
        if (c24676aArr.length > 0) {
            this.f48079H.mo29055t0(String.valueOf(c24676aArr.length));
            this.f48079H.mo29056u0(getString(R.string.number_participants, Integer.valueOf(c24676aArr.length)));
        }
    }

    /* JADX INFO: renamed from: M1 */
    public final void m17444M1(float f10, int i10, int i11) {
        if (mo17350u1() == null) {
            return;
        }
        if (i10 != 0 && i11 != 0) {
            m17436E1(true, mo17424i1((i10 * f10) / i11));
            return;
        }
        Size sizeMo17425p1 = getF47966f0();
        if (sizeMo17425p1.getWidth() <= 0 || sizeMo17425p1.getHeight() <= 0) {
            return;
        }
        m17436E1(false, sizeMo17425p1);
    }

    /* JADX INFO: renamed from: f1 */
    public abstract void mo17341f1();

    /* JADX INFO: renamed from: g1 */
    public final void m17445g1() {
        C8882k c8882k = this.f48094g;
        int i10 = c8882k.f31042a;
        int i11 = i10 - 1;
        if (i11 != i10) {
            c8882k.f31042a = i11;
            c8882k.notifyChange();
        }
    }

    /* JADX INFO: renamed from: h1 */
    public final boolean m17446h1(int i10) {
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        if (parentFragment == null || !(parentFragment instanceof PlayerMainFragment)) {
            return false;
        }
        BottomSheetBehavior<View> bottomSheetBehavior = ((PlayerMainFragment) parentFragment).f47920c;
        return (bottomSheetBehavior != null ? bottomSheetBehavior.f55859n0 : -1) == i10;
    }

    /* JADX INFO: renamed from: i1 */
    public abstract Size mo17424i1(float f10);

    /* JADX INFO: renamed from: j1 */
    public final void m17447j1() {
        ActivityC9033t owner = getActivity();
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c factory = owner.getDefaultViewModelProviderFactory();
        AbstractC23015a defaultCreationExtras = owner.getDefaultViewModelCreationExtras();
        C19981l.m26525g(factory, "factory");
        C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
        C23411d c23411d = new C23411d(viewModelStore, factory, defaultCreationExtras);
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(PlayerActivityViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        PlayerActivityViewModel playerActivityViewModel = (PlayerActivityViewModel) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        if (!playerActivityViewModel.getSharePlayConnected()) {
            m17434B1();
            return;
        }
        InterfaceC8251a interfaceC8251aM17274b = C13635X.m17273a().m17274b();
        C24676a[] c24676aArrMo10796d = interfaceC8251aM17274b.mo10796d();
        int length = c24676aArrMo10796d.length;
        interfaceC8251aM17274b.toString();
        if (c24676aArrMo10796d.length <= 0) {
            m17434B1();
            return;
        }
        if (this.f48081M) {
            m17443L1(c24676aArrMo10796d);
            return;
        }
        if (this.f48087X == null) {
            a aVar = new a();
            this.f48087X = aVar;
            interfaceC8251aM17274b.mo10793a(aVar);
        }
        String routeTypeString = playerActivityViewModel.getRouteTypeString(getContext());
        this.f48081M = true;
        this.f48079H.mo29055t0(String.valueOf(c24676aArrMo10796d.length));
        this.f48079H.mo29056u0(getString(R.string.number_participants, Integer.valueOf(c24676aArrMo10796d.length)));
        for (C24676a c24676a : c24676aArrMo10796d) {
            if (c24676a.f84146e) {
                boolean zIsEmpty = routeTypeString.isEmpty();
                String str = c24676a.f84145d;
                if (zIsEmpty) {
                    this.f48079H.mo29057v0(getString(R.string.shareplay_invite_upsell_title_alternative, str));
                    break;
                } else {
                    this.f48079H.mo29057v0(getString(R.string.shareplay_nowplaying_displayname, str, routeTypeString));
                    break;
                }
            }
        }
        this.f48079H.f75228i0.setOnClickListener(new ViewOnClickListenerC13788l(this));
        m17440I1(ChromecastHelper.isChromecastEnabled());
    }

    /* JADX INFO: renamed from: k1 */
    public final void m17448k1() {
        boolean z10 = getContext() != null && getResources().getBoolean(R.bool.draws_under_system_bars);
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        if (z10 && mo17351x1() && (parentFragment instanceof PlayerMainFragment)) {
            View view = ((PlayerMainFragment) parentFragment).f47922d.f73402e0;
            if (view.getAlpha() != 1.0f) {
                view.animate().alpha(1.0f).setInterpolator(new AccelerateInterpolator()).start();
            }
        }
    }

    /* JADX INFO: renamed from: l1 */
    public final AbstractC25927m m17449l1(final int i10, final long j10) {
        final AtomicReference atomicReference = new AtomicReference(null);
        final C3651d c3651dM2312i = C1369o.m2312i(i10, String.valueOf(j10));
        if (C10503a.m15114d0() == null) {
            C7847c c7847c = C10503a.f38360F;
            Objects.requireNonNull(c7847c, "observable is null");
            return new C3339t(c7847c, null).m32292f(new InterfaceC0875g() { // from class: com.apple.android.music.player.fragment.h
                @Override // p083Dh.InterfaceC0875g
                /* JADX INFO: renamed from: apply */
                public final Object mo32311apply(Object obj) {
                    AbstractC13790m abstractC13790m = this.f48055a;
                    abstractC13790m.getClass();
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    long j11 = j10;
                    return zBooleanValue ? abstractC13790m.m17449l1(i10, j11) : AbstractC25927m.m32287g(new Pair((String) atomicReference.get(), Long.valueOf(j11)));
                }
            });
        }
        return ((C10503a) C10503a.m15114d0()).mo15093q(Collections.singletonList(c3651dM2312i)).m32293h(new InterfaceC0875g() { // from class: com.apple.android.music.player.fragment.i
            @Override // p083Dh.InterfaceC0875g
            /* JADX INFO: renamed from: apply */
            public final Object mo32311apply(Object obj) {
                Vector<C23670a.a> vectorM30043a = ((C23670a) obj).m30043a(c3651dM2312i);
                AtomicReference atomicReference2 = atomicReference;
                if (vectorM30043a != null && !vectorM30043a.isEmpty()) {
                    atomicReference2.set(C19120e.m25340a(vectorM30043a.get(0).f79153b));
                }
                return new Pair((String) atomicReference2.get(), Long.valueOf(j10));
            }
        });
    }

    /* JADX INFO: renamed from: m1 */
    public abstract PlayerTransitionImageView mo17344m1();

    /* JADX INFO: renamed from: n1 */
    public abstract CustomMediaRouteButton mo17345n1();

    /* JADX INFO: renamed from: o1 */
    public abstract View[] getF47971k0();

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f48089b = new C13638Y0();
        this.f48088a = new C13655e1(getContext(), this.f48089b);
        this.f48095h = new e();
        this.f48096j = new f();
        this.f48097k = new g();
        this.f48098l = new h();
        this.f48099x = new i();
        this.f48086W = new j();
        this.f48085V = new Handler(Looper.getMainLooper(), new k());
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onDestroyView() {
        InterfaceC8251a interfaceC8251aM17274b;
        C13792n c13792n;
        super.onDestroyView();
        C1973f c1973f = this.f48100y;
        if (c1973f != null) {
            EnumC1101b.m1809a(c1973f);
            this.f48100y = null;
        }
        if (this.f48095h != null) {
            C20390b.m26863b().m26873l(this.f48095h);
        }
        if (this.f48096j != null) {
            C20390b.m26863b().m26873l(this.f48096j);
        }
        if (this.f48097k != null) {
            C20390b.m26863b().m26873l(this.f48097k);
        }
        if (this.f48098l != null) {
            C20390b.m26863b().m26873l(this.f48098l);
        }
        if (this.f48099x != null) {
            C20390b.m26863b().m26873l(this.f48099x);
        }
        C3832m c3832m = this.f48091d;
        if (c3832m != null && (c13792n = this.f48092e) != null) {
            c3832m.m5890j(c13792n);
            this.f48091d = null;
        }
        this.f48085V.removeCallbacksAndMessages(null);
        if (this.f48087X == null || (interfaceC8251aM17274b = C13635X.m17273a().m17274b()) == null) {
            return;
        }
        interfaceC8251aM17274b.mo10798f(this.f48087X);
        this.f48087X = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onHiddenChanged(boolean z10) {
        MediaPlayerController mediaPlayerController;
        super.onHiddenChanged(z10);
        if (z10) {
            C13658f1.m17312e(getF47971k0());
            return;
        }
        if (mo17350u1() != null) {
            C13655e1 c13655e1 = this.f48088a;
            SurfaceTexture surfaceTexture = mo17350u1().getSurfaceTexture();
            c13655e1.getClass();
            if (surfaceTexture != null) {
                Surface surface = new Surface(surfaceTexture);
                if (c13655e1.getMediaBrowser() != null && (mediaPlayerController = C13635X.m17273a().f47560b) != null) {
                    mediaPlayerController.setVideoOutputSurface(surface);
                }
            }
        }
        m17448k1();
        m17435C1();
        m17447j1();
        C2806x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            m17441J1(mediaBrowser.m4108g());
        }
        if (isResumed() && m17446h1(3)) {
            mo17341f1();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onPause() {
        MediaPlayerController mediaPlayerController;
        super.onPause();
        if (this.f48093f) {
            this.f48093f = false;
            if ((m17446h1(3) || m17446h1(1)) && this.f48088a.getMediaBrowser() != null && (mediaPlayerController = C13635X.m17273a().f47560b) != null) {
                mediaPlayerController.setVideoOutputSurface(null);
            }
        }
        C13658f1.m17312e(getF47971k0());
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public void onResume() {
        MediaPlayerController mediaPlayerController;
        super.onResume();
        while (true) {
            LinkedList linkedList = f48078Y;
            if (linkedList.isEmpty()) {
                break;
            } else {
                ((SurfaceTexture) linkedList.remove()).release();
            }
        }
        if (!this.f48093f) {
            this.f48093f = true;
            SurfaceTexture surfaceTexture = mo17350u1().getSurfaceTexture();
            if (surfaceTexture != null) {
                if ((m17446h1(3) || m17446h1(1)) && !isHidden()) {
                    C13655e1 c13655e1 = this.f48088a;
                    c13655e1.getClass();
                    Surface surface = new Surface(surfaceTexture);
                    if (c13655e1.getMediaBrowser() != null && (mediaPlayerController = C13635X.m17273a().f47560b) != null) {
                        mediaPlayerController.setVideoOutputSurface(surface);
                    }
                    if (!this.f48080L) {
                        mo17326D1();
                    }
                }
                m17445g1();
            } else {
                this.f48093f = false;
            }
        }
        if (!m17446h1(3) || isHidden()) {
            return;
        }
        mo17341f1();
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m17448k1();
        View viewFindViewById = view.findViewById(R.id.player_queue);
        View[] viewArr = {view.findViewById(R.id.badge_platter), view.findViewById(R.id.shuffle_repeat_badge)};
        View viewFindViewById2 = getView().findViewById(R.id.player_lyrics);
        if (viewFindViewById2 != null) {
            this.f48079H = (AbstractC22647t2) C8878g.m11714c(viewFindViewById2);
        } else if (viewFindViewById != null) {
            this.f48079H = (AbstractC22647t2) C8878g.m11714c(viewFindViewById);
        }
        boolean z10 = getResources().getBoolean(R.bool.isrtl);
        float dimension = view.getResources().getDimension(R.dimen.badge_platter_offset);
        float paddingEnd = z10 ? viewFindViewById.getPaddingEnd() - dimension : (-viewFindViewById.getPaddingEnd()) + dimension;
        float paddingTop = viewFindViewById.getPaddingTop() - dimension;
        for (int i10 = 0; i10 < 2; i10++) {
            View view2 = viewArr[i10];
            view2.setTranslationX(paddingEnd);
            view2.setTranslationY(paddingTop);
        }
        C20390b.m26863b().m26871j(0, this.f48095h, false);
        C20390b.m26863b().m26871j(0, this.f48096j, false);
        C20390b.m26863b().m26871j(0, this.f48097k, false);
        C20390b.m26863b().m26871j(0, this.f48098l, false);
        C20390b.m26863b().m26871j(0, this.f48099x, false);
        this.f48093f = true;
        TextureView textureViewMo17350u1 = mo17350u1();
        this.f48093f = false;
        textureViewMo17350u1.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC13794o(this));
        Object sharedElementEnterTransition = getSharedElementEnterTransition();
        if (sharedElementEnterTransition instanceof AbstractC23659p) {
            ((AbstractC23659p) sharedElementEnterTransition).m30017a(new C13784j(this));
        } else {
            this.f48084U = false;
        }
        m17447j1();
    }

    /* JADX INFO: renamed from: p1 */
    public abstract Size getF47966f0();

    /* JADX INFO: renamed from: q1 */
    public abstract C3933e mo17347q1();

    /* JADX INFO: renamed from: r1 */
    public abstract SparseArray<Runnable> mo17379r1(Message message);

    /* JADX INFO: renamed from: s1 */
    public abstract CustomTextView mo17348s1();

    /* JADX INFO: renamed from: t1 */
    public abstract CustomTextView mo17349t1();

    /* JADX INFO: renamed from: u1 */
    public abstract TextureView mo17350u1();

    /* JADX INFO: renamed from: v1 */
    public abstract Matrix getF47967g0();

    /* JADX INFO: renamed from: w1 */
    public final void m17450w1() {
        C10309b c10309bM14779e;
        C3831l c3831lM14782b;
        boolean zIsChromecastEnabled = ChromecastHelper.isChromecastEnabled();
        CustomMediaRouteButton customMediaRouteButtonMo17345n1 = mo17345n1();
        int i10 = 4;
        if (!zIsChromecastEnabled) {
            if (customMediaRouteButtonMo17345n1 != null) {
                customMediaRouteButtonMo17345n1.setVisibility(4);
                return;
            }
            return;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        if (customMediaRouteButtonMo17345n1 != null) {
            this.f48091d = C3832m.m5880d(contextM15193a);
            ArrayList arrayList = C10308a.f37798a;
            C20856m.m27423d("Must be called from the main thread.");
            C20856m.m27423d("Must be called from the main thread.");
            C18732b c18732b = C10309b.f37800n;
            C20856m.m27423d("Must be called from the main thread.");
            try {
                c10309bM14779e = C10309b.m14779e(contextM15193a);
            } catch (RuntimeException e10) {
                C10309b.f37800n.m24858c("Failed to load module from Google Play services. Cast will not work properly. Might due to outdated Google Play services. Ignoring this failure silently.", e10);
                c10309bM14779e = null;
            }
            if (c10309bM14779e != null && (c3831lM14782b = c10309bM14779e.m14782b()) != null) {
                customMediaRouteButtonMo17345n1.setRouteSelector(c3831lM14782b);
            }
            synchronized (C10308a.f37799b) {
                C10308a.f37798a.add(new WeakReference(customMediaRouteButtonMo17345n1));
            }
            C16873t3.m20686a(EnumC16598N2.CAST_DEFAULT_MEDIA_ROUTER_DIALOG);
            C3832m c3832m = this.f48091d;
            C3831l c3831lM14782b2 = C10309b.m14779e(contextM15193a).m14782b();
            c3832m.getClass();
            if (C3832m.m5885i(c3831lM14782b2, 0) && !this.f48081M) {
                i10 = 0;
            }
            customMediaRouteButtonMo17345n1.setVisibility(i10);
            this.f48092e = new C13792n(this, contextM15193a, customMediaRouteButtonMo17345n1);
            this.f48091d.m5889a(C10309b.m14779e(contextM15193a).m14782b(), this.f48092e, 2);
        }
    }

    /* JADX INFO: renamed from: x1 */
    public abstract boolean mo17351x1();

    /* JADX INFO: renamed from: y1 */
    public void mo17352y1(int i10) {
        if (getParentFragment() == null || getParentFragment().hashCode() != i10) {
            return;
        }
        C13655e1 c13655e1 = this.f48088a;
        Runnable runnable = c13655e1.f47676Z;
        if (runnable != null) {
            runnable.run();
            c13655e1.f47676Z = null;
        }
        m17439H1();
        C13658f1.m17312e(getF47971k0());
    }

    /* JADX INFO: renamed from: z1 */
    public void mo17353z1(int i10) {
        if (getParentFragment() == null || getParentFragment().hashCode() != i10) {
            return;
        }
        this.f48088a.getClass();
        m17435C1();
        if (!isResumed() || isHidden()) {
            return;
        }
        mo17341f1();
    }

    public void onBottomSheetSlide(float f10) {
    }
}
