package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O extends p338q8.N {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f70680c0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70681d0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f70682b0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 11
            r0.<init>(r1)
            p338q8.O.f70680c0 = r0
            java.lang.String r1 = "button_a"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 4
            int[] r2 = new int[]{r2}
            r3 = 2131558739(0x7f0d0153, float:1.8742802E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.O.f70681d0 = r0
            r1 = 2131362678(0x7f0a0376, float:1.8345143E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131364595(0x7f0a0af3, float:1.8349032E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362473(0x7f0a02a9, float:1.8344728E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364048(0x7f0a08d0, float:1.8347922E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131363906(0x7f0a0842, float:1.8347634E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131362827(0x7f0a040b, float:1.8345446E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131362669(0x7f0a036d, float:1.8345125E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L17
            if (r4 == r0) goto L6
            goto L28
        L6:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f70682b0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f70682b0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            q8.V0 r6 = (p338q8.V0) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f70682b0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f70682b0 = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        L28:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r5) goto Lb
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            return r1
        Lb:
            r0 = 95
            if (r0 != r5) goto L26
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.f70613a0 = r6
            monitor-enter(r4)
            long r5 = r4.f70682b0     // Catch: java.lang.Throwable -> L23
            r2 = 8
            long r5 = r5 | r2
            r4.f70682b0 = r5     // Catch: java.lang.Throwable -> L23
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L23:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            throw r5
        L26:
            r0 = 400(0x190, float:5.6E-43)
            if (r0 != r5) goto L30
            java.lang.Integer r6 = (java.lang.Integer) r6
            r6.getClass()
            return r1
        L30:
            r0 = 92
            if (r0 != r5) goto L4e
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.n0(r1, r6)
            r4.f70612Z = r6
            monitor-enter(r4)
            long r5 = r4.f70682b0     // Catch: java.lang.Throwable -> L4b
            r2 = 2
            long r5 = r5 | r2
            r4.f70682b0 = r5     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4b
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L4b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4b
            throw r5
        L4e:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r9 = this;
            monitor-enter(r9)
            long r0 = r9.f70682b0     // Catch: java.lang.Throwable -> L43
            r2 = 0
            r9.f70682b0 = r2     // Catch: java.lang.Throwable -> L43
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L43
            com.apple.android.music.common.R0 r4 = r9.f70613a0
            com.apple.android.music.model.CollectionItemView r5 = r9.f70612Z
            r6 = 40
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 34
            long r7 = r7 & r0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 == 0) goto L1d
            q8.V0 r7 = r9.f70610X
            r7.o0(r5)
        L1d:
            if (r6 == 0) goto L24
            q8.V0 r5 = r9.f70610X
            r5.p0(r4)
        L24:
            r4 = 32
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L3d
            q8.V0 r0 = r9.f70610X
            android.view.View r1 = r9.f30564d
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131166147(0x7f0703c3, float:1.7946531E38)
            float r1 = r1.getDimension(r2)
            r0.q0(r1)
        L3d:
            q8.V0 r9 = r9.f70610X
            r9.m()
            return
        L43:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L43
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70682b0     // Catch: java.lang.Throwable -> Lc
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
            q8.V0 r4 = r4.f70610X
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
            r0 = 32
            r2.f70682b0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.V0 r0 = r2.f70610X
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
