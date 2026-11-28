package com.google.android.gms.cast.framework.internal.featurehighlight;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@androidx.annotation.Keep
public class HelpTextView extends android.widget.LinearLayout {
    android.widget.TextView bodyTextView;
    android.widget.TextView headerTextView;

    @androidx.annotation.Keep
    public HelpTextView(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    private void setTextAndVisibility(android.widget.TextView r1, java.lang.CharSequence r2) {
            r0 = this;
            r1.setText(r2)
            r0 = 1
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r0 == r2) goto Lc
            r0 = 0
            goto Le
        Lc:
            r0 = 8
        Le:
            r1.setVisibility(r0)
            return
    }

    @androidx.annotation.Keep
    public android.view.View asView() {
            r0 = this;
            return r0
    }

    @Override // android.view.View
    public void onFinishInflate() {
            r1 = this;
            super.onFinishInflate()
            r0 = 2131362263(0x7f0a01d7, float:1.8344302E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.getClass()
            r1.headerTextView = r0
            r0 = 2131362262(0x7f0a01d6, float:1.83443E38)
            android.view.View r0 = r1.findViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.getClass()
            r1.bodyTextView = r0
            return
    }

    @androidx.annotation.Keep
    public void setText(java.lang.CharSequence r2, java.lang.CharSequence r3) {
            r1 = this;
            android.widget.TextView r0 = r1.headerTextView
            r1.setTextAndVisibility(r0, r2)
            android.widget.TextView r2 = r1.bodyTextView
            r1.setTextAndVisibility(r2, r3)
            return
    }
}
