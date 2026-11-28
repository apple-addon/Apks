package p338q8;

/* JADX INFO: renamed from: q8.k4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5972k4 extends p338q8.AbstractC5955j4 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72774e0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final androidx.constraintlayout.widget.ConstraintLayout f72775c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72776d0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5972k4.f72774e0 = r0
            r1 = 2131362404(0x7f0a0264, float:1.8344588E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131361989(0x7f0a00c5, float:1.8343746E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131361991(0x7f0a00c7, float:1.834375E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131361990(0x7f0a00c6, float:1.8343748E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131362486(0x7f0a02b6, float:1.8344754E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    public C5972k4(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            android.util.SparseIntArray r0 = p338q8.C5972k4.f72774e0
            r1 = 6
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r1, r2, r0)
            r1 = 2
            r1 = r0[r1]
            androidx.appcompat.widget.LinearLayoutCompat r1 = (androidx.appcompat.widget.LinearLayoutCompat) r1
            r1 = 4
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r1 = 3
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 1
            r1 = r0[r1]
            r5 = r1
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r1 = 5
            r1 = r0[r1]
            r7 = r1
            com.apple.android.music.common.views.CustomTextButton r7 = (com.apple.android.music.common.views.CustomTextButton) r7
            r3 = r10
            r6 = r11
            r4 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f72776d0 = r10
            r10 = 0
            r10 = r0[r10]
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            r3.f72775c0 = r10
            r10.setTag(r2)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r4.setTag(r10, r3)
            r3.x()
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
            r0 = 133(0x85, float:1.86E-43)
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
            long r0 = r11.f72776d0     // Catch: java.lang.Throwable -> L2e
            r2 = 0
            r11.f72776d0 = r2     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L2e
            boolean r4 = r11.f72704b0
            r5 = 3
            long r7 = r0 & r5
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 0
            if (r7 == 0) goto L23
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
            goto L23
        L21:
            r8 = 8
        L23:
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L2d
            androidx.constraintlayout.widget.ConstraintLayout r11 = r11.f72775c0
            r11.setVisibility(r8)
        L2d:
            return
        L2e:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L2e
            throw r0
    }

    @Override // p338q8.AbstractC5955j4
    public final void o0(boolean r5) {
            r4 = this;
            r4.f72704b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72776d0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f72776d0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 133(0x85, float:1.86E-43)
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
            long r0 = r4.f72776d0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72776d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
