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
import com.apple.android.music.C10587P0;
import com.apple.android.music.R;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import java.util.HashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Loader extends RelativeLayout {

    /* JADX INFO: renamed from: y */
    public static final /* synthetic */ int f43559y = 0;

    /* JADX INFO: renamed from: a */
    public ProgressBar f43560a;

    /* JADX INFO: renamed from: b */
    public int f43561b;

    /* JADX INFO: renamed from: c */
    public int f43562c;

    /* JADX INFO: renamed from: d */
    public boolean f43563d;

    /* JADX INFO: renamed from: e */
    public final String f43564e;

    /* JADX INFO: renamed from: f */
    public final int f43565f;

    /* JADX INFO: renamed from: g */
    public final CustomTextView f43566g;

    /* JADX INFO: renamed from: h */
    public ProgressBar f43567h;

    /* JADX INFO: renamed from: j */
    public final boolean f43568j;

    /* JADX INFO: renamed from: k */
    public AnimatorSet f43569k;

    /* JADX INFO: renamed from: l */
    public final Handler f43570l;

    /* JADX INFO: renamed from: x */
    public boolean f43571x;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.Loader$a */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC12091a implements Runnable {
        public RunnableC12091a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Loader loader = Loader.this;
            loader.f43571x = false;
            if (loader.f43560a == null) {
                loader.m16162d();
            }
            AnimatorSet animatorSet = loader.f43569k;
            if (animatorSet != null) {
                animatorSet.end();
                loader.f43569k = null;
            }
            loader.setAlpha(1.0f);
            if (loader.getVisibility() == 8) {
                loader.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.Loader$b */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC12092b implements Runnable {
        public RunnableC12092b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Loader.this.m16161c();
        }
    }

    public Loader(Context context) {
        this(context, null, 0);
    }

    private Animator.AnimatorListener getAnimationListener() {
        return new C12093c();
    }

    /* JADX INFO: renamed from: a */
    public final void m16159a() {
        this.f43569k = null;
        if (getVisibility() == 0) {
            setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m16160b() {
        this.f43570l.removeCallbacksAndMessages(null);
        this.f43571x = false;
        this.f43570l.post(new RunnableC12092b());
    }

    /* JADX INFO: renamed from: c */
    public final void m16161c() {
        AnimatorSet animatorSet = this.f43569k;
        if (animatorSet != null) {
            animatorSet.end();
            this.f43569k = null;
        }
        if (!this.f43563d) {
            m16159a();
            return;
        }
        this.f43569k = new AnimatorSet();
        HashSet hashSet = new HashSet();
        hashSet.add(ObjectAnimator.ofFloat(this, "alpha", 0.0f));
        this.f43569k.playTogether(hashSet);
        this.f43569k.setDuration(400L);
        this.f43569k.setInterpolator(new DecelerateInterpolator());
        this.f43569k.addListener(getAnimationListener());
        this.f43569k.start();
    }

    /* JADX INFO: renamed from: d */
    public final void m16162d() {
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.loader);
        this.f43560a = progressBar;
        if (!this.f43568j) {
            progressBar.setIndeterminateTintList(new ColorStateList(new int[][]{new int[]{-16842919}}, new int[]{this.f43562c}));
            return;
        }
        progressBar.setVisibility(8);
        ProgressBar progressBar2 = (ProgressBar) findViewById(R.id.horizontal_loader);
        this.f43567h = progressBar2;
        progressBar2.setVisibility(0);
    }

    /* JADX INFO: renamed from: e */
    public final void m16163e(boolean z10) {
        if (this.f43571x) {
            return;
        }
        int i10 = z10 ? 1500 : 0;
        this.f43570l.removeCallbacksAndMessages(null);
        this.f43570l.postDelayed(new RunnableC12091a(), i10);
        this.f43571x = true;
    }

    @Override // android.view.View
    public final boolean isShown() {
        return this.f43571x || super.isShown();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (getVisibility() == 0) {
            setVisibility(8);
        }
        this.f43570l.removeCallbacksAndMessages(null);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f43561b = i10;
        ((LinearLayout) findViewById(R.id.loader_background)).setBackgroundColor(this.f43561b);
    }

    public void setEnableFadeOutAnimation(boolean z10) {
        this.f43563d = z10;
    }

    public void setIsIndeterminate(boolean z10) {
        this.f43567h.setIndeterminate(z10);
    }

    public void setLoaderSize(int i10) {
        ViewGroup.LayoutParams layoutParams = this.f43567h.getLayoutParams();
        layoutParams.width = i10;
        this.f43567h.setLayoutParams(layoutParams);
    }

    public void setLoaderText(String str) {
        if (str == null || str.isEmpty()) {
            this.f43566g.setVisibility(8);
            return;
        }
        if (this.f43566g.getVisibility() != 0) {
            this.f43566g.setVisibility(0);
        }
        this.f43566g.setText(str);
    }

    public void setLoaderTextColor(int i10) {
        this.f43566g.setTextColor(i10);
    }

    public void setPrimaryColor(int i10) {
        this.f43562c = i10;
        m16162d();
    }

    public void setProgress(int i10) {
        if (i10 > 0) {
            ProgressBar progressBar = this.f43567h;
            if (progressBar instanceof LinearProgressIndicator) {
                int progress = progressBar.getProgress();
                ((LinearProgressIndicator) this.f43567h).mo22450a(i10, progress > 0 && progress <= i10);
                return;
            }
        }
        this.f43567h.setProgress(i10);
    }

    public Loader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Loader(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43563d = true;
        int color = context.getResources().getColor(android.R.color.transparent);
        int color2 = getResources().getColor(R.color.label_color);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38770i);
            this.f43561b = typedArrayObtainStyledAttributes.getColor(0, color);
            this.f43562c = typedArrayObtainStyledAttributes.getColor(2, color2);
            this.f43564e = typedArrayObtainStyledAttributes.getString(4);
            this.f43565f = typedArrayObtainStyledAttributes.getResourceId(5, R.layout.view_loader);
            this.f43568j = typedArrayObtainStyledAttributes.getBoolean(1, false);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.f43561b = color;
            this.f43565f = R.layout.view_loader;
        }
        LayoutInflater.from(context).inflate(this.f43565f, (ViewGroup) this, true);
        ((LinearLayout) findViewById(R.id.loader_background)).setBackgroundColor(this.f43561b);
        m16162d();
        CustomTextView customTextView = (CustomTextView) findViewById(R.id.loader_text);
        this.f43566g = customTextView;
        String str = this.f43564e;
        if (str != null) {
            customTextView.setText(str);
        } else {
            customTextView.setVisibility(8);
        }
        this.f43570l = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.Loader$c */
    /* JADX INFO: compiled from: MusicApp */
    public class C12093c implements Animator.AnimatorListener {
        public C12093c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            int i10 = Loader.f43559y;
            Loader.this.m16159a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i10 = Loader.f43559y;
            Loader.this.m16159a();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }
}
