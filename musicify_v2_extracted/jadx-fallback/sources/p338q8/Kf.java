package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Kf extends p338q8.AbstractC5935i0 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70399c0 = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70400a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f70401b0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Kf.f70399c0 = r0
            r1 = 2131362174(0x7f0a017e, float:1.8344121E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131362179(0x7f0a0183, float:1.8344131E38)
            r2 = 4
            r0.put(r1, r2)
            return
    }

    public Kf(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            android.util.SparseIntArray r0 = p338q8.Kf.f70399c0
            r1 = 5
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r2, r0)
            r1 = 3
            r1 = r0[r1]
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            r1 = 4
            r1 = r0[r1]
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            r1 = 1
            r1 = r0[r1]
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            r5.<init>(r6, r7, r1)
            r3 = -1
            r5.f70401b0 = r3
            java.lang.Object r6 = r5.f72574X
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r6.setTag(r2)
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r2)
            r6 = 2
            r6 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f70400a0 = r6
            r6.setTag(r2)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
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
            long r4 = r2.f70401b0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70401b0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70401b0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f70401b0 = r4     // Catch: java.lang.Throwable -> L23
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

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r6) goto Lb
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.getClass()
            return r1
        Lb:
            r0 = 95
            if (r0 != r6) goto L14
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f72576Z = r7
            return r1
        L14:
            r0 = 0
            r2 = 92
            if (r2 != r6) goto L33
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r0, r7)
            r5.f72575Y = r7
            monitor-enter(r5)
            long r6 = r5.f70401b0     // Catch: java.lang.Throwable -> L30
            r3 = 1
            long r6 = r6 | r3
            r5.f70401b0 = r6     // Catch: java.lang.Throwable -> L30
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L30
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L30:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L30
            throw r6
        L33:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r7 = this;
            monitor-enter(r7)
            long r0 = r7.f70401b0     // Catch: java.lang.Throwable -> L40
            r2 = 0
            r7.f70401b0 = r2     // Catch: java.lang.Throwable -> L40
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L40
            java.lang.Object r4 = r7.f72575Y
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r5 = 25
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            if (r0 == 0) goto L30
            if (r4 == 0) goto L1a
            java.lang.String r1 = r4.getTitle()
        L1a:
            com.apple.android.music.common.views.CustomTextView r2 = r7.f70400a0
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2132017489(0x7f140151, float:1.9673258E38)
            java.lang.String r2 = r2.getString(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r1}
            java.lang.String r2 = java.lang.String.format(r2, r3)
            goto L31
        L30:
            r2 = r1
        L31:
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r7.f72574X
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            I2.e.a(r0, r1)
            com.apple.android.music.common.views.CustomTextView r7 = r7.f70400a0
            I2.e.a(r7, r2)
        L3f:
            return
        L40:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L40
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70401b0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70401b0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
