package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O6 extends p338q8.N6 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f70728f0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 207(0xcf, float:2.9E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70648e0 = r5
            monitor-enter(r4)
            long r5 = r4.f70728f0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f70728f0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 251(0xfb, float:3.52E-43)
            if (r1 != r5) goto L3f
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70646c0 = r5
            monitor-enter(r4)
            long r5 = r4.f70728f0     // Catch: java.lang.Throwable -> L3c
            r2 = 2
            long r5 = r5 | r2
            r4.f70728f0 = r5     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L3c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r5
        L3f:
            r1 = 217(0xd9, float:3.04E-43)
            if (r1 != r5) goto L5e
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70647d0 = r5
            monitor-enter(r4)
            long r5 = r4.f70728f0     // Catch: java.lang.Throwable -> L5b
            r2 = 4
            long r5 = r5 | r2
            r4.f70728f0 = r5     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5b
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L5b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L5b
            throw r5
        L5e:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L79
            java.lang.String r6 = (java.lang.String) r6
            r4.f70645b0 = r6
            monitor-enter(r4)
            long r5 = r4.f70728f0     // Catch: java.lang.Throwable -> L76
            r2 = 8
            long r5 = r5 | r2
            r4.f70728f0 = r5     // Catch: java.lang.Throwable -> L76
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L76
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L76:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L76
            throw r5
        L79:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r29 = this;
            r1 = r29
            monitor-enter(r29)
            long r2 = r1.f70728f0     // Catch: java.lang.Throwable -> L133
            r4 = 0
            r1.f70728f0 = r4     // Catch: java.lang.Throwable -> L133
            monitor-exit(r29)     // Catch: java.lang.Throwable -> L133
            boolean r0 = r1.f70648e0
            boolean r6 = r1.f70646c0
            boolean r7 = r1.f70647d0
            java.lang.String r8 = r1.f70645b0
            r9 = 17
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 0
            if (r11 == 0) goto L57
            if (r11 == 0) goto L28
            if (r0 == 0) goto L24
            r13 = 69632(0x11000, double:3.4403E-319)
        L22:
            long r2 = r2 | r13
            goto L28
        L24:
            r13 = 34816(0x8800, double:1.72014E-319)
            goto L22
        L28:
            r11 = 2131165698(0x7f070202, float:1.794562E38)
            r13 = 2131165700(0x7f070204, float:1.7945625E38)
            com.apple.android.music.common.views.CustomTextView r14 = r1.f70642Y
            android.content.res.Resources r14 = r14.getResources()
            if (r0 == 0) goto L3b
            float r14 = r14.getDimension(r13)
            goto L3f
        L3b:
            float r14 = r14.getDimension(r11)
        L3f:
            if (r0 == 0) goto L4c
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70644a0
            android.content.res.Resources r0 = r0.getResources()
            float r0 = r0.getDimension(r13)
            goto L59
        L4c:
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70644a0
            android.content.res.Resources r0 = r0.getResources()
            float r0 = r0.getDimension(r11)
            goto L59
        L57:
            r0 = r12
            r14 = r0
        L59:
            r15 = 18
            long r17 = r2 & r15
            int r11 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r13 = 8
            r17 = 0
            if (r11 == 0) goto L76
            if (r11 == 0) goto L71
            if (r6 == 0) goto L6e
            r18 = 64
        L6b:
            long r2 = r2 | r18
            goto L71
        L6e:
            r18 = 32
            goto L6b
        L71:
            if (r6 == 0) goto L74
            goto L76
        L74:
            r6 = r13
            goto L78
        L76:
            r6 = r17
        L78:
            r18 = 20
            long r20 = r2 & r18
            int r11 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r11 == 0) goto L91
            if (r11 == 0) goto L8c
            if (r7 == 0) goto L89
            r20 = 16384(0x4000, double:8.095E-320)
        L86:
            long r2 = r2 | r20
            goto L8c
        L89:
            r20 = 8192(0x2000, double:4.0474E-320)
            goto L86
        L8c:
            if (r7 == 0) goto L8f
            goto L91
        L8f:
            r7 = r13
            goto L93
        L91:
            r7 = r17
        L93:
            r20 = 24
            long r22 = r2 & r20
            int r11 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            r22 = 0
            if (r11 == 0) goto Ldf
            if (r8 != 0) goto La2
            r23 = 1
            goto La4
        La2:
            r23 = r17
        La4:
            boolean r24 = android.text.TextUtils.isEmpty(r8)
            r25 = r4
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70642Y
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132017741(0x7f14024d, float:1.9673769E38)
            r27 = r9
            java.lang.Object[] r9 = new java.lang.Object[]{r8}
            java.lang.String r4 = r4.getString(r5, r9)
            if (r11 == 0) goto Lc8
            if (r23 == 0) goto Lc5
            r9 = 1024(0x400, double:5.06E-321)
        Lc3:
            long r2 = r2 | r9
            goto Lc8
        Lc5:
            r9 = 512(0x200, double:2.53E-321)
            goto Lc3
        Lc8:
            long r9 = r2 & r20
            int r5 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r5 == 0) goto Ld7
            if (r24 == 0) goto Ld4
            r9 = 256(0x100, double:1.265E-321)
        Ld2:
            long r2 = r2 | r9
            goto Ld7
        Ld4:
            r9 = 128(0x80, double:6.3E-322)
            goto Ld2
        Ld7:
            if (r24 == 0) goto Lda
            goto Ldc
        Lda:
            r13 = r17
        Ldc:
            r17 = r23
            goto Le7
        Ldf:
            r25 = r4
            r27 = r9
            r13 = r17
            r4 = r22
        Le7:
            long r9 = r2 & r20
            int r5 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r5 == 0) goto Lf5
            if (r17 == 0) goto Lf1
            java.lang.String r8 = ""
        Lf1:
            android.text.Spanned r22 = android.text.Html.fromHtml(r8)
        Lf5:
            r8 = r22
            long r9 = r2 & r18
            int r9 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r9 == 0) goto L102
            android.view.View r9 = r1.f70641X
            r9.setVisibility(r7)
        L102:
            if (r5 == 0) goto L118
            int r5 = androidx.databinding.ViewDataBinding.f30553L
            r7 = 4
            if (r5 < r7) goto L10e
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70642Y
            r5.setContentDescription(r4)
        L10e:
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70642Y
            I2.e.a(r4, r8)
            androidx.constraintlayout.widget.ConstraintLayout r4 = r1.f70643Z
            r4.setVisibility(r13)
        L118:
            long r4 = r2 & r27
            int r4 = (r4 > r25 ? 1 : (r4 == r25 ? 0 : -1))
            if (r4 == 0) goto L128
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70642Y
            p338q8.G0.A(r4, r12, r14)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70644a0
            p338q8.G0.B(r4, r12, r0)
        L128:
            long r2 = r2 & r15
            int r0 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r0 == 0) goto L132
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70644a0
            r0.setVisibility(r6)
        L132:
            return
        L133:
            r0 = move-exception
            monitor-exit(r29)     // Catch: java.lang.Throwable -> L133
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70728f0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70728f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
