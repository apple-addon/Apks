package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Monogram extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f42389f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f42390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.common.views.CircleView f42391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f42392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f42393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f42394e;

    public Monogram(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public Monogram(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public Monogram(android.content.Context r4, android.util.AttributeSet r5, int r6) {
            r3 = this;
            r3.<init>(r4, r5, r6)
            android.content.Context r6 = r3.getContext()
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r6)
            r0 = 2131560361(0x7f0d07a9, float:1.8746092E38)
            r1 = 1
            r6.inflate(r0, r3, r1)
            r6 = 2131363418(0x7f0a065a, float:1.8346644E38)
            android.view.View r6 = r3.findViewById(r6)
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r3.f42390a = r6
            r6 = 2131363417(0x7f0a0659, float:1.8346642E38)
            android.view.View r6 = r3.findViewById(r6)
            com.apple.android.music.common.views.CircleView r6 = (com.apple.android.music.common.views.CircleView) r6
            r3.f42391b = r6
            if (r5 == 0) goto La7
            int[] r6 = com.apple.android.music.P0.l
            android.content.res.TypedArray r5 = r4.obtainStyledAttributes(r5, r6)
            r6 = 5
            r0 = 0
            boolean r6 = r5.getBoolean(r6, r0)
            r3.f42394e = r6
            android.content.res.Resources r4 = r4.getResources()
            r6 = 2131100754(0x7f060452, float:1.7813898E38)
            int r4 = r4.getColor(r6)
            r6 = 4
            int r4 = r5.getColor(r6, r4)
            r3.f42392c = r4
            int r4 = r5.getColor(r0, r0)
            r3.f42393d = r4
            int r4 = r5.getDimensionPixelSize(r1, r0)
            android.content.Context r6 = r3.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r1 = 2131165412(0x7f0700e4, float:1.794504E38)
            int r6 = r6.getDimensionPixelSize(r1)
            r1 = 3
            int r6 = r5.getDimensionPixelSize(r1, r6)
            android.content.Context r1 = r3.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165413(0x7f0700e5, float:1.7945042E38)
            int r1 = r1.getDimensionPixelSize(r2)
            r2 = 2
            int r1 = r5.getDimensionPixelSize(r2, r1)
            r5.recycle()
            com.apple.android.music.common.views.CustomTextView r5 = r3.f42390a
            int r2 = r3.f42392c
            r5.setTextColor(r2)
            com.apple.android.music.common.views.CustomTextView r5 = r3.f42390a
            float r1 = (float) r1
            r5.setTextSize(r0, r1)
            int r5 = r3.f42393d
            if (r5 == 0) goto La0
            com.apple.android.music.common.views.CircleView r0 = r3.f42391b
            r0.setColor(r5)
            com.apple.android.music.common.views.CircleView r5 = r3.f42391b
            r5.setRadius(r6)
            com.apple.android.music.common.views.CircleView r3 = r3.f42391b
            r3.setStroke(r4)
            return
        La0:
            com.apple.android.music.common.views.CircleView r3 = r3.f42391b
            r4 = 8
            r3.setVisibility(r4)
        La7:
            return
    }

    public final void a(java.lang.String r4) {
            r3 = this;
            java.lang.String r4 = com.apple.android.music.utils.C4153i.f(r4)
            int r0 = r4.length()
            r1 = 2
            r2 = 0
            if (r0 <= r1) goto L15
            java.lang.String r4 = r4.substring(r2, r1)
            java.lang.String r4 = r4.toUpperCase()
            goto L19
        L15:
            java.lang.String r4 = r4.toUpperCase()
        L19:
            boolean r0 = r3.f42394e
            if (r0 == 0) goto L2b
            com.apple.android.music.common.views.CustomTextView r0 = r3.f42390a
            v2.b$a r1 = B2.f.a(r0)
            v2.b$b r4 = p430v2.b.a(r4, r1)
            r0.setTextFuture(r4)
            goto L30
        L2b:
            com.apple.android.music.common.views.CustomTextView r0 = r3.f42390a
            r0.setText(r4)
        L30:
            com.apple.android.music.common.views.CustomTextView r4 = r3.f42390a
            r4.setVisibility(r2)
            int r4 = r3.f42393d
            if (r4 == 0) goto L3e
            com.apple.android.music.common.views.CircleView r3 = r3.f42391b
            r3.setVisibility(r2)
        L3e:
            return
    }

    public java.lang.String getText() {
            r0 = this;
            com.apple.android.music.common.views.CustomTextView r0 = r0.f42390a
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            return r0
    }

    public void setInitialsSize(float r2) {
            r1 = this;
            com.apple.android.music.common.views.CustomTextView r1 = r1.f42390a
            r0 = 0
            r1.setTextSize(r0, r2)
            return
    }

    public void setUserName(java.lang.CharSequence r1) {
            r0 = this;
            if (r1 == 0) goto L9
            java.lang.String r1 = r1.toString()
            r0.a(r1)
        L9:
            return
    }

    public void setUserName(java.lang.String r1) {
            r0 = this;
            if (r1 == 0) goto L5
            r0.a(r1)
        L5:
            return
    }
}
