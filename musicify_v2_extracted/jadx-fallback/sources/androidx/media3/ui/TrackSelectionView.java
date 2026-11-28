package androidx.media3.ui;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class TrackSelectionView extends android.widget.LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.view.LayoutInflater f32083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.widget.CheckedTextView f32084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.widget.CheckedTextView f32085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.media3.ui.TrackSelectionView.a f32086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList f32087f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.HashMap f32088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f32089h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f32090j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public L4.m f32091k;
    public android.widget.CheckedTextView[][] l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f32092x;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.media3.ui.TrackSelectionView f32093a;

        public a(androidx.media3.ui.TrackSelectionView r1) {
                r0 = this;
                r0.<init>()
                r0.f32093a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r9) {
                r8 = this;
                androidx.media3.ui.TrackSelectionView r8 = r8.f32093a
                java.util.HashMap r0 = r8.f32088g
                r1 = 1
                android.widget.CheckedTextView r2 = r8.f32084c
                if (r9 != r2) goto L10
                r8.f32092x = r1
                r0.clear()
                goto Lbe
            L10:
                android.widget.CheckedTextView r2 = r8.f32085d
                r3 = 0
                if (r9 != r2) goto L1c
                r8.f32092x = r3
                r0.clear()
                goto Lbe
            L1c:
                r8.f32092x = r3
                java.lang.Object r2 = r9.getTag()
                r2.getClass()
                androidx.media3.ui.TrackSelectionView$b r2 = (androidx.media3.ui.TrackSelectionView.b) r2
                z3.Q$a r4 = r2.f32094a
                z3.N r5 = r4.f86682b
                java.lang.Object r6 = r0.get(r5)
                z3.O r6 = (p509z3.O) r6
                int r2 = r2.f32095b
                if (r6 != 0) goto L54
                boolean r9 = r8.f32090j
                if (r9 != 0) goto L42
                boolean r9 = r0.isEmpty()
                if (r9 != 0) goto L42
                r0.clear()
            L42:
                z3.O r9 = new z3.O
                java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                Uf.l0 r1 = Uf.E.E(r1)
                r9.<init>(r5, r1)
                r0.put(r5, r9)
                goto Lbe
            L54:
                java.util.ArrayList r7 = new java.util.ArrayList
                Uf.E<java.lang.Integer> r6 = r6.f86558b
                r7.<init>(r6)
                android.widget.CheckedTextView r9 = (android.widget.CheckedTextView) r9
                boolean r9 = r9.isChecked()
                boolean r6 = r8.f32089h
                if (r6 == 0) goto L6b
                boolean r4 = r4.f86683c
                if (r4 == 0) goto L6b
                r4 = r1
                goto L6c
            L6b:
                r4 = r3
            L6c:
                if (r4 != 0) goto L7c
                boolean r6 = r8.f32090j
                if (r6 == 0) goto L7b
                java.util.ArrayList r6 = r8.f32087f
                int r6 = r6.size()
                if (r6 <= r1) goto L7b
                goto L7c
            L7b:
                r1 = r3
            L7c:
                if (r9 == 0) goto L9a
                if (r1 == 0) goto L9a
                java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
                r7.remove(r9)
                boolean r9 = r7.isEmpty()
                if (r9 == 0) goto L91
                r0.remove(r5)
                goto Lbe
            L91:
                z3.O r9 = new z3.O
                r9.<init>(r5, r7)
                r0.put(r5, r9)
                goto Lbe
            L9a:
                if (r9 != 0) goto Lbe
                if (r4 == 0) goto Lae
                java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
                r7.add(r9)
                z3.O r9 = new z3.O
                r9.<init>(r5, r7)
                r0.put(r5, r9)
                goto Lbe
            Lae:
                z3.O r9 = new z3.O
                java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
                Uf.l0 r1 = Uf.E.E(r1)
                r9.<init>(r5, r1)
                r0.put(r5, r9)
            Lbe:
                r8.a()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final z3.Q.a f32094a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f32095b;

        public b(z3.Q.a r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.f32094a = r1
                r0.f32095b = r2
                return
        }
    }

    public TrackSelectionView(android.content.Context r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public TrackSelectionView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public TrackSelectionView(android.content.Context r6, android.util.AttributeSet r7, int r8) {
            r5 = this;
            r5.<init>(r6, r7, r8)
            r7 = 1
            r5.setOrientation(r7)
            r8 = 0
            r5.setSaveFromParentEnabled(r8)
            android.content.res.Resources$Theme r0 = r6.getTheme()
            r1 = 16843534(0x101030e, float:2.369575E-38)
            int[] r1 = new int[]{r1}
            android.content.res.TypedArray r0 = r0.obtainStyledAttributes(r1)
            int r1 = r0.getResourceId(r8, r8)
            r5.f32082a = r1
            r0.recycle()
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r6)
            r5.f32083b = r6
            androidx.media3.ui.TrackSelectionView$a r0 = new androidx.media3.ui.TrackSelectionView$a
            r0.<init>(r5)
            r5.f32086e = r0
            L4.h r2 = new L4.h
            android.content.res.Resources r3 = r5.getResources()
            r2.<init>(r3)
            r5.f32091k = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r5.f32087f = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r5.f32088g = r2
            r2 = 17367055(0x109000f, float:2.5162968E-38)
            android.view.View r3 = r6.inflate(r2, r5, r8)
            android.widget.CheckedTextView r3 = (android.widget.CheckedTextView) r3
            r5.f32084c = r3
            r3.setBackgroundResource(r1)
            r4 = 2132018456(0x7f140518, float:1.967522E38)
            r3.setText(r4)
            r3.setEnabled(r8)
            r3.setFocusable(r7)
            r3.setOnClickListener(r0)
            r4 = 8
            r3.setVisibility(r4)
            r5.addView(r3)
            r3 = 2131558945(0x7f0d0221, float:1.874322E38)
            android.view.View r3 = r6.inflate(r3, r5, r8)
            r5.addView(r3)
            android.view.View r6 = r6.inflate(r2, r5, r8)
            android.widget.CheckedTextView r6 = (android.widget.CheckedTextView) r6
            r5.f32085d = r6
            r6.setBackgroundResource(r1)
            r1 = 2132018455(0x7f140517, float:1.9675217E38)
            r6.setText(r1)
            r6.setEnabled(r8)
            r6.setFocusable(r7)
            r6.setOnClickListener(r0)
            r5.addView(r6)
            return
    }

    public final void a() {
            r8 = this;
            android.widget.CheckedTextView r0 = r8.f32084c
            boolean r1 = r8.f32092x
            r0.setChecked(r1)
            boolean r0 = r8.f32092x
            java.util.HashMap r1 = r8.f32088g
            r2 = 0
            if (r0 != 0) goto L16
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L16
            r0 = 1
            goto L17
        L16:
            r0 = r2
        L17:
            android.widget.CheckedTextView r3 = r8.f32085d
            r3.setChecked(r0)
            r0 = r2
        L1d:
            android.widget.CheckedTextView[][] r3 = r8.l
            int r3 = r3.length
            if (r0 >= r3) goto L68
            java.util.ArrayList r3 = r8.f32087f
            java.lang.Object r3 = r3.get(r0)
            z3.Q$a r3 = (z3.Q.a) r3
            z3.N r3 = r3.f86682b
            java.lang.Object r3 = r1.get(r3)
            z3.O r3 = (p509z3.O) r3
            r4 = r2
        L33:
            android.widget.CheckedTextView[][] r5 = r8.l
            r5 = r5[r0]
            int r6 = r5.length
            if (r4 >= r6) goto L65
            if (r3 == 0) goto L5d
            r5 = r5[r4]
            java.lang.Object r5 = r5.getTag()
            r5.getClass()
            androidx.media3.ui.TrackSelectionView$b r5 = (androidx.media3.ui.TrackSelectionView.b) r5
            android.widget.CheckedTextView[][] r6 = r8.l
            r6 = r6[r0]
            r6 = r6[r4]
            int r5 = r5.f32095b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            Uf.E<java.lang.Integer> r7 = r3.f86558b
            boolean r5 = r7.contains(r5)
            r6.setChecked(r5)
            goto L62
        L5d:
            r5 = r5[r4]
            r5.setChecked(r2)
        L62:
            int r4 = r4 + 1
            goto L33
        L65:
            int r0 = r0 + 1
            goto L1d
        L68:
            return
    }

    public final void b() {
            r14 = this;
            int r0 = r14.getChildCount()
            r1 = 1
            int r0 = r0 - r1
        L6:
            r2 = 3
            if (r0 < r2) goto Lf
            r14.removeViewAt(r0)
            int r0 = r0 + (-1)
            goto L6
        Lf:
            java.util.ArrayList r0 = r14.f32087f
            boolean r2 = r0.isEmpty()
            r3 = 0
            android.widget.CheckedTextView r4 = r14.f32085d
            android.widget.CheckedTextView r5 = r14.f32084c
            if (r2 == 0) goto L23
            r5.setEnabled(r3)
            r4.setEnabled(r3)
            return
        L23:
            r5.setEnabled(r1)
            r4.setEnabled(r1)
            int r2 = r0.size()
            android.widget.CheckedTextView[][] r2 = new android.widget.CheckedTextView[r2][]
            r14.l = r2
            boolean r2 = r14.f32090j
            if (r2 == 0) goto L3d
            int r2 = r0.size()
            if (r2 <= r1) goto L3d
            r2 = r1
            goto L3e
        L3d:
            r2 = r3
        L3e:
            r4 = r3
        L3f:
            int r5 = r0.size()
            if (r4 >= r5) goto Ld7
            java.lang.Object r5 = r0.get(r4)
            z3.Q$a r5 = (z3.Q.a) r5
            boolean r6 = r14.f32089h
            if (r6 == 0) goto L55
            boolean r6 = r5.f86683c
            if (r6 == 0) goto L55
            r6 = r1
            goto L56
        L55:
            r6 = r3
        L56:
            android.widget.CheckedTextView[][] r7 = r14.l
            int r8 = r5.f86681a
            android.widget.CheckedTextView[] r9 = new android.widget.CheckedTextView[r8]
            r7[r4] = r9
            androidx.media3.ui.TrackSelectionView$b[] r7 = new androidx.media3.ui.TrackSelectionView.b[r8]
            r9 = r3
        L61:
            int r10 = r5.f86681a
            if (r9 >= r10) goto L6f
            androidx.media3.ui.TrackSelectionView$b r10 = new androidx.media3.ui.TrackSelectionView$b
            r10.<init>(r5, r9)
            r7[r9] = r10
            int r9 = r9 + 1
            goto L61
        L6f:
            r9 = r3
        L70:
            if (r9 >= r8) goto Ld3
            android.view.LayoutInflater r10 = r14.f32083b
            if (r9 != 0) goto L80
            r11 = 2131558945(0x7f0d0221, float:1.874322E38)
            android.view.View r11 = r10.inflate(r11, r14, r3)
            r14.addView(r11)
        L80:
            if (r6 != 0) goto L89
            if (r2 == 0) goto L85
            goto L89
        L85:
            r11 = 17367055(0x109000f, float:2.5162968E-38)
            goto L8c
        L89:
            r11 = 17367056(0x1090010, float:2.516297E-38)
        L8c:
            android.view.View r10 = r10.inflate(r11, r14, r3)
            android.widget.CheckedTextView r10 = (android.widget.CheckedTextView) r10
            int r11 = r14.f32082a
            r10.setBackgroundResource(r11)
            L4.m r11 = r14.f32091k
            r12 = r7[r9]
            z3.Q$a r13 = r12.f32094a
            z3.N r13 = r13.f86682b
            z3.r[] r13 = r13.f86553d
            int r12 = r12.f32095b
            r12 = r13[r12]
            java.lang.String r11 = r11.e(r12)
            r10.setText(r11)
            r11 = r7[r9]
            r10.setTag(r11)
            int[] r11 = r5.f86684d
            r11 = r11[r9]
            r12 = 4
            if (r11 == r12) goto Lbf
            r10.setFocusable(r3)
            r10.setEnabled(r3)
            goto Lc7
        Lbf:
            r10.setFocusable(r1)
            androidx.media3.ui.TrackSelectionView$a r11 = r14.f32086e
            r10.setOnClickListener(r11)
        Lc7:
            android.widget.CheckedTextView[][] r11 = r14.l
            r11 = r11[r4]
            r11[r9] = r10
            r14.addView(r10)
            int r9 = r9 + 1
            goto L70
        Ld3:
            int r4 = r4 + 1
            goto L3f
        Ld7:
            r14.a()
            return
    }

    public boolean getIsDisabled() {
            r0 = this;
            boolean r0 = r0.f32092x
            return r0
    }

    public java.util.Map<p509z3.N, p509z3.O> getOverrides() {
            r0 = this;
            java.util.HashMap r0 = r0.f32088g
            return r0
    }

    public void setAllowAdaptiveSelections(boolean r2) {
            r1 = this;
            boolean r0 = r1.f32089h
            if (r0 == r2) goto L9
            r1.f32089h = r2
            r1.b()
        L9:
            return
    }

    public void setAllowMultipleOverrides(boolean r6) {
            r5 = this;
            boolean r0 = r5.f32090j
            if (r0 == r6) goto L46
            r5.f32090j = r6
            if (r6 != 0) goto L43
            java.util.HashMap r6 = r5.f32088g
            int r0 = r6.size()
            r1 = 1
            if (r0 <= r1) goto L43
            java.util.ArrayList r0 = r5.f32087f
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2 = 0
        L19:
            int r3 = r0.size()
            if (r2 >= r3) goto L3d
            java.lang.Object r3 = r0.get(r2)
            z3.Q$a r3 = (z3.Q.a) r3
            z3.N r3 = r3.f86682b
            java.lang.Object r3 = r6.get(r3)
            z3.O r3 = (p509z3.O) r3
            if (r3 == 0) goto L3a
            boolean r4 = r1.isEmpty()
            if (r4 == 0) goto L3a
            z3.N r4 = r3.f86557a
            r1.put(r4, r3)
        L3a:
            int r2 = r2 + 1
            goto L19
        L3d:
            r6.clear()
            r6.putAll(r1)
        L43:
            r5.b()
        L46:
            return
    }

    public void setShowDisableOption(boolean r1) {
            r0 = this;
            if (r1 == 0) goto L4
            r1 = 0
            goto L6
        L4:
            r1 = 8
        L6:
            android.widget.CheckedTextView r0 = r0.f32084c
            r0.setVisibility(r1)
            return
    }

    public void setTrackNameProvider(L4.m r1) {
            r0 = this;
            r1.getClass()
            r0.f32091k = r1
            r0.b()
            return
    }
}
