package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3 extends p338q8.B3 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f69699a0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 230(0xe6, float:3.22E-43)
            if (r0 != r2) goto Lf
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r2 = r3.booleanValue()
            r1.o0(r2)
            r1 = 1
            return r1
        Lf:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r11 = this;
            monitor-enter(r11)
            long r0 = r11.f69699a0     // Catch: java.lang.Throwable -> L4e
            r2 = 0
            r11.f69699a0 = r2     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L4e
            boolean r4 = r11.f69597Z
            r5 = 3
            long r7 = r0 & r5
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 0
            if (r7 == 0) goto L21
            if (r7 == 0) goto L1e
            if (r4 == 0) goto L1b
            r9 = 8
        L19:
            long r0 = r0 | r9
            goto L1e
        L1b:
            r9 = 4
            goto L19
        L1e:
            if (r4 == 0) goto L21
            r8 = 4
        L21:
            long r4 = r0 & r5
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L2c
            androidx.constraintlayout.widget.ConstraintLayout r4 = r11.f69595X
            r4.setVisibility(r8)
        L2c:
            r4 = 2
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L4d
            com.apple.android.music.common.views.CustomTextView r0 = r11.f69596Y
            android.content.res.Resources r1 = r0.getResources()
            r2 = 2132018336(0x7f1404a0, float:1.9674976E38)
            java.lang.String r1 = r1.getString(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r11.f69596Y
            v2.b$a r11 = B2.f.a(r11)
            v2.b$b r11 = p430v2.b.a(r1, r11)
            r0.setTextFuture(r11)
        L4d:
            return
        L4e:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L4e
            throw r0
    }

    @Override // p338q8.B3
    public final void o0(boolean r5) {
            r4 = this;
            r4.f69597Z = r5
            monitor-enter(r4)
            long r0 = r4.f69699a0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f69699a0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 230(0xe6, float:3.22E-43)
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
            long r0 = r4.f69699a0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 2
            r2.f69699a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
