package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class CustomTextView extends p330q.A {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final com.apple.android.music.common.views.CustomTextView.c f42238T = null;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final com.apple.android.music.common.views.CustomTextView.d f42239U = null;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final com.apple.android.music.common.views.CustomTextView.f f42240V = null;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public com.apple.android.music.common.views.CustomTextView.e f42241H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f42242L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public java.lang.Integer f42243M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f42244Q;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.CharSequence f42245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f42246h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f42247j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f42248k;
    public java.lang.Integer l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final java.lang.Integer f42249x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f42250y;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements p308oi.l<android.view.View, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.CustomTextView f42251a;

        public a(com.apple.android.music.common.views.CustomTextView r1) {
                r0 = this;
                r0.<init>()
                r0.f42251a = r1
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(android.view.View r1) {
                r0 = this;
                android.view.View r1 = (android.view.View) r1
                com.apple.android.music.common.views.CustomTextView$c r1 = com.apple.android.music.common.views.CustomTextView.f42238T
                com.apple.android.music.common.views.CustomTextView r0 = r0.f42251a
                r0.i()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends android.text.style.ImageSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.views.CustomTextView f42252a;

        public b(com.apple.android.music.common.views.CustomTextView r1, android.graphics.drawable.Drawable r2) {
                r0 = this;
                r0.f42252a = r1
                r1 = 2
                r0.<init>(r2, r1)
                return
        }

        @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
        public final void draw(android.graphics.Canvas r4, java.lang.CharSequence r5, int r6, int r7, float r8, int r9, int r10, int r11, android.graphics.Paint r12) {
                r3 = this;
                android.graphics.drawable.Drawable r0 = r3.getDrawable()
                if (r0 == 0) goto L27
                com.apple.android.music.common.views.CustomTextView r1 = r3.f42252a
                java.lang.Integer r2 = r1.f42243M
                if (r2 != 0) goto L1b
                android.content.Context r1 = r1.getContext()
                r2 = 2131099860(0x7f0600d4, float:1.7812085E38)
                int r1 = r1.getColor(r2)
                java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            L1b:
                android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_IN
                r0.setTintMode(r1)
                int r1 = r2.intValue()
                r0.setTint(r1)
            L27:
                super.draw(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class f {
    }

    static {
            com.apple.android.music.common.views.CustomTextView$c r0 = new com.apple.android.music.common.views.CustomTextView$c
            r0.<init>()
            com.apple.android.music.common.views.CustomTextView.f42238T = r0
            com.apple.android.music.common.views.CustomTextView$d r0 = new com.apple.android.music.common.views.CustomTextView$d
            r0.<init>()
            com.apple.android.music.common.views.CustomTextView.f42239U = r0
            com.apple.android.music.common.views.CustomTextView$f r0 = new com.apple.android.music.common.views.CustomTextView$f
            r0.<init>()
            com.apple.android.music.common.views.CustomTextView.f42240V = r0
            return
    }

    public CustomTextView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public CustomTextView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public CustomTextView(android.content.Context r5, android.util.AttributeSet r6, int r7) {
            r4 = this;
            r4.<init>(r5, r6, r7)
            java.lang.String r7 = ""
            r4.f42245g = r7
            r7 = 0
            r4.f42244Q = r7
            r0 = 2131100716(0x7f06042c, float:1.7813821E38)
            if (r6 == 0) goto L50
            int[] r1 = com.apple.android.music.P0.f38143g
            android.content.res.TypedArray r1 = r5.obtainStyledAttributes(r6, r1)
            int r2 = r5.getColor(r0)
            r3 = 2
            int r2 = r1.getColor(r3, r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.l = r2
            r2 = 2131099860(0x7f0600d4, float:1.7812085E38)
            int r2 = r5.getColor(r2)
            r3 = 3
            int r2 = r1.getColor(r3, r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4.f42243M = r2
            r2 = 1
            boolean r3 = r1.getBoolean(r7, r2)
            r4.f42246h = r3
            boolean r7 = r1.getBoolean(r2, r7)
            if (r7 == 0) goto L46
            r4.setMonospacedDigitsEnabled(r2)
        L46:
            r1.recycle()
            java.lang.CharSequence r7 = super.getText()
            r4.setText(r7)
        L50:
            java.lang.Integer r7 = r4.l
            if (r7 == 0) goto L63
            int r7 = r7.intValue()
            int r5 = r5.getColor(r0)
            if (r7 == r5) goto L63
            java.lang.Integer r5 = r4.l
            r4.f42249x = r5
            goto L66
        L63:
            r5 = 0
            r4.f42249x = r5
        L66:
            com.apple.android.music.utils.i1.p(r4, r6)
            return
    }

    private android.text.SpannableString getDynamicSpannableFavoriteIcon() {
            r4 = this;
            android.content.Context r0 = r4.getContext()
            r1 = 2131232384(0x7f080680, float:1.8080876E38)
            android.graphics.drawable.Drawable r0 = r0.getDrawable(r1)
            if (r0 != 0) goto L15
            android.text.SpannableString r4 = new android.text.SpannableString
            java.lang.String r0 = ""
            r4.<init>(r0)
            return r4
        L15:
            android.graphics.drawable.Drawable r0 = r0.mutate()
            int r1 = r0.getIntrinsicWidth()
            int r2 = r0.getIntrinsicHeight()
            r3 = 0
            r0.setBounds(r3, r3, r1, r2)
            android.text.SpannableString r1 = new android.text.SpannableString
            java.lang.String r2 = "  "
            r1.<init>(r2)
            com.apple.android.music.common.views.CustomTextView$b r2 = new com.apple.android.music.common.views.CustomTextView$b
            r2.<init>(r4, r0)
            r4 = 18
            r0 = 2
            r3 = 1
            r1.setSpan(r2, r3, r0, r4)
            return r1
    }

    private int getEffectiveExplicitBadgeColor() {
            r2 = this;
            java.lang.Integer r0 = r2.l
            if (r0 == 0) goto L9
            int r0 = r0.intValue()
            goto L1d
        L9:
            java.lang.Integer r0 = r2.f42249x
            if (r0 == 0) goto L12
            int r0 = r0.intValue()
            goto L1d
        L12:
            android.content.Context r0 = r2.getContext()
            r1 = 2131100716(0x7f06042c, float:1.7813821E38)
            int r0 = r0.getColor(r1)
        L1d:
            boolean r2 = r2.isEnabled()
            if (r2 != 0) goto L2a
            r2 = 76
            int r2 = p272n2.a.i(r0, r2)
            return r2
        L2a:
            return r0
    }

    public java.lang.Integer getExplicitBadgeColor() {
            r0 = this;
            java.lang.Integer r0 = r0.l
            return r0
    }

    public final boolean h() {
            r2 = this;
            float r0 = r2.getLeftFadingEdgeStrength()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L14
            float r2 = r2.getRightFadingEdgeStrength()
            int r2 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r2 <= 0) goto L12
            goto L14
        L12:
            r2 = 0
            return r2
        L14:
            r2 = 1
            return r2
    }

    public final void i() {
            r9 = this;
            android.text.SpannableStringBuilder r0 = new android.text.SpannableStringBuilder
            r0.<init>()
            boolean r1 = r9.f42247j
            r2 = 0
            if (r1 == 0) goto L69
            int r1 = r9.getEffectiveExplicitBadgeColor()
            android.content.Context r3 = r9.getContext()
            int[] r1 = new int[]{r1}
            int r4 = com.apple.android.music.utils.f1.f51264a
            ai.t r4 = p202ja.L0.f60522q
            java.lang.Object r4 = r4.getValue()
            Qj.x0 r4 = (Qj.x0) r4
            java.lang.Object r4 = r4.getValue()
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L61
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L2f
            goto L61
        L2f:
            android.text.SpannableString r5 = new android.text.SpannableString
            r5.<init>(r4)
            java.lang.String r6 = "fonts/NotoSansSymbols.otf"
            android.graphics.Typeface r6 = com.apple.android.music.utils.b1.a(r3, r6)
            com.apple.android.music.common.views.M r7 = new com.apple.android.music.common.views.M
            r7.<init>(r6)
            int r6 = r4.length()
            r8 = 33
            r5.setSpan(r7, r2, r6, r8)
            android.content.res.Resources r3 = r3.getResources()
            r6 = 2131100716(0x7f06042c, float:1.7813821E38)
            r3.getColor(r6)
            r1 = r1[r2]
            android.text.style.ForegroundColorSpan r3 = new android.text.style.ForegroundColorSpan
            r3.<init>(r1)
            int r1 = r4.length()
            r5.setSpan(r3, r2, r1, r8)
            goto L66
        L61:
            android.text.SpannableStringBuilder r5 = new android.text.SpannableStringBuilder
            r5.<init>()
        L66:
            r0.append(r5)
        L69:
            boolean r1 = r9.f42242L
            if (r1 == 0) goto L74
            android.text.SpannableString r1 = r9.getDynamicSpannableFavoriteIcon()
            r0.append(r1)
        L74:
            android.text.Layout r1 = r9.getLayout()
            com.apple.android.music.common.views.CustomTextView$d r3 = com.apple.android.music.common.views.CustomTextView.f42239U
            com.apple.android.music.common.views.CustomTextView$c r4 = com.apple.android.music.common.views.CustomTextView.f42238T
            r5 = 1
            if (r1 == 0) goto L141
            android.text.Layout r1 = r9.getLayout()
            int r6 = r9.getLineCount()
            int r6 = r6 - r5
            int r1 = r1.getEllipsisStart(r6)
            java.lang.CharSequence r6 = r9.getText()
            boolean r6 = r6 instanceof android.text.Spanned
            if (r6 == 0) goto La4
            java.lang.CharSequence r6 = r9.getText()
            android.text.Spanned r6 = (android.text.Spanned) r6
            com.apple.android.music.common.views.CustomTextView$f r7 = com.apple.android.music.common.views.CustomTextView.f42240V
            int r6 = r6.getSpanStart(r7)
            if (r6 < 0) goto La4
            r6 = r5
            goto La5
        La4:
            r6 = r2
        La5:
            if (r1 <= 0) goto Lf4
            boolean r7 = r9.f42246h
            if (r7 == 0) goto Lf4
            java.lang.CharSequence r7 = r9.f42245g
            java.lang.CharSequence r8 = r9.getText()
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto Lb9
            if (r6 == 0) goto Lf4
        Lb9:
            int r5 = r0.length()
            if (r5 <= 0) goto L18d
            java.lang.String r5 = "…"
            r0.insert(r2, r5)
            int r5 = r0.length()
            int r1 = r1 - r5
            int r1 = java.lang.Math.max(r2, r1)
            java.lang.CharSequence r5 = r9.f42245g
            java.lang.CharSequence r1 = r5.subSequence(r2, r1)
            r0.insert(r2, r1)
            boolean r1 = r9.f42247j
            r5 = 17
            if (r1 == 0) goto Ldf
            r0.setSpan(r4, r2, r2, r5)
        Ldf:
            boolean r1 = r9.f42242L
            if (r1 == 0) goto Le6
            r0.setSpan(r3, r2, r2, r5)
        Le6:
            java.lang.CharSequence r1 = r9.getText()
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L18d
            r9.setText(r0)
            return
        Lf4:
            java.lang.CharSequence r1 = r9.f42245g
            java.lang.CharSequence r6 = r9.getText()
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L104
            r9.k(r0)
            return
        L104:
            java.lang.CharSequence r1 = r9.getText()
            boolean r1 = r1 instanceof android.text.Spanned
            if (r1 == 0) goto L18d
            java.lang.CharSequence r1 = r9.getText()
            android.text.Spanned r1 = (android.text.Spanned) r1
            int r4 = r1.getSpanStart(r4)
            if (r4 < 0) goto L11a
            r4 = r5
            goto L11b
        L11a:
            r4 = r2
        L11b:
            int r1 = r1.getSpanStart(r3)
            if (r1 < 0) goto L122
            goto L123
        L122:
            r5 = r2
        L123:
            boolean r1 = r9.f42247j
            if (r1 == 0) goto L129
            if (r4 == 0) goto L13b
        L129:
            boolean r3 = r9.f42242L
            if (r3 == 0) goto L12f
            if (r5 == 0) goto L13b
        L12f:
            if (r1 != 0) goto L133
            if (r4 != 0) goto L13b
        L133:
            if (r3 != 0) goto L137
            if (r5 != 0) goto L13b
        L137:
            boolean r1 = r9.f42250y
            if (r1 == 0) goto L18d
        L13b:
            r9.f42250y = r2
            r9.k(r0)
            return
        L141:
            java.lang.CharSequence r1 = r9.f42245g
            java.lang.CharSequence r6 = r9.getText()
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto L151
            r9.k(r0)
            return
        L151:
            java.lang.CharSequence r1 = r9.getText()
            boolean r1 = r1 instanceof android.text.Spanned
            if (r1 == 0) goto L18d
            java.lang.CharSequence r1 = r9.getText()
            android.text.Spanned r1 = (android.text.Spanned) r1
            int r4 = r1.getSpanStart(r4)
            if (r4 < 0) goto L167
            r4 = r5
            goto L168
        L167:
            r4 = r2
        L168:
            int r1 = r1.getSpanStart(r3)
            if (r1 < 0) goto L16f
            goto L170
        L16f:
            r5 = r2
        L170:
            boolean r1 = r9.f42247j
            if (r1 == 0) goto L176
            if (r4 == 0) goto L188
        L176:
            boolean r3 = r9.f42242L
            if (r3 == 0) goto L17c
            if (r5 == 0) goto L188
        L17c:
            if (r1 != 0) goto L180
            if (r4 != 0) goto L188
        L180:
            if (r3 != 0) goto L184
            if (r5 != 0) goto L188
        L184:
            boolean r1 = r9.f42250y
            if (r1 == 0) goto L18d
        L188:
            r9.f42250y = r2
            r9.k(r0)
        L18d:
            return
    }

    public final boolean j() {
            r4 = this;
            float r0 = r4.getLeftFadingEdgeStrength()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r2 = 0
            r3 = 1
            if (r0 != 0) goto Ld
            r0 = r3
            goto Le
        Ld:
            r0 = r2
        Le:
            float r4 = r4.getRightFadingEdgeStrength()
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L17
            r2 = r3
        L17:
            r4 = r0 ^ r2
            return r4
    }

    public final void k(android.text.SpannableStringBuilder r4) {
            r3 = this;
            int r0 = r4.length()
            if (r0 <= 0) goto L40
            java.lang.CharSequence r0 = r3.f42245g
            r1 = 0
            r4.insert(r1, r0)
            boolean r0 = r3.f42247j
            r2 = 17
            if (r0 == 0) goto L17
            com.apple.android.music.common.views.CustomTextView$c r0 = com.apple.android.music.common.views.CustomTextView.f42238T
            r4.setSpan(r0, r1, r1, r2)
        L17:
            boolean r0 = r3.f42242L
            if (r0 == 0) goto L20
            com.apple.android.music.common.views.CustomTextView$d r0 = com.apple.android.music.common.views.CustomTextView.f42239U
            r4.setSpan(r0, r1, r1, r2)
        L20:
            java.lang.CharSequence r0 = r3.getText()
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L51
            com.apple.android.music.common.views.CustomTextView$f r0 = com.apple.android.music.common.views.CustomTextView.f42240V
            r4.setSpan(r0, r1, r1, r2)
            r3.setText(r4)
            com.apple.android.music.common.views.CustomTextView$a r4 = new com.apple.android.music.common.views.CustomTextView$a
            r4.<init>(r3)
            Ve.p r0 = new Ve.p
            r0.<init>(r4, r3)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r3, r0)
            return
        L40:
            java.lang.CharSequence r4 = r3.f42245g
            java.lang.CharSequence r0 = r3.getText()
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L51
            java.lang.CharSequence r4 = r3.f42245g
            r3.setText(r4)
        L51:
            return
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(android.graphics.Canvas r4) {
            r3 = this;
            super.onDraw(r4)
            com.apple.android.music.common.views.CustomTextView$e r4 = r3.f42241H
            if (r4 == 0) goto L28
            boolean r4 = r3.h()
            if (r4 == 0) goto L28
            boolean r4 = r3.j()
            if (r4 == 0) goto L28
            com.apple.android.music.common.views.CustomTextView$e r3 = r3.f42241H
            com.apple.android.music.player.fragment.m$j r3 = (com.apple.android.music.player.fragment.AbstractC3918m.j) r3
            com.apple.android.music.player.fragment.m r3 = r3.f46847a
            android.os.Handler r4 = r3.f46813V
            r0 = 2131362287(0x7f0a01ef, float:1.834435E38)
            r4.removeMessages(r0)
            android.os.Handler r3 = r3.f46813V
            r1 = 3000(0xbb8, double:1.482E-320)
            r3.sendEmptyMessageDelayed(r0, r1)
        L28:
            return
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEvent(int r2) {
            r1 = this;
            r0 = 4
            if (r2 != r0) goto L8
            boolean r0 = r1.f42244Q
            if (r0 == 0) goto L8
            return
        L8:
            super.sendAccessibilityEvent(r2)
            return
    }

    public void setBlockAccessibilityAnnounceForMarquee(boolean r1) {
            r0 = this;
            r0.f42244Q = r1
            return
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean r2) {
            r1 = this;
            boolean r0 = r1.isEnabled()
            super.setEnabled(r2)
            if (r0 == r2) goto L29
            boolean r2 = r1.f42247j
            if (r2 == 0) goto L29
            r2 = 1
            r1.f42250y = r2
            android.text.Layout r2 = r1.getLayout()
            if (r2 == 0) goto L1a
            r1.i()
            return
        L1a:
            C9.k r2 = new C9.k
            r0 = 10
            r2.<init>(r1, r0)
            Ve.p r0 = new Ve.p
            r0.<init>(r2, r1)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r1, r0)
        L29:
            return
    }

    public void setExplicitBadgeColor(java.lang.Integer r3) {
            r2 = this;
            if (r3 != 0) goto L4
            java.lang.Integer r3 = r2.f42249x
        L4:
            if (r3 != 0) goto L15
            android.content.Context r3 = r2.getContext()
            r0 = 2131100716(0x7f06042c, float:1.7813821E38)
            int r3 = r3.getColor(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
        L15:
            java.lang.Integer r0 = r2.l
            boolean r0 = r3.equals(r0)
            r1 = r0 ^ 1
            if (r0 != 0) goto L26
            r2.f42250y = r1
            r2.l = r3
            r2.invalidate()
        L26:
            return
    }

    public void setFavoriteTintColor(java.lang.Integer r2) {
            r1 = this;
            if (r2 != 0) goto L11
            android.content.Context r2 = r1.getContext()
            r0 = 2131099860(0x7f0600d4, float:1.7812085E38)
            int r2 = r2.getColor(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
        L11:
            java.lang.Integer r0 = r1.f42243M
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L1e
            r1.f42243M = r2
            r1.invalidate()
        L1e:
            return
    }

    public void setIsGreyedOut(boolean r2) {
            r1 = this;
            boolean r0 = r1.f42248k
            if (r0 == r2) goto L7
            p338q8.G0.u(r1, r2)
        L7:
            r1.f42248k = r2
            return
    }

    public void setMarqueeListener(com.apple.android.music.common.views.CustomTextView.e r1) {
            r0 = this;
            r0.f42241H = r1
            return
    }

    public void setMonospacedDigitsEnabled(boolean r2) {
            r1 = this;
            android.text.TextPaint r1 = r1.getPaint()
            if (r2 == 0) goto L9
            java.lang.String r2 = " 1"
            goto Lb
        L9:
            java.lang.String r2 = " 0"
        Lb:
            java.lang.String r0 = "tnum"
            java.lang.String r2 = r0.concat(r2)
            r1.setFontFeatureSettings(r2)
            return
    }

    public void setSmoothScalingPaintFlags(boolean r1) {
            r0 = this;
            if (r1 == 0) goto Lc
            int r1 = r0.getPaintFlags()
            r1 = r1 | 192(0xc0, float:2.69E-43)
            r0.setPaintFlags(r1)
            return
        Lc:
            int r1 = r0.getPaintFlags()
            r1 = r1 & (-193(0xffffffffffffff3f, float:NaN))
            r0.setPaintFlags(r1)
            return
    }

    public void setSubPixelPositioningFlag(boolean r1) {
            r0 = this;
            if (r1 == 0) goto Lc
            int r1 = r0.getPaintFlags()
            r1 = r1 | 128(0x80, float:1.8E-43)
            r0.setPaintFlags(r1)
            return
        Lc:
            int r1 = r0.getPaintFlags()
            r1 = r1 & (-129(0xffffffffffffff7f, float:NaN))
            r0.setPaintFlags(r1)
            return
    }

    @Override // android.widget.TextView
    public void setText(java.lang.CharSequence r9, android.widget.TextView.BufferType r10) {
            r8 = this;
            boolean r0 = r9 instanceof android.text.PrecomputedText
            if (r0 == 0) goto L8
            r0 = r9
            android.text.PrecomputedText r0 = (android.text.PrecomputedText) r0
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 == 0) goto Lc7
            java.util.Objects.toString(r9)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 36
            if (r1 < r2) goto L63
            r8.getTextDirectionHeuristic()
            android.graphics.text.LineBreakConfig$Builder r1 = A1.y.a()
            int r2 = com.apple.android.music.common.views.I.a(r8)
            android.graphics.text.LineBreakConfig$Builder r1 = A1.u.a(r1, r2)
            int r2 = com.apple.android.music.common.views.J.a(r8)
            android.graphics.text.LineBreakConfig$Builder r1 = A1.v.a(r1, r2)
            android.graphics.text.LineBreakConfig r1 = A1.w.a(r1)
            android.text.TextPaint r2 = r8.getPaint()
            int r3 = r8.getBreakStrategy()
            int r4 = r8.getHyphenationFrequency()
            android.text.PrecomputedText$Params r5 = r0.getParams()
            int r6 = r5.getBreakStrategy()
            if (r6 != r3) goto Lbd
            int r3 = r5.getHyphenationFrequency()
            if (r3 != r4) goto Lbd
            android.graphics.text.LineBreakConfig r3 = com.apple.android.music.common.views.K.a(r5)
            boolean r1 = com.apple.android.music.common.views.L.a(r3, r1)
            if (r1 == 0) goto Lbd
            android.text.TextPaint r1 = r5.getTextPaint()
            boolean r1 = r1.equalsForTextMeasurement(r2)
            if (r1 == 0) goto Lbd
            r5.getTextDirection()
            goto Lc7
        L63:
            android.text.PrecomputedText$Params r2 = r8.getTextMetricsParams()
            android.text.TextPaint r3 = r2.getTextPaint()
            r2.getTextDirection()
            int r4 = r2.getBreakStrategy()
            int r5 = r2.getHyphenationFrequency()
            android.text.PrecomputedText$Params r6 = r0.getParams()
            r7 = 33
            if (r1 < r7) goto La3
            android.graphics.text.LineBreakConfig r1 = com.apple.android.music.common.views.K.a(r2)
            int r2 = r6.getBreakStrategy()
            if (r2 != r4) goto Lbd
            int r2 = r6.getHyphenationFrequency()
            if (r2 != r5) goto Lbd
            android.graphics.text.LineBreakConfig r2 = com.apple.android.music.common.views.K.a(r6)
            boolean r1 = com.apple.android.music.common.views.L.a(r2, r1)
            if (r1 == 0) goto Lbd
            android.text.TextPaint r1 = r6.getTextPaint()
            boolean r1 = r1.equalsForTextMeasurement(r3)
            if (r1 == 0) goto Lbd
            goto Lb9
        La3:
            int r1 = r6.getBreakStrategy()
            if (r1 != r4) goto Lbd
            int r1 = r6.getHyphenationFrequency()
            if (r1 != r5) goto Lbd
            android.text.TextPaint r1 = r6.getTextPaint()
            boolean r1 = r1.equalsForTextMeasurement(r3)
            if (r1 == 0) goto Lbd
        Lb9:
            r6.getTextDirection()
            goto Lc7
        Lbd:
            java.util.Objects.toString(r9)
            android.text.PrecomputedText$Params r0 = r0.getParams()
            r8.setTextMetricsParams(r0)
        Lc7:
            super.setText(r9, r10)
            return
    }
}
