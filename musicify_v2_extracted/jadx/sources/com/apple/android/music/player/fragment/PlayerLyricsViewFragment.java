package com.apple.android.music.player.fragment;

import C3.C0993k;
import J4.C1483x;
import Nj.InterfaceC1721r0;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.FloatEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.util.ArrayMap;
import android.util.Pair;
import android.util.Property;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.lifecycle.C2916n;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.mediaservices.javanative.common.StringVector;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.common.views.AlphaGradientFrameLayout;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.player.AudioCodec;
import com.apple.android.music.playback.player.PlaybackFormat;
import com.apple.android.music.playback.reporting.PlayActivityEventsReporter;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.V0;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;
import com.apple.android.music.player.f1;
import com.apple.android.music.player.i1;
import com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton;
import com.apple.android.music.player.viewmodel.ConsumableEventObserver;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.ttml.SongInfoTimeProcessor;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.LyricsLineVector;
import com.apple.android.music.ttml.javanative.model.LyricsWord;
import com.apple.android.music.ttml.javanative.model.LyricsWordVector;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.android.music.utils.W0;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Formatter;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.SortedSet;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import p202ja.C5120i0;
import p202ja.C5143u0;
import p242la.C5335f0;
import p338q8.AbstractC6011m9;
import p338q8.AbstractC6122t2;
import p338q8.X4;
import p338q8.Z4;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerLyricsViewFragment extends AbstractC3902e {

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static final String f46527o1 = PlayerLyricsViewFragment.class.getName().concat(".DO_HANDLE_NO_LYRICS");

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final PathInterpolator f46528p1 = new PathInterpolator(0.75f, 0.0f, 0.25f, 1.0f);

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public int[] f46529A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public float[] f46530B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public final x f46531C0;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public final x f46532D0;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public final androidx.databinding.j<x> f46533E0;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public final androidx.databinding.i f46534F0;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public int f46535G0;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public int f46536H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public Collection<Integer> f46537I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public SparseArray<SortedSet<Integer>> f46538J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public SparseArray<SortedSet<Integer>> f46539K0;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public SparseIntArray f46540L0;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public View[] f46542N0;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public boolean f46543O0;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public boolean f46544P0;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public boolean f46545Q0;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public boolean f46546R0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public RunnableC3901d0 f46547S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public boolean f46548T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public boolean f46549U0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public H f46551W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public K f46552X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public e f46553Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public com.apple.android.music.ttml.f f46554Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public f f46555a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public g f46556b1;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public n f46557c1;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public p f46558d1;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public r f46559e1;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public SongInfo.SongInfoPtr f46560f1;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public int f46561g1;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public boolean f46562h1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f46563i1;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public boolean f46564j1;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public boolean f46565k1;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public X4 f46566l0;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public PopupWindow f46567l1;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public com.apple.android.music.player.E0 f46568m0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public PlayerLyricsViewModel f46569m1;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public i1 f46570n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public W0 f46571n1;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public V0 f46572o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public com.apple.android.music.player.A f46573p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public w f46574q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public u f46575r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public v f46576s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public M f46577t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int[] f46578u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public float[] f46579v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int[] f46580w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public float[] f46581x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int[] f46582y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public float[] f46583z0;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public boolean f46541M0 = true;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public final LinkedList f46550V0 = new LinkedList();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements PlayerTransitionImageView.b {

        /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class RunnableC0551a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f46585a;

            public RunnableC0551a(int i10) {
                this.f46585a = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PlayerLyricsViewFragment.this.f46566l0.f71505e0.setCardBackgroundColor(this.f46585a);
            }
        }

        public a() {
        }

        @Override // com.apple.android.music.player.PlayerTransitionImageView.b
        public final void f(Bitmap bitmap) {
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            BaseContentItem baseContentItem = playerLyricsViewFragment.f46818c;
            if (baseContentItem != null && com.apple.android.music.utils.F.o(baseContentItem.getArtworkBGColor()) == -1) {
                playerLyricsViewFragment.f46566l0.f71505e0.post(new RunnableC0551a(bitmap.getPixel(0, 0)));
            }
            playerLyricsViewFragment.g1();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements p308oi.l<View, Unit> {
        public b() {
        }

        @Override // p308oi.l
        public final Unit invoke(View view) {
            View view2 = view;
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout = playerLyricsViewFragment.f46566l0.f71509i0.f73519h0.f73205b0;
            fullWidthAlphaGradientFlexboxLayout.v();
            fullWidthAlphaGradientFlexboxLayout.w(null, null);
            Resources resources = view2.getResources();
            ThreadLocal<TypedValue> threadLocal = p253m2.g.f65057a;
            playerLyricsViewFragment.f46566l0.f71509i0.f73519h0.f73206c0.setShadowLayer(view2.getResources().getDimension(R.dimen.lyrics_karaoke_badge_shadow_radius), 0.0f, 0.0f, Color.argb(Math.round(resources.getFloat(R.dimen.lyrics_karaoke_badge_shadow_alpha) * 255.0f), 255, 255, 255));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Resources f46588a;

        public c(Resources resources) {
            this.f46588a = resources;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            float dimension = this.f46588a.getDimension(R.dimen.corner_radius_s);
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), dimension);
            view.setTag(R.id.view_outline_radius, Float.valueOf(dimension));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = PlayerLyricsViewFragment.f46527o1;
            PlayerLyricsViewFragment.this.m2();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements Dh.e<CollectionItemView> {
        public e() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r0v16, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        @Override // Dh.e
        public final void accept(CollectionItemView collectionItemView) throws Throwable {
            PlayerLyricsViewFragment playerLyricsViewFragment;
            ?? r10;
            CollectionItemView collectionItemView2 = collectionItemView;
            if (collectionItemView2 == null || (r10 = (playerLyricsViewFragment = PlayerLyricsViewFragment.this).f46818c) == 0) {
                return;
            }
            if ((r10.getPersistentId() == 0 || playerLyricsViewFragment.f46818c.getPersistentId() != collectionItemView2.getPersistentId()) && (playerLyricsViewFragment.f46818c.getId() == null || !playerLyricsViewFragment.f46818c.getId().equals(collectionItemView2.getId()))) {
                return;
            }
            if (!playerLyricsViewFragment.f46818c.getId().equals(collectionItemView2.getId())) {
                String str = PlayerLyricsViewFragment.f46527o1;
                playerLyricsViewFragment.f46818c.getId();
                collectionItemView2.getId();
                playerLyricsViewFragment.f46571n1.invoke();
            }
            playerLyricsViewFragment.f46818c.overwriteLibraryDataFrom((BaseContentItem) collectionItemView2);
            playerLyricsViewFragment.f46818c.setProgress(-1.0f);
            playerLyricsViewFragment.f46566l0.f71502b0.setEnabled(playerLyricsViewFragment.f46818c != null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements p308oi.q<Long, LyricsLineVector, Long, Unit> {
        public f() {
        }

        @Override // p308oi.q
        public final Unit invoke(Long l, LyricsLineVector lyricsLineVector, Long l10) {
            Long l11 = l;
            LyricsLineVector lyricsLineVector2 = lyricsLineVector;
            Long l12 = l10;
            boolean z10 = !lyricsLineVector2.isEmpty();
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            playerLyricsViewFragment.f46562h1 = z10;
            ArrayList arrayList = new ArrayList((int) lyricsLineVector2.size());
            StringBuilder sb2 = new StringBuilder();
            LyricsLine.LyricsLineNative lyricsLineNative = null;
            int i10 = 0;
            while (true) {
                long j10 = i10;
                if (j10 >= lyricsLineVector2.size()) {
                    break;
                }
                lyricsLineNative = lyricsLineVector2.get(j10).get();
                int lineId = lyricsLineNative.getLineId();
                sb2.append(lineId);
                sb2.append(", ");
                arrayList.add(Integer.valueOf(lineId));
                i10++;
            }
            if (lyricsLineNative != null && playerLyricsViewFragment.f46570n0.B()) {
                LyricsLine.LyricsLinePtr lyricsLinePtrA = playerLyricsViewFragment.f46570n0.y().a(lyricsLineNative.getLineId() + 1);
                float fMin = Math.min(750, Math.max(200, lyricsLinePtrA != null ? lyricsLinePtrA.get().getBegin() - lyricsLineNative.getEnd() : -1));
                if (200.0f > fMin || fMin > 750.0f) {
                    throw new IllegalArgumentException(("number: " + fMin + " is not within range [200.0, 750.0]").toString());
                }
                int iRound = Math.round(C5335f0.D(480.0f, 750.0f, (fMin - 200.0f) / 550.0f));
                if (iRound != Math.abs(playerLyricsViewFragment.f46554Z0.a().getSuggestedLineOffset())) {
                    PlayerLyricsViewFragment.d2(playerLyricsViewFragment, -iRound);
                    playerLyricsViewFragment.f46575r0.f33244e = iRound;
                }
            }
            String str = PlayerLyricsViewFragment.f46527o1;
            sb2.length();
            if (!arrayList.isEmpty() || l12.longValue() >= 7000) {
                playerLyricsViewFragment.f46575r0.h(new I(this, arrayList, l12, l11));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g implements p308oi.q<Long, LyricsWordVector, Long, Unit> {
        public g() {
        }

        @Override // p308oi.q
        public final Unit invoke(Long l, LyricsWordVector lyricsWordVector, Long l10) {
            LyricsWordVector lyricsWordVector2 = lyricsWordVector;
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            i1 i1Var = playerLyricsViewFragment.f46570n0;
            if (i1Var != null && i1Var.C()) {
                PlayerLyricsViewFragment.f2(playerLyricsViewFragment, lyricsWordVector2, false);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            C1483x mediaBrowser = playerLyricsViewFragment.getMediaBrowser();
            if (mediaBrowser != null) {
                playerLyricsViewFragment.y2(mediaBrowser.getPlaybackState());
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerLyricsViewFragment.this.f46566l0.f71503c0.setVisibility(0);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerLyricsViewFragment.this.f46549U0 = true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class k implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArgbEvaluator f46596a = new ArgbEvaluator();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final FloatEvaluator f46597b = new FloatEvaluator();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f46598c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float[] f46599d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f46600e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float[] f46601f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ int f46602g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ float[] f46603h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ ComponentCallbacksC2867o f46604j;

        public k(int i10, float[] fArr, ComponentCallbacksC2867o componentCallbacksC2867o) {
            this.f46602g = i10;
            this.f46603h = fArr;
            this.f46604j = componentCallbacksC2867o;
            this.f46598c = PlayerLyricsViewFragment.this.f46566l0.f71510j0.getBottomFadeColors();
            this.f46599d = PlayerLyricsViewFragment.this.f46566l0.f71510j0.getBottomFadePositions();
            this.f46600e = PlayerLyricsViewFragment.this.f46566l0.f71510j0.getEndFadeColors();
            this.f46601f = PlayerLyricsViewFragment.this.f46566l0.f71510j0.getEndFadePositions();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            ArgbEvaluator argbEvaluator = this.f46596a;
            FloatEvaluator floatEvaluator = this.f46597b;
            int i10 = this.f46602g;
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            float[] fArr = this.f46599d;
            if (fArr != null) {
                int[] iArr = i10 == 0 ? playerLyricsViewFragment.f46578u0 : playerLyricsViewFragment.f46580w0;
                int[] iArr2 = new int[iArr.length];
                float[] fArr2 = i10 == 0 ? playerLyricsViewFragment.f46579v0 : playerLyricsViewFragment.f46581x0;
                float[] fArr3 = new float[fArr2.length];
                for (int i11 = 0; i11 < iArr.length; i11++) {
                    iArr2[i11] = ((Integer) argbEvaluator.evaluate(animatedFraction, Integer.valueOf(this.f46598c[i11]), Integer.valueOf(iArr[i11]))).intValue();
                    fArr3[i11] = floatEvaluator.evaluate(animatedFraction, (Number) Float.valueOf(fArr[i11]), (Number) Float.valueOf(fArr2[i11])).floatValue();
                }
                playerLyricsViewFragment.f46566l0.f71510j0.b(iArr2, fArr3);
            }
            float[] fArr4 = this.f46601f;
            if (fArr4 != null && playerLyricsViewFragment.f46566l0.f71518r0.getVisibility() != 8) {
                int[] iArr3 = i10 == 0 ? playerLyricsViewFragment.f46582y0 : playerLyricsViewFragment.f46529A0;
                int[] iArr4 = new int[iArr3.length];
                float[] fArr5 = i10 == 0 ? playerLyricsViewFragment.f46583z0 : playerLyricsViewFragment.f46530B0;
                float[] fArr6 = new float[fArr5.length];
                for (int i12 = 0; i12 < iArr3.length; i12++) {
                    iArr4[i12] = ((Integer) argbEvaluator.evaluate(animatedFraction, Integer.valueOf(this.f46600e[i12]), Integer.valueOf(iArr3[i12]))).intValue();
                    fArr6[i12] = floatEvaluator.evaluate(animatedFraction, (Number) Float.valueOf(fArr4[i12]), (Number) Float.valueOf(fArr5[i12])).floatValue();
                }
                playerLyricsViewFragment.f46566l0.f71510j0.c(iArr4, fArr6);
            }
            float[] fArr7 = this.f46603h;
            if (Float.isNaN(fArr7[0]) || playerLyricsViewFragment.isHidden()) {
                return;
            }
            ((PlayerMainFragment) this.f46604j).f46651d.f71694e0.setAlpha(floatEvaluator.evaluate(animatedFraction, (Number) Float.valueOf(fArr7[0]), (Number) Float.valueOf(i10 == 0 ? animatedFraction : 1.0f - animatedFraction)).floatValue());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class l implements RecyclerView.k.a {

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                l lVar = l.this;
                Collection<Integer> collection = PlayerLyricsViewFragment.this.f46537I0;
                if (collection == null || collection.isEmpty()) {
                    return;
                }
                PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
                SparseArray<SortedSet<Integer>> sparseArray = playerLyricsViewFragment.f46538J0;
                if (sparseArray != null && sparseArray.size() != 0) {
                    new Pair(i1.a.WORD_HIGHLIGHT_IDS, playerLyricsViewFragment.f46538J0);
                }
                SparseArray<SortedSet<Integer>> sparseArray2 = playerLyricsViewFragment.f46539K0;
                if (sparseArray2 != null && sparseArray2.size() != 0) {
                    new Pair(i1.a.BG_WORD_HIGHLIGHT_IDS, playerLyricsViewFragment.f46539K0);
                }
                playerLyricsViewFragment.f46537I0 = new LinkedList();
                playerLyricsViewFragment.f46538J0 = new SparseArray<>(0);
                playerLyricsViewFragment.f46539K0 = new SparseArray<>(0);
            }
        }

        public l() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.k.a
        public final void a() {
            PlayerLyricsViewFragment.this.f46813V.post(new a());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class m implements RecyclerView.k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f46608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f46609b;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                m mVar = m.this;
                PlayerLyricsViewFragment.this.f46570n0.P(new LinkedList(), (int) mVar.f46608a, new Pair(i1.a.PLAYBACK_POSITION, Long.valueOf(mVar.f46609b)));
            }
        }

        public m(long j10, long j11) {
            this.f46608a = j10;
            this.f46609b = j11;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.k.a
        public final void a() {
            PlayerLyricsViewFragment.this.f46813V.post(new a());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class n implements p308oi.q<Long, LyricsWordVector, Long, Unit> {
        public n() {
        }

        @Override // p308oi.q
        public final Unit invoke(Long l, LyricsWordVector lyricsWordVector, Long l10) {
            LyricsWordVector lyricsWordVector2 = lyricsWordVector;
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            i1 i1Var = playerLyricsViewFragment.f46570n0;
            if (i1Var != null && i1Var.C()) {
                PlayerLyricsViewFragment.f2(playerLyricsViewFragment, lyricsWordVector2, true);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class o implements RecyclerView.k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f46613a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f46614b;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                o oVar = o.this;
                PlayerLyricsViewFragment.this.f46570n0.P(new LinkedList(), (int) oVar.f46613a, new Pair(i1.a.PLAYBACK_POSITION, Long.valueOf(oVar.f46614b)));
            }
        }

        public o(long j10, long j11) {
            this.f46613a = j10;
            this.f46614b = j11;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.k.a
        public final void a() {
            PlayerLyricsViewFragment.this.f46813V.post(new a());
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class p implements p308oi.q<Long, LyricsWordVector, Long, Unit> {
        public p() {
        }

        @Override // p308oi.q
        public final Unit invoke(Long l, LyricsWordVector lyricsWordVector, Long l10) {
            LyricsWordVector lyricsWordVector2 = lyricsWordVector;
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            i1 i1Var = playerLyricsViewFragment.f46570n0;
            if (i1Var != null && !i1Var.C()) {
                PlayerLyricsViewFragment.f2(playerLyricsViewFragment, lyricsWordVector2, false);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f46619b;

        static {
            int[] iArr = new int[PlayerLyricsViewModel.d.values().length];
            f46619b = iArr;
            try {
                iArr[PlayerLyricsViewModel.d.LAUNCHING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46619b[PlayerLyricsViewModel.d.REQUEST_TRANSITION_PROPERTIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46619b[PlayerLyricsViewModel.d.VISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[VocalAttenuationControl.d.values().length];
            f46618a = iArr2;
            try {
                iArr2[VocalAttenuationControl.d.ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46618a[VocalAttenuationControl.d.OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class r implements p308oi.q<Long, LyricsWordVector, Long, Unit> {
        public r() {
        }

        @Override // p308oi.q
        public final Unit invoke(Long l, LyricsWordVector lyricsWordVector, Long l10) {
            LyricsWordVector lyricsWordVector2 = lyricsWordVector;
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            i1 i1Var = playerLyricsViewFragment.f46570n0;
            if (i1Var != null && !i1Var.C()) {
                PlayerLyricsViewFragment.f2(playerLyricsViewFragment, lyricsWordVector2, true);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class s implements View.OnLongClickListener {
        public s() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            PlayerLyricsViewFragment.g2(playerLyricsViewFragment, view, playerLyricsViewFragment.f46572o0);
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class t implements View.OnLongClickListener {
        public t() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            PlayerLyricsViewFragment.g2(playerLyricsViewFragment, view, playerLyricsViewFragment.f46573p0);
            return true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class u extends p263mc.y {
        public u() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.k
        public final boolean b(RecyclerView.D d10, List<Object> list) {
            return true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.k
        public final void i(RecyclerView.D d10) {
            if (d10 instanceof i1.b) {
                ((i1.b) d10).f46965y.clear();
            }
        }

        @Override // androidx.recyclerview.widget.F
        public final void p(RecyclerView.D d10) {
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            playerLyricsViewFragment.f46570n0.G(d10);
            if ((d10 instanceof com.apple.android.music.player.A.a) && (((com.apple.android.music.player.A.a) d10).f46962u instanceof AbstractC6011m9)) {
                playerLyricsViewFragment.f46541M0 = false;
            }
        }

        @Override // androidx.recyclerview.widget.F
        public final void q(RecyclerView.D d10) {
            PlayerLyricsViewFragment.this.f46570n0.I(d10);
        }

        @Override // androidx.recyclerview.widget.F
        public final void r(RecyclerView.D d10) {
            PlayerLyricsViewFragment.this.f46570n0.M(d10);
        }

        @Override // androidx.recyclerview.widget.F
        public final void s(RecyclerView.D d10) {
            PlayerLyricsViewFragment.this.f46570n0.N(d10);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class v extends RecyclerView.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public x f46624a;

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.z zVar) {
            super.f(rect, view, recyclerView, zVar);
            if (this.f46624a != null) {
                recyclerView.getClass();
                int iM = RecyclerView.M(view);
                if (iM == 0) {
                    rect.top = this.f46624a.f46626a;
                }
                int iD = recyclerView.getAdapter().d() - 1;
                x xVar = this.f46624a;
                rect.bottom = iM == iD ? xVar.f46628c : xVar.f46627b;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class w extends LinearLayoutManager {

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public boolean f46625h0;

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
        public final boolean s() {
            return this.f46625h0 && super.s();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class x {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f46626a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f46627b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f46628c = 0;
    }

    public PlayerLyricsViewFragment() {
        x xVar = new x();
        this.f46531C0 = xVar;
        this.f46532D0 = new x();
        androidx.databinding.j<x> jVar = new androidx.databinding.j<>();
        jVar.f30587a = xVar;
        this.f46533E0 = jVar;
        this.f46534F0 = new androidx.databinding.i(false);
    }

    public static void d2(PlayerLyricsViewFragment playerLyricsViewFragment, int i10) {
        com.apple.android.music.ttml.f fVar = playerLyricsViewFragment.f46554Z0;
        if (fVar != null) {
            fVar.a().suggestLineOffset(i10);
        }
        playerLyricsViewFragment.n2();
        C1483x mediaBrowser = playerLyricsViewFragment.getMediaBrowser();
        if (mediaBrowser != null) {
            playerLyricsViewFragment.y2(mediaBrowser.getPlaybackState());
        }
    }

    public static boolean e2(PlayerLyricsViewFragment playerLyricsViewFragment, int i10) {
        w wVar = playerLyricsViewFragment.f46574q0;
        return wVar != null && playerLyricsViewFragment.f46570n0 != null && i10 >= 0 && wVar.e1() <= i10 && playerLyricsViewFragment.f46574q0.f1() >= i10;
    }

    public static void f2(PlayerLyricsViewFragment playerLyricsViewFragment, LyricsWordVector lyricsWordVector, boolean z10) {
        if (lyricsWordVector.isEmpty()) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedList linkedList = new LinkedList();
        int i10 = 0;
        while (true) {
            long j10 = i10;
            if (j10 >= lyricsWordVector.size()) {
                break;
            }
            LyricsWord.LyricsWordNative lyricsWordNative = lyricsWordVector.get(j10).get();
            playerLyricsViewFragment.f46569m1.notifyWordHighlight(lyricsWordNative.getLyricsLine().get().getLineId(), lyricsWordNative.getWordId(), lyricsWordNative.getDuration(), z10);
            linkedList.add(new Pair(Integer.valueOf(lyricsWordNative.getWordId()), lyricsWordNative.getHtmlLineText()));
            linkedHashSet.add(Integer.valueOf(lyricsWordNative.getLyricsLine().get().getLineId()));
            i10++;
        }
        if (linkedHashSet.size() > 0) {
            p042bi.v.i0(linkedHashSet, ",", "", "", null);
        }
        if (linkedList.size() > 0) {
            p042bi.v.i0(linkedList, ",", "", "", null);
        }
    }

    public static void g2(PlayerLyricsViewFragment playerLyricsViewFragment, View view, i1 i1Var) {
        playerLyricsViewFragment.f46565k1 = true;
        int iF = i1Var.F(((i1.b) view.getTag(R.id.lyrics_line_view_holder)).c(), true);
        Bundle bundleF = f1.f(view);
        bundleF.putAll(playerLyricsViewFragment.p2(view));
        BaseContentItem baseContentItem = playerLyricsViewFragment.f46818c;
        if (baseContentItem != null) {
            CollectionItemView collectionItemViewM25clone = baseContentItem.mo18clone();
            if (collectionItemViewM25clone instanceof BaseContentItem) {
                ((BaseContentItem) collectionItemViewM25clone).artwork = null;
                collectionItemViewM25clone.setImageUrl(baseContentItem.getImageUrl());
                baseContentItem = collectionItemViewM25clone;
            }
        }
        playerLyricsViewFragment.f46816a.k0(view.getContext(), baseContentItem, iF, bundleF);
    }

    public static void h2(PlayerLyricsViewFragment playerLyricsViewFragment, VocalAttenuationControl.d dVar) {
        int[] iArrCopyOf;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout = playerLyricsViewFragment.f46566l0.f71509i0.f73519h0.f73205b0;
        if (fullWidthAlphaGradientFlexboxLayout.getTag(R.id.karaoke_badge_gradient_animator_tag) != null) {
            ((Animator) fullWidthAlphaGradientFlexboxLayout.getTag(R.id.karaoke_badge_gradient_animator_tag)).cancel();
        }
        FullWidthAlphaGradientFlexboxLayout.b position = FullWidthAlphaGradientFlexboxLayout.b.TOP;
        kotlin.jvm.internal.l.g(position, "position");
        FullWidthAlphaGradientFlexboxLayout.a aVar = fullWidthAlphaGradientFlexboxLayout.f42326T.get(0);
        int[] iArr = playerLyricsViewFragment.f46573p0.f45825P;
        int[] iArrCopyOf2 = Arrays.copyOf(iArr, iArr.length);
        kotlin.jvm.internal.l.f(iArrCopyOf2, "copyOf(...)");
        aVar.b(iArrCopyOf2, null, null);
        VocalAttenuationControl.d dVar2 = VocalAttenuationControl.d.ON;
        PathInterpolator pathInterpolator = f46528p1;
        if (dVar == dVar2) {
            playerLyricsViewFragment.f46566l0.f71509i0.f73519h0.f73206c0.setText(R.string.karaoke_badge_on);
            boolean zA = com.apple.android.music.utils.L0.a(fullWidthAlphaGradientFlexboxLayout.getResources().getString(R.string.karaoke_badge_on));
            if (zA) {
                int[] iArr2 = playerLyricsViewFragment.f46573p0.f45827R;
                iArrCopyOf = Arrays.copyOf(iArr2, iArr2.length);
                kotlin.jvm.internal.l.f(iArrCopyOf, "copyOf(...)");
            } else {
                int[] iArr3 = playerLyricsViewFragment.f46573p0.f45826Q;
                iArrCopyOf = Arrays.copyOf(iArr3, iArr3.length);
                kotlin.jvm.internal.l.f(iArrCopyOf, "copyOf(...)");
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 2.5f);
            valueAnimatorOfFloat.setStartDelay(1000L);
            valueAnimatorOfFloat.setDuration(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
            valueAnimatorOfFloat.setInterpolator(pathInterpolator);
            valueAnimatorOfFloat.addUpdateListener(new C3903e0(playerLyricsViewFragment, zA, fullWidthAlphaGradientFlexboxLayout, iArrCopyOf));
            valueAnimatorOfFloat.addListener(new C3905f0(fullWidthAlphaGradientFlexboxLayout));
            valueAnimatorOfFloat.start();
        } else {
            playerLyricsViewFragment.f46566l0.f71509i0.f73519h0.f73206c0.setText(R.string.karaoke_badge_off);
        }
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(fullWidthAlphaGradientFlexboxLayout, (Property<FullWidthAlphaGradientFlexboxLayout, Float>) property, 0.0f);
        objectAnimatorOfFloat.setStartDelay(1000L);
        objectAnimatorOfFloat.setDuration(850L);
        objectAnimatorOfFloat.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat.setAutoCancel(true);
        objectAnimatorOfFloat.addListener(new C3907g0(fullWidthAlphaGradientFlexboxLayout));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(fullWidthAlphaGradientFlexboxLayout, (Property<FullWidthAlphaGradientFlexboxLayout, Float>) property, 1.0f);
        objectAnimatorOfFloat2.setStartDelay(1000L);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat2.setAutoCancel(true);
        objectAnimatorOfFloat2.addListener(new C3909h0(objectAnimatorOfFloat));
        fullWidthAlphaGradientFlexboxLayout.setVisibility(0);
        objectAnimatorOfFloat2.start();
    }

    public static PlayerLyricsViewFragment newInstance(Bundle bundle) {
        PlayerLyricsViewFragment playerLyricsViewFragment = new PlayerLyricsViewFragment();
        playerLyricsViewFragment.setArguments(bundle);
        return playerLyricsViewFragment;
    }

    public static void x2(ActivityC2871t activityC2871t) {
        if (activityC2871t != null) {
            View decorView = activityC2871t.getWindow().getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            if ((systemUiVisibility & 2) == 2) {
                decorView.setSystemUiVisibility(systemUiVisibility & (-4099));
            }
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void A1(boolean z10) {
        super.A1(z10);
        boolean z11 = false;
        boolean z12 = this.f46566l0.f71508h0.getVisibility() == 0;
        BaseContentItem baseContentItem = this.f46818c;
        if (baseContentItem != null && !baseContentItem.getId().equals(this.f46569m1.getCurrentLyricsAdamId())) {
            z11 = true;
        }
        if (z10) {
            if (z12 || z11) {
                this.f46571n1.invoke();
            }
        }
    }

    public final void A2(boolean z10) {
        this.f46570n0.R(z10);
        this.f46566l0.f71500Z.setClickable(!z10);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0191  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e6  */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x01a6, please report this as an issue */
    /* JADX WARN: Type inference failed for: r12v8, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    public final void B2(SongInfo.SongInfoPtr songInfoPtr, boolean z10) {
        com.apple.android.music.player.L l10;
        boolean z11;
        long adamId;
        boolean z12;
        boolean z13;
        long adamId2;
        StringVector.StringVectorNative stringVectorNativeGenerateLegacyLyricsLines;
        int size;
        Bundle bundle;
        boolean z14 = true;
        this.f46566l0.f71504d0.getRecycledViewPool().a();
        if (songInfoPtr == null) {
            this.f46813V.sendMessageDelayed(this.f46813V.obtainMessage(R.id.message_show_lyrics_loading), AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
            this.f46562h1 = false;
        }
        if (z10) {
            RecyclerView.f adapter = this.f46566l0.f71504d0.getAdapter();
            if (adapter instanceof com.apple.android.music.player.L) {
                l10 = (com.apple.android.music.player.L) adapter;
                z11 = l10.d() > 0;
                adamId = l10.f45979g;
            } else {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                l10 = new com.apple.android.music.player.L(AppleMusicApplication.a.a());
                this.f46566l0.f71504d0.setAdapter(l10);
                z11 = this.f46570n0.z() != null;
                adamId = z11 ? this.f46570n0.z().get().getAdamId() : -1L;
                if (this.f46570n0.z() != null && this.f46570n0.z().get() != null && !f1.l(this.f46817b, this.f46570n0.z().get(), this.f46746Z)) {
                    z12 = false;
                }
                if (songInfoPtr != null) {
                    l10.f45977e = "";
                    stringVectorNativeGenerateLegacyLyricsLines = songInfoPtr.get().generateLegacyLyricsLines("");
                    size = (int) stringVectorNativeGenerateLegacyLyricsLines.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (i10 > 0) {
                            l10.f45977e = ((Object) l10.f45977e) + "\n";
                        }
                        l10.f45977e = ((Object) l10.f45977e) + stringVectorNativeGenerateLegacyLyricsLines.get(i10);
                    }
                    l10.f45978f = com.apple.android.music.player.L0.k(songInfoPtr);
                    l10.f45979g = songInfoPtr.get().getAdamId();
                } else {
                    l10.f45977e = null;
                    l10.f45978f = null;
                    l10.f45979g = -1L;
                }
                l10.g();
                z13 = z11;
                adamId2 = adamId;
                z14 = z12;
            }
            z12 = true;
            if (songInfoPtr != null) {
                l10.f45977e = "";
                stringVectorNativeGenerateLegacyLyricsLines = songInfoPtr.get().generateLegacyLyricsLines("");
                size = (int) stringVectorNativeGenerateLegacyLyricsLines.size();
                while (i10 < size) {
                    if (i10 > 0) {
                        l10.f45977e = ((Object) l10.f45977e) + "\n";
                    }
                    l10.f45977e = ((Object) l10.f45977e) + stringVectorNativeGenerateLegacyLyricsLines.get(i10);
                }
                l10.f45978f = com.apple.android.music.player.L0.k(songInfoPtr);
                l10.f45979g = songInfoPtr.get().getAdamId();
            } else {
                l10.f45977e = null;
                l10.f45978f = null;
                l10.f45979g = -1L;
            }
            l10.g();
            z13 = z11;
            adamId2 = adamId;
            z14 = z12;
        } else {
            if (songInfoPtr != null) {
                int iB = C5120i0.b();
                boolean z15 = iB == 2 || (iB == 1 && C5143u0.g());
                if (songInfoPtr.get().getAvailableTiming() == Dk.a.Word && z15) {
                    this.f46570n0 = this.f46573p0;
                    com.apple.android.music.ttml.f fVar = this.f46554Z0;
                    if (fVar != null) {
                        fVar.a().suggestWordOffset(-100);
                    }
                } else {
                    this.f46570n0 = this.f46572o0;
                    com.apple.android.music.ttml.f fVar2 = this.f46554Z0;
                    if (fVar2 != null) {
                        fVar2.a().suggestWordOffset(0);
                    }
                }
                if (getView() != null) {
                    this.f46569m1.getPronunciationAvailableLiveResult().observe(getViewLifecycleOwner(), this.f46570n0.f46961g);
                } else {
                    getViewLifecycleOwnerLiveData().observe(this, new androidx.lifecycle.K<androidx.lifecycle.C>() { // from class: com.apple.android.music.player.fragment.PlayerLyricsViewFragment.52
                        @Override // androidx.lifecycle.K
                        public void onChanged(androidx.lifecycle.C c10) {
                            PlayerLyricsViewFragment.this.f46569m1.getPronunciationAvailableLiveResult().observe(c10, PlayerLyricsViewFragment.this.f46570n0.f46961g);
                        }
                    });
                }
            }
            RecyclerView.f adapter2 = this.f46566l0.f71504d0.getAdapter();
            i1 i1Var = this.f46570n0;
            if (adapter2 != i1Var) {
                this.f46566l0.f71504d0.setAdapter(i1Var);
            }
            z13 = this.f46570n0.z() != null;
            adamId2 = z13 ? this.f46570n0.z().get().getAdamId() : -1L;
            if (this.f46570n0.z() != null && this.f46570n0.z().get() != null && !f1.l(this.f46817b, this.f46570n0.z().get(), this.f46746Z)) {
                z14 = false;
            }
            if (songInfoPtr != null) {
                com.apple.android.music.ttml.j jVar = new com.apple.android.music.ttml.j(songInfoPtr.get().getSections());
                this.f46561g1 = jVar.b() > 0 ? jVar.a(0).get().getBegin() : 0;
            }
            this.f46570n0.S(songInfoPtr);
            this.f46575r0.f65437u = -1;
            this.f46574q0.u1(0, 0);
        }
        if (songInfoPtr != null) {
            o2();
        }
        C1483x mediaBrowser = getMediaBrowser();
        if (isHidden() || !h1(3) || this.f46543O0 || mediaBrowser == null) {
            return;
        }
        if (songInfoPtr == null) {
            if (z13) {
                C7059w c7059wC = mediaBrowser.c();
                this.f46554Z0.b().a((c7059wC == null || (bundle = c7059wC.f86992d.f87167J) == null || adamId2 != bundle.getLong(MediaSessionConstants.METADATA_KEY_MEDIA_ID)) ? mediaBrowser.getCurrentPosition() : this.f46818c.getPlaybackDuration(), z14);
                return;
            }
            return;
        }
        long currentPosition = mediaBrowser.getCurrentPosition();
        com.apple.android.music.ttml.g gVarB = this.f46554Z0.b();
        boolean zT2 = t2(songInfoPtr);
        gVarB.getClass();
        PlayActivityEventsReporter.getInstance().setIsPronunciationDisplayed(zT2);
        com.apple.android.music.ttml.g gVarB2 = this.f46554Z0.b();
        boolean zU2 = u2(songInfoPtr);
        gVarB2.getClass();
        PlayActivityEventsReporter.getInstance().setIsTranslationDisplayed(zU2);
        this.f46554Z0.b().b(songInfoPtr, currentPosition);
        (songInfoPtr.get() != null ? Long.valueOf(songInfoPtr.get().getAdamId()) : "null").toString();
    }

    public final void C2(boolean z10) {
        if (!z10) {
            if (this.f46566l0.f71514n0.f30564d.getVisibility() != 8) {
                this.f46566l0.f71514n0.f30564d.setVisibility(8);
                return;
            }
            return;
        }
        int iE = C5120i0.e() + 1;
        C5120i0.f60848p = Integer.valueOf(iE);
        C5120i0 c5120i0 = C5120i0.f60834a;
        C5120i0.h().h(C5120i0.f60838e, Integer.valueOf(iE));
        if (this.f46566l0.f71514n0.f30564d.getVisibility() == 0 || C5120i0.d() || iE < 2) {
            return;
        }
        this.f46566l0.f71514n0.f30564d.setVisibility(S1().getVisibility());
    }

    @Override // p161ha.e
    public final List<View> D0() {
        ArrayList arrayList = new ArrayList();
        X4 x10 = this.f46566l0;
        if (x10 != null) {
            arrayList.add(x10.f71510j0);
            arrayList.add(this.f46566l0.f71512l0);
            arrayList.add(this.f46566l0.f71501a0);
            arrayList.add(this.f46566l0.f71502b0);
            arrayList.add(this.f46566l0.f71499Y);
            arrayList.add(this.f46566l0.f71503c0);
            arrayList.add(this.f46566l0.f71508h0);
            arrayList.add(this.f46566l0.f71515o0);
            arrayList.add(this.f46566l0.f71518r0);
            arrayList.add(this.f46566l0.f71516p0.f30564d);
            arrayList.add(this.f46566l0.f71514n0.f30564d);
        }
        return arrayList;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m
    public final void D1() {
        super.D1();
        getActivity();
        if (C5143u0.g()) {
            p468x2.N.a(this.f46566l0.f71518r0, new Aa.a(this, 9));
        }
    }

    public final void D2(boolean z10) {
        if (z10) {
            if (this.f46566l0.f71518r0.getVisibility() == 8) {
                int visibility = S1().getVisibility();
                this.f46566l0.f71518r0.setVisibility(visibility);
                this.f46566l0.f71519s0.setVisibility(visibility);
                if (visibility == 0) {
                    this.f46566l0.f71510j0.c(this.f46582y0, this.f46583z0);
                } else {
                    this.f46566l0.f71510j0.c(this.f46529A0, this.f46530B0);
                }
            }
        } else if (this.f46566l0.f71518r0.getVisibility() != 8) {
            this.f46566l0.f71518r0.setVisibility(8);
            this.f46566l0.f71519s0.setVisibility(8);
            this.f46566l0.f71510j0.c(this.f46529A0, this.f46530B0);
        }
        E2(z10);
    }

    public final void E2(boolean z10) {
        if (!z10) {
            if (this.f46566l0.f71516p0.f30564d.getVisibility() != 8) {
                this.f46566l0.f71516p0.f30564d.setVisibility(8);
            }
        } else {
            if (this.f46566l0.f71516p0.f30564d.getVisibility() != 8 || C5143u0.f()) {
                return;
            }
            this.f46566l0.f71516p0.f30564d.setVisibility(S1().getVisibility());
        }
    }

    public final void F2(SongInfo.SongInfoPtr songInfoPtr) {
        boolean translation;
        boolean pronunciation;
        boolean z10;
        i1 i1Var;
        PopupWindow popupWindow = this.f46567l1;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        if (songInfoPtr == null || songInfoPtr.get() == null || Locale.getDefault().getLanguage().equalsIgnoreCase(songInfoPtr.get().getLanguage())) {
            translation = false;
            pronunciation = false;
            z10 = false;
        } else {
            translation = songInfoPtr.get().setTranslation(this.f46569m1.getCurrentSystemLyricsLanguage());
            String strMatchToSystemLyricsScript = LocaleUtil.matchToSystemLyricsScript(songInfoPtr.get().getPronunciationLanguages());
            pronunciation = strMatchToSystemLyricsScript != null ? songInfoPtr.get().setPronunciation(strMatchToSystemLyricsScript) : false;
            z10 = translation || pronunciation;
        }
        ExtensionsKt.x(this.f46569m1.getPronunciationAvailableLiveResult(), Boolean.valueOf(pronunciation));
        ExtensionsKt.x(this.f46569m1.getTranslationAvailableLiveResult(), Boolean.valueOf(translation));
        e1 e1Var = this.f46816a;
        e1Var.f46411f0 = pronunciation;
        e1Var.f46410e0 = translation;
        this.f46566l0.f71515o0.setVisibility(z10 ? 0 : 8);
        if (translation && pronunciation) {
            this.f46566l0.f71514n0.y0(R.string.bubble_tip_lyrics_translation_pronunciation_title);
            this.f46566l0.f71514n0.x0(R.string.bubble_tip_lyrics_translation_pronunciation_subtitle);
        } else if (translation) {
            this.f46566l0.f71514n0.y0(R.string.bubble_tip_lyrics_translation_title);
            this.f46566l0.f71514n0.x0(R.string.bubble_tip_lyrics_translation_subtitle);
        } else if (pronunciation) {
            this.f46566l0.f71514n0.y0(R.string.bubble_tip_lyrics_pronunciation_title);
            this.f46566l0.f71514n0.x0(R.string.bubble_tip_lyrics_pronunciation_subtitle);
        }
        C2(z10);
        if (songInfoPtr == null || (i1Var = this.f46570n0) == null) {
            return;
        }
        boolean z11 = z10 && u2(songInfoPtr);
        if (i1Var.f46958d != z11) {
            i1Var.f46958d = z11;
            i1Var.f33237a.d(0, i1Var.d(), i1.f46956h);
        }
        i1 i1Var2 = this.f46570n0;
        boolean z12 = z10 && t2(songInfoPtr);
        if (i1Var2.f46959e != z12) {
            i1Var2.f46959e = z12;
            i1Var2.f33237a.d(0, i1Var2.d(), i1.f46957i);
        }
        com.apple.android.music.ttml.f fVar = this.f46554Z0;
        if (fVar == null || fVar.b() == null) {
            return;
        }
        com.apple.android.music.ttml.g gVarB = this.f46554Z0.b();
        boolean z13 = this.f46570n0.f46959e;
        gVarB.getClass();
        PlayActivityEventsReporter.getInstance().setIsPronunciationDisplayed(z13);
        com.apple.android.music.ttml.g gVarB2 = this.f46554Z0.b();
        boolean z14 = this.f46570n0.f46958d;
        gVarB2.getClass();
        PlayActivityEventsReporter.getInstance().setIsTranslationDisplayed(z14);
    }

    public final void G2(boolean z10) {
        ViewGroup.LayoutParams layoutParams = this.f46566l0.f71500Z.getLayoutParams();
        if (!(layoutParams instanceof ConstraintLayout.b)) {
            Objects.toString(layoutParams);
            new Throwable().fillInStackTrace();
        } else {
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            bVar.f30238i = z10 ? this.f46566l0.f71499Y.getId() : this.f46566l0.f71511k0.getId();
            this.f46566l0.f71500Z.setLayoutParams(bVar);
        }
    }

    @Override // p161ha.e
    public final Map<View, String> O(PlayerMainFragment.l lVar) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(this.f46566l0.f71505e0, lVar.g(PlayerMainFragment.m.COVER_ART_CONTAINER));
        arrayMap.put(this.f46566l0.f71513m0, lVar.g(PlayerMainFragment.m.COVER_ART_IMAGE));
        arrayMap.put(this.f46566l0.f71517q0, lVar.g(PlayerMainFragment.m.VIDEO_SURFACE));
        return arrayMap;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    /* JADX INFO: renamed from: P1 */
    public final com.apple.android.music.player.E0 getF46500s0() {
        return this.f46568m0;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final Animator Q1(int i10) {
        ValueAnimator valueAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat;
        float[] fArr = {Float.NaN};
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        if ((parentFragment instanceof PlayerMainFragment) && !isHidden()) {
            View view = ((PlayerMainFragment) parentFragment).f46651d.f71694e0;
            if (view.getContext().getResources().getBoolean(R.bool.draws_under_system_bars)) {
                fArr[0] = view.getAlpha();
            }
        }
        ObjectAnimator objectAnimatorOfFloat2 = null;
        if (this.f46566l0.f71510j0.getBottomFadePositions() == null && Float.isNaN(fArr[0])) {
            valueAnimatorOfFloat = null;
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new k(i10, fArr, parentFragment));
        }
        if (C5143u0.f()) {
            objectAnimatorOfFloat = null;
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f46566l0.f71516p0.f30564d, (Property<View, Float>) View.ALPHA, i10 == 0 ? 1.0f : 0.0f);
        }
        if (!C5120i0.d()) {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f46566l0.f71514n0.f30564d, (Property<View, Float>) View.ALPHA, i10 == 0 ? 1.0f : 0.0f);
        }
        VocalAttenuationControl vocalAttenuationControl = this.f46566l0.f71518r0;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(vocalAttenuationControl, (Property<VocalAttenuationControl, Float>) property, i10 == 0 ? 1.0f : 0.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f46566l0.f71515o0, (Property<ImageView, Float>) property, i10 != 0 ? 0.0f : 1.0f);
        ArrayList arrayList = new ArrayList();
        arrayList.add(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat4);
        if (valueAnimatorOfFloat != null) {
            arrayList.add(valueAnimatorOfFloat);
        }
        if (objectAnimatorOfFloat != null) {
            arrayList.add(objectAnimatorOfFloat);
        }
        if (objectAnimatorOfFloat2 != null) {
            arrayList.add(objectAnimatorOfFloat2);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        return animatorSet;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final View R1() {
        X4 x10 = this.f46566l0;
        if (x10 != null) {
            return this.f46817b.f46304a ? x10.f71509i0.f73510Y.f30564d : x10.f71509i0.f73519h0.f30564d;
        }
        return null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final View S1() {
        return this.f46566l0.f71509i0.f30564d;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final View T1() {
        return this.f46566l0.f71500Z;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final Dh.e<CollectionItemView> U1() {
        return this.f46553Y0;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void V1(PlaybackFormat playbackFormat) {
        if (this.f46554Z0 == null || playbackFormat == null) {
            return;
        }
        playbackFormat.getCodecs();
        com.apple.android.music.ttml.f fVar = this.f46554Z0;
        fVar.getClass();
        String codecs = playbackFormat.getCodecs();
        if (codecs != null) {
            fVar.a().applyLyricsOffset(codecs.equalsIgnoreCase(AudioCodec.AUDIO_CODEC_EAC3_JOC));
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final boolean W1() {
        int height = this.f46566l0.f71498X.getHeight();
        if (height > 0) {
            float f10 = height;
            int iRound = Math.round(0.07f * f10);
            int top = height - this.f46566l0.f71499Y.getTop();
            float f11 = f10 * 0.2775f;
            int iRound2 = Math.round(f11) + top;
            float f12 = top / f10;
            this.f46566l0.f71510j0.d(iRound, iRound2);
            AlphaGradientFrameLayout alphaGradientFrameLayout = this.f46566l0.f71510j0;
            alphaGradientFrameLayout.getClass();
            alphaGradientFrameLayout.f42169a = new int[]{0, -16777216};
            alphaGradientFrameLayout.f42177e = new float[]{0.0f, 1.0f};
            int i10 = alphaGradientFrameLayout.f42192n0 | 1;
            alphaGradientFrameLayout.f42192n0 = i10;
            if (i10 != 0) {
                alphaGradientFrameLayout.invalidate();
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            int[] iArr = {-16777216, AppleMusicApplication.a.a().getColor(R.color.black_alpha_5), 0, 0};
            this.f46578u0 = iArr;
            float f13 = f12 + 0.2775f;
            float[] fArr = {0.0f, 0.24f / f13, 0.2775f / f13, 1.0f};
            this.f46579v0 = fArr;
            this.f46566l0.f71510j0.b(iArr, fArr);
            this.f46580w0 = new int[]{-16777216, AppleMusicApplication.a.a().getColor(R.color.black_alpha_60), AppleMusicApplication.a.a().getColor(R.color.black_alpha_30), 0};
            this.f46581x0 = new float[]{0.0f, 0.3f, 0.6f, 1.0f};
            this.f46566l0.f71510j0.c(this.f46582y0, this.f46583z0);
            Resources resources = AppleMusicApplication.a.a().getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.lyrics_text_padding_top);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.lyrics_text_padding_bottom);
            int iRound3 = Math.round(f10 * 0.08f) - dimensionPixelSize;
            int dimensionPixelSize3 = (resources.getDimensionPixelSize(R.dimen.lyrics_line_between_line_spacing) - dimensionPixelSize) - dimensionPixelSize2;
            int height2 = S1().getHeight() + Math.round(f11);
            x xVar = this.f46531C0;
            xVar.f46626a = iRound3;
            xVar.f46627b = dimensionPixelSize3;
            xVar.f46628c = height2;
            int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.lyrics_static_top_margin);
            int dimensionPixelSize5 = resources.getDimensionPixelSize(R.dimen.lyrics_static_between_line_spacing);
            x xVar2 = this.f46532D0;
            xVar2.f46626a = dimensionPixelSize4;
            xVar2.f46627b = dimensionPixelSize5;
            xVar2.f46628c = height2;
            this.f46566l0.f71504d0.S();
        }
        return height > 0;
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void X1(int i10) {
        SongInfo.SongInfoPtr songInfoPtr;
        C1483x mediaBrowser = getMediaBrowser();
        long currentPosition = mediaBrowser != null ? mediaBrowser.getCurrentPosition() : 0L;
        if (mediaBrowser != null) {
            Bundle bundleG = mediaBrowser.g();
            int i11 = bundleG.getInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE, 3);
            boolean z10 = i11 == 0 || i11 == 1;
            SongInfo.SongInfoPtr songInfoPtr2 = this.f46560f1;
            boolean zL = songInfoPtr2 != null ? f1.l(this.f46817b, songInfoPtr2.get(), this.f46746Z) : true;
            bundleG.containsKey(MediaSessionConstants.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE);
            D2(!zL && z10);
            this.f46817b.f46303Z = z10;
        } else {
            this.f46817b.f46303Z = false;
        }
        this.f46566l0.r0(this.f46817b);
        boolean z11 = mediaBrowser != null && mediaBrowser.isPlaying();
        v2(z11);
        if (i10 == 2) {
            this.f46570n0.J();
            return;
        }
        if (i10 != 3) {
            return;
        }
        if (z11) {
            this.f46570n0.L();
            if (this.f46566l0.f71518r0.getVisibility() != 8) {
                VocalAttenuationControl vocalAttenuationControl = this.f46566l0.f71518r0;
                vocalAttenuationControl.f42500M = false;
                InterfaceC1721r0 interfaceC1721r0 = vocalAttenuationControl.f42501Q;
                if (interfaceC1721r0 != null) {
                    J3.I.a(interfaceC1721r0, "Audio playback resumed");
                }
                vocalAttenuationControl.f42501Q = null;
            }
            n2();
            Collection<Integer> collection = this.f46537I0;
            if (collection != null && !collection.isEmpty()) {
                this.f46575r0.h(new l());
            }
            long jY2 = y2(i10);
            if (jY2 >= 7000 && (this.f46816a.f46408c0 || (!this.f46562h1 && !i2()))) {
                boolean z12 = this.f46816a.f46408c0;
                this.f46575r0.h(new m(jY2, currentPosition));
            }
        } else {
            long j10 = currentPosition;
            this.f46570n0.K();
            if (this.f46566l0.f71518r0.getVisibility() != 8) {
                VocalAttenuationControl vocalAttenuationControl2 = this.f46566l0.f71518r0;
                vocalAttenuationControl2.f42500M = true;
                if (vocalAttenuationControl2.f42506e.f72273a0.getVisibility() == 0 && vocalAttenuationControl2.f42501Q == null) {
                    vocalAttenuationControl2.f42501Q = vocalAttenuationControl2.p();
                }
            }
            this.f46537I0 = this.f46570n0.x();
            com.apple.android.music.player.A a10 = this.f46573p0;
            a10.getClass();
            SparseArray<SortedSet<Integer>> sparseArray = new SparseArray<>();
            E1.M.r(sparseArray, a10.w);
            this.f46538J0 = sparseArray;
            com.apple.android.music.player.A a11 = this.f46573p0;
            a11.getClass();
            SparseArray<SortedSet<Integer>> sparseArray2 = new SparseArray<>();
            E1.M.r(sparseArray2, a11.f45856x);
            this.f46539K0 = sparseArray2;
            if (j10 == 0 && this.f46816a.f46408c0 && this.f46570n0.f(0) == 2 && (songInfoPtr = this.f46560f1) != null) {
                this.f46575r0.h(new o(this.f46554Z0.d(songInfoPtr, this.f46555a1, this.f46556b1, this.f46557c1, this.f46558d1, this.f46559e1), j10));
            }
        }
        if (this.f46816a.f46408c0 && f1.i(this.f46818c)) {
            this.f46816a.f46408c0 = false;
            if (i2()) {
                this.f46570n0.w();
            }
            this.f46575r0.h(new C3899c0(this));
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void Y1(int i10, boolean z10) {
        super.Y1(i10, z10);
        if (i10 == 0 || z10 || isHidden() || !isResumed() || !h1(3)) {
            return;
        }
        f1.g(getActivity(), PlayerMainFragment.l.LYRICS);
        if (this.f46566l0.f71515o0.getVisibility() != 8) {
            this.f46566l0.f71515o0.setVisibility(i10);
            if (!C5120i0.d()) {
                this.f46566l0.f71514n0.f30564d.setVisibility(i10);
            }
        }
        if (this.f46566l0.f71518r0.getVisibility() != 8) {
            this.f46566l0.f71518r0.setVisibility(i10);
            this.f46566l0.f71519s0.setVisibility(i10);
            if (C5143u0.f()) {
                return;
            }
            this.f46566l0.f71516p0.f30564d.setVisibility(i10);
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void Z1(int i10) {
        super.Z1(i10);
        if (!isHidden() && isResumed() && h1(3)) {
            if (i10 != 0) {
                G2(false);
                return;
            }
            x2(getActivity());
            if (this.f46566l0.f71515o0.getVisibility() != 8) {
                this.f46566l0.f71515o0.setVisibility(i10);
                if (!C5120i0.d() && C5120i0.e() >= 2) {
                    this.f46566l0.f71514n0.f30564d.setVisibility(i10);
                }
            }
            if (this.f46566l0.f71518r0.getVisibility() != 8) {
                this.f46566l0.f71518r0.setVisibility(i10);
                this.f46566l0.f71519s0.setVisibility(i10);
                if (!C5143u0.f()) {
                    this.f46566l0.f71516p0.f30564d.setVisibility(i10);
                }
            }
            G2(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r6v27, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r6v30, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r7v14, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void b2(p509z3.y yVar, BaseContentItem baseContentItem, AbstractC3902e.c cVar) {
        BaseContentItem baseContentItem2;
        kotlin.Pair<SongInfo.SongInfoPtr, Exception> value;
        BaseContentItem baseContentItem3;
        super.b2(yVar, baseContentItem, cVar);
        if (this.f46566l0 != null) {
            if (cVar.f46761a) {
                if (getActivity() != null) {
                    if (!q2()) {
                        if (this.f46547S0 == null) {
                            RunnableC3901d0 runnableC3901d0 = new RunnableC3901d0(this);
                            this.f46547S0 = runnableC3901d0;
                            this.f46813V.postDelayed(runnableC3901d0, 500L);
                            return;
                        }
                        return;
                    }
                    RunnableC3901d0 runnableC3901d1 = this.f46547S0;
                    if (runnableC3901d1 != null) {
                        this.f46813V.removeCallbacks(runnableC3901d1);
                        this.f46547S0 = null;
                    }
                }
                this.f46566l0.p0(this.f46818c);
                this.f46566l0.f71502b0.setEnabled(this.f46818c != null);
                this.f46566l0.o0(baseContentItem);
                Bundle bundle = yVar.f87167J;
                if (bundle != null) {
                    this.f46566l0.setArtistId(bundle.getString(MediaSessionConstants.METADATA_KEY_ARTIST_ID));
                }
            }
            boolean zEquals = LocaleUtil.getSystemLyricsLanguage().equals(this.f46569m1.getCurrentSystemLyricsLanguage());
            if (!zEquals) {
                this.f46569m1.setCurrentSystemLyricsLanguage(LocaleUtil.getSystemLyricsLanguage());
            }
            if ((!cVar.f46761a && !cVar.f46763c) || (baseContentItem2 = this.f46818c) == null || (zEquals && baseContentItem2.getId() != null && this.f46818c.getId().equals(this.f46569m1.getCurrentLyricsAdamId()))) {
                SongInfo.SongInfoPtr songInfoPtr = this.f46560f1;
                if (songInfoPtr != null && songInfoPtr.get() != null && (baseContentItem3 = this.f46818c) != null && baseContentItem3.getId() != null && this.f46818c.getId().equals(Long.toString(this.f46560f1.get().getAdamId())) && this.f46818c.getQueueId() != 0 && this.f46818c.getQueueId() != this.f46560f1.get().getQueueId()) {
                    this.f46560f1.get().setQueueId(this.f46818c.getQueueId());
                }
                if (this.f46566l0.f71504d0.getAdapter().d() == 0 && (value = this.f46569m1.getLyricsResult().getValue()) != null) {
                    SongInfo.SongInfoPtr first = value.getFirst();
                    value.getSecond();
                    w2(first);
                }
            } else {
                B2(null, this.f46533E0.f30587a == this.f46532D0);
                this.f46571n1.invoke();
            }
            this.f46566l0.n();
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void f1() {
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        f1.k(this.f46542N0);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final RecyclerView getRecyclerView() {
        return this.f46566l0.f71504d0;
    }

    public final boolean i2() {
        int iF1 = this.f46574q0.f1();
        for (int iE1 = this.f46574q0.e1(); iE1 <= iF1; iE1++) {
            if (this.f46570n0.f(iE1) == 2) {
                return true;
            }
        }
        return false;
    }

    public final boolean j2() {
        if (!this.f46563i1) {
            return false;
        }
        this.f46563i1 = false;
        this.f46813V.sendMessageDelayed(this.f46813V.obtainMessage(R.id.message_show_lyrics_loading), AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        this.f46571n1.invoke();
        return true;
    }

    public final void k2(boolean z10) {
        if (z10 || this.f46560f1 == null) {
            this.f46564j1 = true;
            return;
        }
        N8.e eVarQ1 = q1();
        boolean z11 = this.f46817b.f46303Z;
        com.apple.android.music.metrics.c.i(eVarQ1, N8.e.a("NowPlaying", eVarQ1.f13258d));
    }

    public final void l2(SongInfo.SongInfoNative songInfoNative) {
        String str;
        Bundle arguments = getArguments();
        String str2 = com.apple.android.music.utils.G.f51117o;
        boolean z10 = arguments.getBoolean(str2, false);
        arguments.remove(str2);
        String string = arguments.getString("ARGS_METRICS_METRICS_PAGE_ID");
        arguments.remove("ARGS_METRICS_METRICS_PAGE_ID");
        if (getActivity() instanceof MainActivity) {
            if (z10) {
                N8.e eVarR2 = r2(songInfoNative);
                HashMap map = new HashMap();
                String str3 = eVarR2.f13258d;
                str3.getClass();
                if (str3.equals("LyricsStatic")) {
                    str = "static";
                } else {
                    str = !str3.equals("LyricsSyllable") ? "timeSync" : "syllable";
                }
                map.put("lyricsType", str);
                map.put("kind", Relationship.SONG_RELATIONSHIP_KEY);
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.NAVIGATE;
                boolean z11 = this.f46817b.f46303Z;
                com.apple.android.music.metrics.c.g(eVarR2, clickTargetType, clickActionType, "showLyrics", null, null, map, null, com.apple.android.music.metrics.b.ACTION_CONTEXT_BUTTON, N8.e.a("NowPlaying", string));
            }
            if (this.f46564j1) {
                this.f46564j1 = false;
                N8.e eVarR3 = r2(songInfoNative);
                boolean z12 = this.f46817b.f46303Z;
                com.apple.android.music.metrics.c.i(eVarR3, N8.e.a("NowPlaying", eVarR3.f13258d));
            }
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final PlayerTransitionImageView m1() {
        X4 x10 = this.f46566l0;
        if (x10 != null) {
            return x10.f71513m0;
        }
        return null;
    }

    public final void m2() {
        if (q2()) {
            this.f46546R0 = false;
            return;
        }
        if (this.f46545Q0 || this.f46544P0 || isStateSaved()) {
            isStateSaved();
            this.f46546R0 = true;
            return;
        }
        if (isHidden()) {
            return;
        }
        this.f46546R0 = false;
        Bundle bundle = new Bundle();
        bundle.putInt(com.apple.android.music.utils.G.f51114k, R.string.no_lyrics_message);
        bundle.putInt(com.apple.android.music.utils.G.l, R.string.no_lyrics_sub_message);
        e1 e1Var = this.f46816a;
        ActivityC2871t activity = getActivity();
        e1Var.getClass();
        e1.K0(activity, bundle);
        C5120i0.o(true);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final CustomMediaRouteButton n1() {
        X4 x10 = this.f46566l0;
        if (x10 != null) {
            return x10.f71509i0.f73511Z;
        }
        return null;
    }

    public final void n2() {
        this.f46813V.removeMessages(R.id.message_lyrics_process_events);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    /* JADX INFO: renamed from: o1 */
    public final View[] getF46699k0() {
        return this.f46542N0;
    }

    public final void o2() {
        this.f46813V.removeMessages(R.id.message_show_lyrics_loading);
        this.f46566l0.f71503c0.setVisibility(8);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final void onBottomSheetSlide(float f10) {
        if (f10 <= 0.3f) {
            x2(getActivity());
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f46816a.f46409d0 = PlayerMainFragment.l.LYRICS;
        ActivityC2871t owner = getActivity();
        kotlin.jvm.internal.l.g(owner, "owner");
        androidx.lifecycle.f0 viewModelStore = owner.getViewModelStore();
        androidx.lifecycle.e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        p413u3.d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(PlayerLyricsViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f46569m1 = (PlayerLyricsViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        if (bundle != null) {
            this.f46546R0 = bundle.getBoolean(f46527o1, false);
        }
        com.apple.android.music.ttml.f fVar = new com.apple.android.music.ttml.f();
        this.f46554Z0 = fVar;
        fVar.a().suggestLineOffset(-500);
        this.f46553Y0 = new e();
        this.f46555a1 = new f();
        this.f46556b1 = new g();
        this.f46557c1 = new n();
        this.f46558d1 = new p();
        this.f46559e1 = new r();
        if (getResources().getBoolean(R.bool.isrtl)) {
            this.f46582y0 = new int[]{0, 0, -16777216};
            this.f46583z0 = new float[]{0.0f, 0.99f, 1.0f};
        } else {
            this.f46582y0 = new int[]{-16777216, 0, 0};
            this.f46583z0 = new float[]{0.0f, 0.01f, 1.0f};
        }
        this.f46529A0 = new int[]{-16777216, -16777216, -16777216};
        this.f46530B0 = new float[]{0.0f, 0.5f, 1.0f};
        this.f46540L0 = new SparseIntArray();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 7;
        int i11 = 1;
        postponeEnterTransition(1L, TimeUnit.SECONDS);
        androidx.lifecycle.C owner = getViewLifecycleOwner();
        int i12 = 4;
        O4.A a10 = new O4.A(this, i12);
        kotlin.jvm.internal.l.g(owner, "owner");
        this.f46571n1 = new W0(new kotlin.jvm.internal.F(), owner, 300L, a10);
        this.f46548T0 = true;
        this.f46535G0 = -1;
        this.f46536H0 = -1;
        androidx.databinding.i iVar = this.f46534F0;
        iVar.k(true);
        V0 v9 = new V0(getContext(), this.f46816a, new s());
        this.f46572o0 = v9;
        this.f46570n0 = v9;
        this.f46573p0 = new com.apple.android.music.player.A(getContext(), this.f46569m1.getLiveWordHighlightProperties(), getViewLifecycleOwner(), this.f46816a, new t());
        getContext();
        w wVar = new w(1);
        wVar.f46625h0 = true;
        this.f46574q0 = wVar;
        v vVar = new v();
        this.f46576s0 = vVar;
        androidx.databinding.j<x> jVar = this.f46533E0;
        vVar.f46624a = jVar.f30587a;
        u uVar = new u();
        this.f46575r0 = uVar;
        PathInterpolator pathInterpolator = com.apple.android.music.utils.G.f51112i;
        p263mc.y.w = pathInterpolator;
        p263mc.y.f65423x = pathInterpolator;
        p263mc.y.f65424y = 25;
        uVar.f33244e = 750L;
        uVar.f65435s.put(R.id.lyrics_instrumental_root, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        this.f46575r0.f65436t.put(R.id.lyrics_instrumental_root, Float.valueOf(1.0f));
        com.apple.android.music.player.E0 e10 = new com.apple.android.music.player.E0(null, this.f46816a);
        this.f46568m0 = e10;
        X4 x10 = (X4) androidx.databinding.g.d(layoutInflater, R.layout.fragment_player_lyrics_sheet, viewGroup, false, e10);
        this.f46566l0 = x10;
        x10.f71513m0.setOnResourceAction(new a());
        this.f46566l0.f71513m0.setOnLoadFailedAction(new I3.J(this, i12));
        this.f46566l0.r0(this.f46817b);
        this.f46566l0.q0(this.f46816a);
        this.f46566l0.f71504d0.setAdapter(this.f46570n0);
        this.f46566l0.f71504d0.setLayoutManager(this.f46574q0);
        this.f46566l0.f71504d0.setItemAnimator(this.f46575r0);
        this.f46566l0.f71504d0.g(this.f46576s0);
        this.f46566l0.f71504d0.setHasFixedSize(true);
        this.f46566l0.f71502b0.setEnabled(this.f46818c != null);
        this.f46566l0.f71509i0.r0(Boolean.TRUE);
        this.f46566l0.f71518r0.setLifecycleOwner(getViewLifecycleOwner());
        p468x2.N.a(this.f46566l0.f71509i0.f73519h0.f73205b0, new b());
        if (!C5143u0.f()) {
            p468x2.N.a(this.f46566l0.f71518r0, new Vi.G(this, i11));
        }
        if (!C5120i0.d()) {
            p468x2.N.a(this.f46566l0.f71515o0, new Vi.H(this, i11));
        }
        Paint paint = new Paint(7);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        this.f46566l0.f71510j0.setCanvasLayerPaint(paint);
        X4 x11 = this.f46566l0;
        this.f46542N0 = new View[]{x11.f71512l0, x11.f71501a0, x11.f71502b0, x11.f71509i0.f30564d, x11.f71508h0, x11.f71515o0, x11.f71518r0};
        Resources resources = getResources();
        this.f46566l0.f71509i0.f73515d0.setSelected(true);
        X4 x12 = this.f46566l0;
        View[] viewArr = {x12.f71513m0, x12.f71517q0};
        for (int i13 = 0; i13 < 2; i13++) {
            View view = viewArr[i13];
            view.setClipToOutline(true);
            view.setOutlineProvider(new c(resources));
        }
        getResources().getColor(R.color.player_vibrant_secondary);
        w1();
        this.f46569m1.getLyricsResult().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<kotlin.Pair<SongInfo.SongInfoPtr, Exception>>() { // from class: com.apple.android.music.player.fragment.PlayerLyricsViewFragment.14
            @Override // androidx.lifecycle.K
            public void onChanged(kotlin.Pair<SongInfo.SongInfoPtr, Exception> pair) {
                String str = PlayerLyricsViewFragment.f46527o1;
                Objects.toString(pair);
                PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
                SongInfo.SongInfoPtr first = pair.getFirst();
                pair.getSecond();
                playerLyricsViewFragment.w2(first);
            }
        });
        this.f46569m1.getLiveShareLyricsLifetime().observe(getViewLifecycleOwner(), new ConsumableEventObserver(new S.M0(this, 11)));
        AbstractC6122t2 abstractC6122t2 = this.f46566l0.f71509i0;
        this.f46817b.addOnPropertyChangedCallback(new C3914k(this, abstractC6122t2.f73516e0, abstractC6122t2.f73521j0, abstractC6122t2.f73509X));
        jVar.addOnPropertyChangedCallback(new F(this));
        iVar.addOnPropertyChangedCallback(new G(this));
        this.f46551W0 = new H(this);
        this.f46566l0.f30564d.getViewTreeObserver().addOnWindowFocusChangeListener(this.f46551W0);
        this.f46566l0.f30564d.addOnAttachStateChangeListener(new J(this));
        K k10 = new K(this);
        this.f46552X0 = k10;
        this.f46572o0.f46255p = k10;
        com.apple.android.music.player.A a11 = this.f46573p0;
        a11.getClass();
        a11.f45857y = k10;
        this.f46566l0.f71504d0.j(new L(this));
        M m10 = new M(this);
        this.f46577t0 = m10;
        this.f46566l0.f71504d0.i(m10);
        p433v5.p pVar = (p433v5.p) getEnterTransition();
        if (pVar != null) {
            pVar.a(new N(this));
        }
        p433v5.p pVar2 = (p433v5.p) getSharedElementEnterTransition();
        if (pVar2 != null) {
            pVar2.a(new O(this));
        }
        this.f46566l0.f71505e0.setOnClickListener(new P(this));
        this.f46816a.f46404Y = new Q(this);
        this.f46569m1.getLiveLyricsDeeplink().observe(getViewLifecycleOwner(), new ConsumableEventObserver(new O4.D(this, i10)));
        this.f46566l0.f71518r0.addOnLayoutChangeListener(new T(this));
        this.f46566l0.f71518r0.setOnTouchStateListener(new U(this));
        this.f46566l0.f71518r0.setOnStateTransitionListener(new V(this));
        this.f46566l0.f71518r0.setOnSliderChangedListener(new W());
        this.f46566l0.f71519s0.setOnTouchListener(new X(this));
        this.f46566l0.f71516p0.f71145Y.setOnClickListener(new Y(this));
        this.f46569m1.getTranslationOrPronunciationSelectedLiveResult().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.player.fragment.PlayerLyricsViewFragment.35
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                PlayerLyricsViewFragment.this.f46566l0.f71515o0.setSelected(bool.booleanValue());
            }
        });
        this.f46569m1.getTranslationSelectedLiveResult().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.player.fragment.PlayerLyricsViewFragment.36
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                boolean zBooleanValue;
                i1 i1Var = PlayerLyricsViewFragment.this.f46570n0;
                if (i1Var != null && i1Var.f46958d != (zBooleanValue = bool.booleanValue())) {
                    i1Var.f46958d = zBooleanValue;
                    i1Var.f33237a.d(0, i1Var.d(), i1.f46956h);
                }
                PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
                if (playerLyricsViewFragment.f46560f1 != null) {
                    com.apple.android.music.ttml.g gVarB = playerLyricsViewFragment.f46554Z0.b();
                    boolean zBooleanValue2 = bool.booleanValue();
                    gVarB.getClass();
                    PlayActivityEventsReporter.getInstance().setIsTranslationDisplayed(zBooleanValue2);
                    String str = PlayerLyricsViewFragment.f46527o1;
                    PlayerLyricsViewFragment playerLyricsViewFragment2 = PlayerLyricsViewFragment.this;
                    com.apple.android.music.metrics.c.g(playerLyricsViewFragment2.r2(playerLyricsViewFragment2.f46560f1.get()), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.TOGGLE, bool.booleanValue() ? "ShowTranslation" : "HideTranslation", null, null, null, null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null);
                }
            }
        });
        this.f46569m1.getPronunciationSelectedLiveResult().observe(getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.player.fragment.PlayerLyricsViewFragment.37
            @Override // androidx.lifecycle.K
            public void onChanged(Boolean bool) {
                boolean zBooleanValue;
                i1 i1Var = PlayerLyricsViewFragment.this.f46570n0;
                if (i1Var != null && i1Var.f46959e != (zBooleanValue = bool.booleanValue())) {
                    i1Var.f46959e = zBooleanValue;
                    i1Var.f33237a.d(0, i1Var.d(), i1.f46957i);
                }
                PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
                if (playerLyricsViewFragment.f46560f1 != null) {
                    com.apple.android.music.ttml.g gVarB = playerLyricsViewFragment.f46554Z0.b();
                    boolean zBooleanValue2 = bool.booleanValue();
                    gVarB.getClass();
                    PlayActivityEventsReporter.getInstance().setIsPronunciationDisplayed(zBooleanValue2);
                    String str = PlayerLyricsViewFragment.f46527o1;
                    PlayerLyricsViewFragment playerLyricsViewFragment2 = PlayerLyricsViewFragment.this;
                    com.apple.android.music.metrics.c.g(playerLyricsViewFragment2.r2(playerLyricsViewFragment2.f46560f1.get()), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.TOGGLE, bool.booleanValue() ? "ShowPronunciation" : "HidePronunciation", null, null, null, null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null);
                }
            }
        });
        this.f46566l0.f71515o0.setOnClickListener(new Z(this));
        this.f46566l0.f71514n0.f71145Y.setOnClickListener(new ViewOnClickListenerC3895a0(this));
        C2916n.b(C5120i0.i(), null, 3).observe(getViewLifecycleOwner(), new androidx.lifecycle.K<com.apple.android.music.player.O>() { // from class: com.apple.android.music.player.fragment.PlayerLyricsViewFragment.40
            @Override // androidx.lifecycle.K
            public void onChanged(com.apple.android.music.player.O selectedOption) {
                PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
                if (playerLyricsViewFragment.f46570n0 == null || !playerLyricsViewFragment.f46569m1.getPronunciationAvailableLiveResult().getValue().booleanValue()) {
                    return;
                }
                i1 i1Var = PlayerLyricsViewFragment.this.f46570n0;
                i1Var.getClass();
                kotlin.jvm.internal.l.g(selectedOption, "selectedOption");
                i1Var.f33237a.d(0, i1Var.d(), selectedOption);
            }
        });
        return this.f46566l0.f30564d;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
        super.onDestroy();
        com.apple.android.music.ttml.f fVar = this.f46554Z0;
        SongInfoTimeProcessor songInfoTimeProcessor = fVar.f50624b;
        if (songInfoTimeProcessor != null) {
            songInfoTimeProcessor.deallocate();
        }
        fVar.f50624b = null;
        this.f46554Z0 = null;
        this.f46555a1 = null;
        this.f46556b1 = null;
        this.f46557c1 = null;
        this.f46558d1 = null;
        this.f46559e1 = null;
        this.f46560f1 = null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroyView() {
        X4 x10;
        super.onDestroyView();
        M m10 = this.f46577t0;
        if (m10 != null && (x10 = this.f46566l0) != null) {
            x10.f71504d0.k0(m10);
            this.f46577t0 = null;
        }
        if (this.f46551W0 != null) {
            this.f46566l0.f30564d.getViewTreeObserver().removeOnWindowFocusChangeListener(this.f46551W0);
        }
        this.f46540L0.clear();
        this.f46569m1.getLyricsResult().removeObservers(getViewLifecycleOwner());
        this.f46569m1.getLiveShareLyricsLifetime().removeObservers(getViewLifecycleOwner());
        this.f46569m1.getLiveLyricsDeeplink().removeObservers(getViewLifecycleOwner());
        this.f46569m1.getTranslationSelectedLiveResult().removeObservers(getViewLifecycleOwner());
        this.f46569m1.getPronunciationSelectedLiveResult().removeObservers(getViewLifecycleOwner());
        this.f46569m1.getTranslationOrPronunciationSelectedLiveResult().removeObservers(getViewLifecycleOwner());
        C2916n.b(C5120i0.i(), null, 3).removeObservers(getViewLifecycleOwner());
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!z10) {
            this.f46548T0 = true;
        }
        if (h1(3)) {
            this.f46534F0.k(!z10);
        }
        v2(!z10);
        boolean zJ2 = j2();
        if (!z10 && h1(3)) {
            k2(zJ2);
        }
        this.f46566l0.f71504d0.setNestedScrollingEnabled(!z10);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onPause() {
        super.onPause();
        n2();
        v2(false);
        if (h1(3)) {
            this.f46534F0.k(false);
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
        super.onResume();
        v2(true);
        this.f46548T0 = true;
        if (h1(3)) {
            this.f46534F0.k(true);
        }
        if (this.f46546R0 && !this.f46544P0 && !this.f46545Q0) {
            this.f46813V.post(new d());
            return;
        }
        boolean zJ2 = j2();
        if (isHidden()) {
            return;
        }
        if (h1(3)) {
            k2(zJ2);
        }
        O1();
        N1(0, new int[0]);
        Y0 y10 = this.f46817b;
        if (y10 == null || y10.f46307d != 1) {
            return;
        }
        a2();
    }

    @Override // com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(f46527o1, this.f46546R0);
    }

    public final Bundle p2(View view) {
        Bundle bundle = new Bundle();
        ComponentCallbacksC2867o parentFragment = getParentFragment();
        if ((parentFragment instanceof PlayerMainFragment) && view != null) {
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            PlayerMainFragment playerMainFragment = (PlayerMainFragment) parentFragment;
            Z4 z10 = playerMainFragment.f46651d;
            (z10 != null ? z10.f71696g0 : null).offsetDescendantRectToMyCoords(view, rect);
            playerMainFragment.getClass();
            int i10 = rect.top;
            int i11 = rect.left;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rect.right - i11, rect.bottom - i10, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.translate(-i11, -i10);
            playerMainFragment.f46651d.f71687X.draw(canvas);
            if (bitmapCreateBitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                bundle.putByteArray(com.apple.android.music.utils.G.f51124v, byteArrayOutputStream.toByteArray());
            }
        }
        return bundle;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final N8.e q1() {
        SongInfo.SongInfoPtr songInfoPtr = this.f46560f1;
        return songInfoPtr != null ? r2(songInfoPtr.get()) : new N8.e("", "", null, new N8.b());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    public final boolean q2() {
        boolean z10;
        if (getActivity() != null) {
            p144gc.d dVarD = p144gc.d.d();
            Context context = getContext();
            dVarD.getClass();
            boolean zC = p144gc.d.c(context);
            if (zC) {
                z10 = false;
            } else {
                ?? r10 = this.f46818c;
                if (r10 != 0 ? r10.hasOfflineLyrics() : false) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (f1.i(this.f46818c) && (z10 || zC)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m
    public final SparseArray<Runnable> r1(Message message) {
        SparseArray<Runnable> sparseArrayR1 = super.r1(message);
        sparseArrayR1.put(R.id.message_lyrics_process_events, new h());
        sparseArrayR1.put(R.id.message_show_lyrics_loading, new i());
        sparseArrayR1.put(R.id.message_initialize_possible_lyrics_share, new j());
        return sparseArrayR1;
    }

    public final N8.e r2(SongInfo.SongInfoNative songInfoNative) {
        String str;
        boolean z10 = true;
        boolean zL = songInfoNative != null ? f1.l(this.f46817b, songInfoNative, this.f46746Z) : true;
        int iB = C5120i0.b();
        if (iB != 2 && (iB != 1 || !C5143u0.g())) {
            z10 = false;
        }
        if (zL) {
            str = "LyricsStatic";
        } else {
            str = (songInfoNative.getAvailableTiming() == Dk.a.Word && z10) ? "LyricsSyllable" : "LyricsTimeSync";
        }
        p218k5.e eVarJ = M9.p.j(getActivity());
        N8.q bVar = eVarJ instanceof N8.q ? (N8.q) eVarJ : null;
        if (bVar == null) {
            bVar = new N8.b();
        }
        return new N8.e(str, songInfoNative != null ? songInfoNative.getLanguage() : LocaleUtil.getSystemLyricsLanguage(), Boolean.valueOf(zL), bVar);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final CustomTextView s1() {
        return this.f46566l0.f71506f0;
    }

    public final void s2() {
        this.f46813V.removeMessages(R.id.message_initialize_possible_lyrics_share);
        this.f46549U0 = false;
        LinkedList linkedList = this.f46550V0;
        while (!linkedList.isEmpty()) {
            ((Runnable) linkedList.poll()).run();
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final CustomTextView t1() {
        return this.f46566l0.f71507g0;
    }

    public final boolean t2(SongInfo.SongInfoPtr songInfoPtr) {
        return (songInfoPtr != null && songInfoPtr.get() != null && LocaleUtil.matchToSystemLyricsScript(songInfoPtr.get().getPronunciationLanguages()) != null) && this.f46569m1.getPronunciationSelectedLiveResult().getValue().booleanValue();
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final TextureView u1() {
        X4 x10 = this.f46566l0;
        if (x10 == null || !this.f46821f) {
            return null;
        }
        return x10.f71517q0;
    }

    public final boolean u2(SongInfo.SongInfoPtr songInfoPtr) {
        return (songInfoPtr != null && songInfoPtr.get() != null && songInfoPtr.get().hasTranslation(this.f46569m1.getCurrentSystemLyricsLanguage())) && this.f46569m1.getTranslationSelectedLiveResult().getValue().booleanValue();
    }

    public final void v2(boolean z10) {
        Y0 y10;
        if (!z10 || ((y10 = this.f46817b) != null && y10.f46307d == 1)) {
            com.apple.android.music.player.L0.R(getActivity(), z10);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r1v17, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r3v26, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    public final void w2(SongInfo.SongInfoPtr songInfoPtr) {
        long j10;
        boolean zHasCustomLyrics;
        com.apple.android.music.player.L l10;
        boolean z10;
        long j11;
        long currentPosition;
        Bundle bundle;
        ?? r10 = this.f46818c;
        if (r10 != 0) {
            zHasCustomLyrics = r10.hasCustomLyrics();
            try {
                j10 = Long.parseLong(this.f46818c.getId());
            } catch (NumberFormatException unused) {
                j10 = -1;
            }
        } else {
            j10 = -1;
            zHasCustomLyrics = false;
        }
        long adamId = songInfoPtr != null ? songInfoPtr.get().getAdamId() : -1L;
        if (adamId == j10 || zHasCustomLyrics) {
            if (adamId == -1 && j10 == -1) {
                return;
            }
            boolean z11 = true;
            this.f46541M0 = true;
            this.f46540L0.clear();
            com.apple.android.music.ttml.f fVar = this.f46554Z0;
            if (fVar != null) {
                fVar.a().suggestLineOffset(-500);
            }
            this.f46575r0.f33244e = 750L;
            x xVar = this.f46532D0;
            androidx.databinding.j<x> jVar = this.f46533E0;
            if (songInfoPtr != null && songInfoPtr.get() != null) {
                songInfoPtr.get().getAdamId();
                Objects.toString(songInfoPtr.get().getAvailableTiming());
                if (this.f46560f1 == songInfoPtr) {
                    return;
                }
                this.f46560f1 = songInfoPtr;
                boolean zL = f1.l(this.f46817b, songInfoPtr.get(), this.f46746Z);
                if (!zL) {
                    xVar = this.f46531C0;
                }
                if (xVar != jVar.f30587a) {
                    jVar.f30587a = xVar;
                    jVar.notifyChange();
                }
                n2();
                z2(false);
                long queueId = this.f46818c.getQueueId();
                if (queueId != 0 && queueId != this.f46560f1.get().getQueueId()) {
                    this.f46560f1.get().setQueueId(queueId);
                }
                B2(this.f46560f1, zL);
                C1483x mediaBrowser = getMediaBrowser();
                int i10 = mediaBrowser != null ? mediaBrowser.g().getInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE, 3) : 3;
                boolean z12 = i10 == 0 || i10 == 1;
                D2(!zL && z12);
                this.f46817b.f46303Z = z12;
                F2(this.f46560f1);
                if (mediaBrowser != null) {
                    long jY2 = y2(mediaBrowser.getPlaybackState());
                    if (jY2 >= 7000) {
                        this.f46570n0.P(new LinkedList(), (int) jY2, new Pair(i1.a.PLAYBACK_POSITION, Long.valueOf(mediaBrowser.getCurrentPosition())));
                    }
                }
                this.f46535G0 = -1;
                this.f46536H0 = -1;
                A2(false);
                l2(this.f46560f1.get());
                return;
            }
            ?? r11 = this.f46818c;
            if (r11 == 0 || !r11.hasCustomLyrics()) {
                n2();
                B2(null, jVar.f30587a == xVar);
                z2(true);
                D2(false);
                F2(null);
                m2();
                this.f46535G0 = -1;
                this.f46536H0 = -1;
                A2(false);
                l2(null);
                return;
            }
            z2(false);
            String strCustomLyrics = this.f46818c.customLyrics();
            this.f46566l0.f71504d0.getRecycledViewPool().a();
            RecyclerView.f adapter = this.f46566l0.f71504d0.getAdapter();
            if (adapter instanceof com.apple.android.music.player.L) {
                l10 = (com.apple.android.music.player.L) adapter;
                z10 = l10.d() > 0;
                j11 = l10.f45979g;
            } else {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                l10 = new com.apple.android.music.player.L(AppleMusicApplication.a.a());
                this.f46566l0.f71504d0.setAdapter(l10);
                boolean z13 = this.f46570n0.z() != null;
                long adamId2 = z13 ? this.f46570n0.z().get().getAdamId() : -1L;
                if (this.f46570n0.z() != null && this.f46570n0.z().get() != null && !f1.l(this.f46817b, this.f46570n0.z().get(), this.f46746Z)) {
                    z11 = false;
                }
                long j12 = adamId2;
                z10 = z13;
                j11 = j12;
            }
            l10.f45977e = strCustomLyrics != null ? strCustomLyrics.replace('\r', '\n') : "";
            l10.f45978f = "";
            l10.f45979g = j10;
            l10.g();
            o2();
            if (!isHidden() && h1(3) && !this.f46543O0 && z10) {
                C1483x mediaBrowser2 = getMediaBrowser();
                if (mediaBrowser2 != null) {
                    C7059w c7059wC = mediaBrowser2.c();
                    currentPosition = (c7059wC == null || (bundle = c7059wC.f86992d.f87167J) == null || j11 != bundle.getLong(MediaSessionConstants.METADATA_KEY_MEDIA_ID)) ? mediaBrowser2.getCurrentPosition() : this.f46818c.getPlaybackDuration();
                } else {
                    currentPosition = 0;
                }
                this.f46554Z0.b().a(currentPosition, z11);
            }
            D2(false);
            F2(null);
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3918m
    public final boolean x1() {
        ActivityC2871t activity = getActivity();
        return (activity instanceof PlayerActivity) && ((PlayerActivity) activity).findViewById(R.id.bottom_navigation_root_flat) != null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m
    public final void y1(int i10) {
        super.y1(i10);
        if (isResumed() && !isHidden()) {
            this.f46534F0.k(false);
            x2(getActivity());
        }
        v2(false);
    }

    public final long y2(int i10) {
        C1483x mediaBrowser = getMediaBrowser();
        if (this.f46560f1 == null || this.f46554Z0 == null || mediaBrowser == null || this.f46813V.hasMessages(R.id.message_lyrics_process_events) || !mediaBrowser.isPlaying()) {
            return -1L;
        }
        long currentPosition = mediaBrowser.getCurrentPosition();
        Formatter formatter = com.apple.android.music.utils.L0.f51148a;
        Objects.toString(this.f46560f1.get() != null ? Long.valueOf(this.f46560f1.get().getAdamId()) : this.f46818c.getId());
        long jC = mediaBrowser.g().containsKey(MediaSessionConstants.EXTRA_IS_REMOTE_PLAYBACK) ? this.f46554Z0.c(this.f46560f1, currentPosition, this.f46555a1, this.f46556b1, this.f46557c1, this.f46558d1, this.f46559e1) : this.f46554Z0.d(this.f46560f1, this.f46555a1, this.f46556b1, this.f46557c1, this.f46558d1, this.f46559e1);
        if (jC > 0) {
            this.f46813V.sendMessageDelayed(this.f46813V.obtainMessage(R.id.message_lyrics_process_events), jC);
        }
        return jC;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e, com.apple.android.music.player.fragment.AbstractC3918m
    public final void z1(int i10) {
        super.z1(i10);
        this.f46548T0 = true;
        if (isResumed() && !isHidden()) {
            this.f46534F0.k(true);
        }
        v2(true);
        boolean zJ2 = j2();
        if (!isResumed() || isHidden()) {
            return;
        }
        k2(zJ2);
    }

    public final void z2(boolean z10) {
        if (!z10) {
            this.f46566l0.f71508h0.setVisibility(8);
        } else {
            o2();
            this.f46566l0.f71508h0.setVisibility(0);
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC3902e
    public final void c2(p509z3.M m10) {
    }
}
