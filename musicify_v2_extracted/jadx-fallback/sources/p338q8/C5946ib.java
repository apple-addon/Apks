package p338q8;

/* JADX INFO: renamed from: q8.ib, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5946ib extends p338q8.AbstractC5844cb {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f72637e0;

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
            r1 = 68
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f72018d0 = r6
            monitor-enter(r4)
            long r5 = r4.f72637e0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f72637e0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 170(0xaa, float:2.38E-43)
            if (r1 != r5) goto L3b
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72014Z = r5
            monitor-enter(r4)
            long r5 = r4.f72637e0     // Catch: java.lang.Throwable -> L38
            r2 = 2
            long r5 = r5 | r2
            r4.f72637e0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r1 = 174(0xae, float:2.44E-43)
            if (r1 != r5) goto L5a
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72015a0 = r5
            monitor-enter(r4)
            long r5 = r4.f72637e0     // Catch: java.lang.Throwable -> L57
            r2 = 4
            long r5 = r5 | r2
            r4.f72637e0 = r5     // Catch: java.lang.Throwable -> L57
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L57:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            throw r5
        L5a:
            r1 = 108(0x6c, float:1.51E-43)
            if (r1 != r5) goto L75
            java.lang.String r6 = (java.lang.String) r6
            r4.f72017c0 = r6
            monitor-enter(r4)
            long r5 = r4.f72637e0     // Catch: java.lang.Throwable -> L72
            r2 = 8
            long r5 = r5 | r2
            r4.f72637e0 = r5     // Catch: java.lang.Throwable -> L72
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L72:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            throw r5
        L75:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r24 = this;
            r1 = r24
            monitor-enter(r24)
            long r2 = r1.f72637e0     // Catch: java.lang.Throwable -> Lb8
            r4 = 0
            r1.f72637e0 = r4     // Catch: java.lang.Throwable -> Lb8
            monitor-exit(r24)     // Catch: java.lang.Throwable -> Lb8
            java.io.Serializable r0 = r1.f72018d0
            java.lang.String r0 = (java.lang.String) r0
            boolean r6 = r1.f72014Z
            boolean r7 = r1.f72015a0
            java.lang.Object r8 = r1.f72017c0
            java.lang.String r8 = (java.lang.String) r8
            r9 = 17
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 8
            r13 = 0
            if (r11 == 0) goto L34
            boolean r14 = android.text.TextUtils.isEmpty(r0)
            if (r11 == 0) goto L30
            if (r14 == 0) goto L2d
            r15 = 256(0x100, double:1.265E-321)
        L2b:
            long r2 = r2 | r15
            goto L30
        L2d:
            r15 = 128(0x80, double:6.3E-322)
            goto L2b
        L30:
            if (r14 == 0) goto L34
            r11 = r12
            goto L35
        L34:
            r11 = r13
        L35:
            r14 = 18
            long r16 = r2 & r14
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r16 == 0) goto L40
            r6 = r6 ^ 1
            goto L41
        L40:
            r6 = r13
        L41:
            r16 = 20
            long r18 = r2 & r16
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r18 == 0) goto L59
            if (r18 == 0) goto L55
            if (r7 == 0) goto L52
            r18 = 64
        L4f:
            long r2 = r2 | r18
            goto L55
        L52:
            r18 = 32
            goto L4f
        L55:
            if (r7 == 0) goto L59
            r7 = r12
            goto L5a
        L59:
            r7 = r13
        L5a:
            r18 = 24
            long r20 = r2 & r18
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r20 == 0) goto L77
            boolean r21 = android.text.TextUtils.isEmpty(r8)
            if (r20 == 0) goto L72
            if (r21 == 0) goto L6f
            r22 = 1024(0x400, double:5.06E-321)
        L6c:
            long r2 = r2 | r22
            goto L72
        L6f:
            r22 = 512(0x200, double:2.53E-321)
            goto L6c
        L72:
            if (r21 == 0) goto L75
            goto L76
        L75:
            r12 = r13
        L76:
            r13 = r12
        L77:
            long r16 = r2 & r16
            int r12 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r12 == 0) goto L82
            android.view.View r12 = r1.f72012X
            r12.setVisibility(r7)
        L82:
            long r16 = r2 & r18
            int r7 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r7 == 0) goto L92
            com.apple.android.music.common.views.ExpandCollapseTextView r7 = r1.f72013Y
            I2.e.a(r7, r8)
            com.apple.android.music.common.views.ExpandCollapseTextView r7 = r1.f72013Y
            r7.setVisibility(r13)
        L92:
            long r7 = r2 & r14
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 == 0) goto La4
            com.apple.android.music.common.views.ExpandCollapseTextView r7 = r1.f72013Y
            r7.setEllipsizeEnabled(r6)
            android.view.View r7 = r1.f72016b0
            com.apple.android.music.common.views.ExpandCollapseTextView r7 = (com.apple.android.music.common.views.ExpandCollapseTextView) r7
            r7.setEllipsizeEnabled(r6)
        La4:
            long r2 = r2 & r9
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto Lb7
            android.view.View r2 = r1.f72016b0
            com.apple.android.music.common.views.ExpandCollapseTextView r2 = (com.apple.android.music.common.views.ExpandCollapseTextView) r2
            I2.e.a(r2, r0)
            android.view.View r0 = r1.f72016b0
            com.apple.android.music.common.views.ExpandCollapseTextView r0 = (com.apple.android.music.common.views.ExpandCollapseTextView) r0
            r0.setVisibility(r11)
        Lb7:
            return
        Lb8:
            r0 = move-exception
            monitor-exit(r24)     // Catch: java.lang.Throwable -> Lb8
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72637e0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72637e0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
