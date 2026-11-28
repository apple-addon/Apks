package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F1 extends p338q8.E1 implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69902f0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final U8.b f69903c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final U8.c f69904d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f69905e0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.F1.f69902f0 = r0
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 2
            r0.put(r1, r2)
            return
    }

    public F1(androidx.databinding.f r8, android.view.View r9) {
            r7 = this;
            android.util.SparseIntArray r0 = p338q8.F1.f69902f0
            r1 = 3
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r8, r9, r1, r2, r0)
            r1 = 2
            r3 = r0[r1]
            android.view.View r3 = (android.view.View) r3
            r4 = 1
            r5 = r0[r4]
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r7.<init>(r8, r9, r3, r5)
            r5 = -1
            r7.f69905e0 = r5
            android.view.View r8 = r7.f69831X
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r8.setTag(r2)
            r8 = 0
            r8 = r0[r8]
            android.widget.FrameLayout r8 = (android.widget.FrameLayout) r8
            r8.setTag(r2)
            r8 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r9.setTag(r8, r7)
            U8.b r8 = new U8.b
            r8.<init>(r7, r4)
            r7.f69903c0 = r8
            U8.c r8 = new U8.c
            r8.<init>(r7, r1)
            r7.f69904d0 = r8
            r7.x()
            return
    }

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
            long r4 = r2.f69905e0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f69905e0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f69905e0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f69905e0 = r4     // Catch: java.lang.Throwable -> L23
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

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            java.lang.Object r3 = r1.f69832Y
            com.apple.android.music.common.R0 r3 = (com.apple.android.music.common.R0) r3
            int r0 = r1.f69833Z
            java.lang.Object r1 = r1.f69835b0
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            if (r3 == 0) goto Lf
            r3.z(r0, r2, r1)
        Lf:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            java.lang.Object r0 = r2.f69832Y
            com.apple.android.music.common.R0 r0 = (com.apple.android.music.common.R0) r0
            int r1 = r2.f69833Z
            java.lang.Object r2 = r2.f69835b0
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            if (r0 == 0) goto L11
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        L11:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 95
            if (r1 != r6) goto L1c
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f69832Y = r7
            monitor-enter(r5)
            long r6 = r5.f69905e0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r6 = r6 | r2
            r5.f69905e0 = r6     // Catch: java.lang.Throwable -> L19
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L19:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            throw r6
        L1c:
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r6) goto L26
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.getClass()
            return r0
        L26:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L45
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f69833Z = r6
            monitor-enter(r5)
            long r6 = r5.f69905e0     // Catch: java.lang.Throwable -> L42
            r2 = 8
            long r6 = r6 | r2
            r5.f69905e0 = r6     // Catch: java.lang.Throwable -> L42
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L42
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L42:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L42
            throw r6
        L45:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L64
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f69835b0 = r7
            monitor-enter(r5)
            long r6 = r5.f69905e0     // Catch: java.lang.Throwable -> L61
            r3 = 1
            long r6 = r6 | r3
            r5.f69905e0 = r6     // Catch: java.lang.Throwable -> L61
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L61:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            throw r6
        L64:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r8 = this;
            monitor-enter(r8)
            long r0 = r8.f69905e0     // Catch: java.lang.Throwable -> L3e
            r2 = 0
            r8.f69905e0 = r2     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r4 = r8.f69835b0
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r5 = 49
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L1a
            if (r4 == 0) goto L1a
            java.lang.String r4 = r4.getTitle()
            goto L1b
        L1a:
            r4 = 0
        L1b:
            r6 = 32
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L34
            android.view.View r0 = r8.f69831X
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            U8.b r1 = r8.f69903c0
            r0.setOnClickListener(r1)
            android.view.View r0 = r8.f69831X
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            U8.c r1 = r8.f69904d0
            r0.setOnLongClickListener(r1)
        L34:
            if (r5 == 0) goto L3d
            android.view.View r8 = r8.f69831X
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            I2.e.a(r8, r4)
        L3d:
            return
        L3e:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L3e
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69905e0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 32
            r2.f69905e0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
