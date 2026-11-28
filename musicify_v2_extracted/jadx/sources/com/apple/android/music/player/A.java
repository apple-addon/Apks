package com.apple.android.music.player;

import Ba.C0959b;
import C3.C0993k;
import F.C1094b;
import Gj.C1149a;
import H.C1151a;
import K.C1525b0;
import Sb.C2263p5;
import X.C2675b;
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
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.ViewOnClickListenerC3323u;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.common.views.FullWidthAlphaGradientFlexboxLayout;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.player.viewmodel.ConsumableEventObserver;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.ttml.javanative.model.LyricsAgent;
import com.apple.android.music.ttml.javanative.model.LyricsAgentVector;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.LyricsWord;
import com.apple.android.music.ttml.javanative.model.LyricsWordVector;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.C4175t0;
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
import p242la.C5335f0;
import p338q8.AbstractC5808a9;
import p338q8.AbstractC5944i9;
import p338q8.AbstractC6011m9;
import p338q8.AbstractC6045o9;
import p338q8.AbstractC6146u9;
import p338q8.AbstractC6180w9;
import p338q8.AbstractC6214y9;
import p338q8.C9;
import p338q8.E9;
import p338q8.G9;
import p338q8.I9;
import p338q8.K9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A extends i1<a> {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final PathInterpolator f45806i0 = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final Set<Character.UnicodeBlock> f45807j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final Set<Character.UnicodeBlock> f45808k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final Set<Character.UnicodeBlock> f45809l0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f45810A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f45811B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final float f45812C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final float f45813D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f45814E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public int f45815F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public long f45816G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final int f45817H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final int f45818I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final float f45819J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public CharSequence f45820K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public AnimatorSet f45821L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public ValueAnimator f45822M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public ValueAnimator f45823N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final int[] f45824O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final int[] f45825P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final int[] f45826Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public final int[] f45827R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public int f45828S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f45829T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public int f45830U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f45831V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f45832W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final int[] f45833X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final int[] f45834Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final int[] f45835Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int[] f45836a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final float f45837b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f45838c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public SparseArray<PlayerLyricsViewModel.a> f45839d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f45840e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final G9 f45841f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final E9 f45842g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final AbstractC6214y9 f45843h0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.lifecycle.H<com.apple.android.music.player.viewmodel.a<PlayerLyricsViewModel.e>> f45844j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.lifecycle.C f45845k;
    public final e1 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final PlayerLyricsViewFragment.t f45846m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LayoutInflater f45847n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SongInfo.SongInfoPtr f45848o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.apple.android.music.ttml.j f45849p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final LinkedHashSet f45850q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final TreeSet<Integer> f45851r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final TreeSet<Integer> f45852s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final LinkedHashSet f45853t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Integer f45854u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f45855v;
    public final SparseArray<SortedSet<Integer>> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final SparseArray<SortedSet<Integer>> f45856x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public com.apple.android.music.player.fragment.K f45857y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ViewOnClickListenerC3323u f45858z;

    /* JADX INFO: compiled from: MusicApp */
    public final class a extends i1.b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public String f45859A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public Animator f45860B;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public Animator f45861C;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public boolean f45862D;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public boolean f45863E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public RunnableC3974x f45864F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public ArrayMap<Integer, PlayerLyricsViewModel.e> f45865G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public ArrayMap<Integer, PlayerLyricsViewModel.e> f45866H;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public ArrayMap<Integer, PlayerLyricsViewModel.e> f45867I;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public ArrayMap<Integer, PlayerLyricsViewModel.e> f45868J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public ConsumableEventObserver<PlayerLyricsViewModel.e> f45869K;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public ConsumableEventObserver<PlayerLyricsViewModel.e> f45870L;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public int f45871M;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public Integer f45872N;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public String f45873z;

        public a() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f45874a;

        static {
            int[] iArr = new int[LyricsAgent.LyricsAgentNative.b.values().length];
            try {
                iArr[LyricsAgent.LyricsAgentNative.b.Person.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LyricsAgent.LyricsAgentNative.b.Other.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f45874a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PlayerLyricsViewModel.e f45875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TimeAnimator f45876b;

        public c(PlayerLyricsViewModel.e eVar, TimeAnimator timeAnimator) {
            this.f45875a = eVar;
            this.f45876b = timeAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            this.f45875a.f47137p.remove(animation);
            TimeAnimator timeAnimator = this.f45876b;
            if (timeAnimator != null) {
                timeAnimator.cancel();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            this.f45875a.f47137p.add(animation);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PlayerLyricsViewModel.e f45882a;

        public e(PlayerLyricsViewModel.e eVar) {
            this.f45882a = eVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            this.f45882a.f47136o = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            this.f45882a.f47136o = animation;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Float f45883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f45884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ CustomTextView f45885c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C3935h f45886d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f45887e;

        public f(CustomTextView customTextView, C3935h c3935h, int i10) {
            this.f45885c = customTextView;
            this.f45886d = c3935h;
            this.f45887e = i10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            Float f10 = this.f45883a;
            CustomTextView customTextView = this.f45885c;
            if (f10 == null) {
                this.f45883a = Float.valueOf(customTextView.getScaleX());
            }
            if (this.f45884b == null) {
                this.f45884b = Integer.valueOf(Color.alpha(customTextView.getShadowColor()));
            }
            Float f11 = this.f45883a;
            kotlin.jvm.internal.l.d(f11);
            Integer num = this.f45884b;
            kotlin.jvm.internal.l.d(num);
            this.f45886d.invoke(f11, num, Float.valueOf(1 - animation.getAnimatedFraction()), Integer.valueOf(this.f45887e));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ValueAnimator f45888a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CustomTextView f45889b;

        public g(ValueAnimator valueAnimator, CustomTextView customTextView) {
            this.f45888a = valueAnimator;
            this.f45889b = customTextView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            this.f45889b.resetPivot();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            this.f45888a.cancel();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ CustomTextView f45890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ A f45891b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PlayerLyricsViewModel.e f45892c;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AnimatorListenerAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ PlayerLyricsViewModel.e f45893a;

            public a(PlayerLyricsViewModel.e eVar) {
                this.f45893a = eVar;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                kotlin.jvm.internal.l.g(animation, "animation");
                this.f45893a.f47137p.remove(animation);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                kotlin.jvm.internal.l.g(animation, "animation");
                this.f45893a.f47137p.add(animation);
            }
        }

        public h(CustomTextView customTextView, A a10, PlayerLyricsViewModel.e eVar) {
            this.f45890a = customTextView;
            this.f45891b = a10;
            this.f45892c = eVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            N7.b bVarF0;
            kotlin.jvm.internal.l.g(animation, "animation");
            CustomTextView customTextView = this.f45890a;
            float translationY = customTextView.getTranslationY();
            A a10 = this.f45891b;
            if (translationY == a10.f45819J) {
                return;
            }
            PlayerLyricsViewModel.e eVar = this.f45892c;
            if (eVar.f47138q || (bVarF0 = A.f0(customTextView.getTranslationY(), a10.f45819J, customTextView)) == null) {
                return;
            }
            bVarF0.addListener(new a(eVar));
            bVarF0.start();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f45894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f45895b;

        public i(boolean z10, boolean z11) {
            this.f45894a = z10;
            this.f45895b = z11;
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
            boolean z10 = this.f45894a;
            boolean z11 = this.f45895b;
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class j implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArgbEvaluator f45896a = new ArgbEvaluator();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f45897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f45898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ImageView f45899d;

        public j(int i10, int i11, ImageView imageView) {
            this.f45897b = i10;
            this.f45898c = i11;
            this.f45899d = imageView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            Object animatedValue = animation.getAnimatedValue();
            kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            Object objEvaluate = this.f45896a.evaluate(((Float) animatedValue).floatValue(), Integer.valueOf(this.f45897b), Integer.valueOf(this.f45898c));
            kotlin.jvm.internal.l.e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
            this.f45899d.setImageTintList(ColorStateList.valueOf(((Integer) objEvaluate).intValue()));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends AnimatorListenerAdapter {
        public k() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            A.this.f45822M = null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends AnimatorListenerAdapter {
        public l() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            com.apple.android.music.player.fragment.K k10 = A.this.f45857y;
            if (k10 != null) {
                PlayerLyricsViewFragment playerLyricsViewFragment = k10.f46462a;
                if (playerLyricsViewFragment.f46570n0.B()) {
                    return;
                }
                PlayerLyricsViewFragment.d2(playerLyricsViewFragment, -500);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            com.apple.android.music.player.fragment.K k10 = A.this.f45857y;
            if (k10 != null) {
                PlayerLyricsViewFragment.d2(k10.f46462a, -1300);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends AnimatorListenerAdapter {
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            ((ObjectAnimator) animation).setValues(PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 1.2f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 1.2f, 1.0f));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArgbEvaluator f45902a = new ArgbEvaluator();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f45903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f45904c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ImageView f45905d;

        public n(int i10, int i11, ImageView imageView) {
            this.f45903b = i10;
            this.f45904c = i11;
            this.f45905d = imageView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            Object animatedValue = animation.getAnimatedValue();
            kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            Object objEvaluate = this.f45902a.evaluate(((Float) animatedValue).floatValue(), Integer.valueOf(this.f45903b), Integer.valueOf(this.f45904c));
            kotlin.jvm.internal.l.e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
            this.f45905d.setImageTintList(ColorStateList.valueOf(((Integer) objEvaluate).intValue()));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class o implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArgbEvaluator f45906a = new ArgbEvaluator();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int[] f45907b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ ArrayList f45908c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ A f45909d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int[] f45910e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ FullWidthAlphaGradientFlexboxLayout.a f45911f;

        public o(int[] iArr, ArrayList arrayList, A a10, int[] iArr2, FullWidthAlphaGradientFlexboxLayout.a aVar) {
            this.f45907b = iArr;
            this.f45908c = arrayList;
            this.f45909d = a10;
            this.f45910e = iArr2;
            this.f45911f = aVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            Object animatedValue = animation.getAnimatedValue();
            kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            ArgbEvaluator argbEvaluator = this.f45906a;
            ArrayList arrayList = this.f45908c;
            int i10 = 0;
            Object objEvaluate = argbEvaluator.evaluate(fFloatValue, Integer.valueOf(this.f45907b[((Number) arrayList.get(0)).intValue()]), Integer.valueOf(this.f45909d.f45825P[0]));
            kotlin.jvm.internal.l.e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objEvaluate).intValue();
            int size = arrayList.size();
            while (true) {
                int[] iArr = this.f45910e;
                if (i10 >= size) {
                    FullWidthAlphaGradientFlexboxLayout.a aVar = this.f45911f;
                    aVar.b(iArr, aVar.f42336h, null);
                    return;
                } else {
                    iArr[((Number) arrayList.get(i10)).intValue()] = iIntValue;
                    i10++;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class p extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f45912a;

        public p(a aVar) {
            this.f45912a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            a aVar = this.f45912a;
            aVar.f45860B = null;
            RunnableC3974x runnableC3974x = aVar.f45864F;
            if (runnableC3974x != null) {
                runnableC3974x.run();
            }
            aVar.f45864F = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            this.f45912a.f45860B = animation;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class q implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArgbEvaluator f45913a = new ArgbEvaluator();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int[] f45915c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ List<Integer> f45916d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ PlayerLyricsViewModel.e f45917e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ List<ViewDataBinding> f45918f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ AbstractC6045o9 f45919g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f45920h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ int[] f45921j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ List<Integer> f45922k;
        public final /* synthetic */ a l;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final /* synthetic */ boolean f45923x;

        /* JADX WARN: Multi-variable type inference failed */
        public q(int[] iArr, List<Integer> list, PlayerLyricsViewModel.e eVar, List<? extends ViewDataBinding> list2, AbstractC6045o9 abstractC6045o9, boolean z10, int[] iArr2, List<Integer> list3, a aVar, boolean z11) {
            this.f45915c = iArr;
            this.f45916d = list;
            this.f45917e = eVar;
            this.f45918f = list2;
            this.f45919g = abstractC6045o9;
            this.f45920h = z10;
            this.f45921j = iArr2;
            this.f45922k = list3;
            this.l = aVar;
            this.f45923x = z11;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator animation) {
            List<Integer> list;
            kotlin.jvm.internal.l.g(animation, "animation");
            Object animatedValue = animation.getAnimatedValue();
            kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            ArgbEvaluator argbEvaluator = this.f45913a;
            A a10 = A.this;
            Object objEvaluate = argbEvaluator.evaluate(fFloatValue, Integer.valueOf(a10.f45825P[0]), Integer.valueOf(a10.f45824O[0]));
            kotlin.jvm.internal.l.e(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objEvaluate).intValue();
            H h3 = new H(iIntValue, 0);
            int[] iArr = this.f45915c;
            h3.invoke(iArr, this.f45916d);
            AbstractC6045o9 abstractC6045o9 = this.f45919g;
            FullWidthAlphaGradientFlexboxLayout karaokeLineFlexbox = abstractC6045o9.f73129Y;
            kotlin.jvm.internal.l.f(karaokeLineFlexbox, "karaokeLineFlexbox");
            int[] iArr2 = new int[4];
            for (int i10 = 0; i10 < 4; i10++) {
                iArr2[i10] = iIntValue;
            }
            FullWidthAlphaGradientFlexboxLayout.b bVar = FullWidthAlphaGradientFlexboxLayout.b.TOP;
            PlayerLyricsViewModel.e eVar = this.f45917e;
            A.this.X(eVar, this.f45918f, karaokeLineFlexbox, iArr2, iArr, this.f45920h, bVar);
            int[] iArr3 = this.f45921j;
            if (iArr3 == null || (list = this.f45922k) == null) {
                return;
            }
            h3.invoke(iArr3, list);
            ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap = this.l.f45867I;
            PlayerLyricsViewModel.e eVar2 = arrayMap != null ? arrayMap.get(Integer.valueOf(eVar.f47126d)) : null;
            List<? extends ViewDataBinding> listI0 = A.i0(eVar2, false);
            FullWidthAlphaGradientFlexboxLayout karaokeLineFlexbox2 = abstractC6045o9.f73129Y;
            kotlin.jvm.internal.l.f(karaokeLineFlexbox2, "karaokeLineFlexbox");
            int[] iArr4 = new int[4];
            for (int i11 = 0; i11 < 4; i11++) {
                iArr4[i11] = iIntValue;
            }
            A.this.X(eVar2, listI0, karaokeLineFlexbox2, iArr4, this.f45921j, this.f45923x, FullWidthAlphaGradientFlexboxLayout.b.BOTTOM);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class r extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f45924a;

        public r(a aVar) {
            this.f45924a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            a aVar = this.f45924a;
            aVar.f45860B = null;
            aVar.f45862D = false;
            RunnableC3974x runnableC3974x = aVar.f45864F;
            if (runnableC3974x != null) {
                runnableC3974x.run();
            }
            aVar.f45864F = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            a aVar = this.f45924a;
            aVar.f45860B = animation;
            aVar.f45862D = true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class s extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ConstraintLayout f45925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ViewDataBinding f45926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ A f45927c;

        public s(ConstraintLayout constraintLayout, ViewDataBinding viewDataBinding, A a10) {
            this.f45925a = constraintLayout;
            this.f45926b = viewDataBinding;
            this.f45927c = a10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            ConstraintLayout constraintLayout = this.f45925a;
            constraintLayout.setScaleX(1.0f);
            constraintLayout.setScaleY(1.0f);
            constraintLayout.setAlpha(1.0f);
            AbstractC6011m9 abstractC6011m9 = (AbstractC6011m9) this.f45926b;
            ImageView[] imageViewArr = {abstractC6011m9.f72959X, abstractC6011m9.f72960Y, abstractC6011m9.f72961Z};
            int i10 = this.f45927c.f45818I;
            for (int i11 = 0; i11 < 3; i11++) {
                ImageView imageView = imageViewArr[i11];
                kotlin.jvm.internal.l.d(imageView);
                imageView.setAlpha(1.0f);
                imageView.setImageTintList(ColorStateList.valueOf(i10));
            }
        }
    }

    static {
        Character.UnicodeBlock unicodeBlock = Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS;
        Character.UnicodeBlock unicodeBlock2 = Character.UnicodeBlock.HIRAGANA;
        Character.UnicodeBlock unicodeBlock3 = Character.UnicodeBlock.KATAKANA;
        f45807j0 = p042bi.n.q0(new Character.UnicodeBlock[]{unicodeBlock, unicodeBlock2, unicodeBlock3});
        Character.UnicodeBlock unicodeBlock4 = Character.UnicodeBlock.THAI;
        Character.UnicodeBlock unicodeBlock5 = Character.UnicodeBlock.ARABIC;
        Character.UnicodeBlock unicodeBlock6 = Character.UnicodeBlock.ARABIC_SUPPLEMENT;
        Character.UnicodeBlock unicodeBlock7 = Character.UnicodeBlock.ARABIC_EXTENDED_A;
        Character.UnicodeBlock unicodeBlock8 = Character.UnicodeBlock.ARABIC_PRESENTATION_FORMS_A;
        Character.UnicodeBlock unicodeBlock9 = Character.UnicodeBlock.ARABIC_PRESENTATION_FORMS_B;
        Character.UnicodeBlock unicodeBlock10 = Character.UnicodeBlock.DEVANAGARI;
        f45808k0 = p042bi.n.q0(new Character.UnicodeBlock[]{unicodeBlock, unicodeBlock2, unicodeBlock3, unicodeBlock4, unicodeBlock5, unicodeBlock6, unicodeBlock7, unicodeBlock8, unicodeBlock9, unicodeBlock10, Character.UnicodeBlock.HANGUL_SYLLABLES, Character.UnicodeBlock.HANGUL_JAMO, Character.UnicodeBlock.HANGUL_COMPATIBILITY_JAMO});
        f45809l0 = p042bi.n.q0(new Character.UnicodeBlock[]{unicodeBlock5, unicodeBlock6, unicodeBlock7, unicodeBlock8, unicodeBlock9, unicodeBlock10});
    }

    public A(Context context, androidx.lifecycle.H wordHighlightNotifier, androidx.lifecycle.C viewLifecycleOwner, e1 controller, PlayerLyricsViewFragment.t tVar) {
        int i10 = 1;
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(wordHighlightNotifier, "wordHighlightNotifier");
        kotlin.jvm.internal.l.g(viewLifecycleOwner, "viewLifecycleOwner");
        kotlin.jvm.internal.l.g(controller, "controller");
        this.f45844j = wordHighlightNotifier;
        this.f45845k = viewLifecycleOwner;
        this.l = controller;
        this.f45846m = tVar;
        this.f45850q = new LinkedHashSet();
        this.f45851r = new TreeSet<>();
        this.f45852s = new TreeSet<>();
        this.f45853t = new LinkedHashSet();
        this.w = new SparseArray<>();
        this.f45856x = new SparseArray<>();
        this.f45814E = -1;
        this.f45815F = -1;
        this.f45828S = -1;
        this.f45829T = -1;
        this.f45830U = -1;
        this.f45831V = -1;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f45847n = layoutInflaterFrom;
        this.f45841f0 = (G9) androidx.databinding.g.d(layoutInflaterFrom, R.layout.lyrics_word_karaoke, null, false, androidx.databinding.g.f30585b);
        this.f45842g0 = (E9) androidx.databinding.g.d(layoutInflaterFrom, R.layout.lyrics_word_karaoke_bg, null, false, androidx.databinding.g.f30585b);
        this.f45843h0 = (AbstractC6214y9) androidx.databinding.g.d(layoutInflaterFrom, R.layout.lyrics_pronunciation_vertical_group, null, false, androidx.databinding.g.f30585b);
        u(true);
        Resources resources = context.getResources();
        ThreadLocal<TypedValue> threadLocal = p253m2.g.f65057a;
        this.f45812C = resources.getFloat(R.dimen.lyrics_line_scale_highlight);
        this.f45813D = context.getResources().getFloat(R.dimen.lyrics_line_scale_normal);
        this.f45817H = context.getColor(R.color.player_vibrant_primary);
        this.f45818I = context.getColor(R.color.player_vibrant_tertiary);
        this.f45819J = context.getResources().getDimension(R.dimen.lyrics_karaoke_syllable_lift);
        int color = context.getColor(R.color.player_vibrant_primary);
        int color2 = context.getColor(R.color.player_vibrant_tertiary);
        int[] iArr = new int[4];
        for (int i11 = 0; i11 < 4; i11++) {
            iArr[i11] = color;
        }
        this.f45824O = iArr;
        int[] iArr2 = new int[4];
        for (int i12 = 0; i12 < 4; i12++) {
            iArr2[i12] = color2;
        }
        this.f45825P = iArr2;
        this.f45826Q = new int[]{color, color, color2, color2};
        this.f45827R = new int[]{color2, color2, color, color};
        int color3 = context.getColor(R.color.player_vibrant_35);
        int color4 = context.getColor(R.color.player_vibrant_tertiary);
        int[] iArr3 = new int[4];
        for (int i13 = 0; i13 < 4; i13++) {
            iArr3[i13] = color3;
        }
        this.f45833X = iArr3;
        int[] iArr4 = new int[4];
        for (int i14 = 0; i14 < 4; i14++) {
            iArr4[i14] = color4;
        }
        this.f45834Y = iArr4;
        this.f45835Z = new int[]{color3, color3, color4, color4};
        this.f45836a0 = new int[]{color4, color4, color3, color3};
        this.f45837b0 = context.getResources().getDimension(R.dimen.lyrics_karaoke_gradient_feather_width);
        this.f45858z = new ViewOnClickListenerC3323u(this, i10);
    }

    public static final void T(A a10, int i10, AbstractC6045o9 abstractC6045o9) {
        PlayerLyricsViewModel.a aVar;
        PlayerLyricsViewModel.a aVar2;
        PlayerLyricsViewModel.a aVar3;
        LyricsAgent.LyricsAgentNative.b bVar = null;
        boolean z10 = false;
        if (a10.f45829T <= 0) {
            SparseArray<PlayerLyricsViewModel.a> sparseArray = a10.f45839d0;
            boolean z11 = ((sparseArray == null || (aVar3 = sparseArray.get(i10)) == null) ? null : aVar3.f47118b) == LyricsAgent.LyricsAgentNative.b.Person;
            if (!a10.g0() || (z11 && a10.f45840e0 <= 1)) {
                a10.f45829T = abstractC6045o9.f73129Y.getWidth();
            }
        }
        if (a10.f45830U <= 0) {
            FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout = abstractC6045o9.f73129Y;
            boolean z12 = fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 0 && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 0;
            FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout2 = abstractC6045o9.f73129Y;
            boolean z13 = fullWidthAlphaGradientFlexboxLayout2.getFlexDirection() == 1 && fullWidthAlphaGradientFlexboxLayout2.getJustifyContent() == 1;
            SparseArray<PlayerLyricsViewModel.a> sparseArray2 = a10.f45839d0;
            LyricsAgent.LyricsAgentNative.b bVar2 = (sparseArray2 == null || (aVar2 = sparseArray2.get(i10)) == null) ? null : aVar2.f47118b;
            LyricsAgent.LyricsAgentNative.b bVar3 = LyricsAgent.LyricsAgentNative.b.Person;
            boolean z14 = bVar2 != bVar3;
            boolean z15 = bVar2 == bVar3 && a10.f45840e0 > 1;
            if ((z12 || z13) && a10.g0() && (z14 || z15)) {
                a10.f45830U = fullWidthAlphaGradientFlexboxLayout2.getWidth();
            }
        }
        if (a10.f45831V <= 0) {
            FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout3 = abstractC6045o9.f73129Y;
            boolean z16 = fullWidthAlphaGradientFlexboxLayout3.getFlexDirection() == 0 && fullWidthAlphaGradientFlexboxLayout3.getJustifyContent() == 1;
            FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout4 = abstractC6045o9.f73129Y;
            boolean z17 = fullWidthAlphaGradientFlexboxLayout4.getFlexDirection() == 1 && fullWidthAlphaGradientFlexboxLayout4.getJustifyContent() == 0;
            SparseArray<PlayerLyricsViewModel.a> sparseArray3 = a10.f45839d0;
            if (sparseArray3 != null && (aVar = sparseArray3.get(i10)) != null) {
                bVar = aVar.f47118b;
            }
            LyricsAgent.LyricsAgentNative.b bVar4 = LyricsAgent.LyricsAgentNative.b.Person;
            boolean z18 = bVar != bVar4;
            if (bVar == bVar4 && a10.f45840e0 > 1) {
                z10 = true;
            }
            if ((z16 || z17) && a10.g0()) {
                if (z18 || z10) {
                    a10.f45831V = fullWidthAlphaGradientFlexboxLayout4.getWidth();
                }
            }
        }
    }

    public static final void U(A a10, FlexboxLayout flexboxLayout, boolean z10) {
        a10.getClass();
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
    public static float d0(float f10, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, FullWidthAlphaGradientFlexboxLayout.a aVar, PlayerLyricsViewModel.e eVar, ViewDataBinding viewDataBinding, boolean z10) {
        boolean z11;
        float f11;
        Set<Character.UnicodeBlock> set = com.apple.android.music.utils.M0.f51153e;
        if (com.apple.android.music.utils.M0.a.a(eVar.f47125c, f45807j0) && !z10) {
            return 0.0f;
        }
        C4175t0 c4175t0 = (C4175t0) eVar.f47135n.get(viewDataBinding);
        if (c4175t0 != null) {
            int iIntValue = ((Number) c4175t0.f51435a).intValue();
            View childAt = fullWidthAlphaGradientFlexboxLayout.getChildAt(iIntValue);
            if (iIntValue != aVar.f42332d) {
                z11 = false;
            } else {
                ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                if (viewGroup == null || r0(viewGroup, w0(viewDataBinding))) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
        } else {
            z11 = false;
        }
        boolean z12 = viewDataBinding.f30564d.getParent() instanceof FlexboxLayout;
        boolean z13 = eVar.f47129g <= 2;
        boolean z14 = (eVar.l == null || eVar.f47134m) ? false : true;
        boolean z15 = eVar.f47125c.length() <= 2;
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

    public static N7.b f0(float f10, float f11, final View... viewArr) {
        if (viewArr == null || viewArr.length == 0) {
            return null;
        }
        final Q2.c cVar = new Q2.c(f10);
        Q2.e eVar = new Q2.e(f11);
        eVar.a(0.93f);
        eVar.b(25.0f);
        Q2.d dVar = new Q2.d(cVar);
        dVar.f15628a = 0.0f;
        dVar.f15643s = eVar;
        dVar.b(new Q2.b.j() { // from class: com.apple.android.music.player.q
            @Override // Q2.b.j
            public final void a(Q2.b bVar, float f12, float f13) {
                for (View view : viewArr) {
                    if (view != null) {
                        view.setTranslationY(cVar.f15642a);
                    }
                }
            }
        });
        return new N7.b(dVar, "KARAOKE_WORD_LIFT_TAG");
    }

    public static int h0(ArrayMap arrayMap, SparseArray sparseArray, int i10, boolean z10) {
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
                String str = ((PlayerLyricsViewModel.e) arrayMap.valueAt(iIndexOfKey)).f47125c;
                return iIndexOfKey;
            }
            if (z10) {
                return -1;
            }
        }
        return size;
    }

    public static List i0(PlayerLyricsViewModel.e eVar, boolean z10) {
        p042bi.x xVar = p042bi.x.f36258a;
        if (eVar != null) {
            ViewDataBinding viewDataBinding = !z10 ? eVar.f47131i : eVar.f47132j;
            if (viewDataBinding != null) {
                return Bd.c.l(viewDataBinding);
            }
            ArrayList arrayList = eVar.f47133k;
            if (arrayList != null) {
                return arrayList;
            }
        }
        return xVar;
    }

    public static float[] l0(boolean z10) {
        return !z10 ? new float[]{0.0f, 1.0f, 1.0f, 1.0f} : new float[]{0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static float[] m0(float f10, float f11, boolean z10) {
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

    public static float[] n0(boolean z10) {
        return !z10 ? new float[]{0.0f, 0.0f, 0.0f, 1.0f} : new float[]{0.0f, 1.0f, 1.0f, 1.0f};
    }

    public static boolean q0() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return Settings.Global.getFloat(AppleMusicApplication.a.a().getContentResolver(), "transition_animation_scale", 1.0f) == 0.0f && Settings.Global.getFloat(AppleMusicApplication.a.a().getContentResolver(), "window_animation_scale", 1.0f) == 0.0f;
    }

    public static boolean r0(ViewGroup viewGroup, CustomTextView customTextView) {
        boolean zR0;
        if (customTextView != null) {
            if (!(viewGroup instanceof LinearLayout)) {
                viewGroup.getClass();
            } else if (((LinearLayout) viewGroup).getOrientation() == 0) {
                View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
                if (childAt instanceof ViewGroup) {
                    return r0((ViewGroup) childAt, customTextView);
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
                    zR0 = r0((ViewGroup) childAt2, customTextView);
                } else {
                    zR0 = childAt2 == customTextView;
                }
                if (zR0) {
                    return true;
                }
                i10 = i11;
            }
        }
        return false;
    }

    public static CustomTextView w0(ViewDataBinding viewDataBinding) {
        if (viewDataBinding instanceof G9) {
            CustomTextView customTextView = ((G9) viewDataBinding).f70014X;
            kotlin.jvm.internal.l.d(customTextView);
            return customTextView;
        }
        if (viewDataBinding instanceof E9) {
            CustomTextView customTextView2 = ((E9) viewDataBinding).f69869X;
            kotlin.jvm.internal.l.d(customTextView2);
            return customTextView2;
        }
        if (viewDataBinding instanceof K9) {
            CustomTextView customTextView3 = ((K9) viewDataBinding).f70346X;
            kotlin.jvm.internal.l.d(customTextView3);
            return customTextView3;
        }
        kotlin.jvm.internal.l.e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordPronunciationBgBinding");
        CustomTextView customTextView4 = ((I9) viewDataBinding).f70160X;
        kotlin.jvm.internal.l.d(customTextView4);
        return customTextView4;
    }

    @Override // com.apple.android.music.player.i1
    public final boolean B() {
        return this.f45838c0;
    }

    @Override // com.apple.android.music.player.i1
    public final boolean D() {
        return this.f45811B;
    }

    @Override // com.apple.android.music.player.i1
    public final int F(int i10, boolean z10) {
        int i11 = this.f45815F;
        if (i11 != -1 && i10 >= i11) {
            return z10 ? i10 - 1 : i10 + 1;
        }
        return i10;
    }

    @Override // com.apple.android.music.player.i1
    public final void G(RecyclerView.D d10) {
        LyricsLine.LyricsLinePtr lyricsLinePtrA;
        if (d10 instanceof a) {
            a aVar = (a) d10;
            ViewDataBinding viewDataBinding = aVar.f46962u;
            if (!(viewDataBinding instanceof AbstractC6011m9) || this.f45849p == null) {
                if (viewDataBinding instanceof AbstractC6045o9) {
                    int iF = F(d10.d(), true);
                    if (!p0(iF)) {
                        Z(aVar, iF);
                        return;
                    } else {
                        if (aVar.f45860B != null) {
                            return;
                        }
                        ((AbstractC6045o9) viewDataBinding).p0(Boolean.FALSE);
                        u0(aVar, iF);
                        return;
                    }
                }
                return;
            }
            AbstractC6011m9 abstractC6011m9 = (AbstractC6011m9) viewDataBinding;
            ArrayList arrayListV = p042bi.o.v(abstractC6011m9.f72959X, abstractC6011m9.f72960Y, abstractC6011m9.f72961Z);
            com.apple.android.music.ttml.j jVar = this.f45849p;
            LyricsLine.LyricsLineNative lyricsLineNative = (jVar == null || (lyricsLinePtrA = jVar.a(0)) == null) ? null : lyricsLinePtrA.get();
            if (com.apple.android.music.utils.L0.a(lyricsLineNative != null ? lyricsLineNative.getHtmlLineText() : null)) {
                Collections.reverse(arrayListV);
            }
            int size = arrayListV.size();
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = arrayListV.get(i10);
                kotlin.jvm.internal.l.f(obj, "get(...)");
                ImageView imageView = (ImageView) obj;
                imageView.setImageTintList(ColorStateList.valueOf(this.f45818I));
                imageView.setAlpha(0.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f);
                objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                objectAnimatorOfFloat.setDuration(750L);
                objectAnimatorOfFloat.setStartDelay(i10 * 50);
                objectAnimatorOfFloat.start();
            }
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void H(RecyclerView.D item) {
        com.apple.android.music.ttml.j jVar;
        LyricsLine.LyricsLinePtr lyricsLinePtrA;
        kotlin.jvm.internal.l.g(item, "item");
        if (item instanceof a) {
            a aVar = (a) item;
            ViewDataBinding viewDataBinding = aVar.f46962u;
            if (viewDataBinding instanceof AbstractC6045o9) {
                Z(aVar, F(item.d(), true));
                return;
            }
            if (!(viewDataBinding instanceof AbstractC6011m9) || (jVar = this.f45849p) == null) {
                return;
            }
            LyricsLine.LyricsLineNative lyricsLineNative = (jVar == null || (lyricsLinePtrA = jVar.a(0)) == null) ? null : lyricsLinePtrA.get();
            boolean zA = com.apple.android.music.utils.L0.a(lyricsLineNative != null ? lyricsLineNative.getHtmlLineText() : null);
            boolean zN = p042bi.n.N(new Integer[]{1, 5}, Integer.valueOf(k0(aVar.c())));
            aVar.c();
            Y((AbstractC6011m9) viewDataBinding, zA, zN);
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void I(RecyclerView.D item) {
        kotlin.jvm.internal.l.g(item, "item");
        if (item instanceof a) {
            a aVar = (a) item;
            if (aVar.f46962u instanceof AbstractC6045o9) {
                Z(aVar, F(item.d(), true));
            }
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void J() {
        AnimatorSet animatorSet = this.f45821L;
        if (animatorSet != null) {
            animatorSet.pause();
        }
        ValueAnimator valueAnimator = this.f45823N;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void K() {
        AnimatorSet animatorSet = this.f45821L;
        if (animatorSet != null) {
            animatorSet.pause();
        }
        ValueAnimator valueAnimator = this.f45823N;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void L() {
        AnimatorSet animatorSet = this.f45821L;
        if (animatorSet != null) {
            animatorSet.resume();
        }
        ValueAnimator valueAnimator = this.f45823N;
        if (valueAnimator != null) {
            valueAnimator.resume();
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void M(RecyclerView.D item) {
        kotlin.jvm.internal.l.g(item, "item");
        if ((item instanceof a) && (((a) item).f46962u instanceof AbstractC6011m9)) {
            w();
            com.apple.android.music.player.fragment.K k10 = this.f45857y;
            if (k10 != null) {
                PlayerLyricsViewFragment playerLyricsViewFragment = k10.f46462a;
                playerLyricsViewFragment.f46574q0.f46625h0 = true;
                if (playerLyricsViewFragment.f46570n0.B()) {
                    return;
                }
                PlayerLyricsViewFragment.d2(playerLyricsViewFragment, -500);
            }
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void N(RecyclerView.D d10) {
        int i10;
        int paddingLeft;
        int i11;
        int paddingRight;
        int i12;
        LyricsLine.LyricsLinePtr lyricsLinePtrA;
        if (d10 instanceof a) {
            a aVar = (a) d10;
            ViewDataBinding viewDataBinding = aVar.f46962u;
            if (!(viewDataBinding instanceof AbstractC6011m9) || this.f45849p == null) {
                return;
            }
            com.apple.android.music.player.fragment.K k10 = this.f45857y;
            if (k10 != null) {
                PlayerLyricsViewFragment playerLyricsViewFragment = k10.f46462a;
                playerLyricsViewFragment.f46566l0.f71504d0.y0();
                playerLyricsViewFragment.f46574q0.f46625h0 = false;
            }
            com.apple.android.music.ttml.j jVar = this.f45849p;
            LyricsLine.LyricsLineNative lyricsLineNative = (jVar == null || (lyricsLinePtrA = jVar.a(0)) == null) ? null : lyricsLinePtrA.get();
            boolean zA = com.apple.android.music.utils.L0.a(lyricsLineNative != null ? lyricsLineNative.getHtmlLineText() : null);
            ConstraintLayout lyricsInstrumentalRoot = ((AbstractC6011m9) viewDataBinding).f72962a0;
            kotlin.jvm.internal.l.f(lyricsInstrumentalRoot, "lyricsInstrumentalRoot");
            int height = lyricsInstrumentalRoot.getHeight();
            ViewGroup.LayoutParams layoutParams = lyricsInstrumentalRoot.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            int i13 = height - (marginLayoutParams != null ? marginLayoutParams.topMargin : 0);
            ViewGroup.LayoutParams layoutParams2 = lyricsInstrumentalRoot.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            int paddingTop = ((i13 - (marginLayoutParams2 != null ? marginLayoutParams2.bottomMargin : 0)) - lyricsInstrumentalRoot.getPaddingTop()) - lyricsInstrumentalRoot.getPaddingBottom();
            boolean zN = p042bi.n.N(new Integer[]{1, 5}, Integer.valueOf(k0(aVar.d() + 1)));
            if (zA) {
                if (zN) {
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
            } else if (zN) {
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
            ValueAnimator valueAnimator = this.f45822M;
            if (valueAnimator != null) {
                builderAfter.after(valueAnimator);
            }
            animatorSet.addListener(new s(lyricsInstrumentalRoot, viewDataBinding, this));
            animatorSet.start();
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void O() {
        this.f45855v = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.player.i1
    public final void P(List inLineIds, int i10, Pair... pairArr) {
        LinkedHashMap linkedHashMap;
        SparseArray sparseArray;
        com.apple.android.music.ttml.j jVar;
        Object next;
        kotlin.jvm.internal.l.g(inLineIds, "inLineIds");
        TreeSet treeSet = inLineIds instanceof TreeSet ? (TreeSet) inLineIds : new TreeSet(inLineIds);
        TreeSet<Integer> treeSet2 = this.f45851r;
        int i11 = 0;
        if (treeSet.size() >= 1 && !treeSet2.isEmpty()) {
            Iterator it = treeSet.iterator();
            kotlin.jvm.internal.l.f(it, "iterator(...)");
            while (true) {
                if (it.hasNext()) {
                    Object next2 = it.next();
                    kotlin.jvm.internal.l.f(next2, "next(...)");
                    int iIntValue = ((Number) next2).intValue();
                    Integer num = this.f45854u;
                    if ((num == null || iIntValue != num.intValue()) && iIntValue > 0 && !this.f45855v && iIntValue < treeSet2.first().intValue()) {
                        it.remove();
                    } else if (this.f45855v) {
                        this.f45855v = false;
                    }
                }
                if (treeSet.isEmpty()) {
                    return;
                }
            }
        }
        LinkedHashSet linkedHashSet = this.f45850q;
        boolean zIsEmpty = linkedHashSet.isEmpty();
        SparseArray<SortedSet<Integer>> sparseArray2 = this.w;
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
                kotlin.jvm.internal.l.d(num3);
                boolean z10 = iIntValue2 - num3.intValue() == 1;
                if (g0()) {
                    int i12 = this.f45840e0;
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
        if (treeSet.isEmpty() || !i1.E(treeSet2, treeSet)) {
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
                this.f45814E = i10 - 800;
                int i13 = this.f45815F;
                this.f45815F = -1;
                if (linkedHashMap != null) {
                    i1.a aVar = i1.a.PLAYBACK_POSITION;
                    if (linkedHashMap.containsKey(aVar) && (linkedHashMap.get(aVar) instanceof Long) && (jVar = this.f45849p) != null) {
                        Object obj = linkedHashMap.get(aVar);
                        kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Long");
                        long jLongValue = ((Long) obj).longValue();
                        int iB = jVar.b();
                        while (i11 < iB) {
                            LyricsLine.LyricsLineNative lyricsLineNative = jVar.a(i11).get();
                            com.apple.android.music.ttml.j jVar2 = jVar;
                            if (jLongValue < lyricsLineNative.getBegin()) {
                                this.f45815F = i11;
                                lyricsLineNative.getBegin();
                                break;
                            } else {
                                i11++;
                                jVar = jVar2;
                            }
                        }
                    }
                }
                int i14 = this.f45815F;
                if (i14 != -1) {
                    if (i14 == i13) {
                        if (System.currentTimeMillis() - this.f45816G >= 4000) {
                            this.f45823N = null;
                            this.f45816G = System.currentTimeMillis();
                            h(this.f45815F);
                            return;
                        }
                        return;
                    }
                    if (i13 != -1) {
                        j(i13);
                    }
                    this.f45823N = null;
                    this.f45816G = System.currentTimeMillis();
                    this.f33237a.e(this.f45815F, 1);
                    com.apple.android.music.player.fragment.K k10 = this.f45857y;
                    if (k10 != null) {
                        int i15 = this.f45815F;
                        k10.b(i15, i15);
                    }
                } else if (i13 != -1) {
                    this.f45823N = null;
                    h(i13);
                    j(i13);
                }
            } else if (this.f45815F != -1 && (linkedHashMap == null || !linkedHashMap.containsKey(i1.a.PAUSE_REQUESTED))) {
                this.f45823N = null;
                int i16 = this.f45815F;
                this.f45815F = -1;
                h(i16);
                j(i16);
            }
            if (linkedHashMap == null || !linkedHashMap.containsKey(i1.a.PAUSE_REQUESTED)) {
                TreeSet<Integer> treeSet3 = this.f45852s;
                treeSet3.clear();
                treeSet3.addAll(treeSet2);
                treeSet2.clear();
                treeSet2.addAll(treeSet);
                Integer num4 = this.f45854u;
                if (num4 == null || p042bi.v.T(treeSet, num4)) {
                    sparseArray = null;
                } else {
                    sparseArray = null;
                    this.f45854u = null;
                    this.f45853t.clear();
                }
                SparseArray<SortedSet<Integer>> sparseArray3 = this.f45856x;
                if (linkedHashMap == null || !linkedHashMap.containsKey(i1.a.PAUSE_REQUESTED)) {
                    sparseArray2.clear();
                    sparseArray3.clear();
                }
                if (linkedHashMap != null) {
                    Object obj2 = linkedHashMap.get(i1.a.WORD_HIGHLIGHT_IDS);
                    SparseArray sparseArray4 = obj2 instanceof SparseArray ? (SparseArray) obj2 : sparseArray;
                    if (sparseArray4 != null) {
                        E1.M.r(sparseArray2, sparseArray4);
                    }
                    Object obj3 = linkedHashMap.get(i1.a.BG_WORD_HIGHLIGHT_IDS);
                    SparseArray sparseArray5 = obj3 instanceof SparseArray ? (SparseArray) obj3 : sparseArray;
                    if (sparseArray5 != null) {
                        E1.M.r(sparseArray3, sparseArray5);
                    }
                }
                if (this.f45857y != null) {
                    if (treeSet2.isEmpty()) {
                        if (!treeSet3.isEmpty()) {
                            Iterator<Integer> it3 = treeSet3.iterator();
                            kotlin.jvm.internal.l.f(it3, "iterator(...)");
                            while (it3.hasNext()) {
                                Integer next3 = it3.next();
                                kotlin.jvm.internal.l.f(next3, "next(...)");
                                h(F(next3.intValue(), false));
                            }
                        }
                        com.apple.android.music.player.fragment.K k11 = this.f45857y;
                        if (k11 != null) {
                            k11.b(-1, -1);
                            return;
                        }
                        return;
                    }
                    TreeSet treeSet4 = new TreeSet((SortedSet) treeSet3);
                    treeSet4.addAll(treeSet2);
                    Set setF0 = p042bi.v.f0(treeSet3, treeSet2);
                    if (!setF0.isEmpty() && treeSet2.last().intValue() > treeSet3.last().intValue() && !i1.A(treeSet2)) {
                        com.apple.android.music.player.fragment.K k12 = this.f45857y;
                        if (k12 != null) {
                            Integer numLast = treeSet2.last();
                            kotlin.jvm.internal.l.f(numLast, "last(...)");
                            int iIntValue3 = numLast.intValue();
                            Integer numLast2 = treeSet2.last();
                            kotlin.jvm.internal.l.f(numLast2, "last(...)");
                            k12.b(iIntValue3, numLast2.intValue());
                        }
                        treeSet4.removeAll(setF0);
                    } else if (i1.E(treeSet3, treeSet2)) {
                        treeSet4.removeAll(treeSet2);
                    } else {
                        com.apple.android.music.player.fragment.K k13 = this.f45857y;
                        if (k13 != null) {
                            Integer numFirst = treeSet2.first();
                            kotlin.jvm.internal.l.f(numFirst, "first(...)");
                            int iIntValue4 = numFirst.intValue();
                            Integer numLast3 = treeSet2.last();
                            kotlin.jvm.internal.l.f(numLast3, "last(...)");
                            k13.b(iIntValue4, numLast3.intValue());
                        }
                        treeSet4.removeAll(setF0);
                    }
                    Iterator it4 = treeSet4.iterator();
                    kotlin.jvm.internal.l.f(it4, "iterator(...)");
                    while (it4.hasNext()) {
                        Integer num5 = (Integer) it4.next();
                        kotlin.jvm.internal.l.d(num5);
                        h(num5.intValue());
                    }
                }
            }
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void Q(boolean z10) {
        this.f45810A = z10;
    }

    @Override // com.apple.android.music.player.i1
    public final void R(boolean z10) {
        boolean z11 = this.f45811B;
        this.f45811B = z10;
        if (z11 == z10 || this.f45838c0) {
            return;
        }
        g();
    }

    @Override // com.apple.android.music.player.i1
    public final void S(SongInfo.SongInfoPtr songInfoPtr) {
        com.apple.android.music.ttml.j jVar;
        kotlin.Pair<Integer, LyricsAgent.LyricsAgentNative.b> pairS0;
        this.f45815F = -1;
        this.f45823N = null;
        w();
        SparseArray<SortedSet<Integer>> sparseArray = this.f45856x;
        SparseArray<SortedSet<Integer>> sparseArray2 = this.w;
        TreeSet<Integer> treeSet = this.f45852s;
        TreeSet<Integer> treeSet2 = this.f45851r;
        LinkedHashSet linkedHashSet = this.f45850q;
        if (songInfoPtr == null) {
            this.f45823N = null;
            w();
            this.f45848o = null;
            this.f45849p = null;
            linkedHashSet.clear();
            treeSet2.clear();
            treeSet.clear();
            sparseArray2.clear();
            sparseArray.clear();
            this.f45815F = -1;
            this.f45838c0 = false;
            g();
            return;
        }
        this.f45848o = songInfoPtr;
        boolean z10 = true;
        this.f45838c0 = songInfoPtr.get().getAvailableTiming() == Dk.a.Word;
        this.f45832W = 0;
        this.f45849p = new com.apple.android.music.ttml.j(songInfoPtr.get().getSections());
        this.f45820K = L0.k(songInfoPtr);
        this.f45839d0 = null;
        if (this.f45838c0) {
            LyricsAgentVector agents = songInfoPtr.get().getAgents();
            this.f45840e0 = 0;
            long size = agents.size();
            int i10 = 0;
            for (long j10 = 0; j10 < size; j10++) {
                LyricsAgent.LyricsAgentPtr lyricsAgentPtr = agents.get(j10);
                if (lyricsAgentPtr.get().getType() == LyricsAgent.LyricsAgentNative.b.Person) {
                    this.f45840e0++;
                } else if (lyricsAgentPtr.get().getType() == LyricsAgent.LyricsAgentNative.b.Other) {
                    i10++;
                }
            }
            if (this.f45840e0 + i10 > 1 && (jVar = this.f45849p) != null) {
                SparseArray<PlayerLyricsViewModel.a> sparseArray3 = new SparseArray<>(jVar.b());
                int iB = jVar.b();
                int i11 = 0;
                boolean z11 = false;
                while (i11 < iB) {
                    LyricsLine.LyricsLineNative lyricsLineNative = jVar.a(i11).get();
                    if (sparseArray3.indexOfKey(lyricsLineNative.getLineId()) >= 0) {
                        PlayerLyricsViewModel.a aVar = sparseArray3.get(lyricsLineNative.getLineId());
                        pairS0 = new kotlin.Pair<>(Integer.valueOf(aVar.f47119c), aVar.f47118b);
                    } else {
                        String agent = lyricsLineNative.getAgent();
                        kotlin.jvm.internal.l.f(agent, "getAgent(...)");
                        pairS0 = s0(sparseArray3, agent, lyricsLineNative.getLineId());
                    }
                    int iIntValue = pairS0.component1().intValue();
                    LyricsAgent.LyricsAgentNative.b bVarComponent2 = pairS0.component2();
                    if (iIntValue == 6) {
                        z11 = z10;
                    }
                    int lineId = lyricsLineNative.getLineId();
                    String agent2 = lyricsLineNative.getAgent();
                    kotlin.jvm.internal.l.f(agent2, "getAgent(...)");
                    sparseArray3.put(lineId, new PlayerLyricsViewModel.a(agent2, bVarComponent2, iIntValue));
                    i11++;
                    z10 = true;
                }
                if (z11) {
                    this.f45839d0 = sparseArray3;
                }
            }
        }
        linkedHashSet.clear();
        treeSet2.clear();
        treeSet.clear();
        sparseArray2.clear();
        sparseArray.clear();
        g();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002b  */
    public final void V(String str, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, int i10, boolean z10, int i11) {
        CustomTextView customTextView;
        int i12 = 1;
        ViewDataBinding viewDataBindingD = androidx.databinding.g.d(this.f45847n, i10, fullWidthAlphaGradientFlexboxLayout, true, androidx.databinding.g.f30585b);
        if (viewDataBindingD instanceof C9) {
            customTextView = ((C9) viewDataBindingD).f69718X;
        } else {
            if (!(viewDataBindingD instanceof AbstractC5808a9)) {
                throw new IllegalStateException("unrecognized layout binding: ".concat(viewDataBindingD.getClass().getSimpleName()));
            }
            customTextView = ((AbstractC5808a9) viewDataBindingD).f71842X;
        }
        kotlin.jvm.internal.l.d(customTextView);
        boolean zA = com.apple.android.music.utils.L0.a(str);
        if (i11 != 1) {
            i12 = 2;
            if (i11 == 6 ? z10 == zA : z10 != zA) {
                i12 = 3;
            }
        } else if (z10 != zA) {
            i12 = 3;
        }
        customTextView.setTextAlignment(i12);
        customTextView.setTextFuture(p430v2.b.a(str, new v2.b.a(customTextView.getTextMetricsParams())));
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
    public final void W(a aVar, int i10, int i11, int i12, boolean z10) {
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
        C4175t0 c4175t0;
        PlayerLyricsViewModel.e eVar;
        SortedSet<Integer> treeSet;
        Integer num;
        ViewDataBinding viewDataBinding;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout2;
        String str2;
        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap;
        PlayerLyricsViewModel.e eVar2;
        C3939j c3939j;
        int i16;
        long jC;
        int size;
        ViewDataBinding viewDataBinding2;
        float translationY;
        float f10;
        N7.b bVarF0;
        ?? arrayList2;
        final float[] fArr;
        ?? r23;
        int i17;
        final ?? r24;
        TimeAnimator timeAnimator;
        float f11;
        CustomTextView songLyricsBgWord;
        int i18 = 1;
        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap2 = !z10 ? aVar.f45865G : aVar.f45866H;
        SparseArray<SortedSet<Integer>> sparseArray2 = !z10 ? this.w : this.f45856x;
        if (arrayMap2 == null || !arrayMap2.containsKey(Integer.valueOf(i11))) {
            return;
        }
        Set<Map.Entry<Integer, PlayerLyricsViewModel.e>> setEntrySet = arrayMap2.entrySet();
        kotlin.jvm.internal.l.f(setEntrySet, "<get-entries>(...)");
        p042bi.v.j0(setEntrySet, null, null, null, null, 63);
        PlayerLyricsViewModel.e eVar3 = arrayMap2.get(Integer.valueOf(i11));
        String str3 = eVar3 != null ? eVar3.f47125c : null;
        SortedSet<Integer> sortedSet2 = sparseArray2.get(i10);
        if (eVar3 == null || eVar3.f47136o != null) {
            return;
        }
        int iIndexOfKey = arrayMap2.indexOfKey(Integer.valueOf(i11)) - 1;
        while (true) {
            if (-1 >= iIndexOfKey) {
                i13 = 2;
                break;
            }
            i13 = 2;
            Animator animator = arrayMap2.valueAt(iIndexOfKey).f47136o;
            if (animator == null) {
                break;
            }
            int i19 = i18;
            AnimatorSet animatorSet = animator instanceof AnimatorSet ? (AnimatorSet) animator : null;
            if (animatorSet != null) {
                Object[] objArr = {"KARAOKE_WORD_LIFT_TAG", "KARAOKE_SPLIT_ON_CHARS_LANGUAGES_RUSH_GRADIENT_TAG"};
                ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
                kotlin.jvm.internal.l.f(childAnimations, "getChildAnimations(...)");
                Iterator it = childAnimations.iterator();
                while (it.hasNext()) {
                    ?? r15 = (Animator) it.next();
                    N7.c cVar = r15 instanceof N7.c ? (N7.c) r15 : null;
                    if (!p042bi.n.N(objArr, cVar != null ? cVar.getTag() : null) && r15.isStarted()) {
                        r15.end();
                    }
                }
                Unit unit = Unit.f62964a;
            }
            iIndexOfKey--;
            i18 = i19;
        }
        int i20 = i18;
        final boolean zA = com.apple.android.music.utils.L0.a(!z10 ? aVar.f46963v : aVar.f45873z);
        List listI0 = i0(eVar3, z10);
        int i21 = eVar3.f47128f;
        Set<Character.UnicodeBlock> set = com.apple.android.music.utils.M0.f51153e;
        boolean zA2 = com.apple.android.music.utils.M0.a.a(str3, f45808k0);
        boolean zA3 = com.apple.android.music.utils.M0.a.a(str3, f45809l0);
        int i22 = (z10 || i21 < 1000 || eVar3.f47129g > 7) ? 0 : i20;
        if (i22 == 0 || zA2 || zA3) {
            z11 = zA2;
            i14 = i22;
            str = str3;
            z12 = zA3;
            sparseArray = sparseArray2;
            sortedSet = sortedSet2;
            if (!z10) {
                aVar2 = aVar;
                aVar2.f45872N = null;
            }
            arrayList = new ArrayList();
            if (z12) {
                i15 = i12;
            } else {
                c3939j = new C3939j(listI0, this, arrayList, 0);
                if (i14 != 0 && !z11) {
                    c3939j.invoke();
                } else if (z11) {
                    if (listI0.size() == 1) {
                        c3939j.invoke();
                    } else {
                        i15 = i12;
                        jC = p347qi.a.c(i15 / listI0.size());
                        size = listI0.size();
                        for (i16 = 0; i16 < size; i16++) {
                            viewDataBinding2 = (ViewDataBinding) listI0.get(i16);
                            translationY = viewDataBinding2.f30564d.getTranslationY();
                            f10 = this.f45819J;
                            if (translationY != f10) {
                                View view = viewDataBinding2.f30564d;
                                bVarF0 = f0(view.getTranslationY(), f10, view);
                                if (bVarF0 != null) {
                                    N7.d dVar = new N7.d("KARAOKE_WORD_LIFT_TAG");
                                    dVar.setFloatValues(0.0f, 1.0f);
                                    dVar.setDuration(((long) i16) * jC);
                                    dVar.addListener(new d(bVarF0, eVar3));
                                    arrayList.add(dVar);
                                }
                            }
                        }
                    }
                }
                i15 = i12;
            }
            c4175t0 = (C4175t0) eVar3.f47135n.get((ViewDataBinding) p042bi.v.d0(listI0));
            if (c4175t0 != null) {
                ((Number) c4175t0.f51435a).intValue();
                num = (Integer) c4175t0.f51436b;
                Set<Character.UnicodeBlock> set2 = com.apple.android.music.utils.M0.f51153e;
                boolean zA4 = com.apple.android.music.utils.M0.a.a(str, f45807j0);
                viewDataBinding = aVar2.f46962u;
                if (z10) {
                    kotlin.jvm.internal.l.e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
                    fullWidthAlphaGradientFlexboxLayout = ((AbstractC6045o9) viewDataBinding).f73128X;
                } else {
                    kotlin.jvm.internal.l.e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
                    fullWidthAlphaGradientFlexboxLayout = ((AbstractC6045o9) viewDataBinding).f73129Y;
                }
                fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
                kotlin.jvm.internal.l.d(fullWidthAlphaGradientFlexboxLayout2);
                eVar = eVar3;
                arrayList.addAll(e0(num, fullWidthAlphaGradientFlexboxLayout2.z(num, FullWidthAlphaGradientFlexboxLayout.b.TOP), eVar3, listI0, fullWidthAlphaGradientFlexboxLayout2, zA4, zA, z10, i15));
                if (z10) {
                    str2 = aVar2.f45859A;
                } else {
                    str2 = aVar2.f46964x;
                }
                if (z10) {
                    arrayMap = aVar2.f45868J;
                } else {
                    arrayMap = aVar2.f45867I;
                }
                if (arrayMap != null) {
                    eVar2 = arrayMap.get(Integer.valueOf(eVar.f47126d));
                } else {
                    eVar2 = null;
                }
                if (this.f46959e && str2 != null && !Gj.A.Q(str2) && eVar2 != null) {
                    arrayList.addAll(e0(num, fullWidthAlphaGradientFlexboxLayout2.z(num, FullWidthAlphaGradientFlexboxLayout.b.BOTTOM), eVar2, i0(eVar2, z10), fullWidthAlphaGradientFlexboxLayout2, false, com.apple.android.music.utils.L0.a(str2), z10, i12));
                }
                Unit unit2 = Unit.f62964a;
            } else {
                eVar = eVar3;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayList);
            animatorSet2.addListener(new e(eVar));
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
        Integer num2 = eVar3.l;
        if (num2 == null) {
            float[] fArr2 = new float[listI0.size()];
            aVar.f45872N = null;
            z11 = zA2;
            i14 = i22;
            r23 = listI0;
            fArr = fArr2;
            z12 = zA3;
        } else {
            z11 = zA2;
            Integer num3 = aVar.f45872N;
            if (num3 == null || !num3.equals(num2)) {
                if (eVar3.l == null) {
                    i14 = i22;
                    arrayList2 = listI0;
                    z12 = zA3;
                } else {
                    int iIndexOfKey2 = arrayMap2.indexOfKey(Integer.valueOf(eVar3.f47124b));
                    arrayList2 = new ArrayList();
                    i14 = i22;
                    int i23 = iIndexOfKey2 - 1;
                    int i24 = -1;
                    while (true) {
                        if (i24 >= i23) {
                            z12 = zA3;
                            break;
                        }
                        PlayerLyricsViewModel.e eVarValueAt = arrayMap2.valueAt(i23);
                        int i25 = i23;
                        z12 = zA3;
                        if (!kotlin.jvm.internal.l.c(eVar3.l, eVarValueAt.l)) {
                            break;
                        }
                        List listI1 = i0(eVarValueAt, z10);
                        int size2 = listI1.size() - 1;
                        if (size2 >= 0) {
                            while (true) {
                                int i26 = size2 - 1;
                                List list = listI1;
                                arrayList2.add(0, listI1.get(size2));
                                if (i26 < 0) {
                                    break;
                                }
                                size2 = i26;
                                listI1 = list;
                            }
                        }
                        i23 = i25 - 1;
                        i24 = -1;
                        zA3 = z12;
                    }
                    arrayList2.addAll(listI0);
                    int i27 = iIndexOfKey2 + 1;
                    int size3 = arrayMap2.size();
                    while (i27 < size3) {
                        PlayerLyricsViewModel.e eVarValueAt2 = arrayMap2.valueAt(i27);
                        int i28 = i27;
                        int i29 = size3;
                        if (!kotlin.jvm.internal.l.c(eVar3.l, eVarValueAt2.l)) {
                            break;
                        }
                        arrayList2.addAll(i0(eVarValueAt2, z10));
                        i27 = i28 + 1;
                        size3 = i29;
                    }
                }
                float[] fArr3 = new float[arrayList2.size()];
                aVar.f45872N = eVar3.l;
                fArr = fArr3;
                r23 = arrayList2;
            } else {
                i14 = i22;
                z12 = zA3;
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
                                z13 = zA;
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
                                    G9 g10 = obj instanceof G9 ? (G9) obj : null;
                                    if (g10 == null || (songLyricsBgWord5 = g10.f70014X) == null) {
                                        Object obj2 = list2.get(i31);
                                        kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                                        songLyricsBgWord5 = ((E9) obj2).f69869X;
                                        kotlin.jvm.internal.l.f(songLyricsBgWord5, "songLyricsBgWord");
                                    }
                                    fAbs += Math.abs(songLyricsBgWord5.getTranslationX());
                                }
                                Object obj3 = list2.get(i30);
                                G9 g11 = obj3 instanceof G9 ? (G9) obj3 : null;
                                if (g11 == null || (songLyricsBgWord4 = g11.f70014X) == null) {
                                    Object obj4 = list2.get(i30);
                                    kotlin.jvm.internal.l.e(obj4, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                                    songLyricsBgWord4 = ((E9) obj4).f69869X;
                                    kotlin.jvm.internal.l.f(songLyricsBgWord4, "songLyricsBgWord");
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
                                    G9 g12 = obj5 instanceof G9 ? (G9) obj5 : null;
                                    if (g12 == null || (songLyricsBgWord3 = g12.f70014X) == null) {
                                        Object obj6 = list2.get(i33);
                                        kotlin.jvm.internal.l.e(obj6, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                                        songLyricsBgWord3 = ((E9) obj6).f69869X;
                                        kotlin.jvm.internal.l.f(songLyricsBgWord3, "songLyricsBgWord");
                                    }
                                    fAbs2 += Math.abs(songLyricsBgWord3.getTranslationX());
                                }
                                Object obj7 = list2.get(i32);
                                G9 g13 = obj7 instanceof G9 ? (G9) obj7 : null;
                                if (g13 == null || (songLyricsBgWord2 = g13.f70014X) == null) {
                                    Object obj8 = list2.get(i32);
                                    kotlin.jvm.internal.l.e(obj8, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                                    songLyricsBgWord2 = ((E9) obj8).f69869X;
                                    kotlin.jvm.internal.l.f(songLyricsBgWord2, "songLyricsBgWord");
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
                    G9 g10 = obj instanceof G9 ? (G9) obj : null;
                    if (g10 == null || (songLyricsBgWord = g10.f70014X) == null) {
                        Object obj2 = r10.get(i30);
                        kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                        songLyricsBgWord = ((E9) obj2).f69869X;
                        kotlin.jvm.internal.l.f(songLyricsBgWord, "songLyricsBgWord");
                    }
                    if (f12 > f15 || f15 > f11) {
                        throw new IllegalArgumentException(("number: " + f15 + " is not within range [1.0, 2.0]").toString());
                    }
                    ?? r26 = r10;
                    String str4 = str3;
                    final float fD = C5335f0.D(f12, 1.14f, (f15 - f12) / f12);
                    songLyricsBgWord.setPivotY(songLyricsBgWord.getHeight() - songLyricsBgWord.getLastBaselineToBottomHeight());
                    float dimension = songLyricsBgWord.getResources().getDimension(R.dimen.lyrics_karaoke_emphasis_shadow_radius);
                    Objects.toString(songLyricsBgWord.getText());
                    final C3935h c3935h = new C3935h(songLyricsBgWord, dimension, fArr);
                    float[] fArr4 = fArr;
                    float[] fArr5 = new float[i13];
                    // fill-array-data instruction
                    fArr5[0] = 0.0f;
                    fArr5[1] = 1.0f;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr5);
                    valueAnimatorOfFloat.setStartDelay(p347qi.a.c(f17));
                    long j10 = i21;
                    valueAnimatorOfFloat.setDuration(j10);
                    int i32 = i21;
                    PathInterpolator pathInterpolator = f45806i0;
                    valueAnimatorOfFloat.setInterpolator(pathInterpolator);
                    float f18 = f17;
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.i
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator animation) {
                            kotlin.jvm.internal.l.g(animation, "animation");
                            c3935h.invoke(Float.valueOf(fD), Integer.valueOf(p347qi.a.b(127.5f)), Float.valueOf(animation.getAnimatedFraction()), Integer.valueOf(i30));
                        }
                    });
                    valueAnimatorOfFloat.addListener(new h(songLyricsBgWord, this, eVar3));
                    arrayList3.add(valueAnimatorOfFloat);
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat2.setStartDelay(p347qi.a.c(f18 + size6));
                    valueAnimatorOfFloat2.setDuration(j10);
                    valueAnimatorOfFloat2.setInterpolator(pathInterpolator);
                    valueAnimatorOfFloat2.addUpdateListener(new f(songLyricsBgWord, c3935h, i30));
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
                animatorSet3.addListener(new c(eVar3, timeAnimator));
                animatorSet3.start();
                if (timeAnimator != null) {
                    timeAnimator.start();
                    Unit unit3 = Unit.f62964a;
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
            c3939j = new C3939j(listI0, this, arrayList, 0);
            if (i14 != 0) {
                if (z11) {
                    i15 = i12;
                } else if (listI0.size() == 1) {
                    c3939j.invoke();
                    i15 = i12;
                } else {
                    i15 = i12;
                    jC = p347qi.a.c(i15 / listI0.size());
                    size = listI0.size();
                    while (i16 < size) {
                        viewDataBinding2 = (ViewDataBinding) listI0.get(i16);
                        translationY = viewDataBinding2.f30564d.getTranslationY();
                        f10 = this.f45819J;
                        if (translationY != f10) {
                            View view2 = viewDataBinding2.f30564d;
                            bVarF0 = f0(view2.getTranslationY(), f10, view2);
                            if (bVarF0 != null) {
                                N7.d dVar2 = new N7.d("KARAOKE_WORD_LIFT_TAG");
                                dVar2.setFloatValues(0.0f, 1.0f);
                                dVar2.setDuration(((long) i16) * jC);
                                dVar2.addListener(new d(bVarF0, eVar3));
                                arrayList.add(dVar2);
                            }
                        }
                    }
                }
            } else if (z11) {
                i15 = i12;
            } else if (listI0.size() == 1) {
                c3939j.invoke();
                i15 = i12;
            } else {
                i15 = i12;
                jC = p347qi.a.c(i15 / listI0.size());
                size = listI0.size();
                while (i16 < size) {
                    viewDataBinding2 = (ViewDataBinding) listI0.get(i16);
                    translationY = viewDataBinding2.f30564d.getTranslationY();
                    f10 = this.f45819J;
                    if (translationY != f10) {
                        View view3 = viewDataBinding2.f30564d;
                        bVarF0 = f0(view3.getTranslationY(), f10, view3);
                        if (bVarF0 != null) {
                            N7.d dVar3 = new N7.d("KARAOKE_WORD_LIFT_TAG");
                            dVar3.setFloatValues(0.0f, 1.0f);
                            dVar3.setDuration(((long) i16) * jC);
                            dVar3.addListener(new d(bVarF0, eVar3));
                            arrayList.add(dVar3);
                        }
                    }
                }
            }
        } else {
            i15 = i12;
        }
        c4175t0 = (C4175t0) eVar3.f47135n.get((ViewDataBinding) p042bi.v.d0(listI0));
        if (c4175t0 != null) {
            ((Number) c4175t0.f51435a).intValue();
            num = (Integer) c4175t0.f51436b;
            Set<Character.UnicodeBlock> set3 = com.apple.android.music.utils.M0.f51153e;
            boolean zA5 = com.apple.android.music.utils.M0.a.a(str, f45807j0);
            viewDataBinding = aVar2.f46962u;
            if (z10) {
                kotlin.jvm.internal.l.e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
                fullWidthAlphaGradientFlexboxLayout = ((AbstractC6045o9) viewDataBinding).f73129Y;
            } else {
                kotlin.jvm.internal.l.e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
                fullWidthAlphaGradientFlexboxLayout = ((AbstractC6045o9) viewDataBinding).f73128X;
            }
            fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
            kotlin.jvm.internal.l.d(fullWidthAlphaGradientFlexboxLayout2);
            eVar = eVar3;
            arrayList.addAll(e0(num, fullWidthAlphaGradientFlexboxLayout2.z(num, FullWidthAlphaGradientFlexboxLayout.b.TOP), eVar3, listI0, fullWidthAlphaGradientFlexboxLayout2, zA5, zA, z10, i15));
            if (z10) {
                str2 = aVar2.f46964x;
            } else {
                str2 = aVar2.f45859A;
            }
            if (z10) {
                arrayMap = aVar2.f45867I;
            } else {
                arrayMap = aVar2.f45868J;
            }
            if (arrayMap != null) {
                eVar2 = arrayMap.get(Integer.valueOf(eVar.f47126d));
            } else {
                eVar2 = null;
            }
            if (this.f46959e) {
                arrayList.addAll(e0(num, fullWidthAlphaGradientFlexboxLayout2.z(num, FullWidthAlphaGradientFlexboxLayout.b.BOTTOM), eVar2, i0(eVar2, z10), fullWidthAlphaGradientFlexboxLayout2, false, com.apple.android.music.utils.L0.a(str2), z10, i12));
            }
            Unit unit4 = Unit.f62964a;
        } else {
            eVar = eVar3;
        }
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playTogether(arrayList);
        animatorSet4.addListener(new e(eVar));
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
    public final void X(PlayerLyricsViewModel.e eVar, List<? extends ViewDataBinding> list, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, int[] iArr, int[] iArr2, boolean z10, FullWidthAlphaGradientFlexboxLayout.b bVar) {
        LinkedHashMap linkedHashMap;
        C4175t0 c4175t0;
        CustomTextView customTextView;
        float scaleX;
        float f10;
        Iterator<T> it;
        int width;
        Object parent;
        ViewDataBinding viewDataBindingO;
        AbstractC6214y9 abstractC6214y9;
        boolean z11;
        float fD0;
        float[] fArrM0;
        View view;
        A a10 = this;
        PlayerLyricsViewModel.e eVar2 = eVar;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
        int i10 = 1;
        ViewDataBinding viewDataBinding = (ViewDataBinding) p042bi.v.m0(list);
        if (eVar2 == null || (linkedHashMap = eVar2.f47135n) == null || (c4175t0 = (C4175t0) linkedHashMap.get(viewDataBinding)) == null) {
            return;
        }
        int iIntValue = ((Number) c4175t0.f51435a).intValue();
        Integer num = (Integer) c4175t0.f51436b;
        boolean z12 = Arrays.equals(iArr, a10.f45825P) || Arrays.equals(iArr, a10.f45834Y);
        FullWidthAlphaGradientFlexboxLayout.a[] aVarArrZ = fullWidthAlphaGradientFlexboxLayout2.z(num, bVar);
        int length = aVarArrZ.length;
        int i11 = 0;
        int i12 = 0;
        while (i12 < length) {
            FullWidthAlphaGradientFlexboxLayout.a aVar = aVarArrZ[i12];
            int i13 = i11 + 1;
            float f11 = 2.0f;
            int i14 = i10;
            if (i11 == aVarArrZ.length - i10) {
                View childAt = fullWidthAlphaGradientFlexboxLayout2.getChildAt(iIntValue);
                if (iIntValue != aVar.f42332d) {
                    if (viewDataBinding instanceof G9) {
                        customTextView = ((G9) viewDataBinding).f70014X;
                    } else if (viewDataBinding instanceof E9) {
                        customTextView = ((E9) viewDataBinding).f69869X;
                    } else if (viewDataBinding instanceof K9) {
                        customTextView = ((K9) viewDataBinding).f70346X;
                    } else {
                        kotlin.jvm.internal.l.e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordPronunciationBgBinding");
                        customTextView = ((I9) viewDataBinding).f70160X;
                    }
                    kotlin.jvm.internal.l.d(customTextView);
                    kotlin.Pair pairZ = com.apple.android.music.utils.i1.z(customTextView, fullWidthAlphaGradientFlexboxLayout2);
                    int iIntValue2 = ((Number) pairZ.component1()).intValue();
                    ((Number) pairZ.component2()).intValue();
                    scaleX = iIntValue2 / fullWidthAlphaGradientFlexboxLayout2.getScaleX();
                    if (!z10) {
                        scaleX += customTextView.getWidth();
                    }
                    float f12 = scaleX;
                    float fMax = Math.max(fullWidthAlphaGradientFlexboxLayout2.getWidth(), fullWidthAlphaGradientFlexboxLayout2.getMeasuredWidth());
                    f10 = a10.f45837b0 / fMax;
                    it = list.iterator();
                    width = 0;
                    while (it.hasNext()) {
                        width += ((ViewDataBinding) it.next()).f30564d.getWidth();
                        customTextView = customTextView;
                    }
                    CustomTextView customTextView2 = customTextView;
                    com.apple.android.music.utils.i1 i1Var = com.apple.android.music.utils.i1.f51301b;
                    parent = customTextView2.getParent();
                    while (true) {
                        if (parent instanceof View) {
                            viewDataBindingO = null;
                            break;
                        }
                        view = (View) parent;
                        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.g.f30584a;
                        viewDataBindingO = ViewDataBinding.o(view);
                        if (viewDataBindingO instanceof AbstractC6214y9) {
                            break;
                        } else {
                            parent = view.getParent();
                        }
                    }
                    abstractC6214y9 = (AbstractC6214y9) viewDataBindingO;
                    if (abstractC6214y9 != null || width >= abstractC6214y9.f73945X.getWidth()) {
                        z11 = 0;
                    } else {
                        z11 = i14;
                    }
                    fD0 = (f12 / fMax) + d0(f10, fullWidthAlphaGradientFlexboxLayout, aVar, eVar2, viewDataBinding, z11);
                    if (fD0 == 0.0f) {
                        fArrM0 = n0(z10);
                    } else if (fD0 == 1.0f) {
                        fArrM0 = l0(z10);
                    } else {
                        fArrM0 = m0(fD0, f10, z10);
                    }
                    aVar.b(iArr2, fArrM0, Float.valueOf(fD0));
                } else {
                    ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                    if (viewGroup != null) {
                        if (!r0(viewGroup, viewDataBinding != null ? w0(viewDataBinding) : null)) {
                            if (viewDataBinding instanceof G9) {
                                customTextView = ((G9) viewDataBinding).f70014X;
                            } else if (viewDataBinding instanceof E9) {
                                customTextView = ((E9) viewDataBinding).f69869X;
                            } else if (viewDataBinding instanceof K9) {
                                customTextView = ((K9) viewDataBinding).f70346X;
                            } else {
                                kotlin.jvm.internal.l.e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordPronunciationBgBinding");
                                customTextView = ((I9) viewDataBinding).f70160X;
                            }
                            kotlin.jvm.internal.l.d(customTextView);
                            kotlin.Pair pairZ2 = com.apple.android.music.utils.i1.z(customTextView, fullWidthAlphaGradientFlexboxLayout2);
                            int iIntValue3 = ((Number) pairZ2.component1()).intValue();
                            ((Number) pairZ2.component2()).intValue();
                            scaleX = iIntValue3 / fullWidthAlphaGradientFlexboxLayout2.getScaleX();
                            if (!z10) {
                                scaleX += customTextView.getWidth();
                            }
                            float f13 = scaleX;
                            float fMax2 = Math.max(fullWidthAlphaGradientFlexboxLayout2.getWidth(), fullWidthAlphaGradientFlexboxLayout2.getMeasuredWidth());
                            f10 = a10.f45837b0 / fMax2;
                            it = list.iterator();
                            width = 0;
                            while (it.hasNext()) {
                                width += ((ViewDataBinding) it.next()).f30564d.getWidth();
                                customTextView = customTextView;
                            }
                            CustomTextView customTextView3 = customTextView;
                            com.apple.android.music.utils.i1 i1Var2 = com.apple.android.music.utils.i1.f51301b;
                            parent = customTextView3.getParent();
                            while (true) {
                                if (parent instanceof View) {
                                    viewDataBindingO = null;
                                    break;
                                }
                                view = (View) parent;
                                DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.g.f30584a;
                                viewDataBindingO = ViewDataBinding.o(view);
                                if (viewDataBindingO instanceof AbstractC6214y9) {
                                    break;
                                    break;
                                }
                                parent = view.getParent();
                            }
                            abstractC6214y9 = (AbstractC6214y9) viewDataBindingO;
                            if (abstractC6214y9 != null) {
                                z11 = 0;
                            } else {
                                z11 = 0;
                            }
                            fD0 = (f13 / fMax2) + d0(f10, fullWidthAlphaGradientFlexboxLayout, aVar, eVar2, viewDataBinding, z11);
                            if (fD0 == 0.0f) {
                                fArrM0 = n0(z10);
                            } else if (fD0 == 1.0f) {
                                fArrM0 = l0(z10);
                            } else {
                                fArrM0 = m0(fD0, f10, z10);
                            }
                            aVar.b(iArr2, fArrM0, Float.valueOf(fD0));
                        }
                    }
                    if (z10) {
                        f11 = z12 ? 1.0f : -1.0f;
                    } else if (z12) {
                        f11 = 0.0f;
                    }
                    aVar.b(iArr, null, Float.valueOf(f11));
                }
            } else {
                if (z10) {
                    f11 = z12 ? 1.0f : -1.0f;
                } else if (z12) {
                    f11 = 0.0f;
                }
                aVar.b(iArr, null, Float.valueOf(f11));
            }
            i12++;
            a10 = this;
            eVar2 = eVar;
            fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
            i11 = i13;
            i10 = i14;
        }
    }

    public final void Y(AbstractC6011m9 abstractC6011m9, boolean z10, boolean z11) {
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
        ValueAnimator valueAnimator = this.f45823N;
        int iB = valueAnimator != null ? p347qi.a.b(valueAnimator.getAnimatedFraction() * valueAnimator.getDuration()) : 0;
        int i22 = this.f45814E - iB;
        if (i22 < 0) {
            return;
        }
        w();
        ArrayList arrayListV = p042bi.o.v(abstractC6011m9.f72959X, abstractC6011m9.f72960Y, abstractC6011m9.f72961Z);
        Iterator it = arrayListV.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i10 = this.f45818I;
            if (!zHasNext) {
                break;
            }
            Object next = it.next();
            kotlin.jvm.internal.l.f(next, "next(...)");
            ((ImageView) next).setImageTintList(ColorStateList.valueOf(i10));
        }
        if (z10) {
            Collections.reverse(arrayListV);
        }
        ArrayList arrayList2 = new ArrayList();
        int iB2 = p347qi.a.b((this.f45814E + 750) / 3.0f);
        int size = arrayListV.size();
        int i23 = iB2;
        int i24 = 0;
        while (i24 < size) {
            if (i24 == 0) {
                i14 = i23;
                i15 = 0;
            } else if (i24 != i21) {
                int i25 = iB2 * 2;
                i14 = this.f45814E - i25;
                i15 = i25;
            } else {
                i15 = iB2;
                i14 = i23;
            }
            Object obj = arrayListV.get(i24);
            kotlin.jvm.internal.l.f(obj, "get(...)");
            ImageView imageView = (ImageView) obj;
            int i26 = (i15 + i14) - iB;
            int i27 = this.f45817H;
            if (i26 > 0) {
                if (i15 < iB) {
                    float f11 = (iB - i15) / i14;
                    i20 = i26;
                    f10 = f11;
                    i19 = 0;
                } else {
                    i19 = i15 - iB;
                    f10 = 0.0f;
                    i20 = i14;
                }
                arrayList = arrayListV;
                i16 = i14;
                float f12 = i14 / iB2;
                float[] fArr = new float[2];
                fArr[0] = f10;
                fArr[i21] = f12;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
                i17 = i22;
                valueAnimatorOfFloat.setStartDelay(i19);
                valueAnimatorOfFloat.setDuration(i20);
                i18 = iB2;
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
                    this.f45822M = valueAnimatorOfFloat2;
                }
            } else {
                i16 = i14;
                iB = iB;
                i17 = i22;
                arrayList = arrayListV;
                i18 = iB2;
                imageView.setImageTintList(ColorStateList.valueOf(i27));
            }
            i24++;
            i21 = i21;
            i22 = i17;
            iB2 = i18;
            iB = iB;
            arrayListV = arrayList;
            i23 = i16;
        }
        int i28 = i21;
        int i29 = i22;
        if (this.f45823N == null) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat3.setDuration(this.f45814E);
            valueAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat3.start();
            this.f45823N = valueAnimatorOfFloat3;
        }
        ConstraintLayout lyricsInstrumentalRoot = abstractC6011m9.f72962a0;
        kotlin.jvm.internal.l.f(lyricsInstrumentalRoot, "lyricsInstrumentalRoot");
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
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new X9.a());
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
        this.f45821L = animatorSet;
        if (this.l.f46401V.f46307d == 2) {
            animatorSet.pause();
        }
    }

    public final void Z(a aVar, int i10) {
        if (aVar.f46965y.contains(i1.f46956h) || !this.f45810A || q0()) {
            return;
        }
        j0(aVar, i10);
    }

    public final int a0(int i10, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout) {
        int i11;
        float f10;
        PlayerLyricsViewModel.a aVar;
        SparseArray<PlayerLyricsViewModel.a> sparseArray = this.f45839d0;
        LyricsAgent.LyricsAgentNative.b bVar = (sparseArray == null || (aVar = sparseArray.get(i10)) == null) ? null : aVar.f47118b;
        LyricsAgent.LyricsAgentNative.b bVar2 = LyricsAgent.LyricsAgentNative.b.Person;
        boolean z10 = false;
        boolean z11 = bVar != bVar2;
        boolean z12 = bVar == bVar2 && this.f45840e0 > 1;
        boolean z13 = fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 0 && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 0;
        if (fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 1 && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 1) {
            z10 = true;
        }
        if (g0() && (z11 || z12)) {
            i11 = (z13 || z10) ? this.f45830U : this.f45831V;
        } else {
            i11 = this.f45829T;
        }
        if (i11 > 0) {
            return i11;
        }
        float paddingEnd = fullWidthAlphaGradientFlexboxLayout.getPaddingEnd() + fullWidthAlphaGradientFlexboxLayout.getPaddingStart();
        if (g0() && (z11 || z12)) {
            Resources resources = fullWidthAlphaGradientFlexboxLayout.getResources();
            ThreadLocal<TypedValue> threadLocal = p253m2.g.f65057a;
            f10 = resources.getFloat(R.dimen.lyrics_karaoke_duet_line_width_percent);
        } else {
            f10 = 1.0f;
        }
        Resources resources2 = fullWidthAlphaGradientFlexboxLayout.getResources();
        kotlin.jvm.internal.l.f(resources2, "getResources(...)");
        float fO0 = o0(resources2, i10) + (paddingEnd * f10);
        return (z13 || z10) ? p347qi.a.b(fO0) : (int) fO0;
    }

    public final ArrayMap b0(LyricsWordVector lyricsWordVector, String str, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, int i10) {
        int i11;
        LyricsWord.LyricsWordNative lyricsWordNative;
        int i12;
        String str2;
        A a10 = this;
        boolean z10 = true;
        boolean z11 = i10 != R.layout.lyrics_word_pronunciation;
        ArrayMap arrayMap = new ArrayMap();
        boolean z12 = fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 1;
        boolean zA = com.apple.android.music.utils.L0.a(str);
        boolean z13 = ((fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 0 && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 0) && !zA) || ((fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 1 && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 0) && zA) || (((fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 0 && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 1) && zA) || ((fullWidthAlphaGradientFlexboxLayout.getFlexDirection() == 1 && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 1) && !zA));
        int size = (int) lyricsWordVector.size();
        int i13 = 0;
        while (i13 < size) {
            LyricsWord.LyricsWordPtr lyricsWordPtr = lyricsWordVector.get(i13);
            kotlin.jvm.internal.l.f(lyricsWordPtr, "get(...)");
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
                        kotlin.jvm.internal.l.f(lyricsWordPtr2, "get(...)");
                        LyricsWord.LyricsWordNative lyricsWordNative4 = lyricsWordPtr2.get();
                        if (lyricsWordNative4.isWhitespace()) {
                            String htmlLineText = lyricsWordNative4.getHtmlLineText();
                            lyricsWordNative3 = lyricsWordNative4;
                            str2 = str4;
                            kotlin.jvm.internal.l.f(htmlLineText, str2);
                            if (Gj.A.k0(htmlLineText).toString().length() == 0) {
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
                if (z14 && !z13 && z12 != zA) {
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
                        kotlin.jvm.internal.l.f(lyricsWordPtr3, "get(...)");
                        LyricsWord.LyricsWordNative lyricsWordNative5 = lyricsWordPtr3.get();
                        if (lyricsWordNative5.isWhitespace()) {
                            String htmlLineText2 = lyricsWordNative5.getHtmlLineText();
                            kotlin.jvm.internal.l.f(htmlLineText2, "getHtmlLineText(...)");
                            if (Gj.A.k0(htmlLineText2).toString().length() == 0) {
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
            kotlin.jvm.internal.l.f(string, "toString(...)");
            if (Gj.A.k0(string).toString().length() == 0) {
                i13 = i11 + 1;
                z10 = true;
            } else {
                if (lyricsWordNative != null) {
                    ViewDataBinding viewDataBindingD = androidx.databinding.g.d(a10.f45847n, i10, a10.f45843h0.f73945X, false, androidx.databinding.g.f30585b);
                    kotlin.jvm.internal.l.d(viewDataBindingD);
                    CustomTextView customTextViewW0 = w0(viewDataBindingD);
                    customTextViewW0.setTextFuture(p430v2.b.a(string, new v2.b.a(customTextViewW0.getTextMetricsParams())));
                    i12 = size;
                    arrayMap.put(Integer.valueOf(lyricsWordNative.getBegin()), new PlayerLyricsViewModel.e(lyricsWordNative.getLyricsLine().get().getLineId(), lyricsWordNative.getWordId(), Gj.A.k0(string).toString(), lyricsWordNative.getBegin(), lyricsWordNative.getDuration(), z11, viewDataBindingD instanceof K9 ? (K9) viewDataBindingD : null, viewDataBindingD instanceof I9 ? (I9) viewDataBindingD : null, 96));
                } else {
                    i12 = size;
                    C0993k.e();
                }
                i13 = i11 + 1;
                size = i12;
                zA = zA;
                z10 = true;
                a10 = this;
            }
        }
        Set setEntrySet = arrayMap.entrySet();
        kotlin.jvm.internal.l.f(setEntrySet, "<get-entries>(...)");
        p042bi.v.j0(setEntrySet, null, null, null, null, 63);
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
    public final ArrayMap<Integer, PlayerLyricsViewModel.e> c0(LyricsWordVector lyricsWordVector, ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, int i10, final int i11, boolean z10, boolean z11) {
        int i12;
        boolean z12;
        LyricsWord.LyricsWordNative lyricsWordNative;
        boolean z13;
        int i13;
        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap2;
        LinkedList<p020ai.u> linkedList;
        LinkedHashMap linkedHashMap;
        int i14;
        int i15;
        Integer num;
        boolean z14;
        ViewDataBinding viewDataBinding;
        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap3;
        LinkedHashMap linkedHashMap2;
        LinkedHashMap linkedHashMap3;
        String str;
        StringBuilder sb2;
        ViewDataBinding element;
        ViewDataBinding viewDataBinding2;
        Float fValueOf;
        final kotlin.jvm.internal.F f10;
        float fO0;
        final ?? r13;
        ViewDataBinding viewDataBinding3;
        p308oi.l lVar;
        boolean z15;
        kotlin.jvm.internal.F f11;
        Integer numValueOf;
        ArrayList arrayListV0;
        ArrayList arrayList;
        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap4;
        ViewDataBinding viewDataBinding4;
        kotlin.jvm.internal.F f12;
        PlayerLyricsViewModel.e eVar;
        View view;
        View view2;
        View view3;
        ArrayList arrayListV1;
        View view4;
        LinkedHashMap linkedHashMap4;
        int i16;
        int i17;
        Integer num2;
        kotlin.jvm.internal.F f13;
        ArrayList arrayList2;
        String str2;
        ViewDataBinding viewDataBinding5;
        final PlayerLyricsViewModel.e eVar2;
        boolean z16;
        PlayerLyricsViewModel.e eVar3;
        Integer numValueOf2;
        ViewDataBinding viewDataBinding6;
        boolean z17;
        boolean z18;
        kotlin.jvm.internal.F f14;
        ViewDataBinding viewDataBinding7;
        PlayerLyricsViewModel.e eVar4;
        kotlin.jvm.internal.F f15;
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
        ViewDataBinding viewDataBindingD;
        Integer num4;
        ArrayList arrayList3;
        ViewGroup viewGroup3;
        PlayerLyricsViewModel.e eVar5;
        ?? r25;
        ?? r26;
        View view6;
        A a10 = this;
        LyricsWordVector lyricsWordVector2 = lyricsWordVector;
        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap5 = arrayMap;
        int i18 = i10;
        Integer num5 = 0;
        boolean z19 = true;
        boolean z20 = i18 != R.layout.lyrics_word_karaoke;
        fullWidthAlphaGradientFlexboxLayout.removeAllViews();
        fullWidthAlphaGradientFlexboxLayout.v();
        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap6 = new ArrayMap<>();
        boolean z21 = (a10.g0() && fullWidthAlphaGradientFlexboxLayout.getJustifyContent() == 1) ? false : true;
        LinkedList linkedList2 = new LinkedList();
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        int size = (int) lyricsWordVector2.size();
        int i19 = 0;
        while (i19 < size) {
            Integer num6 = num5;
            LyricsWord.LyricsWordPtr lyricsWordPtr = lyricsWordVector2.get(i19);
            kotlin.jvm.internal.l.f(lyricsWordPtr, "get(...)");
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
                        kotlin.jvm.internal.l.f(lyricsWordPtr2, "get(...)");
                        lyricsWordNative = lyricsWordPtr2.get();
                        if (lyricsWordNative.isWhitespace()) {
                            String htmlLineText = lyricsWordNative.getHtmlLineText();
                            kotlin.jvm.internal.l.f(htmlLineText, "getHtmlLineText(...)");
                            if (Gj.A.k0(htmlLineText).toString().length() == 0) {
                                if (!z21) {
                                    i13 = i12;
                                } else if (i13 < i20) {
                                    sb3.append(lyricsWordNative.getHtmlLineText());
                                } else {
                                    Unit unit = Unit.f62964a;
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
                        kotlin.jvm.internal.l.f(lyricsWordPtr3, "get(...)");
                        LyricsWord.LyricsWordNative lyricsWordNative3 = lyricsWordPtr3.get();
                        if (lyricsWordNative3.isWhitespace()) {
                            String htmlLineText2 = lyricsWordNative3.getHtmlLineText();
                            kotlin.jvm.internal.l.f(htmlLineText2, "getHtmlLineText(...)");
                            if (Gj.A.k0(htmlLineText2).toString().length() == 0) {
                                if (!z21) {
                                    i13 = i12;
                                } else if (i13 < i20) {
                                    sb3.append(lyricsWordNative3.getHtmlLineText());
                                } else {
                                    Unit unit2 = Unit.f62964a;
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
            kotlin.jvm.internal.l.f(string, "toString(...)");
            if (Gj.A.k0(string).toString().length() == 0) {
                i19 = i12 + 1;
                num5 = num6;
                z19 = z22;
            } else {
                if (lyricsWordNative != null) {
                    PlayerLyricsViewModel.e eVar6 = arrayMap5 != null ? arrayMap5.get(Integer.valueOf(lyricsWordNative.getBegin())) : null;
                    boolean z27 = (eVar6 == null || Gj.A.Q(eVar6.f47125c)) ? false : z22;
                    if (z20) {
                        if (eVar6 != null) {
                            viewDataBinding = eVar6.f47132j;
                        } else {
                            viewDataBinding = null;
                        }
                    } else if (eVar6 != null) {
                        viewDataBinding = eVar6.f47131i;
                    } else {
                        viewDataBinding = null;
                    }
                    if (z10 != z11 || z27) {
                        arrayMap3 = arrayMap6;
                        i14 = size;
                    } else {
                        arrayMap3 = arrayMap6;
                        if (viewDataBinding != null) {
                            View view7 = viewDataBinding.f30564d;
                            i14 = size;
                            if (view7 != null) {
                                view7.setVisibility(4);
                                Unit unit3 = Unit.f62964a;
                            }
                        } else {
                            i14 = size;
                        }
                        if (viewDataBinding != null && (view6 = viewDataBinding.f30564d) != null) {
                            ViewGroup.LayoutParams layoutParams = view6.getLayoutParams();
                            if (layoutParams == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                            layoutParams.height = 0;
                            view6.setLayoutParams(layoutParams);
                            Unit unit4 = Unit.f62964a;
                        }
                    }
                    boolean z28 = z12;
                    int wordId = lyricsWordNative.getWordId();
                    LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                    LinkedHashMap linkedHashMap9 = new LinkedHashMap();
                    AbstractC6214y9 abstractC6214y9 = a10.f45843h0;
                    final boolean z29 = z27;
                    LayoutInflater layoutInflater = a10.f45847n;
                    if (z13 || z28) {
                        linkedHashMap2 = linkedHashMap9;
                    } else {
                        linkedHashMap2 = linkedHashMap9;
                        if (!com.apple.android.music.utils.M0.a.a(string, com.apple.android.music.utils.M0.f51153e)) {
                            ViewDataBinding viewDataBindingD2 = androidx.databinding.g.d(layoutInflater, i18, z29 ? abstractC6214y9.f73945X : null, false, androidx.databinding.g.f30585b);
                            viewDataBindingD2.n();
                            linkedList2.offer(new p020ai.u(Integer.valueOf(wordId), string, viewDataBindingD2));
                            if (z29 && eVar6 != null) {
                                linkedHashMap7.put(Integer.valueOf(eVar6.f47126d), !z20 ? eVar6.f47131i : eVar6.f47132j);
                            }
                            viewDataBinding4 = viewDataBindingD2;
                            linkedList = linkedList2;
                            linkedHashMap = linkedHashMap7;
                            str = string;
                            linkedHashMap3 = linkedHashMap8;
                            eVar = eVar6;
                            i15 = i12;
                            linkedHashMap4 = linkedHashMap2;
                            arrayMap4 = arrayMap3;
                            i14 = i14;
                            z15 = z29;
                            num = num6;
                            arrayListV1 = null;
                            num2 = null;
                            z14 = false;
                            view = null;
                            i17 = 0;
                            i16 = 0;
                        }
                        if (viewDataBinding4 != null) {
                            CustomTextView customTextViewW0 = w0(viewDataBinding4);
                            customTextViewW0.setTextFuture(p430v2.b.a(str, new v2.b.a(customTextViewW0.getTextMetricsParams())));
                        }
                        LyricsWord.LyricsWordNative lyricsWordNative4 = lyricsWordNative;
                        int lineId = lyricsWordNative4.getLyricsLine().get().getLineId();
                        String string2 = Gj.A.k0(str).toString();
                        int begin = lyricsWordNative4.getBegin();
                        int duration = lyricsWordNative4.getDuration();
                        if (viewDataBinding4 instanceof G9) {
                            r25 = (G9) viewDataBinding4;
                        } else {
                            r25 = view;
                        }
                        if (viewDataBinding4 instanceof E9) {
                            r26 = (E9) viewDataBinding4;
                        } else {
                            r26 = view;
                        }
                        eVar5 = new PlayerLyricsViewModel.e(lineId, wordId, string2, begin, duration, i17, i16, z20, r25, r26);
                        if (arrayListV1 != null) {
                            eVar5.f47133k = arrayListV1;
                        }
                        if (num2 != null) {
                            eVar5.l = num2;
                            eVar5.f47134m = true;
                        }
                        eVar5.f47135n.putAll(linkedHashMap3);
                        arrayMap2 = arrayMap4;
                        arrayMap2.put(Integer.valueOf(wordId), eVar5);
                        if (z15 && eVar != null) {
                            eVar.f47135n.putAll(linkedHashMap4);
                        }
                        Unit unit5 = Unit.f62964a;
                    }
                    boolean zIsEmpty = linkedList2.isEmpty();
                    linkedList = linkedList2;
                    LinkedHashMap linkedHashMap10 = linkedHashMap7;
                    E9 e10 = a10.f45842g0;
                    G9 g10 = a10.f45841f0;
                    Set<Character.UnicodeBlock> set = f45807j0;
                    Set<Character.UnicodeBlock> set2 = f45809l0;
                    Set<Character.UnicodeBlock> set3 = f45808k0;
                    i15 = i12;
                    if (zIsEmpty) {
                        int duration2 = lyricsWordNative.getDuration();
                        int length = Gj.A.k0(string).toString().length();
                        Set<Character.UnicodeBlock> set4 = com.apple.android.music.utils.M0.f51153e;
                        boolean zA = com.apple.android.music.utils.M0.a.a(string, set3);
                        boolean zA2 = com.apple.android.music.utils.M0.a.a(string, set2);
                        boolean zA3 = com.apple.android.music.utils.M0.a.a(string, set);
                        boolean z30 = length == z22;
                        boolean z31 = duration2 < 1000 || length > 7 || z20;
                        if (z29) {
                            fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
                            viewGroup = ((AbstractC6214y9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_pronunciation_vertical_group, fullWidthAlphaGradientFlexboxLayout2, true, androidx.databinding.g.f30585b)).f73945X;
                            kotlin.jvm.internal.l.d(viewGroup);
                        } else {
                            fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
                            viewGroup = fullWidthAlphaGradientFlexboxLayout2;
                        }
                        if ((!zA3 || z30) && !(z31 == 0 && !zA && zA2 == 0)) {
                            viewGroup2 = viewGroup;
                            str = string;
                            viewDataBindingD = androidx.databinding.g.d(layoutInflater, i10, viewGroup2, true, androidx.databinding.g.f30585b);
                            viewDataBindingD.n();
                            num4 = num6;
                            linkedHashMap8.put(viewDataBindingD, new C4175t0(num4, Integer.valueOf(fullWidthAlphaGradientFlexboxLayout2.getFlexItemCount() - 1)));
                            arrayList3 = null;
                        } else {
                            CustomTextView customTextViewW1 = w0(!z20 ? g10 : e10);
                            float fMeasureText = customTextViewW1.getPaint().measureText(string);
                            Resources resources = customTextViewW1.getResources();
                            kotlin.jvm.internal.l.f(resources, "getResources(...)");
                            if ((fMeasureText <= a10.o0(resources, i11) || z29) && z30 == 0) {
                                AbstractC5944i9 abstractC5944i9 = (AbstractC5944i9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_karaoke_non_breaking_span, viewGroup, true, androidx.databinding.g.f30585b);
                                abstractC5944i9.f72609X.setLayoutDirection(com.apple.android.music.utils.L0.a(string) ? 1 : 0);
                                viewGroup3 = abstractC5944i9.f72609X;
                            } else {
                                viewGroup3 = viewGroup;
                            }
                            ViewGroup viewGroup4 = viewGroup;
                            str = string;
                            ArrayList arrayListV2 = v0(str, (z31 || zA || zA2) ? false : true, viewGroup3, i10, new C1525b0(a10, 7), new C3943l(i11, 0, fullWidthAlphaGradientFlexboxLayout2, linkedHashMap8));
                            Unit unit6 = Unit.f62964a;
                            arrayList3 = arrayListV2;
                            viewGroup2 = viewGroup4;
                            num4 = num6;
                            viewDataBindingD = null;
                        }
                        if (z29 && viewDataBinding != null) {
                            viewGroup2.addView(viewDataBinding.f30564d);
                            linkedHashMap2.put(viewDataBinding, new C4175t0(num4, Integer.valueOf(fullWidthAlphaGradientFlexboxLayout2.getFlexItemCount() - 1)));
                        }
                        linkedHashMap4 = linkedHashMap2;
                        arrayListV1 = arrayList3;
                        i17 = duration2;
                        eVar = eVar6;
                        num = num4;
                        arrayMap4 = arrayMap3;
                        z15 = z29;
                        linkedHashMap = linkedHashMap10;
                        z14 = false;
                        view = null;
                        viewDataBinding4 = viewDataBindingD;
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
                        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap7 = arrayMap3;
                        String str3 = string;
                        final StringBuilder sb4 = new StringBuilder();
                        int i22 = 0;
                        for (p020ai.u uVar : linkedList) {
                            int iIntValue = ((Number) uVar.f29119a).intValue();
                            sb4.append((String) uVar.f29120b);
                            PlayerLyricsViewModel.e eVar7 = arrayMap7.get(Integer.valueOf(iIntValue));
                            i22 += eVar7 != null ? eVar7.f47127e : 0;
                        }
                        sb4.append(str3);
                        int duration3 = lyricsWordNative.getDuration() + i22;
                        String string3 = sb4.toString();
                        kotlin.jvm.internal.l.f(string3, "toString(...)");
                        int length2 = Gj.A.k0(string3).toString().length();
                        if (!z29 || eVar6 == null) {
                            str = str3;
                            sb2 = null;
                        } else {
                            sb2 = new StringBuilder();
                            for (ViewDataBinding viewDataBinding9 : linkedHashMap12.values()) {
                                if (viewDataBinding9 == null || (text = w0(viewDataBinding9).getText()) == null) {
                                    text = "";
                                }
                                String str4 = str3;
                                sb2.append(text);
                                str3 = str4;
                            }
                            str = str3;
                            sb2.append(eVar6.f47125c);
                        }
                        Set<Character.UnicodeBlock> set5 = com.apple.android.music.utils.M0.f51153e;
                        boolean zA4 = com.apple.android.music.utils.M0.a.a(sb4, set3);
                        boolean zA5 = com.apple.android.music.utils.M0.a.a(sb4, set2);
                        boolean z32 = Gj.A.k0(str).toString().length() == 1;
                        boolean zA6 = com.apple.android.music.utils.M0.a.a(sb4, set);
                        boolean z33 = duration3 < 1000 || length2 > 7 || z20;
                        boolean z34 = (z33 || zA4 || zA5) ? false : true;
                        if ((!zA6 || z32) && (z33 || zA4 || zA5)) {
                            element = androidx.databinding.g.d(layoutInflater, i10, z29 ? abstractC6214y9.f73945X : null, false, androidx.databinding.g.f30585b);
                            element.n();
                        } else {
                            element = !z20 ? g10 : e10;
                        }
                        kotlin.jvm.internal.l.f(element, "element");
                        CustomTextView customTextViewW2 = w0(element);
                        float fMeasureText2 = customTextViewW2.getPaint().measureText(sb4.toString());
                        if (sb2 != null) {
                            if (z20) {
                                viewDataBinding2 = element;
                                ViewDataBinding viewDataBinding10 = eVar6 != null ? eVar6.f47132j : null;
                                I9 i23 = viewDataBinding10 instanceof I9 ? (I9) viewDataBinding10 : null;
                                if (i23 != null) {
                                    customTextView = i23.f70160X;
                                } else {
                                    customTextView = null;
                                }
                            } else {
                                ViewDataBinding viewDataBinding11 = eVar6 != null ? eVar6.f47131i : null;
                                viewDataBinding2 = element;
                                K9 k10 = viewDataBinding11 instanceof K9 ? (K9) viewDataBinding11 : null;
                                if (k10 != null) {
                                    customTextView = k10.f70346X;
                                } else {
                                    customTextView = null;
                                }
                            }
                            if (customTextView != null && (paint = customTextView.getPaint()) != null) {
                                fValueOf = Float.valueOf(paint.measureText(sb2.toString()));
                            }
                            f10 = new kotlin.jvm.internal.F();
                            Resources resources2 = customTextViewW2.getResources();
                            kotlin.jvm.internal.l.f(resources2, "getResources(...)");
                            fO0 = a10.o0(resources2, i11);
                            if (fMeasureText2 <= fO0 || (fValueOf != null && fValueOf.floatValue() > fO0)) {
                                ?? r14 = fullWidthAlphaGradientFlexboxLayout;
                                f10.f62969a = r14;
                                r13 = r14;
                            } else {
                                FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout3 = fullWidthAlphaGradientFlexboxLayout;
                                AbstractC5944i9 abstractC5944i10 = (AbstractC5944i9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_karaoke_non_breaking_span, fullWidthAlphaGradientFlexboxLayout3, true, androidx.databinding.g.f30585b);
                                abstractC5944i10.f72609X.setLayoutDirection(com.apple.android.music.utils.L0.a(sb4.toString()) ? 1 : 0);
                                f10.f62969a = abstractC5944i10.f72609X;
                                r13 = fullWidthAlphaGradientFlexboxLayout3;
                            }
                            final kotlin.jvm.internal.F f16 = new kotlin.jvm.internal.F();
                            f16.f62969a = f10.f62969a;
                            viewDataBinding3 = viewDataBinding2;
                            lVar = new p308oi.l() { // from class: com.apple.android.music.player.m
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r7v2, types: [T, android.widget.LinearLayout] */
                                @Override // p308oi.l
                                public final Object invoke(Object obj) {
                                    ViewDataBinding viewDataBinding12 = (ViewDataBinding) obj;
                                    if (z29) {
                                        A a11 = this;
                                        LinearLayout lyricsPronunciationVerticalContainer = ((AbstractC6214y9) androidx.databinding.g.d(a11.f45847n, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) f10.f62969a, true, androidx.databinding.g.f30585b)).f73945X;
                                        kotlin.jvm.internal.l.f(lyricsPronunciationVerticalContainer, "lyricsPronunciationVerticalContainer");
                                        AbstractC5944i9 abstractC5944i11 = (AbstractC5944i9) androidx.databinding.g.d(a11.f45847n, R.layout.lyrics_karaoke_non_breaking_span, lyricsPronunciationVerticalContainer, true, androidx.databinding.g.f30585b);
                                        abstractC5944i11.f72609X.setLayoutDirection(com.apple.android.music.utils.L0.a(sb4.toString()) ? 1 : 0);
                                        if (viewDataBinding12 != null) {
                                            lyricsPronunciationVerticalContainer.addView(viewDataBinding12.f30564d);
                                        }
                                        f16.f62969a = abstractC5944i11.f72609X;
                                    }
                                    return Unit.f62964a;
                                }
                            };
                            z15 = z29;
                            f11 = f16;
                            int i24 = this.f45832W;
                            this.f45832W = i24 + 1;
                            numValueOf = Integer.valueOf(i24);
                            arrayListV0 = null;
                            while (!linkedList.isEmpty()) {
                                f13 = f10;
                                p020ai.u uVar2 = (p020ai.u) linkedList.poll();
                                arrayList2 = arrayListV0;
                                int iIntValue2 = ((Number) uVar2.f29119a).intValue();
                                str2 = (String) uVar2.f29120b;
                                viewDataBinding5 = (ViewDataBinding) uVar2.f29121c;
                                eVar2 = arrayMap7.get(Integer.valueOf(iIntValue2));
                                if (eVar2 != null) {
                                    eVar2.f47128f = duration3;
                                    Unit unit7 = Unit.f62964a;
                                }
                                if (eVar2 != null) {
                                    eVar2.f47129g = length2;
                                    Unit unit8 = Unit.f62964a;
                                }
                                if (eVar2 != null) {
                                    eVar2.l = numValueOf;
                                    Unit unit9 = Unit.f62964a;
                                }
                                if (eVar2 != null) {
                                    Unit unit10 = Unit.f62964a;
                                }
                                Integer num8 = numValueOf;
                                if (Gj.A.k0(str2).toString().length() == 1) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                if (arrayMap != null) {
                                    if (eVar2 != null) {
                                        numValueOf3 = Integer.valueOf(eVar2.f47126d);
                                    } else {
                                        numValueOf3 = null;
                                    }
                                    eVar3 = arrayMap.get(numValueOf3);
                                } else {
                                    eVar3 = null;
                                }
                                boolean z35 = z16;
                                if (eVar2 != null) {
                                    numValueOf2 = Integer.valueOf(eVar2.f47126d);
                                } else {
                                    numValueOf2 = null;
                                }
                                LinkedHashMap linkedHashMap13 = linkedHashMap12;
                                viewDataBinding6 = (ViewDataBinding) linkedHashMap13.get(numValueOf2);
                                if ((zA6 || z35) && (z33 || zA4 || zA5)) {
                                    z17 = z34;
                                    z18 = zA4;
                                    f14 = f13;
                                    viewDataBinding7 = viewDataBinding6;
                                    eVar4 = eVar3;
                                    f15 = f11;
                                    if (z15) {
                                        linearLayout = ((AbstractC6214y9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) f14.f62969a, false, androidx.databinding.g.f30585b)).f73945X;
                                        linearLayout.addView(viewDataBinding5.f30564d);
                                        view5 = linearLayout;
                                        if (viewDataBinding7 != null) {
                                            linearLayout.addView(viewDataBinding7.f30564d);
                                            view5 = linearLayout;
                                        }
                                    } else {
                                        view5 = viewDataBinding5.f30564d;
                                    }
                                    kotlin.jvm.internal.l.d(view5);
                                    ((ViewGroup) f14.f62969a).addView(view5);
                                    int flexItemCount = r13.getFlexItemCount() - 1;
                                    if (eVar2 != null || (linkedHashMap5 = eVar2.f47135n) == null) {
                                        num3 = num7;
                                    } else {
                                        num3 = num7;
                                    }
                                    arrayListV0 = arrayList2;
                                } else {
                                    lVar.invoke(viewDataBinding6);
                                    z17 = z34;
                                    z18 = zA4;
                                    f14 = f13;
                                    viewDataBinding7 = viewDataBinding6;
                                    f15 = f11;
                                    eVar4 = eVar3;
                                    arrayListV0 = v0(str2, z17, (ViewGroup) f11.f62969a, i10, new C2263p5(this, 4), new p308oi.p(eVar2, i11) { // from class: com.apple.android.music.player.n

                                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                                        public final /* synthetic */ PlayerLyricsViewModel.e f47034b;

                                        @Override // p308oi.p
                                        public final Object invoke(Object obj, Object obj2) {
                                            LinkedHashMap linkedHashMap14;
                                            ViewDataBinding charBinding = (ViewDataBinding) obj;
                                            CharSequence charText = (CharSequence) obj2;
                                            kotlin.jvm.internal.l.g(charBinding, "charBinding");
                                            kotlin.jvm.internal.l.g(charText, "charText");
                                            int flexItemCount2 = this.f47033a.getFlexItemCount() - 1;
                                            PlayerLyricsViewModel.e eVar8 = this.f47034b;
                                            if (eVar8 != null && (linkedHashMap14 = eVar8.f47135n) != null) {
                                            }
                                            charText.toString();
                                            return Unit.f62964a;
                                        }
                                    });
                                    arrayListV0.size();
                                    if (eVar2 != null) {
                                        eVar2.f47131i = null;
                                        Unit unit11 = Unit.f62964a;
                                    }
                                    if (eVar2 != null) {
                                        eVar2.f47133k = arrayListV0;
                                        Unit unit12 = Unit.f62964a;
                                    }
                                    num3 = num7;
                                }
                                if (!z15 && viewDataBinding7 != null) {
                                    int flexItemCount2 = r13.getFlexItemCount() - 1;
                                    if (eVar4 != null && (linkedHashMap6 = eVar4.f47135n) != null) {
                                    }
                                }
                                boolean z36 = z18;
                                z34 = z17;
                                lVar = lVar;
                                zA4 = z36;
                                f10 = f14;
                                f11 = f15;
                                num7 = num3;
                                length2 = length2;
                                eVar6 = eVar6;
                                duration3 = duration3;
                                arrayMap7 = arrayMap7;
                                numValueOf = num8;
                                linkedHashMap12 = linkedHashMap13;
                                viewDataBinding3 = viewDataBinding3;
                            }
                            boolean z37 = zA4;
                            p308oi.l lVar2 = lVar;
                            boolean z38 = z34;
                            Integer num9 = numValueOf;
                            arrayList = arrayListV0;
                            arrayMap4 = arrayMap7;
                            int i25 = duration3;
                            int i26 = length2;
                            viewDataBinding4 = viewDataBinding3;
                            linkedHashMap = linkedHashMap12;
                            kotlin.jvm.internal.F f17 = f11;
                            f12 = f10;
                            eVar = eVar6;
                            num = num7;
                            if ((zA6 || z32) && (z33 || z37 || zA5)) {
                                view = null;
                                view2 = viewDataBinding4.f30564d;
                                if (z15) {
                                    z14 = false;
                                    LinearLayout linearLayout2 = ((AbstractC6214y9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) f12.f62969a, false, androidx.databinding.g.f30585b)).f73945X;
                                    linearLayout2.addView(view2);
                                    if (viewDataBinding8 != 0) {
                                        view4 = viewDataBinding8.f30564d;
                                    } else {
                                        view4 = view;
                                    }
                                    linearLayout2.addView(view4);
                                    view3 = linearLayout2;
                                } else {
                                    z14 = false;
                                    view3 = view2;
                                }
                                kotlin.jvm.internal.l.d(view3);
                                ((ViewGroup) f12.f62969a).addView(view3);
                                linkedHashMap3.put(viewDataBinding4, new C4175t0(num, Integer.valueOf(r13.getFlexItemCount() - 1)));
                                arrayListV1 = arrayList;
                            } else {
                                viewDataBinding8 = viewDataBinding8;
                                lVar2.invoke(viewDataBinding8);
                                linkedHashMap3 = linkedHashMap3;
                                str = str;
                                view = null;
                                arrayListV1 = v0(str, z38, (ViewGroup) f17.f62969a, i10, new S.Q(this, 3), new C0959b(i11, 1, r13, linkedHashMap3));
                                Unit unit13 = Unit.f62964a;
                                viewDataBinding4 = null;
                                z14 = false;
                            }
                            if (z15 || viewDataBinding8 == null) {
                                linkedHashMap4 = linkedHashMap11;
                            } else {
                                linkedHashMap4 = linkedHashMap11;
                                linkedHashMap4.put(viewDataBinding8, new C4175t0(num, Integer.valueOf(r13.getFlexItemCount() - 1)));
                            }
                            i16 = i26;
                            i17 = i25;
                            num2 = num9;
                        } else {
                            viewDataBinding2 = element;
                        }
                        fValueOf = null;
                        f10 = new kotlin.jvm.internal.F();
                        Resources resources3 = customTextViewW2.getResources();
                        kotlin.jvm.internal.l.f(resources3, "getResources(...)");
                        fO0 = a10.o0(resources3, i11);
                        if (fMeasureText2 <= fO0) {
                            ?? r15 = fullWidthAlphaGradientFlexboxLayout;
                            f10.f62969a = r15;
                            r13 = r15;
                        } else {
                            ?? r16 = fullWidthAlphaGradientFlexboxLayout;
                            f10.f62969a = r16;
                            r13 = r16;
                        }
                        final kotlin.jvm.internal.F f18 = new kotlin.jvm.internal.F();
                        f18.f62969a = f10.f62969a;
                        viewDataBinding3 = viewDataBinding2;
                        lVar = new p308oi.l() { // from class: com.apple.android.music.player.m
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r7v2, types: [T, android.widget.LinearLayout] */
                            @Override // p308oi.l
                            public final Object invoke(Object obj) {
                                ViewDataBinding viewDataBinding12 = (ViewDataBinding) obj;
                                if (z29) {
                                    A a11 = this;
                                    LinearLayout lyricsPronunciationVerticalContainer = ((AbstractC6214y9) androidx.databinding.g.d(a11.f45847n, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) f10.f62969a, true, androidx.databinding.g.f30585b)).f73945X;
                                    kotlin.jvm.internal.l.f(lyricsPronunciationVerticalContainer, "lyricsPronunciationVerticalContainer");
                                    AbstractC5944i9 abstractC5944i11 = (AbstractC5944i9) androidx.databinding.g.d(a11.f45847n, R.layout.lyrics_karaoke_non_breaking_span, lyricsPronunciationVerticalContainer, true, androidx.databinding.g.f30585b);
                                    abstractC5944i11.f72609X.setLayoutDirection(com.apple.android.music.utils.L0.a(sb4.toString()) ? 1 : 0);
                                    if (viewDataBinding12 != null) {
                                        lyricsPronunciationVerticalContainer.addView(viewDataBinding12.f30564d);
                                    }
                                    f18.f62969a = abstractC5944i11.f72609X;
                                }
                                return Unit.f62964a;
                            }
                        };
                        z15 = z29;
                        f11 = f18;
                        int i27 = this.f45832W;
                        this.f45832W = i27 + 1;
                        numValueOf = Integer.valueOf(i27);
                        arrayListV0 = null;
                        while (!linkedList.isEmpty()) {
                            f13 = f10;
                            p020ai.u uVar3 = (p020ai.u) linkedList.poll();
                            arrayList2 = arrayListV0;
                            int iIntValue3 = ((Number) uVar3.f29119a).intValue();
                            str2 = (String) uVar3.f29120b;
                            viewDataBinding5 = (ViewDataBinding) uVar3.f29121c;
                            eVar2 = arrayMap7.get(Integer.valueOf(iIntValue3));
                            if (eVar2 != null) {
                                eVar2.f47128f = duration3;
                                Unit unit14 = Unit.f62964a;
                            }
                            if (eVar2 != null) {
                                eVar2.f47129g = length2;
                                Unit unit15 = Unit.f62964a;
                            }
                            if (eVar2 != null) {
                                eVar2.l = numValueOf;
                                Unit unit16 = Unit.f62964a;
                            }
                            if (eVar2 != null) {
                                Unit unit17 = Unit.f62964a;
                            }
                            Integer num10 = numValueOf;
                            if (Gj.A.k0(str2).toString().length() == 1) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (arrayMap != null) {
                                if (eVar2 != null) {
                                    numValueOf3 = Integer.valueOf(eVar2.f47126d);
                                } else {
                                    numValueOf3 = null;
                                }
                                eVar3 = arrayMap.get(numValueOf3);
                            } else {
                                eVar3 = null;
                            }
                            boolean z39 = z16;
                            if (eVar2 != null) {
                                numValueOf2 = Integer.valueOf(eVar2.f47126d);
                            } else {
                                numValueOf2 = null;
                            }
                            LinkedHashMap linkedHashMap14 = linkedHashMap12;
                            viewDataBinding6 = (ViewDataBinding) linkedHashMap14.get(numValueOf2);
                            if (zA6) {
                                z17 = z34;
                                z18 = zA4;
                                f14 = f13;
                                viewDataBinding7 = viewDataBinding6;
                                eVar4 = eVar3;
                                f15 = f11;
                                if (z15) {
                                    linearLayout = ((AbstractC6214y9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) f14.f62969a, false, androidx.databinding.g.f30585b)).f73945X;
                                    linearLayout.addView(viewDataBinding5.f30564d);
                                    view5 = linearLayout;
                                    if (viewDataBinding7 != null) {
                                        linearLayout.addView(viewDataBinding7.f30564d);
                                        view5 = linearLayout;
                                    }
                                } else {
                                    view5 = viewDataBinding5.f30564d;
                                }
                                kotlin.jvm.internal.l.d(view5);
                                ((ViewGroup) f14.f62969a).addView(view5);
                                int flexItemCount3 = r13.getFlexItemCount() - 1;
                                if (eVar2 != null) {
                                    num3 = num7;
                                } else {
                                    num3 = num7;
                                }
                                arrayListV0 = arrayList2;
                            } else {
                                z17 = z34;
                                z18 = zA4;
                                f14 = f13;
                                viewDataBinding7 = viewDataBinding6;
                                eVar4 = eVar3;
                                f15 = f11;
                                if (z15) {
                                    linearLayout = ((AbstractC6214y9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) f14.f62969a, false, androidx.databinding.g.f30585b)).f73945X;
                                    linearLayout.addView(viewDataBinding5.f30564d);
                                    view5 = linearLayout;
                                    if (viewDataBinding7 != null) {
                                        linearLayout.addView(viewDataBinding7.f30564d);
                                        view5 = linearLayout;
                                    }
                                } else {
                                    view5 = viewDataBinding5.f30564d;
                                }
                                kotlin.jvm.internal.l.d(view5);
                                ((ViewGroup) f14.f62969a).addView(view5);
                                int flexItemCount4 = r13.getFlexItemCount() - 1;
                                if (eVar2 != null) {
                                    num3 = num7;
                                } else {
                                    num3 = num7;
                                }
                                arrayListV0 = arrayList2;
                            }
                            if (!z15) {
                            }
                            boolean z310 = z18;
                            z34 = z17;
                            lVar = lVar;
                            zA4 = z310;
                            f10 = f14;
                            f11 = f15;
                            num7 = num3;
                            length2 = length2;
                            eVar6 = eVar6;
                            duration3 = duration3;
                            arrayMap7 = arrayMap7;
                            numValueOf = num10;
                            linkedHashMap12 = linkedHashMap14;
                            viewDataBinding3 = viewDataBinding3;
                        }
                        boolean z311 = zA4;
                        p308oi.l lVar3 = lVar;
                        boolean z312 = z34;
                        Integer num11 = numValueOf;
                        arrayList = arrayListV0;
                        arrayMap4 = arrayMap7;
                        int i28 = duration3;
                        int i29 = length2;
                        viewDataBinding4 = viewDataBinding3;
                        linkedHashMap = linkedHashMap12;
                        kotlin.jvm.internal.F f19 = f11;
                        f12 = f10;
                        eVar = eVar6;
                        num = num7;
                        if (zA6) {
                            view = null;
                            view2 = viewDataBinding4.f30564d;
                            if (z15) {
                                z14 = false;
                                LinearLayout linearLayout3 = ((AbstractC6214y9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) f12.f62969a, false, androidx.databinding.g.f30585b)).f73945X;
                                linearLayout3.addView(view2);
                                if (viewDataBinding8 != 0) {
                                    view4 = viewDataBinding8.f30564d;
                                } else {
                                    view4 = view;
                                }
                                linearLayout3.addView(view4);
                                view3 = linearLayout3;
                            } else {
                                z14 = false;
                                view3 = view2;
                            }
                            kotlin.jvm.internal.l.d(view3);
                            ((ViewGroup) f12.f62969a).addView(view3);
                            linkedHashMap3.put(viewDataBinding4, new C4175t0(num, Integer.valueOf(r13.getFlexItemCount() - 1)));
                            arrayListV1 = arrayList;
                        } else {
                            view = null;
                            view2 = viewDataBinding4.f30564d;
                            if (z15) {
                                z14 = false;
                                LinearLayout linearLayout4 = ((AbstractC6214y9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_pronunciation_vertical_group, (ViewGroup) f12.f62969a, false, androidx.databinding.g.f30585b)).f73945X;
                                linearLayout4.addView(view2);
                                if (viewDataBinding8 != 0) {
                                    view4 = viewDataBinding8.f30564d;
                                } else {
                                    view4 = view;
                                }
                                linearLayout4.addView(view4);
                                view3 = linearLayout4;
                            } else {
                                z14 = false;
                                view3 = view2;
                            }
                            kotlin.jvm.internal.l.d(view3);
                            ((ViewGroup) f12.f62969a).addView(view3);
                            linkedHashMap3.put(viewDataBinding4, new C4175t0(num, Integer.valueOf(r13.getFlexItemCount() - 1)));
                            arrayListV1 = arrayList;
                        }
                        if (z15) {
                            linkedHashMap4 = linkedHashMap11;
                        } else {
                            linkedHashMap4 = linkedHashMap11;
                        }
                        i16 = i29;
                        i17 = i28;
                        num2 = num11;
                    }
                    if (viewDataBinding4 != null) {
                        CustomTextView customTextViewW3 = w0(viewDataBinding4);
                        customTextViewW3.setTextFuture(p430v2.b.a(str, new v2.b.a(customTextViewW3.getTextMetricsParams())));
                    }
                    LyricsWord.LyricsWordNative lyricsWordNative5 = lyricsWordNative;
                    int lineId2 = lyricsWordNative5.getLyricsLine().get().getLineId();
                    String string4 = Gj.A.k0(str).toString();
                    int begin2 = lyricsWordNative5.getBegin();
                    int duration4 = lyricsWordNative5.getDuration();
                    if (viewDataBinding4 instanceof G9) {
                        r25 = (G9) viewDataBinding4;
                    } else {
                        r25 = view;
                    }
                    if (viewDataBinding4 instanceof E9) {
                        r26 = (E9) viewDataBinding4;
                    } else {
                        r26 = view;
                    }
                    eVar5 = new PlayerLyricsViewModel.e(lineId2, wordId, string4, begin2, duration4, i17, i16, z20, r25, r26);
                    if (arrayListV1 != null) {
                        eVar5.f47133k = arrayListV1;
                    }
                    if (num2 != null) {
                        eVar5.l = num2;
                        eVar5.f47134m = true;
                    }
                    eVar5.f47135n.putAll(linkedHashMap3);
                    arrayMap2 = arrayMap4;
                    arrayMap2.put(Integer.valueOf(wordId), eVar5);
                    if (z15) {
                        eVar.f47135n.putAll(linkedHashMap4);
                    }
                    Unit unit18 = Unit.f62964a;
                } else {
                    arrayMap2 = arrayMap6;
                    linkedList = linkedList2;
                    linkedHashMap = linkedHashMap7;
                    i14 = size;
                    i15 = i12;
                    num = num6;
                    z14 = false;
                    C0993k.e();
                }
                i19 = i15 + 1;
                a10 = this;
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
        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap8 = arrayMap6;
        Set<Map.Entry<Integer, PlayerLyricsViewModel.e>> setEntrySet = arrayMap8.entrySet();
        kotlin.jvm.internal.l.f(setEntrySet, "<get-entries>(...)");
        p042bi.v.j0(setEntrySet, null, null, null, null, 63);
        return arrayMap8;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        com.apple.android.music.ttml.j jVar = this.f45849p;
        if (jVar != null) {
            return jVar.b() + 1 + (this.f45815F != -1 ? 1 : 0);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final long e(int i10) {
        com.apple.android.music.ttml.j jVar = this.f45849p;
        if (jVar == null) {
            return i10;
        }
        int iF = f(i10);
        if (iF == 1) {
            return 2131363495L;
        }
        if (iF != 3) {
            return 2131363489L;
        }
        return jVar.a(F(i10, true)).get().getLineId();
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0212  */
    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList e0(Integer num, FullWidthAlphaGradientFlexboxLayout.a[] aVarArr, PlayerLyricsViewModel.e eVar, List list, FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, boolean z10, final boolean z11, boolean z12, int i10) {
        CustomTextView customTextView;
        ViewDataBinding viewDataBindingO;
        int[] iArr;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout2;
        float f10;
        boolean z13;
        int i11;
        final A a10 = this;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout3 = fullWidthAlphaGradientFlexboxLayout;
        int i12 = 2;
        ArrayList arrayList = new ArrayList();
        int length = aVarArr.length;
        int i13 = 0;
        while (i13 < length) {
            final FullWidthAlphaGradientFlexboxLayout.a aVar = aVarArr[i13];
            int i14 = aVar.f42331c;
            if (num != null && i14 == num.intValue()) {
                ViewDataBinding viewDataBinding = (ViewDataBinding) p042bi.v.d0(list);
                ViewDataBinding viewDataBinding2 = (ViewDataBinding) p042bi.v.l0(list);
                if (z11) {
                    if (viewDataBinding2 instanceof G9) {
                        customTextView = ((G9) viewDataBinding2).f70014X;
                    } else if (viewDataBinding2 instanceof E9) {
                        customTextView = ((E9) viewDataBinding2).f69869X;
                    } else if (viewDataBinding2 instanceof K9) {
                        customTextView = ((K9) viewDataBinding2).f70346X;
                    } else {
                        kotlin.jvm.internal.l.e(viewDataBinding2, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordPronunciationBgBinding");
                        customTextView = ((I9) viewDataBinding2).f70160X;
                    }
                } else if (viewDataBinding instanceof G9) {
                    customTextView = ((G9) viewDataBinding).f70014X;
                } else if (viewDataBinding instanceof E9) {
                    customTextView = ((E9) viewDataBinding).f69869X;
                } else if (viewDataBinding instanceof K9) {
                    customTextView = ((K9) viewDataBinding).f70346X;
                } else {
                    kotlin.jvm.internal.l.e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordPronunciationBgBinding");
                    customTextView = ((I9) viewDataBinding).f70160X;
                }
                kotlin.jvm.internal.l.d(customTextView);
                Iterator it = list.iterator();
                int width = 0;
                while (it.hasNext()) {
                    width += ((ViewDataBinding) it.next()).f30564d.getWidth();
                }
                kotlin.Pair pairZ = com.apple.android.music.utils.i1.z(customTextView, fullWidthAlphaGradientFlexboxLayout3);
                int iIntValue = ((Number) pairZ.component1()).intValue();
                ((Number) pairZ.component2()).intValue();
                float scaleX = iIntValue / fullWidthAlphaGradientFlexboxLayout3.getScaleX();
                if (z11) {
                    scaleX += width;
                }
                float fMax = Math.max(fullWidthAlphaGradientFlexboxLayout3.getWidth(), fullWidthAlphaGradientFlexboxLayout3.getMeasuredWidth());
                float f11 = scaleX / fMax;
                fullWidthAlphaGradientFlexboxLayout3.getScaleX();
                final kotlin.jvm.internal.C c10 = new kotlin.jvm.internal.C();
                c10.f62966a = width / fMax;
                float fMax2 = !z11 ? Math.max(aVar.f42337i, f11) : Math.min(aVar.f42337i, f11);
                c10.f62966a -= !z11 ? fMax2 - f11 : f11 - fMax2;
                final float f12 = a10.f45837b0 / fMax;
                Object parent = customTextView.getParent();
                while (true) {
                    if (!(parent instanceof View)) {
                        viewDataBindingO = null;
                        break;
                    }
                    View view = (View) parent;
                    DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.g.f30584a;
                    viewDataBindingO = ViewDataBinding.o(view);
                    if (viewDataBindingO instanceof AbstractC6214y9) {
                        break;
                    }
                    parent = view.getParent();
                }
                AbstractC6214y9 abstractC6214y9 = (AbstractC6214y9) viewDataBindingO;
                float fD0 = c10.f62966a + d0(f12, fullWidthAlphaGradientFlexboxLayout3, aVar, eVar, viewDataBinding2, abstractC6214y9 != null && width < abstractC6214y9.f73945X.getWidth());
                c10.f62966a = fD0;
                if (fD0 <= 0.0f) {
                    fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
                    i11 = i12;
                } else {
                    if (z12) {
                        iArr = z11 ? a10.f45836a0 : a10.f45835Z;
                    } else {
                        iArr = z11 ? a10.f45827R : a10.f45826Q;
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
                    final A a11 = a10;
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.u
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator animation) {
                            float[] fArrM0;
                            kotlin.jvm.internal.l.g(animation, "animation");
                            kotlin.jvm.internal.C c11 = c10;
                            boolean z14 = z11;
                            float f14 = f13;
                            float animatedFraction = !z14 ? (animation.getAnimatedFraction() * c11.f62966a) + f14 : f14 - (animation.getAnimatedFraction() * c11.f62966a);
                            A a12 = a11;
                            if (animatedFraction == 0.0f) {
                                a12.getClass();
                                fArrM0 = A.n0(z14);
                            } else if (animatedFraction == 1.0f) {
                                a12.getClass();
                                fArrM0 = A.l0(z14);
                            } else {
                                a12.getClass();
                                fArrM0 = A.m0(animatedFraction, f12, z14);
                            }
                            aVar.b(iArr2, fArrM0, Float.valueOf(animatedFraction));
                        }
                    });
                    arrayList.add(valueAnimatorOfFloat);
                    C4175t0 c4175t0 = (C4175t0) eVar.f47135n.get(viewDataBinding2);
                    if (c4175t0 != null) {
                        int iIntValue2 = ((Number) c4175t0.f51435a).intValue();
                        fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
                        View childAt = fullWidthAlphaGradientFlexboxLayout2.getChildAt(iIntValue2);
                        f10 = f13;
                        if (iIntValue2 == aVar.f42332d) {
                            ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                            if (viewGroup == null || r0(viewGroup, w0(viewDataBinding2))) {
                                z13 = true;
                            }
                        }
                        if (z10 || !z13) {
                            i11 = 2;
                            a10 = this;
                        } else {
                            float f14 = !z11 ? f10 + c10.f62966a : f10 - c10.f62966a;
                            float f15 = !z11 ? (f12 * 1.0f) + 1 : -(f12 * 1.0f);
                            N7.d dVar = new N7.d("KARAOKE_SPLIT_ON_CHARS_LANGUAGES_RUSH_GRADIENT_TAG");
                            dVar.setFloatValues(f14, f15);
                            dVar.setStartDelay(j10);
                            dVar.setDuration(500L);
                            dVar.setInterpolator(new LinearInterpolator());
                            a10 = this;
                            i11 = 2;
                            dVar.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.v
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator animation) {
                                    kotlin.jvm.internal.l.g(animation, "animation");
                                    Object animatedValue = animation.getAnimatedValue();
                                    kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                    Float f16 = (Float) animatedValue;
                                    float fFloatValue = f16.floatValue();
                                    this.f47096a.getClass();
                                    aVar.b(iArr2, A.m0(fFloatValue, f12, z11), f16);
                                }
                            });
                            arrayList.add(dVar);
                        }
                    } else {
                        fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout;
                        f10 = f13;
                    }
                    z13 = false;
                    if (z10) {
                        i11 = 2;
                        a10 = this;
                    } else {
                        i11 = 2;
                        a10 = this;
                    }
                }
            } else {
                fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout3;
                i11 = i12;
                if (!z10) {
                    aVar.b(!z12 ? a10.f45824O : a10.f45833X, null, Float.valueOf(z11 ? -1.0f : 2.0f));
                }
            }
            i13++;
            fullWidthAlphaGradientFlexboxLayout3 = fullWidthAlphaGradientFlexboxLayout2;
            i12 = i11;
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int i10) {
        com.apple.android.music.ttml.j jVar = this.f45849p;
        if (jVar == null) {
            return -1;
        }
        int i11 = this.f45815F;
        if (i11 == -1) {
            return i10 < jVar.b() ? 3 : 1;
        }
        if (i10 < i11) {
            return 3;
        }
        if (i10 == i11) {
            return 2;
        }
        return i10 <= jVar.b() ? 3 : 1;
    }

    public final boolean g0() {
        return this.f45839d0 != null;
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
    public final void j0(com.apple.android.music.player.A.a r44, int r45) {
        /*
            Method dump skipped, instruction units count: 2694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.player.A.j0(com.apple.android.music.player.A$a, int):void");
    }

    public final int k0(int i10) {
        SparseArray<PlayerLyricsViewModel.a> sparseArray = this.f45839d0;
        if (sparseArray != null) {
            if (i10 < 0) {
                i10 = 0;
            }
            int size = sparseArray.size() - 1;
            if (i10 > size) {
                i10 = size;
            }
            PlayerLyricsViewModel.a aVar = sparseArray.get(i10);
            if (aVar != null) {
                return aVar.f47119c;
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
    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(RecyclerView.D d10, int i10) {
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
        final A a10;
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
        com.apple.android.music.library3.V v9;
        boolean z27;
        int[] iArr11;
        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap;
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
        int iH0;
        boolean z31;
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout7;
        int i17;
        boolean z32;
        int i18;
        C4175t0 c4175t0;
        Integer num;
        Integer num2;
        int[] iArr20;
        Q9.o oVar;
        C4175t0 c4175t1;
        int i19;
        A a11;
        int[] iArr21;
        PlayerLyricsViewModel.e eVarValueAt;
        List<? extends ViewDataBinding> listI0;
        boolean z33;
        PlayerLyricsViewModel.e eVar;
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
        ArrayMap arrayMapB0;
        A a12;
        int i21;
        A a13;
        LyricsLine.LyricsLineNative lyricsLineNative2;
        ?? r10;
        ArrayMap arrayMapB1;
        A a14;
        int i22;
        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap2;
        Collection<PlayerLyricsViewModel.e> collectionValues;
        Collection<PlayerLyricsViewModel.e> collectionValues2;
        View viewFindViewById;
        boolean z36;
        LyricsWordVector backgroundWords;
        LyricsLine.LyricsLineNative lyricsLineNative3;
        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap3;
        Collection<PlayerLyricsViewModel.e> collectionValues3;
        Collection<PlayerLyricsViewModel.e> collectionValues4;
        View viewFindViewById2;
        int i23;
        int i24;
        int i25;
        float f11;
        float f12;
        LyricsLine.LyricsLinePtr lyricsLinePtrA;
        LyricsLine.LyricsLinePtr lyricsLinePtrA2;
        A a15 = this;
        a aVar = (a) d10;
        int iF = a15.f(i10);
        ViewDataBinding viewDataBinding3 = aVar.f46962u;
        if (iF == 1) {
            kotlin.jvm.internal.l.e(viewDataBinding3, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineWritersCreditsBinding");
            AbstractC6146u9 abstractC6146u9 = (AbstractC6146u9) viewDataBinding3;
            abstractC6146u9.o0(a15.f45820K);
            SongInfo.SongInfoPtr songInfoPtr2 = a15.f45848o;
            if (songInfoPtr2 != null && (songInfoNative2 = songInfoPtr2.get()) != null) {
                z10 = true;
                z11 = songInfoNative2.isTranslationAutomaticallyCreated();
                songInfoPtr = a15.f45848o;
                if (songInfoPtr == null && (songInfoNative = songInfoPtr.get()) != null && songInfoNative.isPronunciationAutomaticallyCreated() == z10) {
                    z12 = z10;
                } else {
                    z12 = false;
                }
                if (z11 || z12) {
                    View view = abstractC6146u9.f30564d;
                    Context context = view.getContext();
                    if (!z11 && z12) {
                        i11 = R.string.lyrics_auto_translation_pronunciation;
                    } else if (z11) {
                        i11 = R.string.lyrics_auto_translation;
                    } else {
                        i11 = R.string.lyrics_auto_pronunciation;
                    }
                    abstractC6146u9.p0(context.getString(i11));
                    abstractC6146u9.q0(view.getContext().getDrawable(R.drawable.ic_sparkles));
                }
                aVar.f46963v = String.valueOf(a15.f45820K);
                aVar.f45873z = null;
                aVar.w = null;
                aVar.f46964x = null;
                aVar.f45859A = null;
                Unit unit = Unit.f62964a;
                return;
            }
            z10 = true;
            songInfoPtr = a15.f45848o;
            if (songInfoPtr == null) {
                z12 = false;
            } else {
                z12 = false;
            }
            if (z11) {
                View view2 = abstractC6146u9.f30564d;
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
                abstractC6146u9.p0(context2.getString(i11));
                abstractC6146u9.q0(view2.getContext().getDrawable(R.drawable.ic_sparkles));
            } else {
                View view3 = abstractC6146u9.f30564d;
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
                abstractC6146u9.p0(context3.getString(i11));
                abstractC6146u9.q0(view3.getContext().getDrawable(R.drawable.ic_sparkles));
            }
            aVar.f46963v = String.valueOf(a15.f45820K);
            aVar.f45873z = null;
            aVar.w = null;
            aVar.f46964x = null;
            aVar.f45859A = null;
            Unit unit2 = Unit.f62964a;
            return;
        }
        if (iF != 3) {
            aVar.f46963v = null;
            aVar.f45873z = null;
            aVar.w = null;
            aVar.f46964x = null;
            aVar.f45859A = null;
            com.apple.android.music.ttml.j jVar = a15.f45849p;
            LyricsLine.LyricsLineNative lyricsLineNative4 = (jVar == null || (lyricsLinePtrA2 = jVar.a(0)) == null) ? null : lyricsLinePtrA2.get();
            boolean zA = com.apple.android.music.utils.L0.a(lyricsLineNative4 != null ? lyricsLineNative4.getHtmlLineText() : null);
            kotlin.jvm.internal.l.e(viewDataBinding3, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineInstrumentalBinding");
            AbstractC6011m9 abstractC6011m9 = (AbstractC6011m9) viewDataBinding3;
            boolean zN = p042bi.n.N(new Integer[]{1, 5}, Integer.valueOf(a15.k0(i10)));
            ImageView dot1 = abstractC6011m9.f72959X;
            kotlin.jvm.internal.l.f(dot1, "dot1");
            ViewGroup.LayoutParams layoutParams = dot1.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            bVar.f30200E = (zA ? !zN : zN) ? 0.0f : 1.0f;
            dot1.setLayoutParams(bVar);
            ImageView dot3 = abstractC6011m9.f72961Z;
            kotlin.jvm.internal.l.f(dot3, "dot3");
            ViewGroup.LayoutParams layoutParams2 = dot3.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.b bVar2 = (ConstraintLayout.b) layoutParams2;
            bVar2.f30200E = (zA ? !zN : zN) ? 0.0f : 1.0f;
            dot3.setLayoutParams(bVar2);
            a15.Y(abstractC6011m9, zA, zN);
            Unit unit3 = Unit.f62964a;
            return;
        }
        int iF2 = a15.F(i10, true);
        com.apple.android.music.ttml.j jVar2 = a15.f45849p;
        LyricsLine.LyricsLineNative lyricsLineNative5 = (jVar2 == null || (lyricsLinePtrA = jVar2.a(iF2)) == null) ? null : lyricsLinePtrA.get();
        kotlin.jvm.internal.l.e(viewDataBinding3, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
        AbstractC6045o9 abstractC6045o9 = (AbstractC6045o9) viewDataBinding3;
        if (lyricsLineNative5 == null) {
            Objects.toString(a15.f45849p);
            Objects.toString(lyricsLineNative5);
            return;
        }
        String htmlTranslationLineText = lyricsLineNative5.getHtmlTranslationLineText();
        String htmlTranslatedBackgroundVocalsLineText = lyricsLineNative5.getHtmlTranslatedBackgroundVocalsLineText();
        if (a15.C()) {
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
        boolean z37 = (kotlin.jvm.internal.l.c(htmlPronunciationLineText, aVar.f46963v) && kotlin.jvm.internal.l.c(htmlTranslationLineText, aVar.w) && kotlin.jvm.internal.l.c(htmlLineText, aVar.f46964x)) ? false : true;
        aVar.f46963v = htmlPronunciationLineText;
        aVar.f45873z = htmlPronunciationBackgroundVocalsLineText;
        aVar.w = htmlTranslationLineText;
        aVar.f46964x = htmlLineText;
        aVar.f45859A = str6;
        int lineId = lyricsLineNative5.getLineId();
        boolean zA2 = com.apple.android.music.utils.L0.a(htmlPronunciationLineText);
        boolean zA3 = com.apple.android.music.utils.L0.a(htmlPronunciationBackgroundVocalsLineText);
        boolean zQ = Gj.A.Q(htmlPronunciationBackgroundVocalsLineText);
        boolean z38 = !zQ;
        if (a15.f46958d) {
            kotlin.jvm.internal.l.d(htmlTranslationLineText);
            if (Gj.A.Q(htmlTranslationLineText)) {
                viewDataBinding = viewDataBinding3;
                lyricsLineNative = lyricsLineNative5;
            } else {
                viewDataBinding = viewDataBinding3;
                Locale locale = Locale.ROOT;
                lyricsLineNative = lyricsLineNative5;
                String lowerCase = htmlPronunciationLineText.toLowerCase(locale);
                kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
                String lowerCase2 = htmlTranslationLineText.toLowerCase(locale);
                kotlin.jvm.internal.l.f(lowerCase2, "toLowerCase(...)");
                z13 = lowerCase.equals(lowerCase2) ? false : true;
            }
        } else {
            viewDataBinding = viewDataBinding3;
            lyricsLineNative = lyricsLineNative5;
        }
        if (a15.f46958d) {
            kotlin.jvm.internal.l.d(htmlTranslatedBackgroundVocalsLineText);
            if (Gj.A.Q(htmlTranslatedBackgroundVocalsLineText)) {
                str = htmlTranslationLineText;
            } else {
                Locale locale2 = Locale.ROOT;
                str = htmlTranslationLineText;
                String lowerCase3 = htmlPronunciationBackgroundVocalsLineText.toLowerCase(locale2);
                kotlin.jvm.internal.l.f(lowerCase3, "toLowerCase(...)");
                String lowerCase4 = htmlTranslatedBackgroundVocalsLineText.toLowerCase(locale2);
                kotlin.jvm.internal.l.f(lowerCase4, "toLowerCase(...)");
                z14 = lowerCase3.equals(lowerCase4) ? false : true;
            }
        } else {
            str = htmlTranslationLineText;
        }
        if (!a15.f46959e || Gj.A.Q(htmlLineText)) {
            z15 = false;
        } else {
            Locale locale3 = Locale.ROOT;
            String lowerCase5 = htmlPronunciationLineText.toLowerCase(locale3);
            kotlin.jvm.internal.l.f(lowerCase5, "toLowerCase(...)");
            String lowerCase6 = htmlLineText.toLowerCase(locale3);
            kotlin.jvm.internal.l.f(lowerCase6, "toLowerCase(...)");
            if (lowerCase5.equals(lowerCase6)) {
                z15 = false;
            } else {
                z15 = true;
            }
        }
        if (!a15.f46959e || Gj.A.Q(str6)) {
            z16 = false;
        } else {
            Locale locale4 = Locale.ROOT;
            String lowerCase7 = htmlPronunciationBackgroundVocalsLineText.toLowerCase(locale4);
            kotlin.jvm.internal.l.f(lowerCase7, "toLowerCase(...)");
            String lowerCase8 = str6.toLowerCase(locale4);
            kotlin.jvm.internal.l.f(lowerCase8, "toLowerCase(...)");
            if (lowerCase7.equals(lowerCase8)) {
                z16 = false;
            } else {
                z16 = true;
            }
        }
        boolean zA4 = com.apple.android.music.utils.L0.a(htmlLineText);
        boolean zA5 = com.apple.android.music.utils.L0.a(str6);
        if (!zQ) {
            a15.f45850q.add(Integer.valueOf(lineId));
        }
        String str7 = "bgLineFlexbox";
        float f13 = a15.f45812C;
        FullWidthAlphaGradientFlexboxLayout karaokeLineFlexbox = abstractC6045o9.f73129Y;
        boolean z39 = zA4;
        boolean z40 = z16;
        FullWidthAlphaGradientFlexboxLayout bgLineFlexbox = abstractC6045o9.f73128X;
        if (!z37) {
            f13 = f13;
            boolean z41 = karaokeLineFlexbox.getScaleX() == f13 || aVar.f45862D;
            if (a15.p0(lineId) && z41) {
                ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap4 = aVar.f45865G;
                int size2 = (arrayMap4 != null ? arrayMap4.size() : 0) - 1;
                if (size2 >= 0) {
                    int i26 = 0;
                    while (true) {
                        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap5 = aVar.f45865G;
                        PlayerLyricsViewModel.e eVarValueAt2 = arrayMap5 != null ? arrayMap5.valueAt(i26) : null;
                        if (eVarValueAt2 != null) {
                            eVarValueAt2.a();
                        }
                        if (eVarValueAt2 != null && (animator2 = eVarValueAt2.f47136o) != null) {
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
            String str8 = aVar.f45873z;
            if (str8 != null && !Gj.A.Q(str8)) {
                boolean z42 = karaokeLineFlexbox.getScaleX() == f13 || aVar.f45863E;
                if (a15.p0(lineId) && z42) {
                    ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap6 = aVar.f45866H;
                    int size3 = (arrayMap6 != null ? arrayMap6.size() : 0) - 1;
                    if (size3 >= 0) {
                        int i27 = 0;
                        while (true) {
                            ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap7 = aVar.f45866H;
                            PlayerLyricsViewModel.e eVarValueAt3 = arrayMap7 != null ? arrayMap7.valueAt(i27) : null;
                            if (eVarValueAt3 != null) {
                                eVarValueAt3.a();
                            }
                            if (eVarValueAt3 != null && (animator = eVarValueAt3.f47136o) != null) {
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
            kotlin.jvm.internal.l.f(karaokeLineFlexbox, "karaokeLineFlexbox");
            if (!karaokeLineFlexbox.isLaidOut() || karaokeLineFlexbox.isLayoutRequested()) {
                karaokeLineFlexbox.addOnLayoutChangeListener(new I(a15, abstractC6045o9, zA2, lineId));
            } else {
                U(a15, karaokeLineFlexbox, zA2);
                T(a15, lineId, abstractC6045o9);
            }
            kotlin.jvm.internal.l.f(bgLineFlexbox, "bgLineFlexbox");
            if (!bgLineFlexbox.isLaidOut() || bgLineFlexbox.isLayoutRequested()) {
                bgLineFlexbox.addOnLayoutChangeListener(new J(a15, abstractC6045o9, zA3, z38));
            } else {
                U(a15, bgLineFlexbox, zA3);
            }
            str7 = "bgLineFlexbox";
        }
        boolean zQ0 = q0();
        TreeSet<Integer> treeSet2 = a15.f45851r;
        TreeSet<Integer> treeSet3 = a15.f45852s;
        if (zQ0) {
            abstractC6045o9.p0(Boolean.valueOf(treeSet2.contains(Integer.valueOf(lineId))));
        } else if (aVar.f45860B != null) {
            aVar.f45864F = new RunnableC3974x(abstractC6045o9, aVar.f45862D, lineId);
        } else {
            abstractC6045o9.p0(Boolean.valueOf(treeSet3.contains(Integer.valueOf(lineId)) && ((karaokeLineFlexbox.getScaleX() > f13 ? 1 : (karaokeLineFlexbox.getScaleX() == f13 ? 0 : -1)) == 0)));
        }
        if (z37) {
            karaokeLineFlexbox.setFlexDirection(zA2 ? 1 : 0);
            bgLineFlexbox.setFlexDirection(zA3 ? 1 : 0);
            C3941k c3941k = new C3941k();
            SparseArray<PlayerLyricsViewModel.a> sparseArray3 = a15.f45839d0;
            if (sparseArray3 != null) {
                PlayerLyricsViewModel.a aVar2 = sparseArray3.get(lyricsLineNative.getLineId());
                int i28 = aVar2.f47119c;
                if (i28 == 1) {
                    if (zA2 == zA3) {
                        i24 = 0;
                    } else {
                        i24 = 1;
                    }
                    i25 = 0;
                } else if (i28 != 6) {
                    if (zA2 == zA3) {
                        i24 = 0;
                    } else {
                        i24 = 1;
                    }
                    i25 = 0;
                } else {
                    i24 = zA2 == zA3 ? 1 : 0;
                    i25 = 1;
                }
                LyricsAgent.LyricsAgentNative.b bVar3 = LyricsAgent.LyricsAgentNative.b.Person;
                LyricsAgent.LyricsAgentNative.b bVar4 = aVar2.f47118b;
                boolean z43 = bVar4 != bVar3;
                boolean z44 = bVar4 == bVar3 && a15.f45840e0 > 1;
                karaokeLineFlexbox.setJustifyContent(i25);
                View view4 = abstractC6045o9.f30564d;
                if (z43 || z44) {
                    Resources resources = view4.getResources();
                    ThreadLocal<TypedValue> threadLocal = p253m2.g.f65057a;
                    f11 = resources.getFloat(R.dimen.lyrics_karaoke_duet_line_width_percent);
                } else {
                    f11 = 1.0f;
                }
                c3941k.invoke(karaokeLineFlexbox, Float.valueOf(f11), Integer.valueOf(i25), Boolean.valueOf(zA2));
                bgLineFlexbox.setJustifyContent(i24);
                if (z43 || z44) {
                    Resources resources2 = view4.getResources();
                    ThreadLocal<TypedValue> threadLocal2 = p253m2.g.f65057a;
                    f12 = resources2.getFloat(R.dimen.lyrics_karaoke_duet_line_width_percent);
                } else {
                    f12 = 1.0f;
                }
                c3941k.invoke(bgLineFlexbox, Float.valueOf(f12), Integer.valueOf(i24), Boolean.valueOf(zA3));
                i23 = aVar2.f47119c;
            } else {
                abstractC6045o9 = abstractC6045o9;
                treeSet2 = treeSet2;
                karaokeLineFlexbox.setJustifyContent(0);
                c3941k.invoke(karaokeLineFlexbox, Float.valueOf(1.0f), 0, Boolean.valueOf(zA2));
                int i29 = zA2 == zA3 ? 0 : 1;
                bgLineFlexbox.setJustifyContent(i29);
                c3941k.invoke(bgLineFlexbox, Float.valueOf(1.0f), Integer.valueOf(i29), Boolean.valueOf(zA3));
                i23 = 5;
            }
            i12 = i23;
        } else {
            abstractC6045o9 = abstractC6045o9;
            lineId = lineId;
            treeSet3 = treeSet3;
            treeSet2 = treeSet2;
            str6 = str6;
            i12 = 5;
        }
        ConsumableEventObserver<PlayerLyricsViewModel.e> consumableEventObserver = aVar.f45869K;
        androidx.lifecycle.H<com.apple.android.music.player.viewmodel.a<PlayerLyricsViewModel.e>> h3 = a15.f45844j;
        if (consumableEventObserver != null) {
            h3.removeObserver(consumableEventObserver);
            Unit unit4 = Unit.f62964a;
        }
        ConsumableEventObserver<PlayerLyricsViewModel.e> consumableEventObserver2 = aVar.f45870L;
        if (consumableEventObserver2 != null) {
            h3.removeObserver(consumableEventObserver2);
            Unit unit5 = Unit.f62964a;
        }
        if (z37) {
            if (z15) {
                LyricsWordVector pronunciationWords = a15.C() ? lyricsLineNative.getPronunciationWords() : lyricsLineNative.getWords();
                kotlin.jvm.internal.l.d(pronunciationWords);
                kotlin.jvm.internal.l.f(karaokeLineFlexbox, "karaokeLineFlexbox");
                arrayMapB0 = a15.b0(pronunciationWords, htmlLineText, karaokeLineFlexbox, R.layout.lyrics_word_pronunciation);
            } else {
                arrayMapB0 = null;
            }
            aVar.f45867I = arrayMapB0;
            LyricsWordVector words = a15.C() ? lyricsLineNative.getWords() : lyricsLineNative.getPronunciationWords();
            kotlin.jvm.internal.l.d(words);
            ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap8 = aVar.f45867I;
            kotlin.jvm.internal.l.f(karaokeLineFlexbox, "karaokeLineFlexbox");
            str2 = str7;
            int i30 = lineId;
            treeSet = treeSet3;
            final AbstractC6045o9 abstractC6045o10 = abstractC6045o9;
            aVar.f45865G = a15.c0(words, arrayMap8, karaokeLineFlexbox, R.layout.lyrics_word_karaoke, i30, zA2, z39);
            if (z13) {
                kotlin.jvm.internal.l.d(str);
                a12 = this;
                i21 = i12;
                a12.V(str, karaokeLineFlexbox, R.layout.lyrics_translation_line_karaoke, zA2, i21);
            } else {
                a12 = this;
                i21 = i12;
            }
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(a12.a0(i30, karaokeLineFlexbox), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            karaokeLineFlexbox.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            Integer numValueOf = (!z15 || (viewFindViewById2 = karaokeLineFlexbox.findViewById(R.id.song_lyrics_word)) == null) ? null : Integer.valueOf(viewFindViewById2.getMeasuredHeight());
            p308oi.l<? super Ud.c, Boolean> c3976y = new C3976y(0, abstractC6045o10, z13);
            karaokeLineFlexbox.v();
            karaokeLineFlexbox.w(numValueOf, c3976y);
            ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap9 = aVar.f45865G;
            if (arrayMap9 != null && (collectionValues4 = arrayMap9.values()) != null) {
                Iterator it2 = collectionValues4.iterator();
                while (it2.hasNext()) {
                    for (Iterator it3 = ((PlayerLyricsViewModel.e) it2.next()).f47135n.values().iterator(); it3.hasNext(); it3 = it3) {
                        C4175t0 c4175t2 = (C4175t0) it3.next();
                        c4175t2.f51436b = karaokeLineFlexbox.B(((Number) c4175t2.f51435a).intValue(), FullWidthAlphaGradientFlexboxLayout.b.TOP);
                        it2 = it2;
                    }
                }
                Unit unit6 = Unit.f62964a;
            }
            if (z15 && (arrayMap3 = aVar.f45867I) != null && (collectionValues3 = arrayMap3.values()) != null) {
                Iterator it4 = collectionValues3.iterator();
                while (it4.hasNext()) {
                    for (Iterator it5 = ((PlayerLyricsViewModel.e) it4.next()).f47135n.values().iterator(); it5.hasNext(); it5 = it5) {
                        C4175t0 c4175t3 = (C4175t0) it5.next();
                        c4175t3.f51436b = karaokeLineFlexbox.B(((Number) c4175t3.f51435a).intValue(), FullWidthAlphaGradientFlexboxLayout.b.BOTTOM);
                        it4 = it4;
                    }
                }
                Unit unit7 = Unit.f62964a;
            }
            if (!z15 || zA2 == z39) {
                a13 = this;
                z18 = zA2 ? 1 : 0;
                z39 = z39;
            } else {
                A a16 = this;
                a16.t0(karaokeLineFlexbox, zA2, z39, z13, i21);
                z18 = zA2 ? 1 : 0;
                z39 = z39;
                a13 = a16;
            }
            if (zQ) {
                bgLineFlexbox.setVisibility(8);
                bgLineFlexbox.removeAllViews();
                bgLineFlexbox.v();
                aVar.f45866H = null;
                i13 = i30;
                z17 = zA3 ? 1 : 0;
                z19 = zA5;
                a10 = a13;
            } else {
                if (z40) {
                    if (a13.C()) {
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
                    kotlin.jvm.internal.l.d(backgroundWords);
                    kotlin.jvm.internal.l.f(bgLineFlexbox, str2);
                    arrayMapB1 = a13.b0(backgroundWords, str6, bgLineFlexbox, R.layout.lyrics_word_pronunciation_bg);
                    lyricsLineNative2 = lyricsLineNative3;
                    r10 = z36;
                } else {
                    lyricsLineNative2 = lyricsLineNative;
                    r10 = 0;
                    arrayMapB1 = null;
                }
                aVar.f45868J = arrayMapB1;
                bgLineFlexbox.setVisibility(r10);
                LyricsWordVector backgroundWords2 = a13.C() ? lyricsLineNative2.getBackgroundWords(r10) : lyricsLineNative2.getPronunciationBackgroundWords(r10);
                kotlin.jvm.internal.l.d(backgroundWords2);
                ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMapC0 = a13.c0(backgroundWords2, aVar.f45868J, bgLineFlexbox, R.layout.lyrics_word_karaoke_bg, i30, zA3, zA5);
                i13 = i30;
                aVar.f45866H = arrayMapC0;
                if (z14 != 0) {
                    kotlin.jvm.internal.l.d(htmlTranslatedBackgroundVocalsLineText);
                    A a17 = this;
                    i22 = i21;
                    a17.V(htmlTranslatedBackgroundVocalsLineText, bgLineFlexbox, R.layout.lyrics_bg_translation_line_karaoke, z18 ? 1 : 0, i22);
                    a14 = a17;
                } else {
                    a14 = this;
                    i22 = i21;
                }
                bgLineFlexbox.measure(View.MeasureSpec.makeMeasureSpec(a14.a0(i13, bgLineFlexbox), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), iMakeMeasureSpec2);
                Integer numValueOf2 = (!z40 || (viewFindViewById = bgLineFlexbox.findViewById(R.id.song_lyrics_bg_word)) == null) ? null : Integer.valueOf(viewFindViewById.getMeasuredHeight());
                final boolean z45 = z14;
                p308oi.l lVar = new p308oi.l() { // from class: com.apple.android.music.player.z
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        Ud.c flexLine = (Ud.c) obj;
                        kotlin.jvm.internal.l.g(flexLine, "flexLine");
                        return Boolean.valueOf(!z45 || abstractC6045o10.f73128X.getChildAt(flexLine.f22640o).findViewById(R.id.lyrics_bg_translation_line) == null);
                    }
                };
                bgLineFlexbox.v();
                bgLineFlexbox.w(numValueOf2, lVar);
                int measuredHeight = bgLineFlexbox.getMeasuredHeight();
                aVar.f45871M = measuredHeight;
                com.apple.android.music.player.fragment.K k10 = a14.f45857y;
                if (k10 != null) {
                    k10.f46462a.f46540L0.put(i13, measuredHeight);
                    Unit unit8 = Unit.f62964a;
                }
                ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap10 = aVar.f45866H;
                if (arrayMap10 != null && (collectionValues2 = arrayMap10.values()) != null) {
                    Iterator<T> it6 = collectionValues2.iterator();
                    while (it6.hasNext()) {
                        for (C4175t0 c4175t4 : ((PlayerLyricsViewModel.e) it6.next()).f47135n.values()) {
                            c4175t4.f51436b = bgLineFlexbox.B(((Number) c4175t4.f51435a).intValue(), FullWidthAlphaGradientFlexboxLayout.b.TOP);
                        }
                    }
                    Unit unit9 = Unit.f62964a;
                }
                if (z40 && (arrayMap2 = aVar.f45868J) != null && (collectionValues = arrayMap2.values()) != null) {
                    Iterator<T> it7 = collectionValues.iterator();
                    while (it7.hasNext()) {
                        for (C4175t0 c4175t5 : ((PlayerLyricsViewModel.e) it7.next()).f47135n.values()) {
                            c4175t5.f51436b = bgLineFlexbox.B(((Number) c4175t5.f51435a).intValue(), FullWidthAlphaGradientFlexboxLayout.b.BOTTOM);
                        }
                    }
                    Unit unit10 = Unit.f62964a;
                }
                if (!z40 || zA3 == zA5) {
                    z14 = z45;
                    z17 = zA3 ? 1 : 0;
                    z19 = zA5;
                    a10 = a14;
                } else {
                    a14.t0(bgLineFlexbox, zA3, zA5, z45, i22);
                    z17 = zA3 ? 1 : 0;
                    z19 = zA5;
                    z14 = z45;
                    a10 = a14;
                }
            }
        } else {
            z17 = zA3 ? 1 : 0;
            z18 = zA2 ? 1 : 0;
            z19 = zA5;
            str2 = str7;
            i13 = lineId;
            treeSet = treeSet3;
            a10 = a15;
        }
        ArrayList arrayListV = p042bi.o.v(aVar.f45865G);
        ArrayList arrayListV2 = p042bi.o.v(a10.w);
        SparseArray<SortedSet<Integer>> sparseArray4 = a10.f45856x;
        if (!zQ) {
            arrayListV.add(aVar.f45866H);
            arrayListV2.add(sparseArray4);
        }
        ViewDataBinding viewDataBinding4 = viewDataBinding;
        AbstractC6045o9 abstractC6045o11 = viewDataBinding4 instanceof AbstractC6045o9 ? (AbstractC6045o9) viewDataBinding4 : null;
        int[] iArr29 = a10.f45833X;
        int[] iArr30 = a10.f45824O;
        int[] iArr31 = a10.f45834Y;
        boolean z46 = z17;
        int[] iArr32 = a10.f45825P;
        if (abstractC6045o11 == null || q0()) {
            boolean z47 = z13;
            int i31 = 0;
            if (abstractC6045o11 != null) {
                boolean zContains = treeSet2.contains(Integer.valueOf(i13));
                Iterator it8 = arrayListV.iterator();
                while (it8.hasNext()) {
                    int i32 = ((ArrayMap) it8.next()) == aVar.f45866H ? 1 : i31;
                    boolean z48 = i32 != 0 ? z14 : z47;
                    if (i32 == 0) {
                        iArr = zContains ? iArr30 : iArr32;
                        fullWidthAlphaGradientFlexboxLayout = abstractC6045o11.f73129Y;
                        z20 = z18;
                        iArr2 = iArr32;
                    } else {
                        iArr = zContains ? iArr29 : iArr31;
                        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout9 = abstractC6045o11.f73128X;
                        z20 = z46 ? 1 : 0;
                        fullWidthAlphaGradientFlexboxLayout = fullWidthAlphaGradientFlexboxLayout9;
                        iArr2 = iArr31;
                    }
                    int i33 = i31;
                    for (Object obj : fullWidthAlphaGradientFlexboxLayout.getAllMasks()) {
                        int i34 = i33 + 1;
                        if (i33 < 0) {
                            p042bi.o.z();
                            throw null;
                        }
                        FullWidthAlphaGradientFlexboxLayout.a aVar3 = (FullWidthAlphaGradientFlexboxLayout.a) obj;
                        if (z48) {
                            z21 = zContains;
                            if (aVar3.f42332d == fullWidthAlphaGradientFlexboxLayout.getFlexItemCount() - 1) {
                                iArr3 = iArr2;
                            }
                            if (z20) {
                                f10 = 1.0f;
                            } else {
                                f10 = 0.0f;
                            }
                            aVar3.b(iArr3, null, Float.valueOf(f10));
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
                        aVar3.b(iArr3, null, Float.valueOf(f10));
                        it8 = it8;
                        i33 = i34;
                        zContains = z21;
                        i31 = 0;
                    }
                }
            } else {
                C0993k.e();
            }
        } else {
            SparseArray<SortedSet<Integer>> sparseArray5 = sparseArray4;
            boolean zContains2 = treeSet.contains(Integer.valueOf(i13));
            FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout10 = abstractC6045o11.f73129Y;
            if (fullWidthAlphaGradientFlexboxLayout10.getScaleX() == f13) {
                z22 = zContains2;
            } else {
                z22 = zContains2;
                if (!aVar.f45862D) {
                    z23 = false;
                }
                if (z22 || !z23) {
                    z24 = false;
                } else {
                    z24 = true;
                }
                iArr4 = a10.f45836a0;
                z25 = z19;
                iArr5 = a10.f45835Z;
                iArr6 = a10.f45827R;
                iArr7 = a10.f45826Q;
                fullWidthAlphaGradientFlexboxLayout2 = abstractC6045o11.f73128X;
                if (z37) {
                    iArr8 = iArr4;
                } else {
                    iArr8 = iArr4;
                    linkedHashSet = a10.f45853t;
                    if (linkedHashSet.contains(Integer.valueOf(i13))) {
                        linkedHashSet.remove(Integer.valueOf(i13));
                        if (z24 || ((num3 = a10.f45854u) != null && i13 == num3.intValue())) {
                            if (z24) {
                                it = arrayListV.iterator();
                                while (it.hasNext()) {
                                    if (((ArrayMap) it.next()) == aVar.f45866H) {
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
                                    final float fMax = a10.f45837b0 / Math.max(fullWidthAlphaGradientFlexboxLayout8.getWidth(), fullWidthAlphaGradientFlexboxLayout8.getMeasuredWidth());
                                    List<Ud.c> flexLines = fullWidthAlphaGradientFlexboxLayout8.getFlexLines();
                                    Iterator it9 = it;
                                    kotlin.jvm.internal.l.f(flexLines, "getFlexLines(...)");
                                    final int iS = p042bi.o.s(flexLines);
                                    p308oi.q qVar = new p308oi.q() { // from class: com.apple.android.music.player.p
                                        /* JADX WARN: Code duplicated, block: B:26:0x008c A[DONT_INVERT] */
                                        /* JADX WARN: Code duplicated, block: B:27:0x008e  */
                                        /* JADX WARN: Code duplicated, block: B:28:0x0092  */
                                        /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
                                        @Override // p308oi.q
                                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                            float f14;
                                            List allMasks = (List) obj2;
                                            final int[] gradientToUse = (int[]) obj3;
                                            final boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                            kotlin.jvm.internal.l.g(allMasks, "allMasks");
                                            kotlin.jvm.internal.l.g(gradientToUse, "gradientToUse");
                                            int i35 = 0;
                                            for (Object obj5 : allMasks) {
                                                int i36 = i35 + 1;
                                                if (i35 < 0) {
                                                    p042bi.o.z();
                                                    throw null;
                                                }
                                                final FullWidthAlphaGradientFlexboxLayout.a aVar4 = (FullWidthAlphaGradientFlexboxLayout.a) obj5;
                                                final float f15 = fMax;
                                                kotlin.Pair pair = !zBooleanValue ? new kotlin.Pair(Float.valueOf(0.0f), Float.valueOf((f15 * 1.0f) + 1)) : new kotlin.Pair(Float.valueOf(-(f15 * 1.0f)), Float.valueOf(1.0f));
                                                float fFloatValue = ((Number) pair.component1()).floatValue();
                                                float fFloatValue2 = ((Number) pair.component2()).floatValue();
                                                if (z34 && i35 == iS) {
                                                    aVar4.a(zBooleanValue);
                                                } else if (zBooleanValue) {
                                                    float f16 = aVar4.f42337i;
                                                    if (fFloatValue >= f16 || f16 > fFloatValue2) {
                                                        aVar4.a(zBooleanValue);
                                                    } else {
                                                        if (zBooleanValue) {
                                                            f14 = -(1.0f * f15);
                                                        } else {
                                                            f14 = (1.0f * f15) + 1;
                                                        }
                                                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(aVar4.f42337i, f14);
                                                        valueAnimatorOfFloat.setDuration(BR.isSeeAllInvisible);
                                                        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                                                        final A a18 = a10;
                                                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                            public final void onAnimationUpdate(ValueAnimator animation) {
                                                                kotlin.jvm.internal.l.g(animation, "animation");
                                                                Object animatedValue = animation.getAnimatedValue();
                                                                kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                                Float f17 = (Float) animatedValue;
                                                                float fFloatValue3 = f17.floatValue();
                                                                a18.getClass();
                                                                aVar4.b(gradientToUse, A.m0(fFloatValue3, f15, zBooleanValue), f17);
                                                            }
                                                        });
                                                        valueAnimatorOfFloat.addListener(new K(aVar4, zBooleanValue));
                                                        valueAnimatorOfFloat.start();
                                                    }
                                                } else {
                                                    float f17 = aVar4.f42337i;
                                                    if (fFloatValue > f17 || f17 >= fFloatValue2) {
                                                        aVar4.a(zBooleanValue);
                                                    } else {
                                                        if (zBooleanValue) {
                                                            f14 = (1.0f * f15) + 1;
                                                        } else {
                                                            f14 = -(1.0f * f15);
                                                        }
                                                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(aVar4.f42337i, f14);
                                                        valueAnimatorOfFloat2.setDuration(BR.isSeeAllInvisible);
                                                        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                                                        final A a19 = a10;
                                                        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                            public final void onAnimationUpdate(ValueAnimator animation) {
                                                                kotlin.jvm.internal.l.g(animation, "animation");
                                                                Object animatedValue = animation.getAnimatedValue();
                                                                kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                                Float f18 = (Float) animatedValue;
                                                                float fFloatValue3 = f18.floatValue();
                                                                a19.getClass();
                                                                aVar4.b(gradientToUse, A.m0(fFloatValue3, f15, zBooleanValue), f18);
                                                            }
                                                        });
                                                        valueAnimatorOfFloat2.addListener(new K(aVar4, zBooleanValue));
                                                        valueAnimatorOfFloat2.start();
                                                    }
                                                }
                                                i35 = i36;
                                            }
                                            return Unit.f62964a;
                                        }
                                    };
                                    qVar.invoke(fullWidthAlphaGradientFlexboxLayout8.x(FullWidthAlphaGradientFlexboxLayout.b.TOP), iArr25, Boolean.valueOf(z35));
                                    if (iArr27 == null && boolValueOf2 != null) {
                                        qVar.invoke(fullWidthAlphaGradientFlexboxLayout8.x(FullWidthAlphaGradientFlexboxLayout.b.BOTTOM), iArr27, boolValueOf2);
                                    }
                                    it = it9;
                                }
                            }
                        }
                    } else if (z24) {
                        it = arrayListV.iterator();
                        while (it.hasNext()) {
                            if (((ArrayMap) it.next()) == aVar.f45866H) {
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
                            final float fMax2 = a10.f45837b0 / Math.max(fullWidthAlphaGradientFlexboxLayout8.getWidth(), fullWidthAlphaGradientFlexboxLayout8.getMeasuredWidth());
                            List<Ud.c> flexLines2 = fullWidthAlphaGradientFlexboxLayout8.getFlexLines();
                            Iterator it10 = it;
                            kotlin.jvm.internal.l.f(flexLines2, "getFlexLines(...)");
                            final int iS2 = p042bi.o.s(flexLines2);
                            p308oi.q qVar2 = new p308oi.q() { // from class: com.apple.android.music.player.p
                                /* JADX WARN: Code duplicated, block: B:26:0x008c A[DONT_INVERT] */
                                /* JADX WARN: Code duplicated, block: B:27:0x008e  */
                                /* JADX WARN: Code duplicated, block: B:28:0x0092  */
                                /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
                                @Override // p308oi.q
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    float f14;
                                    List allMasks = (List) obj2;
                                    final int[] gradientToUse = (int[]) obj3;
                                    final boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                    kotlin.jvm.internal.l.g(allMasks, "allMasks");
                                    kotlin.jvm.internal.l.g(gradientToUse, "gradientToUse");
                                    int i35 = 0;
                                    for (Object obj5 : allMasks) {
                                        int i36 = i35 + 1;
                                        if (i35 < 0) {
                                            p042bi.o.z();
                                            throw null;
                                        }
                                        final FullWidthAlphaGradientFlexboxLayout.a aVar4 = (FullWidthAlphaGradientFlexboxLayout.a) obj5;
                                        final float f15 = fMax2;
                                        kotlin.Pair pair = !zBooleanValue ? new kotlin.Pair(Float.valueOf(0.0f), Float.valueOf((f15 * 1.0f) + 1)) : new kotlin.Pair(Float.valueOf(-(f15 * 1.0f)), Float.valueOf(1.0f));
                                        float fFloatValue = ((Number) pair.component1()).floatValue();
                                        float fFloatValue2 = ((Number) pair.component2()).floatValue();
                                        if (z34 && i35 == iS2) {
                                            aVar4.a(zBooleanValue);
                                        } else if (zBooleanValue) {
                                            float f16 = aVar4.f42337i;
                                            if (fFloatValue >= f16 || f16 > fFloatValue2) {
                                                aVar4.a(zBooleanValue);
                                            } else {
                                                if (zBooleanValue) {
                                                    f14 = -(1.0f * f15);
                                                } else {
                                                    f14 = (1.0f * f15) + 1;
                                                }
                                                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(aVar4.f42337i, f14);
                                                valueAnimatorOfFloat2.setDuration(BR.isSeeAllInvisible);
                                                valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                                                final A a19 = a10;
                                                valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                    public final void onAnimationUpdate(ValueAnimator animation) {
                                                        kotlin.jvm.internal.l.g(animation, "animation");
                                                        Object animatedValue = animation.getAnimatedValue();
                                                        kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                        Float f18 = (Float) animatedValue;
                                                        float fFloatValue3 = f18.floatValue();
                                                        a19.getClass();
                                                        aVar4.b(gradientToUse, A.m0(fFloatValue3, f15, zBooleanValue), f18);
                                                    }
                                                });
                                                valueAnimatorOfFloat2.addListener(new K(aVar4, zBooleanValue));
                                                valueAnimatorOfFloat2.start();
                                            }
                                        } else {
                                            float f17 = aVar4.f42337i;
                                            if (fFloatValue > f17 || f17 >= fFloatValue2) {
                                                aVar4.a(zBooleanValue);
                                            } else {
                                                if (zBooleanValue) {
                                                    f14 = (1.0f * f15) + 1;
                                                } else {
                                                    f14 = -(1.0f * f15);
                                                }
                                                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(aVar4.f42337i, f14);
                                                valueAnimatorOfFloat3.setDuration(BR.isSeeAllInvisible);
                                                valueAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
                                                final A a110 = a10;
                                                valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                    public final void onAnimationUpdate(ValueAnimator animation) {
                                                        kotlin.jvm.internal.l.g(animation, "animation");
                                                        Object animatedValue = animation.getAnimatedValue();
                                                        kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                        Float f18 = (Float) animatedValue;
                                                        float fFloatValue3 = f18.floatValue();
                                                        a110.getClass();
                                                        aVar4.b(gradientToUse, A.m0(fFloatValue3, f15, zBooleanValue), f18);
                                                    }
                                                });
                                                valueAnimatorOfFloat3.addListener(new K(aVar4, zBooleanValue));
                                                valueAnimatorOfFloat3.start();
                                            }
                                        }
                                        i35 = i36;
                                    }
                                    return Unit.f62964a;
                                }
                            };
                            qVar2.invoke(fullWidthAlphaGradientFlexboxLayout8.x(FullWidthAlphaGradientFlexboxLayout.b.TOP), iArr25, Boolean.valueOf(z35));
                            if (iArr27 == null) {
                            }
                            it = it10;
                        }
                    }
                }
                size = arrayListV.size();
                i14 = 0;
                a10 = a10;
                while (i14 < size) {
                    iArr11 = iArr7;
                    arrayMap = (ArrayMap) arrayListV.get(i14);
                    if (arrayMap != null) {
                        arrayList = arrayListV2;
                        SparseArray sparseArray6 = (SparseArray) arrayListV2.get(i14);
                        i16 = size;
                        if (arrayMap == aVar.f45866H) {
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
                        iH0 = h0(arrayMap, sparseArray6, i13, z29);
                        if (iH0 >= 0) {
                            i19 = 0;
                            a11 = a10;
                            while (true) {
                                iArr21 = iArr16;
                                eVarValueAt = arrayMap.valueAt(i19);
                                listI0 = i0(eVarValueAt, z28);
                                for (ViewDataBinding viewDataBinding5 : listI0) {
                                    boolean z49 = z28;
                                    PlayerLyricsViewModel.e eVar2 = eVarValueAt;
                                    if (viewDataBinding5 instanceof G9) {
                                        customTextView = ((G9) viewDataBinding5).f70014X;
                                    } else {
                                        kotlin.jvm.internal.l.e(viewDataBinding5, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                                        customTextView = ((E9) viewDataBinding5).f69869X;
                                    }
                                    kotlin.jvm.internal.l.d(customTextView);
                                    if (z24) {
                                        customTextView.setTranslationY(a11.f45819J);
                                    } else {
                                        customTextView.setTranslationY(0.0f);
                                    }
                                    eVarValueAt = eVar2;
                                    z28 = z49;
                                }
                                z33 = z28;
                                eVar = eVarValueAt;
                                if (i19 == iH0) {
                                    SparseArray<SortedSet<Integer>> sparseArray7 = sparseArray5;
                                    iArr15 = iArr30;
                                    boolean z50 = z30;
                                    iArr13 = iArr8;
                                    arrayList2 = arrayListV;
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
                                    i17 = iH0;
                                    a11.X(eVar, listI0, fullWidthAlphaGradientFlexboxLayout7, iArr16, iArr17, z50, FullWidthAlphaGradientFlexboxLayout.b.TOP);
                                    iArr22 = iArr17;
                                    z31 = z50 ? 1 : 0;
                                    if (iArr18 != null || boolValueOf == null) {
                                        a10 = this;
                                        iArr23 = iArr18;
                                    } else {
                                        ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap11 = !z32 ? aVar.f45867I : aVar.f45868J;
                                        PlayerLyricsViewModel.e eVar3 = arrayMap11 != null ? arrayMap11.get(Integer.valueOf(eVar.f47126d)) : null;
                                        A a18 = this;
                                        iArr23 = iArr18;
                                        a18.X(eVar3, i0(eVar3, z32), fullWidthAlphaGradientFlexboxLayout7, iArr16, iArr23, boolValueOf.booleanValue(), FullWidthAlphaGradientFlexboxLayout.b.BOTTOM);
                                        a10 = a18;
                                    }
                                } else {
                                    iArr22 = iArr17;
                                    fullWidthAlphaGradientFlexboxLayout6 = fullWidthAlphaGradientFlexboxLayout10;
                                    z31 = z30;
                                    iArr23 = iArr18;
                                    fullWidthAlphaGradientFlexboxLayout5 = fullWidthAlphaGradientFlexboxLayout2;
                                    iArr16 = iArr21;
                                    i15 = i16;
                                    i17 = iH0;
                                    str5 = str2;
                                    iArr13 = iArr8;
                                    viewDataBinding2 = viewDataBinding4;
                                    i20 = i19;
                                    iArr14 = iArr31;
                                    arrayList2 = arrayListV;
                                    sparseArray2 = sparseArray5;
                                    fullWidthAlphaGradientFlexboxLayout7 = fullWidthAlphaGradientFlexboxLayout10;
                                    iArr15 = iArr30;
                                    iArr12 = iArr32;
                                    z32 = z33;
                                    a10 = a11;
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
                                arrayListV = arrayList2;
                                iArr8 = iArr13;
                                i16 = i15;
                                z30 = z31 ? 1 : 0;
                                fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout5;
                                i19 = i35;
                                iH0 = i17;
                                fullWidthAlphaGradientFlexboxLayout10 = fullWidthAlphaGradientFlexboxLayout6;
                                a11 = a10;
                            }
                        } else {
                            str5 = str2;
                            fullWidthAlphaGradientFlexboxLayout6 = fullWidthAlphaGradientFlexboxLayout10;
                            z31 = z30 ? 1 : 0;
                            fullWidthAlphaGradientFlexboxLayout5 = fullWidthAlphaGradientFlexboxLayout2;
                            fullWidthAlphaGradientFlexboxLayout7 = fullWidthAlphaGradientFlexboxLayout10;
                            i15 = i16;
                            i17 = iH0;
                            iArr12 = iArr32;
                            iArr13 = iArr8;
                            viewDataBinding2 = viewDataBinding4;
                            z32 = z28;
                            iArr14 = iArr31;
                            arrayList2 = arrayListV;
                            sparseArray2 = sparseArray5;
                            iArr15 = iArr30;
                        }
                        int size4 = arrayMap.size() - 1;
                        i18 = i17 + 1;
                        if (i18 >= 0 && i18 <= size4) {
                            PlayerLyricsViewModel.e eVarValueAt4 = arrayMap.valueAt(i18);
                            c4175t0 = (C4175t0) eVarValueAt4.f47135n.get((ViewDataBinding) p042bi.v.m0(i0(eVarValueAt4, z32)));
                            if (c4175t0 != null) {
                                num = (Integer) c4175t0.f51436b;
                            } else {
                                num = null;
                            }
                            if (num != null) {
                                if (i17 > -1) {
                                    PlayerLyricsViewModel.e eVarValueAt5 = arrayMap.valueAt(i17);
                                    c4175t1 = (C4175t0) eVarValueAt5.f47135n.get((ViewDataBinding) p042bi.v.m0(i0(eVarValueAt5, z32)));
                                    if (c4175t1 != null) {
                                        num2 = (Integer) c4175t1.f51436b;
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
                                oVar = new Q9.o(num2, iArr20);
                                oVar.invoke(fullWidthAlphaGradientFlexboxLayout7.y(num.intValue(), FullWidthAlphaGradientFlexboxLayout.b.TOP), Boolean.valueOf(z31));
                                if (boolValueOf != null) {
                                    oVar.invoke(fullWidthAlphaGradientFlexboxLayout7.y(num.intValue(), FullWidthAlphaGradientFlexboxLayout.b.BOTTOM), boolValueOf);
                                }
                            }
                        }
                    } else {
                        arrayList = arrayListV2;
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
                        arrayList2 = arrayListV;
                        sparseArray2 = sparseArray5;
                        iArr15 = iArr30;
                    }
                    i14++;
                    iArr30 = iArr15;
                    iArr31 = iArr14;
                    iArr7 = iArr11;
                    arrayListV2 = arrayList;
                    z13 = z13;
                    iArr29 = iArr29;
                    size = i15;
                    iArr32 = iArr12;
                    fullWidthAlphaGradientFlexboxLayout10 = fullWidthAlphaGradientFlexboxLayout6;
                    str2 = str5;
                    fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout5;
                    viewDataBinding4 = viewDataBinding2;
                    sparseArray5 = sparseArray2;
                    arrayListV = arrayList2;
                    iArr8 = iArr13;
                    a10 = a10;
                }
                fullWidthAlphaGradientFlexboxLayout3 = fullWidthAlphaGradientFlexboxLayout2;
                iArr9 = iArr32;
                z26 = z13;
                str3 = str2;
                fullWidthAlphaGradientFlexboxLayout4 = fullWidthAlphaGradientFlexboxLayout10;
                sparseArray = sparseArray5;
                ViewDataBinding viewDataBinding6 = viewDataBinding4;
                iArr10 = iArr31;
                if (zQ) {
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
                        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout11 = ((AbstractC6045o9) viewDataBinding6).f73128X;
                        str4 = str3;
                        kotlin.jvm.internal.l.f(fullWidthAlphaGradientFlexboxLayout11, str4);
                        ViewGroup.LayoutParams layoutParams3 = fullWidthAlphaGradientFlexboxLayout11.getLayoutParams();
                        if (layoutParams3 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                        }
                        layoutParams3.height = 0;
                        fullWidthAlphaGradientFlexboxLayout11.setLayoutParams(layoutParams3);
                    }
                }
                v9 = new com.apple.android.music.library3.V(1);
                if (z26) {
                    v9.invoke(iArr9, fullWidthAlphaGradientFlexboxLayout4, Boolean.valueOf(z18));
                }
                if (z14) {
                    kotlin.jvm.internal.l.f(fullWidthAlphaGradientFlexboxLayout3, str4);
                    v9.invoke(iArr10, fullWidthAlphaGradientFlexboxLayout3, Boolean.valueOf(z46));
                }
            }
            z23 = true;
            if (z22) {
                z24 = false;
            } else {
                z24 = false;
            }
            iArr4 = a10.f45836a0;
            z25 = z19;
            iArr5 = a10.f45835Z;
            iArr6 = a10.f45827R;
            iArr7 = a10.f45826Q;
            fullWidthAlphaGradientFlexboxLayout2 = abstractC6045o11.f73128X;
            if (z37) {
                iArr8 = iArr4;
                linkedHashSet = a10.f45853t;
                if (linkedHashSet.contains(Integer.valueOf(i13))) {
                    linkedHashSet.remove(Integer.valueOf(i13));
                    if (z24) {
                        if (z24) {
                            it = arrayListV.iterator();
                            while (it.hasNext()) {
                                if (((ArrayMap) it.next()) == aVar.f45866H) {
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
                                final float fMax3 = a10.f45837b0 / Math.max(fullWidthAlphaGradientFlexboxLayout8.getWidth(), fullWidthAlphaGradientFlexboxLayout8.getMeasuredWidth());
                                List<Ud.c> flexLines3 = fullWidthAlphaGradientFlexboxLayout8.getFlexLines();
                                Iterator it11 = it;
                                kotlin.jvm.internal.l.f(flexLines3, "getFlexLines(...)");
                                final int iS3 = p042bi.o.s(flexLines3);
                                p308oi.q qVar3 = new p308oi.q() { // from class: com.apple.android.music.player.p
                                    /* JADX WARN: Code duplicated, block: B:26:0x008c A[DONT_INVERT] */
                                    /* JADX WARN: Code duplicated, block: B:27:0x008e  */
                                    /* JADX WARN: Code duplicated, block: B:28:0x0092  */
                                    /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
                                    @Override // p308oi.q
                                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                        float f14;
                                        List allMasks = (List) obj2;
                                        final int[] gradientToUse = (int[]) obj3;
                                        final boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                        kotlin.jvm.internal.l.g(allMasks, "allMasks");
                                        kotlin.jvm.internal.l.g(gradientToUse, "gradientToUse");
                                        int i36 = 0;
                                        for (Object obj5 : allMasks) {
                                            int i37 = i36 + 1;
                                            if (i36 < 0) {
                                                p042bi.o.z();
                                                throw null;
                                            }
                                            final FullWidthAlphaGradientFlexboxLayout.a aVar4 = (FullWidthAlphaGradientFlexboxLayout.a) obj5;
                                            final float f15 = fMax3;
                                            kotlin.Pair pair = !zBooleanValue ? new kotlin.Pair(Float.valueOf(0.0f), Float.valueOf((f15 * 1.0f) + 1)) : new kotlin.Pair(Float.valueOf(-(f15 * 1.0f)), Float.valueOf(1.0f));
                                            float fFloatValue = ((Number) pair.component1()).floatValue();
                                            float fFloatValue2 = ((Number) pair.component2()).floatValue();
                                            if (z34 && i36 == iS3) {
                                                aVar4.a(zBooleanValue);
                                            } else if (zBooleanValue) {
                                                float f16 = aVar4.f42337i;
                                                if (fFloatValue >= f16 || f16 > fFloatValue2) {
                                                    aVar4.a(zBooleanValue);
                                                } else {
                                                    if (zBooleanValue) {
                                                        f14 = -(1.0f * f15);
                                                    } else {
                                                        f14 = (1.0f * f15) + 1;
                                                    }
                                                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(aVar4.f42337i, f14);
                                                    valueAnimatorOfFloat3.setDuration(BR.isSeeAllInvisible);
                                                    valueAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
                                                    final A a110 = a10;
                                                    valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                        public final void onAnimationUpdate(ValueAnimator animation) {
                                                            kotlin.jvm.internal.l.g(animation, "animation");
                                                            Object animatedValue = animation.getAnimatedValue();
                                                            kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                            Float f18 = (Float) animatedValue;
                                                            float fFloatValue3 = f18.floatValue();
                                                            a110.getClass();
                                                            aVar4.b(gradientToUse, A.m0(fFloatValue3, f15, zBooleanValue), f18);
                                                        }
                                                    });
                                                    valueAnimatorOfFloat3.addListener(new K(aVar4, zBooleanValue));
                                                    valueAnimatorOfFloat3.start();
                                                }
                                            } else {
                                                float f17 = aVar4.f42337i;
                                                if (fFloatValue > f17 || f17 >= fFloatValue2) {
                                                    aVar4.a(zBooleanValue);
                                                } else {
                                                    if (zBooleanValue) {
                                                        f14 = (1.0f * f15) + 1;
                                                    } else {
                                                        f14 = -(1.0f * f15);
                                                    }
                                                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(aVar4.f42337i, f14);
                                                    valueAnimatorOfFloat4.setDuration(BR.isSeeAllInvisible);
                                                    valueAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
                                                    final A a111 = a10;
                                                    valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                        public final void onAnimationUpdate(ValueAnimator animation) {
                                                            kotlin.jvm.internal.l.g(animation, "animation");
                                                            Object animatedValue = animation.getAnimatedValue();
                                                            kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                            Float f18 = (Float) animatedValue;
                                                            float fFloatValue3 = f18.floatValue();
                                                            a111.getClass();
                                                            aVar4.b(gradientToUse, A.m0(fFloatValue3, f15, zBooleanValue), f18);
                                                        }
                                                    });
                                                    valueAnimatorOfFloat4.addListener(new K(aVar4, zBooleanValue));
                                                    valueAnimatorOfFloat4.start();
                                                }
                                            }
                                            i36 = i37;
                                        }
                                        return Unit.f62964a;
                                    }
                                };
                                qVar3.invoke(fullWidthAlphaGradientFlexboxLayout8.x(FullWidthAlphaGradientFlexboxLayout.b.TOP), iArr25, Boolean.valueOf(z35));
                                if (iArr27 == null) {
                                }
                                it = it11;
                            }
                        }
                    } else if (z24) {
                        it = arrayListV.iterator();
                        while (it.hasNext()) {
                            if (((ArrayMap) it.next()) == aVar.f45866H) {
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
                            final float fMax4 = a10.f45837b0 / Math.max(fullWidthAlphaGradientFlexboxLayout8.getWidth(), fullWidthAlphaGradientFlexboxLayout8.getMeasuredWidth());
                            List<Ud.c> flexLines4 = fullWidthAlphaGradientFlexboxLayout8.getFlexLines();
                            Iterator it12 = it;
                            kotlin.jvm.internal.l.f(flexLines4, "getFlexLines(...)");
                            final int iS4 = p042bi.o.s(flexLines4);
                            p308oi.q qVar4 = new p308oi.q() { // from class: com.apple.android.music.player.p
                                /* JADX WARN: Code duplicated, block: B:26:0x008c A[DONT_INVERT] */
                                /* JADX WARN: Code duplicated, block: B:27:0x008e  */
                                /* JADX WARN: Code duplicated, block: B:28:0x0092  */
                                /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
                                @Override // p308oi.q
                                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                    float f14;
                                    List allMasks = (List) obj2;
                                    final int[] gradientToUse = (int[]) obj3;
                                    final boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                    kotlin.jvm.internal.l.g(allMasks, "allMasks");
                                    kotlin.jvm.internal.l.g(gradientToUse, "gradientToUse");
                                    int i36 = 0;
                                    for (Object obj5 : allMasks) {
                                        int i37 = i36 + 1;
                                        if (i36 < 0) {
                                            p042bi.o.z();
                                            throw null;
                                        }
                                        final FullWidthAlphaGradientFlexboxLayout.a aVar4 = (FullWidthAlphaGradientFlexboxLayout.a) obj5;
                                        final float f15 = fMax4;
                                        kotlin.Pair pair = !zBooleanValue ? new kotlin.Pair(Float.valueOf(0.0f), Float.valueOf((f15 * 1.0f) + 1)) : new kotlin.Pair(Float.valueOf(-(f15 * 1.0f)), Float.valueOf(1.0f));
                                        float fFloatValue = ((Number) pair.component1()).floatValue();
                                        float fFloatValue2 = ((Number) pair.component2()).floatValue();
                                        if (z34 && i36 == iS4) {
                                            aVar4.a(zBooleanValue);
                                        } else if (zBooleanValue) {
                                            float f16 = aVar4.f42337i;
                                            if (fFloatValue >= f16 || f16 > fFloatValue2) {
                                                aVar4.a(zBooleanValue);
                                            } else {
                                                if (zBooleanValue) {
                                                    f14 = -(1.0f * f15);
                                                } else {
                                                    f14 = (1.0f * f15) + 1;
                                                }
                                                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(aVar4.f42337i, f14);
                                                valueAnimatorOfFloat4.setDuration(BR.isSeeAllInvisible);
                                                valueAnimatorOfFloat4.setInterpolator(new LinearInterpolator());
                                                final A a111 = a10;
                                                valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                    public final void onAnimationUpdate(ValueAnimator animation) {
                                                        kotlin.jvm.internal.l.g(animation, "animation");
                                                        Object animatedValue = animation.getAnimatedValue();
                                                        kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                        Float f18 = (Float) animatedValue;
                                                        float fFloatValue3 = f18.floatValue();
                                                        a111.getClass();
                                                        aVar4.b(gradientToUse, A.m0(fFloatValue3, f15, zBooleanValue), f18);
                                                    }
                                                });
                                                valueAnimatorOfFloat4.addListener(new K(aVar4, zBooleanValue));
                                                valueAnimatorOfFloat4.start();
                                            }
                                        } else {
                                            float f17 = aVar4.f42337i;
                                            if (fFloatValue > f17 || f17 >= fFloatValue2) {
                                                aVar4.a(zBooleanValue);
                                            } else {
                                                if (zBooleanValue) {
                                                    f14 = (1.0f * f15) + 1;
                                                } else {
                                                    f14 = -(1.0f * f15);
                                                }
                                                ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(aVar4.f42337i, f14);
                                                valueAnimatorOfFloat5.setDuration(BR.isSeeAllInvisible);
                                                valueAnimatorOfFloat5.setInterpolator(new LinearInterpolator());
                                                final A a112 = a10;
                                                valueAnimatorOfFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                    public final void onAnimationUpdate(ValueAnimator animation) {
                                                        kotlin.jvm.internal.l.g(animation, "animation");
                                                        Object animatedValue = animation.getAnimatedValue();
                                                        kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                        Float f18 = (Float) animatedValue;
                                                        float fFloatValue3 = f18.floatValue();
                                                        a112.getClass();
                                                        aVar4.b(gradientToUse, A.m0(fFloatValue3, f15, zBooleanValue), f18);
                                                    }
                                                });
                                                valueAnimatorOfFloat5.addListener(new K(aVar4, zBooleanValue));
                                                valueAnimatorOfFloat5.start();
                                            }
                                        }
                                        i36 = i37;
                                    }
                                    return Unit.f62964a;
                                }
                            };
                            qVar4.invoke(fullWidthAlphaGradientFlexboxLayout8.x(FullWidthAlphaGradientFlexboxLayout.b.TOP), iArr25, Boolean.valueOf(z35));
                            if (iArr27 == null) {
                            }
                            it = it12;
                        }
                    }
                } else if (z24) {
                    it = arrayListV.iterator();
                    while (it.hasNext()) {
                        if (((ArrayMap) it.next()) == aVar.f45866H) {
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
                        final float fMax5 = a10.f45837b0 / Math.max(fullWidthAlphaGradientFlexboxLayout8.getWidth(), fullWidthAlphaGradientFlexboxLayout8.getMeasuredWidth());
                        List<Ud.c> flexLines5 = fullWidthAlphaGradientFlexboxLayout8.getFlexLines();
                        Iterator it13 = it;
                        kotlin.jvm.internal.l.f(flexLines5, "getFlexLines(...)");
                        final int iS5 = p042bi.o.s(flexLines5);
                        p308oi.q qVar5 = new p308oi.q() { // from class: com.apple.android.music.player.p
                            /* JADX WARN: Code duplicated, block: B:26:0x008c A[DONT_INVERT] */
                            /* JADX WARN: Code duplicated, block: B:27:0x008e  */
                            /* JADX WARN: Code duplicated, block: B:28:0x0092  */
                            /* JADX WARN: Code duplicated, block: B:30:0x00c5  */
                            @Override // p308oi.q
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                float f14;
                                List allMasks = (List) obj2;
                                final int[] gradientToUse = (int[]) obj3;
                                final boolean zBooleanValue = ((Boolean) obj4).booleanValue();
                                kotlin.jvm.internal.l.g(allMasks, "allMasks");
                                kotlin.jvm.internal.l.g(gradientToUse, "gradientToUse");
                                int i36 = 0;
                                for (Object obj5 : allMasks) {
                                    int i37 = i36 + 1;
                                    if (i36 < 0) {
                                        p042bi.o.z();
                                        throw null;
                                    }
                                    final FullWidthAlphaGradientFlexboxLayout.a aVar4 = (FullWidthAlphaGradientFlexboxLayout.a) obj5;
                                    final float f15 = fMax5;
                                    kotlin.Pair pair = !zBooleanValue ? new kotlin.Pair(Float.valueOf(0.0f), Float.valueOf((f15 * 1.0f) + 1)) : new kotlin.Pair(Float.valueOf(-(f15 * 1.0f)), Float.valueOf(1.0f));
                                    float fFloatValue = ((Number) pair.component1()).floatValue();
                                    float fFloatValue2 = ((Number) pair.component2()).floatValue();
                                    if (z34 && i36 == iS5) {
                                        aVar4.a(zBooleanValue);
                                    } else if (zBooleanValue) {
                                        float f16 = aVar4.f42337i;
                                        if (fFloatValue >= f16 || f16 > fFloatValue2) {
                                            aVar4.a(zBooleanValue);
                                        } else {
                                            if (zBooleanValue) {
                                                f14 = -(1.0f * f15);
                                            } else {
                                                f14 = (1.0f * f15) + 1;
                                            }
                                            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(aVar4.f42337i, f14);
                                            valueAnimatorOfFloat5.setDuration(BR.isSeeAllInvisible);
                                            valueAnimatorOfFloat5.setInterpolator(new LinearInterpolator());
                                            final A a112 = a10;
                                            valueAnimatorOfFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                public final void onAnimationUpdate(ValueAnimator animation) {
                                                    kotlin.jvm.internal.l.g(animation, "animation");
                                                    Object animatedValue = animation.getAnimatedValue();
                                                    kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                    Float f18 = (Float) animatedValue;
                                                    float fFloatValue3 = f18.floatValue();
                                                    a112.getClass();
                                                    aVar4.b(gradientToUse, A.m0(fFloatValue3, f15, zBooleanValue), f18);
                                                }
                                            });
                                            valueAnimatorOfFloat5.addListener(new K(aVar4, zBooleanValue));
                                            valueAnimatorOfFloat5.start();
                                        }
                                    } else {
                                        float f17 = aVar4.f42337i;
                                        if (fFloatValue > f17 || f17 >= fFloatValue2) {
                                            aVar4.a(zBooleanValue);
                                        } else {
                                            if (zBooleanValue) {
                                                f14 = (1.0f * f15) + 1;
                                            } else {
                                                f14 = -(1.0f * f15);
                                            }
                                            ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(aVar4.f42337i, f14);
                                            valueAnimatorOfFloat6.setDuration(BR.isSeeAllInvisible);
                                            valueAnimatorOfFloat6.setInterpolator(new LinearInterpolator());
                                            final A a113 = a10;
                                            valueAnimatorOfFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.apple.android.music.player.w
                                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                public final void onAnimationUpdate(ValueAnimator animation) {
                                                    kotlin.jvm.internal.l.g(animation, "animation");
                                                    Object animatedValue = animation.getAnimatedValue();
                                                    kotlin.jvm.internal.l.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                                                    Float f18 = (Float) animatedValue;
                                                    float fFloatValue3 = f18.floatValue();
                                                    a113.getClass();
                                                    aVar4.b(gradientToUse, A.m0(fFloatValue3, f15, zBooleanValue), f18);
                                                }
                                            });
                                            valueAnimatorOfFloat6.addListener(new K(aVar4, zBooleanValue));
                                            valueAnimatorOfFloat6.start();
                                        }
                                    }
                                    i36 = i37;
                                }
                                return Unit.f62964a;
                            }
                        };
                        qVar5.invoke(fullWidthAlphaGradientFlexboxLayout8.x(FullWidthAlphaGradientFlexboxLayout.b.TOP), iArr25, Boolean.valueOf(z35));
                        if (iArr27 == null) {
                        }
                        it = it13;
                    }
                }
            } else {
                iArr8 = iArr4;
            }
            size = arrayListV.size();
            i14 = 0;
            a10 = a10;
            while (i14 < size) {
                iArr11 = iArr7;
                arrayMap = (ArrayMap) arrayListV.get(i14);
                if (arrayMap != null) {
                    arrayList = arrayListV2;
                    SparseArray sparseArray8 = (SparseArray) arrayListV2.get(i14);
                    i16 = size;
                    if (arrayMap == aVar.f45866H) {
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
                    iH0 = h0(arrayMap, sparseArray8, i13, z29);
                    if (iH0 >= 0) {
                        i19 = 0;
                        a11 = a10;
                        while (true) {
                            iArr21 = iArr16;
                            eVarValueAt = arrayMap.valueAt(i19);
                            listI0 = i0(eVarValueAt, z28);
                            while (r42.hasNext()) {
                                boolean z410 = z28;
                                PlayerLyricsViewModel.e eVar4 = eVarValueAt;
                                if (viewDataBinding5 instanceof G9) {
                                    customTextView = ((G9) viewDataBinding5).f70014X;
                                } else {
                                    kotlin.jvm.internal.l.e(viewDataBinding5, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                                    customTextView = ((E9) viewDataBinding5).f69869X;
                                }
                                kotlin.jvm.internal.l.d(customTextView);
                                if (z24) {
                                    customTextView.setTranslationY(a11.f45819J);
                                } else {
                                    customTextView.setTranslationY(0.0f);
                                }
                                eVarValueAt = eVar4;
                                z28 = z410;
                            }
                            z33 = z28;
                            eVar = eVarValueAt;
                            if (i19 == iH0) {
                                SparseArray<SortedSet<Integer>> sparseArray9 = sparseArray5;
                                iArr15 = iArr30;
                                boolean z51 = z30;
                                iArr13 = iArr8;
                                arrayList2 = arrayListV;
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
                                i17 = iH0;
                                a11.X(eVar, listI0, fullWidthAlphaGradientFlexboxLayout7, iArr16, iArr17, z51, FullWidthAlphaGradientFlexboxLayout.b.TOP);
                                iArr22 = iArr17;
                                z31 = z51 ? 1 : 0;
                                if (iArr18 != null) {
                                    a10 = this;
                                    iArr23 = iArr18;
                                } else {
                                    a10 = this;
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
                                i17 = iH0;
                                str5 = str2;
                                iArr13 = iArr8;
                                viewDataBinding2 = viewDataBinding4;
                                i20 = i19;
                                iArr14 = iArr31;
                                arrayList2 = arrayListV;
                                sparseArray2 = sparseArray5;
                                fullWidthAlphaGradientFlexboxLayout7 = fullWidthAlphaGradientFlexboxLayout10;
                                iArr15 = iArr30;
                                iArr12 = iArr32;
                                z32 = z33;
                                a10 = a11;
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
                            arrayListV = arrayList2;
                            iArr8 = iArr13;
                            i16 = i15;
                            z30 = z31 ? 1 : 0;
                            fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout5;
                            i19 = i36;
                            iH0 = i17;
                            fullWidthAlphaGradientFlexboxLayout10 = fullWidthAlphaGradientFlexboxLayout6;
                            a11 = a10;
                        }
                    } else {
                        str5 = str2;
                        fullWidthAlphaGradientFlexboxLayout6 = fullWidthAlphaGradientFlexboxLayout10;
                        z31 = z30 ? 1 : 0;
                        fullWidthAlphaGradientFlexboxLayout5 = fullWidthAlphaGradientFlexboxLayout2;
                        fullWidthAlphaGradientFlexboxLayout7 = fullWidthAlphaGradientFlexboxLayout10;
                        i15 = i16;
                        i17 = iH0;
                        iArr12 = iArr32;
                        iArr13 = iArr8;
                        viewDataBinding2 = viewDataBinding4;
                        z32 = z28;
                        iArr14 = iArr31;
                        arrayList2 = arrayListV;
                        sparseArray2 = sparseArray5;
                        iArr15 = iArr30;
                    }
                    int size5 = arrayMap.size() - 1;
                    i18 = i17 + 1;
                    if (i18 >= 0) {
                        PlayerLyricsViewModel.e eVarValueAt6 = arrayMap.valueAt(i18);
                        c4175t0 = (C4175t0) eVarValueAt6.f47135n.get((ViewDataBinding) p042bi.v.m0(i0(eVarValueAt6, z32)));
                        if (c4175t0 != null) {
                            num = (Integer) c4175t0.f51436b;
                        } else {
                            num = null;
                        }
                        if (num != null) {
                            if (i17 > -1) {
                                PlayerLyricsViewModel.e eVarValueAt7 = arrayMap.valueAt(i17);
                                c4175t1 = (C4175t0) eVarValueAt7.f47135n.get((ViewDataBinding) p042bi.v.m0(i0(eVarValueAt7, z32)));
                                if (c4175t1 != null) {
                                    num2 = (Integer) c4175t1.f51436b;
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
                            oVar = new Q9.o(num2, iArr20);
                            oVar.invoke(fullWidthAlphaGradientFlexboxLayout7.y(num.intValue(), FullWidthAlphaGradientFlexboxLayout.b.TOP), Boolean.valueOf(z31));
                            if (boolValueOf != null) {
                                oVar.invoke(fullWidthAlphaGradientFlexboxLayout7.y(num.intValue(), FullWidthAlphaGradientFlexboxLayout.b.BOTTOM), boolValueOf);
                            }
                        }
                    }
                } else {
                    arrayList = arrayListV2;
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
                    arrayList2 = arrayListV;
                    sparseArray2 = sparseArray5;
                    iArr15 = iArr30;
                }
                i14++;
                iArr30 = iArr15;
                iArr31 = iArr14;
                iArr7 = iArr11;
                arrayListV2 = arrayList;
                z13 = z13;
                iArr29 = iArr29;
                size = i15;
                iArr32 = iArr12;
                fullWidthAlphaGradientFlexboxLayout10 = fullWidthAlphaGradientFlexboxLayout6;
                str2 = str5;
                fullWidthAlphaGradientFlexboxLayout2 = fullWidthAlphaGradientFlexboxLayout5;
                viewDataBinding4 = viewDataBinding2;
                sparseArray5 = sparseArray2;
                arrayListV = arrayList2;
                iArr8 = iArr13;
                a10 = a10;
            }
            fullWidthAlphaGradientFlexboxLayout3 = fullWidthAlphaGradientFlexboxLayout2;
            iArr9 = iArr32;
            z26 = z13;
            str3 = str2;
            fullWidthAlphaGradientFlexboxLayout4 = fullWidthAlphaGradientFlexboxLayout10;
            sparseArray = sparseArray5;
            ViewDataBinding viewDataBinding7 = viewDataBinding4;
            iArr10 = iArr31;
            if (zQ) {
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
            v9 = new com.apple.android.music.library3.V(1);
            if (z26) {
                v9.invoke(iArr9, fullWidthAlphaGradientFlexboxLayout4, Boolean.valueOf(z18));
            }
            if (z14) {
                kotlin.jvm.internal.l.f(fullWidthAlphaGradientFlexboxLayout3, str4);
                v9.invoke(iArr10, fullWidthAlphaGradientFlexboxLayout3, Boolean.valueOf(z46));
            }
        }
        if (!a10.f45810A && !q0()) {
            a10.j0(aVar, i13);
        }
        Unit unit11 = Unit.f62964a;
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
    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void m(RecyclerView.D d10, int i10, List payloads) {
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
        boolean zA;
        boolean zA2;
        SparseArray<PlayerLyricsViewModel.a> sparseArray;
        int i11;
        C3892f c3892f;
        int i12;
        C3892f c3892f2;
        boolean z18;
        com.apple.android.music.player.fragment.K k10;
        PlayerLyricsViewModel.a aVar;
        LyricsLine.LyricsLinePtr lyricsLinePtrA;
        A a10 = this;
        a aVar2 = (a) d10;
        kotlin.jvm.internal.l.g(payloads, "payloads");
        boolean zIsEmpty = payloads.isEmpty();
        LinkedHashSet linkedHashSet = aVar2.f46965y;
        if (zIsEmpty) {
            linkedHashSet.clear();
            a10.l(aVar2, i10);
            return;
        }
        String str3 = i1.f46956h;
        if (payloads.contains(str3)) {
            linkedHashSet.add(str3);
            if (a10.f(i10) == 3) {
                ViewDataBinding viewDataBinding = aVar2.f46962u;
                kotlin.jvm.internal.l.e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
                AbstractC6045o9 abstractC6045o9 = (AbstractC6045o9) viewDataBinding;
                int iF = a10.F(i10, true);
                com.apple.android.music.ttml.j jVar = a10.f45849p;
                LyricsLine.LyricsLineNative lyricsLineNative = (jVar == null || (lyricsLinePtrA = jVar.a(iF)) == null) ? null : lyricsLinePtrA.get();
                if (lyricsLineNative == null) {
                    Objects.toString(a10.f45849p);
                    Objects.toString(lyricsLineNative);
                    return;
                }
                boolean z19 = a10.f46958d;
                FullWidthAlphaGradientFlexboxLayout karaokeLineFlexbox = abstractC6045o9.f73129Y;
                FullWidthAlphaGradientFlexboxLayout bgLineFlexbox = abstractC6045o9.f73128X;
                if (z19) {
                    String htmlLineText = lyricsLineNative.getHtmlLineText();
                    String htmlBackgroundVocalsLineText = lyricsLineNative.getHtmlBackgroundVocalsLineText();
                    String htmlTranslationLineText = lyricsLineNative.getHtmlTranslationLineText();
                    String htmlTranslatedBackgroundVocalsLineText = lyricsLineNative.getHtmlTranslatedBackgroundVocalsLineText();
                    String htmlPronunciationLineText = lyricsLineNative.getHtmlPronunciationLineText();
                    String htmlPronunciationBackgroundVocalsLineText = lyricsLineNative.getHtmlPronunciationBackgroundVocalsLineText();
                    LyricsLine.LyricsLineNative lyricsLineNative2 = lyricsLineNative;
                    if (a10.f46959e) {
                        kotlin.jvm.internal.l.d(htmlPronunciationLineText);
                        if (Gj.A.Q(htmlPronunciationLineText)) {
                            str = str3;
                        } else {
                            kotlin.jvm.internal.l.d(htmlLineText);
                            Locale locale = Locale.ROOT;
                            str = str3;
                            String lowerCase = htmlLineText.toLowerCase(locale);
                            kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
                            String lowerCase2 = htmlPronunciationLineText.toLowerCase(locale);
                            kotlin.jvm.internal.l.f(lowerCase2, "toLowerCase(...)");
                            z12 = lowerCase.equals(lowerCase2) ? false : true;
                        }
                    } else {
                        str = str3;
                    }
                    if (a10.f46959e) {
                        kotlin.jvm.internal.l.d(htmlPronunciationBackgroundVocalsLineText);
                        if (Gj.A.Q(htmlPronunciationBackgroundVocalsLineText)) {
                            z13 = z12;
                        } else {
                            kotlin.jvm.internal.l.d(htmlBackgroundVocalsLineText);
                            Locale locale2 = Locale.ROOT;
                            z13 = z12;
                            String lowerCase3 = htmlBackgroundVocalsLineText.toLowerCase(locale2);
                            kotlin.jvm.internal.l.f(lowerCase3, "toLowerCase(...)");
                            String lowerCase4 = htmlPronunciationBackgroundVocalsLineText.toLowerCase(locale2);
                            kotlin.jvm.internal.l.f(lowerCase4, "toLowerCase(...)");
                            z14 = lowerCase3.equals(lowerCase4) ? false : true;
                        }
                    } else {
                        z13 = z12;
                    }
                    boolean zA3 = com.apple.android.music.utils.L0.a(htmlPronunciationLineText);
                    boolean zA4 = com.apple.android.music.utils.L0.a(htmlPronunciationBackgroundVocalsLineText);
                    kotlin.jvm.internal.l.d(htmlTranslationLineText);
                    if (Gj.A.Q(htmlTranslationLineText)) {
                        z15 = z14;
                    } else {
                        kotlin.jvm.internal.l.d(htmlLineText);
                        Locale locale3 = Locale.ROOT;
                        z15 = z14;
                        String lowerCase5 = htmlLineText.toLowerCase(locale3);
                        kotlin.jvm.internal.l.f(lowerCase5, "toLowerCase(...)");
                        String lowerCase6 = htmlTranslationLineText.toLowerCase(locale3);
                        kotlin.jvm.internal.l.f(lowerCase6, "toLowerCase(...)");
                        z16 = lowerCase5.equals(lowerCase6) ? false : true;
                        kotlin.jvm.internal.l.d(htmlTranslatedBackgroundVocalsLineText);
                        if (Gj.A.Q(htmlTranslatedBackgroundVocalsLineText)) {
                            str2 = htmlLineText;
                        } else {
                            kotlin.jvm.internal.l.d(htmlBackgroundVocalsLineText);
                            Locale locale4 = Locale.ROOT;
                            str2 = htmlLineText;
                            String lowerCase7 = htmlBackgroundVocalsLineText.toLowerCase(locale4);
                            kotlin.jvm.internal.l.f(lowerCase7, "toLowerCase(...)");
                            String lowerCase8 = htmlTranslatedBackgroundVocalsLineText.toLowerCase(locale4);
                            kotlin.jvm.internal.l.f(lowerCase8, "toLowerCase(...)");
                            z17 = lowerCase7.equals(lowerCase8) ? false : true;
                            zA = com.apple.android.music.utils.L0.a(str2);
                            zA2 = com.apple.android.music.utils.L0.a(htmlBackgroundVocalsLineText);
                            sparseArray = a10.f45839d0;
                            if (sparseArray != null || (aVar = sparseArray.get(lyricsLineNative2.getLineId())) == null) {
                                i11 = 5;
                            } else {
                                i11 = aVar.f47119c;
                            }
                            boolean z20 = !(z16 || !z13 || zA == zA3) || (z17 && z15 && zA2 != zA4);
                            c3892f = new C3892f();
                            if (z16 || z20) {
                                i12 = i11;
                                c3892f2 = c3892f;
                                z18 = zA;
                                a10 = this;
                            } else {
                                kotlin.jvm.internal.l.f(karaokeLineFlexbox, "karaokeLineFlexbox");
                                c3892f2 = c3892f;
                                i12 = i11;
                                a10 = this;
                                a10.V(htmlTranslationLineText, karaokeLineFlexbox, R.layout.lyrics_translation_line_karaoke, zA, i12);
                                z18 = zA;
                                karaokeLineFlexbox.measure(View.MeasureSpec.makeMeasureSpec(karaokeLineFlexbox.getWidth(), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(0, 0));
                                karaokeLineFlexbox.w(null, null);
                                c3892f2.invoke(a10.f45825P, karaokeLineFlexbox, Boolean.valueOf(z18));
                            }
                            if (z17 && !z20) {
                                kotlin.jvm.internal.l.f(r16, "bgLineFlexbox");
                                a10.V(htmlTranslatedBackgroundVocalsLineText, r16, R.layout.lyrics_bg_translation_line_karaoke, z18, i12);
                                r16.measure(View.MeasureSpec.makeMeasureSpec(r16.getWidth(), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(0, 0));
                                r16.w(null, null);
                                c3892f2.invoke(a10.f45834Y, r16, Boolean.valueOf(zA2));
                                aVar2.f45871M = bgLineFlexbox.getMeasuredHeight();
                                k10 = a10.f45857y;
                                if (k10 != null) {
                                    k10.f46462a.f46540L0.put(lyricsLineNative2.getLineId(), aVar2.f45871M);
                                }
                            }
                            z11 = z20;
                        }
                        zA = com.apple.android.music.utils.L0.a(str2);
                        zA2 = com.apple.android.music.utils.L0.a(htmlBackgroundVocalsLineText);
                        sparseArray = a10.f45839d0;
                        if (sparseArray != null) {
                            i11 = 5;
                        } else {
                            i11 = 5;
                        }
                        if (z16) {
                        }
                        c3892f = new C3892f();
                        if (z16) {
                            i12 = i11;
                            c3892f2 = c3892f;
                            z18 = zA;
                            a10 = this;
                        } else {
                            i12 = i11;
                            c3892f2 = c3892f;
                            z18 = zA;
                            a10 = this;
                        }
                        if (z17) {
                            kotlin.jvm.internal.l.f(r16, "bgLineFlexbox");
                            a10.V(htmlTranslatedBackgroundVocalsLineText, r16, R.layout.lyrics_bg_translation_line_karaoke, z18, i12);
                            r16.measure(View.MeasureSpec.makeMeasureSpec(r16.getWidth(), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(0, 0));
                            r16.w(null, null);
                            c3892f2.invoke(a10.f45834Y, r16, Boolean.valueOf(zA2));
                            aVar2.f45871M = bgLineFlexbox.getMeasuredHeight();
                            k10 = a10.f45857y;
                            if (k10 != null) {
                                k10.f46462a.f46540L0.put(lyricsLineNative2.getLineId(), aVar2.f45871M);
                            }
                        }
                        z11 = z20;
                    }
                    kotlin.jvm.internal.l.d(htmlTranslatedBackgroundVocalsLineText);
                    if (Gj.A.Q(htmlTranslatedBackgroundVocalsLineText)) {
                        kotlin.jvm.internal.l.d(htmlBackgroundVocalsLineText);
                        Locale locale5 = Locale.ROOT;
                        str2 = htmlLineText;
                        String lowerCase9 = htmlBackgroundVocalsLineText.toLowerCase(locale5);
                        kotlin.jvm.internal.l.f(lowerCase9, "toLowerCase(...)");
                        String lowerCase10 = htmlTranslatedBackgroundVocalsLineText.toLowerCase(locale5);
                        kotlin.jvm.internal.l.f(lowerCase10, "toLowerCase(...)");
                        if (lowerCase9.equals(lowerCase10)) {
                        }
                        zA = com.apple.android.music.utils.L0.a(str2);
                        zA2 = com.apple.android.music.utils.L0.a(htmlBackgroundVocalsLineText);
                        sparseArray = a10.f45839d0;
                        if (sparseArray != null) {
                            i11 = 5;
                        } else {
                            i11 = 5;
                        }
                        if (z16) {
                        }
                        c3892f = new C3892f();
                        if (z16) {
                            i12 = i11;
                            c3892f2 = c3892f;
                            z18 = zA;
                            a10 = this;
                        } else {
                            i12 = i11;
                            c3892f2 = c3892f;
                            z18 = zA;
                            a10 = this;
                        }
                        if (z17) {
                            kotlin.jvm.internal.l.f(r16, "bgLineFlexbox");
                            a10.V(htmlTranslatedBackgroundVocalsLineText, r16, R.layout.lyrics_bg_translation_line_karaoke, z18, i12);
                            r16.measure(View.MeasureSpec.makeMeasureSpec(r16.getWidth(), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(0, 0));
                            r16.w(null, null);
                            c3892f2.invoke(a10.f45834Y, r16, Boolean.valueOf(zA2));
                            aVar2.f45871M = bgLineFlexbox.getMeasuredHeight();
                            k10 = a10.f45857y;
                            if (k10 != null) {
                                k10.f46462a.f46540L0.put(lyricsLineNative2.getLineId(), aVar2.f45871M);
                            }
                        }
                        z11 = z20;
                    } else {
                        str2 = htmlLineText;
                    }
                    zA = com.apple.android.music.utils.L0.a(str2);
                    zA2 = com.apple.android.music.utils.L0.a(htmlBackgroundVocalsLineText);
                    sparseArray = a10.f45839d0;
                    if (sparseArray != null) {
                        i11 = 5;
                    } else {
                        i11 = 5;
                    }
                    if (z16) {
                    }
                    c3892f = new C3892f();
                    if (z16) {
                        i12 = i11;
                        c3892f2 = c3892f;
                        z18 = zA;
                        a10 = this;
                    } else {
                        i12 = i11;
                        c3892f2 = c3892f;
                        z18 = zA;
                        a10 = this;
                    }
                    if (z17) {
                        kotlin.jvm.internal.l.f(r16, "bgLineFlexbox");
                        a10.V(htmlTranslatedBackgroundVocalsLineText, r16, R.layout.lyrics_bg_translation_line_karaoke, z18, i12);
                        r16.measure(View.MeasureSpec.makeMeasureSpec(r16.getWidth(), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(0, 0));
                        r16.w(null, null);
                        c3892f2.invoke(a10.f45834Y, r16, Boolean.valueOf(zA2));
                        aVar2.f45871M = bgLineFlexbox.getMeasuredHeight();
                        k10 = a10.f45857y;
                        if (k10 != null) {
                            k10.f46462a.f46540L0.put(lyricsLineNative2.getLineId(), aVar2.f45871M);
                        }
                    }
                    z11 = z20;
                } else {
                    str = str3;
                    LyricsLine.LyricsLineNative lyricsLineNative3 = lyricsLineNative;
                    C2675b c2675b = new C2675b(1);
                    kotlin.jvm.internal.l.f(karaokeLineFlexbox, "karaokeLineFlexbox");
                    c2675b.invoke(karaokeLineFlexbox, Integer.valueOf(R.id.lyrics_translation_line));
                    kotlin.jvm.internal.l.f(bgLineFlexbox, "bgLineFlexbox");
                    if (((Boolean) c2675b.invoke(bgLineFlexbox, Integer.valueOf(R.id.lyrics_bg_translation_line))).booleanValue()) {
                        z10 = false;
                        bgLineFlexbox.measure(View.MeasureSpec.makeMeasureSpec(bgLineFlexbox.getWidth(), com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(0, 0));
                        aVar2.f45871M = bgLineFlexbox.getMeasuredHeight();
                        com.apple.android.music.player.fragment.K k11 = a10.f45857y;
                        if (k11 != null) {
                            k11.f46462a.f46540L0.put(lyricsLineNative3.getLineId(), aVar2.f45871M);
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
        String str4 = i1.f46957i;
        if (payloads.contains(str4)) {
            linkedHashSet.add(str4);
        } else if (z11) {
            linkedHashSet.remove(str);
            linkedHashSet.add(str4);
        } else {
            O o10 = O.LYRICS;
            if (payloads.contains(o10)) {
                linkedHashSet.add(o10);
            } else {
                O o11 = O.TRANSLITERATION;
                if (!payloads.contains(o11)) {
                    return;
                } else {
                    linkedHashSet.add(o11);
                }
            }
        }
        aVar2.f46964x = null;
        aVar2.f45859A = null;
        a10.l(aVar2, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflater = this.f45847n;
        if (i10 == 1) {
            AbstractC6146u9 abstractC6146u9 = (AbstractC6146u9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_line_writers_credits, viewGroup, false, androidx.databinding.g.f30585b);
            kotlin.jvm.internal.l.d(abstractC6146u9);
            return new a(abstractC6146u9);
        }
        if (i10 != 3) {
            AbstractC6011m9 abstractC6011m9 = (AbstractC6011m9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_line_instrumental, viewGroup, false, androidx.databinding.g.f30585b);
            kotlin.jvm.internal.l.d(abstractC6011m9);
            return new a(abstractC6011m9);
        }
        AbstractC6045o9 abstractC6045o9 = (AbstractC6045o9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_line_karaoke, viewGroup, false, androidx.databinding.g.f30585b);
        abstractC6045o9.o0(Float.valueOf(this.f45812C));
        abstractC6045o9.q0(Float.valueOf(this.f45813D));
        a aVar = new a(abstractC6045o9);
        ConstraintLayout constraintLayout = abstractC6045o9.f73130Z;
        constraintLayout.setTag(R.id.lyrics_line_view_holder, aVar);
        constraintLayout.setOnClickListener(this.f45858z);
        if (this.f45828S <= 0) {
            com.apple.android.music.player.fragment.K k10 = this.f45857y;
            Integer numValueOf = k10 != null ? Integer.valueOf(k10.f46462a.f46566l0.f71504d0.getWidth()) : null;
            if (numValueOf == null || numValueOf.intValue() <= 0) {
                throw new IllegalStateException("Unable to get the width (" + numValueOf + ") of the parent recyclerView. Something is very wrong.");
            }
            View view = abstractC6045o9.f73129Y;
            int paddingEnd = 0;
            while (view != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int marginStart = layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).getMarginStart() : 0;
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                paddingEnd += view.getPaddingEnd() + view.getPaddingStart() + marginStart + (layoutParams2 instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams2).getMarginEnd() : 0);
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            this.f45828S = numValueOf.intValue() - paddingEnd;
        }
        BagConfig bagConfigB = C1151a.b();
        if ((bagConfigB != null ? bagConfigB.getLyricsShareSignaturePrefix() : null) != null) {
            constraintLayout.setOnLongClickListener(this.f45846m);
        }
        aVar.f45869K = new ConsumableEventObserver<>(new C3964s(this, 0, aVar), new com.apple.android.music.common.fragment.h(this, 1, aVar));
        aVar.f45870L = new ConsumableEventObserver<>(new O.X0(this, 3, aVar), new U5.J(this, 3, aVar));
        return aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void o(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.g(recyclerView, "recyclerView");
        w();
        this.f45823N = null;
    }

    public final float o0(Resources resources, int i10) {
        float f10;
        PlayerLyricsViewModel.a aVar;
        if (this.f45828S <= 0) {
            throw new IllegalArgumentException("mKaraokeLineEffectiveWidth not yet initialized!");
        }
        SparseArray<PlayerLyricsViewModel.a> sparseArray = this.f45839d0;
        LyricsAgent.LyricsAgentNative.b bVar = (sparseArray == null || (aVar = sparseArray.get(i10)) == null) ? null : aVar.f47118b;
        LyricsAgent.LyricsAgentNative.b bVar2 = LyricsAgent.LyricsAgentNative.b.Person;
        boolean z10 = false;
        boolean z11 = bVar != bVar2;
        if (bVar == bVar2 && this.f45840e0 > 1) {
            z10 = true;
        }
        float f11 = this.f45828S;
        if (g0() && (z11 || z10)) {
            ThreadLocal<TypedValue> threadLocal = p253m2.g.f65057a;
            f10 = resources.getFloat(R.dimen.lyrics_karaoke_duet_line_width_percent);
        } else {
            f10 = 1.0f;
        }
        return f11 * f10;
    }

    public final boolean p0(int i10) {
        return this.f45852s.contains(Integer.valueOf(i10)) && !this.f45851r.contains(Integer.valueOf(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(RecyclerView.D d10) {
        a holder = (a) d10;
        kotlin.jvm.internal.l.g(holder, "holder");
        ViewDataBinding viewDataBinding = holder.f46962u;
        if (viewDataBinding instanceof AbstractC6011m9) {
            w();
            return;
        }
        if (viewDataBinding instanceof AbstractC6045o9) {
            holder.f46963v = null;
            holder.f45873z = null;
            holder.w = null;
            holder.f46964x = null;
            holder.f45859A = null;
            if (holder.f45860B != null) {
                holder.c();
                Animator animator = holder.f45860B;
                if (animator != null) {
                    animator.cancel();
                }
            }
            if (holder.f45861C != null) {
                holder.c();
                Animator animator2 = holder.f45861C;
                if (animator2 != null) {
                    animator2.cancel();
                }
            }
            holder.f45862D = false;
            holder.f45863E = false;
            holder.f45864F = null;
            ConsumableEventObserver<PlayerLyricsViewModel.e> consumableEventObserver = holder.f45869K;
            androidx.lifecycle.H<com.apple.android.music.player.viewmodel.a<PlayerLyricsViewModel.e>> h3 = this.f45844j;
            if (consumableEventObserver != null) {
                h3.removeObserver(consumableEventObserver);
            }
            ConsumableEventObserver<PlayerLyricsViewModel.e> consumableEventObserver2 = holder.f45870L;
            if (consumableEventObserver2 != null) {
                h3.removeObserver(consumableEventObserver2);
            }
            ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap = holder.f45865G;
            if (arrayMap != null) {
                arrayMap.clear();
            }
            holder.f45865G = null;
            ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap2 = holder.f45866H;
            if (arrayMap2 != null) {
                arrayMap2.clear();
            }
            holder.f45866H = null;
            ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap3 = holder.f45867I;
            if (arrayMap3 != null) {
                arrayMap3.clear();
            }
            holder.f45867I = null;
            ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap4 = holder.f45868J;
            if (arrayMap4 != null) {
                arrayMap4.clear();
            }
            holder.f45868J = null;
            holder.f45871M = 0;
            holder.f45872N = null;
            ((AbstractC6045o9) viewDataBinding).p0(Boolean.FALSE);
            if (viewDataBinding.v()) {
                viewDataBinding.n();
            }
        }
    }

    public final kotlin.Pair<Integer, LyricsAgent.LyricsAgentNative.b> s0(SparseArray<PlayerLyricsViewModel.a> sparseArray, String str, int i10) {
        int i11;
        LyricsLine.LyricsLinePtr lyricsLinePtrA;
        LyricsLine.LyricsLineNative lyricsLineNative;
        LyricsLine.LyricsLinePtr lyricsLinePtrA2;
        LyricsLine.LyricsLineNative lyricsLineNative2;
        SongInfo.SongInfoNative songInfoNative;
        LyricsAgent.LyricsAgentPtr agent;
        LyricsAgent.LyricsAgentNative lyricsAgentNative;
        int i12 = 1;
        String htmlLineText = null;
        if (TextUtils.isEmpty(str)) {
            return new kotlin.Pair<>(1, null);
        }
        SongInfo.SongInfoPtr songInfoPtr = this.f45848o;
        LyricsAgent.LyricsAgentNative.b type = (songInfoPtr == null || (songInfoNative = songInfoPtr.get()) == null || (agent = songInfoNative.getAgent(str)) == null || (lyricsAgentNative = agent.get()) == null) ? null : lyricsAgentNative.getType();
        int i13 = 6;
        if (i10 <= 0) {
            int i14 = type == null ? -1 : b.f45874a[type.ordinal()];
            if (i14 == 1) {
                i12 = 5;
            } else if (i14 == 2) {
                i12 = 6;
            }
            return new kotlin.Pair<>(Integer.valueOf(i12), type);
        }
        if (type == LyricsAgent.LyricsAgentNative.b.Group) {
            return new kotlin.Pair<>(1, type);
        }
        int i15 = i10 - 1;
        PlayerLyricsViewModel.a aVar = sparseArray.get(i15);
        if (aVar == null || (i11 = aVar.f47119c) == 1) {
            return s0(sparseArray, str, i15);
        }
        if (str.equals(aVar.f47117a)) {
            return new kotlin.Pair<>(Integer.valueOf(i11), type);
        }
        com.apple.android.music.ttml.j jVar = this.f45849p;
        String htmlLineText2 = (jVar == null || (lyricsLinePtrA2 = jVar.a(i10)) == null || (lyricsLineNative2 = lyricsLinePtrA2.get()) == null) ? null : lyricsLineNative2.getHtmlLineText();
        com.apple.android.music.ttml.j jVar2 = this.f45849p;
        if (jVar2 != null && (lyricsLinePtrA = jVar2.a(i15)) != null && (lyricsLineNative = lyricsLinePtrA.get()) != null) {
            htmlLineText = lyricsLineNative.getHtmlLineText();
        }
        boolean zA = com.apple.android.music.utils.L0.a(htmlLineText2);
        boolean zA2 = com.apple.android.music.utils.L0.a(htmlLineText);
        if (i11 != 5 ? zA2 == zA : zA2 != zA) {
            i13 = 5;
        }
        return new kotlin.Pair<>(Integer.valueOf(i13), type);
    }

    public final void t0(FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout, boolean z10, boolean z11, boolean z12, int i10) {
        boolean z13;
        View childAt;
        boolean z14 = true;
        List<Ud.c> flexLines = fullWidthAlphaGradientFlexboxLayout.getFlexLines();
        kotlin.jvm.internal.l.d(flexLines);
        int iS = p042bi.o.s(flexLines);
        int i11 = 0;
        int i12 = 0;
        for (Object obj : flexLines) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                p042bi.o.z();
                throw null;
            }
            Ud.c cVar = (Ud.c) obj;
            if (z12 && i12 == iS) {
                View childAt2 = fullWidthAlphaGradientFlexboxLayout.getChildAt(i11);
                fullWidthAlphaGradientFlexboxLayout.removeViewAt(i11);
                fullWidthAlphaGradientFlexboxLayout.addView(childAt2);
                z13 = z14;
            } else {
                AbstractC6180w9 abstractC6180w9 = (AbstractC6180w9) androidx.databinding.g.d(this.f45847n, R.layout.lyrics_pronunciation_mixed_rtl_ltr, fullWidthAlphaGradientFlexboxLayout, z14, androidx.databinding.g.f30585b);
                abstractC6180w9.o0(z10);
                abstractC6180w9.p0(z11);
                LinearLayout mixedRtlLtrPronunciation = abstractC6180w9.f73778Z;
                LinearLayout mixedRtlLtrLyrics = abstractC6180w9.f73777Y;
                z13 = z14;
                if (i10 == 6) {
                    kotlin.jvm.internal.l.f(mixedRtlLtrLyrics, "mixedRtlLtrLyrics");
                    ViewGroup.LayoutParams layoutParams = mixedRtlLtrLyrics.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    }
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                    layoutParams2.gravity = z10 ? 3 : 5;
                    mixedRtlLtrLyrics.setLayoutParams(layoutParams2);
                    kotlin.jvm.internal.l.f(mixedRtlLtrPronunciation, "mixedRtlLtrPronunciation");
                    ViewGroup.LayoutParams layoutParams3 = mixedRtlLtrPronunciation.getLayoutParams();
                    if (layoutParams3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    }
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                    layoutParams4.gravity = z10 ? 3 : 5;
                    mixedRtlLtrPronunciation.setLayoutParams(layoutParams4);
                } else {
                    kotlin.jvm.internal.l.f(mixedRtlLtrLyrics, "mixedRtlLtrLyrics");
                    ViewGroup.LayoutParams layoutParams5 = mixedRtlLtrLyrics.getLayoutParams();
                    if (layoutParams5 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    }
                    LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
                    layoutParams6.gravity = z10 ? 5 : 3;
                    mixedRtlLtrLyrics.setLayoutParams(layoutParams6);
                    kotlin.jvm.internal.l.f(mixedRtlLtrPronunciation, "mixedRtlLtrPronunciation");
                    ViewGroup.LayoutParams layoutParams7 = mixedRtlLtrPronunciation.getLayoutParams();
                    if (layoutParams7 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                    }
                    LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
                    layoutParams8.gravity = z10 ? 5 : 3;
                    mixedRtlLtrPronunciation.setLayoutParams(layoutParams8);
                }
                ArrayList arrayList = new ArrayList();
                int i14 = cVar.f22634h;
                for (int i15 = i11; i15 < i14; i15++) {
                    View childAt3 = fullWidthAlphaGradientFlexboxLayout.getChildAt(i15);
                    kotlin.jvm.internal.l.f(childAt3, "getChildAt(...)");
                    arrayList.add(childAt3);
                }
                fullWidthAlphaGradientFlexboxLayout.removeViews(0, cVar.f22634h);
                for (Object obj2 : arrayList) {
                    kotlin.jvm.internal.l.f(obj2, "next(...)");
                    View view = (View) obj2;
                    ViewDataBinding viewDataBindingO = ViewDataBinding.o(view);
                    AbstractC6214y9 abstractC6214y9 = viewDataBindingO instanceof AbstractC6214y9 ? (AbstractC6214y9) viewDataBindingO : null;
                    if (abstractC6214y9 != null) {
                        LinearLayout lyricsPronunciationVerticalContainer = abstractC6214y9.f73945X;
                        kotlin.jvm.internal.l.f(lyricsPronunciationVerticalContainer, "lyricsPronunciationVerticalContainer");
                        View view2 = (View) Fj.t.E(new p468x2.H(lyricsPronunciationVerticalContainer));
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
                        Unit unit = Unit.f62964a;
                    }
                }
            }
            i12 = i13;
            z14 = z13;
            i11 = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x011c  */
    public final void u0(a aVar, int i10) {
        FullWidthAlphaGradientFlexboxLayout fullWidthAlphaGradientFlexboxLayout;
        boolean z10;
        String lowerCase;
        int i11;
        aVar.f45872N = null;
        ArrayMap<Integer, PlayerLyricsViewModel.e>[] arrayMapArr = {aVar.f45865G, aVar.f45866H};
        boolean z11 = false;
        int i12 = 0;
        while (i12 < 2) {
            ArrayMap<Integer, PlayerLyricsViewModel.e> arrayMap = arrayMapArr[i12];
            if (arrayMap != null && !arrayMap.isEmpty()) {
                boolean z12 = arrayMap == aVar.f45866H ? true : z11;
                ViewDataBinding viewDataBinding = aVar.f46962u;
                if (z12) {
                    kotlin.jvm.internal.l.e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
                    fullWidthAlphaGradientFlexboxLayout = ((AbstractC6045o9) viewDataBinding).f73128X;
                } else {
                    kotlin.jvm.internal.l.e(viewDataBinding, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsLineKaraokeBinding");
                    fullWidthAlphaGradientFlexboxLayout = ((AbstractC6045o9) viewDataBinding).f73129Y;
                }
                kotlin.jvm.internal.l.d(fullWidthAlphaGradientFlexboxLayout);
                int[] iArr = !z12 ? this.f45825P : this.f45834Y;
                String str = !z12 ? aVar.f46963v : aVar.f45873z;
                boolean zA = com.apple.android.music.utils.L0.a(str);
                if (z12) {
                    this.f45856x.remove(i10);
                } else {
                    this.w.remove(i10);
                }
                for (PlayerLyricsViewModel.e eVar : arrayMap.values()) {
                    eVar.f47138q = true;
                    C1094b<Animator> c1094b = eVar.f47137p;
                    if (!c1094b.isEmpty() && (i11 = c1094b.f3586c - 1) >= 0) {
                        while (true) {
                            int i13 = i11 - 1;
                            c1094b.d(i11).end();
                            if (i13 < 0) {
                                break;
                            } else {
                                i11 = i13;
                            }
                        }
                    }
                    eVar.f47138q = z11;
                    Animator animator = eVar.f47136o;
                    if (animator != null) {
                        animator.cancel();
                    }
                    for (ViewDataBinding viewDataBinding2 : i0(eVar, z12)) {
                        if (viewDataBinding2 instanceof G9) {
                            CustomTextView customTextView = ((G9) viewDataBinding2).f70014X;
                            customTextView.setTranslationX(0.0f);
                            customTextView.setTranslationY(0.0f);
                        } else {
                            kotlin.jvm.internal.l.e(viewDataBinding2, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding");
                            CustomTextView customTextView2 = ((E9) viewDataBinding2).f69869X;
                            customTextView2.setTranslationX(0.0f);
                            customTextView2.setTranslationY(0.0f);
                        }
                        z11 = false;
                    }
                }
                C3957o c3957o = new C3957o(iArr, 0);
                c3957o.invoke(fullWidthAlphaGradientFlexboxLayout.x(FullWidthAlphaGradientFlexboxLayout.b.TOP), Boolean.valueOf(zA));
                String str2 = !z12 ? aVar.f46964x : aVar.f45859A;
                if (this.f46959e && str2 != null && !Gj.A.Q(str2)) {
                    if (str != null) {
                        lowerCase = str.toLowerCase(Locale.ROOT);
                        kotlin.jvm.internal.l.f(lowerCase, "toLowerCase(...)");
                    } else {
                        lowerCase = null;
                    }
                    String lowerCase2 = str2.toLowerCase(Locale.ROOT);
                    kotlin.jvm.internal.l.f(lowerCase2, "toLowerCase(...)");
                    z10 = kotlin.jvm.internal.l.c(lowerCase, lowerCase2) ? false : true;
                }
                boolean zA2 = com.apple.android.music.utils.L0.a(str2);
                if (z10) {
                    c3957o.invoke(fullWidthAlphaGradientFlexboxLayout.x(FullWidthAlphaGradientFlexboxLayout.b.BOTTOM), Boolean.valueOf(zA2));
                }
            }
            i12++;
            z11 = false;
        }
    }

    public final ArrayList v0(String str, boolean z10, ViewGroup viewGroup, int i10, p308oi.l lVar, p308oi.p pVar) {
        LayoutInflater layoutInflater;
        boolean z11;
        boolean z12 = true;
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        int i11 = 0;
        boolean z13 = false;
        while (true) {
            layoutInflater = this.f45847n;
            if (i11 >= length) {
                break;
            }
            char cCharAt = str.charAt(i11);
            if (C1149a.q(cCharAt) || !Character.isLetterOrDigit(cCharAt)) {
                z11 = z12;
                sb2.append(cCharAt);
            } else if (z13) {
                ViewDataBinding viewDataBindingD = androidx.databinding.g.d(layoutInflater, i10, viewGroup, z12, androidx.databinding.g.f30585b);
                viewDataBindingD.n();
                if (z10) {
                    ((CustomTextView) lVar.invoke(viewDataBindingD)).setSmoothScalingPaintFlags(z12);
                }
                z11 = z12;
                ((CustomTextView) lVar.invoke(viewDataBindingD)).setTextFuture(p430v2.b.a(sb2.toString(), B2.f.a((TextView) lVar.invoke(viewDataBindingD))));
                arrayList.add(viewDataBindingD);
                String string = sb2.toString();
                kotlin.jvm.internal.l.f(string, "toString(...)");
                pVar.invoke(viewDataBindingD, string);
                sb2.setLength(0);
                sb2.append(cCharAt);
            } else {
                z11 = z12;
                sb2.append(cCharAt);
                Unit unit = Unit.f62964a;
                z13 = z11;
            }
            i11++;
            z12 = z11;
            length = length;
        }
        boolean z14 = z12;
        if (sb2.length() > 0) {
            ViewDataBinding viewDataBindingD2 = androidx.databinding.g.d(layoutInflater, i10, viewGroup, z14, androidx.databinding.g.f30585b);
            viewDataBindingD2.n();
            if (z10) {
                ((CustomTextView) lVar.invoke(viewDataBindingD2)).setSmoothScalingPaintFlags(z14);
            }
            ((CustomTextView) lVar.invoke(viewDataBindingD2)).setTextFuture(p430v2.b.a(sb2.toString(), B2.f.a((TextView) lVar.invoke(viewDataBindingD2))));
            arrayList.add(viewDataBindingD2);
            String string2 = sb2.toString();
            kotlin.jvm.internal.l.f(string2, "toString(...)");
            pVar.invoke(viewDataBindingD2, string2);
        }
        return arrayList;
    }

    @Override // com.apple.android.music.player.i1
    public final void w() {
        AnimatorSet animatorSet = this.f45821L;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f45821L = null;
        this.f45822M = null;
    }

    @Override // com.apple.android.music.player.i1
    public final TreeSet x() {
        return new TreeSet((SortedSet) this.f45851r);
    }

    @Override // com.apple.android.music.player.i1
    public final com.apple.android.music.ttml.j y() {
        com.apple.android.music.ttml.j jVar = this.f45849p;
        kotlin.jvm.internal.l.d(jVar);
        return jVar;
    }

    @Override // com.apple.android.music.player.i1
    public final SongInfo.SongInfoPtr z() {
        return this.f45848o;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f45877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ N7.b f45878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ PlayerLyricsViewModel.e f45879c;

        public d(N7.b bVar, PlayerLyricsViewModel.e eVar) {
            this.f45878b = bVar;
            this.f45879c = eVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            this.f45877a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animation) {
            kotlin.jvm.internal.l.g(animation, "animation");
            if (this.f45877a) {
                return;
            }
            PlayerLyricsViewModel.e eVar = this.f45879c;
            a aVar = new a(eVar, eVar);
            N7.b bVar = this.f45878b;
            bVar.addListener(aVar);
            bVar.start();
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class a implements Animator.AnimatorListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ PlayerLyricsViewModel.e f45880a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ PlayerLyricsViewModel.e f45881b;

            public a(PlayerLyricsViewModel.e eVar, PlayerLyricsViewModel.e eVar2) {
                this.f45880a = eVar;
                this.f45881b = eVar2;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator anim) {
                PlayerLyricsViewModel.e eVar = this.f45880a;
                kotlin.jvm.internal.l.g(anim, "anim");
                eVar.f47137p.remove(anim);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator anim) {
                PlayerLyricsViewModel.e eVar = this.f45881b;
                kotlin.jvm.internal.l.g(anim, "anim");
                eVar.f47137p.add(anim);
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
