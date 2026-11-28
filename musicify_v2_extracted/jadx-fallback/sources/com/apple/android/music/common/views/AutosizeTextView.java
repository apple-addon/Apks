package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class AutosizeTextView extends com.apple.android.music.common.views.CustomTextView {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public android.text.Spanned f42197W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.apple.android.music.utils.C4180w f42198a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f42199b0;

    public AutosizeTextView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public AutosizeTextView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public AutosizeTextView(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r1.<init>(r2, r3, r4)
            r4 = 0
            r1.f42199b0 = r4
            android.content.res.Resources r4 = r2.getResources()
            r0 = 2131166212(0x7f070404, float:1.7946663E38)
            float r4 = r4.getDimension(r0)
            if (r3 == 0) goto L21
            int[] r0 = com.apple.android.music.P0.f38138b
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3, r0)
            r3 = 1
            float r4 = r2.getDimension(r3, r4)
            r2.recycle()
        L21:
            float r2 = r1.getTextSize()
            com.apple.android.music.utils.w r3 = new com.apple.android.music.utils.w
            r3.<init>(r4, r2)
            r1.f42198a0 = r3
            android.text.TextPaint r2 = r1.getPaint()
            float r2 = r2.descent()
            r3 = 1065353216(0x3f800000, float:1.0)
            r1.setLineSpacing(r2, r3)
            return
    }

    @Override // p330q.A, android.widget.TextView, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            if (r1 == 0) goto L25
            android.text.Spanned r1 = r0.f42197W
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            com.apple.android.music.utils.w r2 = r0.f42198a0
            if (r1 != 0) goto L22
            boolean r1 = r2.b(r0)
            if (r1 == 0) goto L25
            r1 = 1
            r0.f42199b0 = r1
            com.apple.android.music.common.views.b r1 = new com.apple.android.music.common.views.b
            r2 = 0
            r1.<init>(r0, r2)
            r0.post(r1)
            return
        L22:
            r2.c(r0)
        L25:
            return
    }

    public void setCompactTextAlternative(java.lang.String r1) {
            r0 = this;
            if (r1 == 0) goto L3
            goto L5
        L3:
            java.lang.String r1 = ""
        L5:
            android.text.Spanned r1 = android.text.Html.fromHtml(r1)
            r0.f42197W = r1
            return
    }

    public void setMaxTextSize(float r1) {
            r0 = this;
            com.apple.android.music.utils.w r0 = r0.f42198a0
            r0.f51458a = r1
            return
    }

    public void setMinTextSize(float r1) {
            r0 = this;
            com.apple.android.music.utils.w r0 = r0.f42198a0
            r0.f51459b = r1
            return
    }

    @Override // com.apple.android.music.common.views.CustomTextView, android.widget.TextView
    public final void setText(java.lang.CharSequence r2, android.widget.TextView.BufferType r3) {
            r1 = this;
            boolean r0 = r1.f42199b0
            if (r0 == 0) goto La
            android.text.Spanned r2 = r1.f42197W
            super.setText(r2, r3)
            return
        La:
            super.setText(r2, r3)
            return
    }
}
