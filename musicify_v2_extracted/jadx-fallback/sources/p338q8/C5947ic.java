package p338q8;

/* JADX INFO: renamed from: q8.ic, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5947ic extends p338q8.AbstractC5930hc {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final android.widget.LinearLayout f72638a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f72639b0;

    public C5947ic(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 1
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 0
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f72639b0 = r3
            r6 = r0[r2]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f72638a0 = r6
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
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 281(0x119, float:3.94E-43)
            if (r1 != r5) goto L20
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f72554Z = r5
            monitor-enter(r4)
            long r5 = r4.f72639b0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f72639b0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 194(0xc2, float:2.72E-43)
            if (r1 != r5) goto L29
            java.util.List r6 = (java.util.List) r6
            r4.f72553Y = r6
            return r0
        L29:
            r1 = 367(0x16f, float:5.14E-43)
            if (r1 != r5) goto L44
            java.util.List r6 = (java.util.List) r6
            r4.f72552X = r6
            monitor-enter(r4)
            long r5 = r4.f72639b0     // Catch: java.lang.Throwable -> L41
            r2 = 4
            long r5 = r5 | r2
            r4.f72639b0 = r5     // Catch: java.lang.Throwable -> L41
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L41
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L41:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L41
            throw r5
        L44:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r9 = this;
            monitor-enter(r9)
            long r0 = r9.f72639b0     // Catch: java.lang.Throwable -> L30
            r2 = 0
            r9.f72639b0 = r2     // Catch: java.lang.Throwable -> L30
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L30
            float r4 = r9.f72554Z
            java.util.List<android.view.View> r5 = r9.f72552X
            r6 = 9
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            r7 = 12
            long r0 = r0 & r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1d
            android.widget.LinearLayout r0 = r9.f72638a0
            p338q8.T1.s(r0, r5)
        L1d:
            if (r6 == 0) goto L2f
            android.widget.LinearLayout r9 = r9.f72638a0
            android.content.res.Resources r0 = r9.getResources()
            r1 = 2131165485(0x7f07012d, float:1.7945188E38)
            float r0 = r0.getDimension(r1)
            p338q8.G0.A(r9, r4, r0)
        L2f:
            return
        L30:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L30
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72639b0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 8
            r2.f72639b0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
