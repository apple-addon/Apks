package p338q8;

/* JADX INFO: renamed from: q8.bb, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5827bb extends p338q8.Pa {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71932f0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final p338q8.Ua f71933b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final p338q8.Ya f71934c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final android.widget.Space f71935d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f71936e0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 5
            r0.<init>(r1)
            p338q8.C5827bb.f71932f0 = r0
            java.lang.String r1 = "paragraph_a2_body_layout"
            java.lang.String r2 = "paragraph_a2_description_layout"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 3
            r3 = 4
            int[] r2 = new int[]{r2, r3}
            r3 = 2131559586(0x7f0d04a2, float:1.874452E38)
            r4 = 2131559588(0x7f0d04a4, float:1.8744524E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C5827bb(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5827bb.f71932f0
            r1 = 5
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 1
            r1 = r0[r1]
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            r3 = 1
            r5.<init>(r6, r7, r1, r3)
            r3 = -1
            r5.f71936e0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r2)
            r6 = 3
            r6 = r0[r6]
            q8.Ua r6 = (p338q8.Ua) r6
            r5.f71933b0 = r6
            if (r6 == 0) goto L2d
            r6.l = r5
        L2d:
            r6 = 4
            r6 = r0[r6]
            q8.Ya r6 = (p338q8.Ya) r6
            r5.f71934c0 = r6
            if (r6 == 0) goto L38
            r6.l = r5
        L38:
            r6 = 2
            r6 = r0[r6]
            android.widget.Space r6 = (android.widget.Space) r6
            r5.f71935d0 = r6
            r6.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r6 = r5.f70836X
            r6.setTag(r2)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f71936e0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71936e0 = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            r2 = 1
            return r2
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 170(0xaa, float:2.38E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f70837Y = r6
            monitor-enter(r5)
            long r6 = r5.f71936e0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71936e0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L3c
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.intValue()
            monitor-enter(r5)
            long r6 = r5.f71936e0     // Catch: java.lang.Throwable -> L39
            r2 = 4
            long r6 = r6 | r2
            r5.f71936e0 = r6     // Catch: java.lang.Throwable -> L39
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L39
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L39:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L39
            throw r6
        L3c:
            r1 = 95
            if (r1 != r6) goto L57
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f70839a0 = r7
            monitor-enter(r5)
            long r6 = r5.f71936e0     // Catch: java.lang.Throwable -> L54
            r2 = 8
            long r6 = r6 | r2
            r5.f71936e0 = r6     // Catch: java.lang.Throwable -> L54
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L54:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            throw r6
        L57:
            r1 = 174(0xae, float:2.44E-43)
            if (r1 != r6) goto L73
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.booleanValue()
            monitor-enter(r5)
            long r6 = r5.f71936e0     // Catch: java.lang.Throwable -> L70
            r2 = 16
            long r6 = r6 | r2
            r5.f71936e0 = r6     // Catch: java.lang.Throwable -> L70
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L70
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L70:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L70
            throw r6
        L73:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L92
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f70838Z = r7
            monitor-enter(r5)
            long r6 = r5.f71936e0     // Catch: java.lang.Throwable -> L8f
            r3 = 1
            long r6 = r6 | r3
            r5.f71936e0 = r6     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L8f
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L8f:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L8f
            throw r6
        L92:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r14 = this;
            monitor-enter(r14)
            long r0 = r14.f71936e0     // Catch: java.lang.Throwable -> La6
            r2 = 0
            r14.f71936e0 = r2     // Catch: java.lang.Throwable -> La6
            monitor-exit(r14)     // Catch: java.lang.Throwable -> La6
            boolean r4 = r14.f70837Y
            java.lang.Object r5 = r14.f70839a0
            com.apple.android.music.common.R0 r5 = (com.apple.android.music.common.R0) r5
            java.io.Serializable r6 = r14.f70838Z
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r7 = 33
            long r9 = r0 & r7
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            r10 = 0
            if (r9 == 0) goto L38
            if (r6 == 0) goto L22
            java.lang.String r11 = r6.getContentTitle1()
            goto L23
        L22:
            r11 = 0
        L23:
            if (r11 == 0) goto L27
            r11 = 1
            goto L28
        L27:
            r11 = r10
        L28:
            if (r9 == 0) goto L33
            if (r11 == 0) goto L30
            r12 = 128(0x80, double:6.3E-322)
        L2e:
            long r0 = r0 | r12
            goto L33
        L30:
            r12 = 64
            goto L2e
        L33:
            if (r11 == 0) goto L36
            goto L38
        L36:
            r10 = 8
        L38:
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L57
            q8.Ua r7 = r14.f71933b0
            r7.o0(r6)
            q8.Ya r7 = r14.f71934c0
            r7.o0(r6)
            android.widget.Space r7 = r14.f71935d0
            r7.setVisibility(r10)
            androidx.databinding.f r7 = r14.f30570k
            q8.W2 r7 = r7.p()
            com.apple.android.music.common.views.CustomTextView r8 = r14.f70836X
            r7.c(r8, r6)
        L57:
            r6 = 40
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L68
            q8.Ua r6 = r14.f71933b0
            r6.p0(r5)
            q8.Ya r6 = r14.f71934c0
            r6.p0(r5)
        L68:
            r5 = 36
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L79
            q8.Ua r5 = r14.f71933b0
            r5.getClass()
            q8.Ya r5 = r14.f71934c0
            r5.getClass()
        L79:
            r5 = 34
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L8a
            q8.Ua r5 = r14.f71933b0
            r5.q0(r4)
            q8.Ya r4 = r14.f71934c0
            r4.getClass()
        L8a:
            r4 = 48
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L9b
            q8.Ua r0 = r14.f71933b0
            r0.getClass()
            q8.Ya r0 = r14.f71934c0
            r0.getClass()
        L9b:
            q8.Ua r0 = r14.f71933b0
            r0.m()
            q8.Ya r14 = r14.f71934c0
            r14.m()
            return
        La6:
            r0 = move-exception
            monitor-exit(r14)     // Catch: java.lang.Throwable -> La6
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71936e0     // Catch: java.lang.Throwable -> Lc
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
            q8.Ua r0 = r4.f71933b0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Ya r4 = r4.f71934c0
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
            r2.f71936e0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            q8.Ua r0 = r2.f71933b0
            r0.x()
            q8.Ya r0 = r2.f71934c0
            r0.x()
            r2.b0()
            return
        L14:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L14
            throw r0
    }
}
