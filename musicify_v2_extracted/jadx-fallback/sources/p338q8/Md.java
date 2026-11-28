package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Md extends p338q8.Ld implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final U8.b f70578d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.c f70579e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f70580f0;

    public Md(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r0, r1, r1)
            r2 = 0
            r2 = r0[r2]
            r6 = r2
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r2 = 1
            r3 = r0[r2]
            r7 = r3
            com.apple.android.music.common.views.TintableImageView r7 = (com.apple.android.music.common.views.TintableImageView) r7
            r9 = 2
            r0 = r0[r9]
            r8 = r0
            com.apple.android.music.common.views.AutosizeTextView r8 = (com.apple.android.music.common.views.AutosizeTextView) r8
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8)
            r10 = -1
            r3.f70580f0 = r10
            android.widget.LinearLayout r10 = r3.f70448X
            r10.setTag(r1)
            com.apple.android.music.common.views.TintableImageView r10 = r3.f70449Y
            r10.setTag(r1)
            com.apple.android.music.common.views.AutosizeTextView r10 = r3.f70450Z
            r10.setTag(r1)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r10, r3)
            U8.b r10 = new U8.b
            r10.<init>(r3, r2)
            r3.f70578d0 = r10
            U8.c r10 = new U8.c
            r10.<init>(r3, r9)
            r3.f70579e0 = r10
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L26
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f70580f0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70580f0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f70580f0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f70580f0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f70452b0
            int r0 = r1.f70453c0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70451a0
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f70452b0
            int r1 = r2.f70453c0
            com.apple.android.music.model.CollectionItemView r2 = r2.f70451a0
            if (r0 == 0) goto Ld
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        Ld:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.setPosition(r3)
            return r1
        Lf:
            r0 = 95
            if (r0 != r3) goto L19
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.p0(r4)
            return r1
        L19:
            r0 = 92
            if (r0 != r3) goto L23
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.o0(r4)
            return r1
        L23:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r11 = this;
            monitor-enter(r11)
            long r0 = r11.f70580f0     // Catch: java.lang.Throwable -> L53
            r2 = 0
            r11.f70580f0 = r2     // Catch: java.lang.Throwable -> L53
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L53
            com.apple.android.music.model.CollectionItemView r4 = r11.f70451a0
            r5 = 25
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r6 = 17
            r8 = 0
            if (r5 == 0) goto L2b
            long r9 = r0 & r6
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r9 == 0) goto L21
            if (r4 == 0) goto L21
            android.graphics.drawable.Drawable r9 = r4.getIconDrawable()
            goto L22
        L21:
            r9 = r8
        L22:
            if (r4 == 0) goto L28
            java.lang.String r8 = r4.getTitle()
        L28:
            r4 = r8
            r8 = r9
            goto L2c
        L2b:
            r4 = r8
        L2c:
            r9 = 16
            long r9 = r9 & r0
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r9 == 0) goto L41
            android.widget.LinearLayout r9 = r11.f70448X
            U8.b r10 = r11.f70578d0
            r9.setOnClickListener(r10)
            android.widget.LinearLayout r9 = r11.f70448X
            U8.c r10 = r11.f70579e0
            r9.setOnLongClickListener(r10)
        L41:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L4b
            com.apple.android.music.common.views.TintableImageView r0 = r11.f70449Y
            r0.setImageDrawable(r8)
        L4b:
            if (r5 == 0) goto L52
            com.apple.android.music.common.views.AutosizeTextView r11 = r11.f70450Z
            I2.e.a(r11, r4)
        L52:
            return
        L53:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L53
            throw r0
    }

    @Override // p338q8.Ld
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f70451a0 = r5
            monitor-enter(r4)
            long r0 = r4.f70580f0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f70580f0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 92
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.Ld
    public final void p0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f70452b0 = r5
            monitor-enter(r4)
            long r0 = r4.f70580f0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f70580f0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.Ld
    public final void setPosition(int r5) {
            r4 = this;
            r4.f70453c0 = r5
            monitor-enter(r4)
            long r0 = r4.f70580f0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f70580f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 336(0x150, float:4.71E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70580f0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Le
            r0 = 1
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r0
        Lc:
            r0 = move-exception
            goto L11
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            r4 = 0
            return r4
        L11:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 16
            r2.f70580f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
