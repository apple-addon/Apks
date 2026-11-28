package com.apple.android.music.player.fragment;

import J4.C1483x;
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
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.fragment.C3464a;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.events.ConnectedToNetworkEvent;
import com.apple.android.music.events.NoNetworkEvent;
import com.apple.android.music.events.PlayerFragmentCollapsedEvent;
import com.apple.android.music.events.PlayerFragmentExpandedEvent;
import com.apple.android.music.events.PlayerFragmentSlideEvent;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.PlaybackExtras;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.player.PlaybackFormat;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.apple.android.music.player.f1;
import com.apple.android.music.player.g1;
import com.apple.android.music.player.mediarouter.cast.ChromecastHelper;
import com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.viewmodel.PlayerActivityViewModel;
import com.google.android.gms.internal.cast.C4507t3;
import com.google.android.gms.internal.cast.N2;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicReference;
import p060ce.C3201a;
import p060ce.C3202b;
import p146ge.C4993b;
import p283ne.C5538m;
import p338q8.AbstractC6122t2;
import p338q8.InterfaceC6171w0;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3918m extends C3464a implements ia.a.c {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final LinkedList f46806Y = new LinkedList();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public AbstractC6122t2 f46807H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f46808L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f46809M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public Size f46810Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public AnimatorSet f46811T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f46812U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public Handler f46813V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public j f46814W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public a f46815X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e1 f46816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Y0 f46817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BaseContentItem f46818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public N4.m f46819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C3920n f46820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f46821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.databinding.k f46822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f46823h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f46824j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f46825k;
    public h l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public i f46826x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Hh.f f46827y;

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Z9.a.InterfaceC0318a {

        /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC0553a implements Runnable {
            public RunnableC0553a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC3918m.this.B1();
            }
        }

        public a() {
        }

        @Override // Z9.a.InterfaceC0318a
        public final void a() {
            AbstractC3918m abstractC3918m = AbstractC3918m.this;
            if (abstractC3918m.getActivity() != null) {
                abstractC3918m.getActivity().runOnUiThread(new RunnableC0553a());
            }
        }

        @Override // Z9.a.InterfaceC0318a
        public final void b(p458wc.a[] aVarArr, p458wc.a[] aVarArr2) {
            AbstractC3918m.this.L1(aVarArr2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PlayerTransitionImageView f46830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Size f46832c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f46833d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ TextureView f46834e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f46835f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f46836g;

        public b(PlayerTransitionImageView playerTransitionImageView, int i10, Size size, int i11, TextureView textureView, int i12, int i13) {
            this.f46830a = playerTransitionImageView;
            this.f46831b = i10;
            this.f46832c = size;
            this.f46833d = i11;
            this.f46834e = textureView;
            this.f46835f = i12;
            this.f46836g = i13;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            PlayerTransitionImageView playerTransitionImageView = this.f46830a;
            ViewGroup.LayoutParams layoutParams = playerTransitionImageView.getLayoutParams();
            int i10 = this.f46831b;
            Size size = this.f46832c;
            layoutParams.width = Math.round(((size.getWidth() - i10) * animatedFraction) + i10);
            int i11 = this.f46833d;
            layoutParams.height = Math.round(((size.getHeight() - i11) * animatedFraction) + i11);
            playerTransitionImageView.setLayoutParams(layoutParams);
            TextureView textureView = this.f46834e;
            ViewGroup.LayoutParams layoutParams2 = textureView.getLayoutParams();
            int i12 = this.f46835f;
            layoutParams2.width = Math.round(((size.getWidth() - i12) * animatedFraction) + i12);
            int i13 = this.f46836g;
            layoutParams2.height = Math.round((animatedFraction * (size.getHeight() - i13)) + i13);
            textureView.setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f46837a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f46838b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PlayerTransitionImageView f46839c;

        public c(boolean z10, PlayerTransitionImageView playerTransitionImageView) {
            this.f46838b = z10;
            this.f46839c = playerTransitionImageView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f46837a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f46838b && !this.f46837a) {
                this.f46839c.setVisibility(4);
            }
            AbstractC3918m.this.f46811T = null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends androidx.databinding.h.a {
        public d() {
        }

        @Override // androidx.databinding.h.a
        public final void a(int i10, androidx.databinding.h hVar) {
            AbstractC3918m abstractC3918m = AbstractC3918m.this;
            if (abstractC3918m.f46822g.f30588a == 0) {
                hVar.removeOnPropertyChangedCallback(this);
                abstractC3918m.startPostponedEnterTransition();
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e {
        public e() {
        }

        public void onEventMainThread(PlayerFragmentExpandedEvent playerFragmentExpandedEvent) {
            AbstractC3918m.this.z1(playerFragmentExpandedEvent.f43084a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f {
        public f() {
        }

        public void onEventMainThread(PlayerFragmentCollapsedEvent playerFragmentCollapsedEvent) {
            AbstractC3918m.this.y1(playerFragmentCollapsedEvent.f43083a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g {
        public g() {
        }

        public void onEventMainThread(PlayerFragmentSlideEvent playerFragmentSlideEvent) {
            AbstractC3918m.this.onBottomSheetSlide(playerFragmentSlideEvent.f43085a);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h {
        public h() {
        }

        public void onEventMainThread(ConnectedToNetworkEvent connectedToNetworkEvent) {
            AbstractC3918m.this.A1(true);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$i */
    /* JADX INFO: compiled from: MusicApp */
    public class i {
        public i() {
        }

        public void onEventMainThread(NoNetworkEvent noNetworkEvent) {
            AbstractC3918m.this.A1(false);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.m$j */
    /* JADX INFO: compiled from: MusicApp */
    public class j implements CustomTextView.e {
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
            AbstractC3918m abstractC3918m = AbstractC3918m.this;
            SparseArray<Runnable> sparseArrayR1 = abstractC3918m.r1(message);
            if (sparseArrayR1 != null && (runnable = sparseArrayR1.get(message.what)) != null) {
                runnable.run();
                return true;
            }
            int i10 = message.what;
            if (i10 == R.id.check_title_marquee) {
                CustomTextView customTextViewT1 = abstractC3918m.t1();
                CustomTextView customTextViewS1 = abstractC3918m.s1();
                if ((customTextViewT1.h() && !customTextViewT1.j()) || (customTextViewS1.h() && !customTextViewS1.j())) {
                    return true;
                }
                abstractC3918m.H1();
                abstractC3918m.G1();
                return true;
            }
            if (i10 != R.id.message_update_progress) {
                if (i10 != R.id.start_title_marquee) {
                    return false;
                }
                abstractC3918m.G1();
                return true;
            }
            C1483x mediaBrowser = abstractC3918m.getMediaBrowser();
            if (mediaBrowser == null || !mediaBrowser.isPlaying() || !abstractC3918m.getLifecycle().b().a(AbstractC2922u.b.STARTED)) {
                return false;
            }
            abstractC3918m.K1();
            abstractC3918m.f46813V.sendEmptyMessageDelayed(R.id.message_update_progress, 1000L);
            return true;
        }
    }

    public AbstractC3918m() {
        androidx.databinding.k kVar = new androidx.databinding.k(2);
        this.f46822g = kVar;
        kVar.addOnPropertyChangedCallback(new d());
        this.f46812U = true;
    }

    public void A1(boolean z10) {
        AbstractC6122t2 abstractC6122t2 = this.f46807H;
        if (abstractC6122t2 != null) {
            abstractC6122t2.r0(abstractC6122t2.f73530s0);
            this.f46807H.n();
        }
    }

    public final void B1() {
        Z9.a aVarB;
        Wa.d dVar;
        this.f46807H.t0(null);
        e1 e1Var = this.f46816a;
        Context context = getContext();
        e1Var.getClass();
        if (context instanceof p212k.d) {
            p212k.d dVar2 = (p212k.d) context;
            if (!dVar2.isFinishing() && (dVar = (Wa.d) dVar2.M().E("SharePlaySessionManagerFragment")) != null) {
                ExtensionsKt.w(dVar);
            }
        }
        this.f46809M = false;
        if (this.f46815X != null && (aVarB = com.apple.android.music.player.X.a().b()) != null) {
            aVarB.f(this.f46815X);
            this.f46815X = null;
        }
        I1(ChromecastHelper.isChromecastEnabled());
    }

    public final void C1() {
        H1();
        this.f46813V.sendEmptyMessageDelayed(R.id.start_title_marquee, 3000L);
    }

    public abstract void D1();

    public final void E1(boolean z10, Size size) {
        Size size2;
        if (this.f46808L == z10 && (size == (size2 = this.f46810Q) || size.equals(size2))) {
            return;
        }
        this.f46808L = z10;
        this.f46810Q = size;
        TextureView textureViewU1 = u1();
        PlayerTransitionImageView playerTransitionImageViewM1 = m1();
        if (textureViewU1 == null || playerTransitionImageViewM1 == null) {
            return;
        }
        int width = playerTransitionImageViewM1.getWidth();
        int height = playerTransitionImageViewM1.getHeight();
        int width2 = textureViewU1.getWidth();
        int height2 = textureViewU1.getHeight();
        boolean z11 = (width == size.getWidth() && height == size.getHeight() && width2 == size.getWidth() && height2 == size.getHeight()) ? false : true;
        if (this.f46812U || !z11) {
            ViewGroup.LayoutParams layoutParams = playerTransitionImageViewM1.getLayoutParams();
            layoutParams.width = size.getWidth();
            layoutParams.height = size.getHeight();
            playerTransitionImageViewM1.setLayoutParams(layoutParams);
            ViewGroup.LayoutParams layoutParams2 = textureViewU1.getLayoutParams();
            layoutParams2.width = size.getWidth();
            layoutParams2.height = size.getHeight();
            textureViewU1.setLayoutParams(layoutParams2);
            playerTransitionImageViewM1.setVisibility(z10 ? 4 : 0);
            playerTransitionImageViewM1.setAlpha(z10 ? 0.0f : 1.0f);
            textureViewU1.setAlpha(z10 ? 1.0f : 0.0f);
            return;
        }
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(playerTransitionImageViewM1, (Property<PlayerTransitionImageView, Float>) property, z10 ? 0.0f : 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textureViewU1, (Property<TextureView, Float>) property, z10 ? 1.0f : 0.0f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new b(playerTransitionImageViewM1, width, size, height, textureViewU1, width2, height2));
        if (z10) {
            objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        } else {
            playerTransitionImageViewM1.setVisibility(0);
            objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
            objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, valueAnimatorOfFloat);
        animatorSet.addListener(new c(z10, playerTransitionImageViewM1));
        AnimatorSet animatorSet2 = this.f46811T;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.f46811T = animatorSet;
        animatorSet.start();
    }

    public final void F1(final InterfaceC6171w0 interfaceC6171w0, final PlayerTransitionImageView playerTransitionImageView, final PlaybackItem playbackItem) {
        ActivityC2871t activity = getActivity();
        if (activity == null || activity.isDestroyed()) {
            return;
        }
        playerTransitionImageView.k();
        final String imageUrl = playbackItem.getImageUrl();
        long collectionPersistentId = playbackItem.getCollectionPersistentId();
        if (imageUrl == null || !imageUrl.startsWith("content://") || p179i7.f.INSTANCE.g(collectionPersistentId) != null || p179i7.a.i(collectionPersistentId)) {
            g1.i(imageUrl, interfaceC6171w0, playerTransitionImageView, playbackItem, true, null);
            return;
        }
        Hh.f fVar = this.f46827y;
        if (fVar != null) {
            Eh.b.a(fVar);
        }
        playerTransitionImageView.setImageDrawable(null);
        this.f46827y = l1(playbackItem.getContentType(), playbackItem.getPersistentId()).i(p502yh.a.a()).j(new Dh.e() { // from class: com.apple.android.music.player.fragment.f
            /* JADX WARN: Type inference failed for: r3v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
            @Override // Dh.e
            public final void accept(Object obj) {
                Pair pair = (Pair) obj;
                AbstractC3918m abstractC3918m = this.f46771a;
                if (abstractC3918m.f46818c != null && ((Long) pair.second).longValue() == abstractC3918m.f46818c.getPersistentId()) {
                    g1.i((String) pair.first, interfaceC6171w0, playerTransitionImageView, playbackItem, true, null);
                }
                Hh.f fVar2 = abstractC3918m.f46827y;
                fVar2.getClass();
                Eh.b.a(fVar2);
                abstractC3918m.f46827y = null;
            }
        }, new Dh.e() { // from class: com.apple.android.music.player.fragment.g
            @Override // Dh.e
            public final void accept(Object obj) {
                AbstractC3918m abstractC3918m = this.f46776a;
                abstractC3918m.getClass();
                ((Throwable) obj).getMessage();
                g1.i(imageUrl, interfaceC6171w0, playerTransitionImageView, playbackItem, true, null);
                Hh.f fVar2 = abstractC3918m.f46827y;
                fVar2.getClass();
                Eh.b.a(fVar2);
                abstractC3918m.f46827y = null;
            }
        });
    }

    public final void G1() {
        CustomTextView customTextViewT1 = t1();
        CustomTextView customTextViewS1 = s1();
        customTextViewT1.setBlockAccessibilityAnnounceForMarquee(true);
        customTextViewS1.setBlockAccessibilityAnnounceForMarquee(true);
        customTextViewT1.setSelected(true);
        customTextViewS1.setSelected(true);
        customTextViewT1.setBlockAccessibilityAnnounceForMarquee(false);
        customTextViewS1.setBlockAccessibilityAnnounceForMarquee(false);
        customTextViewT1.setMarqueeListener(this.f46814W);
        customTextViewS1.setMarqueeListener(this.f46814W);
    }

    public final void H1() {
        CustomTextView customTextViewT1 = t1();
        CustomTextView customTextViewS1 = s1();
        customTextViewT1.setMarqueeListener(null);
        customTextViewS1.setMarqueeListener(null);
        this.f46813V.removeMessages(R.id.start_title_marquee);
        this.f46813V.removeMessages(R.id.check_title_marquee);
        customTextViewT1.setSelected(false);
        customTextViewS1.setSelected(false);
    }

    public final void I1(boolean z10) {
        if (n1() != null) {
            int i10 = 4;
            if (!this.f46809M && z10) {
                i10 = 0;
            }
            n1().setVisibility(i10);
        }
    }

    public final void J1(Bundle bundle) {
        PlaybackFormat playbackFormat = PlaybackExtras.readPlaybackFormat(bundle);
        int bitDepth = playbackFormat != null ? playbackFormat.getBitDepth() : -1;
        int sampleRate = playbackFormat != null ? playbackFormat.getSampleRate() : -1;
        String codecMimeType = playbackFormat != null ? playbackFormat.getCodecMimeType() : null;
        int i10 = bundle.getInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_AUDIO_VARIANT, -1);
        AudioCapability audioCapability = AudioCapability.Undefined;
        int value = audioCapability.getValue();
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null && mediaBrowser.i0().f87167J != null) {
            value = mediaBrowser.i0().f87167J.getInt(MediaSessionConstants.METADATA_KEY_AUDIO_FLAVOR, audioCapability.getValue());
        }
        Y0 y10 = this.f46817b;
        y10.f46297T = bitDepth;
        y10.notifyPropertyChanged(30);
        Y0 y11 = this.f46817b;
        y11.f46298U = sampleRate;
        y11.notifyPropertyChanged(31);
        Y0 y12 = this.f46817b;
        y12.f46299V = codecMimeType;
        y12.notifyPropertyChanged(81);
        Y0 y13 = this.f46817b;
        y13.f46300W = i10;
        y13.notifyPropertyChanged(33);
        Y0 y14 = this.f46817b;
        y14.f46301X = value;
        y14.notifyPropertyChanged(32);
        this.f46817b.notifyChange();
    }

    public final void K1() {
        e1 e1Var;
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser == null || mediaBrowser.g().getBoolean(MediaSessionConstants.PLAYBACK_STATE_EXTRA_LIVE_STREAM, false) || (e1Var = this.f46816a) == null) {
            return;
        }
        long currentPosition = mediaBrowser.getCurrentPosition();
        if (e1Var.f46403X) {
            return;
        }
        e1Var.f46407b0 = currentPosition;
        Y0 y10 = e1Var.f46401V;
        y10.f46305b = ((int) currentPosition) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        y10.notifyPropertyChanged(122);
        y10.notifyPropertyChanged(BR.totalTime);
        y10.notifyPropertyChanged(BR.elapsedTimeFormatted);
        y10.notifyPropertyChanged(BR.totalTimeFormatted);
    }

    public final void L1(p458wc.a[] aVarArr) {
        int length = aVarArr.length;
        if (aVarArr.length > 0) {
            this.f46807H.t0(String.valueOf(aVarArr.length));
            this.f46807H.u0(getString(R.string.number_participants, Integer.valueOf(aVarArr.length)));
        }
    }

    public final void M1(float f10, int i10, int i11) {
        if (u1() == null) {
            return;
        }
        if (i10 != 0 && i11 != 0) {
            E1(true, i1((i10 * f10) / i11));
            return;
        }
        Size sizeP1 = getF46694f0();
        if (sizeP1.getWidth() <= 0 || sizeP1.getHeight() <= 0) {
            return;
        }
        E1(false, sizeP1);
    }

    public abstract void f1();

    public final void g1() {
        androidx.databinding.k kVar = this.f46822g;
        int i10 = kVar.f30588a;
        int i11 = i10 - 1;
        if (i11 != i10) {
            kVar.f30588a = i11;
            kVar.notifyChange();
        }
    }

    public final boolean h1(int i10) {
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        if (parentFragment == null || !(parentFragment instanceof PlayerMainFragment)) {
            return false;
        }
        BottomSheetBehavior<View> bottomSheetBehavior = ((PlayerMainFragment) parentFragment).f46649c;
        return (bottomSheetBehavior != null ? bottomSheetBehavior.f54409n0 : -1) == i10;
    }

    public abstract Size i1(float f10);

    public final void j1() {
        ActivityC2871t owner = getActivity();
        kotlin.jvm.internal.l.g(owner, "owner");
        androidx.lifecycle.f0 viewModelStore = owner.getViewModelStore();
        androidx.lifecycle.e0.c factory = owner.getDefaultViewModelProviderFactory();
        p374s3.a defaultCreationExtras = owner.getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.l.g(factory, "factory");
        kotlin.jvm.internal.l.g(defaultCreationExtras, "defaultCreationExtras");
        p413u3.d dVar = new p413u3.d(viewModelStore, factory, defaultCreationExtras);
        p445vi.d dVarK = p287ni.a.k(PlayerActivityViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        PlayerActivityViewModel playerActivityViewModel = (PlayerActivityViewModel) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        if (!playerActivityViewModel.getSharePlayConnected()) {
            B1();
            return;
        }
        Z9.a aVarB = com.apple.android.music.player.X.a().b();
        p458wc.a[] aVarArrD = aVarB.d();
        int length = aVarArrD.length;
        aVarB.toString();
        if (aVarArrD.length <= 0) {
            B1();
            return;
        }
        if (this.f46809M) {
            L1(aVarArrD);
            return;
        }
        if (this.f46815X == null) {
            a aVar = new a();
            this.f46815X = aVar;
            aVarB.a(aVar);
        }
        String routeTypeString = playerActivityViewModel.getRouteTypeString(getContext());
        this.f46809M = true;
        this.f46807H.t0(String.valueOf(aVarArrD.length));
        this.f46807H.u0(getString(R.string.number_participants, Integer.valueOf(aVarArrD.length)));
        for (p458wc.a aVar2 : aVarArrD) {
            if (aVar2.f82302e) {
                boolean zIsEmpty = routeTypeString.isEmpty();
                String str = aVar2.f82301d;
                if (zIsEmpty) {
                    this.f46807H.v0(getString(R.string.shareplay_invite_upsell_title_alternative, str));
                    break;
                } else {
                    this.f46807H.v0(getString(R.string.shareplay_nowplaying_displayname, str, routeTypeString));
                    break;
                }
            }
        }
        this.f46807H.f73520i0.setOnClickListener(new ViewOnClickListenerC3916l(this));
        I1(ChromecastHelper.isChromecastEnabled());
    }

    public final void k1() {
        boolean z10 = getContext() != null && getResources().getBoolean(R.bool.draws_under_system_bars);
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        if (z10 && x1() && (parentFragment instanceof PlayerMainFragment)) {
            View view = ((PlayerMainFragment) parentFragment).f46651d.f71694e0;
            if (view.getAlpha() != 1.0f) {
                view.animate().alpha(1.0f).setInterpolator(new AccelerateInterpolator()).start();
            }
        }
    }

    public final p522zh.m l1(final int i10, final long j10) {
        final AtomicReference atomicReference = new AtomicReference(null);
        final M6.d dVarI = F9.o.i(i10, String.valueOf(j10));
        if (com.apple.android.medialibrary.library.a.d0() == null) {
            Xh.c cVar = com.apple.android.medialibrary.library.a.f37767F;
            Objects.requireNonNull(cVar, "observable is null");
            return new Kh.t(cVar, null).f(new Dh.g() { // from class: com.apple.android.music.player.fragment.h
                @Override // Dh.g
                /* JADX INFO: renamed from: apply */
                public final Object mo3apply(Object obj) {
                    AbstractC3918m abstractC3918m = this.f46783a;
                    abstractC3918m.getClass();
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    long j11 = j10;
                    return zBooleanValue ? abstractC3918m.l1(i10, j11) : p522zh.m.g(new Pair((String) atomicReference.get(), Long.valueOf(j11)));
                }
            });
        }
        return ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).q(Collections.singletonList(dVarI)).h(new Dh.g() { // from class: com.apple.android.music.player.fragment.i
            @Override // Dh.g
            /* JADX INFO: renamed from: apply */
            public final Object mo3apply(Object obj) {
                Vector<p434v6.a.C0853a> vectorA = ((p434v6.a) obj).a(dVarI);
                AtomicReference atomicReference2 = atomicReference;
                if (vectorA != null && !vectorA.isEmpty()) {
                    atomicReference2.set(p179i7.e.a(vectorA.get(0).f77396b));
                }
                return new Pair((String) atomicReference2.get(), Long.valueOf(j10));
            }
        });
    }

    public abstract PlayerTransitionImageView m1();

    public abstract CustomMediaRouteButton n1();

    /* JADX INFO: renamed from: o1 */
    public abstract View[] getF46699k0();

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f46817b = new Y0();
        this.f46816a = new e1(getContext(), this.f46817b);
        this.f46823h = new e();
        this.f46824j = new f();
        this.f46825k = new g();
        this.l = new h();
        this.f46826x = new i();
        this.f46814W = new j();
        this.f46813V = new Handler(Looper.getMainLooper(), new k());
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onDestroyView() {
        Z9.a aVarB;
        C3920n c3920n;
        super.onDestroyView();
        Hh.f fVar = this.f46827y;
        if (fVar != null) {
            Eh.b.a(fVar);
            this.f46827y = null;
        }
        if (this.f46823h != null) {
            p248lh.b.b().l(this.f46823h);
        }
        if (this.f46824j != null) {
            p248lh.b.b().l(this.f46824j);
        }
        if (this.f46825k != null) {
            p248lh.b.b().l(this.f46825k);
        }
        if (this.l != null) {
            p248lh.b.b().l(this.l);
        }
        if (this.f46826x != null) {
            p248lh.b.b().l(this.f46826x);
        }
        N4.m mVar = this.f46819d;
        if (mVar != null && (c3920n = this.f46820e) != null) {
            mVar.j(c3920n);
            this.f46819d = null;
        }
        this.f46813V.removeCallbacksAndMessages(null);
        if (this.f46815X == null || (aVarB = com.apple.android.music.player.X.a().b()) == null) {
            return;
        }
        aVarB.f(this.f46815X);
        this.f46815X = null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onHiddenChanged(boolean z10) {
        MediaPlayerController mediaPlayerController;
        super.onHiddenChanged(z10);
        if (z10) {
            f1.e(getF46699k0());
            return;
        }
        if (u1() != null) {
            e1 e1Var = this.f46816a;
            SurfaceTexture surfaceTexture = u1().getSurfaceTexture();
            e1Var.getClass();
            if (surfaceTexture != null) {
                Surface surface = new Surface(surfaceTexture);
                if (e1Var.getMediaBrowser() != null && (mediaPlayerController = com.apple.android.music.player.X.a().f46290b) != null) {
                    mediaPlayerController.setVideoOutputSurface(surface);
                }
            }
        }
        k1();
        C1();
        j1();
        C1483x mediaBrowser = getMediaBrowser();
        if (mediaBrowser != null) {
            J1(mediaBrowser.g());
        }
        if (isResumed() && h1(3)) {
            f1();
        }
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onPause() {
        MediaPlayerController mediaPlayerController;
        super.onPause();
        if (this.f46821f) {
            this.f46821f = false;
            if ((h1(3) || h1(1)) && this.f46816a.getMediaBrowser() != null && (mediaPlayerController = com.apple.android.music.player.X.a().f46290b) != null) {
                mediaPlayerController.setVideoOutputSurface(null);
            }
        }
        f1.e(getF46699k0());
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public void onResume() {
        MediaPlayerController mediaPlayerController;
        super.onResume();
        while (true) {
            LinkedList linkedList = f46806Y;
            if (linkedList.isEmpty()) {
                break;
            } else {
                ((SurfaceTexture) linkedList.remove()).release();
            }
        }
        if (!this.f46821f) {
            this.f46821f = true;
            SurfaceTexture surfaceTexture = u1().getSurfaceTexture();
            if (surfaceTexture != null) {
                if ((h1(3) || h1(1)) && !isHidden()) {
                    e1 e1Var = this.f46816a;
                    e1Var.getClass();
                    Surface surface = new Surface(surfaceTexture);
                    if (e1Var.getMediaBrowser() != null && (mediaPlayerController = com.apple.android.music.player.X.a().f46290b) != null) {
                        mediaPlayerController.setVideoOutputSurface(surface);
                    }
                    if (!this.f46808L) {
                        D1();
                    }
                }
                g1();
            } else {
                this.f46821f = false;
            }
        }
        if (!h1(3) || isHidden()) {
            return;
        }
        f1();
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        k1();
        View viewFindViewById = view.findViewById(R.id.player_queue);
        View[] viewArr = {view.findViewById(R.id.badge_platter), view.findViewById(R.id.shuffle_repeat_badge)};
        View viewFindViewById2 = getView().findViewById(R.id.player_lyrics);
        if (viewFindViewById2 != null) {
            this.f46807H = (AbstractC6122t2) androidx.databinding.g.c(viewFindViewById2);
        } else if (viewFindViewById != null) {
            this.f46807H = (AbstractC6122t2) androidx.databinding.g.c(viewFindViewById);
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
        p248lh.b.b().j(0, this.f46823h, false);
        p248lh.b.b().j(0, this.f46824j, false);
        p248lh.b.b().j(0, this.f46825k, false);
        p248lh.b.b().j(0, this.l, false);
        p248lh.b.b().j(0, this.f46826x, false);
        this.f46821f = true;
        TextureView textureViewU1 = u1();
        this.f46821f = false;
        textureViewU1.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC3922o(this));
        Object sharedElementEnterTransition = getSharedElementEnterTransition();
        if (sharedElementEnterTransition instanceof p433v5.p) {
            ((p433v5.p) sharedElementEnterTransition).a(new C3912j(this));
        } else {
            this.f46812U = false;
        }
        j1();
    }

    /* JADX INFO: renamed from: p1 */
    public abstract Size getF46694f0();

    public abstract N8.e q1();

    public abstract SparseArray<Runnable> r1(Message message);

    public abstract CustomTextView s1();

    public abstract CustomTextView t1();

    public abstract TextureView u1();

    /* JADX INFO: renamed from: v1 */
    public abstract Matrix getF46695g0();

    public final void w1() {
        C3202b c3202bE;
        N4.l lVarB;
        boolean zIsChromecastEnabled = ChromecastHelper.isChromecastEnabled();
        CustomMediaRouteButton customMediaRouteButtonN1 = n1();
        int i10 = 4;
        if (!zIsChromecastEnabled) {
            if (customMediaRouteButtonN1 != null) {
                customMediaRouteButtonN1.setVisibility(4);
                return;
            }
            return;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        if (customMediaRouteButtonN1 != null) {
            this.f46819d = N4.m.d(contextA);
            ArrayList arrayList = C3201a.f37219a;
            C5538m.d("Must be called from the main thread.");
            C5538m.d("Must be called from the main thread.");
            C4993b c4993b = C3202b.f37221n;
            C5538m.d("Must be called from the main thread.");
            try {
                c3202bE = C3202b.e(contextA);
            } catch (RuntimeException e10) {
                C3202b.f37221n.c("Failed to load module from Google Play services. Cast will not work properly. Might due to outdated Google Play services. Ignoring this failure silently.", e10);
                c3202bE = null;
            }
            if (c3202bE != null && (lVarB = c3202bE.b()) != null) {
                customMediaRouteButtonN1.setRouteSelector(lVarB);
            }
            synchronized (C3201a.f37220b) {
                C3201a.f37219a.add(new WeakReference(customMediaRouteButtonN1));
            }
            C4507t3.a(N2.CAST_DEFAULT_MEDIA_ROUTER_DIALOG);
            N4.m mVar = this.f46819d;
            N4.l lVarB2 = C3202b.e(contextA).b();
            mVar.getClass();
            if (N4.m.i(lVarB2, 0) && !this.f46809M) {
                i10 = 0;
            }
            customMediaRouteButtonN1.setVisibility(i10);
            this.f46820e = new C3920n(this, contextA, customMediaRouteButtonN1);
            this.f46819d.a(C3202b.e(contextA).b(), this.f46820e, 2);
        }
    }

    public abstract boolean x1();

    public void y1(int i10) {
        if (getParentFragment() == null || getParentFragment().hashCode() != i10) {
            return;
        }
        e1 e1Var = this.f46816a;
        Runnable runnable = e1Var.f46405Z;
        if (runnable != null) {
            runnable.run();
            e1Var.f46405Z = null;
        }
        H1();
        f1.e(getF46699k0());
    }

    public void z1(int i10) {
        if (getParentFragment() == null || getParentFragment().hashCode() != i10) {
            return;
        }
        this.f46816a.getClass();
        C1();
        if (!isResumed() || isHidden()) {
            return;
        }
        f1();
    }

    public void onBottomSheetSlide(float f10) {
    }
}
