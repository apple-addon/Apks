package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K8 extends p338q8.J8 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f70345g0;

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
            r1 = 408(0x198, float:5.72E-43)
            if (r1 != r5) goto L1c
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70279f0 = r6
            monitor-enter(r4)
            long r5 = r4.f70345g0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f70345g0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 38
            if (r1 != r5) goto L37
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70277d0 = r6
            monitor-enter(r4)
            long r5 = r4.f70345g0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f70345g0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 431(0x1af, float:6.04E-43)
            if (r1 != r5) goto L52
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70276c0 = r6
            monitor-enter(r4)
            long r5 = r4.f70345g0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f70345g0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r1 = 265(0x109, float:3.71E-43)
            if (r1 != r5) goto L71
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70278e0 = r5
            monitor-enter(r4)
            long r5 = r4.f70345g0     // Catch: java.lang.Throwable -> L6e
            r2 = 8
            long r5 = r5 | r2
            r4.f70345g0 = r5     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            throw r5
        L71:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L8c
            java.lang.String r6 = (java.lang.String) r6
            r4.f70275b0 = r6
            monitor-enter(r4)
            long r5 = r4.f70345g0     // Catch: java.lang.Throwable -> L89
            r2 = 16
            long r5 = r5 | r2
            r4.f70345g0 = r5     // Catch: java.lang.Throwable -> L89
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L89
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L89:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L89
            throw r5
        L8c:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r27 = this;
            r1 = r27
            monitor-enter(r27)
            long r2 = r1.f70345g0     // Catch: java.lang.Throwable -> L143
            r4 = 0
            r1.f70345g0 = r4     // Catch: java.lang.Throwable -> L143
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L143
            java.lang.Integer r0 = r1.f70279f0
            java.lang.Integer r6 = r1.f70277d0
            java.lang.Integer r7 = r1.f70276c0
            boolean r8 = r1.f70278e0
            java.lang.String r9 = r1.f70275b0
            r10 = 33
            long r12 = r2 & r10
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 4
            r14 = 1
            r15 = 0
            if (r12 == 0) goto L79
            int r16 = androidx.databinding.ViewDataBinding.e0(r0)
            if (r0 == 0) goto L27
            r0 = r14
            goto L28
        L27:
            r0 = r15
        L28:
            if (r12 == 0) goto L34
            if (r0 == 0) goto L31
            r17 = 512(0x200, double:2.53E-321)
        L2e:
            long r2 = r2 | r17
            goto L34
        L31:
            r17 = 256(0x100, double:1.265E-321)
            goto L2e
        L34:
            if (r16 != 0) goto L38
            r12 = r14
            goto L39
        L38:
            r12 = r15
        L39:
            if (r0 == 0) goto L3d
            r0 = r15
            goto L3e
        L3d:
            r0 = r13
        L3e:
            long r16 = r2 & r10
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r16 == 0) goto L4f
            if (r12 == 0) goto L4c
            r16 = 32896(0x8080, double:1.6253E-319)
        L49:
            long r2 = r2 | r16
            goto L4f
        L4c:
            r16 = 16448(0x4040, double:8.1264E-320)
            goto L49
        L4f:
            r16 = r4
            com.apple.android.music.common.views.TintableImageView r4 = r1.f70274a0
            android.content.Context r4 = r4.getContext()
            if (r12 == 0) goto L61
            r5 = 2131231947(0x7f0804cb, float:1.807999E38)
        L5c:
            android.graphics.drawable.Drawable r4 = Bj.a.f(r4, r5)
            goto L65
        L61:
            r5 = 2131231946(0x7f0804ca, float:1.8079987E38)
            goto L5c
        L65:
            com.apple.android.music.common.views.TintableImageView r5 = r1.f70274a0
            android.content.res.Resources r5 = r5.getResources()
            if (r12 == 0) goto L75
            r12 = 2132017736(0x7f140248, float:1.9673759E38)
        L70:
            java.lang.String r5 = r5.getString(r12)
            goto L7e
        L75:
            r12 = 2132017737(0x7f140249, float:1.967376E38)
            goto L70
        L79:
            r16 = r4
            r4 = 0
            r5 = r4
            r0 = r15
        L7e:
            r18 = 34
            long r20 = r2 & r18
            int r12 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r12 == 0) goto L9f
            int r6 = androidx.databinding.ViewDataBinding.e0(r6)
            if (r6 != 0) goto L8f
            r20 = r14
            goto L91
        L8f:
            r20 = r15
        L91:
            if (r12 == 0) goto La2
            if (r20 == 0) goto L9b
            r21 = 131072(0x20000, double:6.4758E-319)
        L98:
            long r2 = r2 | r21
            goto La2
        L9b:
            r21 = 65536(0x10000, double:3.2379E-319)
            goto L98
        L9f:
            r6 = r15
            r20 = r6
        La2:
            r21 = 36
            long r23 = r2 & r21
            int r12 = (r23 > r16 ? 1 : (r23 == r16 ? 0 : -1))
            if (r12 == 0) goto Lbe
            int r7 = androidx.databinding.ViewDataBinding.e0(r7)
            if (r7 != 0) goto Lb1
            goto Lb2
        Lb1:
            r14 = r15
        Lb2:
            if (r12 == 0) goto Lc0
            if (r14 == 0) goto Lbb
            r23 = 2048(0x800, double:1.012E-320)
        Lb8:
            long r2 = r2 | r23
            goto Lc0
        Lbb:
            r23 = 1024(0x400, double:5.06E-321)
            goto Lb8
        Lbe:
            r7 = r15
            r14 = r7
        Lc0:
            r23 = 40
            long r25 = r2 & r23
            int r12 = (r25 > r16 ? 1 : (r25 == r16 ? 0 : -1))
            if (r12 == 0) goto Ld9
            if (r12 == 0) goto Ld4
            if (r8 == 0) goto Ld1
            r25 = 8192(0x2000, double:4.0474E-320)
        Lce:
            long r2 = r2 | r25
            goto Ld4
        Ld1:
            r25 = 4096(0x1000, double:2.0237E-320)
            goto Lce
        Ld4:
            if (r8 == 0) goto Ld7
            goto Ld9
        Ld7:
            r8 = r13
            goto Lda
        Ld9:
            r8 = r15
        Lda:
            r25 = 48
            long r25 = r2 & r25
            int r12 = (r25 > r16 ? 1 : (r25 == r16 ? 0 : -1))
            long r21 = r2 & r21
            int r21 = (r21 > r16 ? 1 : (r21 == r16 ? 0 : -1))
            if (r21 == 0) goto Lf2
            if (r14 == 0) goto Lf3
            com.apple.android.music.common.views.CustomTextView r7 = r1.f70273Z
            r14 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r7 = androidx.databinding.ViewDataBinding.p(r7, r14)
            goto Lf3
        Lf2:
            r7 = r15
        Lf3:
            long r18 = r2 & r18
            int r14 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r14 == 0) goto L105
            if (r20 == 0) goto L104
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70273Z
            r15 = 2131099698(0x7f060032, float:1.7811757E38)
            int r6 = androidx.databinding.ViewDataBinding.p(r6, r15)
        L104:
            r15 = r6
        L105:
            long r18 = r2 & r23
            int r6 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r6 == 0) goto L110
            com.apple.android.music.common.views.TintableImageView r6 = r1.f70271X
            r6.setVisibility(r8)
        L110:
            if (r21 == 0) goto L117
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70273Z
            r6.setTextColor(r7)
        L117:
            if (r12 == 0) goto L11e
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70273Z
            I2.e.a(r6, r9)
        L11e:
            if (r14 == 0) goto L12a
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70273Z
            android.graphics.drawable.ColorDrawable r7 = new android.graphics.drawable.ColorDrawable
            r7.<init>(r15)
            r6.setBackground(r7)
        L12a:
            long r2 = r2 & r10
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L142
            com.apple.android.music.common.views.TintableImageView r2 = r1.f70274a0
            r2.setVisibility(r0)
            com.apple.android.music.common.views.TintableImageView r0 = r1.f70274a0
            r0.setImageDrawable(r4)
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            if (r0 < r13) goto L142
            com.apple.android.music.common.views.TintableImageView r0 = r1.f70274a0
            r0.setContentDescription(r5)
        L142:
            return
        L143:
            r0 = move-exception
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L143
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70345g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70345g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
