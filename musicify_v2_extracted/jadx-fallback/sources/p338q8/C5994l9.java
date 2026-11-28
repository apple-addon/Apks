package p338q8;

/* JADX INFO: renamed from: q8.l9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5994l9 extends p338q8.AbstractC5977k9 {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72876g0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 178(0xb2, float:2.5E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.p0(r4)
            return r1
        Lb:
            r0 = 177(0xb1, float:2.48E-43)
            if (r0 != r3) goto L15
            java.lang.Float r4 = (java.lang.Float) r4
            r2.o0(r4)
            return r1
        L15:
            r0 = 313(0x139, float:4.39E-43)
            if (r0 != r3) goto L1f
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.r0(r4)
            return r1
        L1f:
            r0 = 304(0x130, float:4.26E-43)
            if (r0 != r3) goto L29
            java.lang.Float r4 = (java.lang.Float) r4
            r2.q0(r4)
            return r1
        L29:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r28 = this;
            r1 = r28
            monitor-enter(r28)
            long r2 = r1.f72876g0     // Catch: java.lang.Throwable -> L130
            r4 = 0
            r1.f72876g0 = r4     // Catch: java.lang.Throwable -> L130
            monitor-exit(r28)     // Catch: java.lang.Throwable -> L130
            java.lang.Boolean r0 = r1.f72802c0
            java.lang.Float r6 = r1.f72803d0
            java.lang.Boolean r7 = r1.f72801b0
            java.lang.Float r8 = r1.f72804e0
            r9 = 31
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r10 = 27
            r12 = 64
            r14 = 21
            r16 = 0
            r17 = 32
            if (r9 == 0) goto L43
            boolean r0 = androidx.databinding.ViewDataBinding.f0(r0)
            long r19 = r2 & r14
            int r9 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r9 == 0) goto L33
            if (r0 == 0) goto L31
            long r2 = r2 | r12
            goto L33
        L31:
            long r2 = r2 | r17
        L33:
            long r19 = r2 & r10
            int r9 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r9 == 0) goto L45
            if (r0 == 0) goto L40
            r19 = 1024(0x400, double:5.06E-321)
        L3d:
            long r2 = r2 | r19
            goto L45
        L40:
            r19 = 512(0x200, double:2.53E-321)
            goto L3d
        L43:
            r0 = r16
        L45:
            r19 = 16
            long r21 = r2 & r19
            int r9 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            r21 = r4
            r4 = 2131166500(0x7f070524, float:1.7947247E38)
            r5 = 0
            if (r9 == 0) goto L64
            android.view.View r9 = r1.f30564d
            android.content.Context r9 = r9.getContext()
            android.content.res.Resources r9 = r9.getResources()
            java.lang.ThreadLocal<android.util.TypedValue> r23 = p253m2.g.f65057a
            float r9 = r9.getFloat(r4)
            goto L65
        L64:
            r9 = r5
        L65:
            long r23 = r2 & r17
            int r23 = (r23 > r21 ? 1 : (r23 == r21 ? 0 : -1))
            r24 = 128(0x80, double:6.3E-322)
            r26 = 256(0x100, double:1.265E-321)
            if (r23 == 0) goto L7c
            boolean r16 = androidx.databinding.ViewDataBinding.f0(r7)
            if (r23 == 0) goto L7c
            if (r16 == 0) goto L7a
            long r2 = r2 | r26
            goto L7c
        L7a:
            long r2 = r2 | r24
        L7c:
            long r12 = r12 & r2
            int r7 = (r12 > r21 ? 1 : (r12 == r21 ? 0 : -1))
            if (r7 == 0) goto L95
            android.view.View r7 = r1.f30564d
            android.content.Context r7 = r7.getContext()
            android.content.res.Resources r7 = r7.getResources()
            java.lang.ThreadLocal<android.util.TypedValue> r12 = p253m2.g.f65057a
            r12 = 2131166497(0x7f070521, float:1.7947241E38)
            float r7 = r7.getFloat(r12)
            goto L96
        L95:
            r7 = r5
        L96:
            long r10 = r10 & r2
            int r10 = (r10 > r21 ? 1 : (r10 == r21 ? 0 : -1))
            if (r10 == 0) goto La4
            if (r0 == 0) goto L9e
            goto L9f
        L9e:
            r6 = r8
        L9f:
            float r6 = androidx.databinding.ViewDataBinding.c0(r6)
            goto La5
        La4:
            r6 = r5
        La5:
            r11 = 384(0x180, double:1.897E-321)
            long r11 = r11 & r2
            int r8 = (r11 > r21 ? 1 : (r11 == r21 ? 0 : -1))
            if (r8 == 0) goto Ld2
            android.view.View r8 = r1.f30564d
            android.content.Context r8 = r8.getContext()
            android.content.res.Resources r8 = r8.getResources()
            long r11 = r2 & r24
            int r11 = (r11 > r21 ? 1 : (r11 == r21 ? 0 : -1))
            if (r11 == 0) goto Lc2
            java.lang.ThreadLocal<android.util.TypedValue> r9 = p253m2.g.f65057a
            float r9 = r8.getFloat(r4)
        Lc2:
            long r11 = r2 & r26
            int r4 = (r11 > r21 ? 1 : (r11 == r21 ? 0 : -1))
            if (r4 == 0) goto Ld2
            java.lang.ThreadLocal<android.util.TypedValue> r4 = p253m2.g.f65057a
            r4 = 2131166499(0x7f070523, float:1.7947245E38)
            float r4 = r8.getFloat(r4)
            goto Ld3
        Ld2:
            r4 = r5
        Ld3:
            long r11 = r2 & r17
            int r8 = (r11 > r21 ? 1 : (r11 == r21 ? 0 : -1))
            if (r8 == 0) goto Lde
            if (r16 == 0) goto Ldc
            goto Ldf
        Ldc:
            r4 = r9
            goto Ldf
        Lde:
            r4 = r5
        Ldf:
            long r11 = r2 & r14
            int r8 = (r11 > r21 ? 1 : (r11 == r21 ? 0 : -1))
            if (r8 == 0) goto Lea
            if (r0 == 0) goto Le9
            r5 = r7
            goto Lea
        Le9:
            r5 = r4
        Lea:
            r0 = 11
            if (r8 == 0) goto Lfc
            int r4 = androidx.databinding.ViewDataBinding.f30553L
            if (r4 < r0) goto Lfc
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72797X
            r4.setAlpha(r5)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72799Z
            r4.setAlpha(r5)
        Lfc:
            if (r10 == 0) goto L120
            int r4 = androidx.databinding.ViewDataBinding.f30553L
            if (r4 < r0) goto L120
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72797X
            r4.setScaleX(r6)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72797X
            r4.setScaleY(r6)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72798Y
            r4.setScaleX(r6)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72798Y
            r4.setScaleY(r6)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72799Z
            r4.setScaleX(r6)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72799Z
            r4.setScaleY(r6)
        L120:
            long r2 = r2 & r19
            int r2 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r2 == 0) goto L12f
            int r2 = androidx.databinding.ViewDataBinding.f30553L
            if (r2 < r0) goto L12f
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72798Y
            r0.setAlpha(r9)
        L12f:
            return
        L130:
            r0 = move-exception
            monitor-exit(r28)     // Catch: java.lang.Throwable -> L130
            throw r0
    }

    @Override // p338q8.AbstractC5977k9
    public final void o0(java.lang.Float r5) {
            r4 = this;
            r4.f72803d0 = r5
            monitor-enter(r4)
            long r0 = r4.f72876g0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72876g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 177(0xb1, float:2.48E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5977k9
    public final void p0(java.lang.Boolean r5) {
            r4 = this;
            r4.f72802c0 = r5
            monitor-enter(r4)
            long r0 = r4.f72876g0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f72876g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 178(0xb2, float:2.5E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5977k9
    public final void q0(java.lang.Float r5) {
            r4 = this;
            r4.f72804e0 = r5
            monitor-enter(r4)
            long r0 = r4.f72876g0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72876g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 304(0x130, float:4.26E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5977k9
    public final void r0(java.lang.Boolean r5) {
            r4 = this;
            r4.f72801b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72876g0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f72876g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 313(0x139, float:4.39E-43)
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
            long r0 = r4.f72876g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72876g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
