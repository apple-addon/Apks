package p338q8;

/* JADX INFO: renamed from: q8.i8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5943i8 extends p338q8.AbstractC5926h8 implements U8.b.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72604g0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final U8.b f72605c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final U8.b f72606d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.b f72607e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f72608f0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 4
            r0.<init>(r1)
            p338q8.C5943i8.f72604g0 = r0
            java.lang.String r1 = "layout_player_button"
            java.lang.String[] r1 = new java.lang.String[]{r1, r1, r1}
            r2 = 3
            r3 = 1
            r4 = 2
            int[] r2 = new int[]{r3, r4, r2}
            r3 = 2131559406(0x7f0d03ee, float:1.8744155E38)
            int[] r3 = new int[]{r3, r3, r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C5943i8(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5943i8.f72604g0
            r1 = 4
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r1, r0, r2)
            r1 = 3
            r3 = r0[r1]
            r7 = r3
            q8.f8 r7 = (p338q8.AbstractC5892f8) r7
            r3 = 2
            r4 = r0[r3]
            r8 = r4
            q8.f8 r8 = (p338q8.AbstractC5892f8) r8
            r10 = 1
            r4 = r0[r10]
            r9 = r4
            q8.f8 r9 = (p338q8.AbstractC5892f8) r9
            r4 = r11
            r5 = r12
            r6 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            r11 = -1
            r4.f72608f0 = r11
            q8.f8 r11 = r4.f72538X
            if (r11 == 0) goto L2a
            r11.l = r4
        L2a:
            q8.f8 r11 = r4.f72539Y
            if (r11 == 0) goto L30
            r11.l = r4
        L30:
            q8.f8 r11 = r4.f72540Z
            if (r11 == 0) goto L36
            r11.l = r4
        L36:
            r11 = 0
            r11 = r0[r11]
            android.widget.LinearLayout r11 = (android.widget.LinearLayout) r11
            r11.setTag(r2)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r11, r4)
            U8.b r11 = new U8.b
            r11.<init>(r4, r1)
            r4.f72605c0 = r11
            U8.b r11 = new U8.b
            r11.<init>(r4, r10)
            r4.f72606d0 = r11
            U8.b r11 = new U8.b
            r11.<init>(r4, r3)
            r4.f72607e0 = r11
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L3f
            if (r4 == r0) goto L2e
            r1 = 2
            if (r4 == r1) goto L1d
            r1 = 3
            if (r4 == r1) goto Lc
            goto L50
        Lc:
            q8.f8 r6 = (p338q8.AbstractC5892f8) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f72608f0     // Catch: java.lang.Throwable -> L1a
            r1 = 8
            long r4 = r4 | r1
            r3.f72608f0 = r4     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            return r0
        L1a:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            throw r4
        L1d:
            q8.f8 r6 = (p338q8.AbstractC5892f8) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f72608f0     // Catch: java.lang.Throwable -> L2b
            r1 = 4
            long r4 = r4 | r1
            r3.f72608f0 = r4     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            return r0
        L2b:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            throw r4
        L2e:
            q8.f8 r6 = (p338q8.AbstractC5892f8) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f72608f0     // Catch: java.lang.Throwable -> L3c
            r1 = 2
            long r4 = r4 | r1
            r3.f72608f0 = r4     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
            return r0
        L3c:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
            throw r4
        L3f:
            com.apple.android.music.player.Y0 r6 = (com.apple.android.music.player.Y0) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f72608f0     // Catch: java.lang.Throwable -> L4d
            r1 = 1
            long r4 = r4 | r1
            r3.f72608f0 = r4     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4d
            return r0
        L4d:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4d
            throw r4
        L50:
            r3 = 0
            return r3
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L1a
            r0 = 2
            if (r3 == r0) goto L12
            r0 = 3
            if (r3 == r0) goto La
            goto L21
        La:
            com.apple.android.music.player.e1 r1 = r1.f72541a0
            if (r1 == 0) goto L21
            r1.h(r2)
            return
        L12:
            com.apple.android.music.player.e1 r1 = r1.f72541a0
            if (r1 == 0) goto L21
            r1.h(r2)
            return
        L1a:
            com.apple.android.music.player.e1 r1 = r1.f72541a0
            if (r1 == 0) goto L21
            r1.h(r2)
        L21:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 95
            r1 = 1
            if (r0 != r3) goto Lb
            com.apple.android.music.player.e1 r4 = (com.apple.android.music.player.e1) r4
            r2.o0(r4)
            return r1
        Lb:
            r0 = 330(0x14a, float:4.62E-43)
            if (r0 != r3) goto L15
            com.apple.android.music.player.Y0 r4 = (com.apple.android.music.player.Y0) r4
            r2.p0(r4)
            return r1
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r16 = this;
            r1 = r16
            r0 = 1
            monitor-enter(r16)
            long r2 = r1.f72608f0     // Catch: java.lang.Throwable -> L25c
            r4 = 0
            r1.f72608f0 = r4     // Catch: java.lang.Throwable -> L25c
            monitor-exit(r16)     // Catch: java.lang.Throwable -> L25c
            com.apple.android.music.player.Y0 r6 = r1.f72542b0
            r7 = 33
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 32
            long r2 = r2 & r8
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L34
            q8.f8 r2 = r1.f72538X
            android.view.View r2 = r2.f30564d
            U8.b r3 = r1.f72605c0
            r2.setOnClickListener(r3)
            q8.f8 r2 = r1.f72539Y
            android.view.View r2 = r2.f30564d
            U8.b r3 = r1.f72607e0
            r2.setOnClickListener(r3)
            q8.f8 r2 = r1.f72540Z
            android.view.View r2 = r2.f30564d
            U8.b r3 = r1.f72606d0
            r2.setOnClickListener(r3)
        L34:
            if (r7 == 0) goto L24c
            q8.f8 r2 = r1.f72538X
            android.view.View r2 = r2.f30564d
            r3 = 2131362214(0x7f0a01a6, float:1.8344202E38)
            android.view.View r4 = r2.findViewById(r3)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r5 = 2131362215(0x7f0a01a7, float:1.8344204E38)
            android.view.View r7 = r2.findViewById(r5)
            com.apple.android.music.common.views.MaskingView r7 = (com.apple.android.music.common.views.MaskingView) r7
            int r8 = r6.f46294L
            r9 = 2
            r10 = 0
            if (r8 != r9) goto L54
            r11 = r0
            goto L55
        L54:
            r11 = r10
        L55:
            boolean r12 = r6.f46296Q
            if (r12 == 0) goto L65
            r12 = 3
            if (r8 == r12) goto L65
            int r8 = r6.f46293H
            if (r8 == r0) goto L65
            if (r8 != r9) goto L63
            goto L65
        L63:
            r8 = r10
            goto L66
        L65:
            r8 = r0
        L66:
            r2.setSelected(r11)
            r12 = r8 ^ 1
            r2.setEnabled(r12)
            r12 = 2131232618(0x7f08076a, float:1.808135E38)
            r4.setImageResource(r12)
            r7.setMask(r12)
            r12 = 2132019112(0x7f1407a8, float:1.967655E38)
            r13 = 2132019104(0x7f1407a0, float:1.9676533E38)
            r14 = 2131100754(0x7f060452, float:1.7813898E38)
            r15 = 2132018278(0x7f140466, float:1.9674858E38)
            r9 = 2131100625(0x7f0603d1, float:1.7813637E38)
            r0 = 4
            if (r8 == 0) goto La5
            android.content.Context r8 = r2.getContext()
            int r8 = r8.getColor(r9)
            android.graphics.PorterDuff$Mode r11 = android.graphics.PorterDuff.Mode.SRC_IN
            r4.setColorFilter(r8, r11)
            r4.setVisibility(r10)
            r7.setVisibility(r0)
            android.content.res.Resources r4 = r2.getResources()
            java.lang.String r4 = r4.getString(r15)
            goto Ld1
        La5:
            if (r11 == 0) goto Lb6
            r7.setVisibility(r10)
            r4.setVisibility(r0)
            android.content.res.Resources r4 = r2.getResources()
            java.lang.String r4 = r4.getString(r12)
            goto Ld1
        Lb6:
            android.content.Context r8 = r2.getContext()
            int r8 = r8.getColor(r14)
            android.graphics.PorterDuff$Mode r11 = android.graphics.PorterDuff.Mode.SRC_IN
            r4.setColorFilter(r8, r11)
            r4.setVisibility(r10)
            r7.setVisibility(r0)
            android.content.res.Resources r4 = r2.getResources()
            java.lang.String r4 = r4.getString(r13)
        Ld1:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            android.content.res.Resources r8 = r2.getResources()
            r11 = 2132017696(0x7f140220, float:1.9673678E38)
            java.lang.String r8 = r8.getString(r11)
            r7.append(r8)
            java.lang.String r8 = " "
            r7.append(r8)
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            r2.setContentDescription(r4)
            q8.f8 r2 = r1.f72539Y
            android.view.View r2 = r2.f30564d
            android.view.View r4 = r2.findViewById(r3)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            android.view.View r7 = r2.findViewById(r5)
            com.apple.android.music.common.views.MaskingView r7 = (com.apple.android.music.common.views.MaskingView) r7
            int r8 = r6.f46293H
            boolean r11 = r6.f46295M
            if (r11 != 0) goto L111
            boolean r11 = r6.f46315y
            if (r11 != 0) goto L10e
            goto L111
        L10e:
            r11 = r10
        L10f:
            r12 = 1
            goto L113
        L111:
            r11 = 1
            goto L10f
        L113:
            if (r8 != r12) goto L119
            r12 = 2131232626(0x7f080772, float:1.8081367E38)
            goto L11c
        L119:
            r12 = 2131232625(0x7f080771, float:1.8081365E38)
        L11c:
            r4.setImageResource(r12)
            r7.setMask(r12)
            if (r8 == 0) goto L126
            r12 = 1
            goto L127
        L126:
            r12 = r10
        L127:
            r2.setSelected(r12)
            if (r11 == 0) goto L149
            r4.setVisibility(r10)
            r7.setVisibility(r0)
            android.content.Context r7 = r2.getContext()
            int r7 = r7.getColor(r9)
            android.graphics.PorterDuff$Mode r8 = android.graphics.PorterDuff.Mode.SRC_IN
            r4.setColorFilter(r7, r8)
            android.content.res.Resources r4 = r2.getResources()
            java.lang.String r4 = r4.getString(r15)
        L147:
            r12 = 1
            goto L193
        L149:
            if (r8 != 0) goto L167
            android.content.Context r8 = r2.getContext()
            int r8 = r8.getColor(r14)
            android.graphics.PorterDuff$Mode r11 = android.graphics.PorterDuff.Mode.SRC_IN
            r4.setColorFilter(r8, r11)
            r4.setVisibility(r10)
            r7.setVisibility(r0)
            android.content.res.Resources r4 = r2.getResources()
            java.lang.String r4 = r4.getString(r13)
            goto L147
        L167:
            r12 = 1
            if (r8 != r12) goto L17c
            r7.setVisibility(r10)
            r4.setVisibility(r0)
            android.content.res.Resources r4 = r2.getResources()
            r7 = 2132019336(0x7f140888, float:1.9677004E38)
            java.lang.String r4 = r4.getString(r7)
            goto L193
        L17c:
            r11 = 2
            if (r8 != r11) goto L191
            r7.setVisibility(r10)
            r4.setVisibility(r0)
            android.content.res.Resources r4 = r2.getResources()
            r7 = 2132019332(0x7f140884, float:1.9676996E38)
            java.lang.String r4 = r4.getString(r7)
            goto L193
        L191:
            java.lang.String r4 = ""
        L193:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            android.content.res.Resources r8 = r2.getResources()
            r11 = 2132019331(0x7f140883, float:1.9676994E38)
            java.lang.String r8 = r8.getString(r11)
            r7.append(r8)
            java.lang.String r8 = " "
            r7.append(r8)
            r7.append(r4)
            java.lang.String r4 = r7.toString()
            r2.setContentDescription(r4)
            q8.f8 r2 = r1.f72540Z
            android.view.View r2 = r2.f30564d
            android.view.View r3 = r2.findViewById(r3)
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            android.view.View r4 = r2.findViewById(r5)
            com.apple.android.music.common.views.MaskingView r4 = (com.apple.android.music.common.views.MaskingView) r4
            boolean r5 = r6.f46314x
            boolean r7 = r6.f46295M
            if (r7 != 0) goto L1d1
            boolean r6 = r6.l
            if (r6 != 0) goto L1d0
            goto L1d1
        L1d0:
            r12 = r10
        L1d1:
            r2.setSelected(r5)
            r6 = 2131232627(0x7f080773, float:1.8081369E38)
            r3.setImageResource(r6)
            r4.setMask(r6)
            if (r12 == 0) goto L1fb
            android.content.Context r5 = r2.getContext()
            int r5 = r5.getColor(r9)
            android.graphics.PorterDuff$Mode r6 = android.graphics.PorterDuff.Mode.SRC_IN
            r3.setColorFilter(r5, r6)
            r3.setVisibility(r10)
            r4.setVisibility(r0)
            android.content.res.Resources r0 = r2.getResources()
            java.lang.String r0 = r0.getString(r15)
            goto L22a
        L1fb:
            if (r5 == 0) goto L20f
            r4.setVisibility(r10)
            r3.setVisibility(r0)
            android.content.res.Resources r0 = r2.getResources()
            r3 = 2132019112(0x7f1407a8, float:1.967655E38)
            java.lang.String r0 = r0.getString(r3)
            goto L22a
        L20f:
            android.content.Context r5 = r2.getContext()
            int r5 = r5.getColor(r14)
            android.graphics.PorterDuff$Mode r6 = android.graphics.PorterDuff.Mode.SRC_IN
            r3.setColorFilter(r5, r6)
            r3.setVisibility(r10)
            r4.setVisibility(r0)
            android.content.res.Resources r0 = r2.getResources()
            java.lang.String r0 = r0.getString(r13)
        L22a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            android.content.res.Resources r4 = r2.getResources()
            r5 = 2132019726(0x7f140a0e, float:1.9677795E38)
            java.lang.String r4 = r4.getString(r5)
            r3.append(r4)
            java.lang.String r4 = " "
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.setContentDescription(r0)
        L24c:
            q8.f8 r0 = r1.f72540Z
            r0.m()
            q8.f8 r0 = r1.f72539Y
            r0.m()
            q8.f8 r0 = r1.f72538X
            r0.m()
            return
        L25c:
            r0 = move-exception
            monitor-exit(r16)     // Catch: java.lang.Throwable -> L25c
            throw r0
    }

    @Override // p338q8.AbstractC5926h8
    public final void o0(com.apple.android.music.player.e1 r5) {
            r4 = this;
            r4.f72541a0 = r5
            monitor-enter(r4)
            long r0 = r4.f72608f0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f72608f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 95
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5926h8
    public final void p0(com.apple.android.music.player.Y0 r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f72542b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72608f0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f72608f0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 330(0x14a, float:4.62E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72608f0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L2c
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.f8 r0 = r4.f72540Z
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.f8 r0 = r4.f72539Y
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.f8 r4 = r4.f72538X
            boolean r4 = r4.v()
            if (r4 == 0) goto L2a
            return r1
        L2a:
            r4 = 0
            return r4
        L2c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 32
            r2.f72608f0 = r0     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            q8.f8 r0 = r2.f72540Z
            r0.x()
            q8.f8 r0 = r2.f72539Y
            r0.x()
            q8.f8 r0 = r2.f72538X
            r0.x()
            r2.b0()
            return
        L19:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            throw r0
    }
}
