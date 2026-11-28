package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Td extends p338q8.AbstractC5852d2 implements U8.b.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.widget.LinearLayout f71196c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final U8.b f71197d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f71198e0;

    public Td(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r5, r6, r0, r1, r1)
            r2 = 2
            r2 = r0[r2]
            com.apple.android.music.common.CustomImageView r2 = (com.apple.android.music.common.CustomImageView) r2
            r3 = 3
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r4.<init>(r5, r6, r2, r3)
            r2 = -1
            r4.f71198e0 = r2
            r5 = 0
            r5 = r0[r5]
            android.widget.RelativeLayout r5 = (android.widget.RelativeLayout) r5
            r5.setTag(r1)
            r5 = 1
            r0 = r0[r5]
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r4.f71196c0 = r0
            r0.setTag(r1)
            com.apple.android.music.common.CustomImageView r0 = r4.f72107X
            r0.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r0 = r4.f72108Y
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r0, r4)
            U8.b r6 = new U8.b
            r6.<init>(r4, r5)
            r4.f71197d0 = r6
            r4.x()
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
            long r4 = r2.f71198e0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71198e0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f71198e0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f71198e0 = r4     // Catch: java.lang.Throwable -> L23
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
            com.apple.android.music.common.R0 r3 = r1.f72110a0
            int r0 = r1.f72111b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f72109Z
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 95
            if (r1 != r6) goto L1c
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f72110a0 = r7
            monitor-enter(r5)
            long r6 = r5.f71198e0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r6 = r6 | r2
            r5.f71198e0 = r6     // Catch: java.lang.Throwable -> L19
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L19:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            throw r6
        L1c:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L3b
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f72111b0 = r6
            monitor-enter(r5)
            long r6 = r5.f71198e0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r6 = r6 | r2
            r5.f71198e0 = r6     // Catch: java.lang.Throwable -> L38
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
            r5.f72109Z = r7
            monitor-enter(r5)
            long r6 = r5.f71198e0     // Catch: java.lang.Throwable -> L57
            r3 = 1
            long r6 = r6 | r3
            r5.f71198e0 = r6     // Catch: java.lang.Throwable -> L57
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
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f71198e0     // Catch: java.lang.Throwable -> L74
            r4 = 0
            r1.f71198e0 = r4     // Catch: java.lang.Throwable -> L74
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L74
            com.apple.android.music.model.CollectionItemView r0 = r1.f72109Z
            r6 = 25
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 17
            r9 = 0
            if (r6 == 0) goto L40
            long r10 = r2 & r7
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto L36
            if (r0 == 0) goto L23
            java.lang.String r10 = r0.getTitle()
            goto L24
        L23:
            r10 = r9
        L24:
            com.apple.android.music.common.views.CustomTextView r11 = r1.f72108Y
            android.content.res.Resources r11 = r11.getResources()
            r12 = 2132019823(0x7f140a6f, float:1.9677992E38)
            java.lang.Object[] r10 = new java.lang.Object[]{r10}
            java.lang.String r10 = r11.getString(r12, r10)
            goto L37
        L36:
            r10 = r9
        L37:
            if (r0 == 0) goto L3d
            java.lang.String r9 = r0.getImageUrl()
        L3d:
            r13 = r9
            r9 = r10
            goto L41
        L40:
            r13 = r9
        L41:
            r10 = 16
            long r10 = r10 & r2
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 == 0) goto L4f
            android.widget.LinearLayout r0 = r1.f71196c0
            U8.b r10 = r1.f71197d0
            r0.setOnClickListener(r10)
        L4f:
            if (r6 == 0) goto L69
            androidx.databinding.f r0 = r1.f30570k
            r11 = r0
            q8.w0 r11 = (p338q8.InterfaceC6171w0) r11
            com.apple.android.music.common.CustomImageView r12 = r1.f72107X
            r18 = 0
            r19 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r20 = 0
            r21 = 0
            p338q8.G0.m(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
        L69:
            long r2 = r2 & r7
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L73
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72108Y
            I2.e.a(r0, r9)
        L73:
            return
        L74:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L74
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71198e0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71198e0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
