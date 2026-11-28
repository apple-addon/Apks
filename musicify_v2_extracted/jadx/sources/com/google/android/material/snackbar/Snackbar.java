package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import com.apple.android.music.R;
import com.google.android.exoplayer2.C;
import com.google.android.material.snackbar.Snackbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Snackbar extends BaseTransientBottomBar<Snackbar> {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final int[] f55069E = {R.attr.snackbarButtonStyle, R.attr.snackbarTextViewStyle};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final AccessibilityManager f55070C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public boolean f55071D;

    /* JADX INFO: compiled from: MusicApp */
    public static final class SnackbarLayout extends BaseTransientBottomBar.g {
        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.g, android.widget.FrameLayout, android.view.View
        public final void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            int childCount = getChildCount();
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getLayoutParams().width == -1) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), C.BUFFER_FLAG_ENCRYPTED));
                }
            }
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.g, android.view.View
        public /* bridge */ /* synthetic */ void setBackground(Drawable drawable) {
            super.setBackground(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.g, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundDrawable(Drawable drawable) {
            super.setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.g, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintList(ColorStateList colorStateList) {
            super.setBackgroundTintList(colorStateList);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.g, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintMode(PorterDuff.Mode mode) {
            super.setBackgroundTintMode(mode);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.g, android.view.View
        public /* bridge */ /* synthetic */ void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.g, android.view.View
        public /* bridge */ /* synthetic */ void setOnClickListener(View.OnClickListener onClickListener) {
            super.setOnClickListener(onClickListener);
        }

        public SnackbarLayout(Context context) {
            super(context, null);
        }
    }

    public Snackbar(Context context, ViewGroup viewGroup, SnackbarContentLayout snackbarContentLayout, SnackbarContentLayout snackbarContentLayout2) {
        super(context, viewGroup, snackbarContentLayout, snackbarContentLayout2);
        this.f55070C = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    public final void b() {
        c(3);
    }

    public final void k(int i10, final View.OnClickListener onClickListener) {
        CharSequence text = this.f55038h.getText(i10);
        Button actionView = ((SnackbarContentLayout) this.f55039i.getChildAt(0)).getActionView();
        if (TextUtils.isEmpty(text) || onClickListener == null) {
            actionView.setVisibility(8);
            actionView.setOnClickListener(null);
            this.f55071D = false;
        } else {
            this.f55071D = true;
            actionView.setVisibility(0);
            actionView.setText(text);
            actionView.setOnClickListener(new View.OnClickListener() { // from class: Df.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Snackbar snackbar = this.f2863a;
                    snackbar.getClass();
                    onClickListener.onClick(view);
                    snackbar.c(1);
                }
            });
        }
    }

    public final void l() {
        h hVarB = h.b();
        int i10 = this.f55041k;
        boolean z10 = false;
        int recommendedTimeoutMillis = -2;
        if (i10 != -2) {
            recommendedTimeoutMillis = this.f55070C.getRecommendedTimeoutMillis(i10, (this.f55071D ? 4 : 0) | 3);
        }
        BaseTransientBottomBar.c cVar = this.w;
        synchronized (hVarB.f55084a) {
            try {
                if (hVarB.c(cVar)) {
                    h.c cVar2 = hVarB.f55086c;
                    cVar2.f55090b = recommendedTimeoutMillis;
                    hVarB.f55085b.removeCallbacksAndMessages(cVar2);
                    hVarB.f(hVarB.f55086c);
                    return;
                }
                h.c cVar3 = hVarB.f55087d;
                if (cVar3 != null && cVar3.f55089a.get() == cVar) {
                    z10 = true;
                }
                if (z10) {
                    hVarB.f55087d.f55090b = recommendedTimeoutMillis;
                } else {
                    hVarB.f55087d = new h.c(recommendedTimeoutMillis, cVar);
                }
                h.c cVar4 = hVarB.f55086c;
                if (cVar4 == null || !hVarB.a(cVar4, 4)) {
                    hVarB.f55086c = null;
                    h.c cVar5 = hVarB.f55087d;
                    if (cVar5 != null) {
                        hVarB.f55086c = cVar5;
                        hVarB.f55087d = null;
                        h.b bVar = cVar5.f55089a.get();
                        if (bVar != null) {
                            bVar.a();
                        } else {
                            hVarB.f55086c = null;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends BaseTransientBottomBar.e<Snackbar> {
        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(Snackbar snackbar) {
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.e
        /* JADX INFO: renamed from: c */
        public void a(Snackbar snackbar, int i10) {
        }
    }
}
