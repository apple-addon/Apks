package p338q8;

/* JADX INFO: renamed from: q8.m7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6009m7 extends p338q8.AbstractC5992l7 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72955h0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f72956g0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6009m7.f72955h0 = r0
            r1 = 2131364419(0x7f0a0a43, float:1.8348675E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362644(0x7f0a0354, float:1.8345074E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131363632(0x7f0a0730, float:1.8347078E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131362392(0x7f0a0258, float:1.8344563E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363627(0x7f0a072b, float:1.8347068E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L48
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f72956g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f72956g0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f72956g0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f72956g0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f72956g0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f72956g0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 423(0x1a7, float:5.93E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f72956g0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f72956g0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 456(0x1c8, float:6.39E-43)
            r1 = 1
            if (r0 != r6) goto Lf
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.p0(r6)
            return r1
        Lf:
            r0 = 0
            r2 = 92
            if (r2 != r6) goto L2e
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r0, r7)
            r5.f72868d0 = r7
            monitor-enter(r5)
            long r6 = r5.f72956g0     // Catch: java.lang.Throwable -> L2b
            r3 = 1
            long r6 = r6 | r3
            r5.f72956g0 = r6     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2b
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L2b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2b
            throw r6
        L2e:
            r2 = 278(0x116, float:3.9E-43)
            if (r2 != r6) goto L38
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r5.o0(r7)
            return r1
        L38:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r31 = this;
            r1 = r31
            monitor-enter(r31)
            long r2 = r1.f72956g0     // Catch: java.lang.Throwable -> L105
            r4 = 0
            r1.f72956g0 = r4     // Catch: java.lang.Throwable -> L105
            monitor-exit(r31)     // Catch: java.lang.Throwable -> L105
            boolean r0 = r1.f72870f0
            com.apple.android.music.model.CollectionItemView r9 = r1.f72868d0
            java.lang.CharSequence r6 = r1.f72869e0
            r17 = 66
            long r7 = r2 & r17
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 0
            if (r7 == 0) goto L32
            if (r7 == 0) goto L24
            if (r0 == 0) goto L21
            r10 = 1280(0x500, double:6.324E-321)
        L1f:
            long r2 = r2 | r10
            goto L24
        L21:
            r10 = 640(0x280, double:3.16E-321)
            goto L1f
        L24:
            r7 = 8
            if (r0 == 0) goto L2a
            r10 = r7
            goto L2b
        L2a:
            r10 = r8
        L2b:
            if (r0 == 0) goto L2e
            goto L2f
        L2e:
            r8 = r7
        L2f:
            r0 = r8
            r8 = r10
            goto L33
        L32:
            r0 = r8
        L33:
            r10 = 121(0x79, double:6.0E-322)
            long r10 = r10 & r2
            int r7 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r19 = 65
            r10 = 73
            r21 = 81
            r12 = 97
            r14 = 0
            r15 = 0
            if (r7 == 0) goto L80
            long r23 = r2 & r12
            int r7 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r7 == 0) goto L51
            if (r9 == 0) goto L51
            java.lang.String r7 = r9.getSubTitle()
            goto L52
        L51:
            r7 = r14
        L52:
            long r23 = r2 & r21
            int r16 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r16 == 0) goto L5f
            if (r9 == 0) goto L5f
            java.lang.String r16 = r9.getTitle()
            goto L61
        L5f:
            r16 = r14
        L61:
            long r23 = r2 & r10
            int r23 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r23 == 0) goto L6d
            if (r9 == 0) goto L6d
            java.lang.String r14 = r9.getImageUrl()
        L6d:
            long r23 = r2 & r19
            int r23 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r23 == 0) goto L79
            if (r9 == 0) goto L79
            float r15 = r9.getImageAspectRatio()
        L79:
            r30 = r14
            r14 = r7
            r7 = r8
            r8 = r30
            goto L84
        L80:
            r7 = r8
            r8 = r14
            r16 = r8
        L84:
            r23 = 68
            long r23 = r2 & r23
            int r23 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L94
            com.apple.android.music.common.views.CustomTextView r12 = r1.f72862X
            I2.e.a(r12, r14)
        L94:
            long r10 = r10 & r2
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto Lc3
            androidx.databinding.f r10 = r1.f30570k
            q8.w0 r10 = (p338q8.InterfaceC6171w0) r10
            r11 = r7
            com.apple.android.music.common.CustomImageView r7 = r1.f72863Y
            r12 = r11
            com.apple.android.music.i0 r11 = com.apple.android.music.EnumC3607i0.SQUARE
            r13 = 0
            r14 = 0
            r24 = r6
            r6 = r10
            r10 = 0
            r25 = r12
            r12 = 0
            r26 = r15
            r15 = 0
            r27 = r16
            r16 = 0
            r28 = r4
            r4 = r24
            r5 = r25
            r24 = r2
            r2 = r26
            r3 = r27
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto Lcc
        Lc3:
            r24 = r2
            r28 = r4
            r4 = r6
            r5 = r7
            r2 = r15
            r3 = r16
        Lcc:
            long r6 = r24 & r19
            int r6 = (r6 > r28 ? 1 : (r6 == r28 ? 0 : -1))
            if (r6 == 0) goto Ldd
            androidx.databinding.f r6 = r1.f30570k
            q8.W2 r6 = r6.p()
            com.apple.android.music.common.CustomImageView r7 = r1.f72863Y
            r6.v(r7, r2, r9)
        Ldd:
            if (r23 == 0) goto Le9
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72865a0
            I2.e.a(r2, r4)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72866b0
            I2.e.a(r2, r4)
        Le9:
            long r6 = r24 & r17
            int r2 = (r6 > r28 ? 1 : (r6 == r28 ? 0 : -1))
            if (r2 == 0) goto Lf9
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72865a0
            r2.setVisibility(r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72866b0
            r0.setVisibility(r5)
        Lf9:
            long r4 = r24 & r21
            int r0 = (r4 > r28 ? 1 : (r4 == r28 ? 0 : -1))
            if (r0 == 0) goto L104
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72867c0
            I2.e.a(r0, r3)
        L104:
            return
        L105:
            r0 = move-exception
            monitor-exit(r31)     // Catch: java.lang.Throwable -> L105
            throw r0
    }

    @Override // p338q8.AbstractC5992l7
    public final void o0(java.lang.CharSequence r5) {
            r4 = this;
            r4.f72869e0 = r5
            monitor-enter(r4)
            long r0 = r4.f72956g0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f72956g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 278(0x116, float:3.9E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5992l7
    public final void p0(boolean r5) {
            r4 = this;
            r4.f72870f0 = r5
            monitor-enter(r4)
            long r0 = r4.f72956g0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72956g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 456(0x1c8, float:6.39E-43)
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
            long r0 = r4.f72956g0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 64
            r2.f72956g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
