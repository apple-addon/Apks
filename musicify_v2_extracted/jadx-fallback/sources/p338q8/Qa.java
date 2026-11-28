package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Qa extends p338q8.Pa {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f70922d0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final p338q8.Ra f70923b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f70924c0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 3
            r0.<init>(r1)
            p338q8.Qa.f70922d0 = r0
            java.lang.String r1 = "paragraph_a2_body"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 2
            int[] r2 = new int[]{r2}
            r3 = 2131559585(0x7f0d04a1, float:1.8744518E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public Qa(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.Qa.f70922d0
            r1 = 3
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 1
            r1 = r0[r1]
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            r3 = 0
            r5.<init>(r6, r7, r1, r3)
            r3 = -1
            r5.f70924c0 = r3
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r2)
            r6 = 2
            r6 = r0[r6]
            q8.Ra r6 = (p338q8.Ra) r6
            r5.f70923b0 = r6
            if (r6 == 0) goto L28
            r6.l = r5
        L28:
            com.apple.android.music.common.views.CustomTextView r6 = r5.f70836X
            r6.setTag(r2)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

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
            r1 = 170(0xaa, float:2.38E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70837Y = r5
            monitor-enter(r4)
            long r5 = r4.f70924c0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f70924c0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L3b
            java.lang.String r6 = (java.lang.String) r6
            r4.f70838Z = r6
            monitor-enter(r4)
            long r5 = r4.f70924c0     // Catch: java.lang.Throwable -> L38
            r2 = 2
            long r5 = r5 | r2
            r4.f70924c0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r1 = 108(0x6c, float:1.51E-43)
            if (r1 != r5) goto L56
            java.lang.String r6 = (java.lang.String) r6
            r4.f70839a0 = r6
            monitor-enter(r4)
            long r5 = r4.f70924c0     // Catch: java.lang.Throwable -> L53
            r2 = 4
            long r5 = r5 | r2
            r4.f70924c0 = r5     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        L56:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r11 = this;
            monitor-enter(r11)
            long r0 = r11.f70924c0     // Catch: java.lang.Throwable -> L3c
            r2 = 0
            r11.f70924c0 = r2     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L3c
            boolean r4 = r11.f70837Y
            java.io.Serializable r5 = r11.f70838Z
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r11.f70839a0
            java.lang.String r6 = (java.lang.String) r6
            r7 = 9
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 10
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 12
            long r0 = r0 & r9
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L28
            q8.Ra r0 = r11.f70923b0
            r0.setText(r6)
        L28:
            if (r7 == 0) goto L2f
            q8.Ra r0 = r11.f70923b0
            r0.p0(r4)
        L2f:
            if (r8 == 0) goto L36
            com.apple.android.music.common.views.CustomTextView r0 = r11.f70836X
            I2.e.a(r0, r5)
        L36:
            q8.Ra r11 = r11.f70923b0
            r11.m()
            return
        L3c:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L3c
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70924c0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L1a
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.Ra r4 = r4.f70923b0
            boolean r4 = r4.v()
            if (r4 == 0) goto L18
            return r1
        L18:
            r4 = 0
            return r4
        L1a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 8
            r2.f70924c0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Ra r0 = r2.f70923b0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
