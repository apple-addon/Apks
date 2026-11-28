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
import com.google.android.exoplayer2.C16311C;
import com.google.android.material.snackbar.Snackbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Snackbar extends BaseTransientBottomBar<Snackbar> {

    /* JADX INFO: renamed from: E */
    public static final int[] f56537E = {R.attr.snackbarButtonStyle, R.attr.snackbarTextViewStyle};

    /* JADX INFO: renamed from: C */
    public final AccessibilityManager f56538C;

    /* JADX INFO: renamed from: D */
    public boolean f56539D;

    /* JADX INFO: compiled from: MusicApp */
    public static final class SnackbarLayout extends BaseTransientBottomBar.C17659g {
        public SnackbarLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C17659g, android.widget.FrameLayout, android.view.View
        public final void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            int childCount = getChildCount();
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getLayoutParams().width == -1) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, C16311C.BUFFER_FLAG_ENCRYPTED), View.MeasureSpec.makeMeasureSpec(childAt.getMeasuredHeight(), C16311C.BUFFER_FLAG_ENCRYPTED));
                }
            }
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C17659g, android.view.View
        public /* bridge */ /* synthetic */ void setBackground(Drawable drawable) {
            super.setBackground(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C17659g, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundDrawable(Drawable drawable) {
            super.setBackgroundDrawable(drawable);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C17659g, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintList(ColorStateList colorStateList) {
            super.setBackgroundTintList(colorStateList);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C17659g, android.view.View
        public /* bridge */ /* synthetic */ void setBackgroundTintMode(PorterDuff.Mode mode) {
            super.setBackgroundTintMode(mode);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C17659g, android.view.View
        public /* bridge */ /* synthetic */ void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.C17659g, android.view.View
        public /* bridge */ /* synthetic */ void setOnClickListener(View.OnClickListener onClickListener) {
            super.setOnClickListener(onClickListener);
        }

        public SnackbarLayout(Context context) {
            super(context, null);
        }
    }

    public Snackbar(Context context, ViewGroup viewGroup, SnackbarContentLayout snackbarContentLayout, SnackbarContentLayout snackbarContentLayout2) {
        super(context, viewGroup, snackbarContentLayout, snackbarContentLayout2);
        this.f56538C = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    @Override // com.google.android.material.snackbar.BaseTransientBottomBar
    /* JADX INFO: renamed from: b */
    public final void mo22481b() {
        m22482c(3);
    }

    /* JADX INFO: renamed from: k */
    public final void m22494k(int i10, final View.OnClickListener onClickListener) {
        CharSequence text = this.f56503h.getText(i10);
        Button actionView = ((SnackbarContentLayout) this.f56504i.getChildAt(0)).getActionView();
        if (TextUtils.isEmpty(text) || onClickListener == null) {
            actionView.setVisibility(8);
            actionView.setOnClickListener(null);
            this.f56539D = false;
        } else {
            this.f56539D = true;
            actionView.setVisibility(0);
            actionView.setText(text);
            actionView.setOnClickListener(new View.OnClickListener() { // from class: Df.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Snackbar snackbar = this.f2865a;
                    snackbar.getClass();
                    onClickListener.onClick(view);
                    snackbar.m22482c(1);
                }
            });
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m22495l() {
        C17668h c17668hM22498b = C17668h.m22498b();
        int i10 = this.f56506k;
        boolean z10 = false;
        int recommendedTimeoutMillis = -2;
        if (i10 != -2) {
            recommendedTimeoutMillis = this.f56538C.getRecommendedTimeoutMillis(i10, (this.f56539D ? 4 : 0) | 3);
        }
        BaseTransientBottomBar.C17655c c17655c = this.f56518w;
        synchronized (c17668hM22498b.f56552a) {
            try {
                if (c17668hM22498b.m22500c(c17655c)) {
                    C17668h.c cVar = c17668hM22498b.f56554c;
                    cVar.f56558b = recommendedTimeoutMillis;
                    c17668hM22498b.f56553b.removeCallbacksAndMessages(cVar);
                    c17668hM22498b.m22503f(c17668hM22498b.f56554c);
                    return;
                }
                C17668h.c cVar2 = c17668hM22498b.f56555d;
                if (cVar2 != null && cVar2.f56557a.get() == c17655c) {
                    z10 = true;
                }
                if (z10) {
                    c17668hM22498b.f56555d.f56558b = recommendedTimeoutMillis;
                } else {
                    c17668hM22498b.f56555d = new C17668h.c(recommendedTimeoutMillis, c17655c);
                }
                C17668h.c cVar3 = c17668hM22498b.f56554c;
                if (cVar3 == null || !c17668hM22498b.m22499a(cVar3, 4)) {
                    c17668hM22498b.f56554c = null;
                    C17668h.c cVar4 = c17668hM22498b.f56555d;
                    if (cVar4 != null) {
                        c17668hM22498b.f56554c = cVar4;
                        c17668hM22498b.f56555d = null;
                        C17668h.b bVar = cVar4.f56557a.get();
                        if (bVar != null) {
                            bVar.mo22490a();
                        } else {
                            c17668hM22498b.f56554c = null;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.Snackbar$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C17660a extends BaseTransientBottomBar.AbstractC17657e<Snackbar> {
        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC17657e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo1474b(Snackbar snackbar) {
        }

        @Override // com.google.android.material.snackbar.BaseTransientBottomBar.AbstractC17657e
        /* JADX INFO: renamed from: c */
        public void mo1473a(Snackbar snackbar, int i10) {
        }
    }
}
