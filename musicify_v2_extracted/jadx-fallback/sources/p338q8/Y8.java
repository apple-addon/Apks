package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y8 extends p338q8.X8 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f71635c0;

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
            r1 = 190(0xbe, float:2.66E-43)
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f71544b0 = r6
            monitor-enter(r4)
            long r5 = r4.f71635c0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f71635c0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 26
            if (r1 != r5) goto L37
            java.lang.String r6 = (java.lang.String) r6
            r4.f71543a0 = r6
            monitor-enter(r4)
            long r5 = r4.f71635c0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f71635c0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r1 = 417(0x1a1, float:5.84E-43)
            if (r1 != r5) goto L52
            java.lang.String r6 = (java.lang.String) r6
            r4.f71542Z = r6
            monitor-enter(r4)
            long r5 = r4.f71635c0     // Catch: java.lang.Throwable -> L4f
            r2 = 4
            long r5 = r5 | r2
            r4.f71635c0 = r5     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L4f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4f
            throw r5
        L52:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r19 = this;
            r1 = r19
            monitor-enter(r19)
            long r2 = r1.f71635c0     // Catch: java.lang.Throwable -> L8e
            r4 = 0
            r1.f71635c0 = r4     // Catch: java.lang.Throwable -> L8e
            monitor-exit(r19)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r8 = r1.f71544b0
            java.lang.String r0 = r1.f71543a0
            java.lang.String r6 = r1.f71542Z
            r9 = 10
            long r11 = r2 & r9
            int r7 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r11 = 0
            if (r7 == 0) goto L2e
            int r0 = com.apple.android.music.utils.F.o(r0)
            r12 = -1
            if (r0 == r12) goto L22
            r12 = 1
            goto L23
        L22:
            r12 = r11
        L23:
            if (r7 == 0) goto L30
            if (r12 == 0) goto L2b
            r13 = 32
        L29:
            long r2 = r2 | r13
            goto L30
        L2b:
            r13 = 16
            goto L29
        L2e:
            r0 = r11
            r12 = r0
        L30:
            r13 = 12
            long r13 = r13 & r2
            int r17 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            long r9 = r9 & r2
            int r7 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r7 == 0) goto L47
            if (r12 == 0) goto L3d
            goto L48
        L3d:
            com.apple.android.music.common.CustomImageView r0 = r1.f71540X
            r9 = 2131099694(0x7f06002e, float:1.7811748E38)
            int r0 = androidx.databinding.ViewDataBinding.p(r0, r9)
            goto L48
        L47:
            r0 = r11
        L48:
            if (r7 == 0) goto L54
            com.apple.android.music.common.CustomImageView r7 = r1.f71540X
            android.graphics.drawable.ColorDrawable r9 = new android.graphics.drawable.ColorDrawable
            r9.<init>(r0)
            r7.setBackground(r9)
        L54:
            r9 = 8
            long r9 = r9 & r2
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r0 == 0) goto L60
            com.apple.android.music.common.CustomImageView r0 = r1.f71540X
            r0.setDefaultBackgroundVisible(r11)
        L60:
            r9 = 9
            long r2 = r2 & r9
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L80
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            com.apple.android.music.common.CustomImageView r7 = r1.f71540X
            j7.a r10 = p199j7.a.SPECIFIC_RECTANGLE
            r15 = 0
            r16 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r18 = r6
            r6 = r0
            r0 = r18
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L81
        L80:
            r0 = r6
        L81:
            if (r17 == 0) goto L8d
            int r2 = androidx.databinding.ViewDataBinding.f30553L
            r3 = 4
            if (r2 < r3) goto L8d
            com.google.android.material.card.MaterialCardView r1 = r1.f71541Y
            r1.setContentDescription(r0)
        L8d:
            return
        L8e:
            r0 = move-exception
            monitor-exit(r19)     // Catch: java.lang.Throwable -> L8e
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71635c0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71635c0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
