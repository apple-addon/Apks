package p338q8;

/* JADX INFO: renamed from: q8.e5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5872e5 extends p338q8.AbstractC5855d5 {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72228p0 = null;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public long f72229o0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5872e5.f72228p0 = r0
            r1 = 2131361940(0x7f0a0094, float:1.8343647E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362404(0x7f0a0264, float:1.8344588E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131363474(0x7f0a0692, float:1.8346758E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363970(0x7f0a0882, float:1.8347764E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131362466(0x7f0a02a2, float:1.8344713E38)
            r2 = 11
            r0.put(r1, r2)
            r1 = 2131363621(0x7f0a0725, float:1.8347056E38)
            r2 = 12
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 318(0x13e, float:4.46E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.String r4 = (java.lang.String) r4
            r2.r0(r4)
            return r1
        Lb:
            r0 = 276(0x114, float:3.87E-43)
            if (r0 != r3) goto L15
            java.lang.String r4 = (java.lang.String) r4
            r2.p0(r4)
            return r1
        L15:
            r0 = 159(0x9f, float:2.23E-43)
            if (r0 != r3) goto L1c
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            return r1
        L1c:
            r0 = 317(0x13d, float:4.44E-43)
            if (r0 != r3) goto L26
            java.lang.String r4 = (java.lang.String) r4
            r2.q0(r4)
            return r1
        L26:
            r0 = 62
            if (r0 != r3) goto L30
            java.lang.String r4 = (java.lang.String) r4
            r2.o0(r4)
            return r1
        L30:
            r0 = 461(0x1cd, float:6.46E-43)
            if (r0 != r3) goto L3a
            java.lang.String r4 = (java.lang.String) r4
            r2.t0(r4)
            return r1
        L3a:
            r0 = 445(0x1bd, float:6.24E-43)
            if (r0 != r3) goto L44
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2.s0(r4)
            return r1
        L44:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r27 = this;
            r1 = r27
            monitor-enter(r27)
            long r2 = r1.f72229o0     // Catch: java.lang.Throwable -> L11f
            r4 = 0
            r1.f72229o0 = r4     // Catch: java.lang.Throwable -> L11f
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L11f
            java.lang.String r0 = r1.f72131j0
            java.lang.String r6 = r1.f72135n0
            java.lang.String r7 = r1.f72132k0
            java.lang.String r8 = r1.f72133l0
            java.lang.String r9 = r1.f72134m0
            java.lang.Integer r10 = r1.f72130i0
            r11 = 144(0x90, double:7.1E-322)
            long r13 = r2 & r11
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 8
            r15 = 1
            r16 = 0
            if (r13 == 0) goto L3a
            if (r8 != 0) goto L28
            r17 = r15
            goto L2a
        L28:
            r17 = r16
        L2a:
            if (r13 == 0) goto L36
            if (r17 == 0) goto L33
            r18 = 512(0x200, double:2.53E-321)
        L30:
            long r2 = r2 | r18
            goto L36
        L33:
            r18 = 256(0x100, double:1.265E-321)
            goto L30
        L36:
            if (r17 == 0) goto L3a
            r13 = r14
            goto L3c
        L3a:
            r13 = r16
        L3c:
            r17 = 160(0xa0, double:7.9E-322)
            long r19 = r2 & r17
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r19 == 0) goto L65
            if (r9 != 0) goto L49
            r20 = r15
            goto L4b
        L49:
            r20 = r16
        L4b:
            if (r19 == 0) goto L57
            if (r20 == 0) goto L54
            r21 = 2048(0x800, double:1.012E-320)
        L51:
            long r2 = r2 | r21
            goto L57
        L54:
            r21 = 1024(0x400, double:5.06E-321)
            goto L51
        L57:
            if (r20 == 0) goto L5c
            r19 = r14
            goto L5e
        L5c:
            r19 = r16
        L5e:
            r25 = r4
            r4 = r19
            r19 = r25
            goto L69
        L65:
            r19 = r4
            r4 = r16
        L69:
            r21 = 192(0xc0, double:9.5E-322)
            long r23 = r2 & r21
            int r5 = (r23 > r19 ? 1 : (r23 == r19 ? 0 : -1))
            if (r5 == 0) goto L8c
            int r10 = androidx.databinding.ViewDataBinding.e0(r10)
            if (r10 != 0) goto L78
            goto L7a
        L78:
            r15 = r16
        L7a:
            if (r5 == 0) goto L86
            if (r15 == 0) goto L83
            r23 = 8192(0x2000, double:4.0474E-320)
        L80:
            long r2 = r2 | r23
            goto L86
        L83:
            r23 = 4096(0x1000, double:2.0237E-320)
            goto L80
        L86:
            if (r15 == 0) goto L89
            goto L8f
        L89:
            r14 = r16
            goto L8f
        L8c:
            r10 = r16
            r14 = r10
        L8f:
            r15 = 128(0x80, double:6.3E-322)
            long r15 = r15 & r2
            int r5 = (r15 > r19 ? 1 : (r15 == r19 ? 0 : -1))
            if (r5 == 0) goto Lb6
            com.apple.android.music.common.views.CustomTextButton r5 = r1.f72122a0
            android.content.res.Resources r15 = r5.getResources()
            r23 = r11
            r11 = 2131165673(0x7f0701e9, float:1.794557E38)
            float r12 = r15.getDimension(r11)
            p338q8.I8.z(r5, r12)
            com.apple.android.music.common.views.CustomTextButton r5 = r1.f72122a0
            android.content.res.Resources r12 = r5.getResources()
            float r11 = r12.getDimension(r11)
            p338q8.I8.y(r5, r11)
            goto Lb8
        Lb6:
            r23 = r11
        Lb8:
            long r11 = r2 & r23
            int r5 = (r11 > r19 ? 1 : (r11 == r19 ? 0 : -1))
            if (r5 == 0) goto Lc8
            com.apple.android.music.common.views.CustomTextButton r5 = r1.f72122a0
            r5.setVisibility(r13)
            com.apple.android.music.common.views.CustomTextButton r5 = r1.f72122a0
            I2.e.a(r5, r8)
        Lc8:
            r11 = 130(0x82, double:6.4E-322)
            long r11 = r11 & r2
            int r5 = (r11 > r19 ? 1 : (r11 == r19 ? 0 : -1))
            if (r5 == 0) goto Ld4
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72124c0
            I2.e.a(r5, r6)
        Ld4:
            r5 = 136(0x88, double:6.7E-322)
            long r5 = r5 & r2
            int r5 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r5 == 0) goto Le0
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72126e0
            I2.e.a(r5, r7)
        Le0:
            r5 = 129(0x81, double:6.37E-322)
            long r5 = r5 & r2
            int r5 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r5 == 0) goto Lec
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72127f0
            I2.e.a(r5, r0)
        Lec:
            long r5 = r2 & r21
            int r0 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r0 == 0) goto Lfc
            android.widget.ImageView r0 = r1.f72128g0
            r0.setVisibility(r14)
            android.widget.ImageView r0 = r1.f72128g0
            r0.setImageResource(r10)
        Lfc:
            long r2 = r2 & r17
            int r0 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r0 == 0) goto L10c
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72129h0
            I2.e.a(r0, r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72129h0
            r0.setVisibility(r4)
        L10c:
            androidx.databinding.p r0 = r1.f72123b0
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            if (r0 == 0) goto L115
            r0.m()
        L115:
            androidx.databinding.p r0 = r1.f72125d0
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            if (r0 == 0) goto L11e
            r0.m()
        L11e:
            return
        L11f:
            r0 = move-exception
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L11f
            throw r0
    }

    @Override // p338q8.AbstractC5855d5
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f72133l0 = r5
            monitor-enter(r4)
            long r0 = r4.f72229o0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f72229o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 62
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5855d5
    public final void p0(java.lang.String r5) {
            r4 = this;
            r4.f72135n0 = r5
            monitor-enter(r4)
            long r0 = r4.f72229o0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72229o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 276(0x114, float:3.87E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5855d5
    public final void q0(java.lang.String r5) {
            r4 = this;
            r4.f72132k0 = r5
            monitor-enter(r4)
            long r0 = r4.f72229o0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72229o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 317(0x13d, float:4.44E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5855d5
    public final void r0(java.lang.String r5) {
            r4 = this;
            r4.f72131j0 = r5
            monitor-enter(r4)
            long r0 = r4.f72229o0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f72229o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 318(0x13e, float:4.46E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5855d5
    public final void s0(java.lang.Integer r5) {
            r4 = this;
            r4.f72130i0 = r5
            monitor-enter(r4)
            long r0 = r4.f72229o0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f72229o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 445(0x1bd, float:6.24E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5855d5
    public final void t0(java.lang.String r5) {
            r4 = this;
            r4.f72134m0 = r5
            monitor-enter(r4)
            long r0 = r4.f72229o0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f72229o0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 461(0x1cd, float:6.46E-43)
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
            long r0 = r4.f72229o0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 128(0x80, double:6.3E-322)
            r2.f72229o0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
