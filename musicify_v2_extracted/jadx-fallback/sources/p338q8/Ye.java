package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ye extends p338q8.AbstractC5987l2 implements U8.b.a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71656h0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final android.widget.LinearLayout f71657d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.b f71658e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f71659f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71660g0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Ye.f71656h0 = r0
            r1 = 2131363376(0x7f0a0630, float:1.834656E38)
            r2 = 4
            r0.put(r1, r2)
            return
    }

    public Ye(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            android.util.SparseIntArray r0 = p338q8.Ye.f71656h0
            r1 = 5
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r1, r2, r0)
            r1 = 4
            r1 = r0[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            r1 = 2
            r3 = r0[r1]
            r7 = r3
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r3 = 1
            r4 = r0[r3]
            r8 = r4
            com.apple.android.music.common.CustomImageView r8 = (com.apple.android.music.common.CustomImageView) r8
            r4 = 3
            r4 = r0[r4]
            r9 = r4
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r4 = r10
            r5 = r11
            r6 = r12
            r4.<init>(r5, r6, r7, r8, r9)
            r10 = -1
            r4.f71660g0 = r10
            android.view.View r10 = r4.f72836X
            android.widget.ImageView r10 = (android.widget.ImageView) r10
            r10.setTag(r2)
            android.view.View r10 = r4.f72839a0
            com.apple.android.music.common.CustomImageView r10 = (com.apple.android.music.common.CustomImageView) r10
            r10.setTag(r2)
            r10 = 0
            r10 = r0[r10]
            android.widget.LinearLayout r10 = (android.widget.LinearLayout) r10
            r4.f71657d0 = r10
            r10.setTag(r2)
            android.view.View r10 = r4.f72840b0
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r10.setTag(r2)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r10, r4)
            U8.b r10 = new U8.b
            r10.<init>(r4, r3)
            r4.f71658e0 = r10
            U8.b r10 = new U8.b
            r10.<init>(r4, r1)
            r4.f71659f0 = r10
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L37
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f71660g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71660g0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 190(0xbe, float:2.66E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f71660g0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f71660g0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f71660g0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f71660g0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L11
            r0 = 2
            if (r3 == r0) goto L7
            goto L1c
        L7:
            com.apple.android.music.common.R0 r3 = r1.f72837Y
            com.apple.android.music.model.CollectionItemView r1 = r1.f72841c0
            if (r3 == 0) goto L1c
            r3.b(r2, r1)
            return
        L11:
            com.apple.android.music.common.R0 r3 = r1.f72837Y
            int r0 = r1.f72838Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f72841c0
            if (r3 == 0) goto L1c
            r3.z(r0, r2, r1)
        L1c:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f72838Z = r6
            monitor-enter(r5)
            long r6 = r5.f71660g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71660g0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 95
            if (r1 != r6) goto L3b
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f72837Y = r7
            monitor-enter(r5)
            long r6 = r5.f71660g0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r6 = r6 | r2
            r5.f71660g0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L5a
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f72841c0 = r7
            monitor-enter(r5)
            long r6 = r5.f71660g0     // Catch: java.lang.Throwable -> L57
            r3 = 1
            long r6 = r6 | r3
            r5.f71660g0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r26 = this;
            r1 = r26
            monitor-enter(r26)
            long r2 = r1.f71660g0     // Catch: java.lang.Throwable -> L9b
            r4 = 0
            r1.f71660g0 = r4     // Catch: java.lang.Throwable -> L9b
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L9b
            com.apple.android.music.model.CollectionItemView r0 = r1.f72841c0
            r6 = 57
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 33
            r9 = 49
            r11 = 41
            r13 = 0
            r14 = 0
            if (r6 == 0) goto L44
            long r15 = r2 & r11
            int r6 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r6 == 0) goto L28
            if (r0 == 0) goto L28
            java.lang.String r6 = r0.getImageUrl()
            goto L29
        L28:
            r6 = r13
        L29:
            long r15 = r2 & r9
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L35
            if (r0 == 0) goto L35
            java.lang.String r13 = r0.getTitle()
        L35:
            long r15 = r2 & r7
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L41
            if (r0 == 0) goto L41
            float r14 = r0.getImageAspectRatio()
        L41:
            r17 = r6
            goto L46
        L44:
            r17 = r13
        L46:
            r15 = 32
            long r15 = r15 & r2
            int r0 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r0 == 0) goto L5d
            android.view.View r0 = r1.f72836X
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            U8.b r6 = r1.f71659f0
            r0.setOnClickListener(r6)
            android.widget.LinearLayout r0 = r1.f71657d0
            U8.b r6 = r1.f71658e0
            r0.setOnClickListener(r6)
        L5d:
            long r6 = r2 & r7
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 == 0) goto L6a
            android.view.View r0 = r1.f72839a0
            com.apple.android.music.common.CustomImageView r0 = (com.apple.android.music.common.CustomImageView) r0
            r0.setAspectRatio(r14)
        L6a:
            long r6 = r2 & r11
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 == 0) goto L8e
            androidx.databinding.f r0 = r1.f30570k
            r15 = r0
            q8.w0 r15 = (p338q8.InterfaceC6171w0) r15
            android.view.View r0 = r1.f72839a0
            r16 = r0
            com.apple.android.music.common.CustomImageView r16 = (com.apple.android.music.common.CustomImageView) r16
            j7.a r19 = p199j7.a.SPECIFIC_RECTANGLE
            r22 = 0
            r23 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r24 = 0
            r25 = 0
            p338q8.G0.m(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
        L8e:
            long r2 = r2 & r9
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L9a
            android.view.View r0 = r1.f72840b0
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            I2.e.a(r0, r13)
        L9a:
            return
        L9b:
            r0 = move-exception
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L9b
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71660g0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 32
            r2.f71660g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
