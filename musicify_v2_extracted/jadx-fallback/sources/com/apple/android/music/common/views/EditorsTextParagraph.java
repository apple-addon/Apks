package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class EditorsTextParagraph extends p330q.A {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f42279j = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f42280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f42281h;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.CharSequence f42282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f42283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f42284c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.EditorsTextParagraph f42285d;

        public a(com.apple.android.music.common.views.EditorsTextParagraph r1, java.lang.CharSequence r2, java.lang.String r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f42285d = r1
                r0.f42282a = r2
                r0.f42283b = r3
                r0.f42284c = r4
                return
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
                r4 = this;
                com.apple.android.music.common.views.EditorsTextParagraph r0 = r4.f42285d
                android.text.Layout r1 = r0.getLayout()
                if (r1 == 0) goto L1a
                int r1 = com.apple.android.music.common.views.EditorsTextParagraph.f42279j
                java.lang.String r1 = r4.f42283b
                int r2 = r4.f42284c
                java.lang.CharSequence r3 = r4.f42282a
                r0.h(r1, r3, r2)
                android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
                r0.removeOnPreDrawListener(r4)
            L1a:
                r4 = 1
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends android.text.style.ForegroundColorSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.EditorsTextParagraph f42286a;

        public b(com.apple.android.music.common.views.EditorsTextParagraph r1) {
                r0 = this;
                r0.f42286a = r1
                int r1 = r1.f42280g
                r0.<init>(r1)
                return
        }

        @Override // android.text.style.ForegroundColorSpan, android.text.style.CharacterStyle
        public final void updateDrawState(android.text.TextPaint r1) {
                r0 = this;
                com.apple.android.music.common.views.EditorsTextParagraph r0 = r0.f42286a
                int r0 = r0.f42280g
                r1.setColor(r0)
                return
        }
    }

    public EditorsTextParagraph(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public EditorsTextParagraph(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public EditorsTextParagraph(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r1 = -1
            r0.f42281h = r1
            com.apple.android.music.utils.i1.p(r0, r2)
            return
    }

    public int getCtaColor() {
            r0 = this;
            int r0 = r0.f42280g
            return r0
    }

    public final void h(java.lang.String r13, java.lang.CharSequence r14, int r15) {
            r12 = this;
            r12.getWidth()
            android.text.Layout r0 = r12.getLayout()
            r1 = 0
            int r0 = r0.getLineStart(r1)
            android.text.Layout r2 = r12.getLayout()
            int r2 = r2.getLineEnd(r1)
            java.lang.CharSequence r0 = r14.subSequence(r0, r2)
            android.text.Layout r2 = r12.getLayout()
            r3 = 1
            int r2 = r2.getLineStart(r3)
            android.text.Layout r4 = r12.getLayout()
            int r4 = r4.getLineEnd(r3)
            java.lang.CharSequence r6 = r14.subSequence(r2, r4)
            android.text.TextPaint r5 = r12.getPaint()
            int r8 = r6.length()
            int r2 = r12.getWidth()
            int r2 = r2 - r15
            float r10 = (float) r2
            r7 = 0
            r9 = 1
            r11 = 0
            int r15 = r5.breakText(r6, r7, r8, r9, r10, r11)
            int r0 = r0.length()
            int r0 = r0 + r15
            java.lang.CharSequence r14 = r14.subSequence(r1, r0)
            java.lang.String r15 = ""
            if (r14 == 0) goto L81
            int r0 = r14.length()
            if (r0 != 0) goto L56
            goto L81
        L56:
            int r0 = r14.length()
            int r2 = r0 + (-1)
            r4 = r1
        L5d:
            char r5 = r14.charAt(r4)
            boolean r5 = java.lang.Character.isWhitespace(r5)
            if (r5 == 0) goto L6b
            if (r4 >= r0) goto L6b
            int r4 = r4 + r3
            goto L5d
        L6b:
            char r0 = r14.charAt(r2)
            boolean r0 = java.lang.Character.isWhitespace(r0)
            if (r0 == 0) goto L7a
            if (r2 <= 0) goto L7a
            int r2 = r2 + (-1)
            goto L6b
        L7a:
            if (r2 <= r4) goto L81
            int r2 = r2 + r3
            java.lang.CharSequence r15 = r14.subSequence(r4, r2)
        L81:
            r15.length()
            r15.toString()
            r14 = 2
            java.lang.CharSequence[] r14 = new java.lang.CharSequence[r14]
            r14[r1] = r15
            r14[r3] = r13
            java.lang.CharSequence r13 = android.text.TextUtils.concat(r14)
            android.text.SpannableString r14 = new android.text.SpannableString
            r14.<init>(r13)
            int r15 = r15.length()
            int r15 = r15 + 4
            int r13 = r13.length()
            com.apple.android.music.common.views.EditorsTextParagraph$b r0 = new com.apple.android.music.common.views.EditorsTextParagraph$b
            r0.<init>(r12)
            r1 = 33
            r14.setSpan(r0, r15, r13, r1)
            android.text.style.AbsoluteSizeSpan r0 = new android.text.style.AbsoluteSizeSpan
            android.content.Context r1 = r12.getContext()
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165489(0x7f070131, float:1.7945197E38)
            int r1 = r1.getDimensionPixelSize(r2)
            r0.<init>(r1)
            r1 = 17
            r14.setSpan(r0, r15, r13, r1)
            android.content.Context r0 = r12.getContext()
            r2 = 2131296321(0x7f090041, float:1.8210555E38)
            android.graphics.Typeface r0 = p253m2.g.a(r0, r2)
            com.apple.android.music.common.views.M r2 = new com.apple.android.music.common.views.M
            r2.<init>(r0)
            r14.setSpan(r2, r15, r13, r1)
            r13 = 0
            r12.setEllipsize(r13)
            r12.setText(r14)
            r12.invalidate()
            return
    }

    @Override // p330q.A, android.widget.TextView, android.view.View
    public final void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
            r1 = this;
            super.onLayout(r2, r3, r4, r5, r6)
            int r2 = r1.f42281h
            r3 = 0
            r4 = -1
            r5 = 1
            if (r2 != r4) goto L37
            android.text.Layout r2 = r1.getLayout()
            r4 = 2
            if (r2 == 0) goto L1d
            int r6 = r2.getLineCount()
            if (r6 <= r4) goto L1d
            r1.f42281h = r5
            r1.setMaxLines(r4)
            goto L37
        L1d:
            if (r2 == 0) goto L35
            int r2 = r2.getLineCount()
            if (r2 != r4) goto L35
            android.text.Layout r2 = r1.getLayout()
            int r2 = r2.getEllipsisStart(r5)
            if (r2 <= 0) goto L32
            r1.f42281h = r5
            goto L37
        L32:
            r1.f42281h = r3
            goto L37
        L35:
            r1.f42281h = r3
        L37:
            int r2 = r1.f42281h
            if (r2 != r5) goto L8a
            java.lang.CharSequence r2 = r1.getText()
            android.content.Context r4 = r1.getContext()
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132018323(0x7f140493, float:1.967495E38)
            java.lang.String r4 = r4.getString(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "... "
            r5.<init>(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r1.setText(r4)
            android.graphics.Rect r5 = new android.graphics.Rect
            r5.<init>()
            android.text.TextPaint r6 = r1.getPaint()
            int r0 = r4.length()
            r6.getTextBounds(r4, r3, r0, r5)
            int r3 = r5.right
            r1.setText(r2)
            android.text.Layout r5 = r1.getLayout()
            if (r5 == 0) goto L7e
            r1.h(r4, r2, r3)
            return
        L7e:
            android.view.ViewTreeObserver r5 = r1.getViewTreeObserver()
            com.apple.android.music.common.views.EditorsTextParagraph$a r6 = new com.apple.android.music.common.views.EditorsTextParagraph$a
            r6.<init>(r1, r2, r4, r3)
            r5.addOnPreDrawListener(r6)
        L8a:
            return
    }

    public void setCtaColor(int r1) {
            r0 = this;
            r0.f42280g = r1
            r0.invalidate()
            r0.forceLayout()
            r0.requestLayout()
            return
    }

    public void setDarkBg(boolean r2) {
            r1 = this;
            if (r2 == 0) goto L10
            android.content.res.Resources r2 = r1.getResources()
            r0 = 17170443(0x106000b, float:2.4611944E-38)
            int r2 = r2.getColor(r0)
            r1.f42280g = r2
            goto L1d
        L10:
            android.content.res.Resources r2 = r1.getResources()
            r0 = 17170444(0x106000c, float:2.4611947E-38)
            int r2 = r2.getColor(r0)
            r1.f42280g = r2
        L1d:
            r1.invalidate()
            r1.forceLayout()
            r1.requestLayout()
            return
    }

    @Override // android.widget.TextView
    public final void setText(java.lang.CharSequence r2, android.widget.TextView.BufferType r3) {
            r1 = this;
            r0 = -1
            r1.f42281h = r0
            super.setText(r2, r3)
            r1.invalidate()
            r1.forceLayout()
            r1.requestLayout()
            return
    }
}
