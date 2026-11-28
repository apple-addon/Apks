package com.apple.android.music.common.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.Html;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.apple.android.music.P0;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ExpandCollapseTextView extends CustomTextView {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final /* synthetic */ int f42311h0 = 0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f42312W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f42313a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public String f42314b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public String f42315c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public CharSequence f42316d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f42317e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public String f42318f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public View.OnClickListener f42319g0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ExpandCollapseTextView expandCollapseTextView = ExpandCollapseTextView.this;
            if (!expandCollapseTextView.f42312W) {
                CharSequence charSequenceFromHtml = com.apple.android.music.utils.L0.c(expandCollapseTextView.f42315c0) ? Html.fromHtml(expandCollapseTextView.f42315c0) : expandCollapseTextView.f42315c0;
                CharSequence text = expandCollapseTextView.getText();
                if (text != null && text.toString().equals(charSequenceFromHtml.toString())) {
                    int i10 = ExpandCollapseTextView.f42311h0;
                    return;
                }
            }
            if (expandCollapseTextView.f42312W) {
                expandCollapseTextView.l();
            } else {
                expandCollapseTextView.m();
                com.apple.android.music.metrics.b.u(expandCollapseTextView.getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, "More", null, null, null, null, expandCollapseTextView.getActionContext());
            }
            View.OnClickListener onClickListener = expandCollapseTextView.f42319g0;
            if (onClickListener != null) {
                onClickListener.onClick(expandCollapseTextView);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements ViewTreeObserver.OnPreDrawListener {
        public b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ExpandCollapseTextView expandCollapseTextView = ExpandCollapseTextView.this;
            if (expandCollapseTextView.getLayout() == null) {
                return true;
            }
            int i10 = ExpandCollapseTextView.f42311h0;
            expandCollapseTextView.o();
            expandCollapseTextView.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    public ExpandCollapseTextView(Context context) {
        this(context, null, 0);
    }

    public String getActionContext() {
        return this.f42318f0;
    }

    public final void l() {
        this.f42312W = false;
        super.setText(com.apple.android.music.utils.L0.c(this.f42316d0.toString()) ? Html.fromHtml(this.f42316d0.toString()) : this.f42316d0, TextView.BufferType.SPANNABLE);
        requestLayout();
    }

    public final void m() {
        this.f42312W = true;
        super.setText(com.apple.android.music.utils.L0.c(this.f42315c0) ? Html.fromHtml(this.f42315c0) : this.f42315c0, TextView.BufferType.SPANNABLE);
        requestLayout();
    }

    public final CharSequence n(ExpandCollapseTextView expandCollapseTextView, String str) {
        if (expandCollapseTextView.getLineCount() <= this.f42313a0) {
            return null;
        }
        Layout layout = expandCollapseTextView.getLayout();
        int lineStart = layout.getLineStart(0);
        int lineStart2 = layout.getLineStart(this.f42313a0 - 1);
        int lineEnd = layout.getLineEnd(this.f42313a0 - 1);
        String str2 = "...&nbsp;<small><font color=" + this.f42317e0 + "><b>" + str + "</b></font></small>";
        Spanned spannedFromHtml = Html.fromHtml(str2);
        TextView.BufferType bufferType = TextView.BufferType.SPANNABLE;
        super.setText(spannedFromHtml, bufferType);
        Rect rect = new Rect();
        getPaint().getTextBounds(spannedFromHtml, 0, spannedFromHtml.length(), rect);
        int i10 = rect.right;
        super.setText(this.f42315c0, bufferType);
        CharSequence charSequenceSubSequence = this.f42315c0.subSequence(lineStart2, lineEnd);
        int iBreakText = lineStart2 + getPaint().breakText(charSequenceSubSequence, 0, charSequenceSubSequence.length(), true, getWidth() - i10, null);
        String strSubstring = iBreakText > 0 ? this.f42315c0.substring(lineStart, iBreakText) : this.f42315c0;
        if (!com.apple.android.music.utils.L0.c(this.f42315c0)) {
            return TextUtils.concat(strSubstring, Html.fromHtml(str2));
        }
        return Html.fromHtml(strSubstring + str2);
    }

    public final void o() {
        if (this.f42316d0 == null) {
            CharSequence charSequenceN = n(this, this.f42314b0);
            this.f42316d0 = charSequenceN;
            if (charSequenceN == null) {
                this.f42316d0 = this.f42315c0;
            }
        }
        if (this.f42312W || this.f42316d0.equals(getText())) {
            return;
        }
        l();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(Html.fromHtml(this.f42315c0));
    }

    @Override // p330q.A, android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (getLayout() != null) {
            o();
        } else {
            getViewTreeObserver().addOnPreDrawListener(new b());
        }
        super.onMeasure(i10, i11);
    }

    public void setActionContext(String str) {
        this.f42318f0 = str;
    }

    public void setCustomEllipsizeText(String str) {
        this.f42314b0 = str;
        setEllipsize(null);
    }

    public void setExpanded(boolean z10) {
        if (this.f42312W == z10) {
            return;
        }
        this.f42312W = z10;
        if (this.f42316d0 == null) {
            CharSequence charSequenceN = n(this, this.f42314b0);
            this.f42316d0 = charSequenceN;
            if (charSequenceN == null) {
                this.f42316d0 = this.f42315c0;
            }
        }
        if (!z10) {
            l();
        } else {
            m();
            com.apple.android.music.metrics.b.u(getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, "More", null, null, null, null, getActionContext());
        }
    }

    public void setExternalListener(View.OnClickListener onClickListener) {
        this.f42319g0 = onClickListener;
    }

    public void setMaxCollapseLines(int i10) {
        this.f42313a0 = i10;
    }

    public void setMoreColor(int i10) {
        this.f42317e0 = i10;
    }

    @Override // com.apple.android.music.common.views.CustomTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (charSequence == null || charSequence.toString().equals(this.f42315c0)) {
            return;
        }
        this.f42316d0 = null;
        this.f42312W = false;
        String strReplace = charSequence.toString().replace("\n", "<br/>");
        this.f42315c0 = strReplace;
        super.setText(com.apple.android.music.utils.L0.c(strReplace) ? Html.fromHtml(this.f42315c0) : this.f42315c0, bufferType);
    }

    public ExpandCollapseTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ExpandCollapseTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f42312W = false;
        this.f42313a0 = 2;
        this.f42319g0 = null;
        setOnClickListener(new a());
        setCustomEllipsizeText(context.getString(R.string.ellipsize_more));
        setMovementMethod(new ScrollingMovementMethod());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, P0.f38144h);
        try {
            this.f42313a0 = typedArrayObtainStyledAttributes.getInt(1, 2);
            this.f42317e0 = typedArrayObtainStyledAttributes.getColor(2, context.getColor(R.color.label_color));
            typedArrayObtainStyledAttributes.getBoolean(0, true);
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
            setBackgroundResource(typedValue.resourceId);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setEllipsizeEnabled(boolean z10) {
    }
}
