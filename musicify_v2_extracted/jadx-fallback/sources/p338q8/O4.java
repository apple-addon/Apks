package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O4 extends p338q8.N4 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70715h0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f70716g0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.O4.f70715h0 = r0
            r1 = 2131362134(0x7f0a0156, float:1.834404E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131362176(0x7f0a0180, float:1.8344125E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131364151(0x7f0a0937, float:1.834813E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362804(0x7f0a03f4, float:1.8345399E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362827(0x7f0a040b, float:1.8345446E38)
            r2 = 7
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 319(0x13f, float:4.47E-43)
            if (r0 != r2) goto Lb
            java.lang.String r3 = (java.lang.String) r3
            r1.o0(r3)
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r12 = this;
            monitor-enter(r12)
            long r0 = r12.f70716g0     // Catch: java.lang.Throwable -> L37
            r2 = 0
            r12.f70716g0 = r2     // Catch: java.lang.Throwable -> L37
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L37
            java.lang.String r4 = r12.f70631f0
            r5 = 3
            long r7 = r0 & r5
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 0
            if (r7 == 0) goto L27
            if (r4 != 0) goto L17
            r9 = 1
            goto L18
        L17:
            r9 = r8
        L18:
            if (r7 == 0) goto L23
            if (r9 == 0) goto L20
            r10 = 8
        L1e:
            long r0 = r0 | r10
            goto L23
        L20:
            r10 = 4
            goto L1e
        L23:
            if (r9 == 0) goto L27
            r8 = 8
        L27:
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L36
            android.view.View r0 = r12.f70625Z
            r0.setVisibility(r8)
            com.apple.android.music.common.views.AutosizeTextView r12 = r12.f70628c0
            I2.e.a(r12, r4)
        L36:
            return
        L37:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L37
            throw r0
    }

    @Override // p338q8.N4
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f70631f0 = r5
            monitor-enter(r4)
            long r0 = r4.f70716g0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f70716g0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 319(0x13f, float:4.47E-43)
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
            long r0 = r4.f70716g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70716g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
