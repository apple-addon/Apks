package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class F extends p338q8.AbstractC6136u {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f69892Z = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69893a0 = null;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final p338q8.Vf f69894X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f69895Y;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 9
            r0.<init>(r1)
            p338q8.F.f69892Z = r0
            java.lang.String r1 = "view_loader_include"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 1
            int[] r2 = new int[]{r2}
            r3 = 2131560360(0x7f0d07a8, float:1.874609E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.F.f69893a0 = r0
            r1 = 2131362814(0x7f0a03fe, float:1.834542E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 16908298(0x102000a, float:2.3877257E-38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131364011(0x7f0a08ab, float:1.8347847E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131363457(0x7f0a0681, float:1.8346723E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364013(0x7f0a08ad, float:1.8347851E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131364012(0x7f0a08ac, float:1.834785E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131363472(0x7f0a0690, float:1.8346754E38)
            r2 = 8
            r0.put(r1, r2)
            return
    }

    public F(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.F.f69892Z
            android.util.SparseIntArray r1 = p338q8.F.f69893a0
            r2 = 9
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r5, r6, r2, r0, r1)
            r1 = 2
            r1 = r0[r1]
            android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1
            r1 = 5
            r1 = r0[r1]
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r1 = 8
            r1 = r0[r1]
            com.apple.android.music.common.views.ButtonsBottomBar r1 = (com.apple.android.music.common.views.ButtonsBottomBar) r1
            r1 = 3
            r1 = r0[r1]
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
            r1 = 4
            r1 = r0[r1]
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r1 = 7
            r1 = r0[r1]
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            r1 = 6
            r1 = r0[r1]
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            r1 = 0
            r4.<init>(r5, r6, r1)
            r2 = -1
            r4.f69895Y = r2
            r5 = 1
            r5 = r0[r5]
            q8.Vf r5 = (p338q8.Vf) r5
            r4.f69894X = r5
            if (r5 == 0) goto L41
            r5.l = r4
        L41:
            r5 = r0[r1]
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            r0 = 0
            r5.setTag(r0)
            r5 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r5, r4)
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r1, java.lang.Object r2) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r2 = this;
            monitor-enter(r2)
            r0 = 0
            r2.f69895Y = r0     // Catch: java.lang.Throwable -> Lc
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            q8.Vf r2 = r2.f69894X
            r2.m()
            return
        Lc:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69895Y     // Catch: java.lang.Throwable -> Lc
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
            q8.Vf r4 = r4.f69894X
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
            r0 = 1
            r2.f69895Y = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Vf r0 = r2.f69894X
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
