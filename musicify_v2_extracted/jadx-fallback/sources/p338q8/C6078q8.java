package p338q8;

/* JADX INFO: renamed from: q8.q8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6078q8 extends p338q8.E1 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73279e0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73280f0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final p338q8.AbstractC6054p1 f73281c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73282d0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 3
            r0.<init>(r1)
            p338q8.C6078q8.f73279e0 = r0
            java.lang.String r1 = "button_group_play_shuffle"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 1
            int[] r2 = new int[]{r2}
            r3 = 2131558748(0x7f0d015c, float:1.874282E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6078q8.f73280f0 = r0
            r1 = 2131363980(0x7f0a088c, float:1.8347784E38)
            r2 = 2
            r0.put(r1, r2)
            return
    }

    public C6078q8(androidx.databinding.f r4, android.view.View r5) {
            r3 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6078q8.f73279e0
            android.util.SparseIntArray r1 = p338q8.C6078q8.f73280f0
            r2 = 3
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r4, r5, r2, r0, r1)
            r1 = 0
            r1 = r0[r1]
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r2 = 2
            r2 = r0[r2]
            android.view.View r2 = (android.view.View) r2
            r3.<init>(r4, r5, r1, r2)
            r1 = -1
            r3.f73282d0 = r1
            android.view.View r4 = r3.f69831X
            android.widget.LinearLayout r4 = (android.widget.LinearLayout) r4
            r1 = 0
            r4.setTag(r1)
            r4 = 1
            r4 = r0[r4]
            q8.p1 r4 = (p338q8.AbstractC6054p1) r4
            r3.f73281c0 = r4
            if (r4 == 0) goto L2d
            r4.l = r3
        L2d:
            r4 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r4, r3)
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.CommonHeaderCollectionItem r5 = (com.apple.android.music.model.CommonHeaderCollectionItem) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f73282d0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73282d0 = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            r2 = 1
            return r2
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 95
            if (r1 != r5) goto L1c
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.f69832Y = r6
            monitor-enter(r4)
            long r5 = r4.f73282d0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r5 = r5 | r2
            r4.f73282d0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r5) goto L3b
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f69833Z = r5
            monitor-enter(r4)
            long r5 = r4.f73282d0     // Catch: java.lang.Throwable -> L38
            r2 = 4
            long r5 = r5 | r2
            r4.f73282d0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r1 = 92
            if (r1 != r5) goto L44
            com.apple.android.music.model.CommonHeaderCollectionItem r6 = (com.apple.android.music.model.CommonHeaderCollectionItem) r6
            r4.f69835b0 = r6
            return r0
        L44:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r9 = this;
            monitor-enter(r9)
            long r0 = r9.f73282d0     // Catch: java.lang.Throwable -> L2c
            r2 = 0
            r9.f73282d0 = r2     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r4 = r9.f69832Y
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            int r5 = r9.f69833Z
            r6 = 10
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 12
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 == 0) goto L1f
            q8.p1 r1 = r9.f73281c0
            r1.o0(r4)
        L1f:
            if (r0 == 0) goto L26
            q8.p1 r0 = r9.f73281c0
            r0.setPosition(r5)
        L26:
            q8.p1 r9 = r9.f73281c0
            r9.m()
            return
        L2c:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L2c
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73282d0     // Catch: java.lang.Throwable -> Lc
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
            q8.p1 r4 = r4.f73281c0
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
            r2.f73282d0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.p1 r0 = r2.f73281c0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
