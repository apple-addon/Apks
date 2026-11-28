package p338q8;

/* JADX INFO: renamed from: q8.k6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5974k6 extends p338q8.AbstractC5957j6 {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f72791f0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 441(0x1b9, float:6.18E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.String r4 = (java.lang.String) r4
            r2.setTitle(r4)
            return r1
        Lb:
            r0 = 359(0x167, float:5.03E-43)
            if (r0 != r3) goto L19
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.o0(r3)
            return r1
        L19:
            r0 = 108(0x6c, float:1.51E-43)
            if (r0 != r3) goto L23
            java.lang.String r4 = (java.lang.String) r4
            r2.setDescription(r4)
            return r1
        L23:
            r0 = 384(0x180, float:5.38E-43)
            if (r0 != r3) goto L31
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.p0(r3)
            return r1
        L31:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r21 = this;
            r1 = r21
            monitor-enter(r21)
            long r2 = r1.f72791f0     // Catch: java.lang.Throwable -> L9c
            r4 = 0
            r1.f72791f0 = r4     // Catch: java.lang.Throwable -> L9c
            monitor-exit(r21)     // Catch: java.lang.Throwable -> L9c
            java.lang.String r0 = r1.f72714e0
            boolean r6 = r1.f72711b0
            java.lang.String r7 = r1.f72713d0
            boolean r8 = r1.f72712c0
            r9 = 18
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 8
            r13 = 0
            if (r11 == 0) goto L2c
            if (r11 == 0) goto L28
            if (r6 == 0) goto L25
            r14 = 1024(0x400, double:5.06E-321)
        L23:
            long r2 = r2 | r14
            goto L28
        L25:
            r14 = 512(0x200, double:2.53E-321)
            goto L23
        L28:
            if (r6 == 0) goto L2c
            r6 = r12
            goto L2d
        L2c:
            r6 = r13
        L2d:
            r14 = 20
            long r16 = r2 & r14
            int r11 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r11 == 0) goto L48
            if (r7 != 0) goto L3a
            r16 = 1
            goto L3c
        L3a:
            r16 = r13
        L3c:
            if (r11 == 0) goto L4a
            if (r16 == 0) goto L45
            r17 = 256(0x100, double:1.265E-321)
        L42:
            long r2 = r2 | r17
            goto L4a
        L45:
            r17 = 128(0x80, double:6.3E-322)
            goto L42
        L48:
            r16 = r13
        L4a:
            r17 = 24
            long r19 = r2 & r17
            int r11 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r11 == 0) goto L62
            if (r11 == 0) goto L5e
            if (r8 == 0) goto L5b
            r19 = 64
        L58:
            long r2 = r2 | r19
            goto L5e
        L5b:
            r19 = 32
            goto L58
        L5e:
            if (r8 == 0) goto L61
            r12 = r13
        L61:
            r13 = r12
        L62:
            long r11 = r2 & r14
            int r8 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r8 == 0) goto L71
            if (r16 == 0) goto L6c
            java.lang.String r7 = ""
        L6c:
            android.text.Spanned r7 = android.text.Html.fromHtml(r7)
            goto L72
        L71:
            r7 = 0
        L72:
            if (r8 == 0) goto L79
            com.apple.android.music.common.views.CustomTextView r8 = r1.f72707X
            I2.e.a(r8, r7)
        L79:
            long r7 = r2 & r17
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 == 0) goto L84
            com.apple.android.music.common.views.CustomTextView r7 = r1.f72707X
            r7.setVisibility(r13)
        L84:
            long r7 = r2 & r9
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 == 0) goto L8f
            android.widget.ImageView r7 = r1.f72708Y
            r7.setVisibility(r6)
        L8f:
            r6 = 17
            long r2 = r2 & r6
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L9b
            com.apple.android.music.common.views.AutosizeTextView r1 = r1.f72710a0
            I2.e.a(r1, r0)
        L9b:
            return
        L9c:
            r0 = move-exception
            monitor-exit(r21)     // Catch: java.lang.Throwable -> L9c
            throw r0
    }

    @Override // p338q8.AbstractC5957j6
    public final void o0(boolean r5) {
            r4 = this;
            r4.f72711b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72791f0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72791f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 359(0x167, float:5.03E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5957j6
    public final void p0(boolean r5) {
            r4 = this;
            r4.f72712c0 = r5
            monitor-enter(r4)
            long r0 = r4.f72791f0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72791f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 384(0x180, float:5.38E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5957j6
    public final void setDescription(java.lang.String r5) {
            r4 = this;
            r4.f72713d0 = r5
            monitor-enter(r4)
            long r0 = r4.f72791f0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f72791f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 108(0x6c, float:1.51E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5957j6
    public final void setTitle(java.lang.String r5) {
            r4 = this;
            r4.f72714e0 = r5
            monitor-enter(r4)
            long r0 = r4.f72791f0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f72791f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 441(0x1b9, float:6.18E-43)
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
            long r0 = r4.f72791f0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72791f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
