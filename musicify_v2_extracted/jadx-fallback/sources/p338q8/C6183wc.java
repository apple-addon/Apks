package p338q8;

/* JADX INFO: renamed from: q8.wc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6183wc extends p338q8.AbstractC6097rb {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final com.apple.android.music.common.views.AutosizeTextView f73794Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f73795Z;

    public C6183wc(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 2
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 0
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f73795Z = r3
            r6 = r0[r2]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r1)
            r6 = 1
            r6 = r0[r6]
            com.apple.android.music.common.views.AutosizeTextView r6 = (com.apple.android.music.common.views.AutosizeTextView) r6
            r5.f73794Y = r6
            r6.setTag(r1)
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
    public final boolean j0(int r4, java.lang.Object r5) {
            r3 = this;
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r4) goto L1c
            java.lang.String r5 = (java.lang.String) r5
            r3.f73384X = r5
            monitor-enter(r3)
            long r4 = r3.f73795Z     // Catch: java.lang.Throwable -> L19
            r1 = 1
            long r4 = r4 | r1
            r3.f73795Z = r4     // Catch: java.lang.Throwable -> L19
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L19
            r3.notifyPropertyChanged(r0)
            r3.b0()
            r3 = 1
            return r3
        L19:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L19
            throw r4
        L1c:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r7 = this;
            monitor-enter(r7)
            long r0 = r7.f73795Z     // Catch: java.lang.Throwable -> L17
            r2 = 0
            r7.f73795Z = r2     // Catch: java.lang.Throwable -> L17
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L17
            java.lang.String r4 = r7.f73384X
            r5 = 3
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L16
            com.apple.android.music.common.views.AutosizeTextView r7 = r7.f73794Y
            I2.e.a(r7, r4)
        L16:
            return
        L17:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L17
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73795Z     // Catch: java.lang.Throwable -> Lc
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
            r2.f73795Z = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
