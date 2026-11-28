package com.apple.android.music.player.fragment;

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
import androidx.databinding.C8878g;
import androidx.databinding.C8880i;
import androidx.databinding.C8881j;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.C9180n;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9141K;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10083v;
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
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.player.AudioCodec;
import com.apple.android.music.playback.player.PlaybackFormat;
import com.apple.android.music.playback.reporting.PlayActivityEventsReporter;
import com.apple.android.music.playback.util.LocaleUtil;
import com.apple.android.music.player.AbstractC13826i1;
import com.apple.android.music.player.C13583A;
import com.apple.android.music.player.C13592E0;
import com.apple.android.music.player.C13605L;
import com.apple.android.music.player.C13606L0;
import com.apple.android.music.player.C13632V0;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.C13658f1;
import com.apple.android.music.player.EnumC13614O;
import com.apple.android.music.player.PlayerTransitionImageView;
import com.apple.android.music.player.mediarouter.cast.CustomMediaRouteButton;
import com.apple.android.music.player.viewmodel.ConsumableEventObserver;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.ttml.C15349f;
import com.apple.android.music.ttml.C15350g;
import com.apple.android.music.ttml.C15353j;
import com.apple.android.music.ttml.SongInfoTimeProcessor;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.LyricsLineVector;
import com.apple.android.music.ttml.javanative.model.LyricsWord;
import com.apple.android.music.ttml.javanative.model.LyricsWordVector;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15495G;
import com.apple.android.music.utils.C15506L0;
import com.apple.android.music.utils.C15533W0;
import com.apple.android.music.utils.ExtensionsKt;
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
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import mc.C20650y;
import ni.C20883a;
import p010Aa.C0095a;
import p047C3.C0532k;
import p083Dh.InterfaceC0873e;
import p086Dk.EnumC0910a;
import p089E1.C0953M;
import p174I3.C2190J;
import p195J3.C2460I;
import p196J4.C2806x;
import p262M9.C3671p;
import p282N8.C3930b;
import p282N8.C3933e;
import p282N8.InterfaceC3945q;
import p292Nj.InterfaceC4124r0;
import p298O4.C4344A;
import p298O4.C4347D;
import p377S.C5546M0;
import p456Vi.C7227G;
import p456Vi.C7228H;
import p658gc.C18715d;
import p712ja.C19441i0;
import p712ja.C19465u0;
import p728k5.InterfaceC19679e;
import p758m2.C20565g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p829q8.AbstractC22264X4;
import p829q8.AbstractC22298Z4;
import p829q8.AbstractC22535m9;
import p829q8.AbstractC22647t2;
import p890u3.C23411d;
import p910v5.AbstractC23659p;
import p943x2.C24870N;
import p987z3.AbstractC25712M;
import p987z3.C25744w;
import p987z3.C25746y;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerLyricsViewFragment extends AbstractC13774e {

    /* JADX INFO: renamed from: o1 */
    public static final String f47798o1 = PlayerLyricsViewFragment.class.getName().concat(".DO_HANDLE_NO_LYRICS");

    /* JADX INFO: renamed from: p1 */
    public static final PathInterpolator f47799p1 = new PathInterpolator(0.75f, 0.0f, 0.25f, 1.0f);

    /* JADX INFO: renamed from: A0 */
    public int[] f47800A0;

    /* JADX INFO: renamed from: B0 */
    public float[] f47801B0;

    /* JADX INFO: renamed from: C0 */
    public final C13730x f47802C0;

    /* JADX INFO: renamed from: D0 */
    public final C13730x f47803D0;

    /* JADX INFO: renamed from: E0 */
    public final C8881j<C13730x> f47804E0;

    /* JADX INFO: renamed from: F0 */
    public final C8880i f47805F0;

    /* JADX INFO: renamed from: G0 */
    public int f47806G0;

    /* JADX INFO: renamed from: H0 */
    public int f47807H0;

    /* JADX INFO: renamed from: I0 */
    public Collection<Integer> f47808I0;

    /* JADX INFO: renamed from: J0 */
    public SparseArray<SortedSet<Integer>> f47809J0;

    /* JADX INFO: renamed from: K0 */
    public SparseArray<SortedSet<Integer>> f47810K0;

    /* JADX INFO: renamed from: L0 */
    public SparseIntArray f47811L0;

    /* JADX INFO: renamed from: N0 */
    public View[] f47813N0;

    /* JADX INFO: renamed from: O0 */
    public boolean f47814O0;

    /* JADX INFO: renamed from: P0 */
    public boolean f47815P0;

    /* JADX INFO: renamed from: Q0 */
    public boolean f47816Q0;

    /* JADX INFO: renamed from: R0 */
    public boolean f47817R0;

    /* JADX INFO: renamed from: S0 */
    public RunnableC13773d0 f47818S0;

    /* JADX INFO: renamed from: T0 */
    public boolean f47819T0;

    /* JADX INFO: renamed from: U0 */
    public boolean f47820U0;

    /* JADX INFO: renamed from: W0 */
    public ViewTreeObserverOnWindowFocusChangeListenerC13673H f47822W0;

    /* JADX INFO: renamed from: X0 */
    public C13679K f47823X0;

    /* JADX INFO: renamed from: Y0 */
    public C13711e f47824Y0;

    /* JADX INFO: renamed from: Z0 */
    public C15349f f47825Z0;

    /* JADX INFO: renamed from: a1 */
    public C13712f f47826a1;

    /* JADX INFO: renamed from: b1 */
    public C13713g f47827b1;

    /* JADX INFO: renamed from: c1 */
    public C13720n f47828c1;

    /* JADX INFO: renamed from: d1 */
    public C13722p f47829d1;

    /* JADX INFO: renamed from: e1 */
    public C13724r f47830e1;

    /* JADX INFO: renamed from: f1 */
    public SongInfo.SongInfoPtr f47831f1;

    /* JADX INFO: renamed from: g1 */
    public int f47832g1;

    /* JADX INFO: renamed from: h1 */
    public boolean f47833h1;

    /* JADX INFO: renamed from: i1 */
    public boolean f47834i1;

    /* JADX INFO: renamed from: j1 */
    public boolean f47835j1;

    /* JADX INFO: renamed from: k1 */
    public boolean f47836k1;

    /* JADX INFO: renamed from: l0 */
    public AbstractC22264X4 f47837l0;

    /* JADX INFO: renamed from: l1 */
    public PopupWindow f47838l1;

    /* JADX INFO: renamed from: m0 */
    public C13592E0 f47839m0;

    /* JADX INFO: renamed from: m1 */
    public PlayerLyricsViewModel f47840m1;

    /* JADX INFO: renamed from: n0 */
    public AbstractC13826i1 f47841n0;

    /* JADX INFO: renamed from: n1 */
    public C15533W0 f47842n1;

    /* JADX INFO: renamed from: o0 */
    public C13632V0 f47843o0;

    /* JADX INFO: renamed from: p0 */
    public C13583A f47844p0;

    /* JADX INFO: renamed from: q0 */
    public C13729w f47845q0;

    /* JADX INFO: renamed from: r0 */
    public C13727u f47846r0;

    /* JADX INFO: renamed from: s0 */
    public C13728v f47847s0;

    /* JADX INFO: renamed from: t0 */
    public C13683M f47848t0;

    /* JADX INFO: renamed from: u0 */
    public int[] f47849u0;

    /* JADX INFO: renamed from: v0 */
    public float[] f47850v0;

    /* JADX INFO: renamed from: w0 */
    public int[] f47851w0;

    /* JADX INFO: renamed from: x0 */
    public float[] f47852x0;

    /* JADX INFO: renamed from: y0 */
    public int[] f47853y0;

    /* JADX INFO: renamed from: z0 */
    public float[] f47854z0;

    /* JADX INFO: renamed from: M0 */
    public boolean f47812M0 = true;

    /* JADX INFO: renamed from: V0 */
    public final LinkedList f47821V0 = new LinkedList();

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C13707a implements PlayerTransitionImageView.InterfaceC13620b {

        /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ int f47856a;

            public a(int i10) {
                this.f47856a = i10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                PlayerLyricsViewFragment.this.f47837l0.f73213e0.setCardBackgroundColor(this.f47856a);
            }
        }

        public C13707a() {
        }

        @Override // com.apple.android.music.player.PlayerTransitionImageView.InterfaceC13620b
        /* JADX INFO: renamed from: f */
        public final void mo2618f(Bitmap bitmap) {
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            BaseContentItem baseContentItem = playerLyricsViewFragment.f48090c;
            if (baseContentItem != null && C15493F.m19335o(baseContentItem.getArtworkBGColor()) == -1) {
                playerLyricsViewFragment.f47837l0.f73213e0.post(new a(bitmap.getPixel(0, 0)));
            }
            playerLyricsViewFragment.m17445g1();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C13708b implements InterfaceC21233l<View, Unit> {
        public C13708b() {
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(View view) {
            View view2 = view;
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout = playerLyricsViewFragment.f47837l0.f73217i0.f75227h0.f74913b0;
            fullWidthAlphaGradientFlexboxLayout.m16134v();
            fullWidthAlphaGradientFlexboxLayout.m16135w(null, null);
            Resources resources = view2.getResources();
            ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
            playerLyricsViewFragment.f47837l0.f73217i0.f75227h0.f74914c0.setShadowLayer(view2.getResources().getDimension(R.dimen.lyrics_karaoke_badge_shadow_radius), 0.0f, 0.0f, Color.argb(Math.round(resources.getFloat(R.dimen.lyrics_karaoke_badge_shadow_alpha) * 255.0f), 255, 255, 255));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C13709c extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Resources f47859a;

        public C13709c(Resources resources) {
            this.f47859a = resources;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            float dimension = this.f47859a.getDimension(R.dimen.corner_radius_s);
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), dimension);
            view.setTag(R.id.view_outline_radius, Float.valueOf(dimension));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC13710d implements Runnable {
        public RunnableC13710d() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            String str = PlayerLyricsViewFragment.f47798o1;
            PlayerLyricsViewFragment.this.m17374m2();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public class C13711e implements InterfaceC0873e<CollectionItemView> {
        public C13711e() {
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        /* JADX WARN: Type inference failed for: r0v16, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
        @Override // p083Dh.InterfaceC0873e
        public final void accept(CollectionItemView collectionItemView) throws Throwable {
            PlayerLyricsViewFragment playerLyricsViewFragment;
            ?? r10;
            CollectionItemView collectionItemView2 = collectionItemView;
            if (collectionItemView2 == null || (r10 = (playerLyricsViewFragment = PlayerLyricsViewFragment.this).f48090c) == 0) {
                return;
            }
            if ((r10.getPersistentId() == 0 || playerLyricsViewFragment.f48090c.getPersistentId() != collectionItemView2.getPersistentId()) && (playerLyricsViewFragment.f48090c.getId() == null || !playerLyricsViewFragment.f48090c.getId().equals(collectionItemView2.getId()))) {
                return;
            }
            if (!playerLyricsViewFragment.f48090c.getId().equals(collectionItemView2.getId())) {
                String str = PlayerLyricsViewFragment.f47798o1;
                playerLyricsViewFragment.f48090c.getId();
                collectionItemView2.getId();
                playerLyricsViewFragment.f47842n1.invoke();
            }
            playerLyricsViewFragment.f48090c.overwriteLibraryDataFrom((BaseContentItem) collectionItemView2);
            playerLyricsViewFragment.f48090c.setProgress(-1.0f);
            playerLyricsViewFragment.f47837l0.f73210b0.setEnabled(playerLyricsViewFragment.f48090c != null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public class C13712f implements InterfaceC21238q<Long, LyricsLineVector, Long, Unit> {
        public C13712f() {
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(Long l, LyricsLineVector lyricsLineVector, Long l10) {
            Long l11 = l;
            LyricsLineVector lyricsLineVector2 = lyricsLineVector;
            Long l12 = l10;
            boolean z10 = !lyricsLineVector2.isEmpty();
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            playerLyricsViewFragment.f47833h1 = z10;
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
            if (lyricsLineNative != null && playerLyricsViewFragment.f47841n0.mo17162B()) {
                LyricsLine.LyricsLinePtr lyricsLinePtrM19235a = playerLyricsViewFragment.f47841n0.mo17198y().m19235a(lyricsLineNative.getLineId() + 1);
                float fMin = Math.min(750, Math.max(200, lyricsLinePtrM19235a != null ? lyricsLinePtrM19235a.get().getBegin() - lyricsLineNative.getEnd() : -1));
                if (200.0f > fMin || fMin > 750.0f) {
                    throw new IllegalArgumentException(("number: " + fMin + " is not within range [200.0, 750.0]").toString());
                }
                int iRound = Math.round(C20236f0.m26713D(480.0f, 750.0f, (fMin - 200.0f) / 550.0f));
                if (iRound != Math.abs(playerLyricsViewFragment.f47825Z0.m19227a().getSuggestedLineOffset())) {
                    PlayerLyricsViewFragment.m17354d2(playerLyricsViewFragment, -iRound);
                    playerLyricsViewFragment.f47846r0.f33748e = iRound;
                }
            }
            String str = PlayerLyricsViewFragment.f47798o1;
            sb2.length();
            if (!arrayList.isEmpty() || l12.longValue() >= 7000) {
                playerLyricsViewFragment.f47846r0.m13554h(new C13675I(this, arrayList, l12, l11));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public class C13713g implements InterfaceC21238q<Long, LyricsWordVector, Long, Unit> {
        public C13713g() {
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(Long l, LyricsWordVector lyricsWordVector, Long l10) {
            LyricsWordVector lyricsWordVector2 = lyricsWordVector;
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            AbstractC13826i1 abstractC13826i1 = playerLyricsViewFragment.f47841n0;
            if (abstractC13826i1 != null && abstractC13826i1.m17463C()) {
                PlayerLyricsViewFragment.m17356f2(playerLyricsViewFragment, lyricsWordVector2, false);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC13714h implements Runnable {
        public RunnableC13714h() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            C2806x mediaBrowser = playerLyricsViewFragment.getMediaBrowser();
            if (mediaBrowser != null) {
                playerLyricsViewFragment.m17386y2(mediaBrowser.getPlaybackState());
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC13715i implements Runnable {
        public RunnableC13715i() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerLyricsViewFragment.this.f47837l0.f73211c0.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC13716j implements Runnable {
        public RunnableC13716j() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PlayerLyricsViewFragment.this.f47820U0 = true;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public class C13717k implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final ArgbEvaluator f47867a = new ArgbEvaluator();

        /* JADX INFO: renamed from: b */
        public final FloatEvaluator f47868b = new FloatEvaluator();

        /* JADX INFO: renamed from: c */
        public final int[] f47869c;

        /* JADX INFO: renamed from: d */
        public final float[] f47870d;

        /* JADX INFO: renamed from: e */
        public final int[] f47871e;

        /* JADX INFO: renamed from: f */
        public final float[] f47872f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ int f47873g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ float[] f47874h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ComponentCallbacksC9028o f47875j;

        public C13717k(int i10, float[] fArr, ComponentCallbacksC9028o componentCallbacksC9028o) {
            this.f47873g = i10;
            this.f47874h = fArr;
            this.f47875j = componentCallbacksC9028o;
            this.f47869c = PlayerLyricsViewFragment.this.f47837l0.f73218j0.getBottomFadeColors();
            this.f47870d = PlayerLyricsViewFragment.this.f47837l0.f73218j0.getBottomFadePositions();
            this.f47871e = PlayerLyricsViewFragment.this.f47837l0.f73218j0.getEndFadeColors();
            this.f47872f = PlayerLyricsViewFragment.this.f47837l0.f73218j0.getEndFadePositions();
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            ArgbEvaluator argbEvaluator = this.f47867a;
            FloatEvaluator floatEvaluator = this.f47868b;
            int i10 = this.f47873g;
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            float[] fArr = this.f47870d;
            if (fArr != null) {
                int[] iArr = i10 == 0 ? playerLyricsViewFragment.f47849u0 : playerLyricsViewFragment.f47851w0;
                int[] iArr2 = new int[iArr.length];
                float[] fArr2 = i10 == 0 ? playerLyricsViewFragment.f47850v0 : playerLyricsViewFragment.f47852x0;
                float[] fArr3 = new float[fArr2.length];
                for (int i11 = 0; i11 < iArr.length; i11++) {
                    iArr2[i11] = ((Integer) argbEvaluator.evaluate(animatedFraction, Integer.valueOf(this.f47869c[i11]), Integer.valueOf(iArr[i11]))).intValue();
                    fArr3[i11] = floatEvaluator.evaluate(animatedFraction, (Number) Float.valueOf(fArr[i11]), (Number) Float.valueOf(fArr2[i11])).floatValue();
                }
                playerLyricsViewFragment.f47837l0.f73218j0.m16110b(iArr2, fArr3);
            }
            float[] fArr4 = this.f47872f;
            if (fArr4 != null && playerLyricsViewFragment.f47837l0.f73226r0.getVisibility() != 8) {
                int[] iArr3 = i10 == 0 ? playerLyricsViewFragment.f47853y0 : playerLyricsViewFragment.f47800A0;
                int[] iArr4 = new int[iArr3.length];
                float[] fArr5 = i10 == 0 ? playerLyricsViewFragment.f47854z0 : playerLyricsViewFragment.f47801B0;
                float[] fArr6 = new float[fArr5.length];
                for (int i12 = 0; i12 < iArr3.length; i12++) {
                    iArr4[i12] = ((Integer) argbEvaluator.evaluate(animatedFraction, Integer.valueOf(this.f47871e[i12]), Integer.valueOf(iArr3[i12]))).intValue();
                    fArr6[i12] = floatEvaluator.evaluate(animatedFraction, (Number) Float.valueOf(fArr4[i12]), (Number) Float.valueOf(fArr5[i12])).floatValue();
                }
                playerLyricsViewFragment.f47837l0.f73218j0.m16111c(iArr4, fArr6);
            }
            float[] fArr7 = this.f47874h;
            if (Float.isNaN(fArr7[0]) || playerLyricsViewFragment.isHidden()) {
                return;
            }
            ((PlayerMainFragment) this.f47875j).f47922d.f73402e0.setAlpha(floatEvaluator.evaluate(animatedFraction, (Number) Float.valueOf(fArr7[0]), (Number) Float.valueOf(i10 == 0 ? animatedFraction : 1.0f - animatedFraction)).floatValue());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public class C13718l implements RecyclerView.AbstractC9410k.a {

        /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$l$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C13718l c13718l = C13718l.this;
                Collection<Integer> collection = PlayerLyricsViewFragment.this.f47808I0;
                if (collection == null || collection.isEmpty()) {
                    return;
                }
                PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
                SparseArray<SortedSet<Integer>> sparseArray = playerLyricsViewFragment.f47809J0;
                if (sparseArray != null && sparseArray.size() != 0) {
                    new Pair(AbstractC13826i1.a.WORD_HIGHLIGHT_IDS, playerLyricsViewFragment.f47809J0);
                }
                SparseArray<SortedSet<Integer>> sparseArray2 = playerLyricsViewFragment.f47810K0;
                if (sparseArray2 != null && sparseArray2.size() != 0) {
                    new Pair(AbstractC13826i1.a.BG_WORD_HIGHLIGHT_IDS, playerLyricsViewFragment.f47810K0);
                }
                playerLyricsViewFragment.f47808I0 = new LinkedList();
                playerLyricsViewFragment.f47809J0 = new SparseArray<>(0);
                playerLyricsViewFragment.f47810K0 = new SparseArray<>(0);
            }
        }

        public C13718l() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
        /* JADX INFO: renamed from: a */
        public final void mo13557a() {
            PlayerLyricsViewFragment.this.f48085V.post(new a());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public class C13719m implements RecyclerView.AbstractC9410k.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ long f47879a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f47880b;

        /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$m$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C13719m c13719m = C13719m.this;
                PlayerLyricsViewFragment.this.f47841n0.mo17174P(new LinkedList(), (int) c13719m.f47879a, new Pair(AbstractC13826i1.a.PLAYBACK_POSITION, Long.valueOf(c13719m.f47880b)));
            }
        }

        public C13719m(long j10, long j11) {
            this.f47879a = j10;
            this.f47880b = j11;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
        /* JADX INFO: renamed from: a */
        public final void mo13557a() {
            PlayerLyricsViewFragment.this.f48085V.post(new a());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public class C13720n implements InterfaceC21238q<Long, LyricsWordVector, Long, Unit> {
        public C13720n() {
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(Long l, LyricsWordVector lyricsWordVector, Long l10) {
            LyricsWordVector lyricsWordVector2 = lyricsWordVector;
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            AbstractC13826i1 abstractC13826i1 = playerLyricsViewFragment.f47841n0;
            if (abstractC13826i1 != null && abstractC13826i1.m17463C()) {
                PlayerLyricsViewFragment.m17356f2(playerLyricsViewFragment, lyricsWordVector2, true);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$o */
    /* JADX INFO: compiled from: MusicApp */
    public class C13721o implements RecyclerView.AbstractC9410k.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ long f47884a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f47885b;

        /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$o$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                C13721o c13721o = C13721o.this;
                PlayerLyricsViewFragment.this.f47841n0.mo17174P(new LinkedList(), (int) c13721o.f47884a, new Pair(AbstractC13826i1.a.PLAYBACK_POSITION, Long.valueOf(c13721o.f47885b)));
            }
        }

        public C13721o(long j10, long j11) {
            this.f47884a = j10;
            this.f47885b = j11;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k.a
        /* JADX INFO: renamed from: a */
        public final void mo13557a() {
            PlayerLyricsViewFragment.this.f48085V.post(new a());
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$p */
    /* JADX INFO: compiled from: MusicApp */
    public class C13722p implements InterfaceC21238q<Long, LyricsWordVector, Long, Unit> {
        public C13722p() {
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(Long l, LyricsWordVector lyricsWordVector, Long l10) {
            LyricsWordVector lyricsWordVector2 = lyricsWordVector;
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            AbstractC13826i1 abstractC13826i1 = playerLyricsViewFragment.f47841n0;
            if (abstractC13826i1 != null && !abstractC13826i1.m17463C()) {
                PlayerLyricsViewFragment.m17356f2(playerLyricsViewFragment, lyricsWordVector2, false);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$q */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class C13723q {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f47889a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f47890b;

        static {
            int[] iArr = new int[PlayerLyricsViewModel.EnumC13895d.values().length];
            f47890b = iArr;
            try {
                iArr[PlayerLyricsViewModel.EnumC13895d.LAUNCHING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f47890b[PlayerLyricsViewModel.EnumC13895d.REQUEST_TRANSITION_PROPERTIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f47890b[PlayerLyricsViewModel.EnumC13895d.VISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[VocalAttenuationControl.EnumC12109d.values().length];
            f47889a = iArr2;
            try {
                iArr2[VocalAttenuationControl.EnumC12109d.f43717ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f47889a[VocalAttenuationControl.EnumC12109d.OFF.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$r */
    /* JADX INFO: compiled from: MusicApp */
    public class C13724r implements InterfaceC21238q<Long, LyricsWordVector, Long, Unit> {
        public C13724r() {
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(Long l, LyricsWordVector lyricsWordVector, Long l10) {
            LyricsWordVector lyricsWordVector2 = lyricsWordVector;
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            AbstractC13826i1 abstractC13826i1 = playerLyricsViewFragment.f47841n0;
            if (abstractC13826i1 != null && !abstractC13826i1.m17463C()) {
                PlayerLyricsViewFragment.m17356f2(playerLyricsViewFragment, lyricsWordVector2, true);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$s */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnLongClickListenerC13725s implements View.OnLongClickListener {
        public ViewOnLongClickListenerC13725s() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            PlayerLyricsViewFragment.m17357g2(playerLyricsViewFragment, view, playerLyricsViewFragment.f47843o0);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$t */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnLongClickListenerC13726t implements View.OnLongClickListener {
        public ViewOnLongClickListenerC13726t() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            PlayerLyricsViewFragment.m17357g2(playerLyricsViewFragment, view, playerLyricsViewFragment.f47844p0);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$u */
    /* JADX INFO: compiled from: MusicApp */
    public class C13727u extends C20650y {
        public C13727u() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k
        /* JADX INFO: renamed from: b */
        public final boolean mo13548b(RecyclerView.AbstractC9399D abstractC9399D, List<Object> list) {
            return true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9410k
        /* JADX INFO: renamed from: i */
        public final void mo13555i(RecyclerView.AbstractC9399D abstractC9399D) {
            if (abstractC9399D instanceof AbstractC13826i1.b) {
                ((AbstractC13826i1.b) abstractC9399D).f48240y.clear();
            }
        }

        @Override // androidx.recyclerview.widget.AbstractC9384F
        /* JADX INFO: renamed from: p */
        public final void mo13314p(RecyclerView.AbstractC9399D abstractC9399D) {
            PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
            playerLyricsViewFragment.f47841n0.mo17165G(abstractC9399D);
            if ((abstractC9399D instanceof C13583A.a) && (((C13583A.a) abstractC9399D).f48236u instanceof AbstractC22535m9)) {
                playerLyricsViewFragment.f47812M0 = false;
            }
        }

        @Override // androidx.recyclerview.widget.AbstractC9384F
        /* JADX INFO: renamed from: q */
        public final void mo13315q(RecyclerView.AbstractC9399D abstractC9399D) {
            PlayerLyricsViewFragment.this.f47841n0.mo17167I(abstractC9399D);
        }

        @Override // androidx.recyclerview.widget.AbstractC9384F
        /* JADX INFO: renamed from: r */
        public final void mo13316r(RecyclerView.AbstractC9399D abstractC9399D) {
            PlayerLyricsViewFragment.this.f47841n0.mo17171M(abstractC9399D);
        }

        @Override // androidx.recyclerview.widget.AbstractC9384F
        /* JADX INFO: renamed from: s */
        public final void mo13317s(RecyclerView.AbstractC9399D abstractC9399D) {
            PlayerLyricsViewFragment.this.f47841n0.mo17172N(abstractC9399D);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$v */
    /* JADX INFO: compiled from: MusicApp */
    public class C13728v extends RecyclerView.AbstractC9412m {

        /* JADX INFO: renamed from: a */
        public C13730x f47895a;

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
        /* JADX INFO: renamed from: f */
        public final void mo13264f(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C9425z c9425z) {
            super.mo13264f(rect, view, recyclerView, c9425z);
            if (this.f47895a != null) {
                recyclerView.getClass();
                int iM13434M = RecyclerView.m13434M(view);
                if (iM13434M == 0) {
                    rect.top = this.f47895a.f47897a;
                }
                int iMo8627d = recyclerView.getAdapter().mo8627d() - 1;
                C13730x c13730x = this.f47895a;
                rect.bottom = iM13434M == iMo8627d ? c13730x.f47899c : c13730x.f47898b;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$w */
    /* JADX INFO: compiled from: MusicApp */
    public class C13729w extends LinearLayoutManager {

        /* JADX INFO: renamed from: h0 */
        public boolean f47896h0;

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC9413n
        /* JADX INFO: renamed from: s */
        public final boolean mo13414s() {
            return this.f47896h0 && super.mo13414s();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.fragment.PlayerLyricsViewFragment$x */
    /* JADX INFO: compiled from: MusicApp */
    public class C13730x {

        /* JADX INFO: renamed from: a */
        public int f47897a = 0;

        /* JADX INFO: renamed from: b */
        public int f47898b = 0;

        /* JADX INFO: renamed from: c */
        public int f47899c = 0;
    }

    public PlayerLyricsViewFragment() {
        C13730x c13730x = new C13730x();
        this.f47802C0 = c13730x;
        this.f47803D0 = new C13730x();
        C8881j<C13730x> c8881j = new C8881j<>();
        c8881j.f31041a = c13730x;
        this.f47804E0 = c8881j;
        this.f47805F0 = new C8880i(false);
    }

    /* JADX INFO: renamed from: d2 */
    public static void m17354d2(PlayerLyricsViewFragment playerLyricsViewFragment, int i10) {
        C15349f c15349f = playerLyricsViewFragment.f47825Z0;
        if (c15349f != null) {
            c15349f.m19227a().suggestLineOffset(i10);
        }
        playerLyricsViewFragment.m17375n2();
        C2806x mediaBrowser = playerLyricsViewFragment.getMediaBrowser();
        if (mediaBrowser != null) {
            playerLyricsViewFragment.m17386y2(mediaBrowser.getPlaybackState());
        }
    }

    /* JADX INFO: renamed from: e2 */
    public static boolean m17355e2(PlayerLyricsViewFragment playerLyricsViewFragment, int i10) {
        C13729w c13729w = playerLyricsViewFragment.f47845q0;
        return c13729w != null && playerLyricsViewFragment.f47841n0 != null && i10 >= 0 && c13729w.m13398e1() <= i10 && playerLyricsViewFragment.f47845q0.m13400f1() >= i10;
    }

    /* JADX INFO: renamed from: f2 */
    public static void m17356f2(PlayerLyricsViewFragment playerLyricsViewFragment, LyricsWordVector lyricsWordVector, boolean z10) {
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
            playerLyricsViewFragment.f47840m1.notifyWordHighlight(lyricsWordNative.getLyricsLine().get().getLineId(), lyricsWordNative.getWordId(), lyricsWordNative.getDuration(), z10);
            linkedList.add(new Pair(Integer.valueOf(lyricsWordNative.getWordId()), lyricsWordNative.getHtmlLineText()));
            linkedHashSet.add(Integer.valueOf(lyricsWordNative.getLyricsLine().get().getLineId()));
            i10++;
        }
        if (linkedHashSet.size() > 0) {
            C10083v.m14453i0(linkedHashSet, ",", "", "", null);
        }
        if (linkedList.size() > 0) {
            C10083v.m14453i0(linkedList, ",", "", "", null);
        }
    }

    /* JADX INFO: renamed from: g2 */
    public static void m17357g2(PlayerLyricsViewFragment playerLyricsViewFragment, View view, AbstractC13826i1 abstractC13826i1) {
        playerLyricsViewFragment.f47836k1 = true;
        int iMo17164F = abstractC13826i1.mo17164F(((AbstractC13826i1.b) view.getTag(R.id.lyrics_line_view_holder)).m13514c(), true);
        Bundle bundleM17313f = C13658f1.m17313f(view);
        bundleM17313f.putAll(playerLyricsViewFragment.m17377p2(view));
        BaseContentItem baseContentItem = playerLyricsViewFragment.f48090c;
        if (baseContentItem != null) {
            CollectionItemView collectionItemViewM32330clone = baseContentItem.mo32323clone();
            if (collectionItemViewM32330clone instanceof BaseContentItem) {
                ((BaseContentItem) collectionItemViewM32330clone).artwork = null;
                collectionItemViewM32330clone.setImageUrl(baseContentItem.getImageUrl());
                baseContentItem = collectionItemViewM32330clone;
            }
        }
        playerLyricsViewFragment.f48088a.m16086k0(view.getContext(), baseContentItem, iMo17164F, bundleM17313f);
    }

    /* JADX INFO: renamed from: h2 */
    public static void m17358h2(PlayerLyricsViewFragment playerLyricsViewFragment, VocalAttenuationControl.EnumC12109d enumC12109d) {
        int[] iArrCopyOf;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout = playerLyricsViewFragment.f47837l0.f73217i0.f75227h0.f74913b0;
        if (fullWidthAlphaGradientFlexboxLayout.getTag(R.id.karaoke_badge_gradient_animator_tag) != null) {
            ((Animator) fullWidthAlphaGradientFlexboxLayout.getTag(R.id.karaoke_badge_gradient_animator_tag)).cancel();
        }
        FullWidthAlphaGradientFlexboxLayout.EnumC12078b position = FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP;
        C19981l.m26525g(position, "position");
        FullWidthAlphaGradientFlexboxLayout.C12077a c12077a = fullWidthAlphaGradientFlexboxLayout.f43524T.get(0);
        int[] iArr = playerLyricsViewFragment.f47844p0.f47086P;
        int[] iArrCopyOf2 = Arrays.copyOf(iArr, iArr.length);
        C19981l.m26524f(iArrCopyOf2, "copyOf(...)");
        c12077a.m16140b(iArrCopyOf2, null, null);
        VocalAttenuationControl.EnumC12109d enumC12109d2 = VocalAttenuationControl.EnumC12109d.f43717ON;
        PathInterpolator pathInterpolator = f47799p1;
        if (enumC12109d == enumC12109d2) {
            playerLyricsViewFragment.f47837l0.f73217i0.f75227h0.f74914c0.setText(R.string.karaoke_badge_on);
            boolean zM19366a = C15506L0.m19366a(fullWidthAlphaGradientFlexboxLayout.getResources().getString(R.string.karaoke_badge_on));
            if (zM19366a) {
                int[] iArr2 = playerLyricsViewFragment.f47844p0.f47088R;
                iArrCopyOf = Arrays.copyOf(iArr2, iArr2.length);
                C19981l.m26524f(iArrCopyOf, "copyOf(...)");
            } else {
                int[] iArr3 = playerLyricsViewFragment.f47844p0.f47087Q;
                iArrCopyOf = Arrays.copyOf(iArr3, iArr3.length);
                C19981l.m26524f(iArrCopyOf, "copyOf(...)");
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 2.5f);
            valueAnimatorOfFloat.setStartDelay(1000L);
            valueAnimatorOfFloat.setDuration(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
            valueAnimatorOfFloat.setInterpolator(pathInterpolator);
            valueAnimatorOfFloat.addUpdateListener(new C13775e0(playerLyricsViewFragment, zM19366a, fullWidthAlphaGradientFlexboxLayout, iArrCopyOf));
            valueAnimatorOfFloat.addListener(new C13777f0(fullWidthAlphaGradientFlexboxLayout));
            valueAnimatorOfFloat.start();
        } else {
            playerLyricsViewFragment.f47837l0.f73217i0.f75227h0.f74914c0.setText(R.string.karaoke_badge_off);
        }
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(fullWidthAlphaGradientFlexboxLayout, (Property<FullWidthAlphaGradientFlexboxLayout, Float>) property, 0.0f);
        objectAnimatorOfFloat.setStartDelay(1000L);
        objectAnimatorOfFloat.setDuration(850L);
        objectAnimatorOfFloat.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat.setAutoCancel(true);
        objectAnimatorOfFloat.addListener(new C13779g0(fullWidthAlphaGradientFlexboxLayout));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(fullWidthAlphaGradientFlexboxLayout, (Property<FullWidthAlphaGradientFlexboxLayout, Float>) property, 1.0f);
        objectAnimatorOfFloat2.setStartDelay(1000L);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
        objectAnimatorOfFloat2.setAutoCancel(true);
        objectAnimatorOfFloat2.addListener(new C13781h0(objectAnimatorOfFloat));
        fullWidthAlphaGradientFlexboxLayout.setVisibility(0);
        objectAnimatorOfFloat2.start();
    }

    public static PlayerLyricsViewFragment newInstance(Bundle bundle) {
        PlayerLyricsViewFragment playerLyricsViewFragment = new PlayerLyricsViewFragment();
        playerLyricsViewFragment.setArguments(bundle);
        return playerLyricsViewFragment;
    }

    /* JADX INFO: renamed from: x2 */
    public static void m17359x2(ActivityC9033t activityC9033t) {
        if (activityC9033t != null) {
            View decorView = activityC9033t.getWindow().getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            if ((systemUiVisibility & 2) == 2) {
                decorView.setSystemUiVisibility(systemUiVisibility & (-4099));
            }
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: A1 */
    public final void mo17360A1(boolean z10) {
        super.mo17360A1(z10);
        boolean z11 = false;
        boolean z12 = this.f47837l0.f73216h0.getVisibility() == 0;
        BaseContentItem baseContentItem = this.f48090c;
        if (baseContentItem != null && !baseContentItem.getId().equals(this.f47840m1.getCurrentLyricsAdamId())) {
            z11 = true;
        }
        if (z10) {
            if (z12 || z11) {
                this.f47842n1.invoke();
            }
        }
    }

    /* JADX INFO: renamed from: A2 */
    public final void m17361A2(boolean z10) {
        this.f47841n0.mo17176R(z10);
        this.f47837l0.f73208Z.setClickable(!z10);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0191  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e6  */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x01a6, please report this as an issue */
    /* JADX WARN: Type inference failed for: r12v8, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX INFO: renamed from: B2 */
    public final void m17362B2(SongInfo.SongInfoPtr songInfoPtr, boolean z10) {
        C13605L c13605l;
        boolean z11;
        long adamId;
        boolean z12;
        boolean z13;
        long adamId2;
        StringVector.StringVectorNative stringVectorNativeGenerateLegacyLyricsLines;
        int size;
        Bundle bundle;
        boolean z14 = true;
        this.f47837l0.f73212d0.getRecycledViewPool().mo13608a();
        if (songInfoPtr == null) {
            this.f48085V.sendMessageDelayed(this.f48085V.obtainMessage(R.id.message_show_lyrics_loading), AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
            this.f47833h1 = false;
        }
        if (z10) {
            RecyclerView.AbstractC9405f adapter = this.f47837l0.f73212d0.getAdapter();
            if (adapter instanceof C13605L) {
                c13605l = (C13605L) adapter;
                z11 = c13605l.mo8627d() > 0;
                adamId = c13605l.f47244g;
            } else {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                c13605l = new C13605L(AppleMusicApplication.C10541a.m15193a());
                this.f47837l0.f73212d0.setAdapter(c13605l);
                z11 = this.f47841n0.mo17199z() != null;
                adamId = z11 ? this.f47841n0.mo17199z().get().getAdamId() : -1L;
                if (this.f47841n0.mo17199z() != null && this.f47841n0.mo17199z().get() != null && !C13658f1.m17319l(this.f48089b, this.f47841n0.mo17199z().get(), this.f48018Z)) {
                    z12 = false;
                }
                if (songInfoPtr != null) {
                    c13605l.f47242e = "";
                    stringVectorNativeGenerateLegacyLyricsLines = songInfoPtr.get().generateLegacyLyricsLines("");
                    size = (int) stringVectorNativeGenerateLegacyLyricsLines.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        if (i10 > 0) {
                            c13605l.f47242e = ((Object) c13605l.f47242e) + "\n";
                        }
                        c13605l.f47242e = ((Object) c13605l.f47242e) + stringVectorNativeGenerateLegacyLyricsLines.get(i10);
                    }
                    c13605l.f47243f = C13606L0.m17236k(songInfoPtr);
                    c13605l.f47244g = songInfoPtr.get().getAdamId();
                } else {
                    c13605l.f47242e = null;
                    c13605l.f47243f = null;
                    c13605l.f47244g = -1L;
                }
                c13605l.m13533g();
                z13 = z11;
                adamId2 = adamId;
                z14 = z12;
            }
            z12 = true;
            if (songInfoPtr != null) {
                c13605l.f47242e = "";
                stringVectorNativeGenerateLegacyLyricsLines = songInfoPtr.get().generateLegacyLyricsLines("");
                size = (int) stringVectorNativeGenerateLegacyLyricsLines.size();
                while (i10 < size) {
                    if (i10 > 0) {
                        c13605l.f47242e = ((Object) c13605l.f47242e) + "\n";
                    }
                    c13605l.f47242e = ((Object) c13605l.f47242e) + stringVectorNativeGenerateLegacyLyricsLines.get(i10);
                }
                c13605l.f47243f = C13606L0.m17236k(songInfoPtr);
                c13605l.f47244g = songInfoPtr.get().getAdamId();
            } else {
                c13605l.f47242e = null;
                c13605l.f47243f = null;
                c13605l.f47244g = -1L;
            }
            c13605l.m13533g();
            z13 = z11;
            adamId2 = adamId;
            z14 = z12;
        } else {
            if (songInfoPtr != null) {
                int iM25790b = C19441i0.m25790b();
                boolean z15 = iM25790b == 2 || (iM25790b == 1 && C19465u0.m25825g());
                if (songInfoPtr.get().getAvailableTiming() == EnumC0910a.Word && z15) {
                    this.f47841n0 = this.f47844p0;
                    C15349f c15349f = this.f47825Z0;
                    if (c15349f != null) {
                        c15349f.m19227a().suggestWordOffset(-100);
                    }
                } else {
                    this.f47841n0 = this.f47843o0;
                    C15349f c15349f2 = this.f47825Z0;
                    if (c15349f2 != null) {
                        c15349f2.m19227a().suggestWordOffset(0);
                    }
                }
                if (getView() != null) {
                    this.f47840m1.getPronunciationAvailableLiveResult().observe(getViewLifecycleOwner(), this.f47841n0.f48235g);
                } else {
                    getViewLifecycleOwnerLiveData().observe(this, new InterfaceC9141K<InterfaceC9131C>() { // from class: com.apple.android.music.player.fragment.PlayerLyricsViewFragment.52
                        @Override // androidx.lifecycle.InterfaceC9141K
                        public void onChanged(InterfaceC9131C interfaceC9131C) {
                            PlayerLyricsViewFragment.this.f47840m1.getPronunciationAvailableLiveResult().observe(interfaceC9131C, PlayerLyricsViewFragment.this.f47841n0.f48235g);
                        }
                    });
                }
            }
            RecyclerView.AbstractC9405f adapter2 = this.f47837l0.f73212d0.getAdapter();
            AbstractC13826i1 abstractC13826i1 = this.f47841n0;
            if (adapter2 != abstractC13826i1) {
                this.f47837l0.f73212d0.setAdapter(abstractC13826i1);
            }
            z13 = this.f47841n0.mo17199z() != null;
            adamId2 = z13 ? this.f47841n0.mo17199z().get().getAdamId() : -1L;
            if (this.f47841n0.mo17199z() != null && this.f47841n0.mo17199z().get() != null && !C13658f1.m17319l(this.f48089b, this.f47841n0.mo17199z().get(), this.f48018Z)) {
                z14 = false;
            }
            if (songInfoPtr != null) {
                C15353j c15353j = new C15353j(songInfoPtr.get().getSections());
                this.f47832g1 = c15353j.m19236b() > 0 ? c15353j.m19235a(0).get().getBegin() : 0;
            }
            this.f47841n0.mo17177S(songInfoPtr);
            this.f47846r0.f67093u = -1;
            this.f47845q0.mo13417u1(0, 0);
        }
        if (songInfoPtr != null) {
            m17376o2();
        }
        C2806x mediaBrowser = getMediaBrowser();
        if (isHidden() || !m17446h1(3) || this.f47814O0 || mediaBrowser == null) {
            return;
        }
        if (songInfoPtr == null) {
            if (z13) {
                C25744w c25744wMo4100c = mediaBrowser.mo4100c();
                this.f47825Z0.m19228b().m19232a((c25744wMo4100c == null || (bundle = c25744wMo4100c.f88928d.f89108J) == null || adamId2 != bundle.getLong(MediaSessionConstants.METADATA_KEY_MEDIA_ID)) ? mediaBrowser.getCurrentPosition() : this.f48090c.getPlaybackDuration(), z14);
                return;
            }
            return;
        }
        long currentPosition = mediaBrowser.getCurrentPosition();
        C15350g c15350gM19228b = this.f47825Z0.m19228b();
        boolean zM17382t2 = m17382t2(songInfoPtr);
        c15350gM19228b.getClass();
        PlayActivityEventsReporter.getInstance().setIsPronunciationDisplayed(zM17382t2);
        C15350g c15350gM19228b2 = this.f47825Z0.m19228b();
        boolean zM17383u2 = m17383u2(songInfoPtr);
        c15350gM19228b2.getClass();
        PlayActivityEventsReporter.getInstance().setIsTranslationDisplayed(zM17383u2);
        this.f47825Z0.m19228b().m19233b(songInfoPtr, currentPosition);
        (songInfoPtr.get() != null ? Long.valueOf(songInfoPtr.get().getAdamId()) : "null").toString();
    }

    /* JADX INFO: renamed from: C2 */
    public final void m17363C2(boolean z10) {
        if (!z10) {
            if (this.f47837l0.f73222n0.f31017d.getVisibility() != 8) {
                this.f47837l0.f73222n0.f31017d.setVisibility(8);
                return;
            }
            return;
        }
        int iM25793e = C19441i0.m25793e() + 1;
        C19441i0.f62432p = Integer.valueOf(iM25793e);
        C19441i0 c19441i0 = C19441i0.f62417a;
        C19441i0.m25796h().m25683h(C19441i0.f62421e, Integer.valueOf(iM25793e));
        if (this.f47837l0.f73222n0.f31017d.getVisibility() == 0 || C19441i0.m25792d() || iM25793e < 2) {
            return;
        }
        this.f47837l0.f73222n0.f31017d.setVisibility(mo17330S1().getVisibility());
    }

    @Override // p671ha.InterfaceC18895e
    /* JADX INFO: renamed from: D0 */
    public final List<View> mo16018D0() {
        ArrayList arrayList = new ArrayList();
        AbstractC22264X4 abstractC22264X4 = this.f47837l0;
        if (abstractC22264X4 != null) {
            arrayList.add(abstractC22264X4.f73218j0);
            arrayList.add(this.f47837l0.f73220l0);
            arrayList.add(this.f47837l0.f73209a0);
            arrayList.add(this.f47837l0.f73210b0);
            arrayList.add(this.f47837l0.f73207Y);
            arrayList.add(this.f47837l0.f73211c0);
            arrayList.add(this.f47837l0.f73216h0);
            arrayList.add(this.f47837l0.f73223o0);
            arrayList.add(this.f47837l0.f73226r0);
            arrayList.add(this.f47837l0.f73224p0.f31017d);
            arrayList.add(this.f47837l0.f73222n0.f31017d);
        }
        return arrayList;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e, com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: D1 */
    public final void mo17326D1() {
        super.mo17326D1();
        getActivity();
        if (C19465u0.m25825g()) {
            C24870N.m30969a(this.f47837l0.f73226r0, new C0095a(this, 9));
        }
    }

    /* JADX INFO: renamed from: D2 */
    public final void m17364D2(boolean z10) {
        if (z10) {
            if (this.f47837l0.f73226r0.getVisibility() == 8) {
                int visibility = mo17330S1().getVisibility();
                this.f47837l0.f73226r0.setVisibility(visibility);
                this.f47837l0.f73227s0.setVisibility(visibility);
                if (visibility == 0) {
                    this.f47837l0.f73218j0.m16111c(this.f47853y0, this.f47854z0);
                } else {
                    this.f47837l0.f73218j0.m16111c(this.f47800A0, this.f47801B0);
                }
            }
        } else if (this.f47837l0.f73226r0.getVisibility() != 8) {
            this.f47837l0.f73226r0.setVisibility(8);
            this.f47837l0.f73227s0.setVisibility(8);
            this.f47837l0.f73218j0.m16111c(this.f47800A0, this.f47801B0);
        }
        m17365E2(z10);
    }

    /* JADX INFO: renamed from: E2 */
    public final void m17365E2(boolean z10) {
        if (!z10) {
            if (this.f47837l0.f73224p0.f31017d.getVisibility() != 8) {
                this.f47837l0.f73224p0.f31017d.setVisibility(8);
            }
        } else {
            if (this.f47837l0.f73224p0.f31017d.getVisibility() != 8 || C19465u0.m25824f()) {
                return;
            }
            this.f47837l0.f73224p0.f31017d.setVisibility(mo17330S1().getVisibility());
        }
    }

    /* JADX INFO: renamed from: F2 */
    public final void m17366F2(SongInfo.SongInfoPtr songInfoPtr) {
        boolean translation;
        boolean pronunciation;
        boolean z10;
        AbstractC13826i1 abstractC13826i1;
        PopupWindow popupWindow = this.f47838l1;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        if (songInfoPtr == null || songInfoPtr.get() == null || Locale.getDefault().getLanguage().equalsIgnoreCase(songInfoPtr.get().getLanguage())) {
            translation = false;
            pronunciation = false;
            z10 = false;
        } else {
            translation = songInfoPtr.get().setTranslation(this.f47840m1.getCurrentSystemLyricsLanguage());
            String strMatchToSystemLyricsScript = LocaleUtil.matchToSystemLyricsScript(songInfoPtr.get().getPronunciationLanguages());
            pronunciation = strMatchToSystemLyricsScript != null ? songInfoPtr.get().setPronunciation(strMatchToSystemLyricsScript) : false;
            z10 = translation || pronunciation;
        }
        ExtensionsKt.m19318x(this.f47840m1.getPronunciationAvailableLiveResult(), Boolean.valueOf(pronunciation));
        ExtensionsKt.m19318x(this.f47840m1.getTranslationAvailableLiveResult(), Boolean.valueOf(translation));
        C13655e1 c13655e1 = this.f48088a;
        c13655e1.f47682f0 = pronunciation;
        c13655e1.f47681e0 = translation;
        this.f47837l0.f73223o0.setVisibility(z10 ? 0 : 8);
        if (translation && pronunciation) {
            this.f47837l0.f73222n0.mo28762y0(R.string.bubble_tip_lyrics_translation_pronunciation_title);
            this.f47837l0.f73222n0.mo28761x0(R.string.bubble_tip_lyrics_translation_pronunciation_subtitle);
        } else if (translation) {
            this.f47837l0.f73222n0.mo28762y0(R.string.bubble_tip_lyrics_translation_title);
            this.f47837l0.f73222n0.mo28761x0(R.string.bubble_tip_lyrics_translation_subtitle);
        } else if (pronunciation) {
            this.f47837l0.f73222n0.mo28762y0(R.string.bubble_tip_lyrics_pronunciation_title);
            this.f47837l0.f73222n0.mo28761x0(R.string.bubble_tip_lyrics_pronunciation_subtitle);
        }
        m17363C2(z10);
        if (songInfoPtr == null || (abstractC13826i1 = this.f47841n0) == null) {
            return;
        }
        boolean z11 = z10 && m17383u2(songInfoPtr);
        if (abstractC13826i1.f48232d != z11) {
            abstractC13826i1.f48232d = z11;
            abstractC13826i1.f33741a.m13544d(0, abstractC13826i1.mo8627d(), AbstractC13826i1.f48230h);
        }
        AbstractC13826i1 abstractC13826i2 = this.f47841n0;
        boolean z12 = z10 && m17382t2(songInfoPtr);
        if (abstractC13826i2.f48233e != z12) {
            abstractC13826i2.f48233e = z12;
            abstractC13826i2.f33741a.m13544d(0, abstractC13826i2.mo8627d(), AbstractC13826i1.f48231i);
        }
        C15349f c15349f = this.f47825Z0;
        if (c15349f == null || c15349f.m19228b() == null) {
            return;
        }
        C15350g c15350gM19228b = this.f47825Z0.m19228b();
        boolean z13 = this.f47841n0.f48233e;
        c15350gM19228b.getClass();
        PlayActivityEventsReporter.getInstance().setIsPronunciationDisplayed(z13);
        C15350g c15350gM19228b2 = this.f47825Z0.m19228b();
        boolean z14 = this.f47841n0.f48232d;
        c15350gM19228b2.getClass();
        PlayActivityEventsReporter.getInstance().setIsTranslationDisplayed(z14);
    }

    /* JADX INFO: renamed from: G2 */
    public final void m17367G2(boolean z10) {
        ViewGroup.LayoutParams layoutParams = this.f47837l0.f73208Z.getLayoutParams();
        if (!(layoutParams instanceof ConstraintLayout.C8835b)) {
            Objects.toString(layoutParams);
            new Throwable().fillInStackTrace();
        } else {
            ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) layoutParams;
            c8835b.f30681i = z10 ? this.f47837l0.f73207Y.getId() : this.f47837l0.f73219k0.getId();
            this.f47837l0.f73208Z.setLayoutParams(c8835b);
        }
    }

    @Override // p671ha.InterfaceC18895e
    /* JADX INFO: renamed from: O */
    public final Map<View, String> mo16019O(PlayerMainFragment.EnumC13745l enumC13745l) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(this.f47837l0.f73213e0, enumC13745l.m17410g(PlayerMainFragment.EnumC13746m.COVER_ART_CONTAINER));
        arrayMap.put(this.f47837l0.f73221m0, enumC13745l.m17410g(PlayerMainFragment.EnumC13746m.COVER_ART_IMAGE));
        arrayMap.put(this.f47837l0.f73225q0, enumC13745l.m17410g(PlayerMainFragment.EnumC13746m.VIDEO_SURFACE));
        return arrayMap;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: P1 */
    public final C13592E0 getF47771s0() {
        return this.f47839m0;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: Q1 */
    public final Animator mo17328Q1(int i10) {
        ValueAnimator valueAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat;
        float[] fArr = {Float.NaN};
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        if ((parentFragment instanceof PlayerMainFragment) && !isHidden()) {
            View view = ((PlayerMainFragment) parentFragment).f47922d.f73402e0;
            if (view.getContext().getResources().getBoolean(R.bool.draws_under_system_bars)) {
                fArr[0] = view.getAlpha();
            }
        }
        ObjectAnimator objectAnimatorOfFloat2 = null;
        if (this.f47837l0.f73218j0.getBottomFadePositions() == null && Float.isNaN(fArr[0])) {
            valueAnimatorOfFloat = null;
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new C13717k(i10, fArr, parentFragment));
        }
        if (C19465u0.m25824f()) {
            objectAnimatorOfFloat = null;
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f47837l0.f73224p0.f31017d, (Property<View, Float>) View.ALPHA, i10 == 0 ? 1.0f : 0.0f);
        }
        if (!C19441i0.m25792d()) {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f47837l0.f73222n0.f31017d, (Property<View, Float>) View.ALPHA, i10 == 0 ? 1.0f : 0.0f);
        }
        VocalAttenuationControl vocalAttenuationControl = this.f47837l0.f73226r0;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(vocalAttenuationControl, (Property<VocalAttenuationControl, Float>) property, i10 == 0 ? 1.0f : 0.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f47837l0.f73223o0, (Property<ImageView, Float>) property, i10 != 0 ? 0.0f : 1.0f);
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

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: R1 */
    public final View mo17329R1() {
        AbstractC22264X4 abstractC22264X4 = this.f47837l0;
        if (abstractC22264X4 != null) {
            return this.f48089b.f47574a ? abstractC22264X4.f73217i0.f75218Y.f31017d : abstractC22264X4.f73217i0.f75227h0.f31017d;
        }
        return null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: S1 */
    public final View mo17330S1() {
        return this.f47837l0.f73217i0.f31017d;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: T1 */
    public final View mo17331T1() {
        return this.f47837l0.f73208Z;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: U1 */
    public final InterfaceC0873e<CollectionItemView> mo17332U1() {
        return this.f47824Y0;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: V1 */
    public final void mo17333V1(PlaybackFormat playbackFormat) {
        if (this.f47825Z0 == null || playbackFormat == null) {
            return;
        }
        playbackFormat.getCodecs();
        C15349f c15349f = this.f47825Z0;
        c15349f.getClass();
        String codecs = playbackFormat.getCodecs();
        if (codecs != null) {
            c15349f.m19227a().applyLyricsOffset(codecs.equalsIgnoreCase(AudioCodec.AUDIO_CODEC_EAC3_JOC));
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: W1 */
    public final boolean mo17334W1() {
        int height = this.f47837l0.f73206X.getHeight();
        if (height > 0) {
            float f10 = height;
            int iRound = Math.round(0.07f * f10);
            int top = height - this.f47837l0.f73207Y.getTop();
            float f11 = f10 * 0.2775f;
            int iRound2 = Math.round(f11) + top;
            float f12 = top / f10;
            this.f47837l0.f73218j0.m16112d(iRound, iRound2);
            AlphaGradientFrameLayout alphaGradientFrameLayout = this.f47837l0.f73218j0;
            alphaGradientFrameLayout.getClass();
            alphaGradientFrameLayout.f43365a = new int[]{0, -16777216};
            alphaGradientFrameLayout.f43373e = new float[]{0.0f, 1.0f};
            int i10 = alphaGradientFrameLayout.f43389n0 | 1;
            alphaGradientFrameLayout.f43389n0 = i10;
            if (i10 != 0) {
                alphaGradientFrameLayout.invalidate();
            }
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            int[] iArr = {-16777216, AppleMusicApplication.C10541a.m15193a().getColor(R.color.black_alpha_5), 0, 0};
            this.f47849u0 = iArr;
            float f13 = f12 + 0.2775f;
            float[] fArr = {0.0f, 0.24f / f13, 0.2775f / f13, 1.0f};
            this.f47850v0 = fArr;
            this.f47837l0.f73218j0.m16110b(iArr, fArr);
            this.f47851w0 = new int[]{-16777216, AppleMusicApplication.C10541a.m15193a().getColor(R.color.black_alpha_60), AppleMusicApplication.C10541a.m15193a().getColor(R.color.black_alpha_30), 0};
            this.f47852x0 = new float[]{0.0f, 0.3f, 0.6f, 1.0f};
            this.f47837l0.f73218j0.m16111c(this.f47853y0, this.f47854z0);
            Resources resources = AppleMusicApplication.C10541a.m15193a().getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.lyrics_text_padding_top);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.lyrics_text_padding_bottom);
            int iRound3 = Math.round(f10 * 0.08f) - dimensionPixelSize;
            int dimensionPixelSize3 = (resources.getDimensionPixelSize(R.dimen.lyrics_line_between_line_spacing) - dimensionPixelSize) - dimensionPixelSize2;
            int height2 = mo17330S1().getHeight() + Math.round(f11);
            C13730x c13730x = this.f47802C0;
            c13730x.f47897a = iRound3;
            c13730x.f47898b = dimensionPixelSize3;
            c13730x.f47899c = height2;
            int dimensionPixelSize4 = resources.getDimensionPixelSize(R.dimen.lyrics_static_top_margin);
            int dimensionPixelSize5 = resources.getDimensionPixelSize(R.dimen.lyrics_static_between_line_spacing);
            C13730x c13730x2 = this.f47803D0;
            c13730x2.f47897a = dimensionPixelSize4;
            c13730x2.f47898b = dimensionPixelSize5;
            c13730x2.f47899c = height2;
            this.f47837l0.f73212d0.m13457S();
        }
        return height > 0;
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: X1 */
    public final void mo17335X1(int i10) {
        SongInfo.SongInfoPtr songInfoPtr;
        C2806x mediaBrowser = getMediaBrowser();
        long currentPosition = mediaBrowser != null ? mediaBrowser.getCurrentPosition() : 0L;
        if (mediaBrowser != null) {
            Bundle bundleM4108g = mediaBrowser.m4108g();
            int i11 = bundleM4108g.getInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE, 3);
            boolean z10 = i11 == 0 || i11 == 1;
            SongInfo.SongInfoPtr songInfoPtr2 = this.f47831f1;
            boolean zM17319l = songInfoPtr2 != null ? C13658f1.m17319l(this.f48089b, songInfoPtr2.get(), this.f48018Z) : true;
            bundleM4108g.containsKey(MediaSessionConstants.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE);
            m17364D2(!zM17319l && z10);
            this.f48089b.f47573Z = z10;
        } else {
            this.f48089b.f47573Z = false;
        }
        this.f47837l0.mo28847r0(this.f48089b);
        boolean z11 = mediaBrowser != null && mediaBrowser.isPlaying();
        m17384v2(z11);
        if (i10 == 2) {
            this.f47841n0.mo17168J();
            return;
        }
        if (i10 != 3) {
            return;
        }
        if (z11) {
            this.f47841n0.mo17170L();
            if (this.f47837l0.f73226r0.getVisibility() != 8) {
                VocalAttenuationControl vocalAttenuationControl = this.f47837l0.f73226r0;
                vocalAttenuationControl.f43702M = false;
                InterfaceC4124r0 interfaceC4124r0 = vocalAttenuationControl.f43703Q;
                if (interfaceC4124r0 != null) {
                    C2460I.m3873a(interfaceC4124r0, "Audio playback resumed");
                }
                vocalAttenuationControl.f43703Q = null;
            }
            m17375n2();
            Collection<Integer> collection = this.f47808I0;
            if (collection != null && !collection.isEmpty()) {
                this.f47846r0.m13554h(new C13718l());
            }
            long jM17386y2 = m17386y2(i10);
            if (jM17386y2 >= 7000 && (this.f48088a.f47679c0 || (!this.f47833h1 && !m17370i2()))) {
                boolean z12 = this.f48088a.f47679c0;
                this.f47846r0.m13554h(new C13719m(jM17386y2, currentPosition));
            }
        } else {
            long j10 = currentPosition;
            this.f47841n0.mo17169K();
            if (this.f47837l0.f73226r0.getVisibility() != 8) {
                VocalAttenuationControl vocalAttenuationControl2 = this.f47837l0.f73226r0;
                vocalAttenuationControl2.f43702M = true;
                if (vocalAttenuationControl2.f43708e.f73981a0.getVisibility() == 0 && vocalAttenuationControl2.f43703Q == null) {
                    vocalAttenuationControl2.f43703Q = vocalAttenuationControl2.m16190p();
                }
            }
            this.f47808I0 = this.f47841n0.mo17197x();
            C13583A c13583a = this.f47844p0;
            c13583a.getClass();
            SparseArray<SortedSet<Integer>> sparseArray = new SparseArray<>();
            C0953M.m1677r(sparseArray, c13583a.f47118w);
            this.f47809J0 = sparseArray;
            C13583A c13583a2 = this.f47844p0;
            c13583a2.getClass();
            SparseArray<SortedSet<Integer>> sparseArray2 = new SparseArray<>();
            C0953M.m1677r(sparseArray2, c13583a2.f47119x);
            this.f47810K0 = sparseArray2;
            if (j10 == 0 && this.f48088a.f47679c0 && this.f47841n0.mo10768f(0) == 2 && (songInfoPtr = this.f47831f1) != null) {
                this.f47846r0.m13554h(new C13721o(this.f47825Z0.m19230d(songInfoPtr, this.f47826a1, this.f47827b1, this.f47828c1, this.f47829d1, this.f47830e1), j10));
            }
        }
        if (this.f48088a.f47679c0 && C13658f1.m17316i(this.f48090c)) {
            this.f48088a.f47679c0 = false;
            if (m17370i2()) {
                this.f47841n0.mo17196w();
            }
            this.f47846r0.m13554h(new C13771c0(this));
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: Y1 */
    public final void mo17368Y1(int i10, boolean z10) {
        super.mo17368Y1(i10, z10);
        if (i10 == 0 || z10 || isHidden() || !isResumed() || !m17446h1(3)) {
            return;
        }
        C13658f1.m17314g(getActivity(), PlayerMainFragment.EnumC13745l.LYRICS);
        if (this.f47837l0.f73223o0.getVisibility() != 8) {
            this.f47837l0.f73223o0.setVisibility(i10);
            if (!C19441i0.m25792d()) {
                this.f47837l0.f73222n0.f31017d.setVisibility(i10);
            }
        }
        if (this.f47837l0.f73226r0.getVisibility() != 8) {
            this.f47837l0.f73226r0.setVisibility(i10);
            this.f47837l0.f73227s0.setVisibility(i10);
            if (C19465u0.m25824f()) {
                return;
            }
            this.f47837l0.f73224p0.f31017d.setVisibility(i10);
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: Z1 */
    public final void mo17369Z1(int i10) {
        super.mo17369Z1(i10);
        if (!isHidden() && isResumed() && m17446h1(3)) {
            if (i10 != 0) {
                m17367G2(false);
                return;
            }
            m17359x2(getActivity());
            if (this.f47837l0.f73223o0.getVisibility() != 8) {
                this.f47837l0.f73223o0.setVisibility(i10);
                if (!C19441i0.m25792d() && C19441i0.m25793e() >= 2) {
                    this.f47837l0.f73222n0.f31017d.setVisibility(i10);
                }
            }
            if (this.f47837l0.f73226r0.getVisibility() != 8) {
                this.f47837l0.f73226r0.setVisibility(i10);
                this.f47837l0.f73227s0.setVisibility(i10);
                if (!C19465u0.m25824f()) {
                    this.f47837l0.f73224p0.f31017d.setVisibility(i10);
                }
            }
            m17367G2(true);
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
    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: b2 */
    public final void mo17337b2(C25746y c25746y, BaseContentItem baseContentItem, AbstractC13774e.c cVar) {
        BaseContentItem baseContentItem2;
        kotlin.Pair<SongInfo.SongInfoPtr, Exception> value;
        BaseContentItem baseContentItem3;
        super.mo17337b2(c25746y, baseContentItem, cVar);
        if (this.f47837l0 != null) {
            if (cVar.f48033a) {
                if (getActivity() != null) {
                    if (!m17378q2()) {
                        if (this.f47818S0 == null) {
                            RunnableC13773d0 runnableC13773d0 = new RunnableC13773d0(this);
                            this.f47818S0 = runnableC13773d0;
                            this.f48085V.postDelayed(runnableC13773d0, 500L);
                            return;
                        }
                        return;
                    }
                    RunnableC13773d0 runnableC13773d1 = this.f47818S0;
                    if (runnableC13773d1 != null) {
                        this.f48085V.removeCallbacks(runnableC13773d1);
                        this.f47818S0 = null;
                    }
                }
                this.f47837l0.mo28845p0(this.f48090c);
                this.f47837l0.f73210b0.setEnabled(this.f48090c != null);
                this.f47837l0.mo28844o0(baseContentItem);
                Bundle bundle = c25746y.f89108J;
                if (bundle != null) {
                    this.f47837l0.setArtistId(bundle.getString(MediaSessionConstants.METADATA_KEY_ARTIST_ID));
                }
            }
            boolean zEquals = LocaleUtil.getSystemLyricsLanguage().equals(this.f47840m1.getCurrentSystemLyricsLanguage());
            if (!zEquals) {
                this.f47840m1.setCurrentSystemLyricsLanguage(LocaleUtil.getSystemLyricsLanguage());
            }
            if ((!cVar.f48033a && !cVar.f48035c) || (baseContentItem2 = this.f48090c) == null || (zEquals && baseContentItem2.getId() != null && this.f48090c.getId().equals(this.f47840m1.getCurrentLyricsAdamId()))) {
                SongInfo.SongInfoPtr songInfoPtr = this.f47831f1;
                if (songInfoPtr != null && songInfoPtr.get() != null && (baseContentItem3 = this.f48090c) != null && baseContentItem3.getId() != null && this.f48090c.getId().equals(Long.toString(this.f47831f1.get().getAdamId())) && this.f48090c.getQueueId() != 0 && this.f48090c.getQueueId() != this.f47831f1.get().getQueueId()) {
                    this.f47831f1.get().setQueueId(this.f48090c.getQueueId());
                }
                if (this.f47837l0.f73212d0.getAdapter().mo8627d() == 0 && (value = this.f47840m1.getLyricsResult().getValue()) != null) {
                    SongInfo.SongInfoPtr first = value.getFirst();
                    value.getSecond();
                    m17385w2(first);
                }
            } else {
                m17362B2(null, this.f47804E0.f31041a == this.f47803D0);
                this.f47842n1.invoke();
            }
            this.f47837l0.m11694n();
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: f1 */
    public final void mo17341f1() {
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        C13658f1.m17318k(this.f47813N0);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    public final RecyclerView getRecyclerView() {
        return this.f47837l0.f73212d0;
    }

    /* JADX INFO: renamed from: i2 */
    public final boolean m17370i2() {
        int iM13400f1 = this.f47845q0.m13400f1();
        for (int iM13398e1 = this.f47845q0.m13398e1(); iM13398e1 <= iM13400f1; iM13398e1++) {
            if (this.f47841n0.mo10768f(iM13398e1) == 2) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j2 */
    public final boolean m17371j2() {
        if (!this.f47834i1) {
            return false;
        }
        this.f47834i1 = false;
        this.f48085V.sendMessageDelayed(this.f48085V.obtainMessage(R.id.message_show_lyrics_loading), AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        this.f47842n1.invoke();
        return true;
    }

    /* JADX INFO: renamed from: k2 */
    public final void m17372k2(boolean z10) {
        if (z10 || this.f47831f1 == null) {
            this.f47835j1 = true;
            return;
        }
        C3933e c3933eMo17347q1 = mo17347q1();
        boolean z11 = this.f48089b.f47573Z;
        C13332c.m16938i(c3933eMo17347q1, C3933e.m6041a("NowPlaying", c3933eMo17347q1.f13427d));
    }

    /* JADX INFO: renamed from: l2 */
    public final void m17373l2(SongInfo.SongInfoNative songInfoNative) {
        String str;
        Bundle arguments = getArguments();
        String str2 = C15495G.f52496o;
        boolean z10 = arguments.getBoolean(str2, false);
        arguments.remove(str2);
        String string = arguments.getString("ARGS_METRICS_METRICS_PAGE_ID");
        arguments.remove("ARGS_METRICS_METRICS_PAGE_ID");
        if (getActivity() instanceof MainActivity) {
            if (z10) {
                C3933e c3933eM17380r2 = m17380r2(songInfoNative);
                HashMap map = new HashMap();
                String str3 = c3933eM17380r2.f13427d;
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
                boolean z11 = this.f48089b.f47573Z;
                C13332c.m16936g(c3933eM17380r2, clickTargetType, clickActionType, "showLyrics", null, null, map, null, EnumC13331b.ACTION_CONTEXT_BUTTON, C3933e.m6041a("NowPlaying", string));
            }
            if (this.f47835j1) {
                this.f47835j1 = false;
                C3933e c3933eM17380r3 = m17380r2(songInfoNative);
                boolean z12 = this.f48089b.f47573Z;
                C13332c.m16938i(c3933eM17380r3, C3933e.m6041a("NowPlaying", c3933eM17380r3.f13427d));
            }
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: m1 */
    public final PlayerTransitionImageView mo17344m1() {
        AbstractC22264X4 abstractC22264X4 = this.f47837l0;
        if (abstractC22264X4 != null) {
            return abstractC22264X4.f73221m0;
        }
        return null;
    }

    /* JADX INFO: renamed from: m2 */
    public final void m17374m2() {
        if (m17378q2()) {
            this.f47817R0 = false;
            return;
        }
        if (this.f47816Q0 || this.f47815P0 || isStateSaved()) {
            isStateSaved();
            this.f47817R0 = true;
            return;
        }
        if (isHidden()) {
            return;
        }
        this.f47817R0 = false;
        Bundle bundle = new Bundle();
        bundle.putInt(C15495G.f52492k, R.string.no_lyrics_message);
        bundle.putInt(C15495G.f52493l, R.string.no_lyrics_sub_message);
        C13655e1 c13655e1 = this.f48088a;
        ActivityC9033t activity = getActivity();
        c13655e1.getClass();
        C13655e1.m17292K0(activity, bundle);
        C19441i0.m25803o(true);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: n1 */
    public final CustomMediaRouteButton mo17345n1() {
        AbstractC22264X4 abstractC22264X4 = this.f47837l0;
        if (abstractC22264X4 != null) {
            return abstractC22264X4.f73217i0.f75219Z;
        }
        return null;
    }

    /* JADX INFO: renamed from: n2 */
    public final void m17375n2() {
        this.f48085V.removeMessages(R.id.message_lyrics_process_events);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: o1 */
    public final View[] getF47971k0() {
        return this.f47813N0;
    }

    /* JADX INFO: renamed from: o2 */
    public final void m17376o2() {
        this.f48085V.removeMessages(R.id.message_show_lyrics_loading);
        this.f47837l0.f73211c0.setVisibility(8);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    public final void onBottomSheetSlide(float f10) {
        if (f10 <= 0.3f) {
            m17359x2(getActivity());
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e, com.apple.android.music.player.fragment.AbstractC13790m, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f48088a.f47680d0 = PlayerMainFragment.EnumC13745l.LYRICS;
        ActivityC9033t owner = getActivity();
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(PlayerLyricsViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f47840m1 = (PlayerLyricsViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        if (bundle != null) {
            this.f47817R0 = bundle.getBoolean(f47798o1, false);
        }
        C15349f c15349f = new C15349f();
        this.f47825Z0 = c15349f;
        c15349f.m19227a().suggestLineOffset(-500);
        this.f47824Y0 = new C13711e();
        this.f47826a1 = new C13712f();
        this.f47827b1 = new C13713g();
        this.f47828c1 = new C13720n();
        this.f47829d1 = new C13722p();
        this.f47830e1 = new C13724r();
        if (getResources().getBoolean(R.bool.isrtl)) {
            this.f47853y0 = new int[]{0, 0, -16777216};
            this.f47854z0 = new float[]{0.0f, 0.99f, 1.0f};
        } else {
            this.f47853y0 = new int[]{-16777216, 0, 0};
            this.f47854z0 = new float[]{0.0f, 0.01f, 1.0f};
        }
        this.f47800A0 = new int[]{-16777216, -16777216, -16777216};
        this.f47801B0 = new float[]{0.0f, 0.5f, 1.0f};
        this.f47811L0 = new SparseIntArray();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = 7;
        int i11 = 1;
        postponeEnterTransition(1L, TimeUnit.SECONDS);
        InterfaceC9131C owner = getViewLifecycleOwner();
        int i12 = 4;
        C4344A c4344a = new C4344A(this, i12);
        C19981l.m26525g(owner, "owner");
        this.f47842n1 = new C15533W0(new C19964F(), owner, 300L, c4344a);
        this.f47819T0 = true;
        this.f47806G0 = -1;
        this.f47807H0 = -1;
        C8880i c8880i = this.f47805F0;
        c8880i.m11717k(true);
        C13632V0 c13632v0 = new C13632V0(getContext(), this.f48088a, new ViewOnLongClickListenerC13725s());
        this.f47843o0 = c13632v0;
        this.f47841n0 = c13632v0;
        this.f47844p0 = new C13583A(getContext(), this.f47840m1.getLiveWordHighlightProperties(), getViewLifecycleOwner(), this.f48088a, new ViewOnLongClickListenerC13726t());
        getContext();
        C13729w c13729w = new C13729w(1);
        c13729w.f47896h0 = true;
        this.f47845q0 = c13729w;
        C13728v c13728v = new C13728v();
        this.f47847s0 = c13728v;
        C8881j<C13730x> c8881j = this.f47804E0;
        c13728v.f47895a = c8881j.f31041a;
        C13727u c13727u = new C13727u();
        this.f47846r0 = c13727u;
        PathInterpolator pathInterpolator = C15495G.f52490i;
        C20650y.f67077w = pathInterpolator;
        C20650y.f67078x = pathInterpolator;
        C20650y.f67079y = 25;
        c13727u.f33748e = 750L;
        c13727u.f67091s.put(R.id.lyrics_instrumental_root, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
        this.f47846r0.f67092t.put(R.id.lyrics_instrumental_root, Float.valueOf(1.0f));
        C13592E0 c13592e0 = new C13592E0(null, this.f48088a);
        this.f47839m0 = c13592e0;
        AbstractC22264X4 abstractC22264X4 = (AbstractC22264X4) C8878g.m11715d(layoutInflater, R.layout.fragment_player_lyrics_sheet, viewGroup, false, c13592e0);
        this.f47837l0 = abstractC22264X4;
        abstractC22264X4.f73221m0.setOnResourceAction(new C13707a());
        this.f47837l0.f73221m0.setOnLoadFailedAction(new C2190J(this, i12));
        this.f47837l0.mo28847r0(this.f48089b);
        this.f47837l0.mo28846q0(this.f48088a);
        this.f47837l0.f73212d0.setAdapter(this.f47841n0);
        this.f47837l0.f73212d0.setLayoutManager(this.f47845q0);
        this.f47837l0.f73212d0.setItemAnimator(this.f47846r0);
        this.f47837l0.f73212d0.m13472g(this.f47847s0);
        this.f47837l0.f73212d0.setHasFixedSize(true);
        this.f47837l0.f73210b0.setEnabled(this.f48090c != null);
        this.f47837l0.f73217i0.mo29053r0(Boolean.TRUE);
        this.f47837l0.f73226r0.setLifecycleOwner(getViewLifecycleOwner());
        C24870N.m30969a(this.f47837l0.f73217i0.f75227h0.f74913b0, new C13708b());
        if (!C19465u0.m25824f()) {
            C24870N.m30969a(this.f47837l0.f73226r0, new C7227G(this, i11));
        }
        if (!C19441i0.m25792d()) {
            C24870N.m30969a(this.f47837l0.f73223o0, new C7228H(this, i11));
        }
        Paint paint = new Paint(7);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        this.f47837l0.f73218j0.setCanvasLayerPaint(paint);
        AbstractC22264X4 abstractC22264X5 = this.f47837l0;
        this.f47813N0 = new View[]{abstractC22264X5.f73220l0, abstractC22264X5.f73209a0, abstractC22264X5.f73210b0, abstractC22264X5.f73217i0.f31017d, abstractC22264X5.f73216h0, abstractC22264X5.f73223o0, abstractC22264X5.f73226r0};
        Resources resources = getResources();
        this.f47837l0.f73217i0.f75223d0.setSelected(true);
        AbstractC22264X4 abstractC22264X6 = this.f47837l0;
        View[] viewArr = {abstractC22264X6.f73221m0, abstractC22264X6.f73225q0};
        for (int i13 = 0; i13 < 2; i13++) {
            View view = viewArr[i13];
            view.setClipToOutline(true);
            view.setOutlineProvider(new C13709c(resources));
        }
        getResources().getColor(R.color.player_vibrant_secondary);
        m17450w1();
        this.f47840m1.getLyricsResult().observe(getViewLifecycleOwner(), new InterfaceC9141K<kotlin.Pair<SongInfo.SongInfoPtr, Exception>>() { // from class: com.apple.android.music.player.fragment.PlayerLyricsViewFragment.14
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(kotlin.Pair<SongInfo.SongInfoPtr, Exception> pair) {
                String str = PlayerLyricsViewFragment.f47798o1;
                Objects.toString(pair);
                PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
                SongInfo.SongInfoPtr first = pair.getFirst();
                pair.getSecond();
                playerLyricsViewFragment.m17385w2(first);
            }
        });
        this.f47840m1.getLiveShareLyricsLifetime().observe(getViewLifecycleOwner(), new ConsumableEventObserver(new C5546M0(this, 11)));
        AbstractC22647t2 abstractC22647t2 = this.f47837l0.f73217i0;
        this.f48089b.addOnPropertyChangedCallback(new C13786k(this, abstractC22647t2.f75224e0, abstractC22647t2.f75229j0, abstractC22647t2.f75217X));
        c8881j.addOnPropertyChangedCallback(new C13669F(this));
        c8880i.addOnPropertyChangedCallback(new C13671G(this));
        this.f47822W0 = new ViewTreeObserverOnWindowFocusChangeListenerC13673H(this);
        this.f47837l0.f31017d.getViewTreeObserver().addOnWindowFocusChangeListener(this.f47822W0);
        this.f47837l0.f31017d.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC13677J(this));
        C13679K c13679k = new C13679K(this);
        this.f47823X0 = c13679k;
        this.f47843o0.f47524p = c13679k;
        C13583A c13583a = this.f47844p0;
        c13583a.getClass();
        c13583a.f47120y = c13679k;
        this.f47837l0.f73212d0.m13478j(new C13681L(this));
        C13683M c13683m = new C13683M(this);
        this.f47848t0 = c13683m;
        this.f47837l0.f73212d0.m13476i(c13683m);
        AbstractC23659p abstractC23659p = (AbstractC23659p) getEnterTransition();
        if (abstractC23659p != null) {
            abstractC23659p.m30017a(new C13685N(this));
        }
        AbstractC23659p abstractC23659p2 = (AbstractC23659p) getSharedElementEnterTransition();
        if (abstractC23659p2 != null) {
            abstractC23659p2.m30017a(new C13699O(this));
        }
        this.f47837l0.f73213e0.setOnClickListener(new ViewOnClickListenerC13700P(this));
        this.f48088a.f47675Y = new C13757Q(this);
        this.f47840m1.getLiveLyricsDeeplink().observe(getViewLifecycleOwner(), new ConsumableEventObserver(new C4347D(this, i10)));
        this.f47837l0.f73226r0.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC13759T(this));
        this.f47837l0.f73226r0.setOnTouchStateListener(new C13760U(this));
        this.f47837l0.f73226r0.setOnStateTransitionListener(new C13761V(this));
        this.f47837l0.f73226r0.setOnSliderChangedListener(new C13762W());
        this.f47837l0.f73227s0.setOnTouchListener(new ViewOnTouchListenerC13763X(this));
        this.f47837l0.f73224p0.f72853Y.setOnClickListener(new ViewOnClickListenerC13764Y(this));
        this.f47840m1.getTranslationOrPronunciationSelectedLiveResult().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.player.fragment.PlayerLyricsViewFragment.35
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                PlayerLyricsViewFragment.this.f47837l0.f73223o0.setSelected(bool.booleanValue());
            }
        });
        this.f47840m1.getTranslationSelectedLiveResult().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.player.fragment.PlayerLyricsViewFragment.36
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                boolean zBooleanValue;
                AbstractC13826i1 abstractC13826i1 = PlayerLyricsViewFragment.this.f47841n0;
                if (abstractC13826i1 != null && abstractC13826i1.f48232d != (zBooleanValue = bool.booleanValue())) {
                    abstractC13826i1.f48232d = zBooleanValue;
                    abstractC13826i1.f33741a.m13544d(0, abstractC13826i1.mo8627d(), AbstractC13826i1.f48230h);
                }
                PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
                if (playerLyricsViewFragment.f47831f1 != null) {
                    C15350g c15350gM19228b = playerLyricsViewFragment.f47825Z0.m19228b();
                    boolean zBooleanValue2 = bool.booleanValue();
                    c15350gM19228b.getClass();
                    PlayActivityEventsReporter.getInstance().setIsTranslationDisplayed(zBooleanValue2);
                    String str = PlayerLyricsViewFragment.f47798o1;
                    PlayerLyricsViewFragment playerLyricsViewFragment2 = PlayerLyricsViewFragment.this;
                    C13332c.m16936g(playerLyricsViewFragment2.m17380r2(playerLyricsViewFragment2.f47831f1.get()), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.TOGGLE, bool.booleanValue() ? "ShowTranslation" : "HideTranslation", null, null, null, null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null);
                }
            }
        });
        this.f47840m1.getPronunciationSelectedLiveResult().observe(getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.player.fragment.PlayerLyricsViewFragment.37
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(Boolean bool) {
                boolean zBooleanValue;
                AbstractC13826i1 abstractC13826i1 = PlayerLyricsViewFragment.this.f47841n0;
                if (abstractC13826i1 != null && abstractC13826i1.f48233e != (zBooleanValue = bool.booleanValue())) {
                    abstractC13826i1.f48233e = zBooleanValue;
                    abstractC13826i1.f33741a.m13544d(0, abstractC13826i1.mo8627d(), AbstractC13826i1.f48231i);
                }
                PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
                if (playerLyricsViewFragment.f47831f1 != null) {
                    C15350g c15350gM19228b = playerLyricsViewFragment.f47825Z0.m19228b();
                    boolean zBooleanValue2 = bool.booleanValue();
                    c15350gM19228b.getClass();
                    PlayActivityEventsReporter.getInstance().setIsPronunciationDisplayed(zBooleanValue2);
                    String str = PlayerLyricsViewFragment.f47798o1;
                    PlayerLyricsViewFragment playerLyricsViewFragment2 = PlayerLyricsViewFragment.this;
                    C13332c.m16936g(playerLyricsViewFragment2.m17380r2(playerLyricsViewFragment2.f47831f1.get()), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.TOGGLE, bool.booleanValue() ? "ShowPronunciation" : "HidePronunciation", null, null, null, null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null);
                }
            }
        });
        this.f47837l0.f73223o0.setOnClickListener(new ViewOnClickListenerC13765Z(this));
        this.f47837l0.f73222n0.f72853Y.setOnClickListener(new ViewOnClickListenerC13767a0(this));
        C9180n.m12819b(C19441i0.m25797i(), null, 3).observe(getViewLifecycleOwner(), new InterfaceC9141K<EnumC13614O>() { // from class: com.apple.android.music.player.fragment.PlayerLyricsViewFragment.40
            @Override // androidx.lifecycle.InterfaceC9141K
            public void onChanged(EnumC13614O selectedOption) {
                PlayerLyricsViewFragment playerLyricsViewFragment = PlayerLyricsViewFragment.this;
                if (playerLyricsViewFragment.f47841n0 == null || !playerLyricsViewFragment.f47840m1.getPronunciationAvailableLiveResult().getValue().booleanValue()) {
                    return;
                }
                AbstractC13826i1 abstractC13826i1 = PlayerLyricsViewFragment.this.f47841n0;
                abstractC13826i1.getClass();
                C19981l.m26525g(selectedOption, "selectedOption");
                abstractC13826i1.f33741a.m13544d(0, abstractC13826i1.mo8627d(), selectedOption);
            }
        });
        return this.f47837l0.f31017d;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroy() {
        super.onDestroy();
        C15349f c15349f = this.f47825Z0;
        SongInfoTimeProcessor songInfoTimeProcessor = c15349f.f51996b;
        if (songInfoTimeProcessor != null) {
            songInfoTimeProcessor.deallocate();
        }
        c15349f.f51996b = null;
        this.f47825Z0 = null;
        this.f47826a1 = null;
        this.f47827b1 = null;
        this.f47828c1 = null;
        this.f47829d1 = null;
        this.f47830e1 = null;
        this.f47831f1 = null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        AbstractC22264X4 abstractC22264X4;
        super.onDestroyView();
        C13683M c13683m = this.f47848t0;
        if (c13683m != null && (abstractC22264X4 = this.f47837l0) != null) {
            abstractC22264X4.f73212d0.m13481k0(c13683m);
            this.f47848t0 = null;
        }
        if (this.f47822W0 != null) {
            this.f47837l0.f31017d.getViewTreeObserver().removeOnWindowFocusChangeListener(this.f47822W0);
        }
        this.f47811L0.clear();
        this.f47840m1.getLyricsResult().removeObservers(getViewLifecycleOwner());
        this.f47840m1.getLiveShareLyricsLifetime().removeObservers(getViewLifecycleOwner());
        this.f47840m1.getLiveLyricsDeeplink().removeObservers(getViewLifecycleOwner());
        this.f47840m1.getTranslationSelectedLiveResult().removeObservers(getViewLifecycleOwner());
        this.f47840m1.getPronunciationSelectedLiveResult().removeObservers(getViewLifecycleOwner());
        this.f47840m1.getTranslationOrPronunciationSelectedLiveResult().removeObservers(getViewLifecycleOwner());
        C9180n.m12819b(C19441i0.m25797i(), null, 3).removeObservers(getViewLifecycleOwner());
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e, com.apple.android.music.player.fragment.AbstractC13790m, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onHiddenChanged(boolean z10) {
        super.onHiddenChanged(z10);
        if (!z10) {
            this.f47819T0 = true;
        }
        if (m17446h1(3)) {
            this.f47805F0.m11717k(!z10);
        }
        m17384v2(!z10);
        boolean zM17371j2 = m17371j2();
        if (!z10 && m17446h1(3)) {
            m17372k2(zM17371j2);
        }
        this.f47837l0.f73212d0.setNestedScrollingEnabled(!z10);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onPause() {
        super.onPause();
        m17375n2();
        m17384v2(false);
        if (m17446h1(3)) {
            this.f47805F0.m11717k(false);
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        m17384v2(true);
        this.f47819T0 = true;
        if (m17446h1(3)) {
            this.f47805F0.m11717k(true);
        }
        if (this.f47817R0 && !this.f47815P0 && !this.f47816Q0) {
            this.f48085V.post(new RunnableC13710d());
            return;
        }
        boolean zM17371j2 = m17371j2();
        if (isHidden()) {
            return;
        }
        if (m17446h1(3)) {
            m17372k2(zM17371j2);
        }
        m17433O1();
        m17432N1(0, new int[0]);
        C13638Y0 c13638y0 = this.f48089b;
        if (c13638y0 == null || c13638y0.f47577d != 1) {
            return;
        }
        mo17336a2();
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(f47798o1, this.f47817R0);
    }

    /* JADX INFO: renamed from: p2 */
    public final Bundle m17377p2(View view) {
        Bundle bundle = new Bundle();
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        if ((parentFragment instanceof PlayerMainFragment) && view != null) {
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            PlayerMainFragment playerMainFragment = (PlayerMainFragment) parentFragment;
            AbstractC22298Z4 abstractC22298Z4 = playerMainFragment.f47922d;
            (abstractC22298Z4 != null ? abstractC22298Z4.f73404g0 : null).offsetDescendantRectToMyCoords(view, rect);
            playerMainFragment.getClass();
            int i10 = rect.top;
            int i11 = rect.left;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(rect.right - i11, rect.bottom - i10, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.translate(-i11, -i10);
            playerMainFragment.f47922d.f73395X.draw(canvas);
            if (bitmapCreateBitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                bundle.putByteArray(C15495G.f52503v, byteArrayOutputStream.toByteArray());
            }
        }
        return bundle;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: q1 */
    public final C3933e mo17347q1() {
        SongInfo.SongInfoPtr songInfoPtr = this.f47831f1;
        return songInfoPtr != null ? m17380r2(songInfoPtr.get()) : new C3933e("", "", null, new C3930b());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX INFO: renamed from: q2 */
    public final boolean m17378q2() {
        boolean z10;
        if (getActivity() != null) {
            C18715d c18715dM24829d = C18715d.m24829d();
            Context context = getContext();
            c18715dM24829d.getClass();
            boolean zM24828c = C18715d.m24828c(context);
            if (zM24828c) {
                z10 = false;
            } else {
                ?? r10 = this.f48090c;
                if (r10 != 0 ? r10.hasOfflineLyrics() : false) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (C13658f1.m17316i(this.f48090c) && (z10 || zM24828c)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e, com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: r1 */
    public final SparseArray<Runnable> mo17379r1(Message message) {
        SparseArray<Runnable> sparseArrayMo17379r1 = super.mo17379r1(message);
        sparseArrayMo17379r1.put(R.id.message_lyrics_process_events, new RunnableC13714h());
        sparseArrayMo17379r1.put(R.id.message_show_lyrics_loading, new RunnableC13715i());
        sparseArrayMo17379r1.put(R.id.message_initialize_possible_lyrics_share, new RunnableC13716j());
        return sparseArrayMo17379r1;
    }

    /* JADX INFO: renamed from: r2 */
    public final C3933e m17380r2(SongInfo.SongInfoNative songInfoNative) {
        String str;
        boolean z10 = true;
        boolean zM17319l = songInfoNative != null ? C13658f1.m17319l(this.f48089b, songInfoNative, this.f48018Z) : true;
        int iM25790b = C19441i0.m25790b();
        if (iM25790b != 2 && (iM25790b != 1 || !C19465u0.m25825g())) {
            z10 = false;
        }
        if (zM17319l) {
            str = "LyricsStatic";
        } else {
            str = (songInfoNative.getAvailableTiming() == EnumC0910a.Word && z10) ? "LyricsSyllable" : "LyricsTimeSync";
        }
        InterfaceC19679e interfaceC19679eM5693j = C3671p.m5693j(getActivity());
        InterfaceC3945q c3930b = interfaceC19679eM5693j instanceof InterfaceC3945q ? (InterfaceC3945q) interfaceC19679eM5693j : null;
        if (c3930b == null) {
            c3930b = new C3930b();
        }
        return new C3933e(str, songInfoNative != null ? songInfoNative.getLanguage() : LocaleUtil.getSystemLyricsLanguage(), Boolean.valueOf(zM17319l), c3930b);
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: s1 */
    public final CustomTextView mo17348s1() {
        return this.f47837l0.f73214f0;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m17381s2() {
        this.f48085V.removeMessages(R.id.message_initialize_possible_lyrics_share);
        this.f47820U0 = false;
        LinkedList linkedList = this.f47821V0;
        while (!linkedList.isEmpty()) {
            ((Runnable) linkedList.poll()).run();
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: t1 */
    public final CustomTextView mo17349t1() {
        return this.f47837l0.f73215g0;
    }

    /* JADX INFO: renamed from: t2 */
    public final boolean m17382t2(SongInfo.SongInfoPtr songInfoPtr) {
        return (songInfoPtr != null && songInfoPtr.get() != null && LocaleUtil.matchToSystemLyricsScript(songInfoPtr.get().getPronunciationLanguages()) != null) && this.f47840m1.getPronunciationSelectedLiveResult().getValue().booleanValue();
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: u1 */
    public final TextureView mo17350u1() {
        AbstractC22264X4 abstractC22264X4 = this.f47837l0;
        if (abstractC22264X4 == null || !this.f48093f) {
            return null;
        }
        return abstractC22264X4.f73225q0;
    }

    /* JADX INFO: renamed from: u2 */
    public final boolean m17383u2(SongInfo.SongInfoPtr songInfoPtr) {
        return (songInfoPtr != null && songInfoPtr.get() != null && songInfoPtr.get().hasTranslation(this.f47840m1.getCurrentSystemLyricsLanguage())) && this.f47840m1.getTranslationSelectedLiveResult().getValue().booleanValue();
    }

    /* JADX INFO: renamed from: v2 */
    public final void m17384v2(boolean z10) {
        C13638Y0 c13638y0;
        if (!z10 || ((c13638y0 = this.f48089b) != null && c13638y0.f47577d == 1)) {
            C13606L0.m17223R(getActivity(), z10);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r1v17, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r3v26, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX INFO: renamed from: w2 */
    public final void m17385w2(SongInfo.SongInfoPtr songInfoPtr) {
        long j10;
        boolean zHasCustomLyrics;
        C13605L c13605l;
        boolean z10;
        long j11;
        long currentPosition;
        Bundle bundle;
        ?? r10 = this.f48090c;
        if (r10 != 0) {
            zHasCustomLyrics = r10.hasCustomLyrics();
            try {
                j10 = Long.parseLong(this.f48090c.getId());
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
            this.f47812M0 = true;
            this.f47811L0.clear();
            C15349f c15349f = this.f47825Z0;
            if (c15349f != null) {
                c15349f.m19227a().suggestLineOffset(-500);
            }
            this.f47846r0.f33748e = 750L;
            C13730x c13730x = this.f47803D0;
            C8881j<C13730x> c8881j = this.f47804E0;
            if (songInfoPtr != null && songInfoPtr.get() != null) {
                songInfoPtr.get().getAdamId();
                Objects.toString(songInfoPtr.get().getAvailableTiming());
                if (this.f47831f1 == songInfoPtr) {
                    return;
                }
                this.f47831f1 = songInfoPtr;
                boolean zM17319l = C13658f1.m17319l(this.f48089b, songInfoPtr.get(), this.f48018Z);
                if (!zM17319l) {
                    c13730x = this.f47802C0;
                }
                if (c13730x != c8881j.f31041a) {
                    c8881j.f31041a = c13730x;
                    c8881j.notifyChange();
                }
                m17375n2();
                m17387z2(false);
                long queueId = this.f48090c.getQueueId();
                if (queueId != 0 && queueId != this.f47831f1.get().getQueueId()) {
                    this.f47831f1.get().setQueueId(queueId);
                }
                m17362B2(this.f47831f1, zM17319l);
                C2806x mediaBrowser = getMediaBrowser();
                int i10 = mediaBrowser != null ? mediaBrowser.m4108g().getInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_VOCAL_ATTENUATION_STATE, 3) : 3;
                boolean z12 = i10 == 0 || i10 == 1;
                m17364D2(!zM17319l && z12);
                this.f48089b.f47573Z = z12;
                m17366F2(this.f47831f1);
                if (mediaBrowser != null) {
                    long jM17386y2 = m17386y2(mediaBrowser.getPlaybackState());
                    if (jM17386y2 >= 7000) {
                        this.f47841n0.mo17174P(new LinkedList(), (int) jM17386y2, new Pair(AbstractC13826i1.a.PLAYBACK_POSITION, Long.valueOf(mediaBrowser.getCurrentPosition())));
                    }
                }
                this.f47806G0 = -1;
                this.f47807H0 = -1;
                m17361A2(false);
                m17373l2(this.f47831f1.get());
                return;
            }
            ?? r11 = this.f48090c;
            if (r11 == 0 || !r11.hasCustomLyrics()) {
                m17375n2();
                m17362B2(null, c8881j.f31041a == c13730x);
                m17387z2(true);
                m17364D2(false);
                m17366F2(null);
                m17374m2();
                this.f47806G0 = -1;
                this.f47807H0 = -1;
                m17361A2(false);
                m17373l2(null);
                return;
            }
            m17387z2(false);
            String strCustomLyrics = this.f48090c.customLyrics();
            this.f47837l0.f73212d0.getRecycledViewPool().mo13608a();
            RecyclerView.AbstractC9405f adapter = this.f47837l0.f73212d0.getAdapter();
            if (adapter instanceof C13605L) {
                c13605l = (C13605L) adapter;
                z10 = c13605l.mo8627d() > 0;
                j11 = c13605l.f47244g;
            } else {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                c13605l = new C13605L(AppleMusicApplication.C10541a.m15193a());
                this.f47837l0.f73212d0.setAdapter(c13605l);
                boolean z13 = this.f47841n0.mo17199z() != null;
                long adamId2 = z13 ? this.f47841n0.mo17199z().get().getAdamId() : -1L;
                if (this.f47841n0.mo17199z() != null && this.f47841n0.mo17199z().get() != null && !C13658f1.m17319l(this.f48089b, this.f47841n0.mo17199z().get(), this.f48018Z)) {
                    z11 = false;
                }
                long j12 = adamId2;
                z10 = z13;
                j11 = j12;
            }
            c13605l.f47242e = strCustomLyrics != null ? strCustomLyrics.replace('\r', '\n') : "";
            c13605l.f47243f = "";
            c13605l.f47244g = j10;
            c13605l.m13533g();
            m17376o2();
            if (!isHidden() && m17446h1(3) && !this.f47814O0 && z10) {
                C2806x mediaBrowser2 = getMediaBrowser();
                if (mediaBrowser2 != null) {
                    C25744w c25744wMo4100c = mediaBrowser2.mo4100c();
                    currentPosition = (c25744wMo4100c == null || (bundle = c25744wMo4100c.f88928d.f89108J) == null || j11 != bundle.getLong(MediaSessionConstants.METADATA_KEY_MEDIA_ID)) ? mediaBrowser2.getCurrentPosition() : this.f48090c.getPlaybackDuration();
                } else {
                    currentPosition = 0;
                }
                this.f47825Z0.m19228b().m19232a(currentPosition, z11);
            }
            m17364D2(false);
            m17366F2(null);
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: x1 */
    public final boolean mo17351x1() {
        ActivityC9033t activity = getActivity();
        return (activity instanceof PlayerActivity) && ((PlayerActivity) activity).findViewById(R.id.bottom_navigation_root_flat) != null;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e, com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: y1 */
    public final void mo17352y1(int i10) {
        super.mo17352y1(i10);
        if (isResumed() && !isHidden()) {
            this.f47805F0.m11717k(false);
            m17359x2(getActivity());
        }
        m17384v2(false);
    }

    /* JADX INFO: renamed from: y2 */
    public final long m17386y2(int i10) {
        C2806x mediaBrowser = getMediaBrowser();
        if (this.f47831f1 == null || this.f47825Z0 == null || mediaBrowser == null || this.f48085V.hasMessages(R.id.message_lyrics_process_events) || !mediaBrowser.isPlaying()) {
            return -1L;
        }
        long currentPosition = mediaBrowser.getCurrentPosition();
        Formatter formatter = C15506L0.f52528a;
        Objects.toString(this.f47831f1.get() != null ? Long.valueOf(this.f47831f1.get().getAdamId()) : this.f48090c.getId());
        long jM19229c = mediaBrowser.m4108g().containsKey(MediaSessionConstants.EXTRA_IS_REMOTE_PLAYBACK) ? this.f47825Z0.m19229c(this.f47831f1, currentPosition, this.f47826a1, this.f47827b1, this.f47828c1, this.f47829d1, this.f47830e1) : this.f47825Z0.m19230d(this.f47831f1, this.f47826a1, this.f47827b1, this.f47828c1, this.f47829d1, this.f47830e1);
        if (jM19229c > 0) {
            this.f48085V.sendMessageDelayed(this.f48085V.obtainMessage(R.id.message_lyrics_process_events), jM19229c);
        }
        return jM19229c;
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e, com.apple.android.music.player.fragment.AbstractC13790m
    /* JADX INFO: renamed from: z1 */
    public final void mo17353z1(int i10) {
        super.mo17353z1(i10);
        this.f47819T0 = true;
        if (isResumed() && !isHidden()) {
            this.f47805F0.m11717k(true);
        }
        m17384v2(true);
        boolean zM17371j2 = m17371j2();
        if (!isResumed() || isHidden()) {
            return;
        }
        m17372k2(zM17371j2);
    }

    /* JADX INFO: renamed from: z2 */
    public final void m17387z2(boolean z10) {
        if (!z10) {
            this.f47837l0.f73216h0.setVisibility(8);
        } else {
            m17376o2();
            this.f47837l0.f73216h0.setVisibility(0);
        }
    }

    @Override // com.apple.android.music.player.fragment.AbstractC13774e
    /* JADX INFO: renamed from: c2 */
    public final void mo17338c2(AbstractC25712M abstractC25712M) {
    }
}
