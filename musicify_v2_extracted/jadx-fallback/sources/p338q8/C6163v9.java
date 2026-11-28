package p338q8;

/* JADX INFO: renamed from: q8.v9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6163v9 extends p338q8.AbstractC6146u9 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73702d0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 99
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r2.o0(r4)
            return r1
        Lb:
            r0 = 111(0x6f, float:1.56E-43)
            if (r0 != r3) goto L15
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
            r2.q0(r4)
            return r1
        L15:
            r0 = 110(0x6e, float:1.54E-43)
            if (r0 != r3) goto L1f
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r2.p0(r4)
            return r1
        L1f:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r23 = this;
            r1 = r23
            monitor-enter(r23)
            long r2 = r1.f73702d0     // Catch: java.lang.Throwable -> Leb
            r4 = 0
            r1.f73702d0 = r4     // Catch: java.lang.Throwable -> Leb
            monitor-exit(r23)     // Catch: java.lang.Throwable -> Leb
            java.lang.CharSequence r0 = r1.f73635a0
            android.graphics.drawable.Drawable r6 = r1.f73637c0
            java.lang.CharSequence r7 = r1.f73636b0
            r8 = 9
            long r10 = r2 & r8
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 8
            r12 = 0
            r13 = 0
            if (r10 == 0) goto L39
            boolean r14 = android.text.TextUtils.isEmpty(r0)
            com.apple.android.music.common.views.CustomTextView r15 = r1.f73634Z
            v2.b$a r15 = B2.f.a(r15)
            v2.b$b r0 = p430v2.b.a(r0, r15)
            if (r10 == 0) goto L35
            if (r14 == 0) goto L32
            r15 = 32
        L30:
            long r2 = r2 | r15
            goto L35
        L32:
            r15 = 16
            goto L30
        L35:
            if (r14 == 0) goto L3a
            r10 = r11
            goto L3b
        L39:
            r0 = r12
        L3a:
            r10 = r13
        L3b:
            r14 = 14
            long r16 = r2 & r14
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r17 = 1024(0x400, double:5.06E-321)
            r19 = 12
            if (r16 == 0) goto L86
            boolean r16 = android.text.TextUtils.isEmpty(r7)
            long r21 = r2 & r19
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r21 == 0) goto L5b
            if (r16 == 0) goto L58
            r21 = 512(0x200, double:2.53E-321)
        L55:
            long r2 = r2 | r21
            goto L5b
        L58:
            r21 = 256(0x100, double:1.265E-321)
            goto L55
        L5b:
            long r21 = r2 & r14
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r21 == 0) goto L6a
            if (r16 == 0) goto L68
            r21 = 2048(0x800, double:1.012E-320)
            long r2 = r2 | r21
            goto L6a
        L68:
            long r2 = r2 | r17
        L6a:
            long r21 = r2 & r19
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r21 == 0) goto L75
            if (r16 == 0) goto L75
            r22 = r11
            goto L77
        L75:
            r22 = r13
        L77:
            if (r21 == 0) goto L83
            com.apple.android.music.common.views.CustomTextView r12 = r1.f73633Y
            v2.b$a r12 = B2.f.a(r12)
            v2.b$b r12 = p430v2.b.a(r7, r12)
        L83:
            r7 = r22
            goto L89
        L86:
            r7 = r13
            r16 = r7
        L89:
            long r17 = r2 & r17
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r18 = 1
            if (r17 == 0) goto L96
            if (r6 != 0) goto L96
            r17 = r18
            goto L98
        L96:
            r17 = r13
        L98:
            long r21 = r2 & r14
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r21 == 0) goto Lb4
            if (r16 == 0) goto La1
            goto La3
        La1:
            r18 = r17
        La3:
            if (r21 == 0) goto Laf
            if (r18 == 0) goto Lac
            r16 = 128(0x80, double:6.3E-322)
        La9:
            long r2 = r2 | r16
            goto Laf
        Lac:
            r16 = 64
            goto La9
        Laf:
            if (r18 == 0) goto Lb2
            goto Lb3
        Lb2:
            r11 = r13
        Lb3:
            r13 = r11
        Lb4:
            r16 = 10
            long r16 = r2 & r16
            int r11 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r11 == 0) goto Lc1
            android.widget.ImageView r11 = r1.f73632X
            r11.setImageDrawable(r6)
        Lc1:
            long r14 = r14 & r2
            int r6 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r6 == 0) goto Lcb
            android.widget.ImageView r6 = r1.f73632X
            r6.setVisibility(r13)
        Lcb:
            long r13 = r2 & r19
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r6 == 0) goto Ldb
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73633Y
            r6.setVisibility(r7)
            com.apple.android.music.common.views.CustomTextView r6 = r1.f73633Y
            r6.setTextFuture(r12)
        Ldb:
            long r2 = r2 & r8
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto Lea
            com.apple.android.music.common.views.CustomTextView r2 = r1.f73634Z
            r2.setVisibility(r10)
            com.apple.android.music.common.views.CustomTextView r1 = r1.f73634Z
            r1.setTextFuture(r0)
        Lea:
            return
        Leb:
            r0 = move-exception
            monitor-exit(r23)     // Catch: java.lang.Throwable -> Leb
            throw r0
    }

    @Override // p338q8.AbstractC6146u9
    public final void o0(java.lang.CharSequence r5) {
            r4 = this;
            r4.f73635a0 = r5
            monitor-enter(r4)
            long r0 = r4.f73702d0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f73702d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 99
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6146u9
    public final void p0(java.lang.CharSequence r5) {
            r4 = this;
            r4.f73636b0 = r5
            monitor-enter(r4)
            long r0 = r4.f73702d0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f73702d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 110(0x6e, float:1.54E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6146u9
    public final void q0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f73637c0 = r5
            monitor-enter(r4)
            long r0 = r4.f73702d0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73702d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 111(0x6f, float:1.56E-43)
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
            long r0 = r4.f73702d0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 8
            r2.f73702d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
