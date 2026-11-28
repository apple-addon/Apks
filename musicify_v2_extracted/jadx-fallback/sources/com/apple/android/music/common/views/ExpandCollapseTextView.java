package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class ExpandCollapseTextView extends com.apple.android.music.common.views.CustomTextView {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final /* synthetic */ int f42311h0 = 0;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f42312W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f42313a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public java.lang.String f42314b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public java.lang.String f42315c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public java.lang.CharSequence f42316d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f42317e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public java.lang.String f42318f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public android.view.View.OnClickListener f42319g0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.ExpandCollapseTextView f42320a;

        public a(com.apple.android.music.common.views.ExpandCollapseTextView r1) {
                r0 = this;
                r0.<init>()
                r0.f42320a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r10) {
                r9 = this;
                com.apple.android.music.common.views.ExpandCollapseTextView r9 = r9.f42320a
                boolean r10 = r9.f42312W
                if (r10 != 0) goto L2e
                java.lang.String r10 = r9.f42315c0
                boolean r10 = com.apple.android.music.utils.L0.c(r10)
                if (r10 == 0) goto L15
                java.lang.String r10 = r9.f42315c0
                android.text.Spanned r10 = android.text.Html.fromHtml(r10)
                goto L17
            L15:
                java.lang.String r10 = r9.f42315c0
            L17:
                java.lang.CharSequence r0 = r9.getText()
                if (r0 == 0) goto L2e
                java.lang.String r0 = r0.toString()
                java.lang.String r10 = r10.toString()
                boolean r10 = r0.equals(r10)
                if (r10 == 0) goto L2e
                int r9 = com.apple.android.music.common.views.ExpandCollapseTextView.f42311h0
                return
            L2e:
                boolean r10 = r9.f42312W
                if (r10 == 0) goto L36
                r9.l()
                goto L4e
            L36:
                r9.m()
                android.content.Context r0 = r9.getContext()
                com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
                com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
                r7 = 0
                java.lang.String r8 = r9.getActionContext()
                java.lang.String r3 = "More"
                r4 = 0
                r5 = 0
                r6 = 0
                com.apple.android.music.metrics.b.u(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            L4e:
                android.view.View$OnClickListener r10 = r9.f42319g0
                if (r10 == 0) goto L55
                r10.onClick(r9)
            L55:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.ExpandCollapseTextView f42321a;

        public b(com.apple.android.music.common.views.ExpandCollapseTextView r1) {
                r0 = this;
                r0.<init>()
                r0.f42321a = r1
                return
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
                r2 = this;
                com.apple.android.music.common.views.ExpandCollapseTextView r0 = r2.f42321a
                android.text.Layout r1 = r0.getLayout()
                if (r1 == 0) goto L14
                int r1 = com.apple.android.music.common.views.ExpandCollapseTextView.f42311h0
                r0.o()
                android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
                r0.removeOnPreDrawListener(r2)
            L14:
                r2 = 1
                return r2
        }
    }

    public ExpandCollapseTextView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public ExpandCollapseTextView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public ExpandCollapseTextView(android.content.Context r4, android.util.AttributeSet r5, int r6) {
            r3 = this;
            r3.<init>(r4, r5, r6)
            r6 = 0
            r3.f42312W = r6
            r0 = 2
            r3.f42313a0 = r0
            r1 = 0
            r3.f42319g0 = r1
            com.apple.android.music.common.views.ExpandCollapseTextView$a r1 = new com.apple.android.music.common.views.ExpandCollapseTextView$a
            r1.<init>(r3)
            r3.setOnClickListener(r1)
            r1 = 2132018323(0x7f140493, float:1.967495E38)
            java.lang.String r1 = r4.getString(r1)
            r3.setCustomEllipsizeText(r1)
            android.text.method.ScrollingMovementMethod r1 = new android.text.method.ScrollingMovementMethod
            r1.<init>()
            r3.setMovementMethod(r1)
            int[] r1 = com.apple.android.music.P0.f38144h
            android.content.res.TypedArray r5 = r4.obtainStyledAttributes(r5, r1)
            r1 = 1
            int r2 = r5.getInt(r1, r0)     // Catch: java.lang.Throwable -> L5b
            r3.f42313a0 = r2     // Catch: java.lang.Throwable -> L5b
            r2 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r2 = r4.getColor(r2)     // Catch: java.lang.Throwable -> L5b
            int r0 = r5.getColor(r0, r2)     // Catch: java.lang.Throwable -> L5b
            r3.f42317e0 = r0     // Catch: java.lang.Throwable -> L5b
            r5.getBoolean(r6, r1)     // Catch: java.lang.Throwable -> L5b
            android.util.TypedValue r6 = new android.util.TypedValue     // Catch: java.lang.Throwable -> L5b
            r6.<init>()     // Catch: java.lang.Throwable -> L5b
            android.content.res.Resources$Theme r4 = r4.getTheme()     // Catch: java.lang.Throwable -> L5b
            r0 = 2130969811(0x7f0404d3, float:1.7548314E38)
            r4.resolveAttribute(r0, r6, r1)     // Catch: java.lang.Throwable -> L5b
            int r4 = r6.resourceId     // Catch: java.lang.Throwable -> L5b
            r3.setBackgroundResource(r4)     // Catch: java.lang.Throwable -> L5b
            r5.recycle()
            return
        L5b:
            r3 = move-exception
            r5.recycle()
            throw r3
    }

    public java.lang.String getActionContext() {
            r0 = this;
            java.lang.String r0 = r0.f42318f0
            return r0
    }

    public final void l() {
            r2 = this;
            r0 = 0
            r2.f42312W = r0
            java.lang.CharSequence r0 = r2.f42316d0
            java.lang.String r0 = r0.toString()
            boolean r0 = com.apple.android.music.utils.L0.c(r0)
            if (r0 == 0) goto L1a
            java.lang.CharSequence r0 = r2.f42316d0
            java.lang.String r0 = r0.toString()
            android.text.Spanned r0 = android.text.Html.fromHtml(r0)
            goto L1c
        L1a:
            java.lang.CharSequence r0 = r2.f42316d0
        L1c:
            android.widget.TextView$BufferType r1 = android.widget.TextView.BufferType.SPANNABLE
            super.setText(r0, r1)
            r2.requestLayout()
            return
    }

    public final void m() {
            r2 = this;
            r0 = 1
            r2.f42312W = r0
            java.lang.String r0 = r2.f42315c0
            boolean r0 = com.apple.android.music.utils.L0.c(r0)
            if (r0 == 0) goto L12
            java.lang.String r0 = r2.f42315c0
            android.text.Spanned r0 = android.text.Html.fromHtml(r0)
            goto L14
        L12:
            java.lang.String r0 = r2.f42315c0
        L14:
            android.widget.TextView$BufferType r1 = android.widget.TextView.BufferType.SPANNABLE
            super.setText(r0, r1)
            r2.requestLayout()
            return
    }

    public final java.lang.CharSequence n(com.apple.android.music.common.views.ExpandCollapseTextView r14, java.lang.String r15) {
            r13 = this;
            r0 = 1
            r1 = 0
            int r2 = r14.getLineCount()
            int r3 = r13.f42313a0
            if (r2 > r3) goto Lc
            r13 = 0
            return r13
        Lc:
            android.text.Layout r14 = r14.getLayout()
            int r2 = r14.getLineStart(r1)
            int r3 = r13.f42313a0
            int r3 = r3 - r0
            int r3 = r14.getLineStart(r3)
            int r4 = r13.f42313a0
            int r4 = r4 - r0
            int r14 = r14.getLineEnd(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "...&nbsp;<small><font color="
            r4.<init>(r5)
            int r5 = r13.f42317e0
            r4.append(r5)
            java.lang.String r5 = "><b>"
            r4.append(r5)
            r4.append(r15)
            java.lang.String r15 = "</b></font></small>"
            r4.append(r15)
            java.lang.String r15 = r4.toString()
            android.text.Spanned r4 = android.text.Html.fromHtml(r15)
            android.widget.TextView$BufferType r5 = android.widget.TextView.BufferType.SPANNABLE
            super.setText(r4, r5)
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>()
            android.text.TextPaint r7 = r13.getPaint()
            int r8 = r4.length()
            r7.getTextBounds(r4, r1, r8, r6)
            int r4 = r6.right
            java.lang.String r6 = r13.f42315c0
            super.setText(r6, r5)
            java.lang.String r5 = r13.f42315c0
            java.lang.CharSequence r7 = r5.subSequence(r3, r14)
            android.text.TextPaint r6 = r13.getPaint()
            int r9 = r7.length()
            int r14 = r13.getWidth()
            int r14 = r14 - r4
            float r11 = (float) r14
            r8 = 0
            r10 = 1
            r12 = 0
            int r14 = r6.breakText(r7, r8, r9, r10, r11, r12)
            int r3 = r3 + r14
            if (r3 <= 0) goto L84
            java.lang.String r14 = r13.f42315c0
            java.lang.String r14 = r14.substring(r2, r3)
            goto L86
        L84:
            java.lang.String r14 = r13.f42315c0
        L86:
            java.lang.String r13 = r13.f42315c0
            boolean r13 = com.apple.android.music.utils.L0.c(r13)
            if (r13 == 0) goto La2
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r14)
            r13.append(r15)
            java.lang.String r13 = r13.toString()
            android.text.Spanned r13 = android.text.Html.fromHtml(r13)
            return r13
        La2:
            android.text.Spanned r13 = android.text.Html.fromHtml(r15)
            r15 = 2
            java.lang.CharSequence[] r15 = new java.lang.CharSequence[r15]
            r15[r1] = r14
            r15[r0] = r13
            java.lang.CharSequence r13 = android.text.TextUtils.concat(r15)
            return r13
    }

    public final void o() {
            r2 = this;
            java.lang.CharSequence r0 = r2.f42316d0
            if (r0 != 0) goto L12
            java.lang.String r0 = r2.f42314b0
            java.lang.CharSequence r0 = r2.n(r2, r0)
            r2.f42316d0 = r0
            if (r0 != 0) goto L12
            java.lang.String r0 = r2.f42315c0
            r2.f42316d0 = r0
        L12:
            boolean r0 = r2.f42312W
            if (r0 != 0) goto L25
            java.lang.CharSequence r0 = r2.f42316d0
            java.lang.CharSequence r1 = r2.getText()
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L25
            r2.l()
        L25:
            return
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(android.view.accessibility.AccessibilityNodeInfo r1) {
            r0 = this;
            super.onInitializeAccessibilityNodeInfo(r1)
            java.lang.String r0 = r0.f42315c0
            android.text.Spanned r0 = android.text.Html.fromHtml(r0)
            r1.setText(r0)
            return
    }

    @Override // p330q.A, android.widget.TextView, android.view.View
    public final void onMeasure(int r3, int r4) {
            r2 = this;
            android.text.Layout r0 = r2.getLayout()
            if (r0 == 0) goto La
            r2.o()
            goto L16
        La:
            android.view.ViewTreeObserver r0 = r2.getViewTreeObserver()
            com.apple.android.music.common.views.ExpandCollapseTextView$b r1 = new com.apple.android.music.common.views.ExpandCollapseTextView$b
            r1.<init>(r2)
            r0.addOnPreDrawListener(r1)
        L16:
            super.onMeasure(r3, r4)
            return
    }

    public void setActionContext(java.lang.String r1) {
            r0 = this;
            r0.f42318f0 = r1
            return
    }

    public void setCustomEllipsizeText(java.lang.String r1) {
            r0 = this;
            r0.f42314b0 = r1
            r1 = 0
            r0.setEllipsize(r1)
            return
    }

    public void setEllipsizeEnabled(boolean r1) {
            r0 = this;
            return
    }

    public void setExpanded(boolean r11) {
            r10 = this;
            boolean r0 = r10.f42312W
            if (r0 != r11) goto L5
            return
        L5:
            r10.f42312W = r11
            java.lang.CharSequence r0 = r10.f42316d0
            if (r0 != 0) goto L19
            java.lang.String r0 = r10.f42314b0
            java.lang.CharSequence r0 = r10.n(r10, r0)
            r10.f42316d0 = r0
            if (r0 != 0) goto L19
            java.lang.String r0 = r10.f42315c0
            r10.f42316d0 = r0
        L19:
            if (r11 == 0) goto L34
            r10.m()
            android.content.Context r1 = r10.getContext()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            java.lang.String r9 = r10.getActionContext()
            r6 = 0
            r7 = 0
            java.lang.String r4 = "More"
            r5 = 0
            r8 = 0
            com.apple.android.music.metrics.b.u(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
        L34:
            r10.l()
            return
    }

    public void setExternalListener(android.view.View.OnClickListener r1) {
            r0 = this;
            r0.f42319g0 = r1
            return
    }

    public void setMaxCollapseLines(int r1) {
            r0 = this;
            r0.f42313a0 = r1
            return
    }

    public void setMoreColor(int r1) {
            r0 = this;
            r0.f42317e0 = r1
            return
    }

    @Override // com.apple.android.music.common.views.CustomTextView, android.widget.TextView
    public final void setText(java.lang.CharSequence r3, android.widget.TextView.BufferType r4) {
            r2 = this;
            if (r3 != 0) goto L3
            goto Lf
        L3:
            java.lang.String r0 = r3.toString()
            java.lang.String r1 = r2.f42315c0
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L10
        Lf:
            return
        L10:
            r0 = 0
            r2.f42316d0 = r0
            r0 = 0
            r2.f42312W = r0
            java.lang.String r3 = r3.toString()
            java.lang.String r0 = "\n"
            java.lang.String r1 = "<br/>"
            java.lang.String r3 = r3.replace(r0, r1)
            r2.f42315c0 = r3
            boolean r3 = com.apple.android.music.utils.L0.c(r3)
            if (r3 == 0) goto L31
            java.lang.String r3 = r2.f42315c0
            android.text.Spanned r3 = android.text.Html.fromHtml(r3)
            goto L33
        L31:
            java.lang.String r3 = r2.f42315c0
        L33:
            super.setText(r3, r4)
            return
    }
}
