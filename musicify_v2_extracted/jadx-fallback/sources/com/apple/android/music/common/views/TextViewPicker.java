package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class TextViewPicker extends android.widget.LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f42475a;

    public TextViewPicker(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public TextViewPicker(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public TextViewPicker(android.content.Context r4, android.util.AttributeSet r5, int r6) {
            r3 = this;
            r3.<init>(r4, r5, r6)
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r4)
            r1 = 2131560331(0x7f0d078b, float:1.8746031E38)
            r2 = 1
            r0.inflate(r1, r3, r2)
            int[] r0 = com.apple.android.music.P0.f38152q
            r1 = 0
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r0, r6, r1)
            int r5 = r4.getResourceId(r2, r1)
            r6 = 2
            int r6 = r4.getResourceId(r6, r1)
            android.content.res.Resources r0 = r3.getResources()
            r2 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r0 = r0.getDimension(r2)
            float r0 = r4.getDimension(r1, r0)
            r4.recycle()
            r4 = 2131364564(0x7f0a0ad4, float:1.8348969E38)
            android.view.View r4 = r3.findViewById(r4)
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r3.f42475a = r4
            if (r5 == 0) goto L40
            r4.setHint(r5)
        L40:
            if (r6 == 0) goto L45
            r4.setText(r6)
        L45:
            r3 = 0
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 == 0) goto L4e
            int r3 = (int) r0
            r4.setCompoundDrawablePadding(r3)
        L4e:
            return
    }

    public void setHint(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            java.lang.String r2 = r0.getString(r2)
            r1.setHint(r2)
            return
    }

    public void setHint(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.common.views.CustomTextView r0 = r0.f42475a
            r0.setHint(r1)
            return
    }

    public void setText(int r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            java.lang.String r2 = r0.getString(r2)
            r1.setText(r2)
            return
    }

    public void setText(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.common.views.CustomTextView r0 = r0.f42475a
            r0.setText(r1)
            return
    }
}
