package com.apple.android.music.common.views;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.apple.android.music.P0;
import com.apple.android.music.R;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import java.util.HashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Loader extends RelativeLayout {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f42361y = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ProgressBar f42362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f42364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f42365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f42366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f42367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CustomTextView f42368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ProgressBar f42369h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f42370j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AnimatorSet f42371k;
    public final Handler l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f42372x;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Loader loader = Loader.this;
            loader.f42372x = false;
            if (loader.f42362a == null) {
                loader.d();
            }
            AnimatorSet animatorSet = loader.f42371k;
            if (animatorSet != null) {
                animatorSet.end();
                loader.f42371k = null;
            }
            loader.setAlpha(1.0f);
            if (loader.getVisibility() == 8) {
                loader.setVisibility(0);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Loader.this.c();
        }
    }

    public Loader(Context context) {
        this(context, null, 0);
    }

    private Animator.AnimatorListener getAnimationListener() {
        return new c();
    }

    public final void a() {
        this.f42371k = null;
        if (getVisibility() == 0) {
            setVisibility(8);
        }
    }

    public final void b() {
        this.l.removeCallbacksAndMessages(null);
        this.f42372x = false;
        this.l.post(new b());
    }

    public final void c() {
        AnimatorSet animatorSet = this.f42371k;
        if (animatorSet != null) {
            animatorSet.end();
            this.f42371k = null;
        }
        if (!this.f42365d) {
            a();
            return;
        }
        this.f42371k = new AnimatorSet();
        HashSet hashSet = new HashSet();
        hashSet.add(ObjectAnimator.ofFloat(this, "alpha", 0.0f));
        this.f42371k.playTogether(hashSet);
        this.f42371k.setDuration(400L);
        this.f42371k.setInterpolator(new DecelerateInterpolator());
        this.f42371k.addListener(getAnimationListener());
        this.f42371k.start();
    }

    public final void d() {
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.loader);
        this.f42362a = progressBar;
        if (!this.f42370j) {
            progressBar.setIndeterminateTintList(new ColorStateList(new int[][]{new int[]{-16842919}}, new int[]{this.f42364c}));
            return;
        }
        progressBar.setVisibility(8);
        ProgressBar progressBar2 = (ProgressBar) findViewById(R.id.horizontal_loader);
        this.f42369h = progressBar2;
        progressBar2.setVisibility(0);
    }

    public final void e(boolean z10) {
        if (this.f42372x) {
            return;
        }
        int i10 = z10 ? 1500 : 0;
        this.l.removeCallbacksAndMessages(null);
        this.l.postDelayed(new a(), i10);
        this.f42372x = true;
    }

    @Override // android.view.View
    public final boolean isShown() {
        return this.f42372x || super.isShown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (getVisibility() == 0) {
            setVisibility(8);
        }
        this.l.removeCallbacksAndMessages(null);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f42363b = i10;
        ((LinearLayout) findViewById(R.id.loader_background)).setBackgroundColor(this.f42363b);
    }

    public void setEnableFadeOutAnimation(boolean z10) {
        this.f42365d = z10;
    }

    public void setIsIndeterminate(boolean z10) {
        this.f42369h.setIndeterminate(z10);
    }

    public void setLoaderSize(int i10) {
        ViewGroup.LayoutParams layoutParams = this.f42369h.getLayoutParams();
        layoutParams.width = i10;
        this.f42369h.setLayoutParams(layoutParams);
    }

    public void setLoaderText(String str) {
        if (str == null || str.isEmpty()) {
            this.f42368g.setVisibility(8);
            return;
        }
        if (this.f42368g.getVisibility() != 0) {
            this.f42368g.setVisibility(0);
        }
        this.f42368g.setText(str);
    }

    public void setLoaderTextColor(int i10) {
        this.f42368g.setTextColor(i10);
    }

    public void setPrimaryColor(int i10) {
        this.f42364c = i10;
        d();
    }

    public void setProgress(int i10) {
        if (i10 > 0) {
            ProgressBar progressBar = this.f42369h;
            if (progressBar instanceof LinearProgressIndicator) {
                int progress = progressBar.getProgress();
                ((LinearProgressIndicator) this.f42369h).a(i10, progress > 0 && progress <= i10);
                return;
            }
        }
        this.f42369h.setProgress(i10);
    }

    public Loader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Loader(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42365d = true;
        int color = context.getResources().getColor(android.R.color.transparent);
        int color2 = getResources().getColor(R.color.label_color);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P0.f38145i);
            this.f42363b = typedArrayObtainStyledAttributes.getColor(0, color);
            this.f42364c = typedArrayObtainStyledAttributes.getColor(2, color2);
            this.f42366e = typedArrayObtainStyledAttributes.getString(4);
            this.f42367f = typedArrayObtainStyledAttributes.getResourceId(5, R.layout.view_loader);
            this.f42370j = typedArrayObtainStyledAttributes.getBoolean(1, false);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.f42363b = color;
            this.f42367f = R.layout.view_loader;
        }
        LayoutInflater.from(context).inflate(this.f42367f, (ViewGroup) this, true);
        ((LinearLayout) findViewById(R.id.loader_background)).setBackgroundColor(this.f42363b);
        d();
        CustomTextView customTextView = (CustomTextView) findViewById(R.id.loader_text);
        this.f42368g = customTextView;
        String str = this.f42366e;
        if (str != null) {
            customTextView.setText(str);
        } else {
            customTextView.setVisibility(8);
        }
        this.l = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            int i10 = Loader.f42361y;
            Loader.this.a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i10 = Loader.f42361y;
            Loader.this.a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }
}
