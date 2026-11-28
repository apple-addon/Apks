package com.apple.android.music.player;

import ai.C8544u;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.provider.Settings;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Pair;
import android.util.Property;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.C8878g;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC11026u;
import com.apple.android.music.common.fragment.C11890h;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.library3.C12955V;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.fragment.C13679K;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.player.viewmodel.C13898a;
import com.apple.android.music.player.viewmodel.ConsumableEventObserver;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.ttml.C15353j;
import com.apple.android.music.ttml.javanative.model.LyricsAgent;
import com.apple.android.music.ttml.javanative.model.LyricsAgentVector;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.LyricsWord;
import com.apple.android.music.ttml.javanative.model.LyricsWordVector;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.C15506L0;
import com.apple.android.music.utils.C15509M0;
import com.apple.android.music.utils.C15566i1;
import com.apple.android.music.utils.C15588t0;
import com.google.android.exoplayer2.C16311C;
import com.google.android.flexbox.FlexboxLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.Unit;
import kotlin.jvm.internal.C19961C;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p024B2.C0226f;
import p032Ba.C0305b;
import p035Bd.C0354c;
import p047C3.C0532k;
import p086Dk.EnumC0910a;
import p089E1.C0953M;
import p108F.C1201b;
import p128Fj.C1471t;
import p149Gj.C1708A;
import p149Gj.C1710a;
import p150H.C1787a;
import p212K.C2996b0;
import p281N7.C3926b;
import p281N7.C3928d;
import p281N7.InterfaceC3927c;
import p293O.C4189X0;
import p338Q2.AbstractC4721b;
import p338Q2.C4722c;
import p338Q2.C4723d;
import p338Q2.C4724e;
import p345Q9.C4771o;
import p377S.C5553Q;
import p389Sb.C6121p5;
import p424U5.C6626J;
import p432Ud.C6755c;
import p477X.C7539b;
import p486X9.InterpolatorC7751a;
import p758m2.C20565g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p829q8.AbstractC21913C9;
import p829q8.AbstractC21947E9;
import p829q8.AbstractC21981G9;
import p829q8.AbstractC22015I9;
import p829q8.AbstractC22049K9;
import p829q8.AbstractC22320a9;
import p829q8.AbstractC22464i9;
import p829q8.AbstractC22535m9;
import p829q8.AbstractC22569o9;
import p829q8.AbstractC22671u9;
import p829q8.AbstractC22705w9;
import p829q8.AbstractC22739y9;
import p837qi.C22829a;
import p907v2.C23636b;
import p943x2.C24864H;

/* JADX INFO: renamed from: com.apple.android.music.player.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13583A extends AbstractC13826i1<a> {

    /* JADX INFO: renamed from: i0 */
    public static final PathInterpolator f47067i0 = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);

    /* JADX INFO: renamed from: j0 */
    public static final Set<Character.UnicodeBlock> f47068j0;

    /* JADX INFO: renamed from: k0 */
    public static final Set<Character.UnicodeBlock> f47069k0;

    /* JADX INFO: renamed from: l0 */
    public static final Set<Character.UnicodeBlock> f47070l0;

    /* JADX INFO: renamed from: A */
    public boolean f47071A;

    /* JADX INFO: renamed from: B */
    public boolean f47072B;

    /* JADX INFO: renamed from: C */
    public final float f47073C;

    /* JADX INFO: renamed from: D */
    public final float f47074D;

    /* JADX INFO: renamed from: E */
    public int f47075E;

    /* JADX INFO: renamed from: F */
    public int f47076F;

    /* JADX INFO: renamed from: G */
    public long f47077G;

    /* JADX INFO: renamed from: H */
    public final int f47078H;

    /* JADX INFO: renamed from: I */
    public final int f47079I;

    /* JADX INFO: renamed from: J */
    public final float f47080J;

    /* JADX INFO: renamed from: K */
    public CharSequence f47081K;

    /* JADX INFO: renamed from: L */
    public AnimatorSet f47082L;

    /* JADX INFO: renamed from: M */
    public ValueAnimator f47083M;

    /* JADX INFO: renamed from: N */
    public ValueAnimator f47084N;

    /* JADX INFO: renamed from: O */
    public final int[] f47085O;

    /* JADX INFO: renamed from: P */
    public final int[] f47086P;

    /* JADX INFO: renamed from: Q */
    public final int[] f47087Q;

    /* JADX INFO: renamed from: R */
    public final int[] f47088R;

    /* JADX INFO: renamed from: S */
    public int f47089S;

    /* JADX INFO: renamed from: T */
    public int f47090T;

    /* JADX INFO: renamed from: U */
    public int f47091U;

    /* JADX INFO: renamed from: V */
    public int f47092V;

    /* JADX INFO: renamed from: W */
    public int f47093W;

    /* JADX INFO: renamed from: X */
    public final int[] f47094X;

    /* JADX INFO: renamed from: Y */
    public final int[] f47095Y;

    /* JADX INFO: renamed from: Z */
    public final int[] f47096Z;

    /* JADX INFO: renamed from: a0 */
    public final int[] f47097a0;

    /* JADX INFO: renamed from: b0 */
    public final float f47098b0;

    /* JADX INFO: renamed from: c0 */
    public boolean f47099c0;

    /* JADX INFO: renamed from: d0 */
    public SparseArray<PlayerLyricsViewModel.C13892a> f47100d0;

    /* JADX INFO: renamed from: e0 */
    public int f47101e0;

    /* JADX INFO: renamed from: f0 */
    public final AbstractC21981G9 f47102f0;

    /* JADX INFO: renamed from: g0 */
    public final AbstractC21947E9 f47103g0;

    /* JADX INFO: renamed from: h0 */
    public final AbstractC22739y9 f47104h0;

    /* JADX INFO: renamed from: j */
    public final AbstractC9138H<C13898a<PlayerLyricsViewModel.C13896e>> f47105j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC9131C f47106k;

    /* JADX INFO: renamed from: l */
    public final C13655e1 f47107l;

    /* JADX INFO: renamed from: m */
    public final PlayerLyricsViewFragment.ViewOnLongClickListenerC13726t f47108m;

    /* JADX INFO: renamed from: n */
    public final LayoutInflater f47109n;

    /* JADX INFO: renamed from: o */
    public SongInfo.SongInfoPtr f47110o;

    /* JADX INFO: renamed from: p */
    public C15353j f47111p;

    /* JADX INFO: renamed from: q */
    public final LinkedHashSet f47112q;

    /* JADX INFO: renamed from: r */
    public final TreeSet<Integer> f47113r;

    /* JADX INFO: renamed from: s */
    public final TreeSet<Integer> f47114s;

    /* JADX INFO: renamed from: t */
    public final LinkedHashSet f47115t;

    /* JADX INFO: renamed from: u */
    public Integer f47116u;

    /* JADX INFO: renamed from: v */
    public boolean f47117v;

    /* JADX INFO: renamed from: w */
    public final SparseArray<SortedSet<Integer>> f47118w;

    /* JADX INFO: renamed from: x */
    public final SparseArray<SortedSet<Integer>> f47119x;

    /* JADX INFO: renamed from: y */
    public C13679K f47120y;

    /* JADX INFO: renamed from: z */
    public final ViewOnClickListenerC11026u f47121z;

    /* JADX INFO: renamed from: com.apple.android.music.player.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC13826i1.b {

        /* JADX INFO: renamed from: A */
        public String f47122A;

        /* JADX INFO: renamed from: B */
        public Animator f47123B;

        /* JADX INFO: renamed from: C */
        public Animator f47124C;

        /* JADX INFO: renamed from: D */
        public boolean f47125D;

        /* JADX INFO: renamed from: E */
        public boolean f47126E;

        /* JADX INFO: renamed from: F */
        public RunnableC13901x f47127F;

        /* JADX INFO: renamed from: G */
        public ArrayMap<Integer, PlayerLyricsViewModel.C13896e> f47128G;

        /* JADX INFO: renamed from: H */
        public ArrayMap<Integer, PlayerLyricsViewModel.C13896e> f47129H;

        /* JADX INFO: renamed from: I */
        public ArrayMap<Integer, PlayerLyricsViewModel.C13896e> f47130I;

        /* JADX INFO: renamed from: J */
        public ArrayMap<Integer, PlayerLyricsViewModel.C13896e> f47131J;

        /* JADX INFO: renamed from: K */
        public ConsumableEventObserver<PlayerLyricsViewModel.C13896e> f47132K;

        /* JADX INFO: renamed from: L */
        public ConsumableEventObserver<PlayerLyricsViewModel.C13896e> f47133L;

        /* JADX INFO: renamed from: M */
        public int f47134M;

        /* JADX INFO: renamed from: N */
        public Integer f47135N;

        /* JADX INFO: renamed from: z */
        public String f47136z;

        public a() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f47137a;

        static {
            int[] iArr = new int[LyricsAgent.LyricsAgentNative.EnumC15355b.values().length];
            try {
                iArr[LyricsAgent.LyricsAgentNative.EnumC15355b.Person.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LyricsAgent.LyricsAgentNative.EnumC15355b.Other.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f47137a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ PlayerLyricsViewModel.C13896e f47138a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ TimeAnimator f47139b;

        public c(PlayerLyricsViewModel.C13896e c13896e, TimeAnimator timeAnimator) {
            this.f47138a = c13896e;
            this.f47139b = timeAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            this.f47138a.f48416p.remove(animation);
            TimeAnimator timeAnimator = this.f47139b;
            if (timeAnimator != null) {
                timeAnimator.cancel();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            C19981l.m26525g(animation, "animation");
            this.f47138a.f48416p.add(animation);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ PlayerLyricsViewModel.C13896e f47145a;

        public e(PlayerLyricsViewModel.C13896e c13896e) {
            this.f47145a = c13896e;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            this.f47145a.f48415o = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            C19981l.m26525g(animation, "animation");
            this.f47145a.f48415o = animation;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public Float f47146a;

        /* JADX INFO: renamed from: b */
        public Integer f47147b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ CustomTextView f47148c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C13821h f47149d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f47150e;

        public f(CustomTextView customTextView, C13821h c13821h, int i10) {
            this.f47148c = customTextView;
            this.f47149d = c13821h;
            this.f47150e = i10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            C19981l.m26525g(animation, "animation");
            Float f10 = this.f47146a;
            CustomTextView customTextView = this.f47148c;
            if (f10 == null) {
                this.f47146a = Float.valueOf(customTextView.getScaleX());
            }
            if (this.f47147b == null) {
                this.f47147b = Integer.valueOf(Color.alpha(customTextView.getShadowColor()));
            }
            Float f11 = this.f47146a;
            C19981l.m26522d(f11);
            Integer num = this.f47147b;
            C19981l.m26522d(num);
            this.f47149d.invoke(f11, num, Float.valueOf(1 - animation.getAnimatedFraction()), Integer.valueOf(this.f47150e));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ValueAnimator f47151a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ CustomTextView f47152b;

        public g(ValueAnimator valueAnimator, CustomTextView customTextView) {
            this.f47151a = valueAnimator;
            this.f47152b = customTextView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            this.f47152b.resetPivot();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            C19981l.m26525g(animation, "animation");
            this.f47151a.cancel();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ CustomTextView f47153a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C13583A f47154b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ PlayerLyricsViewModel.C13896e f47155c;

        /* JADX INFO: renamed from: com.apple.android.music.player.A$h$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ PlayerLyricsViewModel.C13896e f47156a;

            public a(PlayerLyricsViewModel.C13896e c13896e) {
                this.f47156a = c13896e;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                C19981l.m26525g(animation, "animation");
                this.f47156a.f48416p.remove(animation);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                C19981l.m26525g(animation, "animation");
                this.f47156a.f48416p.add(animation);
            }
        }

        public h(CustomTextView customTextView, C13583A c13583a, PlayerLyricsViewModel.C13896e c13896e) {
            this.f47153a = customTextView;
            this.f47154b = c13583a;
            this.f47155c = c13896e;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            C3926b c3926bM17153f0;
            C19981l.m26525g(animation, "animation");
            CustomTextView customTextView = this.f47153a;
            float translationY = customTextView.getTranslationY();
            C13583A c13583a = this.f47154b;
            if (translationY == c13583a.f47080J) {
                return;
            }
            PlayerLyricsViewModel.C13896e c13896e = this.f47155c;
            if (c13896e.f48417q || (c3926bM17153f0 = C13583A.m17153f0(customTextView.getTranslationY(), c13583a.f47080J, customTextView)) == null) {
                return;
            }
            c3926bM17153f0.addListener(new a(c13896e));
            c3926bM17153f0.start();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f47157a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f47158b;

        public i(boolean z10, boolean z11) {
            this.f47157a = z10;
            this.f47158b = z11;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            int i18;
            int paddingLeft;
            int i19;
            int paddingRight;
            int i20;
            view.removeOnLayoutChangeListener(this);
            int height = view.getHeight();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            int i21 = height - (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            int paddingTop = ((i21 - (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0)) - view.getPaddingTop()) - view.getPaddingBottom();
            boolean z10 = this.f47157a;
            boolean z11 = this.f47158b;
            if (z10) {
                if (z11) {
                    int width = view.getWidth();
                    ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                    i19 = width - (marginLayoutParams3 != null ? marginLayoutParams3.rightMargin : 0);
                    paddingRight = view.getPaddingRight();
                    i20 = i19 - paddingRight;
                } else {
                    ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                    i18 = marginLayoutParams4 != null ? marginLayoutParams4.leftMargin : 0;
                    paddingLeft = view.getPaddingLeft();
                    i20 = paddingLeft + i18;
                }
            } else if (z11) {
                ViewGroup.LayoutParams layoutParams5 = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                i18 = marginLayoutParams5 != null ? marginLayoutParams5.leftMargin : 0;
                paddingLeft = view.getPaddingLeft();
                i20 = paddingLeft + i18;
            } else {
                int width2 = view.getWidth();
                ViewGroup.LayoutParams layoutParams6 = view.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
                i19 = width2 - (marginLayoutParams6 != null ? marginLayoutParams6.rightMargin : 0);
                paddingRight = view.getPaddingRight();
                i20 = i19 - paddingRight;
            }
            view.setPivotX(i20);
            ViewGroup.LayoutParams layoutParams7 = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
            view.setPivotY((paddingTop / 2.0f) + view.getPaddingTop() + (marginLayoutParams7 != null ? marginLayoutParams7.topMargin : 0));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final ArgbEvaluator f47159a = new ArgbEvaluator();

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f47160b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f47161c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ImageView f47162d;

        public j(int i10, int i11, ImageView imageView) {
            this.f47160b = i10;
            this.f47161c = i11;
            this.f47162d = imageView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            C19981l.m26525g(animation, "animation");
            Object animatedValue = animation.getAnimatedValue();
            C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            Object objEvaluate = this.f47159a.evaluate(((Float) animatedValue).floatValue(), Integer.valueOf(this.f47160b), Integer.valueOf(this.f47161c));
            C19981l.m26523e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
            this.f47162d.setImageTintList(ColorStateList.valueOf(((Integer) objEvaluate).intValue()));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends AnimatorListenerAdapter {
        public k() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            C13583A.this.f47083M = null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends AnimatorListenerAdapter {
        public l() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animation) {
            C19981l.m26525g(animation, "animation");
            C13679K c13679k = C13583A.this.f47120y;
            if (c13679k != null) {
                PlayerLyricsViewFragment playerLyricsViewFragment = c13679k.f47733a;
                if (playerLyricsViewFragment.f47841n0.mo17162B()) {
                    return;
                }
                PlayerLyricsViewFragment.m17354d2(playerLyricsViewFragment, -500);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            C19981l.m26525g(animation, "animation");
            C13679K c13679k = C13583A.this.f47120y;
            if (c13679k != null) {
                PlayerLyricsViewFragment.m17354d2(c13679k.f47733a, -1300);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends AnimatorListenerAdapter {
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animation) {
            C19981l.m26525g(animation, "animation");
            ((ObjectAnimator) animation).setValues(PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 1.2f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 1.2f, 1.0f));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final ArgbEvaluator f47165a = new ArgbEvaluator();

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f47166b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f47167c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ImageView f47168d;

        public n(int i10, int i11, ImageView imageView) {
            this.f47166b = i10;
            this.f47167c = i11;
            this.f47168d = imageView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            C19981l.m26525g(animation, "animation");
            Object animatedValue = animation.getAnimatedValue();
            C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            Object objEvaluate = this.f47165a.evaluate(((Float) animatedValue).floatValue(), Integer.valueOf(this.f47166b), Integer.valueOf(this.f47167c));
            C19981l.m26523e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
            this.f47168d.setImageTintList(ColorStateList.valueOf(((Integer) objEvaluate).intValue()));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$o */
    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final ArgbEvaluator f47169a = new ArgbEvaluator();

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int[] f47170b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ArrayList f47171c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C13583A f47172d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int[] f47173e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ FullWidthAlphaGradientFlexboxLayout.C12077a f47174f;

        public o(int[] iArr, ArrayList arrayList, C13583A c13583a, int[] iArr2, FullWidthAlphaGradientFlexboxLayout.C12077a c12077a) {
            this.f47170b = iArr;
            this.f47171c = arrayList;
            this.f47172d = c13583a;
            this.f47173e = iArr2;
            this.f47174f = c12077a;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            C19981l.m26525g(animation, "animation");
            Object animatedValue = animation.getAnimatedValue();
            C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            ArgbEvaluator argbEvaluator = this.f47169a;
            ArrayList arrayList = this.f47171c;
            int i10 = 0;
            Object objEvaluate = argbEvaluator.evaluate(fFloatValue, Integer.valueOf(this.f47170b[((Number) arrayList.get(0)).intValue()]), Integer.valueOf(this.f47172d.f47086P[0]));
            C19981l.m26523e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objEvaluate).intValue();
            int size = arrayList.size();
            while (true) {
                int[] iArr = this.f47173e;
                if (i10 >= size) {
                    FullWidthAlphaGradientFlexboxLayout.C12077a c12077a = this.f47174f;
                    c12077a.m16140b(iArr, c12077a.f43534h, null);
                    return;
                } else {
                    iArr[((Number) arrayList.get(i10)).intValue()] = iIntValue;
                    i10++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$p */
    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ a f47175a;

        public p(a aVar) {
            this.f47175a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            a aVar = this.f47175a;
            aVar.f47123B = null;
            RunnableC13901x runnableC13901x = aVar.f47127F;
            if (runnableC13901x != null) {
                runnableC13901x.run();
            }
            aVar.f47127F = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            C19981l.m26525g(animation, "animation");
            this.f47175a.f47123B = animation;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$q */
    /* JADX INFO: compiled from: MusicApp */
    public static final class q implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final ArgbEvaluator f47176a = new ArgbEvaluator();

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int[] f47178c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ List<Integer> f47179d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ PlayerLyricsViewModel.C13896e f47180e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ List<ViewDataBinding> f47181f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ AbstractC22569o9 f47182g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ boolean f47183h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int[] f47184j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ List<Integer> f47185k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ a f47186l;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ boolean f47187x;

        /* JADX WARN: Multi-variable type inference failed */
        public q(int[] iArr, List<Integer> list, PlayerLyricsViewModel.C13896e c13896e, List<? extends ViewDataBinding> list2, AbstractC22569o9 abstractC22569o9, boolean z10, int[] iArr2, List<Integer> list3, a aVar, boolean z11) {
            this.f47178c = iArr;
            this.f47179d = list;
            this.f47180e = c13896e;
            this.f47181f = list2;
            this.f47182g = abstractC22569o9;
            this.f47183h = z10;
            this.f47184j = iArr2;
            this.f47185k = list3;
            this.f47186l = aVar;
            this.f47187x = z11;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            List<Integer> list;
            C19981l.m26525g(animation, "animation");
            Object animatedValue = animation.getAnimatedValue();
            C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            ArgbEvaluator argbEvaluator = this.f47176a;
            C13583A c13583a = C13583A.this;
            Object objEvaluate = argbEvaluator.evaluate(fFloatValue, Integer.valueOf(c13583a.f47086P[0]), Integer.valueOf(c13583a.f47085O[0]));
            C19981l.m26523e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objEvaluate).intValue();
            C13597H c13597h = new C13597H(iIntValue, 0);
            int[] iArr = this.f47178c;
            c13597h.invoke(iArr, this.f47179d);
            AbstractC22569o9 abstractC22569o9 = this.f47182g;
            FullWidthAlphaGradientFlexboxLayout karaokeLineFlexbox = abstractC22569o9.f74837Y;
            C19981l.m26524f(karaokeLineFlexbox, "karaokeLineFlexbox");
            int[] iArr2 = new int[4];
            for (int i10 = 0; i10 < 4; i10++) {
                iArr2[i10] = iIntValue;
            }
            FullWidthAlphaGradientFlexboxLayout.EnumC12078b enumC12078b = FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP;
            PlayerLyricsViewModel.C13896e c13896e = this.f47180e;
            C13583A.this.m17180X(c13896e, this.f47181f, karaokeLineFlexbox, iArr2, iArr, this.f47183h, enumC12078b);
            int[] iArr3 = this.f47184j;
            if (iArr3 == null || (list = this.f47185k) == null) {
                return;
            }
            c13597h.invoke(iArr3, list);
            ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap = this.f47186l.f47130I;
            PlayerLyricsViewModel.C13896e c13896e2 = arrayMap != null ? arrayMap.get(Integer.valueOf(c13896e.f48404d)) : null;
            List<? extends ViewDataBinding> listM17155i0 = C13583A.m17155i0(c13896e2, false);
            FullWidthAlphaGradientFlexboxLayout karaokeLineFlexbox2 = abstractC22569o9.f74837Y;
            C19981l.m26524f(karaokeLineFlexbox2, "karaokeLineFlexbox");
            int[] iArr4 = new int[4];
            for (int i11 = 0; i11 < 4; i11++) {
                iArr4[i11] = iIntValue;
            }
            C13583A.this.m17180X(c13896e2, listM17155i0, karaokeLineFlexbox2, iArr4, this.f47184j, this.f47187x, FullWidthAlphaGradientFlexboxLayout.EnumC12078b.BOTTOM);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$r */
    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ a f47188a;

        public r(a aVar) {
            this.f47188a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            a aVar = this.f47188a;
            aVar.f47123B = null;
            aVar.f47125D = false;
            RunnableC13901x runnableC13901x = aVar.f47127F;
            if (runnableC13901x != null) {
                runnableC13901x.run();
            }
            aVar.f47127F = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            C19981l.m26525g(animation, "animation");
            a aVar = this.f47188a;
            aVar.f47123B = animation;
            aVar.f47125D = true;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$s */
    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ConstraintLayout f47189a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ViewDataBinding f47190b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C13583A f47191c;

        public s(ConstraintLayout constraintLayout, ViewDataBinding viewDataBinding, C13583A c13583a) {
            this.f47189a = constraintLayout;
            this.f47190b = viewDataBinding;
            this.f47191c = c13583a;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            ConstraintLayout constraintLayout = this.f47189a;
            constraintLayout.setScaleX(1.0f);
            constraintLayout.setScaleY(1.0f);
            constraintLayout.setAlpha(1.0f);
            AbstractC22535m9 abstractC22535m9 = (AbstractC22535m9) this.f47190b;
            ImageView[] imageViewArr = {abstractC22535m9.f74667X, abstractC22535m9.f74668Y, abstractC22535m9.f74669Z};
            int i10 = this.f47191c.f47079I;
            for (int i11 = 0; i11 < 3; i11++) {
                ImageView imageView = imageViewArr[i11];
                C19981l.m26522d(imageView);
                imageView.setAlpha(1.0f);
                imageView.setImageTintList(ColorStateList.valueOf(i10));
            }
        }
    }

    static {
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS;
        Character.UnicodeBlock unicodeBlock2 = Character.UnicodeBlock.HIRAGANA;
        Character.UnicodeBlock unicodeBlock3 = Character.UnicodeBlock.KATAKANA;
        f47068j0 = C10075n.m14383q0(new Character.UnicodeBlock[]{unicodeBlock, unicodeBlock2, unicodeBlock3});
        Character.UnicodeBlock unicodeBlock4 = Character.UnicodeBlock.THAI;
        Character.UnicodeBlock unicodeBlock5 = Character.UnicodeBlock.ARABIC;
        Character.UnicodeBlock unicodeBlock6 = Character.UnicodeBlock.ARABIC_SUPPLEMENT;
        Character.UnicodeBlock unicodeBlock7 = Character.UnicodeBlock.ARABIC_EXTENDED_A;
        Character.UnicodeBlock unicodeBlock8 = Character.UnicodeBlock.ARABIC_PRESENTATION_FORMS_A;
        Character.UnicodeBlock unicodeBlock9 = Character.UnicodeBlock.ARABIC_PRESENTATION_FORMS_B;
        Character.UnicodeBlock unicodeBlock10 = Character.UnicodeBlock.DEVANAGARI;
        f47069k0 = C10075n.m14383q0(new Character.UnicodeBlock[]{unicodeBlock, unicodeBlock2, unicodeBlock3, unicodeBlock4, unicodeBlock5, unicodeBlock6, unicodeBlock7, unicodeBlock8, unicodeBlock9, unicodeBlock10, Character.UnicodeBlock.HANGUL_SYLLABLES, Character.UnicodeBlock.HANGUL_JAMO, Character.UnicodeBlock.HANGUL_COMPATIBILITY_JAMO});
        f47070l0 = C10075n.m14383q0(new Character.UnicodeBlock[]{unicodeBlock5, unicodeBlock6, unicodeBlock7, unicodeBlock8, unicodeBlock9, unicodeBlock10});
    }

    public C13583A(Context context, AbstractC9138H wordHighlightNotifier, InterfaceC9131C viewLifecycleOwner, C13655e1 controller, PlayerLyricsViewFragment.ViewOnLongClickListenerC13726t viewOnLongClickListenerC13726t) {
        int i10 = 1;
        C19981l.m26525g(context, "context");
        C19981l.m26525g(wordHighlightNotifier, "wordHighlightNotifier");
        C19981l.m26525g(viewLifecycleOwner, "viewLifecycleOwner");
        C19981l.m26525g(controller, "controller");
        this.f47105j = wordHighlightNotifier;
        this.f47106k = viewLifecycleOwner;
        this.f47107l = controller;
        this.f47108m = viewOnLongClickListenerC13726t;
        this.f47112q = new LinkedHashSet();
        this.f47113r = new TreeSet<>();
        this.f47114s = new TreeSet<>();
        this.f47115t = new LinkedHashSet();
        this.f47118w = new SparseArray<>();
        this.f47119x = new SparseArray<>();
        this.f47075E = -1;
        this.f47076F = -1;
        this.f47089S = -1;
        this.f47090T = -1;
        this.f47091U = -1;
        this.f47092V = -1;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f47109n = layoutInflaterFrom;
        this.f47102f0 = (AbstractC21981G9) C8878g.m11715d(layoutInflaterFrom, R.layout.lyrics_word_karaoke, null, false, C8878g.f31039b);
        this.f47103g0 = (AbstractC21947E9) C8878g.m11715d(layoutInflaterFrom, R.layout.lyrics_word_karaoke_bg, null, false, C8878g.f31039b);
        this.f47104h0 = (AbstractC22739y9) C8878g.m11715d(layoutInflaterFrom, R.layout.lyrics_pronunciation_vertical_group, null, false, C8878g.f31039b);
        m13539u(true);
        Resources resources = context.getResources();
        ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
        this.f47073C = resources.getFloat(R.dimen.lyrics_line_scale_highlight);
        this.f47074D = context.getResources().getFloat(R.dimen.lyrics_line_scale_normal);
        this.f47078H = context.getColor(R.color.player_vibrant_primary);
        this.f47079I = context.getColor(R.color.player_vibrant_tertiary);
        this.f47080J = context.getResources().getDimension(R.dimen.lyrics_karaoke_syllable_lift);
        int color = context.getColor(R.color.player_vibrant_primary);
        int color2 = context.getColor(R.color.player_vibrant_tertiary);
        int[] iArr = new int[4];
        for (int i11 = 0; i11 < 4; i11++) {
            iArr[i11] = color;
        }
        this.f47085O = iArr;
        int[] iArr2 = new int[4];
        for (int i12 = 0; i12 < 4; i12++) {
            iArr2[i12] = color2;
        }
        this.f47086P = iArr2;
        this.f47087Q = new int[]{color, color, color2, color2};
        this.f47088R = new int[]{color2, color2, color, color};
        int color3 = context.getColor(R.color.player_vibrant_35);
        int color4 = context.getColor(R.color.player_vibrant_tertiary);
        int[] iArr3 = new int[4];
        for (int i13 = 0; i13 < 4; i13++) {
            iArr3[i13] = color3;
        }
        this.f47094X = iArr3;
        int[] iArr4 = new int[4];
        for (int i14 = 0; i14 < 4; i14++) {
            iArr4[i14] = color4;
        }
        this.f47095Y = iArr4;
        this.f47096Z = new int[]{color3, color3, color4, color4};
        this.f47097a0 = new int[]{color4, color4, color3, color3};
        this.f47098b0 = context.getResources().getDimension(R.dimen.lyrics_karaoke_gradient_feather_width);
        this.f47121z = new ViewOnClickListenerC11026u(this, i10);
    }

    /* JADX INFO: renamed from: T */
    public static final void m17150T(C13583A c13583a, int i10, AbstractC22569o9 abstractC22569o9) {
        PlayerLyricsViewModel.C13892a c13892a;
        PlayerLyricsViewModel.C13892a c13892a2;
        PlayerLyricsViewModel.C13892a c13892a3;
        LyricsAgent.LyricsAgentNative.EnumC15355b enumC15355b = null;
        boolean z10 = false;
        if (c13583a.f47090T <= 0) {
            SparseArray<PlayerLyricsViewModel.C13892a> sparseArray = c13583a.f47100d0;
            boolean z11 = ((sparseArray == null || (c13892a3 = sparseArray.get(i10)) == null) ? null : c13892a3.f48396b) == LyricsAgent.LyricsAgentNative.EnumC15355b.Person;
            if (!c13583a.m17187g0() || (z11 && c13583a.f47101e0 <= 1)) {
                c13583a.f47090T = abstractC22569o9.f74837Y.getWidth();
            }
        }
        if (c13583a.f47091U <= 0) {
            FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout = abstractC22569o9.f74837Y;
            boolean z12 = fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 0 && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 0;
            FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout2 = abstractC22569o9.f74837Y;
            boolean z13 = fullWidthAlphaGradientFlexboxLayout2.getFlexDirection() == 1 && fullWidthAlphaGradientFlexboxLayout2.getJustifyContent() == 1;
            SparseArray<PlayerLyricsViewModel.C13892a> sparseArray2 = c13583a.f47100d0;
            LyricsAgent.LyricsAgentNative.EnumC15355b enumC15355b2 = (sparseArray2 == null || (c13892a2 = sparseArray2.get(i10)) == null) ? null : c13892a2.f48396b;
            LyricsAgent.LyricsAgentNative.EnumC15355b enumC15355b3 = LyricsAgent.LyricsAgentNative.EnumC15355b.Person;
            boolean z14 = enumC15355b2 != enumC15355b3;
            boolean z15 = enumC15355b2 == enumC15355b3 && c13583a.f47101e0 > 1;
            if ((z12 || z13) && c13583a.m17187g0() && (z14 || z15)) {
                c13583a.f47091U = fullWidthAlphaGradientFlexboxLayout2.getWidth();
            }
        }
        if (c13583a.f47092V <= 0) {
            FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout3 = abstractC22569o9.f74837Y;
            boolean z16 = fullWidthAlphaGradientFlexboxLayout3.getFlexDirection() == 0 && fullWidthAlphaGradientFlexboxLayout3.getJustifyContent() == 1;
            FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout4 = abstractC22569o9.f74837Y;
            boolean z17 = fullWidthAlphaGradientFlexboxLayout4.getFlexDirection() == 1 && fullWidthAlphaGradientFlexboxLayout4.getJustifyContent() == 0;
            SparseArray<PlayerLyricsViewModel.C13892a> sparseArray3 = c13583a.f47100d0;
            if (sparseArray3 != null && (c13892a = sparseArray3.get(i10)) != null) {
                enumC15355b = c13892a.f48396b;
            }
            LyricsAgent.LyricsAgentNative.EnumC15355b enumC15355b4 = LyricsAgent.LyricsAgentNative.EnumC15355b.Person;
            boolean z18 = enumC15355b != enumC15355b4;
            if (enumC15355b == enumC15355b4 && c13583a.f47101e0 > 1) {
                z10 = true;
            }
            if ((z16 || z17) && c13583a.m17187g0()) {
                if (z18 || z10) {
                    c13583a.f47092V = fullWidthAlphaGradientFlexboxLayout4.getWidth();
                }
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public static final void m17151U(C13583A c13583a, FlexboxLayout flexboxLayout, boolean z10) {
        c13583a.getClass();
        flexboxLayout.setPivotY(flexboxLayout.getHeight());
        int justifyContent = flexboxLayout.getJustifyContent();
        if (justifyContent == 0) {
            flexboxLayout.setPivotX(z10 ? flexboxLayout.getWidth() : 0.0f);
            return;
        }
        if (justifyContent == 1) {
            flexboxLayout.setPivotX(z10 ? 0.0f : flexboxLayout.getWidth());
        } else if (z10) {
            flexboxLayout.setPivotX(flexboxLayout.getWidth());
        } else {
            flexboxLayout.setPivotX(0.0f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d0 */
    public static float m17152d0(float f10, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, FullWidthAlphaGradientFlexboxLayout.C12077a c12077a, PlayerLyricsViewModel.C13896e c13896e, ViewDataBinding viewDataBinding, boolean z10) {
        boolean z11;
        float f11;
        Set<Character.UnicodeBlock> set = C15509M0.f52533e;
        if (C15509M0.a.m19370a(c13896e.f48403c, f47068j0) && !z10) {
            return 0.0f;
        }
        C15588t0 c15588t0 = (C15588t0) c13896e.f48414n.get(viewDataBinding);
        if (c15588t0 != null) {
            int iIntValue = ((Number) c15588t0.f52818a).intValue();
            View childAt = fullWidthAlphaGradientFlexboxLayout.getChildAt(iIntValue);
            if (iIntValue != c12077a.f43530d) {
                z11 = false;
            } else {
                ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                if (viewGroup == null || m17160r0(viewGroup, m17161w0(viewDataBinding))) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
        } else {
            z11 = false;
        }
        boolean z12 = viewDataBinding.f31017d.getParent() instanceof FlexboxLayout;
        boolean z13 = c13896e.f48407g <= 2;
        boolean z14 = (c13896e.f48412l == null || c13896e.f48413m) ? false : true;
        boolean z15 = c13896e.f48403c.length() <= 2;
        if (z12 && z14 && z11) {
            return f10 * 1.0f;
        }
        if (z14) {
            if (z15) {
                return f10 * 0.25f;
            }
            f11 = 0.12f;
        } else {
            if (z11) {
                return f10 * 1.0f;
            }
            if (!z13) {
                return f10 * 0.25f;
            }
            f11 = 0.5f;
        }
        return f10 * f11;
    }

    /* JADX INFO: renamed from: f0 */
    public static C3926b m17153f0(float f10, float f11, final View... viewArr) {
        if (viewArr == null || viewArr.length == 0) {
            return null;
        }
        final C4722c c4722c = new C4722c(f10);
        C4724e c4724e = new C4724e(f11);
        c4724e.m7020a(0.93f);
        c4724e.m7021b(25.0f);
        C4723d c4723d = new C4723d(c4722c);
        c4723d.f15823a = 0.0f;
        c4723d.f15839s = c4724e;
        c4723d.m7012b(new AbstractC4721b.j() { // from class: com.apple.android.music.player.q
            @Override // p338Q2.AbstractC4721b.j
            /* JADX INFO: renamed from: a */
            public final void mo7017a(AbstractC4721b abstractC4721b, float f12, float f13) {
                for (View view : viewArr) {
                    if (view != null) {
                        view.setTranslationY(c4722c.f15838a);
                    }
                }
            }
        });
        return new C3926b(c4723d, "KARAOKE_WORD_LIFT_TAG");
    }

    /* JADX INFO: renamed from: h0 */
    public static int m17154h0(ArrayMap arrayMap, SparseArray sparseArray, int i10, boolean z10) {
        if (arrayMap == null) {
            return -1;
        }
        int size = arrayMap.size() - 1;
        SortedSet sortedSet = (SortedSet) sparseArray.get(i10);
        if (sortedSet == null) {
            if (z10) {
                return -1;
            }
        } else {
            if (!sortedSet.isEmpty()) {
                int iIndexOfKey = arrayMap.indexOfKey((Integer) sortedSet.last());
                if (iIndexOfKey < 0) {
                    return -1;
                }
                String str = ((PlayerLyricsViewModel.C13896e) arrayMap.valueAt(iIndexOfKey)).f48403c;
                return iIndexOfKey;
            }
            if (z10) {
                return -1;
            }
        }
        return size;
    }

    /* JADX INFO: renamed from: i0 */
    public static List m17155i0(PlayerLyricsViewModel.C13896e c13896e, boolean z10) {
        C10085x c10085x = C10085x.f36819a;
        if (c13896e != null) {
            ViewDataBinding viewDataBinding = !z10 ? c13896e.f48409i : c13896e.f48410j;
            if (viewDataBinding != null) {
                return C0354c.m568l(viewDataBinding);
            }
            ArrayList arrayList = c13896e.f48411k;
            if (arrayList != null) {
                return arrayList;
            }
        }
        return c10085x;
    }

    /* JADX INFO: renamed from: l0 */
    public static float[] m17156l0(boolean z10) {
        return !z10 ? new float[]{0.0f, 1.0f, 1.0f, 1.0f} : new float[]{0.0f, 0.0f, 0.0f, 1.0f};
    }

    /* JADX INFO: renamed from: m0 */
    public static float[] m17157m0(float f10, float f11, boolean z10) {
        if (z10) {
            float f12 = f10 < 0.0f ? 0.0f : f10;
            if (f12 > 1.0f) {
                f12 = 1.0f;
            }
            float f13 = f10 + f11;
            if (f13 < 0.0f) {
                f13 = 0.0f;
            }
            if (f13 > 1.0f) {
                f13 = 1.0f;
            }
            return new float[]{0.0f, f12, f13, 1.0f};
        }
        float f14 = f10 - f11;
        if (f14 < 0.0f) {
            f14 = 0.0f;
        }
        if (f14 > 1.0f) {
            f14 = 1.0f;
        }
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        return new float[]{0.0f, f14, f10, 1.0f};
    }

    /* JADX INFO: renamed from: n0 */
    public static float[] m17158n0(boolean z10) {
        return !z10 ? new float[]{0.0f, 0.0f, 0.0f, 1.0f} : new float[]{0.0f, 1.0f, 1.0f, 1.0f};
    }

    /* JADX INFO: renamed from: q0 */
    public static boolean m17159q0() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return Settings.Global.getFloat(AppleMusicApplication.C10541a.m15193a().getContentResolver(), "transition_animation_scale", 1.0f) == 0.0f && Settings.Global.getFloat(AppleMusicApplication.C10541a.m15193a().getContentResolver(), "window_animation_scale", 1.0f) == 0.0f;
    }

    /* JADX INFO: renamed from: r0 */
    public static boolean m17160r0(ViewGroup viewGroup, CustomTextView customTextView) {
        boolean zM17160r0;
        if (customTextView != null) {
            if (!(viewGroup instanceof LinearLayout)) {
                viewGroup.getClass();
            } else if (((LinearLayout) viewGroup).getOrientation() == 0) {
                View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
                if (childAt instanceof ViewGroup) {
                    return m17160r0((ViewGroup) childAt, customTextView);
                }
                if (childAt == customTextView) {
                    return true;
                }
            }
            int i10 = 0;
            while (true) {
                if (!(i10 < viewGroup.getChildCount())) {
                    break;
                }
                int i11 = i10 + 1;
                View childAt2 = viewGroup.getChildAt(i10);
                if (childAt2 == null) {
                    throw new IndexOutOfBoundsException();
                }
                if (childAt2 instanceof ViewGroup) {
                    zM17160r0 = m17160r0((ViewGroup) childAt2, customTextView);
                } else {
                    zM17160r0 = childAt2 == customTextView;
                }
                if (zM17160r0) {
                    return true;
                }
                i10 = i11;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w0 */
    public static CustomTextView m17161w0(ViewDataBinding viewDataBinding) {
        if (viewDataBinding instanceof AbstractC21981G9) {
            CustomTextView customTextView = ((AbstractC21981G9) viewDataBinding).f71722X;
            C19981l.m26522d(customTextView);
            return customTextView;
        }
        if (viewDataBinding instanceof AbstractC21947E9) {
            CustomTextView customTextView2 = ((AbstractC21947E9) viewDataBinding).f71577X;
            C19981l.m26522d(customTextView2);
            return customTextView2;
        }
        if (viewDataBinding instanceof AbstractC22049K9) {
            CustomTextView customTextView3 = ((AbstractC22049K9) viewDataBinding).f72054X;
            C19981l.m26522d(customTextView3);
            return customTextView3;
        }
        C19981l.m26523e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordPronunciationBgBinding");
        CustomTextView customTextView4 = ((AbstractC22015I9) viewDataBinding).f71868X;
        C19981l.m26522d(customTextView4);
        return customTextView4;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: B */
    public final boolean mo17162B() {
        return this.f47099c0;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: D */
    public final boolean mo17163D() {
        return this.f47072B;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: F */
    public final int mo17164F(int i10, boolean z10) {
        int i11 = this.f47076F;
        if (i11 != -1 && i10 >= i11) {
            return z10 ? i10 - 1 : i10 + 1;
        }
        return i10;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: G */
    public final void mo17165G(RecyclerView.AbstractC9399D abstractC9399D) {
        LyricsLine.LyricsLinePtr lyricsLinePtrM19235a;
        if (abstractC9399D instanceof a) {
            a aVar = (a) abstractC9399D;
            ViewDataBinding viewDataBinding = aVar.f48236u;
            if (!(viewDataBinding instanceof AbstractC22535m9) || this.f47111p == null) {
                if (viewDataBinding instanceof AbstractC22569o9) {
                    int iMo17164F = mo17164F(abstractC9399D.m13515d(), true);
                    if (!m17191p0(iMo17164F)) {
                        m17182Z(aVar, iMo17164F);
                        return;
                    } else {
                        if (aVar.f47123B != null) {
                            return;
                        }
                        ((AbstractC22569o9) viewDataBinding).mo29008p0(Boolean.FALSE);
                        m17194u0(aVar, iMo17164F);
                        return;
                    }
                }
                return;
            }
            AbstractC22535m9 abstractC22535m9 = (AbstractC22535m9) viewDataBinding;
            ArrayList arrayListM14392v = C10076o.m14392v(abstractC22535m9.f74667X, abstractC22535m9.f74668Y, abstractC22535m9.f74669Z);
            C15353j c15353j = this.f47111p;
            LyricsLine.LyricsLineNative lyricsLineNative = (c15353j == null || (lyricsLinePtrM19235a = c15353j.m19235a(0)) == null) ? null : lyricsLinePtrM19235a.get();
            if (C15506L0.m19366a(lyricsLineNative != null ? lyricsLineNative.getHtmlLineText() : null)) {
                Collections.reverse(arrayListM14392v);
            }
            int size = arrayListM14392v.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = arrayListM14392v.get(i10);
                C19981l.m26524f(obj, "get(...)");
                ImageView imageView = (ImageView) obj;
                imageView.setImageTintList(ColorStateList.valueOf(this.f47079I));
                imageView.setAlpha(0.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f);
                objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                objectAnimatorOfFloat.setDuration(750L);
                objectAnimatorOfFloat.setStartDelay(i10 * 50);
                objectAnimatorOfFloat.start();
            }
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: H */
    public final void mo17166H(RecyclerView.AbstractC9399D item) {
        C15353j c15353j;
        LyricsLine.LyricsLinePtr lyricsLinePtrM19235a;
        C19981l.m26525g(item, "item");
        if (item instanceof a) {
            a aVar = (a) item;
            ViewDataBinding viewDataBinding = aVar.f48236u;
            if (viewDataBinding instanceof AbstractC22569o9) {
                m17182Z(aVar, mo17164F(item.m13515d(), true));
                return;
            }
            if (!(viewDataBinding instanceof AbstractC22535m9) || (c15353j = this.f47111p) == null) {
                return;
            }
            LyricsLine.LyricsLineNative lyricsLineNative = (c15353j == null || (lyricsLinePtrM19235a = c15353j.m19235a(0)) == null) ? null : lyricsLinePtrM19235a.get();
            boolean zM19366a = C15506L0.m19366a(lyricsLineNative != null ? lyricsLineNative.getHtmlLineText() : null);
            boolean zM14354N = C10075n.m14354N(new Integer[]{1, 5}, Integer.valueOf(m17189k0(aVar.m13514c())));
            aVar.m13514c();
            m17181Y((AbstractC22535m9) viewDataBinding, zM19366a, zM14354N);
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: I */
    public final void mo17167I(RecyclerView.AbstractC9399D item) {
        C19981l.m26525g(item, "item");
        if (item instanceof a) {
            a aVar = (a) item;
            if (aVar.f48236u instanceof AbstractC22569o9) {
                m17182Z(aVar, mo17164F(item.m13515d(), true));
            }
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: J */
    public final void mo17168J() {
        AnimatorSet animatorSet = this.f47082L;
        if (animatorSet != null) {
            animatorSet.pause();
        }
        ValueAnimator valueAnimator = this.f47084N;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: K */
    public final void mo17169K() {
        AnimatorSet animatorSet = this.f47082L;
        if (animatorSet != null) {
            animatorSet.pause();
        }
        ValueAnimator valueAnimator = this.f47084N;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: L */
    public final void mo17170L() {
        AnimatorSet animatorSet = this.f47082L;
        if (animatorSet != null) {
            animatorSet.resume();
        }
        ValueAnimator valueAnimator = this.f47084N;
        if (valueAnimator != null) {
            valueAnimator.resume();
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: M */
    public final void mo17171M(RecyclerView.AbstractC9399D item) {
        C19981l.m26525g(item, "item");
        if ((item instanceof a) && (((a) item).f48236u instanceof AbstractC22535m9)) {
            mo17196w();
            C13679K c13679k = this.f47120y;
            if (c13679k != null) {
                PlayerLyricsViewFragment playerLyricsViewFragment = c13679k.f47733a;
                playerLyricsViewFragment.f47845q0.f47896h0 = true;
                if (playerLyricsViewFragment.f47841n0.mo17162B()) {
                    return;
                }
                PlayerLyricsViewFragment.m17354d2(playerLyricsViewFragment, -500);
            }
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: N */
    public final void mo17172N(RecyclerView.AbstractC9399D abstractC9399D) {
        int i10;
        int paddingLeft;
        int i11;
        int paddingRight;
        int i12;
        LyricsLine.LyricsLinePtr lyricsLinePtrM19235a;
        if (abstractC9399D instanceof a) {
            a aVar = (a) abstractC9399D;
            ViewDataBinding viewDataBinding = aVar.f48236u;
            if (!(viewDataBinding instanceof AbstractC22535m9) || this.f47111p == null) {
                return;
            }
            C13679K c13679k = this.f47120y;
            if (c13679k != null) {
                PlayerLyricsViewFragment playerLyricsViewFragment = c13679k.f47733a;
                playerLyricsViewFragment.f47837l0.f73212d0.m13507y0();
                playerLyricsViewFragment.f47845q0.f47896h0 = false;
            }
            C15353j c15353j = this.f47111p;
            LyricsLine.LyricsLineNative lyricsLineNative = (c15353j == null || (lyricsLinePtrM19235a = c15353j.m19235a(0)) == null) ? null : lyricsLinePtrM19235a.get();
            boolean zM19366a = C15506L0.m19366a(lyricsLineNative != null ? lyricsLineNative.getHtmlLineText() : null);
            ConstraintLayout lyricsInstrumentalRoot = ((AbstractC22535m9) viewDataBinding).f74670a0;
            C19981l.m26524f(lyricsInstrumentalRoot, "lyricsInstrumentalRoot");
            int height = lyricsInstrumentalRoot.getHeight();
            ViewGroup.LayoutParams layoutParams = lyricsInstrumentalRoot.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            int i13 = height - (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
            ViewGroup.LayoutParams layoutParams2 = lyricsInstrumentalRoot.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            int paddingTop = ((i13 - (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0)) - lyricsInstrumentalRoot.getPaddingTop()) - lyricsInstrumentalRoot.getPaddingBottom();
            boolean zM14354N = C10075n.m14354N(new Integer[]{1, 5}, Integer.valueOf(m17189k0(aVar.m13515d() + 1)));
            if (zM19366a) {
                if (zM14354N) {
                    int width = lyricsInstrumentalRoot.getWidth();
                    ViewGroup.LayoutParams layoutParams3 = lyricsInstrumentalRoot.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                    i11 = width - (marginLayoutParams3 != null ? marginLayoutParams3.rightMargin : 0);
                    paddingRight = lyricsInstrumentalRoot.getPaddingRight();
                    i12 = i11 - paddingRight;
                } else {
                    ViewGroup.LayoutParams layoutParams4 = lyricsInstrumentalRoot.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                    i10 = marginLayoutParams4 != null ? marginLayoutParams4.leftMargin : 0;
                    paddingLeft = lyricsInstrumentalRoot.getPaddingLeft();
                    i12 = paddingLeft + i10;
                }
            } else if (zM14354N) {
                ViewGroup.LayoutParams layoutParams5 = lyricsInstrumentalRoot.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                i10 = marginLayoutParams5 != null ? marginLayoutParams5.leftMargin : 0;
                paddingLeft = lyricsInstrumentalRoot.getPaddingLeft();
                i12 = paddingLeft + i10;
            } else {
                int width2 = lyricsInstrumentalRoot.getWidth();
                ViewGroup.LayoutParams layoutParams6 = lyricsInstrumentalRoot.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
                i11 = width2 - (marginLayoutParams6 != null ? marginLayoutParams6.rightMargin : 0);
                paddingRight = lyricsInstrumentalRoot.getPaddingRight();
                i12 = i11 - paddingRight;
            }
            lyricsInstrumentalRoot.setPivotX(i12);
            ViewGroup.LayoutParams layoutParams7 = lyricsInstrumentalRoot.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
            lyricsInstrumentalRoot.setPivotY((paddingTop / 2.0f) + lyricsInstrumentalRoot.getPaddingTop() + (marginLayoutParams7 != null ? marginLayoutParams7.topMargin : 0));
            Property property = View.SCALE_X;
            PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) property, lyricsInstrumentalRoot.getScaleX(), 1.2f);
            Property property2 = View.SCALE_Y;
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(lyricsInstrumentalRoot, propertyValuesHolderOfFloat, PropertyValuesHolder.ofFloat((Property<?, Float>) property2, lyricsInstrumentalRoot.getScaleY(), 1.2f));
            objectAnimatorOfPropertyValuesHolder.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
            objectAnimatorOfPropertyValuesHolder.setDuration(750L);
            ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(lyricsInstrumentalRoot, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.5f), PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 0.5f));
            objectAnimatorOfPropertyValuesHolder2.setInterpolator(new PathInterpolator(0.25f, 0.0f, 1.0f, 0.2f));
            objectAnimatorOfPropertyValuesHolder2.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(lyricsInstrumentalRoot, (Property<ConstraintLayout, Float>) View.ALPHA, 0.0f);
            objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.25f, 0.0f, 1.0f, 0.2f));
            objectAnimatorOfFloat.setDuration(250L);
            AnimatorSet animatorSet = new AnimatorSet();
            AnimatorSet.Builder builderAfter = animatorSet.play(objectAnimatorOfPropertyValuesHolder2).with(objectAnimatorOfFloat).after(objectAnimatorOfPropertyValuesHolder);
            ValueAnimator valueAnimator = this.f47083M;
            if (valueAnimator != null) {
                builderAfter.after(valueAnimator);
            }
            animatorSet.addListener(new s(lyricsInstrumentalRoot, viewDataBinding, this));
            animatorSet.start();
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: O */
    public final void mo17173O() {
        this.f47117v = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: P */
    public final void mo17174P(List inLineIds, int i10, Pair... pairArr) {
        LinkedHashMap linkedHashMap;
        SparseArray sparseArray;
        C15353j c15353j;
        Object next;
        C19981l.m26525g(inLineIds, "inLineIds");
        TreeSet treeSet = inLineIds instanceof TreeSet ? (TreeSet) inLineIds : new TreeSet(inLineIds);
        TreeSet<Integer> treeSet2 = this.f47113r;
        int i11 = 0;
        if (treeSet.size() >= 1 && !treeSet2.isEmpty()) {
            Iterator it = treeSet.iterator();
            C19981l.m26524f(it, "iterator(...)");
            while (true) {
                if (it.hasNext()) {
                    Object next2 = it.next();
                    C19981l.m26524f(next2, "next(...)");
                    int iIntValue = ((Number) next2).intValue();
                    Integer num = this.f47116u;
                    if ((num == null || iIntValue != num.intValue()) && iIntValue > 0 && !this.f47117v && iIntValue < treeSet2.first().intValue()) {
                        it.remove();
                    } else if (this.f47117v) {
                        this.f47117v = false;
                    }
                }
                if (treeSet.isEmpty()) {
                    return;
                }
            }
        }
        LinkedHashSet linkedHashSet = this.f47112q;
        boolean zIsEmpty = linkedHashSet.isEmpty();
        SparseArray<SortedSet<Integer>> sparseArray2 = this.f47118w;
        if (!zIsEmpty && treeSet.size() >= 2) {
            Iterator it2 = treeSet.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!linkedHashSet.contains(Integer.valueOf(((Number) next).intValue())));
            if (next != null) {
                Integer num2 = (Integer) treeSet.last();
                Integer num3 = (Integer) treeSet.lower(num2);
                int iIntValue2 = num2.intValue();
                C19981l.m26522d(num3);
                boolean z10 = iIntValue2 - num3.intValue() == 1;
                if (m17187g0()) {
                    int i12 = this.f47101e0;
                }
                SortedSet<Integer> sortedSet = sparseArray2.get(num3.intValue());
                boolean z11 = sortedSet == null || sortedSet.isEmpty();
                treeSet.clear();
                if (z10 && (z11 || !linkedHashSet.contains(num3) || !linkedHashSet.contains(num2))) {
                    treeSet.add(num3);
                }
                treeSet.add(num2);
            }
        }
        if (treeSet.isEmpty() || !AbstractC13826i1.m17462E(treeSet2, treeSet)) {
            if (pairArr.length == 0) {
                linkedHashMap = null;
            } else {
                linkedHashMap = new LinkedHashMap();
                for (Pair pair : pairArr) {
                    if (pair != null) {
                        linkedHashMap.put(pair.first, pair.second);
                    }
                }
            }
            if (treeSet.isEmpty() && i10 >= 7000) {
                this.f47075E = i10 - 800;
                int i13 = this.f47076F;
                this.f47076F = -1;
                if (linkedHashMap != null) {
                    AbstractC13826i1.a aVar = AbstractC13826i1.a.PLAYBACK_POSITION;
                    if (linkedHashMap.containsKey(aVar) && (linkedHashMap.get(aVar) instanceof Long) && (c15353j = this.f47111p) != null) {
                        Object obj = linkedHashMap.get(aVar);
                        C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Long");
                        long jLongValue = ((Long) obj).longValue();
                        int iM19236b = c15353j.m19236b();
                        while (i11 < iM19236b) {
                            LyricsLine.LyricsLineNative lyricsLineNative = c15353j.m19235a(i11).get();
                            C15353j c15353j2 = c15353j;
                            if (jLongValue < lyricsLineNative.getBegin()) {
                                this.f47076F = i11;
                                lyricsLineNative.getBegin();
                                break;
                            } else {
                                i11++;
                                c15353j = c15353j2;
                            }
                        }
                    }
                }
                int i14 = this.f47076F;
                if (i14 != -1) {
                    if (i14 == i13) {
                        if (System.currentTimeMillis() - this.f47077G >= 4000) {
                            this.f47084N = null;
                            this.f47077G = System.currentTimeMillis();
                            m13534h(this.f47076F);
                            return;
                        }
                        return;
                    }
                    if (i13 != -1) {
                        m13536j(i13);
                    }
                    this.f47084N = null;
                    this.f47077G = System.currentTimeMillis();
                    this.f33741a.m13545e(this.f47076F, 1);
                    C13679K c13679k = this.f47120y;
                    if (c13679k != null) {
                        int i15 = this.f47076F;
                        c13679k.m17322b(i15, i15);
                    }
                } else if (i13 != -1) {
                    this.f47084N = null;
                    m13534h(i13);
                    m13536j(i13);
                }
            } else if (this.f47076F != -1 && (linkedHashMap == null || !linkedHashMap.containsKey(AbstractC13826i1.a.PAUSE_REQUESTED))) {
                this.f47084N = null;
                int i16 = this.f47076F;
                this.f47076F = -1;
                m13534h(i16);
                m13536j(i16);
            }
            if (linkedHashMap == null || !linkedHashMap.containsKey(AbstractC13826i1.a.PAUSE_REQUESTED)) {
                TreeSet<Integer> treeSet3 = this.f47114s;
                treeSet3.clear();
                treeSet3.addAll(treeSet2);
                treeSet2.clear();
                treeSet2.addAll(treeSet);
                Integer num4 = this.f47116u;
                if (num4 == null || C10083v.m14436T(treeSet, num4)) {
                    sparseArray = null;
                } else {
                    sparseArray = null;
                    this.f47116u = null;
                    this.f47115t.clear();
                }
                SparseArray<SortedSet<Integer>> sparseArray3 = this.f47119x;
                if (linkedHashMap == null || !linkedHashMap.containsKey(AbstractC13826i1.a.PAUSE_REQUESTED)) {
                    sparseArray2.clear();
                    sparseArray3.clear();
                }
                if (linkedHashMap != null) {
                    Object obj2 = linkedHashMap.get(AbstractC13826i1.a.WORD_HIGHLIGHT_IDS);
                    SparseArray sparseArray4 = obj2 instanceof SparseArray ? (SparseArray) obj2 : sparseArray;
                    if (sparseArray4 != null) {
                        C0953M.m1677r(sparseArray2, sparseArray4);
                    }
                    Object obj3 = linkedHashMap.get(AbstractC13826i1.a.BG_WORD_HIGHLIGHT_IDS);
                    SparseArray sparseArray5 = obj3 instanceof SparseArray ? (SparseArray) obj3 : sparseArray;
                    if (sparseArray5 != null) {
                        C0953M.m1677r(sparseArray3, sparseArray5);
                    }
                }
                if (this.f47120y != null) {
                    if (treeSet2.isEmpty()) {
                        if (!treeSet3.isEmpty()) {
                            Iterator<Integer> it3 = treeSet3.iterator();
                            C19981l.m26524f(it3, "iterator(...)");
                            while (it3.hasNext()) {
                                Integer next3 = it3.next();
                                C19981l.m26524f(next3, "next(...)");
                                m13534h(mo17164F(next3.intValue(), false));
                            }
                        }
                        C13679K c13679k2 = this.f47120y;
                        if (c13679k2 != null) {
                            c13679k2.m17322b(-1, -1);
                            return;
                        }
                        return;
                    }
                    TreeSet treeSet4 = new TreeSet((SortedSet) treeSet3);
                    treeSet4.addAll(treeSet2);
                    Set setM14450f0 = C10083v.m14450f0(treeSet3, treeSet2);
                    if (!setM14450f0.isEmpty() && treeSet2.last().intValue() > treeSet3.last().intValue() && !AbstractC13826i1.m17461A(treeSet2)) {
                        C13679K c13679k3 = this.f47120y;
                        if (c13679k3 != null) {
                            Integer numLast = treeSet2.last();
                            C19981l.m26524f(numLast, "last(...)");
                            int iIntValue3 = numLast.intValue();
                            Integer numLast2 = treeSet2.last();
                            C19981l.m26524f(numLast2, "last(...)");
                            c13679k3.m17322b(iIntValue3, numLast2.intValue());
                        }
                        treeSet4.removeAll(setM14450f0);
                    } else if (AbstractC13826i1.m17462E(treeSet3, treeSet2)) {
                        treeSet4.removeAll(treeSet2);
                    } else {
                        C13679K c13679k4 = this.f47120y;
                        if (c13679k4 != null) {
                            Integer numFirst = treeSet2.first();
                            C19981l.m26524f(numFirst, "first(...)");
                            int iIntValue4 = numFirst.intValue();
                            Integer numLast3 = treeSet2.last();
                            C19981l.m26524f(numLast3, "last(...)");
                            c13679k4.m17322b(iIntValue4, numLast3.intValue());
                        }
                        treeSet4.removeAll(setM14450f0);
                    }
                    Iterator it4 = treeSet4.iterator();
                    C19981l.m26524f(it4, "iterator(...)");
                    while (it4.hasNext()) {
                        Integer num5 = (Integer) it4.next();
                        C19981l.m26522d(num5);
                        m13534h(num5.intValue());
                    }
                }
            }
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: Q */
    public final void mo17175Q(boolean z10) {
        this.f47071A = z10;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: R */
    public final void mo17176R(boolean z10) {
        boolean z11 = this.f47072B;
        this.f47072B = z10;
        if (z11 == z10 || this.f47099c0) {
            return;
        }
        m13533g();
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: S */
    public final void mo17177S(SongInfo.SongInfoPtr songInfoPtr) {
        C15353j c15353j;
        kotlin.Pair<Integer, LyricsAgent.LyricsAgentNative.EnumC15355b> pairM17192s0;
        this.f47076F = -1;
        this.f47084N = null;
        mo17196w();
        SparseArray<SortedSet<Integer>> sparseArray = this.f47119x;
        SparseArray<SortedSet<Integer>> sparseArray2 = this.f47118w;
        TreeSet<Integer> treeSet = this.f47114s;
        TreeSet<Integer> treeSet2 = this.f47113r;
        LinkedHashSet linkedHashSet = this.f47112q;
        if (songInfoPtr == null) {
            this.f47084N = null;
            mo17196w();
            this.f47110o = null;
            this.f47111p = null;
            linkedHashSet.clear();
            treeSet2.clear();
            treeSet.clear();
            sparseArray2.clear();
            sparseArray.clear();
            this.f47076F = -1;
            this.f47099c0 = false;
            m13533g();
            return;
        }
        this.f47110o = songInfoPtr;
        boolean z10 = true;
        this.f47099c0 = songInfoPtr.get().getAvailableTiming() == EnumC0910a.Word;
        this.f47093W = 0;
        this.f47111p = new C15353j(songInfoPtr.get().getSections());
        this.f47081K = C13606L0.m17236k(songInfoPtr);
        this.f47100d0 = null;
        if (this.f47099c0) {
            LyricsAgentVector agents = songInfoPtr.get().getAgents();
            this.f47101e0 = 0;
            long size = agents.size();
            int i10 = 0;
            for (long j10 = 0; j10 < size; j10++) {
                LyricsAgent.LyricsAgentPtr lyricsAgentPtr = agents.get(j10);
                if (lyricsAgentPtr.get().getType() == LyricsAgent.LyricsAgentNative.EnumC15355b.Person) {
                    this.f47101e0++;
                } else if (lyricsAgentPtr.get().getType() == LyricsAgent.LyricsAgentNative.EnumC15355b.Other) {
                    i10++;
                }
            }
            if (this.f47101e0 + i10 > 1 && (c15353j = this.f47111p) != null) {
                SparseArray<PlayerLyricsViewModel.C13892a> sparseArray3 = new SparseArray<>(c15353j.m19236b());
                int iM19236b = c15353j.m19236b();
                int i11 = 0;
                boolean z11 = false;
                while (i11 < iM19236b) {
                    LyricsLine.LyricsLineNative lyricsLineNative = c15353j.m19235a(i11).get();
                    if (sparseArray3.indexOfKey(lyricsLineNative.getLineId()) >= 0) {
                        PlayerLyricsViewModel.C13892a c13892a = sparseArray3.get(lyricsLineNative.getLineId());
                        pairM17192s0 = new kotlin.Pair<>(Integer.valueOf(c13892a.f48397c), c13892a.f48396b);
                    } else {
                        String agent = lyricsLineNative.getAgent();
                        C19981l.m26524f(agent, "getAgent(...)");
                        pairM17192s0 = m17192s0(sparseArray3, agent, lyricsLineNative.getLineId());
                    }
                    int iIntValue = pairM17192s0.component1().intValue();
                    LyricsAgent.LyricsAgentNative.EnumC15355b enumC15355bComponent2 = pairM17192s0.component2();
                    if (iIntValue == 6) {
                        z11 = z10;
                    }
                    int lineId = lyricsLineNative.getLineId();
                    String agent2 = lyricsLineNative.getAgent();
                    C19981l.m26524f(agent2, "getAgent(...)");
                    sparseArray3.put(lineId, new PlayerLyricsViewModel.C13892a(agent2, enumC15355bComponent2, iIntValue));
                    i11++;
                    z10 = true;
                }
                if (z11) {
                    this.f47100d0 = sparseArray3;
                }
            }
        }
        linkedHashSet.clear();
        treeSet2.clear();
        treeSet.clear();
        sparseArray2.clear();
        sparseArray.clear();
        m13533g();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    /* JADX INFO: renamed from: V */
    public final void m17178V(String str, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, int i10, boolean z10, int i11) {
        CustomTextView customTextView;
        int i12 = 1;
        ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(this.f47109n, i10, fullWidthAlphaGradientFlexboxLayout, true, C8878g.f31039b);
        if (viewDataBindingM11715d instanceof AbstractC21913C9) {
            customTextView = ((AbstractC21913C9) viewDataBindingM11715d).f71426X;
        } else {
            if (!(viewDataBindingM11715d instanceof AbstractC22320a9)) {
                throw new IllegalStateException("unrecognized layout binding: ".concat(viewDataBindingM11715d.getClass().getSimpleName()));
            }
            customTextView = ((AbstractC22320a9) viewDataBindingM11715d).f73550X;
        }
        C19981l.m26522d(customTextView);
        boolean zM19366a = C15506L0.m19366a(str);
        if (i11 != 1) {
            i12 = 2;
            if (i11 == 6 ? z10 == zM19366a : z10 != zM19366a) {
                i12 = 3;
            }
        } else if (z10 != zM19366a) {
            i12 = 3;
        }
        customTextView.setTextAlignment(i12);
        customTextView.setTextFuture(C23636b.m29979a(str, new C23636b.a(customTextView.getTextMetricsParams())));
    }

    /* JADX WARN: Code duplicated, block: B:154:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:159:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:163:0x0402  */
    /* JADX WARN: Code duplicated, block: B:164:0x0405  */
    /* JADX WARN: Code duplicated, block: B:165:0x0407  */
    /* JADX WARN: Code duplicated, block: B:167:0x040e  */
    /* JADX WARN: Code duplicated, block: B:168:0x0412  */
    /* JADX WARN: Code duplicated, block: B:170:0x0429  */
    /* JADX WARN: Code duplicated, block: B:173:0x043e  */
    /* JADX WARN: Code duplicated, block: B:175:0x044e  */
    /* JADX WARN: Code duplicated, block: B:179:0x0481  */
    /* JADX WARN: Code duplicated, block: B:181:0x049c  */
    /* JADX WARN: Code duplicated, block: B:183:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:186:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:187:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:189:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:190:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:192:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:193:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:203:0x0513  */
    /* JADX WARN: Code duplicated, block: B:206:0x0529  */
    /* JADX WARN: Code duplicated, block: B:207:0x0536  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v5, types: [android.animation.Animator] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r23v9 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r2v49, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX INFO: renamed from: W */
    public final void m17179W(a aVar, int i10, int i11, int i12, boolean z10) {
        int i13;
        boolean z11;
        int i14;
        String str;
        boolean z12;
        SparseArray<SortedSet<Integer>> sparseArray;
        SortedSet<Integer> sortedSet;
        a aVar2;
        ArrayList arrayList;
        int i15;
        C15588t0 c15588t0;
        PlayerLyricsViewModel.C13896e c13896e;
        SortedSet<Integer> treeSet;
        Integer num;
        ViewDataBinding viewDataBinding;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout2;
        String str2;
        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap;
        PlayerLyricsViewModel.C13896e c13896e2;
        C13827j c13827j;
        int i16;
        long jM29135c;
        int size;
        ViewDataBinding viewDataBinding2;
        float translationY;
        float f10;
        C3926b c3926bM17153f0;
        ?? arrayList2;
        final float[] fArr;
        ?? r23;
        int i17;
        final ?? r24;
        TimeAnimator timeAnimator;
        float f11;
        CustomTextView songLyricsBgWord;
        int i18 = 1;
        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap2 = !z10 ? aVar.f47128G : aVar.f47129H;
        SparseArray<SortedSet<Integer>> sparseArray2 = !z10 ? this.f47118w : this.f47119x;
        if (arrayMap2 == null || !arrayMap2.containsKey(Integer.valueOf(i11))) {
            return;
        }
        Set<Map.Entry<Integer, PlayerLyricsViewModel.C13896e>> setEntrySet = arrayMap2.entrySet();
        C19981l.m26524f(setEntrySet, "<get-entries>(...)");
        C10083v.m14454j0(setEntrySet, null, null, null, null, 63);
        PlayerLyricsViewModel.C13896e c13896e3 = arrayMap2.get(Integer.valueOf(i11));
        String str3 = c13896e3 != null ? c13896e3.f48403c : null;
        SortedSet<Integer> sortedSet2 = sparseArray2.get(i10);
        if (c13896e3 == null || c13896e3.f48415o != null) {
            return;
        }
        int iIndexOfKey = arrayMap2.indexOfKey(Integer.valueOf(i11)) - 1;
        while (true) {
            if (-1 >= iIndexOfKey) {
                i13 = 2;
                break;
            }
            i13 = 2;
            Animator animator = arrayMap2.valueAt(iIndexOfKey).f48415o;
            if (animator == null) {
                break;
            }
            int i19 = i18;
            AnimatorSet animatorSet = animator instanceof AnimatorSet ? (AnimatorSet) animator : null;
            if (animatorSet != null) {
                Object[] objArr = {"KARAOKE_WORD_LIFT_TAG", "KARAOKE_SPLIT_ON_CHARS_LANGUAGES_RUSH_GRADIENT_TAG"};
                ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
                C19981l.m26524f(childAnimations, "getChildAnimations(...)");
                Iterator it = childAnimations.iterator();
                while (it.hasNext()) {
                    ?? r15 = (Animator) it.next();
                    InterfaceC3927c interfaceC3927c = r15 instanceof InterfaceC3927c ? (InterfaceC3927c) r15 : null;
                    if (!C10075n.m14354N(objArr, interfaceC3927c != null ? interfaceC3927c.getTag() : null) && r15.isStarted()) {
                        r15.end();
                    }
                }
                Unit unit = Unit.f64582a;
            }
            iIndexOfKey--;
            i18 = i19;
        }
        int i20 = i18;
        final boolean zM19366a = C15506L0.m19366a(!z10 ? aVar.f48237v : aVar.f47136z);
        List listM17155i0 = m17155i0(c13896e3, z10);
        int i21 = c13896e3.f48406f;
        Set<Character.UnicodeBlock> set = C15509M0.f52533e;
        boolean zM19370a = C15509M0.a.m19370a(str3, f47069k0);
        boolean zM19370a2 = C15509M0.a.m19370a(str3, f47070l0);
        int i22 = (z10 || i21 < 1000 || c13896e3.f48407g > 7) ? 0 : i20;
        if (i22 == 0 || zM19370a || zM19370a2) {
            z11 = zM19370a;
            i14 = i22;
            str = str3;
            z12 = zM19370a2;
            sparseArray = sparseArray2;
            sortedSet = sortedSet2;
            if (!z10) {
                aVar2 = aVar;
                aVar2.f47135N = null;
            }
            arrayList = new ArrayList();
            if (z12) {
                i15 = i12;
            } else {
                c13827j = new C13827j(listM17155i0, this, arrayList, 0);
                if (i14 != 0 && !z11) {
                    c13827j.invoke();
                } else if (z11) {
                    if (listM17155i0.size() == 1) {
                        c13827j.invoke();
                    } else {
                        i15 = i12;
                        jM29135c = C22829a.m29135c(i15 / listM17155i0.size());
                        size = listM17155i0.size();
                        for (i16 = 0; i16 < size; i16++) {
                            viewDataBinding2 = (ViewDataBinding) listM17155i0.get(i16);
                            translationY = viewDataBinding2.f31017d.getTranslationY();
                            f10 = this.f47080J;
                            if (translationY != f10) {
                                View view = viewDataBinding2.f31017d;
                                c3926bM17153f0 = m17153f0(view.getTranslationY(), f10, view);
                                if (c3926bM17153f0 != null) {
                                    C3928d c3928d = new C3928d("KARAOKE_WORD_LIFT_TAG");
                                    c3928d.setFloatValues(0.0f, 1.0f);
                                    c3928d.setDuration(((long) i16) * jM29135c);
                                    c3928d.addListener(new d(c3926bM17153f0, c13896e3));
                                    arrayList.add(c3928d);
                                }
                            }
                        }
                    }
                }
                i15 = i12;
            }
            c15588t0 = (C15588t0) c13896e3.f48414n.get((ViewDataBinding) C10083v.m14448d0(listM17155i0));
            if (c15588t0 != null) {
                ((Number) c15588t0.f52818a).intValue();
                num = (Integer) c15588t0.f52819b;
                Set<Character.UnicodeBlock> set2 = C15509M0.f52533e;
                boolean zM19370a3 = C15509M0.a.m19370a(str, f47068j0);
                viewDataBinding = aVar2.f48236u;
                if (z10) {
                    C19981l.m26523e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
                    fullWidthAlphaGradientFlexboxLayout = ((AbstractC22569o9) viewDataBinding).f74836X;
                } else {
                    C19981l.m26523e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
                    fullWidthAlphaGradientFlexboxLayout = ((AbstractC22569o9) viewDataBinding).f74837Y;
                }
                fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
                C19981l.m26522d(fullWidthAlphaGradientFlexboxLayout2);
                c13896e = c13896e3;
                arrayList.addAll(m17186e0(num, fullWidthAlphaGradientFlexboxLayout2.m16138z(num, FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP), c13896e3, listM17155i0, fullWidthAlphaGradientFlexboxLayout2, zM19370a3, zM19366a, z10, i15));
                if (z10) {
                    str2 = aVar2.f47122A;
                } else {
                    str2 = aVar2.f48239x;
                }
                if (z10) {
                    arrayMap = aVar2.f47131J;
                } else {
                    arrayMap = aVar2.f47130I;
                }
                if (arrayMap != null) {
                    c13896e2 = arrayMap.get(Integer.valueOf(c13896e.f48404d));
                } else {
                    c13896e2 = null;
                }
                if (this.f48233e && str2 != null && !C1708A.m2860Q(str2) && c13896e2 != null) {
                    arrayList.addAll(m17186e0(num, fullWidthAlphaGradientFlexboxLayout2.m16138z(num, FullWidthAlphaGradientFlexboxLayout.EnumC12078b.BOTTOM), c13896e2, m17155i0(c13896e2, z10), fullWidthAlphaGradientFlexboxLayout2, false, C15506L0.m19366a(str2), z10, i12));
                }
                Unit unit2 = Unit.f64582a;
            } else {
                c13896e = c13896e3;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayList);
            animatorSet2.addListener(new e(c13896e));
            animatorSet2.start();
            if (sortedSet == null) {
                treeSet = new TreeSet<>();
                sparseArray.put(i10, treeSet);
            } else {
                treeSet = sortedSet;
            }
            treeSet.add(Integer.valueOf(i11));
        }
        float f12 = 1.0f;
        Integer num2 = c13896e3.f48412l;
        if (num2 == null) {
            float[] fArr2 = new float[listM17155i0.size()];
            aVar.f47135N = null;
            z11 = zM19370a;
            i14 = i22;
            r23 = listM17155i0;
            fArr = fArr2;
            z12 = zM19370a2;
        } else {
            z11 = zM19370a;
            Integer num3 = aVar.f47135N;
            if (num3 == null || !num3.equals(num2)) {
                if (c13896e3.f48412l == null) {
                    i14 = i22;
                    arrayList2 = listM17155i0;
                    z12 = zM19370a2;
                } else {
                    int iIndexOfKey2 = arrayMap2.indexOfKey(Integer.valueOf(c13896e3.f48402b));
                    arrayList2 = new ArrayList();
                    i14 = i22;
                    int i23 = iIndexOfKey2 - 1;
                    int i24 = -1;
                    while (true) {
                        if (i24 >= i23) {
                            z12 = zM19370a2;
                            break;
                        }
                        PlayerLyricsViewModel.C13896e c13896eValueAt = arrayMap2.valueAt(i23);
                        int i25 = i23;
                        z12 = zM19370a2;
                        if (!C19981l.m26521c(c13896e3.f48412l, c13896eValueAt.f48412l)) {
                            break;
                        }
                        List listM17155i1 = m17155i0(c13896eValueAt, z10);
                        int size2 = listM17155i1.size() - 1;
                        if (size2 >= 0) {
                            while (true) {
                                int i26 = size2 - 1;
                                List list = listM17155i1;
                                arrayList2.add(0, listM17155i1.get(size2));
                                if (i26 < 0) {
                                    break;
                                }
                                size2 = i26;
                                listM17155i1 = list;
                            }
                        }
                        i23 = i25 - 1;
                        i24 = -1;
                        zM19370a2 = z12;
                    }
                    arrayList2.addAll(listM17155i0);
                    int i27 = iIndexOfKey2 + 1;
                    int size3 = arrayMap2.size();
                    while (i27 < size3) {
                        PlayerLyricsViewModel.C13896e c13896eValueAt2 = arrayMap2.valueAt(i27);
                        int i28 = i27;
                        int i29 = size3;
                        if (!C19981l.m26521c(c13896e3.f48412l, c13896eValueAt2.f48412l)) {
                            break;
                        }
                        arrayList2.addAll(m17155i0(c13896eValueAt2, z10));
                        i27 = i28 + 1;
                        size3 = i29;
                    }
                }
                float[] fArr3 = new float[arrayList2.size()];
                aVar.f47135N = c13896e3.f48412l;
                fArr = fArr3;
                r23 = arrayList2;
            } else {
                i14 = i22;
                z12 = zM19370a2;
                i17 = 0;
                fArr = null;
                r24 = 0;
            }
            if (i17 != 0 || r24 == 0 || fArr == null) {
                str = str3;
                sparseArray = sparseArray2;
                sortedSet = sortedSet2;
            } else {
                if (r24.size() > i20) {
                    timeAnimator = new TimeAnimator();
                    float size4 = r24.size() % 2 == 0 ? (r24.size() / 2) - 0.5f : r24.size() / 2;
                    double d10 = size4;
                    final int iCeil = ((float) Math.ceil(d10)) == size4 ? ((int) size4) + 1 : (int) Math.ceil(d10);
                    final int iFloor = ((float) Math.floor(d10)) == size4 ? ((int) size4) - 1 : (int) Math.floor(d10);
                    r24.size();
                    final float f13 = size4;
                    timeAnimator.setTimeListener(new TimeAnimator.TimeListener() { // from class: com.apple.android.music.player.g
                        @Override // android.animation.TimeAnimator.TimeListener
                        public final void onTimeUpdate(TimeAnimator timeAnimator2, long j10, long j11) {
                            float[] fArr4;
                            float f14;
                            List list2;
                            boolean z13;
                            CustomTextView songLyricsBgWord2;
                            CustomTextView songLyricsBgWord3;
                            CustomTextView songLyricsBgWord4;
                            CustomTextView songLyricsBgWord5;
                            int i30 = iFloor;
                            while (true) {
                                fArr4 = fArr;
                                f14 = f13;
                                list2 = r24;
                                z13 = zM19366a;
                                if (-1 >= i30) {
                                    break;
                                }
                                float fAbs = fArr4[i30];
                                int i31 = i30 + 1;
                                float f15 = i31;
                                if (f15 <= f14) {
                                    fAbs += fArr4[i31];
                                }
                                if (f15 < f14) {
                                    Object obj = list2.get(i31);
                                    AbstractC21981G9 abstractC21981G9 = obj instanceof AbstractC21981G9 ? (AbstractC21981G9) obj : null;
                                    if (abstractC21981G9 == null || (songLyricsBgWord5 = abstractC21981G9.f71722X) == null) {
                                        Object obj2 = list2.get(i31);
                                        C19981l.m26523e(obj2, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                                        songLyricsBgWord5 = ((AbstractC21947E9) obj2).f71577X;
                                        C19981l.m26524f(songLyricsBgWord5, "songLyricsBgWord");
                                    }
                                    fAbs += Math.abs(songLyricsBgWord5.getTranslationX());
                                }
                                Object obj3 = list2.get(i30);
                                AbstractC21981G9 abstractC21981G10 = obj3 instanceof AbstractC21981G9 ? (AbstractC21981G9) obj3 : null;
                                if (abstractC21981G10 == null || (songLyricsBgWord4 = abstractC21981G10.f71722X) == null) {
                                    Object obj4 = list2.get(i30);
                                    C19981l.m26523e(obj4, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                                    songLyricsBgWord4 = ((AbstractC21947E9) obj4).f71577X;
                                    C19981l.m26524f(songLyricsBgWord4, "songLyricsBgWord");
                                }
                                if (!z13) {
                                    fAbs = -fAbs;
                                }
                                songLyricsBgWord4.setTranslationX(fAbs * 0.5f);
                                i30--;
                            }
                            int size5 = list2.size();
                            for (int i32 = iCeil; i32 < size5; i32++) {
                                float fAbs2 = fArr4[i32];
                                int i33 = i32 - 1;
                                float f16 = i33;
                                if (f16 >= f14) {
                                    fAbs2 += fArr4[i33];
                                }
                                if (f16 > f14) {
                                    Object obj5 = list2.get(i33);
                                    AbstractC21981G9 abstractC21981G11 = obj5 instanceof AbstractC21981G9 ? (AbstractC21981G9) obj5 : null;
                                    if (abstractC21981G11 == null || (songLyricsBgWord3 = abstractC21981G11.f71722X) == null) {
                                        Object obj6 = list2.get(i33);
                                        C19981l.m26523e(obj6, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                                        songLyricsBgWord3 = ((AbstractC21947E9) obj6).f71577X;
                                        C19981l.m26524f(songLyricsBgWord3, "songLyricsBgWord");
                                    }
                                    fAbs2 += Math.abs(songLyricsBgWord3.getTranslationX());
                                }
                                Object obj7 = list2.get(i32);
                                AbstractC21981G9 abstractC21981G12 = obj7 instanceof AbstractC21981G9 ? (AbstractC21981G9) obj7 : null;
                                if (abstractC21981G12 == null || (songLyricsBgWord2 = abstractC21981G12.f71722X) == null) {
                                    Object obj8 = list2.get(i32);
                                    C19981l.m26523e(obj8, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                                    songLyricsBgWord2 = ((AbstractC21947E9) obj8).f71577X;
                                    C19981l.m26524f(songLyricsBgWord2, "songLyricsBgWord");
                                }
                                if (z13) {
                                    fAbs2 = -fAbs2;
                                }
                                songLyricsBgWord2.setTranslationX(fAbs2 * 0.5f);
                            }
                        }
                    });
                } else {
                    timeAnimator = null;
                }
                float f14 = i21;
                float f15 = f14 / 1000.0f;
                if (f15 < 1.0f) {
                    f15 = 1.0f;
                }
                if (f15 > 2.0f) {
                    f15 = 2.0f;
                    f11 = 2.0f;
                } else {
                    f11 = 2.0f;
                }
                if (i21 > 3000) {
                    i21 = 3000;
                }
                float size5 = (0.4f * f14) / r24.size();
                if (size5 > 400.0f) {
                    size5 = 400.0f;
                }
                float size6 = f14 / (r24.size() / f11);
                ArrayList arrayList3 = new ArrayList();
                float f16 = size5;
                int size7 = ((Collection) r24).size();
                sortedSet = sortedSet2;
                float f17 = 0.0f;
                final int i30 = 0;
                ?? r10 = r24;
                while (i30 < size7) {
                    int i31 = size7;
                    Object obj = r10.get(i30);
                    SparseArray<SortedSet<Integer>> sparseArray3 = sparseArray2;
                    AbstractC21981G9 abstractC21981G9 = obj instanceof AbstractC21981G9 ? (AbstractC21981G9) obj : null;
                    if (abstractC21981G9 == null || (songLyricsBgWord = abstractC21981G9.f71722X) == null) {
                        Object obj2 = r10.get(i30);
                        C19981l.m26523e(obj2, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                        songLyricsBgWord = ((AbstractC21947E9) obj2).f71577X;
                        C19981l.m26524f(songLyricsBgWord, "songLyricsBgWord");
                    }
                    if (f12 > f15 || f15 > f11) {
                        throw new IllegalArgumentException(("number: " + f15 + " is not within range [1.0, 2.0]").toString());
                    }
                    ?? r26 = r10;
                    String str4 = str3;
                    final float fM26713D = C20236f0.m26713D(f12, 1.14f, (f15 - f12) / f12);
                    songLyricsBgWord.setPivotY(songLyricsBgWord.getHeight() - songLyricsBgWord.getLastBaselineToBottomHeight());
                    float dimension = songLyricsBgWord.getResources().getDimension(R.dimen.lyrics_karaoke_emphasis_shadow_radius);
                    Objects.toString(songLyricsBgWord.getText());
                    final C13821h c13821h = new C13821h(songLyricsBgWord, dimension, fArr);
                    float[] fArr4 = fArr;
                    float[] fArr5 = new float[i13];
                    // fill-array-data instruction
                    fArr5[0] = 0.0f;
                    fArr5[1] = 1.0f;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr5);
                    valueAnimatorOfFloat.setStartDelay(C22829a.m29135c(f17));
                    long j10 = i21;
                    valueAnimatorOfFloat.setDuration(j10);
                    int i32 = i21;
                    PathInterpolator pathInterpolator = f47067i0;
                    valueAnimatorOfFloat.setInterpolator(pathInterpolator);
                    float f18 = f17;
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.i
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator animation) {
                            C19981l.m26525g(animation, "animation");
                            c13821h.invoke(Float.valueOf(fM26713D), Integer.valueOf(C22829a.m29134b(127.5f)), Float.valueOf(animation.getAnimatedFraction()), Integer.valueOf(i30));
                        }
                    });
                    valueAnimatorOfFloat.addListener(new h(songLyricsBgWord, this, c13896e3));
                    arrayList3.add(valueAnimatorOfFloat);
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat2.setStartDelay(C22829a.m29135c(f18 + size6));
                    valueAnimatorOfFloat2.setDuration(j10);
                    valueAnimatorOfFloat2.setInterpolator(pathInterpolator);
                    valueAnimatorOfFloat2.addUpdateListener(new f(songLyricsBgWord, c13821h, i30));
                    valueAnimatorOfFloat2.addListener(new g(valueAnimatorOfFloat, songLyricsBgWord));
                    arrayList3.add(valueAnimatorOfFloat2);
                    f17 = f18 + f16;
                    i30++;
                    size7 = i31;
                    sparseArray2 = sparseArray3;
                    r10 = r26;
                    str3 = str4;
                    fArr = fArr4;
                    f15 = f15;
                    i21 = i32;
                    i13 = 2;
                    f12 = 1.0f;
                }
                str = str3;
                sparseArray = sparseArray2;
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playTogether(arrayList3);
                animatorSet3.addListener(new c(c13896e3, timeAnimator));
                animatorSet3.start();
                if (timeAnimator != null) {
                    timeAnimator.start();
                    Unit unit3 = Unit.f64582a;
                }
            }
        }
        i17 = i20;
        r24 = r23;
        if (i17 != 0) {
            str = str3;
            sparseArray = sparseArray2;
            sortedSet = sortedSet2;
        } else {
            str = str3;
            sparseArray = sparseArray2;
            sortedSet = sortedSet2;
        }
        aVar2 = aVar;
        arrayList = new ArrayList();
        if (z12) {
            c13827j = new C13827j(listM17155i0, this, arrayList, 0);
            if (i14 != 0) {
                if (z11) {
                    i15 = i12;
                } else if (listM17155i0.size() == 1) {
                    c13827j.invoke();
                    i15 = i12;
                } else {
                    i15 = i12;
                    jM29135c = C22829a.m29135c(i15 / listM17155i0.size());
                    size = listM17155i0.size();
                    while (i16 < size) {
                        viewDataBinding2 = (ViewDataBinding) listM17155i0.get(i16);
                        translationY = viewDataBinding2.f31017d.getTranslationY();
                        f10 = this.f47080J;
                        if (translationY != f10) {
                            View view2 = viewDataBinding2.f31017d;
                            c3926bM17153f0 = m17153f0(view2.getTranslationY(), f10, view2);
                            if (c3926bM17153f0 != null) {
                                C3928d c3928d2 = new C3928d("KARAOKE_WORD_LIFT_TAG");
                                c3928d2.setFloatValues(0.0f, 1.0f);
                                c3928d2.setDuration(((long) i16) * jM29135c);
                                c3928d2.addListener(new d(c3926bM17153f0, c13896e3));
                                arrayList.add(c3928d2);
                            }
                        }
                    }
                }
            } else if (z11) {
                i15 = i12;
            } else if (listM17155i0.size() == 1) {
                c13827j.invoke();
                i15 = i12;
            } else {
                i15 = i12;
                jM29135c = C22829a.m29135c(i15 / listM17155i0.size());
                size = listM17155i0.size();
                while (i16 < size) {
                    viewDataBinding2 = (ViewDataBinding) listM17155i0.get(i16);
                    translationY = viewDataBinding2.f31017d.getTranslationY();
                    f10 = this.f47080J;
                    if (translationY != f10) {
                        View view3 = viewDataBinding2.f31017d;
                        c3926bM17153f0 = m17153f0(view3.getTranslationY(), f10, view3);
                        if (c3926bM17153f0 != null) {
                            C3928d c3928d3 = new C3928d("KARAOKE_WORD_LIFT_TAG");
                            c3928d3.setFloatValues(0.0f, 1.0f);
                            c3928d3.setDuration(((long) i16) * jM29135c);
                            c3928d3.addListener(new d(c3926bM17153f0, c13896e3));
                            arrayList.add(c3928d3);
                        }
                    }
                }
            }
        } else {
            i15 = i12;
        }
        c15588t0 = (C15588t0) c13896e3.f48414n.get((ViewDataBinding) C10083v.m14448d0(listM17155i0));
        if (c15588t0 != null) {
            ((Number) c15588t0.f52818a).intValue();
            num = (Integer) c15588t0.f52819b;
            Set<Character.UnicodeBlock> set3 = C15509M0.f52533e;
            boolean zM19370a4 = C15509M0.a.m19370a(str, f47068j0);
            viewDataBinding = aVar2.f48236u;
            if (z10) {
                C19981l.m26523e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
                fullWidthAlphaGradientFlexboxLayout = ((AbstractC22569o9) viewDataBinding).f74837Y;
            } else {
                C19981l.m26523e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
                fullWidthAlphaGradientFlexboxLayout = ((AbstractC22569o9) viewDataBinding).f74836X;
            }
            fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
            C19981l.m26522d(fullWidthAlphaGradientFlexboxLayout2);
            c13896e = c13896e3;
            arrayList.addAll(m17186e0(num, fullWidthAlphaGradientFlexboxLayout2.m16138z(num, FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP), c13896e3, listM17155i0, fullWidthAlphaGradientFlexboxLayout2, zM19370a4, zM19366a, z10, i15));
            if (z10) {
                str2 = aVar2.f48239x;
            } else {
                str2 = aVar2.f47122A;
            }
            if (z10) {
                arrayMap = aVar2.f47130I;
            } else {
                arrayMap = aVar2.f47131J;
            }
            if (arrayMap != null) {
                c13896e2 = arrayMap.get(Integer.valueOf(c13896e.f48404d));
            } else {
                c13896e2 = null;
            }
            if (this.f48233e) {
                arrayList.addAll(m17186e0(num, fullWidthAlphaGradientFlexboxLayout2.m16138z(num, FullWidthAlphaGradientFlexboxLayout.EnumC12078b.BOTTOM), c13896e2, m17155i0(c13896e2, z10), fullWidthAlphaGradientFlexboxLayout2, false, C15506L0.m19366a(str2), z10, i12));
            }
            Unit unit4 = Unit.f64582a;
        } else {
            c13896e = c13896e3;
        }
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playTogether(arrayList);
        animatorSet4.addListener(new e(c13896e));
        animatorSet4.start();
        if (sortedSet == null) {
            treeSet = new TreeSet<>();
            sparseArray.put(i10, treeSet);
        } else {
            treeSet = sortedSet;
        }
        treeSet.add(Integer.valueOf(i11));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:56:0x0109 A[LOOP:1: B:54:0x0103->B:56:0x0109, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0129  */
    /* JADX WARN: Code duplicated, block: B:63:0x0138 A[LOOP:2: B:58:0x0125->B:63:0x0138, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x0150  */
    /* JADX WARN: Code duplicated, block: B:73:0x015e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0163  */
    /* JADX WARN: Code duplicated, block: B:76:0x0167  */
    /* JADX WARN: Code duplicated, block: B:77:0x016c  */
    /* JADX WARN: Code duplicated, block: B:94:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x013e A[EDGE_INSN: B:95:0x013e->B:65:0x013e BREAK  A[LOOP:2: B:58:0x0125->B:63:0x0138], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: X */
    public final void m17180X(PlayerLyricsViewModel.C13896e c13896e, List<? extends ViewDataBinding> list, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, int[] iArr, int[] iArr2, boolean z10, FullWidthAlphaGradientFlexboxLayout.EnumC12078b enumC12078b) {
        LinkedHashMap linkedHashMap;
        C15588t0 c15588t0;
        CustomTextView customTextView;
        float scaleX;
        float f10;
        Iterator<T> it;
        int width;
        Object parent;
        ViewDataBinding viewDataBindingM11676o;
        AbstractC22739y9 abstractC22739y9;
        boolean z11;
        float fM17152d0;
        float[] fArrM17157m0;
        View view;
        C13583A c13583a = this;
        PlayerLyricsViewModel.C13896e c13896e2 = c13896e;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
        int i10 = 1;
        ViewDataBinding viewDataBinding = (ViewDataBinding) C10083v.m14457m0(list);
        if (c13896e2 == null || (linkedHashMap = c13896e2.f48414n) == null || (c15588t0 = (C15588t0) linkedHashMap.get(viewDataBinding)) == null) {
            return;
        }
        int iIntValue = ((Number) c15588t0.f52818a).intValue();
        Integer num = (Integer) c15588t0.f52819b;
        boolean z12 = Arrays.equals(iArr, c13583a.f47086P) || Arrays.equals(iArr, c13583a.f47095Y);
        FullWidthAlphaGradientFlexboxLayout.C12077a[] c12077aArrM16138z = fullWidthAlphaGradientFlexboxLayout2.m16138z(num, enumC12078b);
        int length = c12077aArrM16138z.length;
        int i11 = 0;
        int i12 = 0;
        while (i12 < length) {
            FullWidthAlphaGradientFlexboxLayout.C12077a c12077a = c12077aArrM16138z[i12];
            int i13 = i11 + 1;
            float f11 = 2.0f;
            int i14 = i10;
            if (i11 == c12077aArrM16138z.length - i10) {
                View childAt = fullWidthAlphaGradientFlexboxLayout2.getChildAt(iIntValue);
                if (iIntValue != c12077a.f43530d) {
                    if (viewDataBinding instanceof AbstractC21981G9) {
                        customTextView = ((AbstractC21981G9) viewDataBinding).f71722X;
                    } else if (viewDataBinding instanceof AbstractC21947E9) {
                        customTextView = ((AbstractC21947E9) viewDataBinding).f71577X;
                    } else if (viewDataBinding instanceof AbstractC22049K9) {
                        customTextView = ((AbstractC22049K9) viewDataBinding).f72054X;
                    } else {
                        C19981l.m26523e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordPronunciationBgBinding");
                        customTextView = ((AbstractC22015I9) viewDataBinding).f71868X;
                    }
                    C19981l.m26522d(customTextView);
                    kotlin.Pair pairM19458z = C15566i1.m19458z(customTextView, fullWidthAlphaGradientFlexboxLayout2);
                    int iIntValue2 = ((Number) pairM19458z.component1()).intValue();
                    ((Number) pairM19458z.component2()).intValue();
                    scaleX = iIntValue2 / fullWidthAlphaGradientFlexboxLayout2.getScaleX();
                    if (!z10) {
                        scaleX += customTextView.getWidth();
                    }
                    float f12 = scaleX;
                    float fMax = Math.max(fullWidthAlphaGradientFlexboxLayout2.getWidth(), fullWidthAlphaGradientFlexboxLayout2.getMeasuredWidth());
                    f10 = c13583a.f47098b0 / fMax;
                    it = list.iterator();
                    width = 0;
                    while (it.hasNext()) {
                        width += ((ViewDataBinding) it.next()).f31017d.getWidth();
                        customTextView = customTextView;
                    }
                    CustomTextView customTextView2 = customTextView;
                    C15566i1 c15566i1 = C15566i1.f52682b;
                    parent = customTextView2.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            viewDataBindingM11676o = null;
                            break;
                        }
                        view = (View) parent;
                        DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
                        viewDataBindingM11676o = ViewDataBinding.m11676o(view);
                        if (viewDataBindingM11676o instanceof AbstractC22739y9) {
                            break;
                        } else {
                            parent = view.getParent();
                        }
                    }
                    abstractC22739y9 = (AbstractC22739y9) viewDataBindingM11676o;
                    if (abstractC22739y9 != null || width >= abstractC22739y9.f75653X.getWidth()) {
                        z11 = 0;
                    } else {
                        z11 = i14;
                    }
                    fM17152d0 = (f12 / fMax) + m17152d0(f10, fullWidthAlphaGradientFlexboxLayout, c12077a, c13896e2, viewDataBinding, z11);
                    if (fM17152d0 == 0.0f) {
                        fArrM17157m0 = m17158n0(z10);
                    } else if (fM17152d0 == 1.0f) {
                        fArrM17157m0 = m17156l0(z10);
                    } else {
                        fArrM17157m0 = m17157m0(fM17152d0, f10, z10);
                    }
                    c12077a.m16140b(iArr2, fArrM17157m0, Float.valueOf(fM17152d0));
                } else {
                    ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                    if (viewGroup != null) {
                        if (!m17160r0(viewGroup, viewDataBinding != null ? m17161w0(viewDataBinding) : null)) {
                            if (viewDataBinding instanceof AbstractC21981G9) {
                                customTextView = ((AbstractC21981G9) viewDataBinding).f71722X;
                            } else if (viewDataBinding instanceof AbstractC21947E9) {
                                customTextView = ((AbstractC21947E9) viewDataBinding).f71577X;
                            } else if (viewDataBinding instanceof AbstractC22049K9) {
                                customTextView = ((AbstractC22049K9) viewDataBinding).f72054X;
                            } else {
                                C19981l.m26523e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordPronunciationBgBinding");
                                customTextView = ((AbstractC22015I9) viewDataBinding).f71868X;
                            }
                            C19981l.m26522d(customTextView);
                            kotlin.Pair pairM19458z2 = C15566i1.m19458z(customTextView, fullWidthAlphaGradientFlexboxLayout2);
                            int iIntValue3 = ((Number) pairM19458z2.component1()).intValue();
                            ((Number) pairM19458z2.component2()).intValue();
                            scaleX = iIntValue3 / fullWidthAlphaGradientFlexboxLayout2.getScaleX();
                            if (!z10) {
                                scaleX += customTextView.getWidth();
                            }
                            float f13 = scaleX;
                            float fMax2 = Math.max(fullWidthAlphaGradientFlexboxLayout2.getWidth(), fullWidthAlphaGradientFlexboxLayout2.getMeasuredWidth());
                            f10 = c13583a.f47098b0 / fMax2;
                            it = list.iterator();
                            width = 0;
                            while (it.hasNext()) {
                                width += ((ViewDataBinding) it.next()).f31017d.getWidth();
                                customTextView = customTextView;
                            }
                            CustomTextView customTextView3 = customTextView;
                            C15566i1 c15566i2 = C15566i1.f52682b;
                            parent = customTextView3.getParent();
                            while (true) {
                                if (parent instanceof View) {
                                    viewDataBindingM11676o = null;
                                    break;
                                }
                                view = (View) parent;
                                DataBinderMapperImpl dataBinderMapperImpl2 = C8878g.f31038a;
                                viewDataBindingM11676o = ViewDataBinding.m11676o(view);
                                if (viewDataBindingM11676o instanceof AbstractC22739y9) {
                                    break;
                                    break;
                                }
                                parent = view.getParent();
                            }
                            abstractC22739y9 = (AbstractC22739y9) viewDataBindingM11676o;
                            if (abstractC22739y9 != null) {
                                z11 = 0;
                            } else {
                                z11 = 0;
                            }
                            fM17152d0 = (f13 / fMax2) + m17152d0(f10, fullWidthAlphaGradientFlexboxLayout, c12077a, c13896e2, viewDataBinding, z11);
                            if (fM17152d0 == 0.0f) {
                                fArrM17157m0 = m17158n0(z10);
                            } else if (fM17152d0 == 1.0f) {
                                fArrM17157m0 = m17156l0(z10);
                            } else {
                                fArrM17157m0 = m17157m0(fM17152d0, f10, z10);
                            }
                            c12077a.m16140b(iArr2, fArrM17157m0, Float.valueOf(fM17152d0));
                        }
                    }
                    if (z10) {
                        f11 = z12 ? 1.0f : -1.0f;
                    } else if (z12) {
                        f11 = 0.0f;
                    }
                    c12077a.m16140b(iArr, null, Float.valueOf(f11));
                }
            } else {
                if (z10) {
                    f11 = z12 ? 1.0f : -1.0f;
                } else if (z12) {
                    f11 = 0.0f;
                }
                c12077a.m16140b(iArr, null, Float.valueOf(f11));
            }
            i12++;
            c13583a = this;
            c13896e2 = c13896e;
            fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
            i11 = i13;
            i10 = i14;
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m17181Y(AbstractC22535m9 abstractC22535m9, boolean z10, boolean z11) {
        int i10;
        int i11;
        int paddingLeft;
        int i12;
        int paddingRight;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        ArrayList arrayList;
        int i18;
        int i19;
        float f10;
        int i20;
        int i21 = 1;
        ValueAnimator valueAnimator = this.f47084N;
        int iM29134b = valueAnimator != null ? C22829a.m29134b(valueAnimator.getAnimatedFraction() * valueAnimator.getDuration()) : 0;
        int i22 = this.f47075E - iM29134b;
        if (i22 < 0) {
            return;
        }
        mo17196w();
        ArrayList arrayListM14392v = C10076o.m14392v(abstractC22535m9.f74667X, abstractC22535m9.f74668Y, abstractC22535m9.f74669Z);
        Iterator it = arrayListM14392v.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i10 = this.f47079I;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            C19981l.m26524f(next, "next(...)");
            ((ImageView) next).setImageTintList(ColorStateList.valueOf(i10));
        }
        if (z10) {
            Collections.reverse(arrayListM14392v);
        }
        ArrayList arrayList2 = new ArrayList();
        int iM29134b2 = C22829a.m29134b((this.f47075E + 750) / 3.0f);
        int size = arrayListM14392v.size();
        int i23 = iM29134b2;
        int i24 = 0;
        while (i24 < size) {
            if (i24 == 0) {
                i14 = i23;
                i15 = 0;
            } else if (i24 != i21) {
                int i25 = iM29134b2 * 2;
                i14 = this.f47075E - i25;
                i15 = i25;
            } else {
                i15 = iM29134b2;
                i14 = i23;
            }
            Object obj = arrayListM14392v.get(i24);
            C19981l.m26524f(obj, "get(...)");
            ImageView imageView = (ImageView) obj;
            int i26 = (i15 + i14) - iM29134b;
            int i27 = this.f47078H;
            if (i26 > 0) {
                if (i15 < iM29134b) {
                    float f11 = (iM29134b - i15) / i14;
                    i20 = i26;
                    f10 = f11;
                    i19 = 0;
                } else {
                    i19 = i15 - iM29134b;
                    f10 = 0.0f;
                    i20 = i14;
                }
                arrayList = arrayListM14392v;
                i16 = i14;
                float f12 = i14 / iM29134b2;
                float[] fArr = new float[2];
                fArr[0] = f10;
                fArr[i21] = f12;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
                i17 = i22;
                valueAnimatorOfFloat.setStartDelay(i19);
                valueAnimatorOfFloat.setDuration(i20);
                i18 = iM29134b2;
                valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.0f, 0.25f, 1.0f, 0.58f));
                valueAnimatorOfFloat.addUpdateListener(new n(i10, i27, imageView));
                arrayList2.add(valueAnimatorOfFloat);
                if (i24 == arrayList.size() - 1) {
                    float[] fArr2 = new float[2];
                    fArr2[0] = f12;
                    fArr2[i21] = 1.0f;
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fArr2);
                    valueAnimatorOfFloat2.setDuration(750L);
                    valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                    valueAnimatorOfFloat2.addUpdateListener(new j(i10, i27, imageView));
                    valueAnimatorOfFloat2.addListener(new k());
                    this.f47083M = valueAnimatorOfFloat2;
                }
            } else {
                i16 = i14;
                iM29134b = iM29134b;
                i17 = i22;
                arrayList = arrayListM14392v;
                i18 = iM29134b2;
                imageView.setImageTintList(ColorStateList.valueOf(i27));
            }
            i24++;
            i21 = i21;
            i22 = i17;
            iM29134b2 = i18;
            iM29134b = iM29134b;
            arrayListM14392v = arrayList;
            i23 = i16;
        }
        int i28 = i21;
        int i29 = i22;
        if (this.f47084N == null) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat3.setDuration(this.f47075E);
            valueAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat3.start();
            this.f47084N = valueAnimatorOfFloat3;
        }
        ConstraintLayout lyricsInstrumentalRoot = abstractC22535m9.f74670a0;
        C19981l.m26524f(lyricsInstrumentalRoot, "lyricsInstrumentalRoot");
        if (!lyricsInstrumentalRoot.isLaidOut() || lyricsInstrumentalRoot.isLayoutRequested()) {
            lyricsInstrumentalRoot.addOnLayoutChangeListener(new i(z10, z11));
        } else {
            int height = lyricsInstrumentalRoot.getHeight();
            ViewGroup.LayoutParams layoutParams = lyricsInstrumentalRoot.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            int i30 = height - (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
            ViewGroup.LayoutParams layoutParams2 = lyricsInstrumentalRoot.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            int paddingTop = ((i30 - (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0)) - lyricsInstrumentalRoot.getPaddingTop()) - lyricsInstrumentalRoot.getPaddingBottom();
            if (z10) {
                if (z11) {
                    int width = lyricsInstrumentalRoot.getWidth();
                    ViewGroup.LayoutParams layoutParams3 = lyricsInstrumentalRoot.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
                    i12 = width - (marginLayoutParams3 != null ? marginLayoutParams3.rightMargin : 0);
                    paddingRight = lyricsInstrumentalRoot.getPaddingRight();
                    i13 = i12 - paddingRight;
                } else {
                    ViewGroup.LayoutParams layoutParams4 = lyricsInstrumentalRoot.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
                    i11 = marginLayoutParams4 != null ? marginLayoutParams4.leftMargin : 0;
                    paddingLeft = lyricsInstrumentalRoot.getPaddingLeft();
                    i13 = paddingLeft + i11;
                }
            } else if (z11) {
                ViewGroup.LayoutParams layoutParams5 = lyricsInstrumentalRoot.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
                i11 = marginLayoutParams5 != null ? marginLayoutParams5.leftMargin : 0;
                paddingLeft = lyricsInstrumentalRoot.getPaddingLeft();
                i13 = paddingLeft + i11;
            } else {
                int width2 = lyricsInstrumentalRoot.getWidth();
                ViewGroup.LayoutParams layoutParams6 = lyricsInstrumentalRoot.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams6 = layoutParams6 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams6 : null;
                i12 = width2 - (marginLayoutParams6 != null ? marginLayoutParams6.rightMargin : 0);
                paddingRight = lyricsInstrumentalRoot.getPaddingRight();
                i13 = i12 - paddingRight;
            }
            lyricsInstrumentalRoot.setPivotX(i13);
            ViewGroup.LayoutParams layoutParams7 = lyricsInstrumentalRoot.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams7 = layoutParams7 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams7 : null;
            lyricsInstrumentalRoot.setPivotY((paddingTop / 2.0f) + lyricsInstrumentalRoot.getPaddingTop() + (marginLayoutParams7 != null ? marginLayoutParams7.topMargin : 0));
        }
        Property property = View.SCALE_X;
        float[] fArr3 = new float[3];
        fArr3[0] = lyricsInstrumentalRoot.getScaleX();
        fArr3[i28] = 1.2f;
        fArr3[2] = 1.0f;
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) property, fArr3);
        Property property2 = View.SCALE_Y;
        float[] fArr4 = new float[3];
        fArr4[0] = lyricsInstrumentalRoot.getScaleY();
        fArr4[i28] = 1.2f;
        fArr4[2] = 1.0f;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(lyricsInstrumentalRoot, propertyValuesHolderOfFloat, PropertyValuesHolder.ofFloat((Property<?, Float>) property2, fArr4));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new InterpolatorC7751a());
        objectAnimatorOfPropertyValuesHolder.setDuration(4000L);
        objectAnimatorOfPropertyValuesHolder.setStartDelay(0L);
        objectAnimatorOfPropertyValuesHolder.setRepeatMode(i28);
        objectAnimatorOfPropertyValuesHolder.addListener(new m());
        int startDelay = i29 / ((int) (objectAnimatorOfPropertyValuesHolder.getStartDelay() + objectAnimatorOfPropertyValuesHolder.getDuration()));
        if (startDelay > 0) {
            objectAnimatorOfPropertyValuesHolder.setDuration((long) (i29 / startDelay));
            objectAnimatorOfPropertyValuesHolder.setRepeatCount(startDelay - 1);
            arrayList2.add(objectAnimatorOfPropertyValuesHolder);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList2);
        animatorSet.addListener(new l());
        animatorSet.start();
        this.f47082L = animatorSet;
        if (this.f47107l.f47672V.f47577d == 2) {
            animatorSet.pause();
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m17182Z(a aVar, int i10) {
        if (aVar.f48240y.contains(AbstractC13826i1.f48230h) || !this.f47071A || m17159q0()) {
            return;
        }
        m17188j0(aVar, i10);
    }

    /* JADX INFO: renamed from: a0 */
    public final int m17183a0(int i10, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout) {
        int i11;
        float f10;
        PlayerLyricsViewModel.C13892a c13892a;
        SparseArray<PlayerLyricsViewModel.C13892a> sparseArray = this.f47100d0;
        LyricsAgent.LyricsAgentNative.EnumC15355b enumC15355b = (sparseArray == null || (c13892a = sparseArray.get(i10)) == null) ? null : c13892a.f48396b;
        LyricsAgent.LyricsAgentNative.EnumC15355b enumC15355b2 = LyricsAgent.LyricsAgentNative.EnumC15355b.Person;
        boolean z10 = false;
        boolean z11 = enumC15355b != enumC15355b2;
        boolean z12 = enumC15355b == enumC15355b2 && this.f47101e0 > 1;
        boolean z13 = fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 0 && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 0;
        if (fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 1 && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 1) {
            z10 = true;
        }
        if (m17187g0() && (z11 || z12)) {
            i11 = (z13 || z10) ? this.f47091U : this.f47092V;
        } else {
            i11 = this.f47090T;
        }
        if (i11 > 0) {
            return i11;
        }
        float paddingEnd = fullWidthAlphaGradientFlexboxLayout.getPaddingEnd() + fullWidthAlphaGradientFlexboxLayout.getPaddingStart();
        if (m17187g0() && (z11 || z12)) {
            Resources resources = fullWidthAlphaGradientFlexboxLayout.getResources();
            ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
            f10 = resources.getFloat(R.dimen.lyrics_karaoke_duet_line_width_percent);
        } else {
            f10 = 1.0f;
        }
        Resources resources2 = fullWidthAlphaGradientFlexboxLayout.getResources();
        C19981l.m26524f(resources2, "getResources(...)");
        float fM17190o0 = m17190o0(resources2, i10) + (paddingEnd * f10);
        return (z13 || z10) ? C22829a.m29134b(fM17190o0) : (int) fM17190o0;
    }

    /* JADX INFO: renamed from: b0 */
    public final ArrayMap m17184b0(LyricsWordVector lyricsWordVector, String str, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, int i10) {
        int i11;
        LyricsWord.LyricsWordNative lyricsWordNative;
        int i12;
        String str2;
        C13583A c13583a = this;
        boolean z10 = true;
        boolean z11 = i10 != R.layout.lyrics_word_pronunciation;
        ArrayMap arrayMap = new ArrayMap();
        boolean z12 = fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 1;
        boolean zM19366a = C15506L0.m19366a(str);
        boolean z13 = ((fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 0 && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 0) && !zM19366a) || ((fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 1 && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 0) && zM19366a) || (((fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 0 && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 1) && zM19366a) || ((fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 1 && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 1) && !zM19366a));
        int size = (int) lyricsWordVector.size();
        int i13 = 0;
        while (i13 < size) {
            LyricsWord.LyricsWordPtr lyricsWordPtr = lyricsWordVector.get(i13);
            C19981l.m26524f(lyricsWordPtr, "get(...)");
            LyricsWord.LyricsWordNative lyricsWordNative2 = lyricsWordPtr.get();
            StringBuilder sb2 = new StringBuilder();
            boolean z14 = i13 == 0 ? z10 : false;
            int i14 = size - 1;
            boolean z15 = i13 == i14 ? z10 : false;
            String str3 = "getHtmlLineText(...)";
            if (lyricsWordNative2.isWhitespace()) {
                sb2.append(lyricsWordNative2.getHtmlLineText());
                int i15 = i13;
                int i16 = i13 + 1;
                LyricsWord.LyricsWordNative lyricsWordNative3 = null;
                boolean z16 = false;
                while (true) {
                    if (i16 < size) {
                        String str4 = str3;
                        LyricsWord.LyricsWordPtr lyricsWordPtr2 = lyricsWordVector.get(i16);
                        C19981l.m26524f(lyricsWordPtr2, "get(...)");
                        LyricsWord.LyricsWordNative lyricsWordNative4 = lyricsWordPtr2.get();
                        if (lyricsWordNative4.isWhitespace()) {
                            String htmlLineText = lyricsWordNative4.getHtmlLineText();
                            lyricsWordNative3 = lyricsWordNative4;
                            str2 = str4;
                            C19981l.m26524f(htmlLineText, str2);
                            if (C1708A.m2880k0(htmlLineText).toString().length() == 0) {
                                if (!z13) {
                                    i16 = i15;
                                } else if (i16 < i14) {
                                    sb2.append(lyricsWordNative3.getHtmlLineText());
                                }
                                i11 = i16;
                                break;
                            }
                        } else {
                            lyricsWordNative3 = lyricsWordNative4;
                            str2 = str4;
                        }
                        if (lyricsWordNative3.isWhitespace() || !z16) {
                            sb2.append(lyricsWordNative3.getHtmlLineText());
                            if (!lyricsWordNative3.isWhitespace()) {
                                if (!z15) {
                                    z15 = i16 == i14;
                                }
                                z16 = true;
                            }
                            i15 = i16;
                            i16++;
                            str3 = str2;
                        }
                    }
                    i11 = i15;
                    break;
                }
                lyricsWordNative = lyricsWordNative3;
                z12 = z12;
            } else if (lyricsWordNative2.isWhitespace()) {
                z12 = z12;
                i11 = i13;
                lyricsWordNative = null;
            } else {
                if (z14 && !z13 && z12 != zM19366a) {
                    sb2.append(" ");
                }
                sb2.append(lyricsWordNative2.getHtmlLineText());
                int i17 = i13;
                int i18 = i13 + 1;
                int i19 = i17;
                while (true) {
                    int i20 = i19;
                    z12 = z12;
                    if (i18 < size) {
                        LyricsWord.LyricsWordPtr lyricsWordPtr3 = lyricsWordVector.get(i18);
                        C19981l.m26524f(lyricsWordPtr3, "get(...)");
                        LyricsWord.LyricsWordNative lyricsWordNative5 = lyricsWordPtr3.get();
                        if (lyricsWordNative5.isWhitespace()) {
                            String htmlLineText2 = lyricsWordNative5.getHtmlLineText();
                            C19981l.m26524f(htmlLineText2, "getHtmlLineText(...)");
                            if (C1708A.m2880k0(htmlLineText2).toString().length() == 0) {
                                if (!z13) {
                                    i18 = i20;
                                } else if (i18 < i14) {
                                    sb2.append(lyricsWordNative5.getHtmlLineText());
                                }
                                i11 = i18;
                                break;
                            }
                        }
                        if (lyricsWordNative5.isWhitespace()) {
                            sb2.append(lyricsWordNative5.getHtmlLineText());
                            int i21 = i18;
                            i18++;
                            i19 = i21;
                            z12 = z12;
                        }
                    }
                    i11 = i20;
                    break;
                }
                lyricsWordNative = lyricsWordNative2;
            }
            String string = sb2.toString();
            C19981l.m26524f(string, "toString(...)");
            if (C1708A.m2880k0(string).toString().length() == 0) {
                i13 = i11 + 1;
                z10 = true;
            } else {
                if (lyricsWordNative != null) {
                    ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(c13583a.f47109n, i10, c13583a.f47104h0.f75653X, false, C8878g.f31039b);
                    C19981l.m26522d(viewDataBindingM11715d);
                    CustomTextView customTextViewM17161w0 = m17161w0(viewDataBindingM11715d);
                    customTextViewM17161w0.setTextFuture(C23636b.m29979a(string, new C23636b.a(customTextViewM17161w0.getTextMetricsParams())));
                    i12 = size;
                    arrayMap.put(Integer.valueOf(lyricsWordNative.getBegin()), new PlayerLyricsViewModel.C13896e(lyricsWordNative.getLyricsLine().get().getLineId(), lyricsWordNative.getWordId(), C1708A.m2880k0(string).toString(), lyricsWordNative.getBegin(), lyricsWordNative.getDuration(), z11, viewDataBindingM11715d instanceof AbstractC22049K9 ? (AbstractC22049K9) viewDataBindingM11715d : null, viewDataBindingM11715d instanceof AbstractC22015I9 ? (AbstractC22015I9) viewDataBindingM11715d : null, 96));
                } else {
                    i12 = size;
                    C0532k.m1028e();
                }
                i13 = i11 + 1;
                size = i12;
                zM19366a = zM19366a;
                z10 = true;
                c13583a = this;
            }
        }
        Set setEntrySet = arrayMap.entrySet();
        C19981l.m26524f(setEntrySet, "<get-entries>(...)");
        C10083v.m14454j0(setEntrySet, null, null, null, null, 63);
        return arrayMap;
    }

    /* JADX WARN: Code duplicated, block: B:237:0x052a A[PHI: r32
      0x052a: PHI (r32v7 androidx.databinding.ViewDataBinding) = (r32v6 androidx.databinding.ViewDataBinding), (r32v9 androidx.databinding.ViewDataBinding) binds: [B:246:0x053c, B:235:0x0525] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:261:0x0579  */
    /* JADX WARN: Code duplicated, block: B:267:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:269:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:271:0x0602  */
    /* JADX WARN: Code duplicated, block: B:273:0x0608  */
    /* JADX WARN: Code duplicated, block: B:275:0x060e  */
    /* JADX WARN: Code duplicated, block: B:278:0x0621  */
    /* JADX WARN: Code duplicated, block: B:279:0x0623  */
    /* JADX WARN: Code duplicated, block: B:281:0x0626 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:282:0x0628  */
    /* JADX WARN: Code duplicated, block: B:284:0x0633  */
    /* JADX WARN: Code duplicated, block: B:286:0x063c  */
    /* JADX WARN: Code duplicated, block: B:289:0x0645  */
    /* JADX WARN: Code duplicated, block: B:291:0x064e  */
    /* JADX WARN: Code duplicated, block: B:306:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:308:0x06de  */
    /* JADX WARN: Code duplicated, block: B:309:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:312:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:315:0x0710  */
    /* JADX WARN: Code duplicated, block: B:338:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:340:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:341:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:343:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:348:0x0816  */
    /* JADX WARN: Code duplicated, block: B:351:0x0820  */
    /* JADX WARN: Code duplicated, block: B:354:0x0858  */
    /* JADX WARN: Code duplicated, block: B:355:0x085e  */
    /* JADX WARN: Code duplicated, block: B:358:0x0864  */
    /* JADX WARN: Code duplicated, block: B:360:0x086c  */
    /* JADX WARN: Code duplicated, block: B:363:0x0876  */
    /* JADX WARN: Code duplicated, block: B:365:0x087a  */
    /* JADX WARN: Code duplicated, block: B:85:0x01bf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v15, types: [T] */
    /* JADX WARN: Type inference failed for: r13v16, types: [com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout, com.google.android.flexbox.FlexboxLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r1v16, types: [T] */
    /* JADX WARN: Type inference failed for: r1v50, types: [T, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9, types: [androidx.databinding.ViewDataBinding] */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3, types: [androidx.databinding.ViewDataBinding] */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX INFO: renamed from: c0 */
    public final ArrayMap<Integer, PlayerLyricsViewModel.C13896e> m17185c0(LyricsWordVector lyricsWordVector, ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, int i10, final int i11, boolean z10, boolean z11) {
        int i12;
        boolean z12;
        LyricsWord.LyricsWordNative lyricsWordNative;
        boolean z13;
        int i13;
        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap2;
        LinkedList<C8544u> linkedList;
        LinkedHashMap linkedHashMap;
        int i14;
        int i15;
        Integer num;
        boolean z14;
        ViewDataBinding viewDataBinding;
        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap3;
        LinkedHashMap linkedHashMap2;
        LinkedHashMap linkedHashMap3;
        String str;
        StringBuilder sb2;
        ViewDataBinding element;
        ViewDataBinding viewDataBinding2;
        Float fValueOf;
        final C19964F c19964f;
        float fM17190o0;
        final ?? r13;
        ViewDataBinding viewDataBinding3;
        InterfaceC21233l interfaceC21233l;
        boolean z15;
        C19964F c19964f2;
        Integer numValueOf;
        ArrayList arrayListM17195v0;
        ArrayList arrayList;
        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap4;
        ViewDataBinding viewDataBinding4;
        C19964F c19964f3;
        PlayerLyricsViewModel.C13896e c13896e;
        View view;
        View view2;
        View view3;
        ArrayList arrayListM17195v1;
        View view4;
        LinkedHashMap linkedHashMap4;
        int i16;
        int i17;
        Integer num2;
        C19964F c19964f4;
        ArrayList arrayList2;
        String str2;
        ViewDataBinding viewDataBinding5;
        final PlayerLyricsViewModel.C13896e c13896e2;
        boolean z16;
        PlayerLyricsViewModel.C13896e c13896e3;
        Integer numValueOf2;
        ViewDataBinding viewDataBinding6;
        boolean z17;
        boolean z18;
        C19964F c19964f5;
        ViewDataBinding viewDataBinding7;
        PlayerLyricsViewModel.C13896e c13896e4;
        C19964F c19964f6;
        View view5;
        Integer num3;
        LinkedHashMap linkedHashMap5;
        LinearLayout linearLayout;
        LinkedHashMap linkedHashMap6;
        Integer numValueOf3;
        CustomTextView customTextView;
        TextPaint paint;
        CharSequence text;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewDataBinding viewDataBindingM11715d;
        Integer num4;
        ArrayList arrayList3;
        ViewGroup viewGroup3;
        PlayerLyricsViewModel.C13896e c13896e5;
        ?? r25;
        ?? r26;
        View view6;
        C13583A c13583a = this;
        LyricsWordVector lyricsWordVector2 = lyricsWordVector;
        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap5 = arrayMap;
        int i18 = i10;
        Integer num5 = 0;
        boolean z19 = true;
        boolean z20 = i18 != R.layout.lyrics_word_karaoke;
        fullWidthAlphaGradientFlexboxLayout.removeAllViews();
        fullWidthAlphaGradientFlexboxLayout.m16134v();
        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap6 = new ArrayMap<>();
        boolean z21 = (c13583a.m17187g0() && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 1) ? false : true;
        LinkedList linkedList2 = new LinkedList();
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        int size = (int) lyricsWordVector2.size();
        int i19 = 0;
        while (i19 < size) {
            Integer num6 = num5;
            LyricsWord.LyricsWordPtr lyricsWordPtr = lyricsWordVector2.get(i19);
            C19981l.m26524f(lyricsWordPtr, "get(...)");
            LyricsWord.LyricsWordNative lyricsWordNative2 = lyricsWordPtr.get();
            StringBuilder sb3 = new StringBuilder();
            boolean z22 = z19;
            int i20 = size - 1;
            boolean z23 = i19 == i20 ? z22 : false;
            if (lyricsWordNative2.isWhitespace()) {
                sb3.append(lyricsWordNative2.getHtmlLineText());
                i12 = i19;
                i13 = i19 + 1;
                z12 = z23;
                lyricsWordNative = null;
                boolean z24 = false;
                boolean z25 = false;
                while (true) {
                    if (i13 < size) {
                        LyricsWord.LyricsWordPtr lyricsWordPtr2 = lyricsWordVector2.get(i13);
                        C19981l.m26524f(lyricsWordPtr2, "get(...)");
                        lyricsWordNative = lyricsWordPtr2.get();
                        if (lyricsWordNative.isWhitespace()) {
                            String htmlLineText = lyricsWordNative.getHtmlLineText();
                            C19981l.m26524f(htmlLineText, "getHtmlLineText(...)");
                            if (C1708A.m2880k0(htmlLineText).toString().length() == 0) {
                                if (!z21) {
                                    i13 = i12;
                                } else if (i13 < i20) {
                                    sb3.append(lyricsWordNative.getHtmlLineText());
                                } else {
                                    Unit unit = Unit.f64582a;
                                }
                                i12 = i13;
                                z13 = z22;
                            }
                        }
                        if (lyricsWordNative.isWhitespace() || !z24) {
                            sb3.append(lyricsWordNative.getHtmlLineText());
                            if (lyricsWordNative.isWhitespace()) {
                                z25 = z22;
                            } else {
                                if (!z12) {
                                    z12 = i13 == i20 ? z22 : false;
                                }
                                z24 = z22;
                            }
                            i12 = i13;
                            i13++;
                        }
                    }
                    z13 = z25;
                }
            } else if (lyricsWordNative2.isWhitespace()) {
                i12 = i19;
                z12 = z23;
                lyricsWordNative = null;
                z13 = false;
            } else {
                sb3.append(lyricsWordNative2.getHtmlLineText());
                int i21 = i19;
                i13 = i19 + 1;
                boolean z26 = false;
                while (true) {
                    i12 = i21;
                    z13 = z26;
                    if (i13 < size) {
                        LyricsWord.LyricsWordPtr lyricsWordPtr3 = lyricsWordVector2.get(i13);
                        C19981l.m26524f(lyricsWordPtr3, "get(...)");
                        LyricsWord.LyricsWordNative lyricsWordNative3 = lyricsWordPtr3.get();
                        if (lyricsWordNative3.isWhitespace()) {
                            String htmlLineText2 = lyricsWordNative3.getHtmlLineText();
                            C19981l.m26524f(htmlLineText2, "getHtmlLineText(...)");
                            if (C1708A.m2880k0(htmlLineText2).toString().length() == 0) {
                                if (!z21) {
                                    i13 = i12;
                                } else if (i13 < i20) {
                                    sb3.append(lyricsWordNative3.getHtmlLineText());
                                } else {
                                    Unit unit2 = Unit.f64582a;
                                }
                                z12 = z23;
                                lyricsWordNative = lyricsWordNative2;
                                i12 = i13;
                                z13 = z22;
                            }
                        }
                        if (lyricsWordNative3.isWhitespace()) {
                            sb3.append(lyricsWordNative3.getHtmlLineText());
                            i21 = i13;
                            i13++;
                            z26 = z22;
                        }
                    }
                    z12 = z23;
                    lyricsWordNative = lyricsWordNative2;
                }
            }
            String string = sb3.toString();
            C19981l.m26524f(string, "toString(...)");
            if (C1708A.m2880k0(string).toString().length() == 0) {
                i19 = i12 + 1;
                num5 = num6;
                z19 = z22;
            } else {
                if (lyricsWordNative != null) {
                    PlayerLyricsViewModel.C13896e c13896e6 = arrayMap5 != null ? arrayMap5.get(Integer.valueOf(lyricsWordNative.getBegin())) : null;
                    boolean z27 = (c13896e6 == null || C1708A.m2860Q(c13896e6.f48403c)) ? false : z22;
                    if (z20) {
                        if (c13896e6 != null) {
                            viewDataBinding = c13896e6.f48410j;
                        } else {
                            viewDataBinding = null;
                        }
                    } else if (c13896e6 != null) {
                        viewDataBinding = c13896e6.f48409i;
                    } else {
                        viewDataBinding = null;
                    }
                    if (z10 != z11 || z27) {
                        arrayMap3 = arrayMap6;
                        i14 = size;
                    } else {
                        arrayMap3 = arrayMap6;
                        if (viewDataBinding != null) {
                            View view7 = viewDataBinding.f31017d;
                            i14 = size;
                            if (view7 != null) {
                                view7.setVisibility(4);
                                Unit unit3 = Unit.f64582a;
                            }
                        } else {
                            i14 = size;
                        }
                        if (viewDataBinding != null && (view6 = viewDataBinding.f31017d) != null) {
                            ViewGroup.LayoutParams layoutParams = view6.getLayoutParams();
                            if (layoutParams == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                            layoutParams.height = 0;
                            view6.setLayoutParams(layoutParams);
                            Unit unit4 = Unit.f64582a;
                        }
                    }
                    boolean z28 = z12;
                    int wordId = lyricsWordNative.getWordId();
                    LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                    LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                    AbstractC22739y9 abstractC22739y9 = c13583a.f47104h0;
                    final boolean z29 = z27;
                    LayoutInflater layoutInflater = c13583a.f47109n;
                    if (z13 || z28) {
                        linkedHashMap2 = linkedHashMap9;
                    } else {
                        linkedHashMap2 = linkedHashMap9;
                        if (!C15509M0.a.m19370a(string, C15509M0.f52533e)) {
                            ViewDataBinding viewDataBindingM11715d2 = C8878g.m11715d(layoutInflater, i18, z29 ? abstractC22739y9.f75653X : null, false, C8878g.f31039b);
                            viewDataBindingM11715d2.m11694n();
                            linkedList2.offer(new C8544u(Integer.valueOf(wordId), string, viewDataBindingM11715d2));
                            if (z29 && c13896e6 != null) {
                                linkedHashMap7.put(Integer.valueOf(c13896e6.f48404d), !z20 ? c13896e6.f48409i : c13896e6.f48410j);
                            }
                            viewDataBinding4 = viewDataBindingM11715d2;
                            linkedList = linkedList2;
                            linkedHashMap = linkedHashMap7;
                            str = string;
                            linkedHashMap3 = linkedHashMap8;
                            c13896e = c13896e6;
                            i15 = i12;
                            linkedHashMap4 = linkedHashMap2;
                            arrayMap4 = arrayMap3;
                            i14 = i14;
                            z15 = z29;
                            num = num6;
                            arrayListM17195v1 = null;
                            num2 = null;
                            z14 = false;
                            view = null;
                            i17 = 0;
                            i16 = 0;
                        }
                        if (viewDataBinding4 != null) {
                            CustomTextView customTextViewM17161w0 = m17161w0(viewDataBinding4);
                            customTextViewM17161w0.setTextFuture(C23636b.m29979a(str, new C23636b.a(customTextViewM17161w0.getTextMetricsParams())));
                        }
                        LyricsWord.LyricsWordNative lyricsWordNative4 = lyricsWordNative;
                        int lineId = lyricsWordNative4.getLyricsLine().get().getLineId();
                        String string2 = C1708A.m2880k0(str).toString();
                        int begin = lyricsWordNative4.getBegin();
                        int duration = lyricsWordNative4.getDuration();
                        if (viewDataBinding4 instanceof AbstractC21981G9) {
                            r25 = (AbstractC21981G9) viewDataBinding4;
                        } else {
                            r25 = view;
                        }
                        if (viewDataBinding4 instanceof AbstractC21947E9) {
                            r26 = (AbstractC21947E9) viewDataBinding4;
                        } else {
                            r26 = view;
                        }
                        c13896e5 = new PlayerLyricsViewModel.C13896e(lineId, wordId, string2, begin, duration, i17, i16, z20, r25, r26);
                        if (arrayListM17195v1 != null) {
                            c13896e5.f48411k = arrayListM17195v1;
                        }
                        if (num2 != null) {
                            c13896e5.f48412l = num2;
                            c13896e5.f48413m = true;
                        }
                        c13896e5.f48414n.putAll(linkedHashMap3);
                        arrayMap2 = arrayMap4;
                        arrayMap2.put(Integer.valueOf(wordId), c13896e5);
                        if (z15 && c13896e != null) {
                            c13896e.f48414n.putAll(linkedHashMap4);
                        }
                        Unit unit5 = Unit.f64582a;
                    }
                    boolean zIsEmpty = linkedList2.isEmpty();
                    linkedList = linkedList2;
                    LinkedHashMap linkedHashMap10 = linkedHashMap7;
                    AbstractC21947E9 abstractC21947E9 = c13583a.f47103g0;
                    AbstractC21981G9 abstractC21981G9 = c13583a.f47102f0;
                    Set<Character.UnicodeBlock> set = f47068j0;
                    Set<Character.UnicodeBlock> set2 = f47070l0;
                    Set<Character.UnicodeBlock> set3 = f47069k0;
                    i15 = i12;
                    if (zIsEmpty) {
                        int duration2 = lyricsWordNative.getDuration();
                        int length = C1708A.m2880k0(string).toString().length();
                        Set<Character.UnicodeBlock> set4 = C15509M0.f52533e;
                        boolean zM19370a = C15509M0.a.m19370a(string, set3);
                        boolean zM19370a2 = C15509M0.a.m19370a(string, set2);
                        boolean zM19370a3 = C15509M0.a.m19370a(string, set);
                        boolean z30 = length == z22;
                        boolean z31 = duration2 < 1000 || length > 7 || z20;
                        if (z29) {
                            fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
                            viewGroup = ((AbstractC22739y9) C8878g.m11715d(layoutInflater, R.layout.lyrics_pronunciation_vertical_group, fullWidthAlphaGradientFlexboxLayout2, true, C8878g.f31039b)).f75653X;
                            C19981l.m26522d(viewGroup);
                        } else {
                            fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
                            viewGroup = fullWidthAlphaGradientFlexboxLayout2;
                        }
                        if ((!zM19370a3 || z30) && !(z31 == 0 && !zM19370a && zM19370a2 == 0)) {
                            viewGroup2 = viewGroup;
                            str = string;
                            viewDataBindingM11715d = C8878g.m11715d(layoutInflater, i10, viewGroup2, true, C8878g.f31039b);
                            viewDataBindingM11715d.m11694n();
                            num4 = num6;
                            linkedHashMap8.put(viewDataBindingM11715d, new C15588t0(num4, Integer.valueOf(fullWidthAlphaGradientFlexboxLayout2.getFlexItemCount() - 1)));
                            arrayList3 = null;
                        } else {
                            CustomTextView customTextViewM17161w1 = m17161w0(!z20 ? abstractC21981G9 : abstractC21947E9);
                            float fMeasureText = customTextViewM17161w1.getPaint().measureText(string);
                            Resources resources = customTextViewM17161w1.getResources();
                            C19981l.m26524f(resources, "getResources(...)");
                            if ((fMeasureText <= c13583a.m17190o0(resources, i11) || z29) && z30 == 0) {
                                AbstractC22464i9 abstractC22464i9 = (AbstractC22464i9) C8878g.m11715d(layoutInflater, R.layout.lyrics_karaoke_non_breaking_span, viewGroup, true, C8878g.f31039b);
                                abstractC22464i9.f74317X.setLayoutDirection(C15506L0.m19366a(string) ? 1 : 0);
                                viewGroup3 = abstractC22464i9.f74317X;
                            } else {
                                viewGroup3 = viewGroup;
                            }
                            ViewGroup viewGroup4 = viewGroup;
                            str = string;
                            ArrayList arrayListM17195v2 = m17195v0(str, (z31 || zM19370a || zM19370a2) ? false : true, viewGroup3, i10, new C2996b0(c13583a, 7), new C13831l(i11, 0, fullWidthAlphaGradientFlexboxLayout2, linkedHashMap8));
                            Unit unit6 = Unit.f64582a;
                            arrayList3 = arrayListM17195v2;
                            viewGroup2 = viewGroup4;
                            num4 = num6;
                            viewDataBindingM11715d = null;
                        }
                        if (z29 && viewDataBinding != null) {
                            viewGroup2.addView(viewDataBinding.f31017d);
                            linkedHashMap2.put(viewDataBinding, new C15588t0(num4, Integer.valueOf(fullWidthAlphaGradientFlexboxLayout2.getFlexItemCount() - 1)));
                        }
                        linkedHashMap4 = linkedHashMap2;
                        arrayListM17195v1 = arrayList3;
                        i17 = duration2;
                        c13896e = c13896e6;
                        num = num4;
                        arrayMap4 = arrayMap3;
                        z15 = z29;
                        linkedHashMap = linkedHashMap10;
                        z14 = false;
                        view = null;
                        viewDataBinding4 = viewDataBindingM11715d;
                        linkedHashMap3 = linkedHashMap8;
                        i16 = length;
                        num2 = null;
                    } else {
                        LinkedHashMap linkedHashMap11 = linkedHashMap2;
                        i14 = i14;
                        linkedList = linkedList;
                        LinkedHashMap linkedHashMap12 = linkedHashMap10;
                        Integer num7 = num6;
                        linkedHashMap3 = linkedHashMap8;
                        ViewDataBinding viewDataBinding8 = viewDataBinding;
                        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap7 = arrayMap3;
                        String str3 = string;
                        final StringBuilder sb4 = new StringBuilder();
                        int i22 = 0;
                        for (C8544u c8544u : linkedList) {
                            int iIntValue = ((Number) c8544u.f29533a).intValue();
                            sb4.append((String) c8544u.f29534b);
                            PlayerLyricsViewModel.C13896e c13896e7 = arrayMap7.get(Integer.valueOf(iIntValue));
                            i22 += c13896e7 != null ? c13896e7.f48405e : 0;
                        }
                        sb4.append(str3);
                        int duration3 = lyricsWordNative.getDuration() + i22;
                        String string3 = sb4.toString();
                        C19981l.m26524f(string3, "toString(...)");
                        int length2 = C1708A.m2880k0(string3).toString().length();
                        if (!z29 || c13896e6 == null) {
                            str = str3;
                            sb2 = null;
                        } else {
                            sb2 = new StringBuilder();
                            for (ViewDataBinding viewDataBinding9 : linkedHashMap12.values()) {
                                if (viewDataBinding9 == null || (text = m17161w0(viewDataBinding9).getText()) == null) {
                                    text = "";
                                }
                                String str4 = str3;
                                sb2.append(text);
                                str3 = str4;
                            }
                            str = str3;
                            sb2.append(c13896e6.f48403c);
                        }
                        Set<Character.UnicodeBlock> set5 = C15509M0.f52533e;
                        boolean zM19370a4 = C15509M0.a.m19370a(sb4, set3);
                        boolean zM19370a5 = C15509M0.a.m19370a(sb4, set2);
                        boolean z32 = C1708A.m2880k0(str).toString().length() == 1;
                        boolean zM19370a6 = C15509M0.a.m19370a(sb4, set);
                        boolean z33 = duration3 < 1000 || length2 > 7 || z20;
                        boolean z34 = (z33 || zM19370a4 || zM19370a5) ? false : true;
                        if ((!zM19370a6 || z32) && (z33 || zM19370a4 || zM19370a5)) {
                            element = C8878g.m11715d(layoutInflater, i10, z29 ? abstractC22739y9.f75653X : null, false, C8878g.f31039b);
                            element.m11694n();
                        } else {
                            element = !z20 ? abstractC21981G9 : abstractC21947E9;
                        }
                        C19981l.m26524f(element, "element");
                        CustomTextView customTextViewM17161w2 = m17161w0(element);
                        float fMeasureText2 = customTextViewM17161w2.getPaint().measureText(sb4.toString());
                        if (sb2 != null) {
                            if (z20) {
                                viewDataBinding2 = element;
                                ViewDataBinding viewDataBinding10 = c13896e6 != null ? c13896e6.f48410j : null;
                                AbstractC22015I9 abstractC22015I9 = viewDataBinding10 instanceof AbstractC22015I9 ? (AbstractC22015I9) viewDataBinding10 : null;
                                if (abstractC22015I9 != null) {
                                    customTextView = abstractC22015I9.f71868X;
                                } else {
                                    customTextView = null;
                                }
                            } else {
                                ViewDataBinding viewDataBinding11 = c13896e6 != null ? c13896e6.f48409i : null;
                                viewDataBinding2 = element;
                                AbstractC22049K9 abstractC22049K9 = viewDataBinding11 instanceof AbstractC22049K9 ? (AbstractC22049K9) viewDataBinding11 : null;
                                if (abstractC22049K9 != null) {
                                    customTextView = abstractC22049K9.f72054X;
                                } else {
                                    customTextView = null;
                                }
                            }
                            if (customTextView != null && (paint = customTextView.getPaint()) != null) {
                                fValueOf = Float.valueOf(paint.measureText(sb2.toString()));
                            }
                            c19964f = new C19964F();
                            Resources resources2 = customTextViewM17161w2.getResources();
                            C19981l.m26524f(resources2, "getResources(...)");
                            fM17190o0 = c13583a.m17190o0(resources2, i11);
                            if (fMeasureText2 <= fM17190o0 || (fValueOf != null && fValueOf.floatValue() > fM17190o0)) {
                                ?? r14 = fullWidthAlphaGradientFlexboxLayout;
                                c19964f.f64587a = r14;
                                r13 = r14;
                            } else {
                                FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout3 = fullWidthAlphaGradientFlexboxLayout;
                                AbstractC22464i9 abstractC22464i10 = (AbstractC22464i9) C8878g.m11715d(layoutInflater, R.layout.lyrics_karaoke_non_breaking_span, fullWidthAlphaGradientFlexboxLayout3, true, C8878g.f31039b);
                                abstractC22464i10.f74317X.setLayoutDirection(C15506L0.m19366a(sb4.toString()) ? 1 : 0);
                                c19964f.f64587a = abstractC22464i10.f74317X;
                                r13 = fullWidthAlphaGradientFlexboxLayout3;
                            }
                            final C19964F c19964f7 = new C19964F();
                            c19964f7.f64587a = c19964f.f64587a;
                            viewDataBinding3 = viewDataBinding2;
                            interfaceC21233l = new InterfaceC21233l() { // from class: com.apple.android.music.player.m
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r7v2, types: [T, android.widget.LinearLayout] */
                                @Override // p803oi.InterfaceC21233l
                                public final Object invoke(Object obj) {
                                    ViewDataBinding viewDataBinding12 = (ViewDataBinding) obj;
                                    if (z29) {
                                        C13583A c13583a2 = this;
                                        LinearLayout lyricsPronunciationVerticalContainer = ((AbstractC22739y9) C8878g.m11715d(c13583a2.f47109n, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) c19964f.f64587a, true, C8878g.f31039b)).f75653X;
                                        C19981l.m26524f(lyricsPronunciationVerticalContainer, "lyricsPronunciationVerticalContainer");
                                        AbstractC22464i9 abstractC22464i11 = (AbstractC22464i9) C8878g.m11715d(c13583a2.f47109n, R.layout.lyrics_karaoke_non_breaking_span, lyricsPronunciationVerticalContainer, true, C8878g.f31039b);
                                        abstractC22464i11.f74317X.setLayoutDirection(C15506L0.m19366a(sb4.toString()) ? 1 : 0);
                                        if (viewDataBinding12 != null) {
                                            lyricsPronunciationVerticalContainer.addView(viewDataBinding12.f31017d);
                                        }
                                        c19964f7.f64587a = abstractC22464i11.f74317X;
                                    }
                                    return Unit.f64582a;
                                }
                            };
                            z15 = z29;
                            c19964f2 = c19964f7;
                            int i23 = this.f47093W;
                            this.f47093W = i23 + 1;
                            numValueOf = Integer.valueOf(i23);
                            arrayListM17195v0 = null;
                            while (!linkedList.isEmpty()) {
                                c19964f4 = c19964f;
                                C8544u c8544u2 = (C8544u) linkedList.poll();
                                arrayList2 = arrayListM17195v0;
                                int iIntValue2 = ((Number) c8544u2.f29533a).intValue();
                                str2 = (String) c8544u2.f29534b;
                                viewDataBinding5 = (ViewDataBinding) c8544u2.f29535c;
                                c13896e2 = arrayMap7.get(Integer.valueOf(iIntValue2));
                                if (c13896e2 != null) {
                                    c13896e2.f48406f = duration3;
                                    Unit unit7 = Unit.f64582a;
                                }
                                if (c13896e2 != null) {
                                    c13896e2.f48407g = length2;
                                    Unit unit8 = Unit.f64582a;
                                }
                                if (c13896e2 != null) {
                                    c13896e2.f48412l = numValueOf;
                                    Unit unit9 = Unit.f64582a;
                                }
                                if (c13896e2 != null) {
                                    Unit unit10 = Unit.f64582a;
                                }
                                Integer num8 = numValueOf;
                                if (C1708A.m2880k0(str2).toString().length() == 1) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                if (arrayMap != null) {
                                    if (c13896e2 != null) {
                                        numValueOf3 = Integer.valueOf(c13896e2.f48404d);
                                    } else {
                                        numValueOf3 = null;
                                    }
                                    c13896e3 = arrayMap.get(numValueOf3);
                                } else {
                                    c13896e3 = null;
                                }
                                boolean z35 = z16;
                                if (c13896e2 != null) {
                                    numValueOf2 = Integer.valueOf(c13896e2.f48404d);
                                } else {
                                    numValueOf2 = null;
                                }
                                LinkedHashMap linkedHashMap13 = linkedHashMap12;
                                viewDataBinding6 = (ViewDataBinding) linkedHashMap13.get(numValueOf2);
                                if ((zM19370a6 || z35) && (z33 || zM19370a4 || zM19370a5)) {
                                    z17 = z34;
                                    z18 = zM19370a4;
                                    c19964f5 = c19964f4;
                                    viewDataBinding7 = viewDataBinding6;
                                    c13896e4 = c13896e3;
                                    c19964f6 = c19964f2;
                                    if (z15) {
                                        linearLayout = ((AbstractC22739y9) C8878g.m11715d(layoutInflater, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) c19964f5.f64587a, false, C8878g.f31039b)).f75653X;
                                        linearLayout.addView(viewDataBinding5.f31017d);
                                        view5 = linearLayout;
                                        if (viewDataBinding7 != null) {
                                            linearLayout.addView(viewDataBinding7.f31017d);
                                            view5 = linearLayout;
                                        }
                                    } else {
                                        view5 = viewDataBinding5.f31017d;
                                    }
                                    C19981l.m26522d(view5);
                                    ((ViewGroup) c19964f5.f64587a).addView(view5);
                                    int flexItemCount = r13.getFlexItemCount() - 1;
                                    if (c13896e2 != null || (linkedHashMap5 = c13896e2.f48414n) == null) {
                                        num3 = num7;
                                    } else {
                                        num3 = num7;
                                    }
                                    arrayListM17195v0 = arrayList2;
                                } else {
                                    interfaceC21233l.invoke(viewDataBinding6);
                                    z17 = z34;
                                    z18 = zM19370a4;
                                    c19964f5 = c19964f4;
                                    viewDataBinding7 = viewDataBinding6;
                                    c19964f6 = c19964f2;
                                    c13896e4 = c13896e3;
                                    arrayListM17195v0 = m17195v0(str2, z17, (ViewGroup) c19964f2.f64587a, i10, new C6121p5(this, 4), new InterfaceC21237p(c13896e2, i11) { // from class: com.apple.android.music.player.n

                                        /* JADX INFO: renamed from: b */
                                        public final /* synthetic */ PlayerLyricsViewModel.C13896e f48312b;

                                        @Override // p803oi.InterfaceC21237p
                                        public final Object invoke(Object obj, Object obj2) {
                                            LinkedHashMap linkedHashMap14;
                                            ViewDataBinding charBinding = (ViewDataBinding) obj;
                                            CharSequence charText = (CharSequence) obj2;
                                            C19981l.m26525g(charBinding, "charBinding");
                                            C19981l.m26525g(charText, "charText");
                                            int flexItemCount2 = this.f48311a.getFlexItemCount() - 1;
                                            PlayerLyricsViewModel.C13896e c13896e8 = this.f48312b;
                                            if (c13896e8 != null && (linkedHashMap14 = c13896e8.f48414n) != null) {
                                            }
                                            charText.toString();
                                            return Unit.f64582a;
                                        }
                                    });
                                    arrayListM17195v0.size();
                                    if (c13896e2 != null) {
                                        c13896e2.f48409i = null;
                                        Unit unit11 = Unit.f64582a;
                                    }
                                    if (c13896e2 != null) {
                                        c13896e2.f48411k = arrayListM17195v0;
                                        Unit unit12 = Unit.f64582a;
                                    }
                                    num3 = num7;
                                }
                                if (!z15 && viewDataBinding7 != null) {
                                    int flexItemCount2 = r13.getFlexItemCount() - 1;
                                    if (c13896e4 != null && (linkedHashMap6 = c13896e4.f48414n) != null) {
                                    }
                                }
                                boolean z36 = z18;
                                z34 = z17;
                                interfaceC21233l = interfaceC21233l;
                                zM19370a4 = z36;
                                c19964f = c19964f5;
                                c19964f2 = c19964f6;
                                num7 = num3;
                                length2 = length2;
                                c13896e6 = c13896e6;
                                duration3 = duration3;
                                arrayMap7 = arrayMap7;
                                numValueOf = num8;
                                linkedHashMap12 = linkedHashMap13;
                                viewDataBinding3 = viewDataBinding3;
                            }
                            boolean z37 = zM19370a4;
                            InterfaceC21233l interfaceC21233l2 = interfaceC21233l;
                            boolean z38 = z34;
                            Integer num9 = numValueOf;
                            arrayList = arrayListM17195v0;
                            arrayMap4 = arrayMap7;
                            int i24 = duration3;
                            int i25 = length2;
                            viewDataBinding4 = viewDataBinding3;
                            linkedHashMap = linkedHashMap12;
                            C19964F c19964f8 = c19964f2;
                            c19964f3 = c19964f;
                            c13896e = c13896e6;
                            num = num7;
                            if ((zM19370a6 || z32) && (z33 || z37 || zM19370a5)) {
                                view = null;
                                view2 = viewDataBinding4.f31017d;
                                if (z15) {
                                    z14 = false;
                                    LinearLayout linearLayout2 = ((AbstractC22739y9) C8878g.m11715d(layoutInflater, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) c19964f3.f64587a, false, C8878g.f31039b)).f75653X;
                                    linearLayout2.addView(view2);
                                    if (viewDataBinding8 != 0) {
                                        view4 = viewDataBinding8.f31017d;
                                    } else {
                                        view4 = view;
                                    }
                                    linearLayout2.addView(view4);
                                    view3 = linearLayout2;
                                } else {
                                    z14 = false;
                                    view3 = view2;
                                }
                                C19981l.m26522d(view3);
                                ((ViewGroup) c19964f3.f64587a).addView(view3);
                                linkedHashMap3.put(viewDataBinding4, new C15588t0(num, Integer.valueOf(r13.getFlexItemCount() - 1)));
                                arrayListM17195v1 = arrayList;
                            } else {
                                viewDataBinding8 = viewDataBinding8;
                                interfaceC21233l2.invoke(viewDataBinding8);
                                linkedHashMap3 = linkedHashMap3;
                                str = str;
                                view = null;
                                arrayListM17195v1 = m17195v0(str, z38, (ViewGroup) c19964f8.f64587a, i10, new C5553Q(this, 3), new C0305b(i11, 1, r13, linkedHashMap3));
                                Unit unit13 = Unit.f64582a;
                                viewDataBinding4 = null;
                                z14 = false;
                            }
                            if (z15 || viewDataBinding8 == null) {
                                linkedHashMap4 = linkedHashMap11;
                            } else {
                                linkedHashMap4 = linkedHashMap11;
                                linkedHashMap4.put(viewDataBinding8, new C15588t0(num, Integer.valueOf(r13.getFlexItemCount() - 1)));
                            }
                            i16 = i25;
                            i17 = i24;
                            num2 = num9;
                        } else {
                            viewDataBinding2 = element;
                        }
                        fValueOf = null;
                        c19964f = new C19964F();
                        Resources resources3 = customTextViewM17161w2.getResources();
                        C19981l.m26524f(resources3, "getResources(...)");
                        fM17190o0 = c13583a.m17190o0(resources3, i11);
                        if (fMeasureText2 <= fM17190o0) {
                            ?? r15 = fullWidthAlphaGradientFlexboxLayout;
                            c19964f.f64587a = r15;
                            r13 = r15;
                        } else {
                            ?? r16 = fullWidthAlphaGradientFlexboxLayout;
                            c19964f.f64587a = r16;
                            r13 = r16;
                        }
                        final C19964F c19964f9 = new C19964F();
                        c19964f9.f64587a = c19964f.f64587a;
                        viewDataBinding3 = viewDataBinding2;
                        interfaceC21233l = new InterfaceC21233l() { // from class: com.apple.android.music.player.m
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r7v2, types: [T, android.widget.LinearLayout] */
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj) {
                                ViewDataBinding viewDataBinding12 = (ViewDataBinding) obj;
                                if (z29) {
                                    C13583A c13583a2 = this;
                                    LinearLayout lyricsPronunciationVerticalContainer = ((AbstractC22739y9) C8878g.m11715d(c13583a2.f47109n, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) c19964f.f64587a, true, C8878g.f31039b)).f75653X;
                                    C19981l.m26524f(lyricsPronunciationVerticalContainer, "lyricsPronunciationVerticalContainer");
                                    AbstractC22464i9 abstractC22464i11 = (AbstractC22464i9) C8878g.m11715d(c13583a2.f47109n, R.layout.lyrics_karaoke_non_breaking_span, lyricsPronunciationVerticalContainer, true, C8878g.f31039b);
                                    abstractC22464i11.f74317X.setLayoutDirection(C15506L0.m19366a(sb4.toString()) ? 1 : 0);
                                    if (viewDataBinding12 != null) {
                                        lyricsPronunciationVerticalContainer.addView(viewDataBinding12.f31017d);
                                    }
                                    c19964f9.f64587a = abstractC22464i11.f74317X;
                                }
                                return Unit.f64582a;
                            }
                        };
                        z15 = z29;
                        c19964f2 = c19964f9;
                        int i26 = this.f47093W;
                        this.f47093W = i26 + 1;
                        numValueOf = Integer.valueOf(i26);
                        arrayListM17195v0 = null;
                        while (!linkedList.isEmpty()) {
                            c19964f4 = c19964f;
                            C8544u c8544u3 = (C8544u) linkedList.poll();
                            arrayList2 = arrayListM17195v0;
                            int iIntValue3 = ((Number) c8544u3.f29533a).intValue();
                            str2 = (String) c8544u3.f29534b;
                            viewDataBinding5 = (ViewDataBinding) c8544u3.f29535c;
                            c13896e2 = arrayMap7.get(Integer.valueOf(iIntValue3));
                            if (c13896e2 != null) {
                                c13896e2.f48406f = duration3;
                                Unit unit14 = Unit.f64582a;
                            }
                            if (c13896e2 != null) {
                                c13896e2.f48407g = length2;
                                Unit unit15 = Unit.f64582a;
                            }
                            if (c13896e2 != null) {
                                c13896e2.f48412l = numValueOf;
                                Unit unit16 = Unit.f64582a;
                            }
                            if (c13896e2 != null) {
                                Unit unit17 = Unit.f64582a;
                            }
                            Integer num10 = numValueOf;
                            if (C1708A.m2880k0(str2).toString().length() == 1) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (arrayMap != null) {
                                if (c13896e2 != null) {
                                    numValueOf3 = Integer.valueOf(c13896e2.f48404d);
                                } else {
                                    numValueOf3 = null;
                                }
                                c13896e3 = arrayMap.get(numValueOf3);
                            } else {
                                c13896e3 = null;
                            }
                            boolean z39 = z16;
                            if (c13896e2 != null) {
                                numValueOf2 = Integer.valueOf(c13896e2.f48404d);
                            } else {
                                numValueOf2 = null;
                            }
                            LinkedHashMap linkedHashMap14 = linkedHashMap12;
                            viewDataBinding6 = (ViewDataBinding) linkedHashMap14.get(numValueOf2);
                            if (zM19370a6) {
                                z17 = z34;
                                z18 = zM19370a4;
                                c19964f5 = c19964f4;
                                viewDataBinding7 = viewDataBinding6;
                                c13896e4 = c13896e3;
                                c19964f6 = c19964f2;
                                if (z15) {
                                    linearLayout = ((AbstractC22739y9) C8878g.m11715d(layoutInflater, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) c19964f5.f64587a, false, C8878g.f31039b)).f75653X;
                                    linearLayout.addView(viewDataBinding5.f31017d);
                                    view5 = linearLayout;
                                    if (viewDataBinding7 != null) {
                                        linearLayout.addView(viewDataBinding7.f31017d);
                                        view5 = linearLayout;
                                    }
                                } else {
                                    view5 = viewDataBinding5.f31017d;
                                }
                                C19981l.m26522d(view5);
                                ((ViewGroup) c19964f5.f64587a).addView(view5);
                                int flexItemCount3 = r13.getFlexItemCount() - 1;
                                if (c13896e2 != null) {
                                    num3 = num7;
                                } else {
                                    num3 = num7;
                                }
                                arrayListM17195v0 = arrayList2;
                            } else {
                                z17 = z34;
                                z18 = zM19370a4;
                                c19964f5 = c19964f4;
                                viewDataBinding7 = viewDataBinding6;
                                c13896e4 = c13896e3;
                                c19964f6 = c19964f2;
                                if (z15) {
                                    linearLayout = ((AbstractC22739y9) C8878g.m11715d(layoutInflater, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) c19964f5.f64587a, false, C8878g.f31039b)).f75653X;
                                    linearLayout.addView(viewDataBinding5.f31017d);
                                    view5 = linearLayout;
                                    if (viewDataBinding7 != null) {
                                        linearLayout.addView(viewDataBinding7.f31017d);
                                        view5 = linearLayout;
                                    }
                                } else {
                                    view5 = viewDataBinding5.f31017d;
                                }
                                C19981l.m26522d(view5);
                                ((ViewGroup) c19964f5.f64587a).addView(view5);
                                int flexItemCount4 = r13.getFlexItemCount() - 1;
                                if (c13896e2 != null) {
                                    num3 = num7;
                                } else {
                                    num3 = num7;
                                }
                                arrayListM17195v0 = arrayList2;
                            }
                            if (!z15) {
                            }
                            boolean z310 = z18;
                            z34 = z17;
                            interfaceC21233l = interfaceC21233l;
                            zM19370a4 = z310;
                            c19964f = c19964f5;
                            c19964f2 = c19964f6;
                            num7 = num3;
                            length2 = length2;
                            c13896e6 = c13896e6;
                            duration3 = duration3;
                            arrayMap7 = arrayMap7;
                            numValueOf = num10;
                            linkedHashMap12 = linkedHashMap14;
                            viewDataBinding3 = viewDataBinding3;
                        }
                        boolean z311 = zM19370a4;
                        InterfaceC21233l interfaceC21233l3 = interfaceC21233l;
                        boolean z312 = z34;
                        Integer num11 = numValueOf;
                        arrayList = arrayListM17195v0;
                        arrayMap4 = arrayMap7;
                        int i27 = duration3;
                        int i28 = length2;
                        viewDataBinding4 = viewDataBinding3;
                        linkedHashMap = linkedHashMap12;
                        C19964F c19964f10 = c19964f2;
                        c19964f3 = c19964f;
                        c13896e = c13896e6;
                        num = num7;
                        if (zM19370a6) {
                            view = null;
                            view2 = viewDataBinding4.f31017d;
                            if (z15) {
                                z14 = false;
                                LinearLayout linearLayout3 = ((AbstractC22739y9) C8878g.m11715d(layoutInflater, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) c19964f3.f64587a, false, C8878g.f31039b)).f75653X;
                                linearLayout3.addView(view2);
                                if (viewDataBinding8 != 0) {
                                    view4 = viewDataBinding8.f31017d;
                                } else {
                                    view4 = view;
                                }
                                linearLayout3.addView(view4);
                                view3 = linearLayout3;
                            } else {
                                z14 = false;
                                view3 = view2;
                            }
                            C19981l.m26522d(view3);
                            ((ViewGroup) c19964f3.f64587a).addView(view3);
                            linkedHashMap3.put(viewDataBinding4, new C15588t0(num, Integer.valueOf(r13.getFlexItemCount() - 1)));
                            arrayListM17195v1 = arrayList;
                        } else {
                            view = null;
                            view2 = viewDataBinding4.f31017d;
                            if (z15) {
                                z14 = false;
                                LinearLayout linearLayout4 = ((AbstractC22739y9) C8878g.m11715d(layoutInflater, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) c19964f3.f64587a, false, C8878g.f31039b)).f75653X;
                                linearLayout4.addView(view2);
                                if (viewDataBinding8 != 0) {
                                    view4 = viewDataBinding8.f31017d;
                                } else {
                                    view4 = view;
                                }
                                linearLayout4.addView(view4);
                                view3 = linearLayout4;
                            } else {
                                z14 = false;
                                view3 = view2;
                            }
                            C19981l.m26522d(view3);
                            ((ViewGroup) c19964f3.f64587a).addView(view3);
                            linkedHashMap3.put(viewDataBinding4, new C15588t0(num, Integer.valueOf(r13.getFlexItemCount() - 1)));
                            arrayListM17195v1 = arrayList;
                        }
                        if (z15) {
                            linkedHashMap4 = linkedHashMap11;
                        } else {
                            linkedHashMap4 = linkedHashMap11;
                        }
                        i16 = i28;
                        i17 = i27;
                        num2 = num11;
                    }
                    if (viewDataBinding4 != null) {
                        CustomTextView customTextViewM17161w3 = m17161w0(viewDataBinding4);
                        customTextViewM17161w3.setTextFuture(C23636b.m29979a(str, new C23636b.a(customTextViewM17161w3.getTextMetricsParams())));
                    }
                    LyricsWord.LyricsWordNative lyricsWordNative5 = lyricsWordNative;
                    int lineId2 = lyricsWordNative5.getLyricsLine().get().getLineId();
                    String string4 = C1708A.m2880k0(str).toString();
                    int begin2 = lyricsWordNative5.getBegin();
                    int duration4 = lyricsWordNative5.getDuration();
                    if (viewDataBinding4 instanceof AbstractC21981G9) {
                        r25 = (AbstractC21981G9) viewDataBinding4;
                    } else {
                        r25 = view;
                    }
                    if (viewDataBinding4 instanceof AbstractC21947E9) {
                        r26 = (AbstractC21947E9) viewDataBinding4;
                    } else {
                        r26 = view;
                    }
                    c13896e5 = new PlayerLyricsViewModel.C13896e(lineId2, wordId, string4, begin2, duration4, i17, i16, z20, r25, r26);
                    if (arrayListM17195v1 != null) {
                        c13896e5.f48411k = arrayListM17195v1;
                    }
                    if (num2 != null) {
                        c13896e5.f48412l = num2;
                        c13896e5.f48413m = true;
                    }
                    c13896e5.f48414n.putAll(linkedHashMap3);
                    arrayMap2 = arrayMap4;
                    arrayMap2.put(Integer.valueOf(wordId), c13896e5);
                    if (z15) {
                        c13896e.f48414n.putAll(linkedHashMap4);
                    }
                    Unit unit18 = Unit.f64582a;
                } else {
                    arrayMap2 = arrayMap6;
                    linkedList = linkedList2;
                    linkedHashMap = linkedHashMap7;
                    i14 = size;
                    i15 = i12;
                    num = num6;
                    z14 = false;
                    C0532k.m1028e();
                }
                i19 = i15 + 1;
                c13583a = this;
                arrayMap5 = arrayMap;
                i18 = i10;
                arrayMap6 = arrayMap2;
                num5 = num;
                z19 = true;
                linkedList2 = linkedList;
                size = i14;
                linkedHashMap7 = linkedHashMap;
                lyricsWordVector2 = lyricsWordVector;
            }
        }
        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap8 = arrayMap6;
        Set<Map.Entry<Integer, PlayerLyricsViewModel.C13896e>> setEntrySet = arrayMap8.entrySet();
        C19981l.m26524f(setEntrySet, "<get-entries>(...)");
        C10083v.m14454j0(setEntrySet, null, null, null, null, 63);
        return arrayMap8;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        C15353j c15353j = this.f47111p;
        if (c15353j != null) {
            return c15353j.m19236b() + 1 + (this.f47076F != -1 ? 1 : 0);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: e */
    public final long mo194e(int i10) {
        C15353j c15353j = this.f47111p;
        if (c15353j == null) {
            return i10;
        }
        int iMo10768f = mo10768f(i10);
        if (iMo10768f == 1) {
            return 2131363495L;
        }
        if (iMo10768f != 3) {
            return 2131363489L;
        }
        return c15353j.m19235a(mo17164F(i10, true)).get().getLineId();
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0212  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e0 */
    public final ArrayList m17186e0(Integer num, FullWidthAlphaGradientFlexboxLayout.C12077a[] c12077aArr, PlayerLyricsViewModel.C13896e c13896e, List list, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, boolean z10, final boolean z11, boolean z12, int i10) {
        CustomTextView customTextView;
        ViewDataBinding viewDataBindingM11676o;
        int[] iArr;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout2;
        float f10;
        boolean z13;
        int i11;
        final C13583A c13583a = this;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout3 = fullWidthAlphaGradientFlexboxLayout;
        int i12 = 2;
        ArrayList arrayList = new ArrayList();
        int length = c12077aArr.length;
        int i13 = 0;
        while (i13 < length) {
            final FullWidthAlphaGradientFlexboxLayout.C12077a c12077a = c12077aArr[i13];
            int i14 = c12077a.f43529c;
            if (num != null && i14 == num.intValue()) {
                ViewDataBinding viewDataBinding = (ViewDataBinding) C10083v.m14448d0(list);
                ViewDataBinding viewDataBinding2 = (ViewDataBinding) C10083v.m14456l0(list);
                if (z11) {
                    if (viewDataBinding2 instanceof AbstractC21981G9) {
                        customTextView = ((AbstractC21981G9) viewDataBinding2).f71722X;
                    } else if (viewDataBinding2 instanceof AbstractC21947E9) {
                        customTextView = ((AbstractC21947E9) viewDataBinding2).f71577X;
                    } else if (viewDataBinding2 instanceof AbstractC22049K9) {
                        customTextView = ((AbstractC22049K9) viewDataBinding2).f72054X;
                    } else {
                        C19981l.m26523e(viewDataBinding2, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordPronunciationBgBinding");
                        customTextView = ((AbstractC22015I9) viewDataBinding2).f71868X;
                    }
                } else if (viewDataBinding instanceof AbstractC21981G9) {
                    customTextView = ((AbstractC21981G9) viewDataBinding).f71722X;
                } else if (viewDataBinding instanceof AbstractC21947E9) {
                    customTextView = ((AbstractC21947E9) viewDataBinding).f71577X;
                } else if (viewDataBinding instanceof AbstractC22049K9) {
                    customTextView = ((AbstractC22049K9) viewDataBinding).f72054X;
                } else {
                    C19981l.m26523e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordPronunciationBgBinding");
                    customTextView = ((AbstractC22015I9) viewDataBinding).f71868X;
                }
                C19981l.m26522d(customTextView);
                Iterator it = list.iterator();
                int width = 0;
                while (it.hasNext()) {
                    width += ((ViewDataBinding) it.next()).f31017d.getWidth();
                }
                kotlin.Pair pairM19458z = C15566i1.m19458z(customTextView, fullWidthAlphaGradientFlexboxLayout3);
                int iIntValue = ((Number) pairM19458z.component1()).intValue();
                ((Number) pairM19458z.component2()).intValue();
                float scaleX = iIntValue / fullWidthAlphaGradientFlexboxLayout3.getScaleX();
                if (z11) {
                    scaleX += width;
                }
                float fMax = Math.max(fullWidthAlphaGradientFlexboxLayout3.getWidth(), fullWidthAlphaGradientFlexboxLayout3.getMeasuredWidth());
                float f11 = scaleX / fMax;
                fullWidthAlphaGradientFlexboxLayout3.getScaleX();
                final C19961C c19961c = new C19961C();
                c19961c.f64584a = width / fMax;
                float fMax2 = !z11 ? Math.max(c12077a.f43535i, f11) : Math.min(c12077a.f43535i, f11);
                c19961c.f64584a -= !z11 ? fMax2 - f11 : f11 - fMax2;
                final float f12 = c13583a.f47098b0 / fMax;
                Object parent = customTextView.getParent();
                while (true) {
                    if (!(parent instanceof View)) {
                        viewDataBindingM11676o = null;
                        break;
                    }
                    View view = (View) parent;
                    DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
                    viewDataBindingM11676o = ViewDataBinding.m11676o(view);
                    if (viewDataBindingM11676o instanceof AbstractC22739y9) {
                        break;
                    }
                    parent = view.getParent();
                }
                AbstractC22739y9 abstractC22739y9 = (AbstractC22739y9) viewDataBindingM11676o;
                float fM17152d0 = c19961c.f64584a + m17152d0(f12, fullWidthAlphaGradientFlexboxLayout3, c12077a, c13896e, viewDataBinding2, abstractC22739y9 != null && width < abstractC22739y9.f75653X.getWidth());
                c19961c.f64584a = fM17152d0;
                if (fM17152d0 <= 0.0f) {
                    fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
                    i11 = i12;
                } else {
                    if (z12) {
                        iArr = z11 ? c13583a.f47097a0 : c13583a.f47096Z;
                    } else {
                        iArr = z11 ? c13583a.f47088R : c13583a.f47087Q;
                    }
                    final int[] iArr2 = iArr;
                    float[] fArr = new float[i12];
                    // fill-array-data instruction
                    fArr[0] = 0.0f;
                    fArr[1] = 1.0f;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
                    long j10 = i10;
                    valueAnimatorOfFloat.setDuration(j10);
                    valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    final float f13 = fMax2;
                    final C13583A c13583a2 = c13583a;
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.u
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator animation) {
                            float[] fArrM17157m0;
                            C19981l.m26525g(animation, "animation");
                            C19961C c19961c2 = c19961c;
                            boolean z14 = z11;
                            float f14 = f13;
                            float animatedFraction = !z14 ? (animation.getAnimatedFraction() * c19961c2.f64584a) + f14 : f14 - (animation.getAnimatedFraction() * c19961c2.f64584a);
                            C13583A c13583a3 = c13583a2;
                            if (animatedFraction == 0.0f) {
                                c13583a3.getClass();
                                fArrM17157m0 = C13583A.m17158n0(z14);
                            } else if (animatedFraction == 1.0f) {
                                c13583a3.getClass();
                                fArrM17157m0 = C13583A.m17156l0(z14);
                            } else {
                                c13583a3.getClass();
                                fArrM17157m0 = C13583A.m17157m0(animatedFraction, f12, z14);
                            }
                            c12077a.m16140b(iArr2, fArrM17157m0, Float.valueOf(animatedFraction));
                        }
                    });
                    arrayList.add(valueAnimatorOfFloat);
                    C15588t0 c15588t0 = (C15588t0) c13896e.f48414n.get(viewDataBinding2);
                    if (c15588t0 != null) {
                        int iIntValue2 = ((Number) c15588t0.f52818a).intValue();
                        fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
                        View childAt = fullWidthAlphaGradientFlexboxLayout2.getChildAt(iIntValue2);
                        f10 = f13;
                        if (iIntValue2 == c12077a.f43530d) {
                            ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                            if (viewGroup == null || m17160r0(viewGroup, m17161w0(viewDataBinding2))) {
                                z13 = true;
                            }
                        }
                        if (z10 || !z13) {
                            i11 = 2;
                            c13583a = this;
                        } else {
                            float f14 = !z11 ? f10 + c19961c.f64584a : f10 - c19961c.f64584a;
                            float f15 = !z11 ? (f12 * 1.0f) + 1 : -(f12 * 1.0f);
                            C3928d c3928d = new C3928d("KARAOKE_SPLIT_ON_CHARS_LANGUAGES_RUSH_GRADIENT_TAG");
                            c3928d.setFloatValues(f14, f15);
                            c3928d.setStartDelay(j10);
                            c3928d.setDuration(500L);
                            c3928d.setInterpolator(new LinearInterpolator());
                            c13583a = this;
                            i11 = 2;
                            c3928d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.v
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator animation) {
                                    C19981l.m26525g(animation, "animation");
                                    Object animatedValue = animation.getAnimatedValue();
                                    C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                    Float f16 = (Float) animatedValue;
                                    float fFloatValue = f16.floatValue();
                                    this.f48374a.getClass();
                                    c12077a.m16140b(iArr2, C13583A.m17157m0(fFloatValue, f12, z11), f16);
                                }
                            });
                            arrayList.add(c3928d);
                        }
                    } else {
                        fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
                        f10 = f13;
                    }
                    z13 = false;
                    if (z10) {
                        i11 = 2;
                        c13583a = this;
                    } else {
                        i11 = 2;
                        c13583a = this;
                    }
                }
            } else {
                fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout3;
                i11 = i12;
                if (!z10) {
                    c12077a.m16140b(!z12 ? c13583a.f47085O : c13583a.f47094X, null, Float.valueOf(z11 ? -1.0f : 2.0f));
                }
            }
            i13++;
            fullWidthAlphaGradientFlexboxLayout3 = fullWidthAlphaGradientFlexboxLayout2;
            i12 = i11;
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: f */
    public final int mo10768f(int i10) {
        C15353j c15353j = this.f47111p;
        if (c15353j == null) {
            return -1;
        }
        int i11 = this.f47076F;
        if (i11 == -1) {
            return i10 < c15353j.m19236b() ? 3 : 1;
        }
        if (i10 < i11) {
            return 3;
        }
        if (i10 == i11) {
            return 2;
        }
        return i10 <= c15353j.m19236b() ? 3 : 1;
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m17187g0() {
        return this.f47100d0 != null;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because the return value of "jadx.core.dex.instructions.PhiInsn.getResult()" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:117)
        	at jadx.core.dex.visitors.InitCodeVariables.lambda$collectConnectedVars$1(InitCodeVariables.java:124)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:121)
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    /* JADX INFO: renamed from: j0 */
    public final void m17188j0(com.apple.android.music.player.C13583A.a r44, int r45) {
        /*
            Method dump skipped, instruction units count: 2694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.player.C13583A.m17188j0(com.apple.android.music.player.A$a, int):void");
    }

    /* JADX INFO: renamed from: k0 */
    public final int m17189k0(int i10) {
        SparseArray<PlayerLyricsViewModel.C13892a> sparseArray = this.f47100d0;
        if (sparseArray != null) {
            if (i10 < 0) {
                i10 = 0;
            }
            int size = sparseArray.size() - 1;
            if (i10 > size) {
                i10 = size;
            }
            PlayerLyricsViewModel.C13892a c13892a = sparseArray.get(i10);
            if (c13892a != null) {
                return c13892a.f48397c;
            }
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x029e  */
    /* JADX WARN: Code duplicated, block: B:201:0x036d  */
    /* JADX WARN: Code duplicated, block: B:202:0x036f  */
    /* JADX WARN: Code duplicated, block: B:373:0x0779  */
    /* JADX WARN: Code duplicated, block: B:376:0x078d  */
    /* JADX WARN: Code duplicated, block: B:378:0x079d  */
    /* JADX WARN: Code duplicated, block: B:386:0x07b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:387:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:390:0x07c0  */
    /* JADX WARN: Code duplicated, block: B:392:0x07ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:393:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:394:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:396:0x07d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:397:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:398:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:400:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:402:0x07ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:403:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:404:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:406:0x07f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:407:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:408:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:410:0x0807  */
    /* JADX WARN: Code duplicated, block: B:413:0x083f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:416:0x084e  */
    /* JADX WARN: Code duplicated, block: B:419:0x0859  */
    /* JADX WARN: Code duplicated, block: B:421:0x0865  */
    /* JADX WARN: Code duplicated, block: B:423:0x0875  */
    /* JADX WARN: Code duplicated, block: B:424:0x0877  */
    /* JADX WARN: Code duplicated, block: B:426:0x087a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:427:0x087c  */
    /* JADX WARN: Code duplicated, block: B:428:0x087f  */
    /* JADX WARN: Code duplicated, block: B:430:0x0883  */
    /* JADX WARN: Code duplicated, block: B:431:0x0886  */
    /* JADX WARN: Code duplicated, block: B:433:0x088a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:434:0x088c  */
    /* JADX WARN: Code duplicated, block: B:435:0x088f  */
    /* JADX WARN: Code duplicated, block: B:438:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:439:0x08c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:440:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:441:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:443:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:444:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:446:0x08d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:447:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:448:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:451:0x08f4  */
    /* JADX WARN: Code duplicated, block: B:454:0x090d  */
    /* JADX WARN: Code duplicated, block: B:458:0x0926  */
    /* JADX WARN: Code duplicated, block: B:460:0x0936  */
    /* JADX WARN: Code duplicated, block: B:461:0x093b  */
    /* JADX WARN: Code duplicated, block: B:464:0x0949  */
    /* JADX WARN: Code duplicated, block: B:466:0x0953  */
    /* JADX WARN: Code duplicated, block: B:469:0x095f  */
    /* JADX WARN: Code duplicated, block: B:479:0x09bf  */
    /* JADX WARN: Code duplicated, block: B:480:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:483:0x09ee A[LOOP:6: B:455:0x090e->B:483:0x09ee, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:484:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:490:0x0a59  */
    /* JADX WARN: Code duplicated, block: B:491:0x0a5e  */
    /* JADX WARN: Code duplicated, block: B:493:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:495:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:497:0x0a7e  */
    /* JADX WARN: Code duplicated, block: B:498:0x0a83  */
    /* JADX WARN: Code duplicated, block: B:500:0x0a86  */
    /* JADX WARN: Code duplicated, block: B:501:0x0a89  */
    /* JADX WARN: Code duplicated, block: B:504:0x0aa3  */
    /* JADX WARN: Code duplicated, block: B:506:0x0ab3  */
    /* JADX WARN: Code duplicated, block: B:510:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:512:0x0b0e  */
    /* JADX WARN: Code duplicated, block: B:513:0x0b10  */
    /* JADX WARN: Code duplicated, block: B:522:0x0b36  */
    /* JADX WARN: Code duplicated, block: B:525:0x0b40  */
    /* JADX WARN: Code duplicated, block: B:527:0x0b4d  */
    /* JADX WARN: Code duplicated, block: B:562:0x0be3  */
    /* JADX WARN: Code duplicated, block: B:563:0x0be6  */
    /* JADX WARN: Code duplicated, block: B:591:0x0c4c  */
    /* JADX WARN: Code duplicated, block: B:594:0x0c51  */
    /* JADX WARN: Code duplicated, block: B:596:0x0c59 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:598:0x0c5f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:599:0x0c61  */
    /* JADX WARN: Code duplicated, block: B:600:0x0c65  */
    /* JADX WARN: Code duplicated, block: B:610:0x084a A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:613:0x0a33 A[EDGE_INSN: B:613:0x0a33->B:485:0x0a33 BREAK  A[LOOP:6: B:455:0x090e->B:483:0x09ee], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ec  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v103 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v60, types: [boolean, int] */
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
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: l */
    public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        boolean z10;
        boolean z11;
        SongInfo.SongInfoPtr songInfoPtr;
        boolean z12;
        int i11;
        SongInfo.SongInfoNative songInfoNative;
        SongInfo.SongInfoNative songInfoNative2;
        String htmlPronunciationLineText;
        String htmlPronunciationBackgroundVocalsLineText;
        String htmlLineText;
        String htmlBackgroundVocalsLineText;
        ViewDataBinding viewDataBinding;
        LyricsLine.LyricsLineNative lyricsLineNative;
        boolean z13;
        String str;
        boolean z14;
        boolean z15;
        boolean z16;
        Animator animator;
        Animator animator2;
        int i12;
        boolean z17;
        boolean z18;
        boolean z19;
        String str2;
        int i13;
        TreeSet<Integer> treeSet;
        final C13583A c13583a;
        int[] iArr;
        boolean z20;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout;
        int[] iArr2;
        boolean z21;
        int[] iArr3;
        float f10;
        boolean z22;
        boolean z23;
        boolean z24;
        int[] iArr4;
        boolean z25;
        int[] iArr5;
        int[] iArr6;
        int[] iArr7;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout2;
        int[] iArr8;
        int size;
        int i14;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout3;
        int[] iArr9;
        boolean z26;
        String str3;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout4;
        SparseArray<SortedSet<Integer>> sparseArray;
        int[] iArr10;
        String str4;
        C12955V c12955v;
        boolean z27;
        int[] iArr11;
        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap;
        ArrayList arrayList;
        int i15;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout5;
        int[] iArr12;
        String str5;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout6;
        int[] iArr13;
        ViewDataBinding viewDataBinding2;
        int[] iArr14;
        ArrayList arrayList2;
        SparseArray<SortedSet<Integer>> sparseArray2;
        int[] iArr15;
        int i16;
        boolean z28;
        int[] iArr16;
        int[] iArr17;
        boolean z29;
        Boolean boolValueOf;
        int[] iArr18;
        boolean z30;
        int[] iArr19;
        int iM17154h0;
        boolean z31;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout7;
        int i17;
        boolean z32;
        int i18;
        C15588t0 c15588t0;
        Integer num;
        Integer num2;
        int[] iArr20;
        C4771o c4771o;
        C15588t0 c15588t1;
        int i19;
        C13583A c13583a2;
        int[] iArr21;
        PlayerLyricsViewModel.C13896e c13896eValueAt;
        List<? extends ViewDataBinding> listM17155i0;
        boolean z33;
        PlayerLyricsViewModel.C13896e c13896e;
        int[] iArr22;
        int[] iArr23;
        int i20;
        CustomTextView customTextView;
        int[] iArr24;
        LinkedHashSet linkedHashSet;
        Iterator it;
        int[] iArr25;
        final boolean z34;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout8;
        boolean z35;
        int[] iArr26;
        Boolean boolValueOf2;
        int[] iArr27;
        int[] iArr28;
        Integer num3;
        ArrayMap arrayMapM17184b0;
        C13583A c13583a3;
        int i21;
        C13583A c13583a4;
        LyricsLine.LyricsLineNative lyricsLineNative2;
        ?? r10;
        ArrayMap arrayMapM17184b1;
        C13583A c13583a5;
        int i22;
        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap2;
        Collection<PlayerLyricsViewModel.C13896e> collectionValues;
        Collection<PlayerLyricsViewModel.C13896e> collectionValues2;
        View viewFindViewById;
        boolean z36;
        LyricsWordVector backgroundWords;
        LyricsLine.LyricsLineNative lyricsLineNative3;
        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap3;
        Collection<PlayerLyricsViewModel.C13896e> collectionValues3;
        Collection<PlayerLyricsViewModel.C13896e> collectionValues4;
        View viewFindViewById2;
        int i23;
        int i24;
        int i25;
        float f11;
        float f12;
        LyricsLine.LyricsLinePtr lyricsLinePtrM19235a;
        LyricsLine.LyricsLinePtr lyricsLinePtrM19235a2;
        C13583A c13583a6 = this;
        a aVar = (a) abstractC9399D;
        int iMo10768f = c13583a6.mo10768f(i10);
        ViewDataBinding viewDataBinding3 = aVar.f48236u;
        if (iMo10768f == 1) {
            C19981l.m26523e(viewDataBinding3, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineWritersCreditsBinding");
            AbstractC22671u9 abstractC22671u9 = (AbstractC22671u9) viewDataBinding3;
            abstractC22671u9.mo29064o0(c13583a6.f47081K);
            SongInfo.SongInfoPtr songInfoPtr2 = c13583a6.f47110o;
            if (songInfoPtr2 != null && (songInfoNative2 = songInfoPtr2.get()) != null) {
                z10 = true;
                z11 = songInfoNative2.isTranslationAutomaticallyCreated();
                songInfoPtr = c13583a6.f47110o;
                if (songInfoPtr == null && (songInfoNative = songInfoPtr.get()) != null && songInfoNative.isPronunciationAutomaticallyCreated() == z10) {
                    z12 = z10;
                } else {
                    z12 = false;
                }
                if (z11 || z12) {
                    View view = abstractC22671u9.f31017d;
                    Context context = view.getContext();
                    if (!z11 && z12) {
                        i11 = R.string.lyrics_auto_translation_pronunciation;
                    } else if (z11) {
                        i11 = R.string.lyrics_auto_translation;
                    } else {
                        i11 = R.string.lyrics_auto_pronunciation;
                    }
                    abstractC22671u9.mo29065p0(context.getString(i11));
                    abstractC22671u9.mo29066q0(view.getContext().getDrawable(R.drawable.ic_sparkles));
                }
                aVar.f48237v = String.valueOf(c13583a6.f47081K);
                aVar.f47136z = null;
                aVar.f48238w = null;
                aVar.f48239x = null;
                aVar.f47122A = null;
                Unit unit = Unit.f64582a;
                return;
            }
            z10 = true;
            songInfoPtr = c13583a6.f47110o;
            if (songInfoPtr == null) {
                z12 = false;
            } else {
                z12 = false;
            }
            if (z11) {
                View view2 = abstractC22671u9.f31017d;
                Context context2 = view2.getContext();
                if (!z11) {
                    if (z11) {
                        i11 = R.string.lyrics_auto_translation;
                    } else {
                        i11 = R.string.lyrics_auto_pronunciation;
                    }
                } else if (z11) {
                    i11 = R.string.lyrics_auto_translation;
                } else {
                    i11 = R.string.lyrics_auto_pronunciation;
                }
                abstractC22671u9.mo29065p0(context2.getString(i11));
                abstractC22671u9.mo29066q0(view2.getContext().getDrawable(R.drawable.ic_sparkles));
            } else {
                View view3 = abstractC22671u9.f31017d;
                Context context3 = view3.getContext();
                if (!z11) {
                    if (z11) {
                        i11 = R.string.lyrics_auto_translation;
                    } else {
                        i11 = R.string.lyrics_auto_pronunciation;
                    }
                } else if (z11) {
                    i11 = R.string.lyrics_auto_translation;
                } else {
                    i11 = R.string.lyrics_auto_pronunciation;
                }
                abstractC22671u9.mo29065p0(context3.getString(i11));
                abstractC22671u9.mo29066q0(view3.getContext().getDrawable(R.drawable.ic_sparkles));
            }
            aVar.f48237v = String.valueOf(c13583a6.f47081K);
            aVar.f47136z = null;
            aVar.f48238w = null;
            aVar.f48239x = null;
            aVar.f47122A = null;
            Unit unit2 = Unit.f64582a;
            return;
        }
        if (iMo10768f != 3) {
            aVar.f48237v = null;
            aVar.f47136z = null;
            aVar.f48238w = null;
            aVar.f48239x = null;
            aVar.f47122A = null;
            C15353j c15353j = c13583a6.f47111p;
            LyricsLine.LyricsLineNative lyricsLineNative4 = (c15353j == null || (lyricsLinePtrM19235a2 = c15353j.m19235a(0)) == null) ? null : lyricsLinePtrM19235a2.get();
            boolean zM19366a = C15506L0.m19366a(lyricsLineNative4 != null ? lyricsLineNative4.getHtmlLineText() : null);
            C19981l.m26523e(viewDataBinding3, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineInstrumentalBinding");
            AbstractC22535m9 abstractC22535m9 = (AbstractC22535m9) viewDataBinding3;
            boolean zM14354N = C10075n.m14354N(new Integer[]{1, 5}, Integer.valueOf(c13583a6.m17189k0(i10)));
            ImageView dot1 = abstractC22535m9.f74667X;
            C19981l.m26524f(dot1, "dot1");
            ViewGroup.LayoutParams layoutParams = dot1.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) layoutParams;
            c8835b.f30643E = (zM19366a ? !zM14354N : zM14354N) ? 0.0f : 1.0f;
            dot1.setLayoutParams(c8835b);
            ImageView dot3 = abstractC22535m9.f74669Z;
            C19981l.m26524f(dot3, "dot3");
            ViewGroup.LayoutParams layoutParams2 = dot3.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.C8835b c8835b2 = (ConstraintLayout.C8835b) layoutParams2;
            c8835b2.f30643E = (zM19366a ? !zM14354N : zM14354N) ? 0.0f : 1.0f;
            dot3.setLayoutParams(c8835b2);
            c13583a6.m17181Y(abstractC22535m9, zM19366a, zM14354N);
            Unit unit3 = Unit.f64582a;
            return;
        }
        int iMo17164F = c13583a6.mo17164F(i10, true);
        C15353j c15353j2 = c13583a6.f47111p;
        LyricsLine.LyricsLineNative lyricsLineNative5 = (c15353j2 == null || (lyricsLinePtrM19235a = c15353j2.m19235a(iMo17164F)) == null) ? null : lyricsLinePtrM19235a.get();
        C19981l.m26523e(viewDataBinding3, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
        AbstractC22569o9 abstractC22569o9 = (AbstractC22569o9) viewDataBinding3;
        if (lyricsLineNative5 == null) {
            Objects.toString(c13583a6.f47111p);
            Objects.toString(lyricsLineNative5);
            return;
        }
        String htmlTranslationLineText = lyricsLineNative5.getHtmlTranslationLineText();
        String htmlTranslatedBackgroundVocalsLineText = lyricsLineNative5.getHtmlTranslatedBackgroundVocalsLineText();
        if (c13583a6.m17463C()) {
            htmlPronunciationLineText = lyricsLineNative5.getHtmlLineText();
            htmlPronunciationBackgroundVocalsLineText = lyricsLineNative5.getHtmlBackgroundVocalsLineText();
            htmlLineText = lyricsLineNative5.getHtmlPronunciationLineText();
            htmlBackgroundVocalsLineText = lyricsLineNative5.getHtmlPronunciationBackgroundVocalsLineText();
        } else {
            htmlPronunciationLineText = lyricsLineNative5.getHtmlPronunciationLineText();
            htmlPronunciationBackgroundVocalsLineText = lyricsLineNative5.getHtmlPronunciationBackgroundVocalsLineText();
            htmlLineText = lyricsLineNative5.getHtmlLineText();
            htmlBackgroundVocalsLineText = lyricsLineNative5.getHtmlBackgroundVocalsLineText();
        }
        String str6 = htmlBackgroundVocalsLineText;
        boolean z37 = (C19981l.m26521c(htmlPronunciationLineText, aVar.f48237v) && C19981l.m26521c(htmlTranslationLineText, aVar.f48238w) && C19981l.m26521c(htmlLineText, aVar.f48239x)) ? false : true;
        aVar.f48237v = htmlPronunciationLineText;
        aVar.f47136z = htmlPronunciationBackgroundVocalsLineText;
        aVar.f48238w = htmlTranslationLineText;
        aVar.f48239x = htmlLineText;
        aVar.f47122A = str6;
        int lineId = lyricsLineNative5.getLineId();
        boolean zM19366a2 = C15506L0.m19366a(htmlPronunciationLineText);
        boolean zM19366a3 = C15506L0.m19366a(htmlPronunciationBackgroundVocalsLineText);
        boolean zM2860Q = C1708A.m2860Q(htmlPronunciationBackgroundVocalsLineText);
        boolean z38 = !zM2860Q;
        if (c13583a6.f48232d) {
            C19981l.m26522d(htmlTranslationLineText);
            if (C1708A.m2860Q(htmlTranslationLineText)) {
                viewDataBinding = viewDataBinding3;
                lyricsLineNative = lyricsLineNative5;
            } else {
                viewDataBinding = viewDataBinding3;
                Locale locale = Locale.ROOT;
                lyricsLineNative = lyricsLineNative5;
                String lowerCase = htmlPronunciationLineText.toLowerCase(locale);
                C19981l.m26524f(lowerCase, "toLowerCase(...)");
                String lowerCase2 = htmlTranslationLineText.toLowerCase(locale);
                C19981l.m26524f(lowerCase2, "toLowerCase(...)");
                z13 = lowerCase.equals(lowerCase2) ? false : true;
            }
        } else {
            viewDataBinding = viewDataBinding3;
            lyricsLineNative = lyricsLineNative5;
        }
        if (c13583a6.f48232d) {
            C19981l.m26522d(htmlTranslatedBackgroundVocalsLineText);
            if (C1708A.m2860Q(htmlTranslatedBackgroundVocalsLineText)) {
                str = htmlTranslationLineText;
            } else {
                Locale locale2 = Locale.ROOT;
                str = htmlTranslationLineText;
                String lowerCase3 = htmlPronunciationBackgroundVocalsLineText.toLowerCase(locale2);
                C19981l.m26524f(lowerCase3, "toLowerCase(...)");
                String lowerCase4 = htmlTranslatedBackgroundVocalsLineText.toLowerCase(locale2);
                C19981l.m26524f(lowerCase4, "toLowerCase(...)");
                z14 = lowerCase3.equals(lowerCase4) ? false : true;
            }
        } else {
            str = htmlTranslationLineText;
        }
        if (!c13583a6.f48233e || C1708A.m2860Q(htmlLineText)) {
            z15 = false;
        } else {
            Locale locale3 = Locale.ROOT;
            String lowerCase5 = htmlPronunciationLineText.toLowerCase(locale3);
            C19981l.m26524f(lowerCase5, "toLowerCase(...)");
            String lowerCase6 = htmlLineText.toLowerCase(locale3);
            C19981l.m26524f(lowerCase6, "toLowerCase(...)");
            if (lowerCase5.equals(lowerCase6)) {
                z15 = false;
            } else {
                z15 = true;
            }
        }
        if (!c13583a6.f48233e || C1708A.m2860Q(str6)) {
            z16 = false;
        } else {
            Locale locale4 = Locale.ROOT;
            String lowerCase7 = htmlPronunciationBackgroundVocalsLineText.toLowerCase(locale4);
            C19981l.m26524f(lowerCase7, "toLowerCase(...)");
            String lowerCase8 = str6.toLowerCase(locale4);
            C19981l.m26524f(lowerCase8, "toLowerCase(...)");
            if (lowerCase7.equals(lowerCase8)) {
                z16 = false;
            } else {
                z16 = true;
            }
        }
        boolean zM19366a4 = C15506L0.m19366a(htmlLineText);
        boolean zM19366a5 = C15506L0.m19366a(str6);
        if (!zM2860Q) {
            c13583a6.f47112q.add(Integer.valueOf(lineId));
        }
        String str7 = "bgLineFlexbox";
        float f13 = c13583a6.f47073C;
        FullWidthAlphaGradientFlexboxLayout karaokeLineFlexbox = abstractC22569o9.f74837Y;
        boolean z39 = zM19366a4;
        boolean z40 = z16;
        FullWidthAlphaGradientFlexboxLayout bgLineFlexbox = abstractC22569o9.f74836X;
        if (!z37) {
            f13 = f13;
            boolean z41 = karaokeLineFlexbox.getScaleX() == f13 || aVar.f47125D;
            if (c13583a6.m17191p0(lineId) && z41) {
                ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap4 = aVar.f47128G;
                int size2 = (arrayMap4 != null ? arrayMap4.size() : 0) - 1;
                if (size2 >= 0) {
                    int i26 = 0;
                    while (true) {
                        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap5 = aVar.f47128G;
                        PlayerLyricsViewModel.C13896e c13896eValueAt2 = arrayMap5 != null ? arrayMap5.valueAt(i26) : null;
                        if (c13896eValueAt2 != null) {
                            c13896eValueAt2.m17529a();
                        }
                        if (c13896eValueAt2 != null && (animator2 = c13896eValueAt2.f48415o) != null) {
                            animator2.cancel();
                        }
                        if (i26 == size2) {
                            break;
                        } else {
                            i26++;
                        }
                    }
                }
            }
            String str8 = aVar.f47136z;
            if (str8 != null && !C1708A.m2860Q(str8)) {
                boolean z42 = karaokeLineFlexbox.getScaleX() == f13 || aVar.f47126E;
                if (c13583a6.m17191p0(lineId) && z42) {
                    ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap6 = aVar.f47129H;
                    int size3 = (arrayMap6 != null ? arrayMap6.size() : 0) - 1;
                    if (size3 >= 0) {
                        int i27 = 0;
                        while (true) {
                            ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap7 = aVar.f47129H;
                            PlayerLyricsViewModel.C13896e c13896eValueAt3 = arrayMap7 != null ? arrayMap7.valueAt(i27) : null;
                            if (c13896eValueAt3 != null) {
                                c13896eValueAt3.m17529a();
                            }
                            if (c13896eValueAt3 != null && (animator = c13896eValueAt3.f48415o) != null) {
                                animator.cancel();
                            }
                            if (i27 == size3) {
                                break;
                            } else {
                                i27++;
                            }
                        }
                    }
                }
            }
        } else {
            C19981l.m26524f(karaokeLineFlexbox, "karaokeLineFlexbox");
            if (!karaokeLineFlexbox.isLaidOut() || karaokeLineFlexbox.isLayoutRequested()) {
                karaokeLineFlexbox.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC13599I(c13583a6, abstractC22569o9, zM19366a2, lineId));
            } else {
                m17151U(c13583a6, karaokeLineFlexbox, zM19366a2);
                m17150T(c13583a6, lineId, abstractC22569o9);
            }
            C19981l.m26524f(bgLineFlexbox, "bgLineFlexbox");
            if (!bgLineFlexbox.isLaidOut() || bgLineFlexbox.isLayoutRequested()) {
                bgLineFlexbox.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC13601J(c13583a6, abstractC22569o9, zM19366a3, z38));
            } else {
                m17151U(c13583a6, bgLineFlexbox, zM19366a3);
            }
            str7 = "bgLineFlexbox";
        }
        boolean zM17159q0 = m17159q0();
        TreeSet<Integer> treeSet2 = c13583a6.f47113r;
        TreeSet<Integer> treeSet3 = c13583a6.f47114s;
        if (zM17159q0) {
            abstractC22569o9.mo29008p0(Boolean.valueOf(treeSet2.contains(Integer.valueOf(lineId))));
        } else if (aVar.f47123B != null) {
            aVar.f47127F = new RunnableC13901x(abstractC22569o9, aVar.f47125D, lineId);
        } else {
            abstractC22569o9.mo29008p0(Boolean.valueOf(treeSet3.contains(Integer.valueOf(lineId)) && ((karaokeLineFlexbox.getScaleX() > f13 ? 1 : (karaokeLineFlexbox.getScaleX() == f13 ? 0 : -1)) == 0)));
        }
        if (z37) {
            karaokeLineFlexbox.setFlexDirection(zM19366a2 ? 1 : 0);
            bgLineFlexbox.setFlexDirection(zM19366a3 ? 1 : 0);
            C13829k c13829k = new C13829k();
            SparseArray<PlayerLyricsViewModel.C13892a> sparseArray3 = c13583a6.f47100d0;
            if (sparseArray3 != null) {
                PlayerLyricsViewModel.C13892a c13892a = sparseArray3.get(lyricsLineNative.getLineId());
                int i28 = c13892a.f48397c;
                if (i28 == 1) {
                    if (zM19366a2 == zM19366a3) {
                        i24 = 0;
                    } else {
                        i24 = 1;
                    }
                    i25 = 0;
                } else if (i28 != 6) {
                    if (zM19366a2 == zM19366a3) {
                        i24 = 0;
                    } else {
                        i24 = 1;
                    }
                    i25 = 0;
                } else {
                    i24 = zM19366a2 == zM19366a3 ? 1 : 0;
                    i25 = 1;
                }
                LyricsAgent.LyricsAgentNative.EnumC15355b enumC15355b = LyricsAgent.LyricsAgentNative.EnumC15355b.Person;
                LyricsAgent.LyricsAgentNative.EnumC15355b enumC15355b2 = c13892a.f48396b;
                boolean z43 = enumC15355b2 != enumC15355b;
                boolean z44 = enumC15355b2 == enumC15355b && c13583a6.f47101e0 > 1;
                karaokeLineFlexbox.setJustifyContent(i25);
                View view4 = abstractC22569o9.f31017d;
                if (z43 || z44) {
                    Resources resources = view4.getResources();
                    ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
                    f11 = resources.getFloat(R.dimen.lyrics_karaoke_duet_line_width_percent);
                } else {
                    f11 = 1.0f;
                }
                c13829k.invoke(karaokeLineFlexbox, Float.valueOf(f11), Integer.valueOf(i25), Boolean.valueOf(zM19366a2));
                bgLineFlexbox.setJustifyContent(i24);
                if (z43 || z44) {
                    Resources resources2 = view4.getResources();
                    ThreadLocal<TypedValue> threadLocal2 = C20565g.f66708a;
                    f12 = resources2.getFloat(R.dimen.lyrics_karaoke_duet_line_width_percent);
                } else {
                    f12 = 1.0f;
                }
                c13829k.invoke(bgLineFlexbox, Float.valueOf(f12), Integer.valueOf(i24), Boolean.valueOf(zM19366a3));
                i23 = c13892a.f48397c;
            } else {
                abstractC22569o9 = abstractC22569o9;
                treeSet2 = treeSet2;
                karaokeLineFlexbox.setJustifyContent(0);
                c13829k.invoke(karaokeLineFlexbox, Float.valueOf(1.0f), 0, Boolean.valueOf(zM19366a2));
                int i29 = zM19366a2 == zM19366a3 ? 0 : 1;
                bgLineFlexbox.setJustifyContent(i29);
                c13829k.invoke(bgLineFlexbox, Float.valueOf(1.0f), Integer.valueOf(i29), Boolean.valueOf(zM19366a3));
                i23 = 5;
            }
            i12 = i23;
        } else {
            abstractC22569o9 = abstractC22569o9;
            lineId = lineId;
            treeSet3 = treeSet3;
            treeSet2 = treeSet2;
            str6 = str6;
            i12 = 5;
        }
        ConsumableEventObserver<PlayerLyricsViewModel.C13896e> consumableEventObserver = aVar.f47132K;
        AbstractC9138H<C13898a<PlayerLyricsViewModel.C13896e>> abstractC9138H = c13583a6.f47105j;
        if (consumableEventObserver != null) {
            abstractC9138H.removeObserver(consumableEventObserver);
            Unit unit4 = Unit.f64582a;
        }
        ConsumableEventObserver<PlayerLyricsViewModel.C13896e> consumableEventObserver2 = aVar.f47133L;
        if (consumableEventObserver2 != null) {
            abstractC9138H.removeObserver(consumableEventObserver2);
            Unit unit5 = Unit.f64582a;
        }
        if (z37) {
            if (z15) {
                LyricsWordVector pronunciationWords = c13583a6.m17463C() ? lyricsLineNative.getPronunciationWords() : lyricsLineNative.getWords();
                C19981l.m26522d(pronunciationWords);
                C19981l.m26524f(karaokeLineFlexbox, "karaokeLineFlexbox");
                arrayMapM17184b0 = c13583a6.m17184b0(pronunciationWords, htmlLineText, karaokeLineFlexbox, R.layout.lyrics_word_pronunciation);
            } else {
                arrayMapM17184b0 = null;
            }
            aVar.f47130I = arrayMapM17184b0;
            LyricsWordVector words = c13583a6.m17463C() ? lyricsLineNative.getWords() : lyricsLineNative.getPronunciationWords();
            C19981l.m26522d(words);
            ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap8 = aVar.f47130I;
            C19981l.m26524f(karaokeLineFlexbox, "karaokeLineFlexbox");
            str2 = str7;
            int i30 = lineId;
            treeSet = treeSet3;
            final AbstractC22569o9 abstractC22569o10 = abstractC22569o9;
            aVar.f47128G = c13583a6.m17185c0(words, arrayMap8, karaokeLineFlexbox, R.layout.lyrics_word_karaoke, i30, zM19366a2, z39);
            if (z13) {
                C19981l.m26522d(str);
                c13583a3 = this;
                i21 = i12;
                c13583a3.m17178V(str, karaokeLineFlexbox, R.layout.lyrics_translation_line_karaoke, zM19366a2, i21);
            } else {
                c13583a3 = this;
                i21 = i12;
            }
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c13583a3.m17183a0(i30, karaokeLineFlexbox), C16311C.BUFFER_FLAG_ENCRYPTED);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            karaokeLineFlexbox.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            Integer numValueOf = (!z15 || (viewFindViewById2 = karaokeLineFlexbox.findViewById(R.id.song_lyrics_word)) == null) ? null : Integer.valueOf(viewFindViewById2.getMeasuredHeight());
            InterfaceC21233l<? super C6755c, Boolean> c13903y = new C13903y(0, abstractC22569o10, z13);
            karaokeLineFlexbox.m16134v();
            karaokeLineFlexbox.m16135w(numValueOf, c13903y);
            ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap9 = aVar.f47128G;
            if (arrayMap9 != null && (collectionValues4 = arrayMap9.values()) != null) {
                Iterator it2 = collectionValues4.iterator();
                while (it2.hasNext()) {
                    for (Iterator it3 = ((PlayerLyricsViewModel.C13896e) it2.next()).f48414n.values().iterator(); it3.hasNext(); it3 = it3) {
                        C15588t0 c15588t2 = (C15588t0) it3.next();
                        c15588t2.f52819b = karaokeLineFlexbox.m16133B(((Number) c15588t2.f52818a).intValue(), FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP);
                        it2 = it2;
                    }
                }
                Unit unit6 = Unit.f64582a;
            }
            if (z15 && (arrayMap3 = aVar.f47130I) != null && (collectionValues3 = arrayMap3.values()) != null) {
                Iterator it4 = collectionValues3.iterator();
                while (it4.hasNext()) {
                    for (Iterator it5 = ((PlayerLyricsViewModel.C13896e) it4.next()).f48414n.values().iterator(); it5.hasNext(); it5 = it5) {
                        C15588t0 c15588t3 = (C15588t0) it5.next();
                        c15588t3.f52819b = karaokeLineFlexbox.m16133B(((Number) c15588t3.f52818a).intValue(), FullWidthAlphaGradientFlexboxLayout.EnumC12078b.BOTTOM);
                        it4 = it4;
                    }
                }
                Unit unit7 = Unit.f64582a;
            }
            if (!z15 || zM19366a2 == z39) {
                c13583a4 = this;
                z18 = zM19366a2 ? 1 : 0;
                z39 = z39;
            } else {
                C13583A c13583a7 = this;
                c13583a7.m17193t0(karaokeLineFlexbox, zM19366a2, z39, z13, i21);
                z18 = zM19366a2 ? 1 : 0;
                z39 = z39;
                c13583a4 = c13583a7;
            }
            if (zM2860Q) {
                bgLineFlexbox.setVisibility(8);
                bgLineFlexbox.removeAllViews();
                bgLineFlexbox.m16134v();
                aVar.f47129H = null;
                i13 = i30;
                z17 = zM19366a3 ? 1 : 0;
                z19 = zM19366a5;
                c13583a = c13583a4;
            } else {
                if (z40) {
                    if (c13583a4.m17463C()) {
                        LyricsLine.LyricsLineNative lyricsLineNative6 = lyricsLineNative;
                        z36 = false;
                        backgroundWords = lyricsLineNative6.getPronunciationBackgroundWords(false);
                        lyricsLineNative3 = lyricsLineNative6;
                    } else {
                        LyricsLine.LyricsLineNative lyricsLineNative7 = lyricsLineNative;
                        z36 = false;
                        backgroundWords = lyricsLineNative7.getBackgroundWords(false);
                        lyricsLineNative3 = lyricsLineNative7;
                    }
                    C19981l.m26522d(backgroundWords);
                    C19981l.m26524f(bgLineFlexbox, str2);
                    arrayMapM17184b1 = c13583a4.m17184b0(backgroundWords, str6, bgLineFlexbox, R.layout.lyrics_word_pronunciation_bg);
                    lyricsLineNative2 = lyricsLineNative3;
                    r10 = z36;
                } else {
                    lyricsLineNative2 = lyricsLineNative;
                    r10 = 0;
                    arrayMapM17184b1 = null;
                }
                aVar.f47131J = arrayMapM17184b1;
                bgLineFlexbox.setVisibility(r10);
                LyricsWordVector backgroundWords2 = c13583a4.m17463C() ? lyricsLineNative2.getBackgroundWords(r10) : lyricsLineNative2.getPronunciationBackgroundWords(r10);
                C19981l.m26522d(backgroundWords2);
                ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMapM17185c0 = c13583a4.m17185c0(backgroundWords2, aVar.f47131J, bgLineFlexbox, R.layout.lyrics_word_karaoke_bg, i30, zM19366a3, zM19366a5);
                i13 = i30;
                aVar.f47129H = arrayMapM17185c0;
                if (z14 != 0) {
                    C19981l.m26522d(htmlTranslatedBackgroundVocalsLineText);
                    C13583A c13583a8 = this;
                    i22 = i21;
                    c13583a8.m17178V(htmlTranslatedBackgroundVocalsLineText, bgLineFlexbox, R.layout.lyrics_bg_translation_line_karaoke, z18 ? 1 : 0, i22);
                    c13583a5 = c13583a8;
                } else {
                    c13583a5 = this;
                    i22 = i21;
                }
                bgLineFlexbox.measure(View.MeasureSpec.makeMeasureSpec(c13583a5.m17183a0(i13, bgLineFlexbox), C16311C.BUFFER_FLAG_ENCRYPTED), iMakeMeasureSpec2);
                Integer numValueOf2 = (!z40 || (viewFindViewById = bgLineFlexbox.findViewById(R.id.song_lyrics_bg_word)) == null) ? null : Integer.valueOf(viewFindViewById.getMeasuredHeight());
                final boolean z45 = z14;
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: com.apple.android.music.player.z
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C6755c flexLine = (C6755c) obj;
                        C19981l.m26525g(flexLine, "flexLine");
                        return Boolean.valueOf(!z45 || abstractC22569o10.f74836X.getChildAt(flexLine.f22931o).findViewById(R.id.lyrics_bg_translation_line) == null);
                    }
                };
                bgLineFlexbox.m16134v();
                bgLineFlexbox.m16135w(numValueOf2, interfaceC21233l);
                int measuredHeight = bgLineFlexbox.getMeasuredHeight();
                aVar.f47134M = measuredHeight;
                C13679K c13679k = c13583a5.f47120y;
                if (c13679k != null) {
                    c13679k.f47733a.f47811L0.put(i13, measuredHeight);
                    Unit unit8 = Unit.f64582a;
                }
                ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap10 = aVar.f47129H;
                if (arrayMap10 != null && (collectionValues2 = arrayMap10.values()) != null) {
                    Iterator<T> it6 = collectionValues2.iterator();
                    while (it6.hasNext()) {
                        for (C15588t0 c15588t4 : ((PlayerLyricsViewModel.C13896e) it6.next()).f48414n.values()) {
                            c15588t4.f52819b = bgLineFlexbox.m16133B(((Number) c15588t4.f52818a).intValue(), FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP);
                        }
                    }
                    Unit unit9 = Unit.f64582a;
                }
                if (z40 && (arrayMap2 = aVar.f47131J) != null && (collectionValues = arrayMap2.values()) != null) {
                    Iterator<T> it7 = collectionValues.iterator();
                    while (it7.hasNext()) {
                        for (C15588t0 c15588t5 : ((PlayerLyricsViewModel.C13896e) it7.next()).f48414n.values()) {
                            c15588t5.f52819b = bgLineFlexbox.m16133B(((Number) c15588t5.f52818a).intValue(), FullWidthAlphaGradientFlexboxLayout.EnumC12078b.BOTTOM);
                        }
                    }
                    Unit unit10 = Unit.f64582a;
                }
                if (!z40 || zM19366a3 == zM19366a5) {
                    z14 = z45;
                    z17 = zM19366a3 ? 1 : 0;
                    z19 = zM19366a5;
                    c13583a = c13583a5;
                } else {
                    c13583a5.m17193t0(bgLineFlexbox, zM19366a3, zM19366a5, z45, i22);
                    z17 = zM19366a3 ? 1 : 0;
                    z19 = zM19366a5;
                    z14 = z45;
                    c13583a = c13583a5;
                }
            }
        } else {
            z17 = zM19366a3 ? 1 : 0;
            z18 = zM19366a2 ? 1 : 0;
            z19 = zM19366a5;
            str2 = str7;
            i13 = lineId;
            treeSet = treeSet3;
            c13583a = c13583a6;
        }
        ArrayList arrayListM14392v = C10076o.m14392v(aVar.f47128G);
        ArrayList arrayListM14392v2 = C10076o.m14392v(c13583a.f47118w);
        SparseArray<SortedSet<Integer>> sparseArray4 = c13583a.f47119x;
        if (!zM2860Q) {
            arrayListM14392v.add(aVar.f47129H);
            arrayListM14392v2.add(sparseArray4);
        }
        ViewDataBinding viewDataBinding4 = viewDataBinding;
        AbstractC22569o9 abstractC22569o11 = viewDataBinding4 instanceof AbstractC22569o9 ? (AbstractC22569o9) viewDataBinding4 : null;
        int[] iArr29 = c13583a.f47094X;
        int[] iArr30 = c13583a.f47085O;
        int[] iArr31 = c13583a.f47095Y;
        boolean z46 = z17;
        int[] iArr32 = c13583a.f47086P;
        if (abstractC22569o11 == null || m17159q0()) {
            boolean z47 = z13;
            int i31 = 0;
            if (abstractC22569o11 != null) {
                boolean zContains = treeSet2.contains(Integer.valueOf(i13));
                Iterator it8 = arrayListM14392v.iterator();
                while (it8.hasNext()) {
                    int i32 = ((ArrayMap) it8.next()) == aVar.f47129H ? 1 : i31;
                    boolean z48 = i32 != 0 ? z14 : z47;
                    if (i32 == 0) {
                        iArr = zContains ? iArr30 : iArr32;
                        fullWidthAlphaGradientFlexboxLayout = abstractC22569o11.f74837Y;
                        z20 = z18;
                        iArr2 = iArr32;
                    } else {
                        iArr = zContains ? iArr29 : iArr31;
                        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout9 = abstractC22569o11.f74836X;
                        z20 = z46 ? 1 : 0;
                        fullWidthAlphaGradientFlexboxLayout = fullWidthAlphaGradientFlexboxLayout9;
                        iArr2 = iArr31;
                    }
                    int i33 = i31;
                    for (Object obj : fullWidthAlphaGradientFlexboxLayout.getAllMasks()) {
                        int i34 = i33 + 1;
                        if (i33 < 0) {
                            C10076o.m14396z();
                            throw null;
                        }
                        FullWidthAlphaGradientFlexboxLayout.C12077a c12077a = (FullWidthAlphaGradientFlexboxLayout.C12077a) obj;
                        if (z48) {
                            z21 = zContains;
                            if (c12077a.f43530d == fullWidthAlphaGradientFlexboxLayout.getFlexItemCount() - 1) {
                                iArr3 = iArr2;
                            }
                            if (z20) {
                                f10 = 1.0f;
                            } else {
                                f10 = 0.0f;
                            }
                            c12077a.m16140b(iArr3, null, Float.valueOf(f10));
                            it8 = it8;
                            i33 = i34;
                            zContains = z21;
                            i31 = 0;
                        } else {
                            z21 = zContains;
                        }
                        iArr3 = iArr;
                        if (z20) {
                            f10 = 1.0f;
                        } else {
                            f10 = 0.0f;
                        }
                        c12077a.m16140b(iArr3, null, Float.valueOf(f10));
                        it8 = it8;
                        i33 = i34;
                        zContains = z21;
                        i31 = 0;
                    }
                }
            } else {
                C0532k.m1028e();
            }
        } else {
            SparseArray<SortedSet<Integer>> sparseArray5 = sparseArray4;
            boolean zContains2 = treeSet.contains(Integer.valueOf(i13));
            FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout10 = abstractC22569o11.f74837Y;
            if (fullWidthAlphaGradientFlexboxLayout10.getScaleX() == f13) {
                z22 = zContains2;
            } else {
                z22 = zContains2;
                if (!aVar.f47125D) {
                    z23 = false;
                }
                if (z22 || !z23) {
                    z24 = false;
                } else {
                    z24 = true;
                }
                iArr4 = c13583a.f47097a0;
                z25 = z19;
                iArr5 = c13583a.f47096Z;
                iArr6 = c13583a.f47088R;
                iArr7 = c13583a.f47087Q;
                fullWidthAlphaGradientFlexboxLayout2 = abstractC22569o11.f74836X;
                if (z37) {
                    iArr8 = iArr4;
                } else {
                    iArr8 = iArr4;
                    linkedHashSet = c13583a.f47115t;
                    if (linkedHashSet.contains(Integer.valueOf(i13))) {
                        linkedHashSet.remove(Integer.valueOf(i13));
                        if (z24 || ((num3 = c13583a.f47116u) != null && i13 == num3.intValue())) {
                            if (z24) {
                                it = arrayListM14392v.iterator();
                                while (it.hasNext()) {
                                    if (((ArrayMap) it.next()) == aVar.f47129H) {
                                        if (z46) {
                                            iArr25 = iArr8;
                                        } else {
                                            iArr25 = iArr5;
                                        }
                                        if (z40) {
                                            if (z25) {
                                                iArr28 = iArr8;
                                            } else {
                                                iArr28 = iArr5;
                                            }
                                            Boolean boolValueOf3 = Boolean.valueOf(z25);
                                            z35 = z46 ? 1 : 0;
                                            fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout2;
                                            boolValueOf2 = boolValueOf3;
                                            iArr27 = iArr28;
                                            z34 = z14;
                                        } else {
                                            z35 = z46 ? 1 : 0;
                                            fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout2;
                                            z34 = z14;
                                            iArr27 = null;
                                            boolValueOf2 = null;
                                        }
                                    } else {
                                        if (z18) {
                                            iArr25 = iArr6;
                                        } else {
                                            iArr25 = iArr7;
                                        }
                                        if (z15) {
                                            if (z39) {
                                                iArr26 = iArr6;
                                            } else {
                                                iArr26 = iArr7;
                                            }
                                            boolValueOf2 = Boolean.valueOf(z39);
                                            fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout10;
                                            z35 = z18;
                                            iArr27 = iArr26;
                                            z34 = z13;
                                        } else {
                                            z34 = z13;
                                            fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout10;
                                            z35 = z18;
                                            iArr27 = null;
                                            boolValueOf2 = null;
                                        }
                                    }
                                    final float fMax = c13583a.f47098b0 / Math.max(fullWidthAlphaGradientFlexboxLayout8.getWidth(), fullWidthAlphaGradientFlexboxLayout8.getMeasuredWidth());
                                    List<C6755c> flexLines = fullWidthAlphaGradientFlexboxLayout8.getFlexLines();
                                    Iterator it9 = it;
                                    C19981l.m26524f(flexLines, "getFlexLines(...)");
                                    final int iM14389s = C10076o.m14389s(flexLines);
                                    InterfaceC21238q interfaceC21238q = new InterfaceC21238q() { // from class: com.apple.android.music.player.p
                                        /* JADX WARN: Code duplicated, block: B:26:0x008c A[DONT_INVERT] */
                                        /* JADX WARN: Code duplicated, block: B:27:0x008e  */
                                        /* JADX WARN: Code duplicated, block: B:28:0x0092  */
                                        /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
                                        @Override // p803oi.InterfaceC21238q
                                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                            float f14;
                                            List allMasks = (List) obj2;
                                            final int[] gradientToUse = (int[]) obj3;
                                            final boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                            C19981l.m26525g(allMasks, "allMasks");
                                            C19981l.m26525g(gradientToUse, "gradientToUse");
                                            int i35 = 0;
                                            for (Object obj5 : allMasks) {
                                                int i36 = i35 + 1;
                                                if (i35 < 0) {
                                                    C10076o.m14396z();
                                                    throw null;
                                                }
                                                final FullWidthAlphaGradientFlexboxLayout.C12077a c12077a2 = (FullWidthAlphaGradientFlexboxLayout.C12077a) obj5;
                                                final float f15 = fMax;
                                                kotlin.Pair pair = !zBooleanValue ? new kotlin.Pair(Float.valueOf(0.0f), Float.valueOf((f15 * 1.0f) + 1)) : new kotlin.Pair(Float.valueOf(-(f15 * 1.0f)), Float.valueOf(1.0f));
                                                float fFloatValue = ((Number) pair.component1()).floatValue();
                                                float fFloatValue2 = ((Number) pair.component2()).floatValue();
                                                if (z34 && i35 == iM14389s) {
                                                    c12077a2.m16139a(zBooleanValue);
                                                } else if (zBooleanValue) {
                                                    float f16 = c12077a2.f43535i;
                                                    if (fFloatValue >= f16 || f16 > fFloatValue2) {
                                                        c12077a2.m16139a(zBooleanValue);
                                                    } else {
                                                        if (zBooleanValue) {
                                                            f14 = -(1.0f * f15);
                                                        } else {
                                                            f14 = (1.0f * f15) + 1;
                                                        }
                                                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(c12077a2.f43535i, f14);
                                                        valueAnimatorOfFloat.setDuration(C13449BR.isSeeAllInvisible);
                                                        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                                                        final C13583A c13583a9 = c13583a;
                                                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                            public final void onAnimationUpdate(ValueAnimator animation) {
                                                                C19981l.m26525g(animation, "animation");
                                                                Object animatedValue = animation.getAnimatedValue();
                                                                C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                                Float f17 = (Float) animatedValue;
                                                                float fFloatValue3 = f17.floatValue();
                                                                c13583a9.getClass();
                                                                c12077a2.m16140b(gradientToUse, C13583A.m17157m0(fFloatValue3, f15, zBooleanValue), f17);
                                                            }
                                                        });
                                                        valueAnimatorOfFloat.addListener(new C13603K(c12077a2, zBooleanValue));
                                                        valueAnimatorOfFloat.start();
                                                    }
                                                } else {
                                                    float f17 = c12077a2.f43535i;
                                                    if (fFloatValue > f17 || f17 >= fFloatValue2) {
                                                        c12077a2.m16139a(zBooleanValue);
                                                    } else {
                                                        if (zBooleanValue) {
                                                            f14 = (1.0f * f15) + 1;
                                                        } else {
                                                            f14 = -(1.0f * f15);
                                                        }
                                                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(c12077a2.f43535i, f14);
                                                        valueAnimatorOfFloat2.setDuration(C13449BR.isSeeAllInvisible);
                                                        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                                                        final C13583A c13583a10 = c13583a;
                                                        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                            public final void onAnimationUpdate(ValueAnimator animation) {
                                                                C19981l.m26525g(animation, "animation");
                                                                Object animatedValue = animation.getAnimatedValue();
                                                                C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                                Float f18 = (Float) animatedValue;
                                                                float fFloatValue3 = f18.floatValue();
                                                                c13583a10.getClass();
                                                                c12077a2.m16140b(gradientToUse, C13583A.m17157m0(fFloatValue3, f15, zBooleanValue), f18);
                                                            }
                                                        });
                                                        valueAnimatorOfFloat2.addListener(new C13603K(c12077a2, zBooleanValue));
                                                        valueAnimatorOfFloat2.start();
                                                    }
                                                }
                                                i35 = i36;
                                            }
                                            return Unit.f64582a;
                                        }
                                    };
                                    interfaceC21238q.invoke(fullWidthAlphaGradientFlexboxLayout8.m16136x(FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP), iArr25, Boolean.valueOf(z35));
                                    if (iArr27 == null && boolValueOf2 != null) {
                                        interfaceC21238q.invoke(fullWidthAlphaGradientFlexboxLayout8.m16136x(FullWidthAlphaGradientFlexboxLayout.EnumC12078b.BOTTOM), iArr27, boolValueOf2);
                                    }
                                    it = it9;
                                }
                            }
                        }
                    } else if (z24) {
                        it = arrayListM14392v.iterator();
                        while (it.hasNext()) {
                            if (((ArrayMap) it.next()) == aVar.f47129H) {
                                if (z46) {
                                    iArr25 = iArr8;
                                } else {
                                    iArr25 = iArr5;
                                }
                                if (z40) {
                                    if (z25) {
                                        iArr28 = iArr8;
                                    } else {
                                        iArr28 = iArr5;
                                    }
                                    Boolean boolValueOf4 = Boolean.valueOf(z25);
                                    z35 = z46 ? 1 : 0;
                                    fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout2;
                                    boolValueOf2 = boolValueOf4;
                                    iArr27 = iArr28;
                                    z34 = z14;
                                } else {
                                    z35 = z46 ? 1 : 0;
                                    fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout2;
                                    z34 = z14;
                                    iArr27 = null;
                                    boolValueOf2 = null;
                                }
                            } else {
                                if (z18) {
                                    iArr25 = iArr6;
                                } else {
                                    iArr25 = iArr7;
                                }
                                if (z15) {
                                    if (z39) {
                                        iArr26 = iArr6;
                                    } else {
                                        iArr26 = iArr7;
                                    }
                                    boolValueOf2 = Boolean.valueOf(z39);
                                    fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout10;
                                    z35 = z18;
                                    iArr27 = iArr26;
                                    z34 = z13;
                                } else {
                                    z34 = z13;
                                    fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout10;
                                    z35 = z18;
                                    iArr27 = null;
                                    boolValueOf2 = null;
                                }
                            }
                            final float fMax2 = c13583a.f47098b0 / Math.max(fullWidthAlphaGradientFlexboxLayout8.getWidth(), fullWidthAlphaGradientFlexboxLayout8.getMeasuredWidth());
                            List<C6755c> flexLines2 = fullWidthAlphaGradientFlexboxLayout8.getFlexLines();
                            Iterator it10 = it;
                            C19981l.m26524f(flexLines2, "getFlexLines(...)");
                            final int iM14389s2 = C10076o.m14389s(flexLines2);
                            InterfaceC21238q interfaceC21238q2 = new InterfaceC21238q() { // from class: com.apple.android.music.player.p
                                /* JADX WARN: Code duplicated, block: B:26:0x008c A[DONT_INVERT] */
                                /* JADX WARN: Code duplicated, block: B:27:0x008e  */
                                /* JADX WARN: Code duplicated, block: B:28:0x0092  */
                                /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
                                @Override // p803oi.InterfaceC21238q
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    float f14;
                                    List allMasks = (List) obj2;
                                    final int[] gradientToUse = (int[]) obj3;
                                    final boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                    C19981l.m26525g(allMasks, "allMasks");
                                    C19981l.m26525g(gradientToUse, "gradientToUse");
                                    int i35 = 0;
                                    for (Object obj5 : allMasks) {
                                        int i36 = i35 + 1;
                                        if (i35 < 0) {
                                            C10076o.m14396z();
                                            throw null;
                                        }
                                        final FullWidthAlphaGradientFlexboxLayout.C12077a c12077a2 = (FullWidthAlphaGradientFlexboxLayout.C12077a) obj5;
                                        final float f15 = fMax2;
                                        kotlin.Pair pair = !zBooleanValue ? new kotlin.Pair(Float.valueOf(0.0f), Float.valueOf((f15 * 1.0f) + 1)) : new kotlin.Pair(Float.valueOf(-(f15 * 1.0f)), Float.valueOf(1.0f));
                                        float fFloatValue = ((Number) pair.component1()).floatValue();
                                        float fFloatValue2 = ((Number) pair.component2()).floatValue();
                                        if (z34 && i35 == iM14389s2) {
                                            c12077a2.m16139a(zBooleanValue);
                                        } else if (zBooleanValue) {
                                            float f16 = c12077a2.f43535i;
                                            if (fFloatValue >= f16 || f16 > fFloatValue2) {
                                                c12077a2.m16139a(zBooleanValue);
                                            } else {
                                                if (zBooleanValue) {
                                                    f14 = -(1.0f * f15);
                                                } else {
                                                    f14 = (1.0f * f15) + 1;
                                                }
                                                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(c12077a2.f43535i, f14);
                                                valueAnimatorOfFloat2.setDuration(C13449BR.isSeeAllInvisible);
                                                valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                                                final C13583A c13583a10 = c13583a;
                                                valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                    public final void onAnimationUpdate(ValueAnimator animation) {
                                                        C19981l.m26525g(animation, "animation");
                                                        Object animatedValue = animation.getAnimatedValue();
                                                        C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                        Float f18 = (Float) animatedValue;
                                                        float fFloatValue3 = f18.floatValue();
                                                        c13583a10.getClass();
                                                        c12077a2.m16140b(gradientToUse, C13583A.m17157m0(fFloatValue3, f15, zBooleanValue), f18);
                                                    }
                                                });
                                                valueAnimatorOfFloat2.addListener(new C13603K(c12077a2, zBooleanValue));
                                                valueAnimatorOfFloat2.start();
                                            }
                                        } else {
                                            float f17 = c12077a2.f43535i;
                                            if (fFloatValue > f17 || f17 >= fFloatValue2) {
                                                c12077a2.m16139a(zBooleanValue);
                                            } else {
                                                if (zBooleanValue) {
                                                    f14 = (1.0f * f15) + 1;
                                                } else {
                                                    f14 = -(1.0f * f15);
                                                }
                                                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(c12077a2.f43535i, f14);
                                                valueAnimatorOfFloat3.setDuration(C13449BR.isSeeAllInvisible);
                                                valueAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
                                                final C13583A c13583a11 = c13583a;
                                                valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                    public final void onAnimationUpdate(ValueAnimator animation) {
                                                        C19981l.m26525g(animation, "animation");
                                                        Object animatedValue = animation.getAnimatedValue();
                                                        C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                        Float f18 = (Float) animatedValue;
                                                        float fFloatValue3 = f18.floatValue();
                                                        c13583a11.getClass();
                                                        c12077a2.m16140b(gradientToUse, C13583A.m17157m0(fFloatValue3, f15, zBooleanValue), f18);
                                                    }
                                                });
                                                valueAnimatorOfFloat3.addListener(new C13603K(c12077a2, zBooleanValue));
                                                valueAnimatorOfFloat3.start();
                                            }
                                        }
                                        i35 = i36;
                                    }
                                    return Unit.f64582a;
                                }
                            };
                            interfaceC21238q2.invoke(fullWidthAlphaGradientFlexboxLayout8.m16136x(FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP), iArr25, Boolean.valueOf(z35));
                            if (iArr27 == null) {
                            }
                            it = it10;
                        }
                    }
                }
                size = arrayListM14392v.size();
                i14 = 0;
                c13583a = c13583a;
                while (i14 < size) {
                    iArr11 = iArr7;
                    arrayMap = (ArrayMap) arrayListM14392v.get(i14);
                    if (arrayMap != null) {
                        arrayList = arrayListM14392v2;
                        SparseArray sparseArray6 = (SparseArray) arrayListM14392v2.get(i14);
                        i16 = size;
                        if (arrayMap == aVar.f47129H) {
                            z28 = true;
                        } else {
                            z28 = false;
                        }
                        if (z28) {
                            if (z24) {
                                iArr16 = iArr29;
                            } else {
                                iArr16 = iArr31;
                            }
                            if (z46) {
                                iArr17 = iArr8;
                            } else {
                                iArr17 = iArr5;
                            }
                            if (z40) {
                                if (z25) {
                                    iArr19 = iArr8;
                                } else {
                                    iArr19 = iArr5;
                                }
                                iArr18 = iArr19;
                                boolValueOf = Boolean.valueOf(z25);
                                fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout2;
                                fullWidthAlphaGradientFlexboxLayout10 = fullWidthAlphaGradientFlexboxLayout2;
                                z29 = false;
                            } else {
                                fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout2;
                                fullWidthAlphaGradientFlexboxLayout10 = fullWidthAlphaGradientFlexboxLayout2;
                                z29 = false;
                                boolValueOf = null;
                                iArr18 = null;
                            }
                            z30 = z46 ? 1 : 0;
                        } else {
                            if (z24) {
                                iArr16 = iArr30;
                            } else {
                                iArr16 = iArr32;
                            }
                            if (z18) {
                                iArr17 = iArr6;
                            } else {
                                iArr17 = iArr11;
                            }
                            if (z15) {
                                if (z39) {
                                    iArr24 = iArr6;
                                } else {
                                    iArr24 = iArr11;
                                }
                                iArr18 = iArr24;
                                boolValueOf = Boolean.valueOf(z39);
                                z29 = false;
                            } else {
                                z29 = false;
                                boolValueOf = null;
                                iArr18 = null;
                            }
                            z30 = z18;
                        }
                        iM17154h0 = m17154h0(arrayMap, sparseArray6, i13, z29);
                        if (iM17154h0 >= 0) {
                            i19 = 0;
                            c13583a2 = c13583a;
                            while (true) {
                                iArr21 = iArr16;
                                c13896eValueAt = arrayMap.valueAt(i19);
                                listM17155i0 = m17155i0(c13896eValueAt, z28);
                                for (ViewDataBinding viewDataBinding5 : listM17155i0) {
                                    boolean z49 = z28;
                                    PlayerLyricsViewModel.C13896e c13896e2 = c13896eValueAt;
                                    if (viewDataBinding5 instanceof AbstractC21981G9) {
                                        customTextView = ((AbstractC21981G9) viewDataBinding5).f71722X;
                                    } else {
                                        C19981l.m26523e(viewDataBinding5, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                                        customTextView = ((AbstractC21947E9) viewDataBinding5).f71577X;
                                    }
                                    C19981l.m26522d(customTextView);
                                    if (z24) {
                                        customTextView.setTranslationY(c13583a2.f47080J);
                                    } else {
                                        customTextView.setTranslationY(0.0f);
                                    }
                                    c13896eValueAt = c13896e2;
                                    z28 = z49;
                                }
                                z33 = z28;
                                c13896e = c13896eValueAt;
                                if (i19 == iM17154h0) {
                                    SparseArray<SortedSet<Integer>> sparseArray7 = sparseArray5;
                                    iArr15 = iArr30;
                                    boolean z50 = z30;
                                    iArr13 = iArr8;
                                    arrayList2 = arrayListM14392v;
                                    sparseArray2 = sparseArray7;
                                    fullWidthAlphaGradientFlexboxLayout5 = fullWidthAlphaGradientFlexboxLayout2;
                                    iArr16 = iArr21;
                                    i15 = i16;
                                    str5 = str2;
                                    viewDataBinding2 = viewDataBinding4;
                                    iArr14 = iArr31;
                                    i20 = i19;
                                    fullWidthAlphaGradientFlexboxLayout7 = fullWidthAlphaGradientFlexboxLayout10;
                                    iArr12 = iArr32;
                                    fullWidthAlphaGradientFlexboxLayout6 = fullWidthAlphaGradientFlexboxLayout10;
                                    z32 = z33;
                                    i17 = iM17154h0;
                                    c13583a2.m17180X(c13896e, listM17155i0, fullWidthAlphaGradientFlexboxLayout7, iArr16, iArr17, z50, FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP);
                                    iArr22 = iArr17;
                                    z31 = z50 ? 1 : 0;
                                    if (iArr18 != null || boolValueOf == null) {
                                        c13583a = this;
                                        iArr23 = iArr18;
                                    } else {
                                        ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap11 = !z32 ? aVar.f47130I : aVar.f47131J;
                                        PlayerLyricsViewModel.C13896e c13896e3 = arrayMap11 != null ? arrayMap11.get(Integer.valueOf(c13896e.f48404d)) : null;
                                        C13583A c13583a9 = this;
                                        iArr23 = iArr18;
                                        c13583a9.m17180X(c13896e3, m17155i0(c13896e3, z32), fullWidthAlphaGradientFlexboxLayout7, iArr16, iArr23, boolValueOf.booleanValue(), FullWidthAlphaGradientFlexboxLayout.EnumC12078b.BOTTOM);
                                        c13583a = c13583a9;
                                    }
                                } else {
                                    iArr22 = iArr17;
                                    fullWidthAlphaGradientFlexboxLayout6 = fullWidthAlphaGradientFlexboxLayout10;
                                    z31 = z30;
                                    iArr23 = iArr18;
                                    fullWidthAlphaGradientFlexboxLayout5 = fullWidthAlphaGradientFlexboxLayout2;
                                    iArr16 = iArr21;
                                    i15 = i16;
                                    i17 = iM17154h0;
                                    str5 = str2;
                                    iArr13 = iArr8;
                                    viewDataBinding2 = viewDataBinding4;
                                    i20 = i19;
                                    iArr14 = iArr31;
                                    arrayList2 = arrayListM14392v;
                                    sparseArray2 = sparseArray5;
                                    fullWidthAlphaGradientFlexboxLayout7 = fullWidthAlphaGradientFlexboxLayout10;
                                    iArr15 = iArr30;
                                    iArr12 = iArr32;
                                    z32 = z33;
                                    c13583a = c13583a2;
                                }
                                if (i20 != i17) {
                                    break;
                                }
                                int i35 = i20 + 1;
                                iArr18 = iArr23;
                                z28 = z32;
                                iArr30 = iArr15;
                                iArr31 = iArr14;
                                iArr32 = iArr12;
                                str2 = str5;
                                iArr17 = iArr22;
                                viewDataBinding4 = viewDataBinding2;
                                fullWidthAlphaGradientFlexboxLayout10 = fullWidthAlphaGradientFlexboxLayout7;
                                sparseArray5 = sparseArray2;
                                arrayListM14392v = arrayList2;
                                iArr8 = iArr13;
                                i16 = i15;
                                z30 = z31 ? 1 : 0;
                                fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout5;
                                i19 = i35;
                                iM17154h0 = i17;
                                fullWidthAlphaGradientFlexboxLayout10 = fullWidthAlphaGradientFlexboxLayout6;
                                c13583a2 = c13583a;
                            }
                        } else {
                            str5 = str2;
                            fullWidthAlphaGradientFlexboxLayout6 = fullWidthAlphaGradientFlexboxLayout10;
                            z31 = z30 ? 1 : 0;
                            fullWidthAlphaGradientFlexboxLayout5 = fullWidthAlphaGradientFlexboxLayout2;
                            fullWidthAlphaGradientFlexboxLayout7 = fullWidthAlphaGradientFlexboxLayout10;
                            i15 = i16;
                            i17 = iM17154h0;
                            iArr12 = iArr32;
                            iArr13 = iArr8;
                            viewDataBinding2 = viewDataBinding4;
                            z32 = z28;
                            iArr14 = iArr31;
                            arrayList2 = arrayListM14392v;
                            sparseArray2 = sparseArray5;
                            iArr15 = iArr30;
                        }
                        int size4 = arrayMap.size() - 1;
                        i18 = i17 + 1;
                        if (i18 >= 0 && i18 <= size4) {
                            PlayerLyricsViewModel.C13896e c13896eValueAt4 = arrayMap.valueAt(i18);
                            c15588t0 = (C15588t0) c13896eValueAt4.f48414n.get((ViewDataBinding) C10083v.m14457m0(m17155i0(c13896eValueAt4, z32)));
                            if (c15588t0 != null) {
                                num = (Integer) c15588t0.f52819b;
                            } else {
                                num = null;
                            }
                            if (num != null) {
                                if (i17 > -1) {
                                    PlayerLyricsViewModel.C13896e c13896eValueAt5 = arrayMap.valueAt(i17);
                                    c15588t1 = (C15588t0) c13896eValueAt5.f48414n.get((ViewDataBinding) C10083v.m14457m0(m17155i0(c13896eValueAt5, z32)));
                                    if (c15588t1 != null) {
                                        num2 = (Integer) c15588t1.f52819b;
                                    } else {
                                        num2 = null;
                                    }
                                } else {
                                    num2 = null;
                                }
                                if (z32) {
                                    iArr20 = iArr14;
                                } else {
                                    iArr20 = iArr12;
                                }
                                c4771o = new C4771o(num2, iArr20);
                                c4771o.invoke(fullWidthAlphaGradientFlexboxLayout7.m16137y(num.intValue(), FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP), Boolean.valueOf(z31));
                                if (boolValueOf != null) {
                                    c4771o.invoke(fullWidthAlphaGradientFlexboxLayout7.m16137y(num.intValue(), FullWidthAlphaGradientFlexboxLayout.EnumC12078b.BOTTOM), boolValueOf);
                                }
                            }
                        }
                    } else {
                        arrayList = arrayListM14392v2;
                        i15 = size;
                        i14 = i14;
                        fullWidthAlphaGradientFlexboxLayout5 = fullWidthAlphaGradientFlexboxLayout2;
                        iArr29 = iArr29;
                        iArr12 = iArr32;
                        z13 = z13;
                        str5 = str2;
                        fullWidthAlphaGradientFlexboxLayout6 = fullWidthAlphaGradientFlexboxLayout10;
                        iArr13 = iArr8;
                        viewDataBinding2 = viewDataBinding4;
                        iArr14 = iArr31;
                        arrayList2 = arrayListM14392v;
                        sparseArray2 = sparseArray5;
                        iArr15 = iArr30;
                    }
                    i14++;
                    iArr30 = iArr15;
                    iArr31 = iArr14;
                    iArr7 = iArr11;
                    arrayListM14392v2 = arrayList;
                    z13 = z13;
                    iArr29 = iArr29;
                    size = i15;
                    iArr32 = iArr12;
                    fullWidthAlphaGradientFlexboxLayout10 = fullWidthAlphaGradientFlexboxLayout6;
                    str2 = str5;
                    fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout5;
                    viewDataBinding4 = viewDataBinding2;
                    sparseArray5 = sparseArray2;
                    arrayListM14392v = arrayList2;
                    iArr8 = iArr13;
                    c13583a = c13583a;
                }
                fullWidthAlphaGradientFlexboxLayout3 = fullWidthAlphaGradientFlexboxLayout2;
                iArr9 = iArr32;
                z26 = z13;
                str3 = str2;
                fullWidthAlphaGradientFlexboxLayout4 = fullWidthAlphaGradientFlexboxLayout10;
                sparseArray = sparseArray5;
                ViewDataBinding viewDataBinding6 = viewDataBinding4;
                iArr10 = iArr31;
                if (zM2860Q) {
                    str4 = str3;
                } else {
                    if (sparseArray.get(i13) != null) {
                        z27 = true;
                    } else {
                        z27 = false;
                    }
                    if (!z24 || z27) {
                        str4 = str3;
                    } else {
                        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout11 = ((AbstractC22569o9) viewDataBinding6).f74836X;
                        str4 = str3;
                        C19981l.m26524f(fullWidthAlphaGradientFlexboxLayout11, str4);
                        ViewGroup.LayoutParams layoutParams3 = fullWidthAlphaGradientFlexboxLayout11.getLayoutParams();
                        if (layoutParams3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        layoutParams3.height = 0;
                        fullWidthAlphaGradientFlexboxLayout11.setLayoutParams(layoutParams3);
                    }
                }
                c12955v = new C12955V(1);
                if (z26) {
                    c12955v.invoke(iArr9, fullWidthAlphaGradientFlexboxLayout4, Boolean.valueOf(z18));
                }
                if (z14) {
                    C19981l.m26524f(fullWidthAlphaGradientFlexboxLayout3, str4);
                    c12955v.invoke(iArr10, fullWidthAlphaGradientFlexboxLayout3, Boolean.valueOf(z46));
                }
            }
            z23 = true;
            if (z22) {
                z24 = false;
            } else {
                z24 = false;
            }
            iArr4 = c13583a.f47097a0;
            z25 = z19;
            iArr5 = c13583a.f47096Z;
            iArr6 = c13583a.f47088R;
            iArr7 = c13583a.f47087Q;
            fullWidthAlphaGradientFlexboxLayout2 = abstractC22569o11.f74836X;
            if (z37) {
                iArr8 = iArr4;
                linkedHashSet = c13583a.f47115t;
                if (linkedHashSet.contains(Integer.valueOf(i13))) {
                    linkedHashSet.remove(Integer.valueOf(i13));
                    if (z24) {
                        if (z24) {
                            it = arrayListM14392v.iterator();
                            while (it.hasNext()) {
                                if (((ArrayMap) it.next()) == aVar.f47129H) {
                                    if (z46) {
                                        iArr25 = iArr8;
                                    } else {
                                        iArr25 = iArr5;
                                    }
                                    if (z40) {
                                        if (z25) {
                                            iArr28 = iArr8;
                                        } else {
                                            iArr28 = iArr5;
                                        }
                                        Boolean boolValueOf5 = Boolean.valueOf(z25);
                                        z35 = z46 ? 1 : 0;
                                        fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout2;
                                        boolValueOf2 = boolValueOf5;
                                        iArr27 = iArr28;
                                        z34 = z14;
                                    } else {
                                        z35 = z46 ? 1 : 0;
                                        fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout2;
                                        z34 = z14;
                                        iArr27 = null;
                                        boolValueOf2 = null;
                                    }
                                } else {
                                    if (z18) {
                                        iArr25 = iArr6;
                                    } else {
                                        iArr25 = iArr7;
                                    }
                                    if (z15) {
                                        if (z39) {
                                            iArr26 = iArr6;
                                        } else {
                                            iArr26 = iArr7;
                                        }
                                        boolValueOf2 = Boolean.valueOf(z39);
                                        fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout10;
                                        z35 = z18;
                                        iArr27 = iArr26;
                                        z34 = z13;
                                    } else {
                                        z34 = z13;
                                        fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout10;
                                        z35 = z18;
                                        iArr27 = null;
                                        boolValueOf2 = null;
                                    }
                                }
                                final float fMax3 = c13583a.f47098b0 / Math.max(fullWidthAlphaGradientFlexboxLayout8.getWidth(), fullWidthAlphaGradientFlexboxLayout8.getMeasuredWidth());
                                List<C6755c> flexLines3 = fullWidthAlphaGradientFlexboxLayout8.getFlexLines();
                                Iterator it11 = it;
                                C19981l.m26524f(flexLines3, "getFlexLines(...)");
                                final int iM14389s3 = C10076o.m14389s(flexLines3);
                                InterfaceC21238q interfaceC21238q3 = new InterfaceC21238q() { // from class: com.apple.android.music.player.p
                                    /* JADX WARN: Code duplicated, block: B:26:0x008c A[DONT_INVERT] */
                                    /* JADX WARN: Code duplicated, block: B:27:0x008e  */
                                    /* JADX WARN: Code duplicated, block: B:28:0x0092  */
                                    /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
                                    @Override // p803oi.InterfaceC21238q
                                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                        float f14;
                                        List allMasks = (List) obj2;
                                        final int[] gradientToUse = (int[]) obj3;
                                        final boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                        C19981l.m26525g(allMasks, "allMasks");
                                        C19981l.m26525g(gradientToUse, "gradientToUse");
                                        int i36 = 0;
                                        for (Object obj5 : allMasks) {
                                            int i37 = i36 + 1;
                                            if (i36 < 0) {
                                                C10076o.m14396z();
                                                throw null;
                                            }
                                            final FullWidthAlphaGradientFlexboxLayout.C12077a c12077a2 = (FullWidthAlphaGradientFlexboxLayout.C12077a) obj5;
                                            final float f15 = fMax3;
                                            kotlin.Pair pair = !zBooleanValue ? new kotlin.Pair(Float.valueOf(0.0f), Float.valueOf((f15 * 1.0f) + 1)) : new kotlin.Pair(Float.valueOf(-(f15 * 1.0f)), Float.valueOf(1.0f));
                                            float fFloatValue = ((Number) pair.component1()).floatValue();
                                            float fFloatValue2 = ((Number) pair.component2()).floatValue();
                                            if (z34 && i36 == iM14389s3) {
                                                c12077a2.m16139a(zBooleanValue);
                                            } else if (zBooleanValue) {
                                                float f16 = c12077a2.f43535i;
                                                if (fFloatValue >= f16 || f16 > fFloatValue2) {
                                                    c12077a2.m16139a(zBooleanValue);
                                                } else {
                                                    if (zBooleanValue) {
                                                        f14 = -(1.0f * f15);
                                                    } else {
                                                        f14 = (1.0f * f15) + 1;
                                                    }
                                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(c12077a2.f43535i, f14);
                                                    valueAnimatorOfFloat3.setDuration(C13449BR.isSeeAllInvisible);
                                                    valueAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
                                                    final C13583A c13583a11 = c13583a;
                                                    valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                        public final void onAnimationUpdate(ValueAnimator animation) {
                                                            C19981l.m26525g(animation, "animation");
                                                            Object animatedValue = animation.getAnimatedValue();
                                                            C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                            Float f18 = (Float) animatedValue;
                                                            float fFloatValue3 = f18.floatValue();
                                                            c13583a11.getClass();
                                                            c12077a2.m16140b(gradientToUse, C13583A.m17157m0(fFloatValue3, f15, zBooleanValue), f18);
                                                        }
                                                    });
                                                    valueAnimatorOfFloat3.addListener(new C13603K(c12077a2, zBooleanValue));
                                                    valueAnimatorOfFloat3.start();
                                                }
                                            } else {
                                                float f17 = c12077a2.f43535i;
                                                if (fFloatValue > f17 || f17 >= fFloatValue2) {
                                                    c12077a2.m16139a(zBooleanValue);
                                                } else {
                                                    if (zBooleanValue) {
                                                        f14 = (1.0f * f15) + 1;
                                                    } else {
                                                        f14 = -(1.0f * f15);
                                                    }
                                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(c12077a2.f43535i, f14);
                                                    valueAnimatorOfFloat4.setDuration(C13449BR.isSeeAllInvisible);
                                                    valueAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
                                                    final C13583A c13583a12 = c13583a;
                                                    valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                        public final void onAnimationUpdate(ValueAnimator animation) {
                                                            C19981l.m26525g(animation, "animation");
                                                            Object animatedValue = animation.getAnimatedValue();
                                                            C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                            Float f18 = (Float) animatedValue;
                                                            float fFloatValue3 = f18.floatValue();
                                                            c13583a12.getClass();
                                                            c12077a2.m16140b(gradientToUse, C13583A.m17157m0(fFloatValue3, f15, zBooleanValue), f18);
                                                        }
                                                    });
                                                    valueAnimatorOfFloat4.addListener(new C13603K(c12077a2, zBooleanValue));
                                                    valueAnimatorOfFloat4.start();
                                                }
                                            }
                                            i36 = i37;
                                        }
                                        return Unit.f64582a;
                                    }
                                };
                                interfaceC21238q3.invoke(fullWidthAlphaGradientFlexboxLayout8.m16136x(FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP), iArr25, Boolean.valueOf(z35));
                                if (iArr27 == null) {
                                }
                                it = it11;
                            }
                        }
                    } else if (z24) {
                        it = arrayListM14392v.iterator();
                        while (it.hasNext()) {
                            if (((ArrayMap) it.next()) == aVar.f47129H) {
                                if (z46) {
                                    iArr25 = iArr8;
                                } else {
                                    iArr25 = iArr5;
                                }
                                if (z40) {
                                    if (z25) {
                                        iArr28 = iArr8;
                                    } else {
                                        iArr28 = iArr5;
                                    }
                                    Boolean boolValueOf6 = Boolean.valueOf(z25);
                                    z35 = z46 ? 1 : 0;
                                    fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout2;
                                    boolValueOf2 = boolValueOf6;
                                    iArr27 = iArr28;
                                    z34 = z14;
                                } else {
                                    z35 = z46 ? 1 : 0;
                                    fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout2;
                                    z34 = z14;
                                    iArr27 = null;
                                    boolValueOf2 = null;
                                }
                            } else {
                                if (z18) {
                                    iArr25 = iArr6;
                                } else {
                                    iArr25 = iArr7;
                                }
                                if (z15) {
                                    if (z39) {
                                        iArr26 = iArr6;
                                    } else {
                                        iArr26 = iArr7;
                                    }
                                    boolValueOf2 = Boolean.valueOf(z39);
                                    fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout10;
                                    z35 = z18;
                                    iArr27 = iArr26;
                                    z34 = z13;
                                } else {
                                    z34 = z13;
                                    fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout10;
                                    z35 = z18;
                                    iArr27 = null;
                                    boolValueOf2 = null;
                                }
                            }
                            final float fMax4 = c13583a.f47098b0 / Math.max(fullWidthAlphaGradientFlexboxLayout8.getWidth(), fullWidthAlphaGradientFlexboxLayout8.getMeasuredWidth());
                            List<C6755c> flexLines4 = fullWidthAlphaGradientFlexboxLayout8.getFlexLines();
                            Iterator it12 = it;
                            C19981l.m26524f(flexLines4, "getFlexLines(...)");
                            final int iM14389s4 = C10076o.m14389s(flexLines4);
                            InterfaceC21238q interfaceC21238q4 = new InterfaceC21238q() { // from class: com.apple.android.music.player.p
                                /* JADX WARN: Code duplicated, block: B:26:0x008c A[DONT_INVERT] */
                                /* JADX WARN: Code duplicated, block: B:27:0x008e  */
                                /* JADX WARN: Code duplicated, block: B:28:0x0092  */
                                /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
                                @Override // p803oi.InterfaceC21238q
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    float f14;
                                    List allMasks = (List) obj2;
                                    final int[] gradientToUse = (int[]) obj3;
                                    final boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                    C19981l.m26525g(allMasks, "allMasks");
                                    C19981l.m26525g(gradientToUse, "gradientToUse");
                                    int i36 = 0;
                                    for (Object obj5 : allMasks) {
                                        int i37 = i36 + 1;
                                        if (i36 < 0) {
                                            C10076o.m14396z();
                                            throw null;
                                        }
                                        final FullWidthAlphaGradientFlexboxLayout.C12077a c12077a2 = (FullWidthAlphaGradientFlexboxLayout.C12077a) obj5;
                                        final float f15 = fMax4;
                                        kotlin.Pair pair = !zBooleanValue ? new kotlin.Pair(Float.valueOf(0.0f), Float.valueOf((f15 * 1.0f) + 1)) : new kotlin.Pair(Float.valueOf(-(f15 * 1.0f)), Float.valueOf(1.0f));
                                        float fFloatValue = ((Number) pair.component1()).floatValue();
                                        float fFloatValue2 = ((Number) pair.component2()).floatValue();
                                        if (z34 && i36 == iM14389s4) {
                                            c12077a2.m16139a(zBooleanValue);
                                        } else if (zBooleanValue) {
                                            float f16 = c12077a2.f43535i;
                                            if (fFloatValue >= f16 || f16 > fFloatValue2) {
                                                c12077a2.m16139a(zBooleanValue);
                                            } else {
                                                if (zBooleanValue) {
                                                    f14 = -(1.0f * f15);
                                                } else {
                                                    f14 = (1.0f * f15) + 1;
                                                }
                                                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(c12077a2.f43535i, f14);
                                                valueAnimatorOfFloat4.setDuration(C13449BR.isSeeAllInvisible);
                                                valueAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
                                                final C13583A c13583a12 = c13583a;
                                                valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                    public final void onAnimationUpdate(ValueAnimator animation) {
                                                        C19981l.m26525g(animation, "animation");
                                                        Object animatedValue = animation.getAnimatedValue();
                                                        C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                        Float f18 = (Float) animatedValue;
                                                        float fFloatValue3 = f18.floatValue();
                                                        c13583a12.getClass();
                                                        c12077a2.m16140b(gradientToUse, C13583A.m17157m0(fFloatValue3, f15, zBooleanValue), f18);
                                                    }
                                                });
                                                valueAnimatorOfFloat4.addListener(new C13603K(c12077a2, zBooleanValue));
                                                valueAnimatorOfFloat4.start();
                                            }
                                        } else {
                                            float f17 = c12077a2.f43535i;
                                            if (fFloatValue > f17 || f17 >= fFloatValue2) {
                                                c12077a2.m16139a(zBooleanValue);
                                            } else {
                                                if (zBooleanValue) {
                                                    f14 = (1.0f * f15) + 1;
                                                } else {
                                                    f14 = -(1.0f * f15);
                                                }
                                                ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(c12077a2.f43535i, f14);
                                                valueAnimatorOfFloat5.setDuration(C13449BR.isSeeAllInvisible);
                                                valueAnimatorOfFloat5.setInterpolator(new LinearInterpolator());
                                                final C13583A c13583a13 = c13583a;
                                                valueAnimatorOfFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                    public final void onAnimationUpdate(ValueAnimator animation) {
                                                        C19981l.m26525g(animation, "animation");
                                                        Object animatedValue = animation.getAnimatedValue();
                                                        C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                        Float f18 = (Float) animatedValue;
                                                        float fFloatValue3 = f18.floatValue();
                                                        c13583a13.getClass();
                                                        c12077a2.m16140b(gradientToUse, C13583A.m17157m0(fFloatValue3, f15, zBooleanValue), f18);
                                                    }
                                                });
                                                valueAnimatorOfFloat5.addListener(new C13603K(c12077a2, zBooleanValue));
                                                valueAnimatorOfFloat5.start();
                                            }
                                        }
                                        i36 = i37;
                                    }
                                    return Unit.f64582a;
                                }
                            };
                            interfaceC21238q4.invoke(fullWidthAlphaGradientFlexboxLayout8.m16136x(FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP), iArr25, Boolean.valueOf(z35));
                            if (iArr27 == null) {
                            }
                            it = it12;
                        }
                    }
                } else if (z24) {
                    it = arrayListM14392v.iterator();
                    while (it.hasNext()) {
                        if (((ArrayMap) it.next()) == aVar.f47129H) {
                            if (z46) {
                                iArr25 = iArr8;
                            } else {
                                iArr25 = iArr5;
                            }
                            if (z40) {
                                if (z25) {
                                    iArr28 = iArr8;
                                } else {
                                    iArr28 = iArr5;
                                }
                                Boolean boolValueOf7 = Boolean.valueOf(z25);
                                z35 = z46 ? 1 : 0;
                                fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout2;
                                boolValueOf2 = boolValueOf7;
                                iArr27 = iArr28;
                                z34 = z14;
                            } else {
                                z35 = z46 ? 1 : 0;
                                fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout2;
                                z34 = z14;
                                iArr27 = null;
                                boolValueOf2 = null;
                            }
                        } else {
                            if (z18) {
                                iArr25 = iArr6;
                            } else {
                                iArr25 = iArr7;
                            }
                            if (z15) {
                                if (z39) {
                                    iArr26 = iArr6;
                                } else {
                                    iArr26 = iArr7;
                                }
                                boolValueOf2 = Boolean.valueOf(z39);
                                fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout10;
                                z35 = z18;
                                iArr27 = iArr26;
                                z34 = z13;
                            } else {
                                z34 = z13;
                                fullWidthAlphaGradientFlexboxLayout8 = fullWidthAlphaGradientFlexboxLayout10;
                                z35 = z18;
                                iArr27 = null;
                                boolValueOf2 = null;
                            }
                        }
                        final float fMax5 = c13583a.f47098b0 / Math.max(fullWidthAlphaGradientFlexboxLayout8.getWidth(), fullWidthAlphaGradientFlexboxLayout8.getMeasuredWidth());
                        List<C6755c> flexLines5 = fullWidthAlphaGradientFlexboxLayout8.getFlexLines();
                        Iterator it13 = it;
                        C19981l.m26524f(flexLines5, "getFlexLines(...)");
                        final int iM14389s5 = C10076o.m14389s(flexLines5);
                        InterfaceC21238q interfaceC21238q5 = new InterfaceC21238q() { // from class: com.apple.android.music.player.p
                            /* JADX WARN: Code duplicated, block: B:26:0x008c A[DONT_INVERT] */
                            /* JADX WARN: Code duplicated, block: B:27:0x008e  */
                            /* JADX WARN: Code duplicated, block: B:28:0x0092  */
                            /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
                            @Override // p803oi.InterfaceC21238q
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                float f14;
                                List allMasks = (List) obj2;
                                final int[] gradientToUse = (int[]) obj3;
                                final boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                C19981l.m26525g(allMasks, "allMasks");
                                C19981l.m26525g(gradientToUse, "gradientToUse");
                                int i36 = 0;
                                for (Object obj5 : allMasks) {
                                    int i37 = i36 + 1;
                                    if (i36 < 0) {
                                        C10076o.m14396z();
                                        throw null;
                                    }
                                    final FullWidthAlphaGradientFlexboxLayout.C12077a c12077a2 = (FullWidthAlphaGradientFlexboxLayout.C12077a) obj5;
                                    final float f15 = fMax5;
                                    kotlin.Pair pair = !zBooleanValue ? new kotlin.Pair(Float.valueOf(0.0f), Float.valueOf((f15 * 1.0f) + 1)) : new kotlin.Pair(Float.valueOf(-(f15 * 1.0f)), Float.valueOf(1.0f));
                                    float fFloatValue = ((Number) pair.component1()).floatValue();
                                    float fFloatValue2 = ((Number) pair.component2()).floatValue();
                                    if (z34 && i36 == iM14389s5) {
                                        c12077a2.m16139a(zBooleanValue);
                                    } else if (zBooleanValue) {
                                        float f16 = c12077a2.f43535i;
                                        if (fFloatValue >= f16 || f16 > fFloatValue2) {
                                            c12077a2.m16139a(zBooleanValue);
                                        } else {
                                            if (zBooleanValue) {
                                                f14 = -(1.0f * f15);
                                            } else {
                                                f14 = (1.0f * f15) + 1;
                                            }
                                            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(c12077a2.f43535i, f14);
                                            valueAnimatorOfFloat5.setDuration(C13449BR.isSeeAllInvisible);
                                            valueAnimatorOfFloat5.setInterpolator(new LinearInterpolator());
                                            final C13583A c13583a13 = c13583a;
                                            valueAnimatorOfFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                public final void onAnimationUpdate(ValueAnimator animation) {
                                                    C19981l.m26525g(animation, "animation");
                                                    Object animatedValue = animation.getAnimatedValue();
                                                    C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                    Float f18 = (Float) animatedValue;
                                                    float fFloatValue3 = f18.floatValue();
                                                    c13583a13.getClass();
                                                    c12077a2.m16140b(gradientToUse, C13583A.m17157m0(fFloatValue3, f15, zBooleanValue), f18);
                                                }
                                            });
                                            valueAnimatorOfFloat5.addListener(new C13603K(c12077a2, zBooleanValue));
                                            valueAnimatorOfFloat5.start();
                                        }
                                    } else {
                                        float f17 = c12077a2.f43535i;
                                        if (fFloatValue > f17 || f17 >= fFloatValue2) {
                                            c12077a2.m16139a(zBooleanValue);
                                        } else {
                                            if (zBooleanValue) {
                                                f14 = (1.0f * f15) + 1;
                                            } else {
                                                f14 = -(1.0f * f15);
                                            }
                                            ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(c12077a2.f43535i, f14);
                                            valueAnimatorOfFloat6.setDuration(C13449BR.isSeeAllInvisible);
                                            valueAnimatorOfFloat6.setInterpolator(new LinearInterpolator());
                                            final C13583A c13583a14 = c13583a;
                                            valueAnimatorOfFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                public final void onAnimationUpdate(ValueAnimator animation) {
                                                    C19981l.m26525g(animation, "animation");
                                                    Object animatedValue = animation.getAnimatedValue();
                                                    C19981l.m26523e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                    Float f18 = (Float) animatedValue;
                                                    float fFloatValue3 = f18.floatValue();
                                                    c13583a14.getClass();
                                                    c12077a2.m16140b(gradientToUse, C13583A.m17157m0(fFloatValue3, f15, zBooleanValue), f18);
                                                }
                                            });
                                            valueAnimatorOfFloat6.addListener(new C13603K(c12077a2, zBooleanValue));
                                            valueAnimatorOfFloat6.start();
                                        }
                                    }
                                    i36 = i37;
                                }
                                return Unit.f64582a;
                            }
                        };
                        interfaceC21238q5.invoke(fullWidthAlphaGradientFlexboxLayout8.m16136x(FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP), iArr25, Boolean.valueOf(z35));
                        if (iArr27 == null) {
                        }
                        it = it13;
                    }
                }
            } else {
                iArr8 = iArr4;
            }
            size = arrayListM14392v.size();
            i14 = 0;
            c13583a = c13583a;
            while (i14 < size) {
                iArr11 = iArr7;
                arrayMap = (ArrayMap) arrayListM14392v.get(i14);
                if (arrayMap != null) {
                    arrayList = arrayListM14392v2;
                    SparseArray sparseArray8 = (SparseArray) arrayListM14392v2.get(i14);
                    i16 = size;
                    if (arrayMap == aVar.f47129H) {
                        z28 = true;
                    } else {
                        z28 = false;
                    }
                    if (z28) {
                        if (z24) {
                            iArr16 = iArr30;
                        } else {
                            iArr16 = iArr32;
                        }
                        if (z18) {
                            iArr17 = iArr6;
                        } else {
                            iArr17 = iArr11;
                        }
                        if (z15) {
                            if (z39) {
                                iArr24 = iArr6;
                            } else {
                                iArr24 = iArr11;
                            }
                            iArr18 = iArr24;
                            boolValueOf = Boolean.valueOf(z39);
                            z29 = false;
                        } else {
                            z29 = false;
                            boolValueOf = null;
                            iArr18 = null;
                        }
                        z30 = z18;
                    } else {
                        if (z24) {
                            iArr16 = iArr29;
                        } else {
                            iArr16 = iArr31;
                        }
                        if (z46) {
                            iArr17 = iArr8;
                        } else {
                            iArr17 = iArr5;
                        }
                        if (z40) {
                            if (z25) {
                                iArr19 = iArr8;
                            } else {
                                iArr19 = iArr5;
                            }
                            iArr18 = iArr19;
                            boolValueOf = Boolean.valueOf(z25);
                            fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout2;
                            fullWidthAlphaGradientFlexboxLayout10 = fullWidthAlphaGradientFlexboxLayout2;
                            z29 = false;
                        } else {
                            fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout2;
                            fullWidthAlphaGradientFlexboxLayout10 = fullWidthAlphaGradientFlexboxLayout2;
                            z29 = false;
                            boolValueOf = null;
                            iArr18 = null;
                        }
                        z30 = z46 ? 1 : 0;
                    }
                    iM17154h0 = m17154h0(arrayMap, sparseArray8, i13, z29);
                    if (iM17154h0 >= 0) {
                        i19 = 0;
                        c13583a2 = c13583a;
                        while (true) {
                            iArr21 = iArr16;
                            c13896eValueAt = arrayMap.valueAt(i19);
                            listM17155i0 = m17155i0(c13896eValueAt, z28);
                            while (r42.hasNext()) {
                                boolean z410 = z28;
                                PlayerLyricsViewModel.C13896e c13896e4 = c13896eValueAt;
                                if (viewDataBinding5 instanceof AbstractC21981G9) {
                                    customTextView = ((AbstractC21981G9) viewDataBinding5).f71722X;
                                } else {
                                    C19981l.m26523e(viewDataBinding5, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                                    customTextView = ((AbstractC21947E9) viewDataBinding5).f71577X;
                                }
                                C19981l.m26522d(customTextView);
                                if (z24) {
                                    customTextView.setTranslationY(c13583a2.f47080J);
                                } else {
                                    customTextView.setTranslationY(0.0f);
                                }
                                c13896eValueAt = c13896e4;
                                z28 = z410;
                            }
                            z33 = z28;
                            c13896e = c13896eValueAt;
                            if (i19 == iM17154h0) {
                                SparseArray<SortedSet<Integer>> sparseArray9 = sparseArray5;
                                iArr15 = iArr30;
                                boolean z51 = z30;
                                iArr13 = iArr8;
                                arrayList2 = arrayListM14392v;
                                sparseArray2 = sparseArray9;
                                fullWidthAlphaGradientFlexboxLayout5 = fullWidthAlphaGradientFlexboxLayout2;
                                iArr16 = iArr21;
                                i15 = i16;
                                str5 = str2;
                                viewDataBinding2 = viewDataBinding4;
                                iArr14 = iArr31;
                                i20 = i19;
                                fullWidthAlphaGradientFlexboxLayout7 = fullWidthAlphaGradientFlexboxLayout10;
                                iArr12 = iArr32;
                                fullWidthAlphaGradientFlexboxLayout6 = fullWidthAlphaGradientFlexboxLayout10;
                                z32 = z33;
                                i17 = iM17154h0;
                                c13583a2.m17180X(c13896e, listM17155i0, fullWidthAlphaGradientFlexboxLayout7, iArr16, iArr17, z51, FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP);
                                iArr22 = iArr17;
                                z31 = z51 ? 1 : 0;
                                if (iArr18 != null) {
                                    c13583a = this;
                                    iArr23 = iArr18;
                                } else {
                                    c13583a = this;
                                    iArr23 = iArr18;
                                }
                            } else {
                                iArr22 = iArr17;
                                fullWidthAlphaGradientFlexboxLayout6 = fullWidthAlphaGradientFlexboxLayout10;
                                z31 = z30;
                                iArr23 = iArr18;
                                fullWidthAlphaGradientFlexboxLayout5 = fullWidthAlphaGradientFlexboxLayout2;
                                iArr16 = iArr21;
                                i15 = i16;
                                i17 = iM17154h0;
                                str5 = str2;
                                iArr13 = iArr8;
                                viewDataBinding2 = viewDataBinding4;
                                i20 = i19;
                                iArr14 = iArr31;
                                arrayList2 = arrayListM14392v;
                                sparseArray2 = sparseArray5;
                                fullWidthAlphaGradientFlexboxLayout7 = fullWidthAlphaGradientFlexboxLayout10;
                                iArr15 = iArr30;
                                iArr12 = iArr32;
                                z32 = z33;
                                c13583a = c13583a2;
                            }
                            if (i20 != i17) {
                                break;
                                break;
                            }
                            int i36 = i20 + 1;
                            iArr18 = iArr23;
                            z28 = z32;
                            iArr30 = iArr15;
                            iArr31 = iArr14;
                            iArr32 = iArr12;
                            str2 = str5;
                            iArr17 = iArr22;
                            viewDataBinding4 = viewDataBinding2;
                            fullWidthAlphaGradientFlexboxLayout10 = fullWidthAlphaGradientFlexboxLayout7;
                            sparseArray5 = sparseArray2;
                            arrayListM14392v = arrayList2;
                            iArr8 = iArr13;
                            i16 = i15;
                            z30 = z31 ? 1 : 0;
                            fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout5;
                            i19 = i36;
                            iM17154h0 = i17;
                            fullWidthAlphaGradientFlexboxLayout10 = fullWidthAlphaGradientFlexboxLayout6;
                            c13583a2 = c13583a;
                        }
                    } else {
                        str5 = str2;
                        fullWidthAlphaGradientFlexboxLayout6 = fullWidthAlphaGradientFlexboxLayout10;
                        z31 = z30 ? 1 : 0;
                        fullWidthAlphaGradientFlexboxLayout5 = fullWidthAlphaGradientFlexboxLayout2;
                        fullWidthAlphaGradientFlexboxLayout7 = fullWidthAlphaGradientFlexboxLayout10;
                        i15 = i16;
                        i17 = iM17154h0;
                        iArr12 = iArr32;
                        iArr13 = iArr8;
                        viewDataBinding2 = viewDataBinding4;
                        z32 = z28;
                        iArr14 = iArr31;
                        arrayList2 = arrayListM14392v;
                        sparseArray2 = sparseArray5;
                        iArr15 = iArr30;
                    }
                    int size5 = arrayMap.size() - 1;
                    i18 = i17 + 1;
                    if (i18 >= 0) {
                        PlayerLyricsViewModel.C13896e c13896eValueAt6 = arrayMap.valueAt(i18);
                        c15588t0 = (C15588t0) c13896eValueAt6.f48414n.get((ViewDataBinding) C10083v.m14457m0(m17155i0(c13896eValueAt6, z32)));
                        if (c15588t0 != null) {
                            num = (Integer) c15588t0.f52819b;
                        } else {
                            num = null;
                        }
                        if (num != null) {
                            if (i17 > -1) {
                                PlayerLyricsViewModel.C13896e c13896eValueAt7 = arrayMap.valueAt(i17);
                                c15588t1 = (C15588t0) c13896eValueAt7.f48414n.get((ViewDataBinding) C10083v.m14457m0(m17155i0(c13896eValueAt7, z32)));
                                if (c15588t1 != null) {
                                    num2 = (Integer) c15588t1.f52819b;
                                } else {
                                    num2 = null;
                                }
                            } else {
                                num2 = null;
                            }
                            if (z32) {
                                iArr20 = iArr12;
                            } else {
                                iArr20 = iArr14;
                            }
                            c4771o = new C4771o(num2, iArr20);
                            c4771o.invoke(fullWidthAlphaGradientFlexboxLayout7.m16137y(num.intValue(), FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP), Boolean.valueOf(z31));
                            if (boolValueOf != null) {
                                c4771o.invoke(fullWidthAlphaGradientFlexboxLayout7.m16137y(num.intValue(), FullWidthAlphaGradientFlexboxLayout.EnumC12078b.BOTTOM), boolValueOf);
                            }
                        }
                    }
                } else {
                    arrayList = arrayListM14392v2;
                    i15 = size;
                    i14 = i14;
                    fullWidthAlphaGradientFlexboxLayout5 = fullWidthAlphaGradientFlexboxLayout2;
                    iArr29 = iArr29;
                    iArr12 = iArr32;
                    z13 = z13;
                    str5 = str2;
                    fullWidthAlphaGradientFlexboxLayout6 = fullWidthAlphaGradientFlexboxLayout10;
                    iArr13 = iArr8;
                    viewDataBinding2 = viewDataBinding4;
                    iArr14 = iArr31;
                    arrayList2 = arrayListM14392v;
                    sparseArray2 = sparseArray5;
                    iArr15 = iArr30;
                }
                i14++;
                iArr30 = iArr15;
                iArr31 = iArr14;
                iArr7 = iArr11;
                arrayListM14392v2 = arrayList;
                z13 = z13;
                iArr29 = iArr29;
                size = i15;
                iArr32 = iArr12;
                fullWidthAlphaGradientFlexboxLayout10 = fullWidthAlphaGradientFlexboxLayout6;
                str2 = str5;
                fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout5;
                viewDataBinding4 = viewDataBinding2;
                sparseArray5 = sparseArray2;
                arrayListM14392v = arrayList2;
                iArr8 = iArr13;
                c13583a = c13583a;
            }
            fullWidthAlphaGradientFlexboxLayout3 = fullWidthAlphaGradientFlexboxLayout2;
            iArr9 = iArr32;
            z26 = z13;
            str3 = str2;
            fullWidthAlphaGradientFlexboxLayout4 = fullWidthAlphaGradientFlexboxLayout10;
            sparseArray = sparseArray5;
            ViewDataBinding viewDataBinding7 = viewDataBinding4;
            iArr10 = iArr31;
            if (zM2860Q) {
                str4 = str3;
            } else {
                if (sparseArray.get(i13) != null) {
                    z27 = true;
                } else {
                    z27 = false;
                }
                if (z24) {
                    str4 = str3;
                } else {
                    str4 = str3;
                }
            }
            c12955v = new C12955V(1);
            if (z26) {
                c12955v.invoke(iArr9, fullWidthAlphaGradientFlexboxLayout4, Boolean.valueOf(z18));
            }
            if (z14) {
                C19981l.m26524f(fullWidthAlphaGradientFlexboxLayout3, str4);
                c12955v.invoke(iArr10, fullWidthAlphaGradientFlexboxLayout3, Boolean.valueOf(z46));
            }
        }
        if (!c13583a.f47071A && !m17159q0()) {
            c13583a.m17188j0(aVar, i13);
        }
        Unit unit11 = Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:48:0x011a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0135  */
    /* JADX WARN: Code duplicated, block: B:51:0x0137  */
    /* JADX WARN: Code duplicated, block: B:55:0x0146  */
    /* JADX WARN: Code duplicated, block: B:58:0x0155  */
    /* JADX WARN: Code duplicated, block: B:60:0x0158 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:62:0x015c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x016c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:84:0x024f  */
    /* JADX WARN: Failed to extract var names
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v0 com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.checkAndRename(ProcessKotlinInternals.java:142)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processInvoke(ProcessKotlinInternals.java:125)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:98)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:85)
     */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: m */
    public final void mo10765m(RecyclerView.AbstractC9399D abstractC9399D, int i10, List payloads) {
        String str;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        String str2;
        boolean z17;
        boolean zM19366a;
        boolean zM19366a2;
        SparseArray<PlayerLyricsViewModel.C13892a> sparseArray;
        int i11;
        C13656f c13656f;
        int i12;
        C13656f c13656f2;
        boolean z18;
        C13679K c13679k;
        PlayerLyricsViewModel.C13892a c13892a;
        LyricsLine.LyricsLinePtr lyricsLinePtrM19235a;
        C13583A c13583a = this;
        a aVar = (a) abstractC9399D;
        C19981l.m26525g(payloads, "payloads");
        boolean zIsEmpty = payloads.isEmpty();
        LinkedHashSet linkedHashSet = aVar.f48240y;
        if (zIsEmpty) {
            linkedHashSet.clear();
            c13583a.mo196l(aVar, i10);
            return;
        }
        String str3 = AbstractC13826i1.f48230h;
        if (payloads.contains(str3)) {
            linkedHashSet.add(str3);
            if (c13583a.mo10768f(i10) == 3) {
                ViewDataBinding viewDataBinding = aVar.f48236u;
                C19981l.m26523e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
                AbstractC22569o9 abstractC22569o9 = (AbstractC22569o9) viewDataBinding;
                int iMo17164F = c13583a.mo17164F(i10, true);
                C15353j c15353j = c13583a.f47111p;
                LyricsLine.LyricsLineNative lyricsLineNative = (c15353j == null || (lyricsLinePtrM19235a = c15353j.m19235a(iMo17164F)) == null) ? null : lyricsLinePtrM19235a.get();
                if (lyricsLineNative == null) {
                    Objects.toString(c13583a.f47111p);
                    Objects.toString(lyricsLineNative);
                    return;
                }
                boolean z19 = c13583a.f48232d;
                FullWidthAlphaGradientFlexboxLayout karaokeLineFlexbox = abstractC22569o9.f74837Y;
                FullWidthAlphaGradientFlexboxLayout bgLineFlexbox = abstractC22569o9.f74836X;
                if (z19) {
                    String htmlLineText = lyricsLineNative.getHtmlLineText();
                    String htmlBackgroundVocalsLineText = lyricsLineNative.getHtmlBackgroundVocalsLineText();
                    String htmlTranslationLineText = lyricsLineNative.getHtmlTranslationLineText();
                    String htmlTranslatedBackgroundVocalsLineText = lyricsLineNative.getHtmlTranslatedBackgroundVocalsLineText();
                    String htmlPronunciationLineText = lyricsLineNative.getHtmlPronunciationLineText();
                    String htmlPronunciationBackgroundVocalsLineText = lyricsLineNative.getHtmlPronunciationBackgroundVocalsLineText();
                    LyricsLine.LyricsLineNative lyricsLineNative2 = lyricsLineNative;
                    if (c13583a.f48233e) {
                        C19981l.m26522d(htmlPronunciationLineText);
                        if (C1708A.m2860Q(htmlPronunciationLineText)) {
                            str = str3;
                        } else {
                            C19981l.m26522d(htmlLineText);
                            Locale locale = Locale.ROOT;
                            str = str3;
                            String lowerCase = htmlLineText.toLowerCase(locale);
                            C19981l.m26524f(lowerCase, "toLowerCase(...)");
                            String lowerCase2 = htmlPronunciationLineText.toLowerCase(locale);
                            C19981l.m26524f(lowerCase2, "toLowerCase(...)");
                            z12 = lowerCase.equals(lowerCase2) ? false : true;
                        }
                    } else {
                        str = str3;
                    }
                    if (c13583a.f48233e) {
                        C19981l.m26522d(htmlPronunciationBackgroundVocalsLineText);
                        if (C1708A.m2860Q(htmlPronunciationBackgroundVocalsLineText)) {
                            z13 = z12;
                        } else {
                            C19981l.m26522d(htmlBackgroundVocalsLineText);
                            Locale locale2 = Locale.ROOT;
                            z13 = z12;
                            String lowerCase3 = htmlBackgroundVocalsLineText.toLowerCase(locale2);
                            C19981l.m26524f(lowerCase3, "toLowerCase(...)");
                            String lowerCase4 = htmlPronunciationBackgroundVocalsLineText.toLowerCase(locale2);
                            C19981l.m26524f(lowerCase4, "toLowerCase(...)");
                            z14 = lowerCase3.equals(lowerCase4) ? false : true;
                        }
                    } else {
                        z13 = z12;
                    }
                    boolean zM19366a3 = C15506L0.m19366a(htmlPronunciationLineText);
                    boolean zM19366a4 = C15506L0.m19366a(htmlPronunciationBackgroundVocalsLineText);
                    C19981l.m26522d(htmlTranslationLineText);
                    if (C1708A.m2860Q(htmlTranslationLineText)) {
                        z15 = z14;
                    } else {
                        C19981l.m26522d(htmlLineText);
                        Locale locale3 = Locale.ROOT;
                        z15 = z14;
                        String lowerCase5 = htmlLineText.toLowerCase(locale3);
                        C19981l.m26524f(lowerCase5, "toLowerCase(...)");
                        String lowerCase6 = htmlTranslationLineText.toLowerCase(locale3);
                        C19981l.m26524f(lowerCase6, "toLowerCase(...)");
                        z16 = lowerCase5.equals(lowerCase6) ? false : true;
                        C19981l.m26522d(htmlTranslatedBackgroundVocalsLineText);
                        if (C1708A.m2860Q(htmlTranslatedBackgroundVocalsLineText)) {
                            str2 = htmlLineText;
                        } else {
                            C19981l.m26522d(htmlBackgroundVocalsLineText);
                            Locale locale4 = Locale.ROOT;
                            str2 = htmlLineText;
                            String lowerCase7 = htmlBackgroundVocalsLineText.toLowerCase(locale4);
                            C19981l.m26524f(lowerCase7, "toLowerCase(...)");
                            String lowerCase8 = htmlTranslatedBackgroundVocalsLineText.toLowerCase(locale4);
                            C19981l.m26524f(lowerCase8, "toLowerCase(...)");
                            z17 = lowerCase7.equals(lowerCase8) ? false : true;
                            zM19366a = C15506L0.m19366a(str2);
                            zM19366a2 = C15506L0.m19366a(htmlBackgroundVocalsLineText);
                            sparseArray = c13583a.f47100d0;
                            if (sparseArray != null || (c13892a = sparseArray.get(lyricsLineNative2.getLineId())) == null) {
                                i11 = 5;
                            } else {
                                i11 = c13892a.f48397c;
                            }
                            boolean z20 = !(z16 || !z13 || zM19366a == zM19366a3) || (z17 && z15 && zM19366a2 != zM19366a4);
                            c13656f = new C13656f();
                            if (z16 || z20) {
                                i12 = i11;
                                c13656f2 = c13656f;
                                z18 = zM19366a;
                                c13583a = this;
                            } else {
                                C19981l.m26524f(karaokeLineFlexbox, "karaokeLineFlexbox");
                                c13656f2 = c13656f;
                                i12 = i11;
                                c13583a = this;
                                c13583a.m17178V(htmlTranslationLineText, karaokeLineFlexbox, R.layout.lyrics_translation_line_karaoke, zM19366a, i12);
                                z18 = zM19366a;
                                karaokeLineFlexbox.measure(View.MeasureSpec.makeMeasureSpec(karaokeLineFlexbox.getWidth(), C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(0, 0));
                                karaokeLineFlexbox.m16135w(null, null);
                                c13656f2.invoke(c13583a.f47086P, karaokeLineFlexbox, Boolean.valueOf(z18));
                            }
                            if (z17 && !z20) {
                                C19981l.m26524f(r16, "bgLineFlexbox");
                                c13583a.m17178V(htmlTranslatedBackgroundVocalsLineText, r16, R.layout.lyrics_bg_translation_line_karaoke, z18, i12);
                                r16.measure(View.MeasureSpec.makeMeasureSpec(r16.getWidth(), C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(0, 0));
                                r16.m16135w(null, null);
                                c13656f2.invoke(c13583a.f47095Y, r16, Boolean.valueOf(zM19366a2));
                                aVar.f47134M = bgLineFlexbox.getMeasuredHeight();
                                c13679k = c13583a.f47120y;
                                if (c13679k != null) {
                                    c13679k.f47733a.f47811L0.put(lyricsLineNative2.getLineId(), aVar.f47134M);
                                }
                            }
                            z11 = z20;
                        }
                        zM19366a = C15506L0.m19366a(str2);
                        zM19366a2 = C15506L0.m19366a(htmlBackgroundVocalsLineText);
                        sparseArray = c13583a.f47100d0;
                        if (sparseArray != null) {
                            i11 = 5;
                        } else {
                            i11 = 5;
                        }
                        if (z16) {
                        }
                        c13656f = new C13656f();
                        if (z16) {
                            i12 = i11;
                            c13656f2 = c13656f;
                            z18 = zM19366a;
                            c13583a = this;
                        } else {
                            i12 = i11;
                            c13656f2 = c13656f;
                            z18 = zM19366a;
                            c13583a = this;
                        }
                        if (z17) {
                            C19981l.m26524f(r16, "bgLineFlexbox");
                            c13583a.m17178V(htmlTranslatedBackgroundVocalsLineText, r16, R.layout.lyrics_bg_translation_line_karaoke, z18, i12);
                            r16.measure(View.MeasureSpec.makeMeasureSpec(r16.getWidth(), C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(0, 0));
                            r16.m16135w(null, null);
                            c13656f2.invoke(c13583a.f47095Y, r16, Boolean.valueOf(zM19366a2));
                            aVar.f47134M = bgLineFlexbox.getMeasuredHeight();
                            c13679k = c13583a.f47120y;
                            if (c13679k != null) {
                                c13679k.f47733a.f47811L0.put(lyricsLineNative2.getLineId(), aVar.f47134M);
                            }
                        }
                        z11 = z20;
                    }
                    C19981l.m26522d(htmlTranslatedBackgroundVocalsLineText);
                    if (C1708A.m2860Q(htmlTranslatedBackgroundVocalsLineText)) {
                        C19981l.m26522d(htmlBackgroundVocalsLineText);
                        Locale locale5 = Locale.ROOT;
                        str2 = htmlLineText;
                        String lowerCase9 = htmlBackgroundVocalsLineText.toLowerCase(locale5);
                        C19981l.m26524f(lowerCase9, "toLowerCase(...)");
                        String lowerCase10 = htmlTranslatedBackgroundVocalsLineText.toLowerCase(locale5);
                        C19981l.m26524f(lowerCase10, "toLowerCase(...)");
                        if (lowerCase9.equals(lowerCase10)) {
                        }
                        zM19366a = C15506L0.m19366a(str2);
                        zM19366a2 = C15506L0.m19366a(htmlBackgroundVocalsLineText);
                        sparseArray = c13583a.f47100d0;
                        if (sparseArray != null) {
                            i11 = 5;
                        } else {
                            i11 = 5;
                        }
                        if (z16) {
                        }
                        c13656f = new C13656f();
                        if (z16) {
                            i12 = i11;
                            c13656f2 = c13656f;
                            z18 = zM19366a;
                            c13583a = this;
                        } else {
                            i12 = i11;
                            c13656f2 = c13656f;
                            z18 = zM19366a;
                            c13583a = this;
                        }
                        if (z17) {
                            C19981l.m26524f(r16, "bgLineFlexbox");
                            c13583a.m17178V(htmlTranslatedBackgroundVocalsLineText, r16, R.layout.lyrics_bg_translation_line_karaoke, z18, i12);
                            r16.measure(View.MeasureSpec.makeMeasureSpec(r16.getWidth(), C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(0, 0));
                            r16.m16135w(null, null);
                            c13656f2.invoke(c13583a.f47095Y, r16, Boolean.valueOf(zM19366a2));
                            aVar.f47134M = bgLineFlexbox.getMeasuredHeight();
                            c13679k = c13583a.f47120y;
                            if (c13679k != null) {
                                c13679k.f47733a.f47811L0.put(lyricsLineNative2.getLineId(), aVar.f47134M);
                            }
                        }
                        z11 = z20;
                    } else {
                        str2 = htmlLineText;
                    }
                    zM19366a = C15506L0.m19366a(str2);
                    zM19366a2 = C15506L0.m19366a(htmlBackgroundVocalsLineText);
                    sparseArray = c13583a.f47100d0;
                    if (sparseArray != null) {
                        i11 = 5;
                    } else {
                        i11 = 5;
                    }
                    if (z16) {
                    }
                    c13656f = new C13656f();
                    if (z16) {
                        i12 = i11;
                        c13656f2 = c13656f;
                        z18 = zM19366a;
                        c13583a = this;
                    } else {
                        i12 = i11;
                        c13656f2 = c13656f;
                        z18 = zM19366a;
                        c13583a = this;
                    }
                    if (z17) {
                        C19981l.m26524f(r16, "bgLineFlexbox");
                        c13583a.m17178V(htmlTranslatedBackgroundVocalsLineText, r16, R.layout.lyrics_bg_translation_line_karaoke, z18, i12);
                        r16.measure(View.MeasureSpec.makeMeasureSpec(r16.getWidth(), C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(0, 0));
                        r16.m16135w(null, null);
                        c13656f2.invoke(c13583a.f47095Y, r16, Boolean.valueOf(zM19366a2));
                        aVar.f47134M = bgLineFlexbox.getMeasuredHeight();
                        c13679k = c13583a.f47120y;
                        if (c13679k != null) {
                            c13679k.f47733a.f47811L0.put(lyricsLineNative2.getLineId(), aVar.f47134M);
                        }
                    }
                    z11 = z20;
                } else {
                    str = str3;
                    LyricsLine.LyricsLineNative lyricsLineNative3 = lyricsLineNative;
                    C7539b c7539b = new C7539b(1);
                    C19981l.m26524f(karaokeLineFlexbox, "karaokeLineFlexbox");
                    c7539b.invoke(karaokeLineFlexbox, Integer.valueOf(R.id.lyrics_translation_line));
                    C19981l.m26524f(bgLineFlexbox, "bgLineFlexbox");
                    if (((Boolean) c7539b.invoke(bgLineFlexbox, Integer.valueOf(R.id.lyrics_bg_translation_line))).booleanValue()) {
                        z10 = false;
                        bgLineFlexbox.measure(View.MeasureSpec.makeMeasureSpec(bgLineFlexbox.getWidth(), C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(0, 0));
                        aVar.f47134M = bgLineFlexbox.getMeasuredHeight();
                        C13679K c13679k2 = c13583a.f47120y;
                        if (c13679k2 != null) {
                            c13679k2.f47733a.f47811L0.put(lyricsLineNative3.getLineId(), aVar.f47134M);
                        }
                    }
                    z11 = z10;
                }
            } else {
                str = str3;
            }
            z10 = false;
            z11 = z10;
        } else {
            str = str3;
            z10 = false;
            z11 = z10;
        }
        String str4 = AbstractC13826i1.f48231i;
        if (payloads.contains(str4)) {
            linkedHashSet.add(str4);
        } else if (z11) {
            linkedHashSet.remove(str);
            linkedHashSet.add(str4);
        } else {
            EnumC13614O enumC13614O = EnumC13614O.LYRICS;
            if (payloads.contains(enumC13614O)) {
                linkedHashSet.add(enumC13614O);
            } else {
                EnumC13614O enumC13614O2 = EnumC13614O.TRANSLITERATION;
                if (!payloads.contains(enumC13614O2)) {
                    return;
                } else {
                    linkedHashSet.add(enumC13614O2);
                }
            }
        }
        aVar.f48239x = null;
        aVar.f47122A = null;
        c13583a.mo196l(aVar, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflater = this.f47109n;
        if (i10 == 1) {
            AbstractC22671u9 abstractC22671u9 = (AbstractC22671u9) C8878g.m11715d(layoutInflater, R.layout.lyrics_line_writers_credits, viewGroup, false, C8878g.f31039b);
            C19981l.m26522d(abstractC22671u9);
            return new a(abstractC22671u9);
        }
        if (i10 != 3) {
            AbstractC22535m9 abstractC22535m9 = (AbstractC22535m9) C8878g.m11715d(layoutInflater, R.layout.lyrics_line_instrumental, viewGroup, false, C8878g.f31039b);
            C19981l.m26522d(abstractC22535m9);
            return new a(abstractC22535m9);
        }
        AbstractC22569o9 abstractC22569o9 = (AbstractC22569o9) C8878g.m11715d(layoutInflater, R.layout.lyrics_line_karaoke, viewGroup, false, C8878g.f31039b);
        abstractC22569o9.mo29007o0(Float.valueOf(this.f47073C));
        abstractC22569o9.mo29009q0(Float.valueOf(this.f47074D));
        a aVar = new a(abstractC22569o9);
        ConstraintLayout constraintLayout = abstractC22569o9.f74838Z;
        constraintLayout.setTag(R.id.lyrics_line_view_holder, aVar);
        constraintLayout.setOnClickListener(this.f47121z);
        if (this.f47089S <= 0) {
            C13679K c13679k = this.f47120y;
            Integer numValueOf = c13679k != null ? Integer.valueOf(c13679k.f47733a.f47837l0.f73212d0.getWidth()) : null;
            if (numValueOf == null || numValueOf.intValue() <= 0) {
                throw new IllegalStateException("Unable to get the width (" + numValueOf + ") of the parent recyclerView. Something is very wrong.");
            }
            View view = abstractC22569o9.f74837Y;
            int paddingEnd = 0;
            while (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int marginStart = layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() : 0;
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                paddingEnd += view.getPaddingEnd() + view.getPaddingStart() + marginStart + (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginEnd() : 0);
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            this.f47089S = numValueOf.intValue() - paddingEnd;
        }
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if ((bagConfigM3016b != null ? bagConfigM3016b.getLyricsShareSignaturePrefix() : null) != null) {
            constraintLayout.setOnLongClickListener(this.f47108m);
        }
        aVar.f47132K = new ConsumableEventObserver<>(new C13881s(this, 0, aVar), new C11890h(this, 1, aVar));
        aVar.f47133L = new ConsumableEventObserver<>(new C4189X0(this, 3, aVar), new C6626J(this, 3, aVar));
        return aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: o */
    public final void mo198o(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        mo17196w();
        this.f47084N = null;
    }

    /* JADX INFO: renamed from: o0 */
    public final float m17190o0(Resources resources, int i10) {
        float f10;
        PlayerLyricsViewModel.C13892a c13892a;
        if (this.f47089S <= 0) {
            throw new IllegalArgumentException("mKaraokeLineEffectiveWidth not yet initialized!");
        }
        SparseArray<PlayerLyricsViewModel.C13892a> sparseArray = this.f47100d0;
        LyricsAgent.LyricsAgentNative.EnumC15355b enumC15355b = (sparseArray == null || (c13892a = sparseArray.get(i10)) == null) ? null : c13892a.f48396b;
        LyricsAgent.LyricsAgentNative.EnumC15355b enumC15355b2 = LyricsAgent.LyricsAgentNative.EnumC15355b.Person;
        boolean z10 = false;
        boolean z11 = enumC15355b != enumC15355b2;
        if (enumC15355b == enumC15355b2 && this.f47101e0 > 1) {
            z10 = true;
        }
        float f11 = this.f47089S;
        if (m17187g0() && (z11 || z10)) {
            ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
            f10 = resources.getFloat(R.dimen.lyrics_karaoke_duet_line_width_percent);
        } else {
            f10 = 1.0f;
        }
        return f11 * f10;
    }

    /* JADX INFO: renamed from: p0 */
    public final boolean m17191p0(int i10) {
        return this.f47114s.contains(Integer.valueOf(i10)) && !this.f47113r.contains(Integer.valueOf(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: s */
    public final void mo201s(RecyclerView.AbstractC9399D abstractC9399D) {
        a holder = (a) abstractC9399D;
        C19981l.m26525g(holder, "holder");
        ViewDataBinding viewDataBinding = holder.f48236u;
        if (viewDataBinding instanceof AbstractC22535m9) {
            mo17196w();
            return;
        }
        if (viewDataBinding instanceof AbstractC22569o9) {
            holder.f48237v = null;
            holder.f47136z = null;
            holder.f48238w = null;
            holder.f48239x = null;
            holder.f47122A = null;
            if (holder.f47123B != null) {
                holder.m13514c();
                Animator animator = holder.f47123B;
                if (animator != null) {
                    animator.cancel();
                }
            }
            if (holder.f47124C != null) {
                holder.m13514c();
                Animator animator2 = holder.f47124C;
                if (animator2 != null) {
                    animator2.cancel();
                }
            }
            holder.f47125D = false;
            holder.f47126E = false;
            holder.f47127F = null;
            ConsumableEventObserver<PlayerLyricsViewModel.C13896e> consumableEventObserver = holder.f47132K;
            AbstractC9138H<C13898a<PlayerLyricsViewModel.C13896e>> abstractC9138H = this.f47105j;
            if (consumableEventObserver != null) {
                abstractC9138H.removeObserver(consumableEventObserver);
            }
            ConsumableEventObserver<PlayerLyricsViewModel.C13896e> consumableEventObserver2 = holder.f47133L;
            if (consumableEventObserver2 != null) {
                abstractC9138H.removeObserver(consumableEventObserver2);
            }
            ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap = holder.f47128G;
            if (arrayMap != null) {
                arrayMap.clear();
            }
            holder.f47128G = null;
            ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap2 = holder.f47129H;
            if (arrayMap2 != null) {
                arrayMap2.clear();
            }
            holder.f47129H = null;
            ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap3 = holder.f47130I;
            if (arrayMap3 != null) {
                arrayMap3.clear();
            }
            holder.f47130I = null;
            ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap4 = holder.f47131J;
            if (arrayMap4 != null) {
                arrayMap4.clear();
            }
            holder.f47131J = null;
            holder.f47134M = 0;
            holder.f47135N = null;
            ((AbstractC22569o9) viewDataBinding).mo29008p0(Boolean.FALSE);
            if (viewDataBinding.mo11696v()) {
                viewDataBinding.m11694n();
            }
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final kotlin.Pair<Integer, LyricsAgent.LyricsAgentNative.EnumC15355b> m17192s0(SparseArray<PlayerLyricsViewModel.C13892a> sparseArray, String str, int i10) {
        int i11;
        LyricsLine.LyricsLinePtr lyricsLinePtrM19235a;
        LyricsLine.LyricsLineNative lyricsLineNative;
        LyricsLine.LyricsLinePtr lyricsLinePtrM19235a2;
        LyricsLine.LyricsLineNative lyricsLineNative2;
        SongInfo.SongInfoNative songInfoNative;
        LyricsAgent.LyricsAgentPtr agent;
        LyricsAgent.LyricsAgentNative lyricsAgentNative;
        int i12 = 1;
        String htmlLineText = null;
        if (TextUtils.isEmpty(str)) {
            return new kotlin.Pair<>(1, null);
        }
        SongInfo.SongInfoPtr songInfoPtr = this.f47110o;
        LyricsAgent.LyricsAgentNative.EnumC15355b type = (songInfoPtr == null || (songInfoNative = songInfoPtr.get()) == null || (agent = songInfoNative.getAgent(str)) == null || (lyricsAgentNative = agent.get()) == null) ? null : lyricsAgentNative.getType();
        int i13 = 6;
        if (i10 <= 0) {
            int i14 = type == null ? -1 : b.f47137a[type.ordinal()];
            if (i14 == 1) {
                i12 = 5;
            } else if (i14 == 2) {
                i12 = 6;
            }
            return new kotlin.Pair<>(Integer.valueOf(i12), type);
        }
        if (type == LyricsAgent.LyricsAgentNative.EnumC15355b.Group) {
            return new kotlin.Pair<>(1, type);
        }
        int i15 = i10 - 1;
        PlayerLyricsViewModel.C13892a c13892a = sparseArray.get(i15);
        if (c13892a == null || (i11 = c13892a.f48397c) == 1) {
            return m17192s0(sparseArray, str, i15);
        }
        if (str.equals(c13892a.f48395a)) {
            return new kotlin.Pair<>(Integer.valueOf(i11), type);
        }
        C15353j c15353j = this.f47111p;
        String htmlLineText2 = (c15353j == null || (lyricsLinePtrM19235a2 = c15353j.m19235a(i10)) == null || (lyricsLineNative2 = lyricsLinePtrM19235a2.get()) == null) ? null : lyricsLineNative2.getHtmlLineText();
        C15353j c15353j2 = this.f47111p;
        if (c15353j2 != null && (lyricsLinePtrM19235a = c15353j2.m19235a(i15)) != null && (lyricsLineNative = lyricsLinePtrM19235a.get()) != null) {
            htmlLineText = lyricsLineNative.getHtmlLineText();
        }
        boolean zM19366a = C15506L0.m19366a(htmlLineText2);
        boolean zM19366a2 = C15506L0.m19366a(htmlLineText);
        if (i11 != 5 ? zM19366a2 == zM19366a : zM19366a2 != zM19366a) {
            i13 = 5;
        }
        return new kotlin.Pair<>(Integer.valueOf(i13), type);
    }

    /* JADX INFO: renamed from: t0 */
    public final void m17193t0(FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, boolean z10, boolean z11, boolean z12, int i10) {
        boolean z13;
        View childAt;
        boolean z14 = true;
        List<C6755c> flexLines = fullWidthAlphaGradientFlexboxLayout.getFlexLines();
        C19981l.m26522d(flexLines);
        int iM14389s = C10076o.m14389s(flexLines);
        int i11 = 0;
        int i12 = 0;
        for (Object obj : flexLines) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                C10076o.m14396z();
                throw null;
            }
            C6755c c6755c = (C6755c) obj;
            if (z12 && i12 == iM14389s) {
                View childAt2 = fullWidthAlphaGradientFlexboxLayout.getChildAt(i11);
                fullWidthAlphaGradientFlexboxLayout.removeViewAt(i11);
                fullWidthAlphaGradientFlexboxLayout.addView(childAt2);
                z13 = z14;
            } else {
                AbstractC22705w9 abstractC22705w9 = (AbstractC22705w9) C8878g.m11715d(this.f47109n, R.layout.lyrics_pronunciation_mixed_rtl_ltr, fullWidthAlphaGradientFlexboxLayout, z14, C8878g.f31039b);
                abstractC22705w9.mo29075o0(z10);
                abstractC22705w9.mo29076p0(z11);
                LinearLayout mixedRtlLtrPronunciation = abstractC22705w9.f75486Z;
                LinearLayout mixedRtlLtrLyrics = abstractC22705w9.f75485Y;
                z13 = z14;
                if (i10 == 6) {
                    C19981l.m26524f(mixedRtlLtrLyrics, "mixedRtlLtrLyrics");
                    ViewGroup.LayoutParams layoutParams = mixedRtlLtrLyrics.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    }
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.gravity = z10 ? 3 : 5;
                    mixedRtlLtrLyrics.setLayoutParams(layoutParams2);
                    C19981l.m26524f(mixedRtlLtrPronunciation, "mixedRtlLtrPronunciation");
                    ViewGroup.LayoutParams layoutParams3 = mixedRtlLtrPronunciation.getLayoutParams();
                    if (layoutParams3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    }
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                    layoutParams4.gravity = z10 ? 3 : 5;
                    mixedRtlLtrPronunciation.setLayoutParams(layoutParams4);
                } else {
                    C19981l.m26524f(mixedRtlLtrLyrics, "mixedRtlLtrLyrics");
                    ViewGroup.LayoutParams layoutParams5 = mixedRtlLtrLyrics.getLayoutParams();
                    if (layoutParams5 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    }
                    LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
                    layoutParams6.gravity = z10 ? 5 : 3;
                    mixedRtlLtrLyrics.setLayoutParams(layoutParams6);
                    C19981l.m26524f(mixedRtlLtrPronunciation, "mixedRtlLtrPronunciation");
                    ViewGroup.LayoutParams layoutParams7 = mixedRtlLtrPronunciation.getLayoutParams();
                    if (layoutParams7 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    }
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
                    layoutParams8.gravity = z10 ? 5 : 3;
                    mixedRtlLtrPronunciation.setLayoutParams(layoutParams8);
                }
                ArrayList arrayList = new ArrayList();
                int i14 = c6755c.f22924h;
                for (int i15 = i11; i15 < i14; i15++) {
                    View childAt3 = fullWidthAlphaGradientFlexboxLayout.getChildAt(i15);
                    C19981l.m26524f(childAt3, "getChildAt(...)");
                    arrayList.add(childAt3);
                }
                fullWidthAlphaGradientFlexboxLayout.removeViews(0, c6755c.f22924h);
                for (Object obj2 : arrayList) {
                    C19981l.m26524f(obj2, "next(...)");
                    View view = (View) obj2;
                    ViewDataBinding viewDataBindingM11676o = ViewDataBinding.m11676o(view);
                    AbstractC22739y9 abstractC22739y9 = viewDataBindingM11676o instanceof AbstractC22739y9 ? (AbstractC22739y9) viewDataBindingM11676o : null;
                    if (abstractC22739y9 != null) {
                        LinearLayout lyricsPronunciationVerticalContainer = abstractC22739y9.f75653X;
                        C19981l.m26524f(lyricsPronunciationVerticalContainer, "lyricsPronunciationVerticalContainer");
                        View view2 = (View) C1471t.m2513E(new C24864H(lyricsPronunciationVerticalContainer));
                        if (lyricsPronunciationVerticalContainer.getChildCount() > 0 ? z13 : false) {
                            int i16 = 0 + 1;
                            childAt = lyricsPronunciationVerticalContainer.getChildAt(0);
                            if (childAt == null) {
                                throw new IndexOutOfBoundsException();
                            }
                            while (true) {
                                if (!(i16 < lyricsPronunciationVerticalContainer.getChildCount() ? z13 : false)) {
                                    break;
                                }
                                int i17 = i16 + 1;
                                childAt = lyricsPronunciationVerticalContainer.getChildAt(i16);
                                if (childAt == null) {
                                    throw new IndexOutOfBoundsException();
                                }
                                i16 = i17;
                            }
                        } else {
                            childAt = null;
                        }
                        lyricsPronunciationVerticalContainer.removeAllViews();
                        if (view2 != null) {
                            mixedRtlLtrLyrics.addView(view2);
                        }
                        if (childAt != null && childAt != view2) {
                            mixedRtlLtrPronunciation.addView(childAt);
                        }
                    } else {
                        mixedRtlLtrLyrics.addView(view);
                        Unit unit = Unit.f64582a;
                    }
                }
            }
            i12 = i13;
            z14 = z13;
            i11 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x011c  */
    /* JADX INFO: renamed from: u0 */
    public final void m17194u0(a aVar, int i10) {
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout;
        boolean z10;
        String lowerCase;
        int i11;
        aVar.f47135N = null;
        ArrayMap<Integer, PlayerLyricsViewModel.C13896e>[] arrayMapArr = {aVar.f47128G, aVar.f47129H};
        boolean z11 = false;
        int i12 = 0;
        while (i12 < 2) {
            ArrayMap<Integer, PlayerLyricsViewModel.C13896e> arrayMap = arrayMapArr[i12];
            if (arrayMap != null && !arrayMap.isEmpty()) {
                boolean z12 = arrayMap == aVar.f47129H ? true : z11;
                ViewDataBinding viewDataBinding = aVar.f48236u;
                if (z12) {
                    C19981l.m26523e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
                    fullWidthAlphaGradientFlexboxLayout = ((AbstractC22569o9) viewDataBinding).f74836X;
                } else {
                    C19981l.m26523e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
                    fullWidthAlphaGradientFlexboxLayout = ((AbstractC22569o9) viewDataBinding).f74837Y;
                }
                C19981l.m26522d(fullWidthAlphaGradientFlexboxLayout);
                int[] iArr = !z12 ? this.f47086P : this.f47095Y;
                String str = !z12 ? aVar.f48237v : aVar.f47136z;
                boolean zM19366a = C15506L0.m19366a(str);
                if (z12) {
                    this.f47119x.remove(i10);
                } else {
                    this.f47118w.remove(i10);
                }
                for (PlayerLyricsViewModel.C13896e c13896e : arrayMap.values()) {
                    c13896e.f48417q = true;
                    C1201b<Animator> c1201b = c13896e.f48416p;
                    if (!c1201b.isEmpty() && (i11 = c1201b.f3596c - 1) >= 0) {
                        while (true) {
                            int i13 = i11 - 1;
                            c1201b.m2089d(i11).end();
                            if (i13 < 0) {
                                break;
                            } else {
                                i11 = i13;
                            }
                        }
                    }
                    c13896e.f48417q = z11;
                    Animator animator = c13896e.f48415o;
                    if (animator != null) {
                        animator.cancel();
                    }
                    for (ViewDataBinding viewDataBinding2 : m17155i0(c13896e, z12)) {
                        if (viewDataBinding2 instanceof AbstractC21981G9) {
                            CustomTextView customTextView = ((AbstractC21981G9) viewDataBinding2).f71722X;
                            customTextView.setTranslationX(0.0f);
                            customTextView.setTranslationY(0.0f);
                        } else {
                            C19981l.m26523e(viewDataBinding2, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                            CustomTextView customTextView2 = ((AbstractC21947E9) viewDataBinding2).f71577X;
                            customTextView2.setTranslationX(0.0f);
                            customTextView2.setTranslationY(0.0f);
                        }
                        z11 = false;
                    }
                }
                C13873o c13873o = new C13873o(iArr, 0);
                c13873o.invoke(fullWidthAlphaGradientFlexboxLayout.m16136x(FullWidthAlphaGradientFlexboxLayout.EnumC12078b.TOP), Boolean.valueOf(zM19366a));
                String str2 = !z12 ? aVar.f48239x : aVar.f47122A;
                if (this.f48233e && str2 != null && !C1708A.m2860Q(str2)) {
                    if (str != null) {
                        lowerCase = str.toLowerCase(Locale.ROOT);
                        C19981l.m26524f(lowerCase, "toLowerCase(...)");
                    } else {
                        lowerCase = null;
                    }
                    String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                    C19981l.m26524f(lowerCase2, "toLowerCase(...)");
                    z10 = C19981l.m26521c(lowerCase, lowerCase2) ? false : true;
                }
                boolean zM19366a2 = C15506L0.m19366a(str2);
                if (z10) {
                    c13873o.invoke(fullWidthAlphaGradientFlexboxLayout.m16136x(FullWidthAlphaGradientFlexboxLayout.EnumC12078b.BOTTOM), Boolean.valueOf(zM19366a2));
                }
            }
            i12++;
            z11 = false;
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final ArrayList m17195v0(String str, boolean z10, ViewGroup viewGroup, int i10, InterfaceC21233l interfaceC21233l, InterfaceC21237p interfaceC21237p) {
        LayoutInflater layoutInflater;
        boolean z11;
        boolean z12 = true;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        int i11 = 0;
        boolean z13 = false;
        while (true) {
            layoutInflater = this.f47109n;
            if (i11 >= length) {
                break;
            }
            char cCharAt = str.charAt(i11);
            if (C1710a.m2903q(cCharAt) || !Character.isLetterOrDigit(cCharAt)) {
                z11 = z12;
                sb2.append(cCharAt);
            } else if (z13) {
                ViewDataBinding viewDataBindingM11715d = C8878g.m11715d(layoutInflater, i10, viewGroup, z12, C8878g.f31039b);
                viewDataBindingM11715d.m11694n();
                if (z10) {
                    ((CustomTextView) interfaceC21233l.invoke(viewDataBindingM11715d)).setSmoothScalingPaintFlags(z12);
                }
                z11 = z12;
                ((CustomTextView) interfaceC21233l.invoke(viewDataBindingM11715d)).setTextFuture(C23636b.m29979a(sb2.toString(), C0226f.m469a((TextView) interfaceC21233l.invoke(viewDataBindingM11715d))));
                arrayList.add(viewDataBindingM11715d);
                String string = sb2.toString();
                C19981l.m26524f(string, "toString(...)");
                interfaceC21237p.invoke(viewDataBindingM11715d, string);
                sb2.setLength(0);
                sb2.append(cCharAt);
            } else {
                z11 = z12;
                sb2.append(cCharAt);
                Unit unit = Unit.f64582a;
                z13 = z11;
            }
            i11++;
            z12 = z11;
            length = length;
        }
        boolean z14 = z12;
        if (sb2.length() > 0) {
            ViewDataBinding viewDataBindingM11715d2 = C8878g.m11715d(layoutInflater, i10, viewGroup, z14, C8878g.f31039b);
            viewDataBindingM11715d2.m11694n();
            if (z10) {
                ((CustomTextView) interfaceC21233l.invoke(viewDataBindingM11715d2)).setSmoothScalingPaintFlags(z14);
            }
            ((CustomTextView) interfaceC21233l.invoke(viewDataBindingM11715d2)).setTextFuture(C23636b.m29979a(sb2.toString(), C0226f.m469a((TextView) interfaceC21233l.invoke(viewDataBindingM11715d2))));
            arrayList.add(viewDataBindingM11715d2);
            String string2 = sb2.toString();
            C19981l.m26524f(string2, "toString(...)");
            interfaceC21237p.invoke(viewDataBindingM11715d2, string2);
        }
        return arrayList;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: w */
    public final void mo17196w() {
        AnimatorSet animatorSet = this.f47082L;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f47082L = null;
        this.f47083M = null;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: x */
    public final TreeSet mo17197x() {
        return new TreeSet((SortedSet) this.f47113r);
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: y */
    public final C15353j mo17198y() {
        C15353j c15353j = this.f47111p;
        C19981l.m26522d(c15353j);
        return c15353j;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: z */
    public final SongInfo.SongInfoPtr mo17199z() {
        return this.f47110o;
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.A$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public boolean f47140a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3926b f47141b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ PlayerLyricsViewModel.C13896e f47142c;

        public d(C3926b c3926b, PlayerLyricsViewModel.C13896e c13896e) {
            this.f47141b = c3926b;
            this.f47142c = c13896e;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animation) {
            C19981l.m26525g(animation, "animation");
            this.f47140a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            C19981l.m26525g(animation, "animation");
            if (this.f47140a) {
                return;
            }
            PlayerLyricsViewModel.C13896e c13896e = this.f47142c;
            a aVar = new a(c13896e, c13896e);
            C3926b c3926b = this.f47141b;
            c3926b.addListener(aVar);
            c3926b.start();
        }

        /* JADX INFO: renamed from: com.apple.android.music.player.A$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements Animator.AnimatorListener {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ PlayerLyricsViewModel.C13896e f47143a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ PlayerLyricsViewModel.C13896e f47144b;

            public a(PlayerLyricsViewModel.C13896e c13896e, PlayerLyricsViewModel.C13896e c13896e2) {
                this.f47143a = c13896e;
                this.f47144b = c13896e2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator anim) {
                PlayerLyricsViewModel.C13896e c13896e = this.f47143a;
                C19981l.m26525g(anim, "anim");
                c13896e.f48416p.remove(anim);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator anim) {
                PlayerLyricsViewModel.C13896e c13896e = this.f47144b;
                C19981l.m26525g(anim, "anim");
                c13896e.f48416p.add(anim);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }
        }
    }
}
