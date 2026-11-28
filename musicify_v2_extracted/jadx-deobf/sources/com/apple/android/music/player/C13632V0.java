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
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10065d;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.fragment.C13679K;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.ttml.C15353j;
import com.apple.android.music.ttml.javanative.model.LyricsLine;
import com.apple.android.music.ttml.javanative.model.SongInfo;
import com.apple.android.music.utils.C15495G;
import com.apple.android.music.utils.C15506L0;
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
import p024B2.C0226f;
import p067D1.C0767v;
import p253M0.C3586s;
import p486X9.InterpolatorC7751a;
import p758m2.C20565g;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22500k9;
import p829q8.AbstractC22535m9;
import p829q8.AbstractC22671u9;
import p907v2.C23636b;
import p943x2.C24870N;

/* JADX INFO: renamed from: com.apple.android.music.player.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13632V0 extends AbstractC13826i1<j> {

    /* JADX INFO: renamed from: D */
    public static final /* synthetic */ int f47514D = 0;

    /* JADX INFO: renamed from: A */
    public AnimatorSet f47515A;

    /* JADX INFO: renamed from: B */
    public ValueAnimator f47516B;

    /* JADX INFO: renamed from: C */
    public ValueAnimator f47517C;

    /* JADX INFO: renamed from: j */
    public final LayoutInflater f47518j;

    /* JADX INFO: renamed from: k */
    public final C13655e1 f47519k;

    /* JADX INFO: renamed from: l */
    public SongInfo.SongInfoPtr f47520l;

    /* JADX INFO: renamed from: m */
    public C15353j f47521m;

    /* JADX INFO: renamed from: p */
    public C13679K f47524p;

    /* JADX INFO: renamed from: q */
    public final ViewOnClickListenerC13634W0 f47525q;

    /* JADX INFO: renamed from: r */
    public final PlayerLyricsViewFragment.ViewOnLongClickListenerC13725s f47526r;

    /* JADX INFO: renamed from: s */
    public boolean f47527s;

    /* JADX INFO: renamed from: t */
    public boolean f47528t;

    /* JADX INFO: renamed from: u */
    public final float f47529u;

    /* JADX INFO: renamed from: v */
    public final float f47530v;

    /* JADX INFO: renamed from: y */
    public long f47533y;

    /* JADX INFO: renamed from: z */
    public CharSequence f47534z;

    /* JADX INFO: renamed from: n */
    public final TreeSet<Integer> f47522n = new TreeSet<>();

    /* JADX INFO: renamed from: o */
    public final TreeSet<Integer> f47523o = new TreeSet<>();

    /* JADX INFO: renamed from: w */
    public int f47531w = -1;

    /* JADX INFO: renamed from: x */
    public int f47532x = -1;

    /* JADX INFO: renamed from: com.apple.android.music.player.V0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            PlayerLyricsViewFragment playerLyricsViewFragment = C13632V0.this.f47524p.f47733a;
            if (playerLyricsViewFragment.f47841n0.mo17162B()) {
                return;
            }
            PlayerLyricsViewFragment.m17354d2(playerLyricsViewFragment, -500);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            PlayerLyricsViewFragment.m17354d2(C13632V0.this.f47524p.f47733a, -1300);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.V0$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ConstraintLayout f47536a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC22535m9 f47537b;

        public b(ConstraintLayout constraintLayout, AbstractC22535m9 abstractC22535m9) {
            this.f47536a = constraintLayout;
            this.f47537b = abstractC22535m9;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ConstraintLayout constraintLayout = this.f47536a;
            constraintLayout.setScaleX(1.0f);
            constraintLayout.setScaleY(1.0f);
            constraintLayout.setAlpha(1.0f);
            AbstractC22535m9 abstractC22535m9 = this.f47537b;
            ImageView[] imageViewArr = {abstractC22535m9.f74667X, abstractC22535m9.f74668Y, abstractC22535m9.f74669Z};
            int iM17272W = C13632V0.this.m17272W();
            for (int i10 = 0; i10 < 3; i10++) {
                ImageView imageView = imageViewArr[i10];
                imageView.setAlpha(1.0f);
                imageView.setImageTintList(ColorStateList.valueOf(iM17272W));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.V0$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ j f47539a;

        public c(j jVar) {
            this.f47539a = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            j jVar = this.f47539a;
            jVar.f47553z = null;
            jVar.f47551A = false;
            RunnableC13636X0 runnableC13636X0 = jVar.f47552B;
            if (runnableC13636X0 != null) {
                runnableC13636X0.run();
                jVar.f47552B = null;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            j jVar = this.f47539a;
            jVar.f47553z = animator;
            jVar.f47551A = true;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.V0$d */
    /* JADX INFO: compiled from: MusicApp */
    public class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ j f47540a;

        public d(j jVar) {
            this.f47540a = jVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            j jVar = this.f47540a;
            jVar.f47553z = null;
            RunnableC13636X0 runnableC13636X0 = jVar.f47552B;
            if (runnableC13636X0 != null) {
                runnableC13636X0.run();
                jVar.f47552B = null;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            this.f47540a.f47553z = animator;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.V0$e */
    /* JADX INFO: compiled from: MusicApp */
    public class e implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final ArgbEvaluator f47541a = new ArgbEvaluator();

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f47542b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f47543c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ImageView f47544d;

        public e(int i10, int i11, ImageView imageView) {
            this.f47542b = i10;
            this.f47543c = i11;
            this.f47544d = imageView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f47544d.setImageTintList(ColorStateList.valueOf(((Integer) this.f47541a.evaluate(((Float) valueAnimator.getAnimatedValue()).floatValue(), Integer.valueOf(this.f47542b), Integer.valueOf(this.f47543c))).intValue()));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.V0$f */
    /* JADX INFO: compiled from: MusicApp */
    public class f implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public final ArgbEvaluator f47545a = new ArgbEvaluator();

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f47546b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f47547c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ ImageView f47548d;

        public f(int i10, int i11, ImageView imageView) {
            this.f47546b = i10;
            this.f47547c = i11;
            this.f47548d = imageView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            this.f47548d.setImageTintList(ColorStateList.valueOf(((Integer) this.f47545a.evaluate(((Float) valueAnimator.getAnimatedValue()).floatValue(), Integer.valueOf(this.f47546b), Integer.valueOf(this.f47547c))).intValue()));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.V0$g */
    /* JADX INFO: compiled from: MusicApp */
    public class g extends AnimatorListenerAdapter {
        public g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            C13632V0.this.f47516B = null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.V0$h */
    /* JADX INFO: compiled from: MusicApp */
    public class h implements InterfaceC21233l<View, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f47550a;

        public h(boolean z10) {
            this.f47550a = z10;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(View view) {
            float width;
            View view2 = view;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            int height = (((view2.getHeight() - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin) - view2.getPaddingTop()) - view2.getPaddingBottom();
            if (this.f47550a) {
                width = (view2.getWidth() - marginLayoutParams.rightMargin) - view2.getPaddingRight();
            } else {
                width = view2.getPaddingLeft() + marginLayoutParams.leftMargin;
            }
            view2.setPivotX(width);
            view2.setPivotY((height / 2.0f) + view2.getPaddingTop() + marginLayoutParams.topMargin);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.V0$i */
    /* JADX INFO: compiled from: MusicApp */
    public class i extends AnimatorListenerAdapter {
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
            ((ObjectAnimator) animator).setValues(PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 1.2f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 1.2f, 1.0f));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player.V0$j */
    /* JADX INFO: compiled from: MusicApp */
    public class j extends AbstractC13826i1.b {

        /* JADX INFO: renamed from: A */
        public boolean f47551A;

        /* JADX INFO: renamed from: B */
        public RunnableC13636X0 f47552B;

        /* JADX INFO: renamed from: z */
        public Animator f47553z;
    }

    public C13632V0(Context context, C13655e1 c13655e1, PlayerLyricsViewFragment.ViewOnLongClickListenerC13725s viewOnLongClickListenerC13725s) {
        this.f47518j = LayoutInflater.from(context);
        this.f47519k = c13655e1;
        this.f47526r = viewOnLongClickListenerC13725s;
        m13539u(true);
        Resources resources = context.getResources();
        ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
        this.f47529u = resources.getFloat(R.dimen.lyrics_line_scale_highlight);
        this.f47530v = context.getResources().getFloat(R.dimen.lyrics_line_scale_normal);
        this.f47525q = new ViewOnClickListenerC13634W0(this);
    }

    /* JADX INFO: renamed from: X */
    public static boolean m17268X() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return Settings.Global.getFloat(AppleMusicApplication.C10541a.m15193a().getContentResolver(), "transition_animation_scale", 1.0f) == 0.0f && Settings.Global.getFloat(AppleMusicApplication.C10541a.m15193a().getContentResolver(), "window_animation_scale", 1.0f) == 0.0f;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: B */
    public final boolean mo17162B() {
        return false;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: D */
    public final boolean mo17163D() {
        return this.f47528t;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: F */
    public final int mo17164F(int i10, boolean z10) {
        int i11 = this.f47532x;
        if (i11 != -1 && i10 >= i11) {
            return z10 ? i10 - 1 : i10 + 1;
        }
        return i10;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: G */
    public final void mo17165G(RecyclerView.AbstractC9399D abstractC9399D) {
        boolean z10 = abstractC9399D instanceof j;
        if (z10) {
            ViewDataBinding viewDataBinding = ((j) abstractC9399D).f48236u;
            if ((viewDataBinding instanceof AbstractC22535m9) && this.f47521m != null) {
                AbstractC22535m9 abstractC22535m9 = (AbstractC22535m9) viewDataBinding;
                ArrayList arrayList = new ArrayList();
                arrayList.add(abstractC22535m9.f74667X);
                arrayList.add(abstractC22535m9.f74668Y);
                arrayList.add(abstractC22535m9.f74669Z);
                boolean zM19366a = C15506L0.m19366a(this.f47521m.m19235a(0).get().getHtmlLineText());
                int iM17272W = m17272W();
                if (zM19366a) {
                    Collections.reverse(arrayList);
                }
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ImageView imageView = (ImageView) arrayList.get(i10);
                    imageView.setImageTintList(ColorStateList.valueOf(iM17272W));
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
            j jVar = (j) abstractC9399D;
            ViewDataBinding viewDataBinding2 = jVar.f48236u;
            if (viewDataBinding2 instanceof AbstractC22500k9) {
                int iMo17164F = mo17164F(abstractC9399D.m13515d(), true);
                if (!this.f47523o.contains(Integer.valueOf(iMo17164F)) || this.f47522n.contains(Integer.valueOf(iMo17164F))) {
                    m17269T(jVar, iMo17164F);
                } else {
                    if (jVar.f47553z != null) {
                        return;
                    }
                    ((AbstractC22500k9) viewDataBinding2).mo28964p0(Boolean.FALSE);
                }
            }
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: H */
    public final void mo17166H(RecyclerView.AbstractC9399D abstractC9399D) {
        C15353j c15353j;
        boolean z10 = abstractC9399D instanceof j;
        if (z10) {
            j jVar = (j) abstractC9399D;
            if (jVar.f48236u instanceof AbstractC22500k9) {
                m17269T(jVar, mo17164F(abstractC9399D.m13515d(), true));
                return;
            }
        }
        if (z10) {
            ViewDataBinding viewDataBinding = ((j) abstractC9399D).f48236u;
            if (!(viewDataBinding instanceof AbstractC22535m9) || (c15353j = this.f47521m) == null) {
                return;
            }
            m17270U((AbstractC22535m9) viewDataBinding, C15506L0.m19366a(c15353j.m19235a(0).get().getHtmlLineText()));
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: I */
    public final void mo17167I(RecyclerView.AbstractC9399D abstractC9399D) {
        if (abstractC9399D instanceof j) {
            j jVar = (j) abstractC9399D;
            if (jVar.f48236u instanceof AbstractC22500k9) {
                m17269T(jVar, mo17164F(abstractC9399D.m13515d(), true));
            }
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: J */
    public final void mo17168J() {
        AnimatorSet animatorSet = this.f47515A;
        if (animatorSet != null) {
            animatorSet.pause();
        }
        ValueAnimator valueAnimator = this.f47517C;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: K */
    public final void mo17169K() {
        AnimatorSet animatorSet = this.f47515A;
        if (animatorSet != null) {
            animatorSet.pause();
        }
        ValueAnimator valueAnimator = this.f47517C;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: L */
    public final void mo17170L() {
        AnimatorSet animatorSet = this.f47515A;
        if (animatorSet != null) {
            animatorSet.resume();
        }
        ValueAnimator valueAnimator = this.f47517C;
        if (valueAnimator != null) {
            valueAnimator.resume();
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: M */
    public final void mo17171M(RecyclerView.AbstractC9399D abstractC9399D) {
        if ((abstractC9399D instanceof j) && (((j) abstractC9399D).f48236u instanceof AbstractC22535m9)) {
            mo17196w();
            C13679K c13679k = this.f47524p;
            if (c13679k != null) {
                abstractC9399D.getClass();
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
        if (abstractC9399D instanceof j) {
            ViewDataBinding viewDataBinding = ((j) abstractC9399D).f48236u;
            if (!(viewDataBinding instanceof AbstractC22535m9) || this.f47521m == null) {
                return;
            }
            C13679K c13679k = this.f47524p;
            if (c13679k != null) {
                PlayerLyricsViewFragment playerLyricsViewFragment = c13679k.f47733a;
                playerLyricsViewFragment.f47837l0.f73212d0.m13507y0();
                playerLyricsViewFragment.f47845q0.f47896h0 = false;
            }
            boolean zM19366a = C15506L0.m19366a(this.f47521m.m19235a(0).get().getHtmlLineText());
            AbstractC22535m9 abstractC22535m9 = (AbstractC22535m9) viewDataBinding;
            ConstraintLayout constraintLayout = abstractC22535m9.f74670a0;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) constraintLayout.getLayoutParams();
            int height = (((constraintLayout.getHeight() - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin) - constraintLayout.getPaddingTop()) - constraintLayout.getPaddingBottom();
            constraintLayout.setPivotX(!zM19366a ? constraintLayout.getPaddingLeft() + marginLayoutParams.leftMargin : (constraintLayout.getWidth() - marginLayoutParams.rightMargin) - constraintLayout.getPaddingRight());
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
            ValueAnimator valueAnimator = this.f47516B;
            if (valueAnimator != null) {
                builderAfter.after(valueAnimator);
            }
            animatorSet.addListener(new b(constraintLayout, abstractC22535m9));
            animatorSet.start();
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: P */
    public final void mo17174P(List list, int i10, Pair... pairArr) {
        HashMap map;
        boolean zIsEmpty = list.isEmpty();
        TreeSet<Integer> treeSet = this.f47522n;
        if (zIsEmpty || !AbstractC13826i1.m17462E(treeSet, list)) {
            if (pairArr.length > 0) {
                map = new HashMap();
                for (Pair pair : pairArr) {
                    if (pair != null) {
                        map.put((AbstractC13826i1.a) pair.first, pair.second);
                    }
                }
            } else {
                map = null;
            }
            if (list.isEmpty() && i10 >= 7000) {
                this.f47531w = i10 - 800;
                int i11 = this.f47532x;
                this.f47532x = -1;
                if (map != null) {
                    AbstractC13826i1.a aVar = AbstractC13826i1.a.PLAYBACK_POSITION;
                    if (map.containsKey(aVar) && (map.get(aVar) instanceof Long) && this.f47521m != null) {
                        long jLongValue = ((Long) map.get(aVar)).longValue();
                        int iM19236b = this.f47521m.m19236b();
                        for (int i12 = 0; i12 < iM19236b; i12++) {
                            LyricsLine.LyricsLineNative lyricsLineNative = this.f47521m.m19235a(i12).get();
                            if (jLongValue < lyricsLineNative.getBegin()) {
                                this.f47532x = i12;
                                lyricsLineNative.getBegin();
                                break;
                            }
                        }
                    }
                }
                int i13 = this.f47532x;
                if (i13 != -1) {
                    if (i13 == i11) {
                        if (System.currentTimeMillis() - this.f47533y >= 4000) {
                            this.f47517C = null;
                            this.f47533y = System.currentTimeMillis();
                            m13534h(this.f47532x);
                            return;
                        }
                        return;
                    }
                    if (i11 != -1) {
                        m13536j(i11);
                    }
                    this.f47517C = null;
                    this.f47533y = System.currentTimeMillis();
                    this.f33741a.m13545e(this.f47532x, 1);
                    C13679K c13679k = this.f47524p;
                    if (c13679k != null) {
                        int i14 = this.f47532x;
                        c13679k.m17322b(i14, i14);
                    }
                } else if (i11 != -1) {
                    this.f47517C = null;
                    m13534h(i11);
                    m13536j(i11);
                }
            } else if (this.f47532x != -1 && (map == null || !map.containsKey(AbstractC13826i1.a.PAUSE_REQUESTED))) {
                this.f47517C = null;
                int i15 = this.f47532x;
                this.f47532x = -1;
                m13534h(i15);
                m13536j(i15);
            }
            if (map == null || !map.containsKey(AbstractC13826i1.a.PAUSE_REQUESTED)) {
                TreeSet<Integer> treeSet2 = this.f47523o;
                treeSet2.clear();
                treeSet2.addAll(treeSet);
                treeSet.clear();
                treeSet.addAll(list);
                if (this.f47524p != null) {
                    if (treeSet.isEmpty()) {
                        if (!treeSet2.isEmpty()) {
                            Iterator<Integer> it = treeSet2.iterator();
                            while (it.hasNext()) {
                                m13534h(mo17164F(it.next().intValue(), false));
                            }
                        }
                        this.f47524p.m17322b(-1, -1);
                        return;
                    }
                    TreeSet treeSet3 = new TreeSet((SortedSet) treeSet2);
                    treeSet3.addAll(treeSet);
                    HashSet hashSet = new HashSet(treeSet2);
                    hashSet.retainAll(treeSet);
                    if (!hashSet.isEmpty() && treeSet.last().intValue() > treeSet2.last().intValue() && !AbstractC13826i1.m17461A(treeSet)) {
                        this.f47524p.m17322b(treeSet.last().intValue(), treeSet.last().intValue());
                        treeSet3.removeAll(hashSet);
                    } else if (AbstractC13826i1.m17462E(treeSet2, treeSet)) {
                        treeSet3.removeAll(treeSet);
                    } else {
                        this.f47524p.m17322b(treeSet.first().intValue(), treeSet.last().intValue());
                        treeSet3.removeAll(hashSet);
                    }
                    Iterator it2 = treeSet3.iterator();
                    while (it2.hasNext()) {
                        m13534h(((Integer) it2.next()).intValue());
                    }
                }
            }
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: Q */
    public final void mo17175Q(boolean z10) {
        this.f47527s = z10;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: R */
    public final void mo17176R(boolean z10) {
        boolean z11 = this.f47528t;
        this.f47528t = z10;
        if (z11 != z10) {
            m13533g();
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: S */
    public final void mo17177S(SongInfo.SongInfoPtr songInfoPtr) {
        this.f47532x = -1;
        this.f47517C = null;
        mo17196w();
        TreeSet<Integer> treeSet = this.f47523o;
        TreeSet<Integer> treeSet2 = this.f47522n;
        if (songInfoPtr != null) {
            this.f47520l = songInfoPtr;
            this.f47521m = new C15353j(songInfoPtr.get().getSections());
            this.f47534z = C13606L0.m17236k(songInfoPtr);
            treeSet2.clear();
            treeSet.clear();
            m13533g();
            return;
        }
        this.f47517C = null;
        mo17196w();
        this.f47520l = null;
        this.f47521m = null;
        treeSet2.clear();
        treeSet.clear();
        this.f47532x = -1;
        m13533g();
    }

    /* JADX INFO: renamed from: T */
    public final void m17269T(j jVar, int i10) {
        if (jVar.f48240y.contains(AbstractC13826i1.f48230h) || jVar.f48240y.contains(AbstractC13826i1.f48231i) || !this.f47527s || m17268X()) {
            return;
        }
        m17271V(jVar, i10);
    }

    /* JADX INFO: renamed from: U */
    public final void m17270U(AbstractC22535m9 abstractC22535m9, boolean z10) {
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
        ValueAnimator valueAnimator = this.f47517C;
        int iRound = valueAnimator != null ? Math.round(valueAnimator.getAnimatedFraction() * this.f47517C.getDuration()) : 0;
        int i18 = this.f47531w - iRound;
        if (i18 < 0) {
            return;
        }
        mo17196w();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(abstractC22535m9.f74667X);
        arrayList2.add(abstractC22535m9.f74668Y);
        arrayList2.add(abstractC22535m9.f74669Z);
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        int color = AppleMusicApplication.C10541a.m15193a().getColor(R.color.player_vibrant_primary);
        int iM17272W = m17272W();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((ImageView) it.next()).setImageTintList(ColorStateList.valueOf(iM17272W));
        }
        if (z10) {
            Collections.reverse(arrayList2);
        }
        LinkedList linkedList = new LinkedList();
        int iRound2 = Math.round((this.f47531w + 750) / 3.0f);
        int size = arrayList2.size();
        int i19 = iRound2;
        int i20 = 0;
        while (i20 < size) {
            if (i20 == 0) {
                i10 = i19;
                i11 = 0;
            } else if (i20 != i17) {
                int i21 = iRound2 * 2;
                i10 = this.f47531w - i21;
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
                valueAnimatorOfFloat.addUpdateListener(new e(iM17272W, color, imageView));
                linkedList.add(valueAnimatorOfFloat);
                if (i20 == arrayList.size() - 1) {
                    float[] fArr2 = new float[2];
                    fArr2[0] = f11;
                    fArr2[i17] = 1.0f;
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fArr2);
                    this.f47516B = valueAnimatorOfFloat2;
                    valueAnimatorOfFloat2.setDuration(750L);
                    this.f47516B.setInterpolator(new LinearInterpolator());
                    this.f47516B.addUpdateListener(new f(iM17272W, color, imageView));
                    this.f47516B.addListener(new g());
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
        if (this.f47517C == null) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.f47517C = valueAnimatorOfFloat3;
            valueAnimatorOfFloat3.setDuration(this.f47531w);
            this.f47517C.setInterpolator(new LinearInterpolator());
            this.f47517C.start();
        }
        h hVar = new h(z10);
        ConstraintLayout constraintLayout = abstractC22535m9.f74670a0;
        C24870N.m30969a(constraintLayout, hVar);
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
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new InterpolatorC7751a());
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
        this.f47515A = animatorSet;
        animatorSet.playTogether(linkedList);
        this.f47515A.addListener(new a());
        this.f47515A.start();
        if (this.f47519k.f47672V.f47577d == 2) {
            this.f47515A.pause();
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m17271V(j jVar, int i10) {
        char c10;
        AbstractC22500k9 abstractC22500k9;
        char c11;
        int i11;
        AbstractC22500k9 abstractC22500k10 = (AbstractC22500k9) jVar.f48236u;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Resources resources = AppleMusicApplication.C10541a.m15193a().getResources();
        ThreadLocal<TypedValue> threadLocal = C20565g.f66708a;
        float f10 = resources.getFloat(R.dimen.player_vibrant_tertiary_alpha);
        float f11 = AppleMusicApplication.C10541a.m15193a().getResources().getFloat(R.dimen.player_vibrant_primary_alpha);
        TreeSet<Integer> treeSet = this.f47522n;
        boolean zContains = treeSet.contains(Integer.valueOf(i10));
        TreeSet<Integer> treeSet2 = this.f47523o;
        boolean z10 = (!zContains || treeSet2.contains(Integer.valueOf(i10)) || jVar.f47551A) ? false : true;
        boolean zContains2 = treeSet.contains(Integer.valueOf(i10));
        float f12 = this.f47529u;
        boolean z11 = (!zContains2 || jVar.f47551A || abstractC22500k10.f74507Z.getScaleX() == f12) ? false : true;
        if (z10 || z11) {
            c10 = 1;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(abstractC22500k10.f74507Z, (Property<CustomTextView, Float>) View.ALPHA, f10, f11);
            abstractC22500k9 = abstractC22500k10;
            long j10 = C13449BR.isSeeAllInvisible;
            objectAnimatorOfFloat.setStartDelay(j10);
            objectAnimatorOfFloat.setDuration(j10);
            objectAnimatorOfFloat.setInterpolator(C15495G.f52491j);
            c11 = 0;
            CustomTextView customTextView = abstractC22500k9.f74505X;
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(customTextView, (Property<CustomTextView, Float>) View.ALPHA, f10, f11);
            long j11 = C13449BR.isSeeAllInvisible;
            objectAnimatorOfFloat2.setStartDelay(j11);
            objectAnimatorOfFloat2.setDuration(j11);
            objectAnimatorOfFloat2.setInterpolator(C15495G.f52491j);
            C10065d c10065d = new C10065d(this, i10);
            ObjectAnimator objectAnimator = (ObjectAnimator) c10065d.invoke(abstractC22500k9.f74507Z);
            i11 = 2;
            ObjectAnimator objectAnimator2 = (ObjectAnimator) c10065d.invoke(abstractC22500k9.f74506Y);
            ObjectAnimator objectAnimator3 = (ObjectAnimator) c10065d.invoke(customTextView);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimator, objectAnimator2, objectAnimator3);
            animatorSet.addListener(new c(jVar));
            Animator animator = jVar.f47553z;
            if (animator != null) {
                animator.end();
            }
            animatorSet.start();
        } else {
            i11 = 2;
            c11 = 0;
            abstractC22500k9 = abstractC22500k10;
            c10 = 1;
        }
        char c12 = (abstractC22500k9.f74507Z.getScaleX() == f12 || jVar.f47551A) ? c10 : c11;
        if (!treeSet2.contains(Integer.valueOf(i10)) || treeSet.contains(Integer.valueOf(i10)) || c12 == 0) {
            return;
        }
        Property property = View.ALPHA;
        float[] fArr = new float[i11];
        fArr[c11] = f11;
        fArr[c10] = f10;
        CustomTextView customTextView2 = abstractC22500k9.f74507Z;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(customTextView2, (Property<CustomTextView, Float>) property, fArr);
        objectAnimatorOfFloat3.setStartDelay(C13449BR.isSeeAllInvisible);
        objectAnimatorOfFloat3.setDuration(C13449BR.queueItem);
        objectAnimatorOfFloat3.setInterpolator(C15495G.f52491j);
        Property property2 = View.ALPHA;
        float[] fArr2 = new float[2];
        fArr2[c11] = f11;
        fArr2[c10] = f10;
        CustomTextView customTextView3 = abstractC22500k9.f74505X;
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(customTextView3, (Property<CustomTextView, Float>) property2, fArr2);
        objectAnimatorOfFloat4.setStartDelay(C13449BR.isSeeAllInvisible);
        objectAnimatorOfFloat4.setDuration(C13449BR.queueItem);
        objectAnimatorOfFloat4.setInterpolator(C15495G.f52491j);
        C3586s c3586s = new C3586s(this, i10);
        ObjectAnimator objectAnimator4 = (ObjectAnimator) c3586s.invoke(customTextView2);
        ObjectAnimator objectAnimator5 = (ObjectAnimator) c3586s.invoke(abstractC22500k9.f74506Y);
        ObjectAnimator objectAnimator6 = (ObjectAnimator) c3586s.invoke(customTextView3);
        AnimatorSet animatorSet2 = new AnimatorSet();
        Animator[] animatorArr = new Animator[5];
        animatorArr[c11] = objectAnimatorOfFloat3;
        animatorArr[c10] = objectAnimatorOfFloat4;
        animatorArr[2] = objectAnimator4;
        animatorArr[3] = objectAnimator5;
        animatorArr[4] = objectAnimator6;
        animatorSet2.playTogether(animatorArr);
        animatorSet2.addListener(new d(jVar));
        Animator animator2 = jVar.f47553z;
        if (animator2 != null) {
            animator2.end();
        }
        animatorSet2.start();
    }

    /* JADX INFO: renamed from: W */
    public final int m17272W() {
        if (this.f47528t) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            return AppleMusicApplication.C10541a.m15193a().getColor(R.color.player_vibrant_secondary);
        }
        AppleMusicApplication appleMusicApplication2 = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15193a().getColor(R.color.player_vibrant_tertiary);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        C15353j c15353j = this.f47521m;
        if (c15353j == null) {
            return 0;
        }
        return c15353j.m19236b() + 1 + (this.f47532x != -1 ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: e */
    public final long mo194e(int i10) {
        if (this.f47521m == null) {
            return i10;
        }
        if (mo10768f(i10) == 0) {
            return this.f47521m.m19235a(mo17164F(i10, true)).get().getLineId();
        }
        return mo10768f(i10) == 1 ? 2131363495L : 2131363489L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: f */
    public final int mo10768f(int i10) {
        C15353j c15353j = this.f47521m;
        if (c15353j == null) {
            return -1;
        }
        int i11 = this.f47532x;
        if (i11 == -1) {
            return i10 < c15353j.m19236b() ? 0 : 1;
        }
        if (i10 < i11) {
            return 0;
        }
        if (i10 == i11) {
            return 2;
        }
        return i10 <= c15353j.m19236b() ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: l */
    public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        String htmlPronunciationLineText;
        String htmlLineText;
        j jVar = (j) abstractC9399D;
        int iMo10768f = mo10768f(i10);
        ViewDataBinding viewDataBinding = jVar.f48236u;
        if (iMo10768f != 0) {
            if (mo10768f(i10) == 1) {
                ((AbstractC22671u9) viewDataBinding).mo29064o0(this.f47534z);
                jVar.f48237v = this.f47534z.toString();
                jVar.f48238w = null;
                jVar.f48239x = null;
                return;
            }
            jVar.f48237v = null;
            jVar.f48238w = null;
            jVar.f48239x = null;
            boolean zM19366a = C15506L0.m19366a(this.f47521m.m19235a(0).get().getHtmlLineText());
            AbstractC22535m9 abstractC22535m9 = (AbstractC22535m9) viewDataBinding;
            ConstraintLayout.C8835b c8835b = (ConstraintLayout.C8835b) abstractC22535m9.f74667X.getLayoutParams();
            c8835b.f30643E = !zM19366a ? 0.0f : 1.0f;
            abstractC22535m9.f74667X.setLayoutParams(c8835b);
            ImageView imageView = abstractC22535m9.f74669Z;
            ConstraintLayout.C8835b c8835b2 = (ConstraintLayout.C8835b) imageView.getLayoutParams();
            c8835b2.f30643E = zM19366a ? 1.0f : 0.0f;
            imageView.setLayoutParams(c8835b2);
            m17270U(abstractC22535m9, zM19366a);
            return;
        }
        LyricsLine.LyricsLineNative lyricsLineNative = this.f47521m.m19235a(mo17164F(i10, true)).get();
        AbstractC22500k9 abstractC22500k9 = (AbstractC22500k9) viewDataBinding;
        String htmlTranslationLineText = lyricsLineNative.getHtmlTranslationLineText();
        if (m17463C()) {
            htmlPronunciationLineText = lyricsLineNative.getHtmlLineText();
            htmlLineText = lyricsLineNative.getHtmlPronunciationLineText();
        } else {
            htmlPronunciationLineText = lyricsLineNative.getHtmlPronunciationLineText();
            htmlLineText = lyricsLineNative.getHtmlLineText();
        }
        boolean z10 = (htmlPronunciationLineText.equals(jVar.f48237v) && htmlTranslationLineText.equalsIgnoreCase(jVar.f48238w) && htmlLineText.equalsIgnoreCase(jVar.f48239x)) ? false : true;
        jVar.f48237v = htmlPronunciationLineText;
        jVar.f48238w = htmlTranslationLineText;
        jVar.f48239x = htmlLineText;
        int lineId = lyricsLineNative.getLineId();
        if (z10) {
            final boolean zM19366a2 = C15506L0.m19366a(htmlPronunciationLineText);
            boolean zM19366a3 = C15506L0.m19366a(htmlTranslationLineText);
            boolean zM19366a4 = C15506L0.m19366a(htmlLineText);
            InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: com.apple.android.music.player.U0
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    View view = (View) obj;
                    view.setPivotY(view.getHeight());
                    if (zM19366a2) {
                        view.setPivotX(view.getWidth());
                    } else {
                        view.setPivotX(0.0f);
                    }
                    return Unit.f64582a;
                }
            };
            C24870N.m30969a(abstractC22500k9.f74507Z, interfaceC21233l);
            int i11 = zM19366a2 == zM19366a3 ? 2 : 3;
            CustomTextView customTextView = abstractC22500k9.f74506Y;
            customTextView.setTextAlignment(i11);
            C24870N.m30969a(customTextView, interfaceC21233l);
            int i12 = zM19366a2 == zM19366a4 ? 2 : 3;
            CustomTextView customTextView2 = abstractC22500k9.f74505X;
            customTextView2.setTextAlignment(i12);
            C24870N.m30969a(customTextView2, interfaceC21233l);
        }
        Boolean bool = abstractC22500k9.f74509b0;
        if (bool == null || bool.booleanValue() != this.f47528t) {
            abstractC22500k9.mo28966r0(Boolean.valueOf(this.f47528t));
        }
        boolean zM17268X = m17268X();
        CustomTextView customTextView3 = abstractC22500k9.f74507Z;
        if (zM17268X) {
            abstractC22500k9.mo28964p0(Boolean.valueOf(this.f47522n.contains(Integer.valueOf(lineId))));
        } else if (jVar.f47553z != null) {
            jVar.f47552B = new RunnableC13636X0(abstractC22500k9, jVar.f47551A, lineId);
        } else {
            abstractC22500k9.mo28964p0(Boolean.valueOf(this.f47523o.contains(Integer.valueOf(lineId)) && ((customTextView3.getScaleX() > this.f47529u ? 1 : (customTextView3.getScaleX() == this.f47529u ? 0 : -1)) == 0)));
        }
        if (z10) {
            customTextView3.setTextFuture(C23636b.m29979a(htmlPronunciationLineText, C0226f.m469a(customTextView3)));
            boolean z11 = this.f48232d;
            CustomTextView customTextView4 = abstractC22500k9.f74506Y;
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
            customTextView4.setTextFuture(C23636b.m29979a(htmlTranslationLineText, C0226f.m469a(customTextView4)));
            boolean z12 = this.f48233e;
            CustomTextView customTextView5 = abstractC22500k9.f74505X;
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
            customTextView5.setTextFuture(C23636b.m29979a(htmlLineText, C0226f.m469a(customTextView5)));
        }
        if (this.f47527s || m17268X()) {
            return;
        }
        m17271V(jVar, lineId);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: m */
    public final void mo10765m(RecyclerView.AbstractC9399D abstractC9399D, int i10, List list) {
        j jVar = (j) abstractC9399D;
        boolean zIsEmpty = list.isEmpty();
        LinkedHashSet linkedHashSet = jVar.f48240y;
        if (zIsEmpty) {
            linkedHashSet.clear();
            mo196l(jVar, i10);
            return;
        }
        String str = AbstractC13826i1.f48230h;
        boolean zContains = list.contains(str);
        ViewDataBinding viewDataBinding = jVar.f48236u;
        if (zContains) {
            linkedHashSet.add(str);
            if (mo10768f(i10) == 0) {
                AbstractC22500k9 abstractC22500k9 = (AbstractC22500k9) viewDataBinding;
                if (this.f48232d) {
                    LyricsLine.LyricsLineNative lyricsLineNative = this.f47521m.m19235a(mo17164F(i10, true)).get();
                    String htmlLineText = lyricsLineNative.getHtmlLineText();
                    String htmlTranslationLineText = lyricsLineNative.getHtmlTranslationLineText();
                    int length = htmlTranslationLineText.length();
                    int iCharCount = 0;
                    while (iCharCount < length) {
                        int iCodePointAt = htmlTranslationLineText.codePointAt(iCharCount);
                        if (!Character.isWhitespace(iCodePointAt)) {
                            if (!htmlLineText.equals(htmlTranslationLineText)) {
                                abstractC22500k9.f74506Y.setVisibility(0);
                                break;
                            }
                            break;
                        }
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                } else {
                    abstractC22500k9.f74506Y.setVisibility(8);
                }
            }
        }
        String str2 = AbstractC13826i1.f48231i;
        if (list.contains(str2)) {
            linkedHashSet.add(str2);
            if (mo10768f(i10) == 0) {
                AbstractC22500k9 abstractC22500k10 = (AbstractC22500k9) viewDataBinding;
                if (this.f48233e) {
                    LyricsLine.LyricsLineNative lyricsLineNative2 = this.f47521m.m19235a(mo17164F(i10, true)).get();
                    String htmlLineText2 = lyricsLineNative2.getHtmlLineText();
                    String htmlPronunciationLineText = lyricsLineNative2.getHtmlPronunciationLineText();
                    int length2 = htmlPronunciationLineText.length();
                    int iCharCount2 = 0;
                    while (iCharCount2 < length2) {
                        int iCodePointAt2 = htmlPronunciationLineText.codePointAt(iCharCount2);
                        if (!Character.isWhitespace(iCodePointAt2)) {
                            if (!htmlLineText2.equals(htmlPronunciationLineText)) {
                                abstractC22500k10.f74505X.setVisibility(0);
                                break;
                            }
                            break;
                        }
                        iCharCount2 += Character.charCount(iCodePointAt2);
                    }
                } else {
                    abstractC22500k10.f74505X.setVisibility(8);
                }
            }
        }
        EnumC13614O enumC13614O = EnumC13614O.LYRICS;
        if (list.contains(enumC13614O)) {
            linkedHashSet.add(enumC13614O);
        } else {
            EnumC13614O enumC13614O2 = EnumC13614O.TRANSLITERATION;
            if (!list.contains(enumC13614O2)) {
                return;
            } else {
                linkedHashSet.add(enumC13614O2);
            }
        }
        jVar.f48239x = null;
        mo196l(jVar, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflater = this.f47518j;
        if (i10 != 0) {
            return i10 == 1 ? new j((AbstractC22671u9) C8878g.m11715d(layoutInflater, R.layout.lyrics_line_writers_credits, viewGroup, false, C8878g.f31039b)) : new j((AbstractC22535m9) C8878g.m11715d(layoutInflater, R.layout.lyrics_line_instrumental, viewGroup, false, C8878g.f31039b));
        }
        int i11 = AbstractC22500k9.f74504f0;
        AbstractC22500k9 abstractC22500k9 = (AbstractC22500k9) ViewDataBinding.m11680w(layoutInflater, R.layout.lyrics_line, viewGroup, false, C8878g.f31039b);
        abstractC22500k9.mo28963o0(Float.valueOf(this.f47529u));
        abstractC22500k9.mo28965q0(Float.valueOf(this.f47530v));
        j jVar = new j(abstractC22500k9);
        ConstraintLayout constraintLayout = abstractC22500k9.f74508a0;
        constraintLayout.setTag(R.id.lyrics_line_view_holder, jVar);
        constraintLayout.setOnClickListener(this.f47525q);
        BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
        if ((bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getLyricsShareSignaturePrefix() : null) != null) {
            constraintLayout.setOnLongClickListener(this.f47526r);
        }
        return jVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: o */
    public final void mo198o(RecyclerView recyclerView) {
        mo17196w();
        this.f47517C = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: s */
    public final void mo201s(RecyclerView.AbstractC9399D abstractC9399D) {
        j jVar = (j) abstractC9399D;
        ViewDataBinding viewDataBinding = jVar.f48236u;
        if (viewDataBinding instanceof AbstractC22535m9) {
            mo17196w();
            return;
        }
        if (viewDataBinding instanceof AbstractC22500k9) {
            jVar.f48237v = null;
            jVar.f48238w = null;
            jVar.f48239x = null;
            if (jVar.f47553z != null) {
                jVar.m13514c();
                jVar.f47553z.cancel();
            }
            jVar.f47551A = false;
            jVar.f47552B = null;
            ViewDataBinding viewDataBinding2 = jVar.f48236u;
            ((AbstractC22500k9) viewDataBinding2).mo28964p0(Boolean.FALSE);
            if (viewDataBinding2.mo11696v()) {
                viewDataBinding2.m11694n();
            }
        }
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: w */
    public final void mo17196w() {
        AnimatorSet animatorSet = this.f47515A;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f47515A = null;
        }
        this.f47516B = null;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: x */
    public final TreeSet mo17197x() {
        return new TreeSet((SortedSet) this.f47522n);
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: y */
    public final C15353j mo17198y() {
        return this.f47521m;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: z */
    public final SongInfo.SongInfoPtr mo17199z() {
        return this.f47520l;
    }

    @Override // com.apple.android.music.player.AbstractC13826i1
    /* JADX INFO: renamed from: O */
    public final void mo17173O() {
    }
}
