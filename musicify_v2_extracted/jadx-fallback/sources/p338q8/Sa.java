package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Sa extends p338q8.Ra {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f71111d0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 221(0xdd, float:3.1E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.q0(r4)
            return r1
        Lb:
            r0 = 170(0xaa, float:2.38E-43)
            if (r0 != r3) goto L19
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.p0(r3)
            return r1
        L19:
            r0 = 134(0x86, float:1.88E-43)
            if (r0 != r3) goto L23
            android.view.View$OnClickListener r4 = (android.view.View.OnClickListener) r4
            r2.o0(r4)
            return r1
        L23:
            r0 = 430(0x1ae, float:6.03E-43)
            if (r0 != r3) goto L2d
            java.lang.String r4 = (java.lang.String) r4
            r2.setText(r4)
            return r1
        L2d:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f71111d0     // Catch: java.lang.Throwable -> L4e
            r2 = 0
            r13.f71111d0 = r2     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L4e
            java.lang.Boolean r4 = r13.f71021b0
            boolean r5 = r13.f71020a0
            android.view.View$OnClickListener r6 = r13.f71022c0
            java.lang.String r7 = r13.f71019Z
            r8 = 17
            long r8 = r8 & r0
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L1d
            boolean r4 = androidx.databinding.ViewDataBinding.f0(r4)
            goto L1e
        L1d:
            r4 = r9
        L1e:
            r10 = 18
            long r10 = r10 & r0
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 == 0) goto L27
            r9 = r5 ^ 1
        L27:
            r11 = 20
            long r11 = r11 & r0
            int r5 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            r11 = 24
            long r0 = r0 & r11
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L38
            com.apple.android.music.common.views.ExpandCollapseTextView r0 = r13.f71017X
            I2.e.a(r0, r7)
        L38:
            if (r10 == 0) goto L3f
            com.apple.android.music.common.views.ExpandCollapseTextView r0 = r13.f71017X
            r0.setEllipsizeEnabled(r9)
        L3f:
            if (r8 == 0) goto L46
            com.apple.android.music.common.views.ExpandCollapseTextView r0 = r13.f71017X
            r0.setExpanded(r4)
        L46:
            if (r5 == 0) goto L4d
            com.apple.android.music.common.views.ExpandCollapseTextView r13 = r13.f71017X
            r13.setExternalListener(r6)
        L4d:
            return
        L4e:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L4e
            throw r0
    }

    @Override // p338q8.Ra
    public final void o0(android.view.View.OnClickListener r5) {
            r4 = this;
            r4.f71022c0 = r5
            monitor-enter(r4)
            long r0 = r4.f71111d0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f71111d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 134(0x86, float:1.88E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Ra
    public final void p0(boolean r5) {
            r4 = this;
            r4.f71020a0 = r5
            monitor-enter(r4)
            long r0 = r4.f71111d0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f71111d0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.Ra
    public final void q0(java.lang.Boolean r5) {
            r4 = this;
            r4.f71021b0 = r5
            monitor-enter(r4)
            long r0 = r4.f71111d0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f71111d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 221(0xdd, float:3.1E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Ra
    public final void setText(java.lang.String r5) {
            r4 = this;
            r4.f71019Z = r5
            monitor-enter(r4)
            long r0 = r4.f71111d0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71111d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 430(0x1ae, float:6.03E-43)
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
            long r0 = r4.f71111d0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71111d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
