package p338q8;

/* JADX INFO: renamed from: q8.k8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5976k8 extends p338q8.AbstractC5959j8 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72793e0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final p338q8.AbstractC5878eb f72794c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72795d0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 3
            r0.<init>(r1)
            p338q8.C5976k8.f72793e0 = r0
            java.lang.String r1 = "paragraph_b2_layout"
            java.lang.String r2 = "button_a"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 1
            r3 = 2
            int[] r2 = new int[]{r2, r3}
            r3 = 2131559592(0x7f0d04a8, float:1.8744532E38)
            r4 = 2131558739(0x7f0d0153, float:1.8742802E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C5976k8(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5976k8.f72793e0
            r1 = 3
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 2
            r1 = r0[r1]
            q8.V0 r1 = (p338q8.V0) r1
            r5.<init>(r6, r7, r1)
            r3 = -1
            r5.f72795d0 = r3
            q8.V0 r6 = r5.f72717X
            if (r6 == 0) goto L1a
            r6.l = r5
        L1a:
            r6 = 1
            r6 = r0[r6]
            q8.eb r6 = (p338q8.AbstractC5878eb) r6
            r5.f72794c0 = r6
            if (r6 == 0) goto L25
            r6.l = r5
        L25:
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r2)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L17
            if (r4 == r0) goto L6
            goto L28
        L6:
            q8.V0 r6 = (p338q8.V0) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f72795d0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f72795d0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f72795d0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f72795d0 = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        L28:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 95
            if (r1 != r6) goto L1c
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f72719Z = r7
            monitor-enter(r5)
            long r6 = r5.f72795d0     // Catch: java.lang.Throwable -> L19
            r2 = 4
            long r6 = r6 | r2
            r5.f72795d0 = r6     // Catch: java.lang.Throwable -> L19
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L19:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            throw r6
        L1c:
            r1 = 266(0x10a, float:3.73E-43)
            if (r1 != r6) goto L37
            java.lang.String r7 = (java.lang.String) r7
            r5.f72721b0 = r7
            monitor-enter(r5)
            long r6 = r5.f72795d0     // Catch: java.lang.Throwable -> L34
            r2 = 8
            long r6 = r6 | r2
            r5.f72795d0 = r6     // Catch: java.lang.Throwable -> L34
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L34
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L34:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L34
            throw r6
        L37:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L56
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f72720a0 = r6
            monitor-enter(r5)
            long r6 = r5.f72795d0     // Catch: java.lang.Throwable -> L53
            r2 = 16
            long r6 = r6 | r2
            r5.f72795d0 = r6     // Catch: java.lang.Throwable -> L53
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L53
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L53:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L53
            throw r6
        L56:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L75
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f72718Y = r7
            monitor-enter(r5)
            long r6 = r5.f72795d0     // Catch: java.lang.Throwable -> L72
            r3 = 1
            long r6 = r6 | r3
            r5.f72795d0 = r6     // Catch: java.lang.Throwable -> L72
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L72
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L72:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L72
            throw r6
        L75:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.f72795d0     // Catch: java.lang.Throwable -> L96
            r2 = 0
            r14.f72795d0 = r2     // Catch: java.lang.Throwable -> L96
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L96
            com.apple.android.music.common.R0 r4 = r14.f72719Z
            java.lang.String r5 = r14.f72721b0
            int r6 = r14.f72720a0
            com.apple.android.music.model.CollectionItemView r7 = r14.f72718Y
            r8 = 36
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 40
            long r9 = r9 & r0
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 48
            long r10 = r10 & r0
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            r11 = 33
            long r11 = r11 & r0
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            r12 = 32
            long r0 = r0 & r12
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L6a
            q8.V0 r0 = r14.f72717X
            android.view.View r1 = r14.f30564d
            android.content.Context r1 = r1.getContext()
            java.text.DateFormat r2 = p338q8.G0.f69971a
            boolean r2 = com.apple.android.music.utils.f1.j(r1)
            if (r2 == 0) goto L49
            android.content.res.Resources r1 = r1.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            int r1 = r1.widthPixels
            int r1 = r1 / 4
        L47:
            float r1 = (float) r1
            goto L55
        L49:
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165498(0x7f07013a, float:1.7945215E38)
            int r1 = r1.getDimensionPixelSize(r2)
            goto L47
        L55:
            r0.q0(r1)
            q8.eb r0 = r14.f72794c0
            android.view.View r1 = r14.f30564d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166632(0x7f0705a8, float:1.7947515E38)
            float r1 = r1.getDimension(r2)
            r0.p0(r1)
        L6a:
            if (r11 == 0) goto L76
            q8.V0 r0 = r14.f72717X
            r0.o0(r7)
            q8.eb r0 = r14.f72794c0
            r0.o0(r7)
        L76:
            if (r9 == 0) goto L7d
            q8.V0 r0 = r14.f72717X
            r0.setLabel(r5)
        L7d:
            if (r8 == 0) goto L84
            q8.V0 r0 = r14.f72717X
            r0.p0(r4)
        L84:
            if (r10 == 0) goto L8b
            q8.V0 r0 = r14.f72717X
            r0.setPosition(r6)
        L8b:
            q8.eb r0 = r14.f72794c0
            r0.m()
            q8.V0 r14 = r14.f72717X
            r14.m()
            return
        L96:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> L96
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72795d0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L23
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.eb r0 = r4.f72794c0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.V0 r4 = r4.f72717X
            boolean r4 = r4.v()
            if (r4 == 0) goto L21
            return r1
        L21:
            r4 = 0
            return r4
        L23:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 32
            r2.f72795d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.eb r0 = r2.f72794c0
            r0.x()
            q8.V0 r0 = r2.f72717X
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
