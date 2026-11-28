package com.apple.android.music.common.views;

import android.content.Context;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.utils.C15566i1;
import p758m2.C20565g;
import p821q.C21673A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class EditorsTextParagraph extends C21673A {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f43477j = 0;

    /* JADX INFO: renamed from: g */
    public int f43478g;

    /* JADX INFO: renamed from: h */
    public int f43479h;

    /* JADX INFO: renamed from: com.apple.android.music.common.views.EditorsTextParagraph$a */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewTreeObserverOnPreDrawListenerC12060a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ CharSequence f43480a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f43481b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f43482c;

        public ViewTreeObserverOnPreDrawListenerC12060a(CharSequence charSequence, String str, int i10) {
            this.f43480a = charSequence;
            this.f43481b = str;
            this.f43482c = i10;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            EditorsTextParagraph editorsTextParagraph = EditorsTextParagraph.this;
            if (editorsTextParagraph.getLayout() == null) {
                return true;
            }
            int i10 = EditorsTextParagraph.f43477j;
            editorsTextParagraph.m16125h(this.f43481b, this.f43480a, this.f43482c);
            editorsTextParagraph.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.views.EditorsTextParagraph$b */
    /* JADX INFO: compiled from: MusicApp */
    public class C12061b extends ForegroundColorSpan {
        public C12061b() {
            super(EditorsTextParagraph.this.f43478g);
        }

        @Override // android.text.style.ForegroundColorSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint textPaint) {
            textPaint.setColor(EditorsTextParagraph.this.f43478g);
        }
    }

    public EditorsTextParagraph(Context context) {
        this(context, null, 0);
    }

    public int getCtaColor() {
        return this.f43478g;
    }

    /* JADX INFO: renamed from: h */
    public final void m16125h(String str, CharSequence charSequence, int i10) {
        getWidth();
        CharSequence charSequenceSubSequence = charSequence.subSequence(getLayout().getLineStart(0), getLayout().getLineEnd(0));
        CharSequence charSequenceSubSequence2 = charSequence.subSequence(getLayout().getLineStart(1), getLayout().getLineEnd(1));
        CharSequence charSequenceSubSequence3 = charSequence.subSequence(0, charSequenceSubSequence.length() + getPaint().breakText(charSequenceSubSequence2, 0, charSequenceSubSequence2.length(), true, getWidth() - i10, null));
        CharSequence charSequenceSubSequence4 = "";
        if (charSequenceSubSequence3 != null && charSequenceSubSequence3.length() != 0) {
            int length = charSequenceSubSequence3.length();
            int i11 = length - 1;
            int i12 = 0;
            while (Character.isWhitespace(charSequenceSubSequence3.charAt(i12)) && i12 < length) {
                i12++;
            }
            while (Character.isWhitespace(charSequenceSubSequence3.charAt(i11)) && i11 > 0) {
                i11--;
            }
            if (i11 > i12) {
                charSequenceSubSequence4 = charSequenceSubSequence3.subSequence(i12, i11 + 1);
            }
        }
        charSequenceSubSequence4.length();
        charSequenceSubSequence4.toString();
        CharSequence charSequenceConcat = TextUtils.concat(charSequenceSubSequence4, str);
        SpannableString spannableString = new SpannableString(charSequenceConcat);
        int length2 = charSequenceSubSequence4.length() + 4;
        int length3 = charSequenceConcat.length();
        spannableString.setSpan(new C12061b(), length2, length3, 33);
        spannableString.setSpan(new AbsoluteSizeSpan(getContext().getResources().getDimensionPixelSize(R.dimen.ellipsize_more_text_size)), length2, length3, 17);
        spannableString.setSpan(new C12094M(C20565g.m27112a(getContext(), R.font.semibold)), length2, length3, 17);
        setEllipsize(null);
        setText(spannableString);
        invalidate();
    }

    @Override // p821q.C21673A, android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f43479h == -1) {
            Layout layout = getLayout();
            if (layout != null && layout.getLineCount() > 2) {
                this.f43479h = 1;
                setMaxLines(2);
            } else if (layout == null || layout.getLineCount() != 2 || getLayout().getEllipsisStart(1) <= 0) {
                this.f43479h = 0;
            } else {
                this.f43479h = 1;
            }
        }
        if (this.f43479h == 1) {
            CharSequence text = getText();
            String str = "... " + getContext().getResources().getString(R.string.ellipsize_more);
            setText(str);
            Rect rect = new Rect();
            getPaint().getTextBounds(str, 0, str.length(), rect);
            int i14 = rect.right;
            setText(text);
            if (getLayout() != null) {
                m16125h(str, text, i14);
            } else {
                getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC12060a(text, str, i14));
            }
        }
    }

    public void setCtaColor(int i10) {
        this.f43478g = i10;
        invalidate();
        forceLayout();
        requestLayout();
    }

    public void setDarkBg(boolean z10) {
        if (z10) {
            this.f43478g = getResources().getColor(android.R.color.white);
        } else {
            this.f43478g = getResources().getColor(android.R.color.black);
        }
        invalidate();
        forceLayout();
        requestLayout();
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.f43479h = -1;
        super.setText(charSequence, bufferType);
        invalidate();
        forceLayout();
        requestLayout();
    }

    public EditorsTextParagraph(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EditorsTextParagraph(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f43479h = -1;
        C15566i1.m19448p(this, attributeSet);
    }
}
