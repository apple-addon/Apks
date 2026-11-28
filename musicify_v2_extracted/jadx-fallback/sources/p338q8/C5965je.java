package p338q8;

/* JADX INFO: renamed from: q8.je, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5965je extends p338q8.AbstractC5949ie {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72740g0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 353(0x161, float:4.95E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
            r2.o0(r4)
            return r1
        Lb:
            r0 = 354(0x162, float:4.96E-43)
            if (r0 != r3) goto L15
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
            r2.p0(r4)
            return r1
        L15:
            r0 = 356(0x164, float:4.99E-43)
            if (r0 != r3) goto L23
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.r0(r3)
            return r1
        L23:
            r0 = 355(0x163, float:4.97E-43)
            if (r0 != r3) goto L2d
            java.lang.String r4 = (java.lang.String) r4
            r2.q0(r4)
            return r1
        L2d:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r28 = this;
            r1 = r28
            monitor-enter(r28)
            long r2 = r1.f72740g0     // Catch: java.lang.Throwable -> L173
            r4 = 0
            r1.f72740g0 = r4     // Catch: java.lang.Throwable -> L173
            monitor-exit(r28)     // Catch: java.lang.Throwable -> L173
            android.graphics.drawable.Drawable r0 = r1.f72659e0
            android.graphics.drawable.Drawable r6 = r1.f72660f0
            int r7 = r1.f72658d0
            java.lang.String r8 = r1.f72657c0
            r9 = 17
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 0
            r13 = 1
            r14 = 0
            if (r11 == 0) goto L50
            if (r0 != 0) goto L21
            r15 = r13
            goto L22
        L21:
            r15 = r14
        L22:
            if (r11 == 0) goto L2e
            if (r15 == 0) goto L2b
            r16 = 320(0x140, double:1.58E-321)
        L28:
            long r2 = r2 | r16
            goto L2e
        L2b:
            r16 = 160(0xa0, double:7.9E-322)
            goto L28
        L2e:
            if (r15 == 0) goto L40
            com.apple.android.music.common.views.CustomTextView r11 = r1.f72655a0
            android.content.res.Resources r11 = r11.getResources()
            r16 = r4
            r4 = 2131166212(0x7f070404, float:1.7946663E38)
            float r4 = r11.getDimension(r4)
            goto L54
        L40:
            r16 = r4
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72655a0
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2131165496(0x7f070138, float:1.794521E38)
            float r4 = r4.getDimension(r5)
            goto L54
        L50:
            r16 = r4
            r4 = r12
            r15 = r14
        L54:
            r18 = 18
            long r20 = r2 & r18
            int r5 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r5 == 0) goto L6f
            if (r6 != 0) goto L60
            r11 = r13
            goto L61
        L60:
            r11 = r14
        L61:
            if (r5 == 0) goto L70
            if (r11 == 0) goto L6b
            r20 = 327680(0x50000, double:1.618954E-318)
        L68:
            long r2 = r2 | r20
            goto L70
        L6b:
            r20 = 163840(0x28000, double:8.09477E-319)
            goto L68
        L6f:
            r11 = r14
        L70:
            r20 = 20
            long r22 = r2 & r20
            int r5 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
            r22 = 8
            if (r5 == 0) goto Lc2
            if (r7 <= r13) goto L81
            r23 = r13
        L7e:
            r24 = r9
            goto L84
        L81:
            r23 = r14
            goto L7e
        L84:
            r9 = 2
            if (r7 <= r9) goto L89
            r7 = r13
            goto L8a
        L89:
            r7 = r14
        L8a:
            if (r5 == 0) goto L97
            if (r23 == 0) goto L93
            r9 = 1049600(0x100400, double:5.185713E-318)
        L91:
            long r2 = r2 | r9
            goto L97
        L93:
            r9 = 524800(0x80200, double:2.592857E-318)
            goto L91
        L97:
            long r9 = r2 & r20
            int r5 = (r9 > r16 ? 1 : (r9 == r16 ? 0 : -1))
            if (r5 == 0) goto La6
            if (r7 == 0) goto La3
            r9 = 16384(0x4000, double:8.095E-320)
        La1:
            long r2 = r2 | r9
            goto La6
        La3:
            r9 = 8192(0x2000, double:4.0474E-320)
            goto La1
        La6:
            if (r23 == 0) goto Laa
            r5 = r14
            goto Lac
        Laa:
            r5 = r22
        Lac:
            if (r23 == 0) goto Lbb
            android.widget.ImageView r9 = r1.f72652X
            android.content.res.Resources r9 = r9.getResources()
            r10 = 2131166567(0x7f070567, float:1.7947383E38)
            float r12 = r9.getDimension(r10)
        Lbb:
            if (r7 == 0) goto Lbf
            r7 = r14
            goto Lc6
        Lbf:
            r7 = r22
            goto Lc6
        Lc2:
            r24 = r9
            r5 = r14
            r7 = r5
        Lc6:
            r9 = 24
            long r26 = r2 & r9
            int r23 = (r26 > r16 ? 1 : (r26 == r16 ? 0 : -1))
            if (r23 == 0) goto Le6
            if (r8 != 0) goto Ld1
            goto Ld2
        Ld1:
            r13 = r14
        Ld2:
            if (r23 == 0) goto Lde
            if (r13 == 0) goto Ldb
            r26 = 4096(0x1000, double:2.0237E-320)
        Ld8:
            long r2 = r2 | r26
            goto Lde
        Ldb:
            r26 = 2048(0x800, double:1.012E-320)
            goto Ld8
        Lde:
            if (r13 == 0) goto Le1
            goto Le3
        Le1:
            r22 = r14
        Le3:
            r13 = r22
            goto Le7
        Le6:
            r13 = r14
        Le7:
            long r22 = r2 & r24
            int r22 = (r22 > r16 ? 1 : (r22 == r16 ? 0 : -1))
            r23 = 0
            if (r22 == 0) goto Lff
            if (r15 == 0) goto L101
            android.widget.ImageView r0 = r1.f72652X
            android.content.Context r0 = r0.getContext()
            r15 = 2131232740(0x7f0807e4, float:1.8081598E38)
            android.graphics.drawable.Drawable r0 = Bj.a.f(r0, r15)
            goto L101
        Lff:
            r0 = r23
        L101:
            long r18 = r2 & r18
            int r15 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            r18 = r9
            if (r15 == 0) goto L12d
            r9 = 2131232619(0x7f08076b, float:1.8081352E38)
            if (r11 == 0) goto L11b
            android.widget.ImageView r10 = r1.f72653Y
            android.content.Context r10 = r10.getContext()
            android.graphics.drawable.Drawable r10 = Bj.a.f(r10, r9)
            r23 = r10
            goto L11d
        L11b:
            r23 = r6
        L11d:
            if (r11 == 0) goto L129
            android.widget.ImageView r6 = r1.f72654Z
            android.content.Context r6 = r6.getContext()
            android.graphics.drawable.Drawable r6 = Bj.a.f(r6, r9)
        L129:
            r9 = r6
            r6 = r23
            goto L130
        L12d:
            r6 = r23
            r9 = r6
        L130:
            long r10 = r2 & r20
            int r10 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r10 == 0) goto L145
            android.widget.ImageView r10 = r1.f72652X
            p338q8.I8.z(r10, r12)
            android.widget.ImageView r10 = r1.f72653Y
            r10.setVisibility(r7)
            android.widget.ImageView r7 = r1.f72654Z
            r7.setVisibility(r5)
        L145:
            if (r22 == 0) goto L151
            android.widget.ImageView r5 = r1.f72652X
            r5.setImageDrawable(r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72655a0
            r0.setTextSize(r14, r4)
        L151:
            long r2 = r2 & r18
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L166
            android.widget.ImageView r0 = r1.f72652X
            r0.setVisibility(r13)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72655a0
            I2.e.a(r0, r8)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72655a0
            r0.setVisibility(r13)
        L166:
            if (r15 == 0) goto L172
            android.widget.ImageView r0 = r1.f72653Y
            r0.setImageDrawable(r6)
            android.widget.ImageView r0 = r1.f72654Z
            r0.setImageDrawable(r9)
        L172:
            return
        L173:
            r0 = move-exception
            monitor-exit(r28)     // Catch: java.lang.Throwable -> L173
            throw r0
    }

    @Override // p338q8.AbstractC5949ie
    public final void o0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f72659e0 = r5
            monitor-enter(r4)
            long r0 = r4.f72740g0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f72740g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 353(0x161, float:4.95E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5949ie
    public final void p0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f72660f0 = r5
            monitor-enter(r4)
            long r0 = r4.f72740g0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72740g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 354(0x162, float:4.96E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5949ie
    public final void q0(java.lang.String r5) {
            r4 = this;
            r4.f72657c0 = r5
            monitor-enter(r4)
            long r0 = r4.f72740g0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72740g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 355(0x163, float:4.97E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5949ie
    public final void r0(int r5) {
            r4 = this;
            r4.f72658d0 = r5
            monitor-enter(r4)
            long r0 = r4.f72740g0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f72740g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 356(0x164, float:4.99E-43)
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
            long r0 = r4.f72740g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72740g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
