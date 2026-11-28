package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Va extends p338q8.Ua {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f71378b0;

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
            long r4 = r2.f71378b0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71378b0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 108(0x6c, float:1.51E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f71378b0     // Catch: java.lang.Throwable -> L23
            r0 = 32
            long r4 = r4 | r0
            r2.f71378b0 = r4     // Catch: java.lang.Throwable -> L23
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

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 170(0xaa, float:2.38E-43)
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.q0(r3)
            return r1
        Lf:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r3) goto L19
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            return r1
        L19:
            r0 = 95
            if (r0 != r3) goto L22
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.f71255Z = r4
            return r1
        L22:
            r0 = 174(0xae, float:2.44E-43)
            if (r0 != r3) goto L2c
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.getClass()
            return r1
        L2c:
            r0 = 92
            if (r0 != r3) goto L36
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.o0(r4)
            return r1
        L36:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r20 = this;
            r1 = r20
            monitor-enter(r20)
            long r2 = r1.f71378b0     // Catch: java.lang.Throwable -> L95
            r4 = 0
            r1.f71378b0 = r4     // Catch: java.lang.Throwable -> L95
            monitor-exit(r20)     // Catch: java.lang.Throwable -> L95
            boolean r0 = r1.f71256a0
            com.apple.android.music.model.CollectionItemView r6 = r1.f71254Y
            r7 = 66
            long r9 = r2 & r7
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r10 = 1
            r11 = 0
            if (r9 == 0) goto L1a
            r0 = r0 ^ r10
            goto L1b
        L1a:
            r0 = r11
        L1b:
            r12 = 97
            long r14 = r2 & r12
            int r9 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r14 = 65
            r16 = 0
            if (r9 == 0) goto L66
            long r17 = r2 & r14
            int r9 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r9 == 0) goto L47
            if (r6 == 0) goto L34
            boolean r17 = r6.isCompact()
            goto L36
        L34:
            r17 = r11
        L36:
            if (r9 == 0) goto L42
            if (r17 == 0) goto L3f
            r18 = 1024(0x400, double:5.06E-321)
        L3c:
            long r2 = r2 | r18
            goto L42
        L3f:
            r18 = 512(0x200, double:2.53E-321)
            goto L3c
        L42:
            if (r17 == 0) goto L47
            r9 = 8
            goto L48
        L47:
            r9 = r11
        L48:
            if (r6 == 0) goto L4f
            java.lang.String r6 = r6.getDescription()
            goto L51
        L4f:
            r6 = r16
        L51:
            if (r6 != 0) goto L54
            goto L55
        L54:
            r10 = r11
        L55:
            long r17 = r2 & r12
            int r11 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r11 == 0) goto L61
            if (r10 == 0) goto L63
            r17 = 256(0x100, double:1.265E-321)
        L5f:
            long r2 = r2 | r17
        L61:
            r11 = r10
            goto L69
        L63:
            r17 = 128(0x80, double:6.3E-322)
            goto L5f
        L66:
            r9 = r11
            r6 = r16
        L69:
            long r12 = r12 & r2
            int r10 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r10 == 0) goto L76
            if (r11 == 0) goto L72
            java.lang.String r6 = ""
        L72:
            android.text.Spanned r16 = android.text.Html.fromHtml(r6)
        L76:
            r6 = r16
            if (r10 == 0) goto L7f
            com.apple.android.music.common.views.ExpandCollapseTextView r10 = r1.f71253X
            I2.e.a(r10, r6)
        L7f:
            long r10 = r2 & r14
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r6 == 0) goto L8a
            com.apple.android.music.common.views.ExpandCollapseTextView r6 = r1.f71253X
            r6.setVisibility(r9)
        L8a:
            long r2 = r2 & r7
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L94
            com.apple.android.music.common.views.ExpandCollapseTextView r1 = r1.f71253X
            r1.setEllipsizeEnabled(r0)
        L94:
            return
        L95:
            r0 = move-exception
            monitor-exit(r20)     // Catch: java.lang.Throwable -> L95
            throw r0
    }

    @Override // p338q8.Ua
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f71254Y = r5
            monitor-enter(r4)
            long r0 = r4.f71378b0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71378b0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 92
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.Ua
    public final void p0(com.apple.android.music.common.R0 r1) {
            r0 = this;
            r0.f71255Z = r1
            return
    }

    @Override // p338q8.Ua
    public final void q0(boolean r5) {
            r4 = this;
            r4.f71256a0 = r5
            monitor-enter(r4)
            long r0 = r4.f71378b0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f71378b0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 170(0xaa, float:2.38E-43)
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
            long r0 = r4.f71378b0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71378b0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
