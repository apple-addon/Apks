package androidx.media3.ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SubtitleView extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public androidx.media3.ui.SubtitleView.a f32068H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public android.view.View f32069L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.List<B3.a> f32070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public L4.b f32071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.List<java.lang.String> f32072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f32073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f32074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f32075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f32076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f32077h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f32078j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f32079k;
    public boolean l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f32080x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f32081y;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void a(java.util.List r1, L4.b r2, java.util.List r3, float r4, float r5, float r6, float r7, float r8, float r9, float r10);
    }

    public SubtitleView(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public SubtitleView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r1.<init>(r2, r3)
            java.util.List r3 = java.util.Collections.EMPTY_LIST
            r1.f32070a = r3
            L4.b r3 = L4.b.f11570g
            r1.f32071b = r3
            r3 = 1029329178(0x3d5a511a, float:0.0533)
            r1.f32073d = r3
            r3 = 1045220557(0x3e4ccccd, float:0.2)
            r1.f32074e = r3
            r3 = 1
            r1.l = r3
            r1.f32080x = r3
            androidx.media3.ui.a r0 = new androidx.media3.ui.a
            r0.<init>(r2)
            r1.f32068H = r0
            r1.f32069L = r0
            r1.addView(r0)
            r1.f32081y = r3
            return
    }

    private java.util.List<B3.a> getCuesWithStylingPreferencesApplied() {
            r10 = this;
            boolean r0 = r10.l
            if (r0 == 0) goto Lb
            boolean r0 = r10.f32080x
            if (r0 == 0) goto Lb
            java.util.List<B3.a> r10 = r10.f32070a
            return r10
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<B3.a> r1 = r10.f32070a
            int r1 = r1.size()
            r0.<init>(r1)
            r1 = 0
            r2 = r1
        L18:
            java.util.List<B3.a> r3 = r10.f32070a
            int r3 = r3.size()
            if (r2 >= r3) goto L79
            java.util.List<B3.a> r3 = r10.f32070a
            java.lang.Object r3 = r3.get(r2)
            B3.a r3 = (B3.a) r3
            B3.a$a r3 = r3.a()
            boolean r4 = r10.l
            if (r4 != 0) goto L68
            r3.f863n = r1
            java.lang.CharSequence r4 = r3.f851a
            boolean r5 = r4 instanceof android.text.Spanned
            if (r5 == 0) goto L64
            boolean r5 = r4 instanceof android.text.Spannable
            if (r5 != 0) goto L43
            android.text.SpannableString r4 = android.text.SpannableString.valueOf(r4)
            r3.b(r4)
        L43:
            java.lang.CharSequence r4 = r3.f851a
            r4.getClass()
            android.text.Spannable r4 = (android.text.Spannable) r4
            int r5 = r4.length()
            java.lang.Class<java.lang.Object> r6 = java.lang.Object.class
            java.lang.Object[] r5 = r4.getSpans(r1, r5, r6)
            int r6 = r5.length
            r7 = r1
        L56:
            if (r7 >= r6) goto L64
            r8 = r5[r7]
            boolean r9 = r8 instanceof B3.f
            if (r9 != 0) goto L61
            r4.removeSpan(r8)
        L61:
            int r7 = r7 + 1
            goto L56
        L64:
            L4.l.a(r3)
            goto L6f
        L68:
            boolean r4 = r10.f32080x
            if (r4 != 0) goto L6f
            L4.l.a(r3)
        L6f:
            B3.a r3 = r3.a()
            r0.add(r3)
            int r2 = r2 + 1
            goto L18
        L79:
            return r0
    }

    private float getUserCaptionFontScale() {
            r2 = this;
            boolean r0 = r2.isInEditMode()
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L9
            return r1
        L9:
            android.content.Context r2 = r2.getContext()
            java.lang.String r0 = "captioning"
            java.lang.Object r2 = r2.getSystemService(r0)
            android.view.accessibility.CaptioningManager r2 = (android.view.accessibility.CaptioningManager) r2
            if (r2 == 0) goto L22
            boolean r0 = r2.isEnabled()
            if (r0 == 0) goto L22
            float r2 = r2.getFontScale()
            return r2
        L22:
            return r1
    }

    private L4.b getUserCaptionStyle() {
            r8 = this;
            boolean r0 = r8.isInEditMode()
            L4.b r1 = L4.b.f11570g
            if (r0 == 0) goto L9
            return r1
        L9:
            android.content.Context r8 = r8.getContext()
            java.lang.String r0 = "captioning"
            java.lang.Object r8 = r8.getSystemService(r0)
            android.view.accessibility.CaptioningManager r8 = (android.view.accessibility.CaptioningManager) r8
            if (r8 == 0) goto L61
            boolean r0 = r8.isEnabled()
            if (r0 == 0) goto L61
            android.view.accessibility.CaptioningManager$CaptionStyle r8 = r8.getUserStyle()
            L4.b r0 = new L4.b
            boolean r1 = r8.hasForegroundColor()
            r2 = -1
            if (r1 == 0) goto L2d
            int r1 = r8.foregroundColor
            goto L2e
        L2d:
            r1 = r2
        L2e:
            boolean r3 = r8.hasBackgroundColor()
            if (r3 == 0) goto L37
            int r3 = r8.backgroundColor
            goto L39
        L37:
            r3 = -16777216(0xffffffffff000000, float:-1.7014118E38)
        L39:
            boolean r4 = r8.hasWindowColor()
            r5 = 0
            if (r4 == 0) goto L43
            int r4 = r8.windowColor
            goto L44
        L43:
            r4 = r5
        L44:
            boolean r6 = r8.hasEdgeType()
            if (r6 == 0) goto L4c
            int r5 = r8.edgeType
        L4c:
            boolean r6 = r8.hasEdgeColor()
            if (r6 == 0) goto L54
            int r2 = r8.edgeColor
        L54:
            android.graphics.Typeface r6 = r8.getTypeface()
            r7 = r5
            r5 = r2
            r2 = r3
            r3 = r4
            r4 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        L61:
            return r1
    }

    private <T extends android.view.View & androidx.media3.ui.SubtitleView.a> void setView(T r3) {
            r2 = this;
            android.view.View r0 = r2.f32069L
            r2.removeView(r0)
            android.view.View r0 = r2.f32069L
            boolean r1 = r0 instanceof androidx.media3.ui.c
            if (r1 == 0) goto L12
            androidx.media3.ui.c r0 = (androidx.media3.ui.c) r0
            L4.r r0 = r0.f32118b
            r0.destroy()
        L12:
            r2.f32069L = r3
            r0 = r3
            androidx.media3.ui.SubtitleView$a r0 = (androidx.media3.ui.SubtitleView.a) r0
            r2.f32068H = r0
            r2.addView(r3)
            return
    }

    public final void a() {
            r11 = this;
            androidx.media3.ui.SubtitleView$a r0 = r11.f32068H
            java.util.List r1 = r11.getCuesWithStylingPreferencesApplied()
            L4.b r2 = r11.f32071b
            java.util.List<java.lang.String> r3 = r11.f32072c
            float r4 = r11.f32073d
            float r5 = r11.f32074e
            float r6 = r11.f32075f
            float r7 = r11.f32076g
            float r8 = r11.f32077h
            float r9 = r11.f32078j
            float r10 = r11.f32079k
            r0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public void setApplyEmbeddedFontSizes(boolean r1) {
            r0 = this;
            r0.f32080x = r1
            r0.a()
            return
    }

    public void setApplyEmbeddedStyles(boolean r1) {
            r0 = this;
            r0.l = r1
            r0.a()
            return
    }

    public void setBackgroundRadius(float r1) {
            r0 = this;
            r0.f32079k = r1
            r0.a()
            return
    }

    public void setBottomPaddingFraction(float r1) {
            r0 = this;
            r0.f32074e = r1
            r0.a()
            return
    }

    public void setCues(java.util.List<B3.a> r1) {
            r0 = this;
            if (r1 == 0) goto L3
            goto L5
        L3:
            java.util.List r1 = java.util.Collections.EMPTY_LIST
        L5:
            r0.f32070a = r1
            r0.a()
            return
    }

    public void setCustomTypefaceUris(java.util.List<java.lang.String> r1) {
            r0 = this;
            r0.f32072c = r1
            r0.a()
            return
    }

    public void setFractionalTextSize(float r1) {
            r0 = this;
            r0.f32073d = r1
            r0.a()
            return
    }

    public void setStyle(L4.b r1) {
            r0 = this;
            r0.f32071b = r1
            r0.a()
            return
    }

    public void setViewType(int r3) {
            r2 = this;
            int r0 = r2.f32081y
            if (r0 != r3) goto L5
            return
        L5:
            r0 = 1
            if (r3 == r0) goto L1e
            r0 = 2
            if (r3 != r0) goto L18
            androidx.media3.ui.c r0 = new androidx.media3.ui.c
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1)
            r2.setView(r0)
            goto L2a
        L18:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            r2.<init>()
            throw r2
        L1e:
            androidx.media3.ui.a r0 = new androidx.media3.ui.a
            android.content.Context r1 = r2.getContext()
            r0.<init>(r1)
            r2.setView(r0)
        L2a:
            r2.f32081y = r3
            return
    }
}
