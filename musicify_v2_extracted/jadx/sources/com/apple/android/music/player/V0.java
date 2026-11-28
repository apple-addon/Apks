package com.apple.android.music.player;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.provider.Settings;
import android.util.Pair;
import android.util.Property;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import kotlin.Unit;
import p042bi.C3140d;
import p338q8.AbstractC5977k9;
import p338q8.AbstractC6011m9;
import p338q8.AbstractC6146u9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V0 extends i1<j> {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final /* synthetic */ int f46246D = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public AnimatorSet f46247A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public ValueAnimator f46248B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public ValueAnimator f46249C;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LayoutInflater f46250j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e1 f46251k;
    public SongInfo.SongInfoPtr l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.apple.android.music.ttml.j f46252m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.apple.android.music.player.fragment.K f46255p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final W0 f46256q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final PlayerLyricsViewFragment.s f46257r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f46258s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f46259t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f46260u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float f46261v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f46263y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f46264z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final TreeSet<Integer> f46253n = new TreeSet<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final TreeSet<Integer> f46254o = new TreeSet<>();
    public int w = -1;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f46262x = -1;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            PlayerLyricsViewFragment playerLyricsViewFragment = V0.this.f46255p.f46462a;
            if (playerLyricsViewFragment.f46570n0.B()) {
                return;
            }
            PlayerLyricsViewFragment.d2(playerLyricsViewFragment, -500);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            PlayerLyricsViewFragment.d2(V0.this.f46255p.f46462a, -1300);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ConstraintLayout f46266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AbstractC6011m9 f46267b;

        public b(ConstraintLayout constraintLayout, AbstractC6011m9 abstractC6011m9) {
            this.f46266a = constraintLayout;
            this.f46267b = abstractC6011m9;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ConstraintLayout constraintLayout = this.f46266a;
            constraintLayout.setScaleX(1.0f);
            constraintLayout.setScaleY(1.0f);
            constraintLayout.setAlpha(1.0f);
            AbstractC6011m9 abstractC6011m9 = this.f46267b;
            ImageView[] imageViewArr = {abstractC6011m9.f72959X, abstractC6011m9.f72960Y, abstractC6011m9.f72961Z};
            int iW = V0.this.W();
            for (int i10 = 0; i10 < 3; i10++) {
                ImageView imageView = imageViewArr[i10];
                imageView.setAlpha(1.0f);
                imageView.setImageTintList(ColorStateList.valueOf(iW));
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f46269a;

        public c(j jVar) {
            this.f46269a = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            j jVar = this.f46269a;
            jVar.f46283z = null;
            jVar.f46281A = false;
            X0 x10 = jVar.f46282B;
            if (x10 != null) {
                x10.run();
                jVar.f46282B = null;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            j jVar = this.f46269a;
            jVar.f46283z = animator;
            jVar.f46281A = true;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f46270a;

        public d(j jVar) {
            this.f46270a = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            j jVar = this.f46270a;
            jVar.f46283z = null;
            X0 x10 = jVar.f46282B;
            if (x10 != null) {
                x10.run();
                jVar.f46282B = null;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.f46270a.f46283z = animator;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class e implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArgbEvaluator f46271a = new ArgbEvaluator();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46272b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f46273c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ImageView f46274d;

        public e(int i10, int i11, ImageView imageView) {
            this.f46272b = i10;
            this.f46273c = i11;
            this.f46274d = imageView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f46274d.setImageTintList(ColorStateList.valueOf(((Integer) this.f46271a.evaluate(((Float) valueAnimator.getAnimatedValue()).floatValue(), Integer.valueOf(this.f46272b), Integer.valueOf(this.f46273c))).intValue()));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class f implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArgbEvaluator f46275a = new ArgbEvaluator();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f46276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f46277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ ImageView f46278d;

        public f(int i10, int i11, ImageView imageView) {
            this.f46276b = i10;
            this.f46277c = i11;
            this.f46278d = imageView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f46278d.setImageTintList(ColorStateList.valueOf(((Integer) this.f46275a.evaluate(((Float) valueAnimator.getAnimatedValue()).floatValue(), Integer.valueOf(this.f46276b), Integer.valueOf(this.f46277c))).intValue()));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class g extends AnimatorListenerAdapter {
        public g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            V0.this.f46248B = null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class h implements p308oi.l<View, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f46280a;

        public h(boolean z10) {
            this.f46280a = z10;
        }

        @Override // p308oi.l
        public final Unit invoke(View view) {
            float width;
            View view2 = view;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            int height = (((view2.getHeight() - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin) - view2.getPaddingTop()) - view2.getPaddingBottom();
            if (this.f46280a) {
                width = (view2.getWidth() - marginLayoutParams.rightMargin) - view2.getPaddingRight();
            } else {
                width = view2.getPaddingLeft() + marginLayoutParams.leftMargin;
            }
            view2.setPivotX(width);
            view2.setPivotY((height / 2.0f) + view2.getPaddingTop() + marginLayoutParams.topMargin);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class i extends AnimatorListenerAdapter {
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            ((ObjectAnimator) animator).setValues(PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 1.2f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 1.2f, 1.0f));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class j extends i1.b {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public boolean f46281A;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public X0 f46282B;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public Animator f46283z;
    }

    public V0(Context context, e1 e1Var, PlayerLyricsViewFragment.s sVar) {
        this.f46250j = LayoutInflater.from(context);
        this.f46251k = e1Var;
        this.f46257r = sVar;
        u(true);
        Resources resources = context.getResources();
        ThreadLocal<TypedValue> threadLocal = p253m2.g.f65057a;
        this.f46260u = resources.getFloat(R.dimen.lyrics_line_scale_highlight);
        this.f46261v = context.getResources().getFloat(R.dimen.lyrics_line_scale_normal);
        this.f46256q = new W0(this);
    }

    public static boolean X() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return Settings.Global.getFloat(AppleMusicApplication.a.a().getContentResolver(), "transition_animation_scale", 1.0f) == 0.0f && Settings.Global.getFloat(AppleMusicApplication.a.a().getContentResolver(), "window_animation_scale", 1.0f) == 0.0f;
    }

    @Override // com.apple.android.music.player.i1
    public final boolean B() {
        return false;
    }

    @Override // com.apple.android.music.player.i1
    public final boolean D() {
        return this.f46259t;
    }

    @Override // com.apple.android.music.player.i1
    public final int F(int i10, boolean z10) {
        int i11 = this.f46262x;
        if (i11 != -1 && i10 >= i11) {
            return z10 ? i10 - 1 : i10 + 1;
        }
        return i10;
    }

    @Override // com.apple.android.music.player.i1
    public final void G(RecyclerView.D d10) {
        boolean z10 = d10 instanceof j;
        if (z10) {
            ViewDataBinding viewDataBinding = ((j) d10).f46962u;
            if ((viewDataBinding instanceof AbstractC6011m9) && this.f46252m != null) {
                AbstractC6011m9 abstractC6011m9 = (AbstractC6011m9) viewDataBinding;
                ArrayList arrayList = new ArrayList();
                arrayList.add(abstractC6011m9.f72959X);
                arrayList.add(abstractC6011m9.f72960Y);
                arrayList.add(abstractC6011m9.f72961Z);
                boolean zA = com.apple.android.music.utils.L0.a(this.f46252m.a(0).get().getHtmlLineText());
                int iW = W();
                if (zA) {
                    Collections.reverse(arrayList);
                }
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ImageView imageView = (ImageView) arrayList.get(i10);
                    imageView.setImageTintList(ColorStateList.valueOf(iW));
                    imageView.setAlpha(0.0f);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, 0.0f, 1.0f);
                    objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
                    objectAnimatorOfFloat.setDuration(750L);
                    objectAnimatorOfFloat.setStartDelay(i10 * 50);
                    objectAnimatorOfFloat.start();
                }
                return;
            }
        }
        if (z10) {
            j jVar = (j) d10;
            ViewDataBinding viewDataBinding2 = jVar.f46962u;
            if (viewDataBinding2 instanceof AbstractC5977k9) {
                int iF = F(d10.d(), true);
                if (!this.f46254o.contains(Integer.valueOf(iF)) || this.f46253n.contains(Integer.valueOf(iF))) {
                    T(jVar, iF);
                } else {
                    if (jVar.f46283z != null) {
                        return;
                    }
                    ((AbstractC5977k9) viewDataBinding2).p0(Boolean.FALSE);
                }
            }
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void H(RecyclerView.D d10) {
        com.apple.android.music.ttml.j jVar;
        boolean z10 = d10 instanceof j;
        if (z10) {
            j jVar2 = (j) d10;
            if (jVar2.f46962u instanceof AbstractC5977k9) {
                T(jVar2, F(d10.d(), true));
                return;
            }
        }
        if (z10) {
            ViewDataBinding viewDataBinding = ((j) d10).f46962u;
            if (!(viewDataBinding instanceof AbstractC6011m9) || (jVar = this.f46252m) == null) {
                return;
            }
            U((AbstractC6011m9) viewDataBinding, com.apple.android.music.utils.L0.a(jVar.a(0).get().getHtmlLineText()));
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void I(RecyclerView.D d10) {
        if (d10 instanceof j) {
            j jVar = (j) d10;
            if (jVar.f46962u instanceof AbstractC5977k9) {
                T(jVar, F(d10.d(), true));
            }
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void J() {
        AnimatorSet animatorSet = this.f46247A;
        if (animatorSet != null) {
            animatorSet.pause();
        }
        ValueAnimator valueAnimator = this.f46249C;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void K() {
        AnimatorSet animatorSet = this.f46247A;
        if (animatorSet != null) {
            animatorSet.pause();
        }
        ValueAnimator valueAnimator = this.f46249C;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void L() {
        AnimatorSet animatorSet = this.f46247A;
        if (animatorSet != null) {
            animatorSet.resume();
        }
        ValueAnimator valueAnimator = this.f46249C;
        if (valueAnimator != null) {
            valueAnimator.resume();
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void M(RecyclerView.D d10) {
        if ((d10 instanceof j) && (((j) d10).f46962u instanceof AbstractC6011m9)) {
            w();
            com.apple.android.music.player.fragment.K k10 = this.f46255p;
            if (k10 != null) {
                d10.getClass();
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
        if (d10 instanceof j) {
            ViewDataBinding viewDataBinding = ((j) d10).f46962u;
            if (!(viewDataBinding instanceof AbstractC6011m9) || this.f46252m == null) {
                return;
            }
            com.apple.android.music.player.fragment.K k10 = this.f46255p;
            if (k10 != null) {
                PlayerLyricsViewFragment playerLyricsViewFragment = k10.f46462a;
                playerLyricsViewFragment.f46566l0.f71504d0.y0();
                playerLyricsViewFragment.f46574q0.f46625h0 = false;
            }
            boolean zA = com.apple.android.music.utils.L0.a(this.f46252m.a(0).get().getHtmlLineText());
            AbstractC6011m9 abstractC6011m9 = (AbstractC6011m9) viewDataBinding;
            ConstraintLayout constraintLayout = abstractC6011m9.f72962a0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) constraintLayout.getLayoutParams();
            int height = (((constraintLayout.getHeight() - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin) - constraintLayout.getPaddingTop()) - constraintLayout.getPaddingBottom();
            constraintLayout.setPivotX(!zA ? constraintLayout.getPaddingLeft() + marginLayoutParams.leftMargin : (constraintLayout.getWidth() - marginLayoutParams.rightMargin) - constraintLayout.getPaddingRight());
            constraintLayout.setPivotY((height / 2.0f) + constraintLayout.getPaddingTop() + marginLayoutParams.topMargin);
            Property property = View.SCALE_X;
            PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) property, constraintLayout.getScaleX(), 1.2f);
            Property property2 = View.SCALE_Y;
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(constraintLayout, propertyValuesHolderOfFloat, PropertyValuesHolder.ofFloat((Property<?, Float>) property2, constraintLayout.getScaleY(), 1.2f));
            objectAnimatorOfPropertyValuesHolder.setInterpolator(new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f));
            objectAnimatorOfPropertyValuesHolder.setDuration(750L);
            ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(constraintLayout, PropertyValuesHolder.ofFloat((Property<?, Float>) property, 0.5f), PropertyValuesHolder.ofFloat((Property<?, Float>) property2, 0.5f));
            objectAnimatorOfPropertyValuesHolder2.setInterpolator(new PathInterpolator(0.25f, 0.0f, 1.0f, 0.2f));
            objectAnimatorOfPropertyValuesHolder2.setDuration(250L);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout, (Property<ConstraintLayout, Float>) View.ALPHA, 0.0f);
            objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.25f, 0.0f, 1.0f, 0.2f));
            objectAnimatorOfFloat.setDuration(250L);
            AnimatorSet animatorSet = new AnimatorSet();
            AnimatorSet.Builder builderAfter = animatorSet.play(objectAnimatorOfPropertyValuesHolder2).with(objectAnimatorOfFloat).after(objectAnimatorOfPropertyValuesHolder);
            ValueAnimator valueAnimator = this.f46248B;
            if (valueAnimator != null) {
                builderAfter.after(valueAnimator);
            }
            animatorSet.addListener(new b(constraintLayout, abstractC6011m9));
            animatorSet.start();
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void P(List list, int i10, Pair... pairArr) {
        HashMap map;
        boolean zIsEmpty = list.isEmpty();
        TreeSet<Integer> treeSet = this.f46253n;
        if (zIsEmpty || !i1.E(treeSet, list)) {
            if (pairArr.length > 0) {
                map = new HashMap();
                for (Pair pair : pairArr) {
                    if (pair != null) {
                        map.put((i1.a) pair.first, pair.second);
                    }
                }
            } else {
                map = null;
            }
            if (list.isEmpty() && i10 >= 7000) {
                this.w = i10 - 800;
                int i11 = this.f46262x;
                this.f46262x = -1;
                if (map != null) {
                    i1.a aVar = i1.a.PLAYBACK_POSITION;
                    if (map.containsKey(aVar) && (map.get(aVar) instanceof Long) && this.f46252m != null) {
                        long jLongValue = ((Long) map.get(aVar)).longValue();
                        int iB = this.f46252m.b();
                        for (int i12 = 0; i12 < iB; i12++) {
                            LyricsLine.LyricsLineNative lyricsLineNative = this.f46252m.a(i12).get();
                            if (jLongValue < lyricsLineNative.getBegin()) {
                                this.f46262x = i12;
                                lyricsLineNative.getBegin();
                                break;
                            }
                        }
                    }
                }
                int i13 = this.f46262x;
                if (i13 != -1) {
                    if (i13 == i11) {
                        if (System.currentTimeMillis() - this.f46263y >= 4000) {
                            this.f46249C = null;
                            this.f46263y = System.currentTimeMillis();
                            h(this.f46262x);
                            return;
                        }
                        return;
                    }
                    if (i11 != -1) {
                        j(i11);
                    }
                    this.f46249C = null;
                    this.f46263y = System.currentTimeMillis();
                    this.f33237a.e(this.f46262x, 1);
                    com.apple.android.music.player.fragment.K k10 = this.f46255p;
                    if (k10 != null) {
                        int i14 = this.f46262x;
                        k10.b(i14, i14);
                    }
                } else if (i11 != -1) {
                    this.f46249C = null;
                    h(i11);
                    j(i11);
                }
            } else if (this.f46262x != -1 && (map == null || !map.containsKey(i1.a.PAUSE_REQUESTED))) {
                this.f46249C = null;
                int i15 = this.f46262x;
                this.f46262x = -1;
                h(i15);
                j(i15);
            }
            if (map == null || !map.containsKey(i1.a.PAUSE_REQUESTED)) {
                TreeSet<Integer> treeSet2 = this.f46254o;
                treeSet2.clear();
                treeSet2.addAll(treeSet);
                treeSet.clear();
                treeSet.addAll(list);
                if (this.f46255p != null) {
                    if (treeSet.isEmpty()) {
                        if (!treeSet2.isEmpty()) {
                            Iterator<Integer> it = treeSet2.iterator();
                            while (it.hasNext()) {
                                h(F(it.next().intValue(), false));
                            }
                        }
                        this.f46255p.b(-1, -1);
                        return;
                    }
                    TreeSet treeSet3 = new TreeSet((SortedSet) treeSet2);
                    treeSet3.addAll(treeSet);
                    HashSet hashSet = new HashSet(treeSet2);
                    hashSet.retainAll(treeSet);
                    if (!hashSet.isEmpty() && treeSet.last().intValue() > treeSet2.last().intValue() && !i1.A(treeSet)) {
                        this.f46255p.b(treeSet.last().intValue(), treeSet.last().intValue());
                        treeSet3.removeAll(hashSet);
                    } else if (i1.E(treeSet2, treeSet)) {
                        treeSet3.removeAll(treeSet);
                    } else {
                        this.f46255p.b(treeSet.first().intValue(), treeSet.last().intValue());
                        treeSet3.removeAll(hashSet);
                    }
                    Iterator it2 = treeSet3.iterator();
                    while (it2.hasNext()) {
                        h(((Integer) it2.next()).intValue());
                    }
                }
            }
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void Q(boolean z10) {
        this.f46258s = z10;
    }

    @Override // com.apple.android.music.player.i1
    public final void R(boolean z10) {
        boolean z11 = this.f46259t;
        this.f46259t = z10;
        if (z11 != z10) {
            g();
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void S(SongInfo.SongInfoPtr songInfoPtr) {
        this.f46262x = -1;
        this.f46249C = null;
        w();
        TreeSet<Integer> treeSet = this.f46254o;
        TreeSet<Integer> treeSet2 = this.f46253n;
        if (songInfoPtr != null) {
            this.l = songInfoPtr;
            this.f46252m = new com.apple.android.music.ttml.j(songInfoPtr.get().getSections());
            this.f46264z = L0.k(songInfoPtr);
            treeSet2.clear();
            treeSet.clear();
            g();
            return;
        }
        this.f46249C = null;
        w();
        this.l = null;
        this.f46252m = null;
        treeSet2.clear();
        treeSet.clear();
        this.f46262x = -1;
        g();
    }

    public final void T(j jVar, int i10) {
        if (jVar.f46965y.contains(i1.f46956h) || jVar.f46965y.contains(i1.f46957i) || !this.f46258s || X()) {
            return;
        }
        V(jVar, i10);
    }

    public final void U(AbstractC6011m9 abstractC6011m9, boolean z10) {
        int i10;
        int i11;
        int i12;
        int i13;
        ArrayList arrayList;
        int i14;
        int i15;
        float f10;
        int i16;
        int i17 = 1;
        ValueAnimator valueAnimator = this.f46249C;
        int iRound = valueAnimator != null ? Math.round(valueAnimator.getAnimatedFraction() * this.f46249C.getDuration()) : 0;
        int i18 = this.w - iRound;
        if (i18 < 0) {
            return;
        }
        w();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(abstractC6011m9.f72959X);
        arrayList2.add(abstractC6011m9.f72960Y);
        arrayList2.add(abstractC6011m9.f72961Z);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        int color = AppleMusicApplication.a.a().getColor(R.color.player_vibrant_primary);
        int iW = W();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((ImageView) it.next()).setImageTintList(ColorStateList.valueOf(iW));
        }
        if (z10) {
            Collections.reverse(arrayList2);
        }
        LinkedList linkedList = new LinkedList();
        int iRound2 = Math.round((this.w + 750) / 3.0f);
        int size = arrayList2.size();
        int i19 = iRound2;
        int i20 = 0;
        while (i20 < size) {
            if (i20 == 0) {
                i10 = i19;
                i11 = 0;
            } else if (i20 != i17) {
                int i21 = iRound2 * 2;
                i10 = this.w - i21;
                i11 = i21;
            } else {
                i11 = iRound2;
                i10 = i19;
            }
            ImageView imageView = (ImageView) arrayList2.get(i20);
            int i22 = (i11 + i10) - iRound;
            if (i22 > 0) {
                if (i11 < iRound) {
                    f10 = (iRound - i11) / i10;
                    i16 = i22;
                    i15 = 0;
                } else {
                    i15 = i11 - iRound;
                    f10 = 0.0f;
                    i16 = i10;
                }
                i13 = iRound;
                i12 = i10;
                float f11 = i10 / iRound2;
                float[] fArr = new float[2];
                fArr[0] = f10;
                fArr[i17] = f11;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
                valueAnimatorOfFloat.setStartDelay(i15);
                valueAnimatorOfFloat.setDuration(i16);
                arrayList = arrayList2;
                i14 = iRound2;
                valueAnimatorOfFloat.setInterpolator(new PathInterpolator(0.0f, 0.25f, 1.0f, 0.58f));
                valueAnimatorOfFloat.addUpdateListener(new e(iW, color, imageView));
                linkedList.add(valueAnimatorOfFloat);
                if (i20 == arrayList.size() - 1) {
                    float[] fArr2 = new float[2];
                    fArr2[0] = f11;
                    fArr2[i17] = 1.0f;
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fArr2);
                    this.f46248B = valueAnimatorOfFloat2;
                    valueAnimatorOfFloat2.setDuration(750L);
                    this.f46248B.setInterpolator(new LinearInterpolator());
                    this.f46248B.addUpdateListener(new f(iW, color, imageView));
                    this.f46248B.addListener(new g());
                }
            } else {
                i12 = i10;
                i13 = iRound;
                arrayList = arrayList2;
                i14 = iRound2;
                imageView.setImageTintList(ColorStateList.valueOf(color));
            }
            i20++;
            i17 = i17;
            arrayList2 = arrayList;
            iRound2 = i14;
            iRound = i13;
            i19 = i12;
        }
        int i23 = i17;
        if (this.f46249C == null) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f46249C = valueAnimatorOfFloat3;
            valueAnimatorOfFloat3.setDuration(this.w);
            this.f46249C.setInterpolator(new LinearInterpolator());
            this.f46249C.start();
        }
        h hVar = new h(z10);
        ConstraintLayout constraintLayout = abstractC6011m9.f72962a0;
        p468x2.N.a(constraintLayout, hVar);
        Property property = View.SCALE_X;
        float[] fArr3 = new float[3];
        fArr3[0] = constraintLayout.getScaleX();
        fArr3[i23] = 1.2f;
        fArr3[2] = 1.0f;
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat((Property<?, Float>) property, fArr3);
        Property property2 = View.SCALE_Y;
        float[] fArr4 = new float[3];
        fArr4[0] = constraintLayout.getScaleY();
        fArr4[i23] = 1.2f;
        fArr4[2] = 1.0f;
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(constraintLayout, propertyValuesHolderOfFloat, PropertyValuesHolder.ofFloat((Property<?, Float>) property2, fArr4));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new X9.a());
        objectAnimatorOfPropertyValuesHolder.setDuration(4000L);
        objectAnimatorOfPropertyValuesHolder.setStartDelay(0L);
        objectAnimatorOfPropertyValuesHolder.setRepeatMode(i23);
        objectAnimatorOfPropertyValuesHolder.addListener(new i());
        int startDelay = i18 / ((int) (objectAnimatorOfPropertyValuesHolder.getStartDelay() + objectAnimatorOfPropertyValuesHolder.getDuration()));
        if (startDelay > 0) {
            objectAnimatorOfPropertyValuesHolder.setDuration((int) (i18 / startDelay));
            objectAnimatorOfPropertyValuesHolder.setRepeatCount(startDelay - 1);
            linkedList.add(objectAnimatorOfPropertyValuesHolder);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.f46247A = animatorSet;
        animatorSet.playTogether(linkedList);
        this.f46247A.addListener(new a());
        this.f46247A.start();
        if (this.f46251k.f46401V.f46307d == 2) {
            this.f46247A.pause();
        }
    }

    public final void V(j jVar, int i10) {
        char c10;
        AbstractC5977k9 abstractC5977k9;
        char c11;
        int i11;
        AbstractC5977k9 abstractC5977k10 = (AbstractC5977k9) jVar.f46962u;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Resources resources = AppleMusicApplication.a.a().getResources();
        ThreadLocal<TypedValue> threadLocal = p253m2.g.f65057a;
        float f10 = resources.getFloat(R.dimen.player_vibrant_tertiary_alpha);
        float f11 = AppleMusicApplication.a.a().getResources().getFloat(R.dimen.player_vibrant_primary_alpha);
        TreeSet<Integer> treeSet = this.f46253n;
        boolean zContains = treeSet.contains(Integer.valueOf(i10));
        TreeSet<Integer> treeSet2 = this.f46254o;
        boolean z10 = (!zContains || treeSet2.contains(Integer.valueOf(i10)) || jVar.f46281A) ? false : true;
        boolean zContains2 = treeSet.contains(Integer.valueOf(i10));
        float f12 = this.f46260u;
        boolean z11 = (!zContains2 || jVar.f46281A || abstractC5977k10.f72799Z.getScaleX() == f12) ? false : true;
        if (z10 || z11) {
            c10 = 1;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(abstractC5977k10.f72799Z, (Property<CustomTextView, Float>) View.ALPHA, f10, f11);
            abstractC5977k9 = abstractC5977k10;
            long j10 = BR.isSeeAllInvisible;
            objectAnimatorOfFloat.setStartDelay(j10);
            objectAnimatorOfFloat.setDuration(j10);
            objectAnimatorOfFloat.setInterpolator(com.apple.android.music.utils.G.f51113j);
            c11 = 0;
            CustomTextView customTextView = abstractC5977k9.f72797X;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(customTextView, (Property<CustomTextView, Float>) View.ALPHA, f10, f11);
            long j11 = BR.isSeeAllInvisible;
            objectAnimatorOfFloat2.setStartDelay(j11);
            objectAnimatorOfFloat2.setDuration(j11);
            objectAnimatorOfFloat2.setInterpolator(com.apple.android.music.utils.G.f51113j);
            C3140d c3140d = new C3140d(this, i10);
            ObjectAnimator objectAnimator = (ObjectAnimator) c3140d.invoke(abstractC5977k9.f72799Z);
            i11 = 2;
            ObjectAnimator objectAnimator2 = (ObjectAnimator) c3140d.invoke(abstractC5977k9.f72798Y);
            ObjectAnimator objectAnimator3 = (ObjectAnimator) c3140d.invoke(customTextView);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimator, objectAnimator2, objectAnimator3);
            animatorSet.addListener(new c(jVar));
            Animator animator = jVar.f46283z;
            if (animator != null) {
                animator.end();
            }
            animatorSet.start();
        } else {
            i11 = 2;
            c11 = 0;
            abstractC5977k9 = abstractC5977k10;
            c10 = 1;
        }
        char c12 = (abstractC5977k9.f72799Z.getScaleX() == f12 || jVar.f46281A) ? c10 : c11;
        if (!treeSet2.contains(Integer.valueOf(i10)) || treeSet.contains(Integer.valueOf(i10)) || c12 == 0) {
            return;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i11];
        fArr[c11] = f11;
        fArr[c10] = f10;
        CustomTextView customTextView2 = abstractC5977k9.f72799Z;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(customTextView2, (Property<CustomTextView, Float>) property, fArr);
        objectAnimatorOfFloat3.setStartDelay(BR.isSeeAllInvisible);
        objectAnimatorOfFloat3.setDuration(BR.queueItem);
        objectAnimatorOfFloat3.setInterpolator(com.apple.android.music.utils.G.f51113j);
        Property property2 = View.ALPHA;
        float[] fArr2 = new float[2];
        fArr2[c11] = f11;
        fArr2[c10] = f10;
        CustomTextView customTextView3 = abstractC5977k9.f72797X;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(customTextView3, (Property<CustomTextView, Float>) property2, fArr2);
        objectAnimatorOfFloat4.setStartDelay(BR.isSeeAllInvisible);
        objectAnimatorOfFloat4.setDuration(BR.queueItem);
        objectAnimatorOfFloat4.setInterpolator(com.apple.android.music.utils.G.f51113j);
        M0.s sVar = new M0.s(this, i10);
        ObjectAnimator objectAnimator4 = (ObjectAnimator) sVar.invoke(customTextView2);
        ObjectAnimator objectAnimator5 = (ObjectAnimator) sVar.invoke(abstractC5977k9.f72798Y);
        ObjectAnimator objectAnimator6 = (ObjectAnimator) sVar.invoke(customTextView3);
        AnimatorSet animatorSet2 = new AnimatorSet();
        Animator[] animatorArr = new Animator[5];
        animatorArr[c11] = objectAnimatorOfFloat3;
        animatorArr[c10] = objectAnimatorOfFloat4;
        animatorArr[2] = objectAnimator4;
        animatorArr[3] = objectAnimator5;
        animatorArr[4] = objectAnimator6;
        animatorSet2.playTogether(animatorArr);
        animatorSet2.addListener(new d(jVar));
        Animator animator2 = jVar.f46283z;
        if (animator2 != null) {
            animator2.end();
        }
        animatorSet2.start();
    }

    public final int W() {
        if (this.f46259t) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            return AppleMusicApplication.a.a().getColor(R.color.player_vibrant_secondary);
        }
        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.a().getColor(R.color.player_vibrant_tertiary);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        com.apple.android.music.ttml.j jVar = this.f46252m;
        if (jVar == null) {
            return 0;
        }
        return jVar.b() + 1 + (this.f46262x != -1 ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final long e(int i10) {
        if (this.f46252m == null) {
            return i10;
        }
        if (f(i10) == 0) {
            return this.f46252m.a(F(i10, true)).get().getLineId();
        }
        return f(i10) == 1 ? 2131363495L : 2131363489L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int i10) {
        com.apple.android.music.ttml.j jVar = this.f46252m;
        if (jVar == null) {
            return -1;
        }
        int i11 = this.f46262x;
        if (i11 == -1) {
            return i10 < jVar.b() ? 0 : 1;
        }
        if (i10 < i11) {
            return 0;
        }
        if (i10 == i11) {
            return 2;
        }
        return i10 <= jVar.b() ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(RecyclerView.D d10, int i10) {
        String htmlPronunciationLineText;
        String htmlLineText;
        j jVar = (j) d10;
        int iF = f(i10);
        ViewDataBinding viewDataBinding = jVar.f46962u;
        if (iF != 0) {
            if (f(i10) == 1) {
                ((AbstractC6146u9) viewDataBinding).o0(this.f46264z);
                jVar.f46963v = this.f46264z.toString();
                jVar.w = null;
                jVar.f46964x = null;
                return;
            }
            jVar.f46963v = null;
            jVar.w = null;
            jVar.f46964x = null;
            boolean zA = com.apple.android.music.utils.L0.a(this.f46252m.a(0).get().getHtmlLineText());
            AbstractC6011m9 abstractC6011m9 = (AbstractC6011m9) viewDataBinding;
            ConstraintLayout.b bVar = (ConstraintLayout.b) abstractC6011m9.f72959X.getLayoutParams();
            bVar.f30200E = !zA ? 0.0f : 1.0f;
            abstractC6011m9.f72959X.setLayoutParams(bVar);
            ImageView imageView = abstractC6011m9.f72961Z;
            ConstraintLayout.b bVar2 = (ConstraintLayout.b) imageView.getLayoutParams();
            bVar2.f30200E = zA ? 1.0f : 0.0f;
            imageView.setLayoutParams(bVar2);
            U(abstractC6011m9, zA);
            return;
        }
        LyricsLine.LyricsLineNative lyricsLineNative = this.f46252m.a(F(i10, true)).get();
        AbstractC5977k9 abstractC5977k9 = (AbstractC5977k9) viewDataBinding;
        String htmlTranslationLineText = lyricsLineNative.getHtmlTranslationLineText();
        if (C()) {
            htmlPronunciationLineText = lyricsLineNative.getHtmlLineText();
            htmlLineText = lyricsLineNative.getHtmlPronunciationLineText();
        } else {
            htmlPronunciationLineText = lyricsLineNative.getHtmlPronunciationLineText();
            htmlLineText = lyricsLineNative.getHtmlLineText();
        }
        boolean z10 = (htmlPronunciationLineText.equals(jVar.f46963v) && htmlTranslationLineText.equalsIgnoreCase(jVar.w) && htmlLineText.equalsIgnoreCase(jVar.f46964x)) ? false : true;
        jVar.f46963v = htmlPronunciationLineText;
        jVar.w = htmlTranslationLineText;
        jVar.f46964x = htmlLineText;
        int lineId = lyricsLineNative.getLineId();
        if (z10) {
            final boolean zA2 = com.apple.android.music.utils.L0.a(htmlPronunciationLineText);
            boolean zA3 = com.apple.android.music.utils.L0.a(htmlTranslationLineText);
            boolean zA4 = com.apple.android.music.utils.L0.a(htmlLineText);
            p308oi.l lVar = new p308oi.l() { // from class: com.apple.android.music.player.U0
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    View view = (View) obj;
                    view.setPivotY(view.getHeight());
                    if (zA2) {
                        view.setPivotX(view.getWidth());
                    } else {
                        view.setPivotX(0.0f);
                    }
                    return Unit.f62964a;
                }
            };
            p468x2.N.a(abstractC5977k9.f72799Z, lVar);
            int i11 = zA2 == zA3 ? 2 : 3;
            CustomTextView customTextView = abstractC5977k9.f72798Y;
            customTextView.setTextAlignment(i11);
            p468x2.N.a(customTextView, lVar);
            int i12 = zA2 == zA4 ? 2 : 3;
            CustomTextView customTextView2 = abstractC5977k9.f72797X;
            customTextView2.setTextAlignment(i12);
            p468x2.N.a(customTextView2, lVar);
        }
        Boolean bool = abstractC5977k9.f72801b0;
        if (bool == null || bool.booleanValue() != this.f46259t) {
            abstractC5977k9.r0(Boolean.valueOf(this.f46259t));
        }
        boolean zX = X();
        CustomTextView customTextView3 = abstractC5977k9.f72799Z;
        if (zX) {
            abstractC5977k9.p0(Boolean.valueOf(this.f46253n.contains(Integer.valueOf(lineId))));
        } else if (jVar.f46283z != null) {
            jVar.f46282B = new X0(abstractC5977k9, jVar.f46281A, lineId);
        } else {
            abstractC5977k9.p0(Boolean.valueOf(this.f46254o.contains(Integer.valueOf(lineId)) && ((customTextView3.getScaleX() > this.f46260u ? 1 : (customTextView3.getScaleX() == this.f46260u ? 0 : -1)) == 0)));
        }
        if (z10) {
            customTextView3.setTextFuture(p430v2.b.a(htmlPronunciationLineText, B2.f.a(customTextView3)));
            boolean z11 = this.f46958d;
            CustomTextView customTextView4 = abstractC5977k9.f72798Y;
            if (!z11) {
                customTextView4.setVisibility(8);
                break;
            }
            int length = htmlTranslationLineText.length();
            int iCharCount = 0;
            while (true) {
                if (iCharCount < length) {
                    int iCodePointAt = htmlTranslationLineText.codePointAt(iCharCount);
                    if (!Character.isWhitespace(iCodePointAt)) {
                        if (!htmlPronunciationLineText.equals(htmlTranslationLineText)) {
                            customTextView4.setVisibility(0);
                            break;
                        }
                        break;
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                customTextView4.setVisibility(8);
                break;
            }
            customTextView4.setTextFuture(p430v2.b.a(htmlTranslationLineText, B2.f.a(customTextView4)));
            boolean z12 = this.f46959e;
            CustomTextView customTextView5 = abstractC5977k9.f72797X;
            if (!z12) {
                customTextView5.setVisibility(8);
                break;
            }
            int length2 = htmlLineText.length();
            int iCharCount2 = 0;
            while (true) {
                if (iCharCount2 < length2) {
                    int iCodePointAt2 = htmlLineText.codePointAt(iCharCount2);
                    if (!Character.isWhitespace(iCodePointAt2)) {
                        if (!htmlPronunciationLineText.equals(htmlLineText)) {
                            customTextView5.setVisibility(0);
                            break;
                        }
                        break;
                    }
                    iCharCount2 += Character.charCount(iCodePointAt2);
                }
                customTextView5.setVisibility(8);
                break;
            }
            customTextView5.setTextFuture(p430v2.b.a(htmlLineText, B2.f.a(customTextView5)));
        }
        if (this.f46258s || X()) {
            return;
        }
        V(jVar, lineId);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void m(RecyclerView.D d10, int i10, List list) {
        j jVar = (j) d10;
        boolean zIsEmpty = list.isEmpty();
        LinkedHashSet linkedHashSet = jVar.f46965y;
        if (zIsEmpty) {
            linkedHashSet.clear();
            l(jVar, i10);
            return;
        }
        String str = i1.f46956h;
        boolean zContains = list.contains(str);
        ViewDataBinding viewDataBinding = jVar.f46962u;
        if (zContains) {
            linkedHashSet.add(str);
            if (f(i10) == 0) {
                AbstractC5977k9 abstractC5977k9 = (AbstractC5977k9) viewDataBinding;
                if (this.f46958d) {
                    LyricsLine.LyricsLineNative lyricsLineNative = this.f46252m.a(F(i10, true)).get();
                    String htmlLineText = lyricsLineNative.getHtmlLineText();
                    String htmlTranslationLineText = lyricsLineNative.getHtmlTranslationLineText();
                    int length = htmlTranslationLineText.length();
                    int iCharCount = 0;
                    while (iCharCount < length) {
                        int iCodePointAt = htmlTranslationLineText.codePointAt(iCharCount);
                        if (!Character.isWhitespace(iCodePointAt)) {
                            if (!htmlLineText.equals(htmlTranslationLineText)) {
                                abstractC5977k9.f72798Y.setVisibility(0);
                                break;
                            }
                            break;
                        }
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                } else {
                    abstractC5977k9.f72798Y.setVisibility(8);
                }
            }
        }
        String str2 = i1.f46957i;
        if (list.contains(str2)) {
            linkedHashSet.add(str2);
            if (f(i10) == 0) {
                AbstractC5977k9 abstractC5977k10 = (AbstractC5977k9) viewDataBinding;
                if (this.f46959e) {
                    LyricsLine.LyricsLineNative lyricsLineNative2 = this.f46252m.a(F(i10, true)).get();
                    String htmlLineText2 = lyricsLineNative2.getHtmlLineText();
                    String htmlPronunciationLineText = lyricsLineNative2.getHtmlPronunciationLineText();
                    int length2 = htmlPronunciationLineText.length();
                    int iCharCount2 = 0;
                    while (iCharCount2 < length2) {
                        int iCodePointAt2 = htmlPronunciationLineText.codePointAt(iCharCount2);
                        if (!Character.isWhitespace(iCodePointAt2)) {
                            if (!htmlLineText2.equals(htmlPronunciationLineText)) {
                                abstractC5977k10.f72797X.setVisibility(0);
                                break;
                            }
                            break;
                        }
                        iCharCount2 += Character.charCount(iCodePointAt2);
                    }
                } else {
                    abstractC5977k10.f72797X.setVisibility(8);
                }
            }
        }
        O o10 = O.LYRICS;
        if (list.contains(o10)) {
            linkedHashSet.add(o10);
        } else {
            O o11 = O.TRANSLITERATION;
            if (!list.contains(o11)) {
                return;
            } else {
                linkedHashSet.add(o11);
            }
        }
        jVar.f46964x = null;
        l(jVar, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflater = this.f46250j;
        if (i10 != 0) {
            return i10 == 1 ? new j((AbstractC6146u9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_line_writers_credits, viewGroup, false, androidx.databinding.g.f30585b)) : new j((AbstractC6011m9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_line_instrumental, viewGroup, false, androidx.databinding.g.f30585b));
        }
        int i11 = AbstractC5977k9.f72796f0;
        AbstractC5977k9 abstractC5977k9 = (AbstractC5977k9) ViewDataBinding.w(layoutInflater, R.layout.lyrics_line, viewGroup, false, androidx.databinding.g.f30585b);
        abstractC5977k9.o0(Float.valueOf(this.f46260u));
        abstractC5977k9.q0(Float.valueOf(this.f46261v));
        j jVar = new j(abstractC5977k9);
        ConstraintLayout constraintLayout = abstractC5977k9.f72800a0;
        constraintLayout.setTag(R.id.lyrics_line_view_holder, jVar);
        constraintLayout.setOnClickListener(this.f46256q);
        BagConfig bagConfigLastBagConfig = D1.v.e().d().lastBagConfig();
        if ((bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getLyricsShareSignaturePrefix() : null) != null) {
            constraintLayout.setOnLongClickListener(this.f46257r);
        }
        return jVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void o(RecyclerView recyclerView) {
        w();
        this.f46249C = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void s(RecyclerView.D d10) {
        j jVar = (j) d10;
        ViewDataBinding viewDataBinding = jVar.f46962u;
        if (viewDataBinding instanceof AbstractC6011m9) {
            w();
            return;
        }
        if (viewDataBinding instanceof AbstractC5977k9) {
            jVar.f46963v = null;
            jVar.w = null;
            jVar.f46964x = null;
            if (jVar.f46283z != null) {
                jVar.c();
                jVar.f46283z.cancel();
            }
            jVar.f46281A = false;
            jVar.f46282B = null;
            ViewDataBinding viewDataBinding2 = jVar.f46962u;
            ((AbstractC5977k9) viewDataBinding2).p0(Boolean.FALSE);
            if (viewDataBinding2.v()) {
                viewDataBinding2.n();
            }
        }
    }

    @Override // com.apple.android.music.player.i1
    public final void w() {
        AnimatorSet animatorSet = this.f46247A;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f46247A = null;
        }
        this.f46248B = null;
    }

    @Override // com.apple.android.music.player.i1
    public final TreeSet x() {
        return new TreeSet((SortedSet) this.f46253n);
    }

    @Override // com.apple.android.music.player.i1
    public final com.apple.android.music.ttml.j y() {
        return this.f46252m;
    }

    @Override // com.apple.android.music.player.i1
    public final SongInfo.SongInfoPtr z() {
        return this.l;
    }

    @Override // com.apple.android.music.player.i1
    public final void O() {
    }
}
