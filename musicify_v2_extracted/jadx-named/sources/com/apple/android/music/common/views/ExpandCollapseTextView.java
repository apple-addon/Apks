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
import com.apple.android.music.C10587P0;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.utils.C15506L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ExpandCollapseTextView extends CustomTextView {

    /* JADX INFO: renamed from: h0 */
    public static final /* synthetic */ int f43509h0 = 0;

    /* JADX INFO: renamed from: W */
    public boolean f43510W;

    /* JADX INFO: renamed from: a0 */
    public int f43511a0;

    /* JADX INFO: renamed from: b0 */
    public String f43512b0;

    /* JADX INFO: renamed from: c0 */
    public String f43513c0;

    /* JADX INFO: renamed from: d0 */
    public CharSequence f43514d0;

    /* JADX INFO: renamed from: e0 */
    public int f43515e0;

    /* JADX INFO: renamed from: f0 */
    public String f43516f0;

    /* JADX INFO: renamed from: g0 */
    public View.OnClickListener f43517g0;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.ExpandCollapseTextView$a */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC12073a implements View.OnClickListener {
        public ViewOnClickListenerC12073a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ExpandCollapseTextView expandCollapseTextView = ExpandCollapseTextView.this;
            if (!expandCollapseTextView.f43510W) {
                CharSequence charSequenceFromHtml = C15506L0.m19368c(expandCollapseTextView.f43513c0) ? Html.fromHtml(expandCollapseTextView.f43513c0) : expandCollapseTextView.f43513c0;
                CharSequence text = expandCollapseTextView.getText();
                if (text != null && text.toString().equals(charSequenceFromHtml.toString())) {
                    int i10 = ExpandCollapseTextView.f43509h0;
                    return;
                }
            }
            if (expandCollapseTextView.f43510W) {
                expandCollapseTextView.m16128l();
            } else {
                expandCollapseTextView.m16129m();
                EnumC13331b.m16922u(expandCollapseTextView.getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, "More", null, null, null, null, expandCollapseTextView.getActionContext());
            }
            View.OnClickListener onClickListener = expandCollapseTextView.f43517g0;
            if (onClickListener != null) {
                onClickListener.onClick(expandCollapseTextView);
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.ExpandCollapseTextView$b */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewTreeObserverOnPreDrawListenerC12074b implements ViewTreeObserver.OnPreDrawListener {
        public ViewTreeObserverOnPreDrawListenerC12074b() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            ExpandCollapseTextView expandCollapseTextView = ExpandCollapseTextView.this;
            if (expandCollapseTextView.getLayout() == null) {
                return true;
            }
            int i10 = ExpandCollapseTextView.f43509h0;
            expandCollapseTextView.m16131o();
            expandCollapseTextView.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    public ExpandCollapseTextView(Context context) {
        this(context, null, 0);
    }

    public String getActionContext() {
        return this.f43516f0;
    }

    /* JADX INFO: renamed from: l */
    public final void m16128l() {
        this.f43510W = false;
        super.setText(C15506L0.m19368c(this.f43514d0.toString()) ? Html.fromHtml(this.f43514d0.toString()) : this.f43514d0, TextView.BufferType.SPANNABLE);
        requestLayout();
    }

    /* JADX INFO: renamed from: m */
    public final void m16129m() {
        this.f43510W = true;
        super.setText(C15506L0.m19368c(this.f43513c0) ? Html.fromHtml(this.f43513c0) : this.f43513c0, TextView.BufferType.SPANNABLE);
        requestLayout();
    }

    /* JADX INFO: renamed from: n */
    public final CharSequence m16130n(ExpandCollapseTextView expandCollapseTextView, String str) {
        if (expandCollapseTextView.getLineCount() <= this.f43511a0) {
            return null;
        }
        Layout layout = expandCollapseTextView.getLayout();
        int lineStart = layout.getLineStart(0);
        int lineStart2 = layout.getLineStart(this.f43511a0 - 1);
        int lineEnd = layout.getLineEnd(this.f43511a0 - 1);
        String str2 = "...&nbsp;<small><font color=" + this.f43515e0 + "><b>" + str + "</b></font></small>";
        Spanned spannedFromHtml = Html.fromHtml(str2);
        TextView.BufferType bufferType = TextView.BufferType.SPANNABLE;
        super.setText(spannedFromHtml, bufferType);
        Rect rect = new Rect();
        getPaint().getTextBounds(spannedFromHtml, 0, spannedFromHtml.length(), rect);
        int i10 = rect.right;
        super.setText(this.f43513c0, bufferType);
        CharSequence charSequenceSubSequence = this.f43513c0.subSequence(lineStart2, lineEnd);
        int iBreakText = lineStart2 + getPaint().breakText(charSequenceSubSequence, 0, charSequenceSubSequence.length(), true, getWidth() - i10, null);
        String strSubstring = iBreakText > 0 ? this.f43513c0.substring(lineStart, iBreakText) : this.f43513c0;
        if (!C15506L0.m19368c(this.f43513c0)) {
            return TextUtils.concat(strSubstring, Html.fromHtml(str2));
        }
        return Html.fromHtml(strSubstring + str2);
    }

    /* JADX INFO: renamed from: o */
    public final void m16131o() {
        if (this.f43514d0 == null) {
            CharSequence charSequenceM16130n = m16130n(this, this.f43512b0);
            this.f43514d0 = charSequenceM16130n;
            if (charSequenceM16130n == null) {
                this.f43514d0 = this.f43513c0;
            }
        }
        if (this.f43510W || this.f43514d0.equals(getText())) {
            return;
        }
        m16128l();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setText(Html.fromHtml(this.f43513c0));
    }

    @Override // p821q.C21673A, android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (getLayout() != null) {
            m16131o();
        } else {
            getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC12074b());
        }
        super.onMeasure(i10, i11);
    }

    public void setActionContext(String str) {
        this.f43516f0 = str;
    }

    public void setCustomEllipsizeText(String str) {
        this.f43512b0 = str;
        setEllipsize(null);
    }

    public void setExpanded(boolean z10) {
        if (this.f43510W == z10) {
            return;
        }
        this.f43510W = z10;
        if (this.f43514d0 == null) {
            CharSequence charSequenceM16130n = m16130n(this, this.f43512b0);
            this.f43514d0 = charSequenceM16130n;
            if (charSequenceM16130n == null) {
                this.f43514d0 = this.f43513c0;
            }
        }
        if (!z10) {
            m16128l();
        } else {
            m16129m();
            EnumC13331b.m16922u(getContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, "More", null, null, null, null, getActionContext());
        }
    }

    public void setExternalListener(View.OnClickListener onClickListener) {
        this.f43517g0 = onClickListener;
    }

    public void setMaxCollapseLines(int i10) {
        this.f43511a0 = i10;
    }

    public void setMoreColor(int i10) {
        this.f43515e0 = i10;
    }

    @Override // com.apple.android.music.common.views.CustomTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (charSequence == null || charSequence.toString().equals(this.f43513c0)) {
            return;
        }
        this.f43514d0 = null;
        this.f43510W = false;
        String strReplace = charSequence.toString().replace("\n", "<br/>");
        this.f43513c0 = strReplace;
        super.setText(C15506L0.m19368c(strReplace) ? Html.fromHtml(this.f43513c0) : this.f43513c0, bufferType);
    }

    public ExpandCollapseTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ExpandCollapseTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43510W = false;
        this.f43511a0 = 2;
        this.f43517g0 = null;
        setOnClickListener(new ViewOnClickListenerC12073a());
        setCustomEllipsizeText(context.getString(R.string.ellipsize_more));
        setMovementMethod(new ScrollingMovementMethod());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10587P0.f38769h);
        try {
            this.f43511a0 = typedArrayObtainStyledAttributes.getInt(1, 2);
            this.f43515e0 = typedArrayObtainStyledAttributes.getColor(2, context.getColor(R.color.label_color));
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
