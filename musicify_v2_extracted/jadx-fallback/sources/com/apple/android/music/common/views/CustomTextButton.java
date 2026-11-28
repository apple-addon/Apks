package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomTextButton extends android.widget.Button {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.utils.C4180w f42234a;

    public CustomTextButton(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public CustomTextButton(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public CustomTextButton(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r1.<init>(r2, r3, r4)
            android.content.res.Resources r4 = r2.getResources()
            r0 = 2131165411(0x7f0700e3, float:1.7945038E38)
            float r4 = r4.getDimension(r0)
            if (r3 == 0) goto L1e
            int[] r0 = com.apple.android.music.P0.f38143g
            android.content.res.TypedArray r2 = r2.obtainStyledAttributes(r3, r0)
            r0 = 4
            float r4 = r2.getDimension(r0, r4)
            r2.recycle()
        L1e:
            float r2 = r1.getTextSize()
            com.apple.android.music.utils.w r0 = new com.apple.android.music.utils.w
            r0.<init>(r4, r2)
            r1.f42234a = r0
            boolean r2 = r1.isInEditMode()
            if (r2 != 0) goto L32
            com.apple.android.music.utils.i1.p(r1, r3)
        L32:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            if (r1 == 0) goto La
            com.apple.android.music.utils.w r1 = r0.f42234a
            r1.c(r0)
        La:
            return
    }

    public void setCustomFont(java.lang.String r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            android.graphics.Typeface r2 = com.apple.android.music.utils.b1.a(r0, r2)
            r1.setTypeface(r2)
            return
    }
}
