package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D1 extends p338q8.C1 {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69750k0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final androidx.core.widget.NestedScrollView f69751h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final android.widget.LinearLayout f69752i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f69753j0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.D1.f69750k0 = r0
            r1 = 2131362260(0x7f0a01d4, float:1.8344296E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131362247(0x7f0a01c7, float:1.834427E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131362270(0x7f0a01de, float:1.8344316E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131362248(0x7f0a01c8, float:1.8344271E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362268(0x7f0a01dc, float:1.8344312E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362266(0x7f0a01da, float:1.8344308E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362269(0x7f0a01dd, float:1.8344314E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131362271(0x7f0a01df, float:1.8344318E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131362261(0x7f0a01d5, float:1.8344298E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    public D1(androidx.databinding.f r15, android.view.View r16) {
            r14 = this;
            r2 = r16
            android.util.SparseIntArray r0 = p338q8.D1.f69750k0
            r1 = 11
            r12 = 0
            java.lang.Object[] r13 = androidx.databinding.ViewDataBinding.C(r15, r2, r1, r12, r0)
            r0 = 3
            r0 = r13[r0]
            r3 = r0
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r0 = 5
            r0 = r13[r0]
            r4 = r0
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r0 = 2
            r0 = r13[r0]
            r5 = r0
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r0 = 10
            r0 = r13[r0]
            r6 = r0
            com.apple.android.music.common.views.CustomTextButton r6 = (com.apple.android.music.common.views.CustomTextButton) r6
            r0 = 7
            r0 = r13[r0]
            r7 = r0
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r0 = 6
            r0 = r13[r0]
            r8 = r0
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r0 = 8
            r0 = r13[r0]
            r9 = r0
            android.widget.ImageView r9 = (android.widget.ImageView) r9
            r0 = 4
            r0 = r13[r0]
            r10 = r0
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r0 = 9
            r0 = r13[r0]
            r11 = r0
            android.widget.SeekBar r11 = (android.widget.SeekBar) r11
            r0 = r14
            r1 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r3 = -1
            r14.f69753j0 = r3
            r15 = 0
            r15 = r13[r15]
            androidx.core.widget.NestedScrollView r15 = (androidx.core.widget.NestedScrollView) r15
            r14.f69751h0 = r15
            r15.setTag(r12)
            r15 = 1
            r15 = r13[r15]
            android.widget.LinearLayout r15 = (android.widget.LinearLayout) r15
            r14.f69752i0 = r15
            r15.setTag(r12)
            r15 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r15, r14)
            r14.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            androidx.lifecycle.H r5 = (androidx.lifecycle.H) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f69753j0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f69753j0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 297(0x129, float:4.16E-43)
            if (r0 != r2) goto Lb
            androidx.lifecycle.H r3 = (androidx.lifecycle.H) r3
            r1.o0(r3)
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r8 = this;
            monitor-enter(r8)
            long r0 = r8.f69753j0     // Catch: java.lang.Throwable -> L3d
            r2 = 0
            r8.f69753j0 = r2     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L3d
            androidx.lifecycle.H<java.lang.Integer> r4 = r8.f69694g0
            r5 = 3
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 == 0) goto L20
            if (r4 == 0) goto L1a
            java.lang.Object r4 = r4.getValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            goto L1b
        L1a:
            r4 = 0
        L1b:
            int r4 = androidx.databinding.ViewDataBinding.e0(r4)
            goto L21
        L20:
            r4 = 0
        L21:
            r6 = 2
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L34
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r1 = 21
            if (r0 < r1) goto L34
            androidx.core.widget.NestedScrollView r0 = r8.f69751h0
            r1 = 1
            r0.setClipToOutline(r1)
        L34:
            if (r5 == 0) goto L3c
            android.widget.LinearLayout r8 = r8.f69752i0
            float r0 = (float) r4
            I2.f.c(r8, r0)
        L3c:
            return
        L3d:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L3d
            throw r0
    }

    @Override // p338q8.C1
    public final void o0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 0
            r4.m0(r0, r5)
            r4.f69694g0 = r5
            monitor-enter(r4)
            long r0 = r4.f69753j0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f69753j0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 297(0x129, float:4.16E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69753j0     // Catch: java.lang.Throwable -> Lc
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
            r2.f69753j0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
