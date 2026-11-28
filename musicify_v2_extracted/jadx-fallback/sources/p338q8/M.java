package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M extends p338q8.L {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final android.util.SparseIntArray f70459Z = null;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public long f70460Y;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.M.f70459Z = r0
            r1 = 2131362655(0x7f0a035f, float:1.8345097E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131363440(0x7f0a0670, float:1.8346689E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131363441(0x7f0a0671, float:1.834669E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131362225(0x7f0a01b1, float:1.8344225E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    public M(androidx.databinding.f r6, android.view.View[] r7) {
            r5 = this;
            android.util.SparseIntArray r0 = p338q8.M.f70459Z
            r1 = 6
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.G(r6, r7, r1, r0)
            r1 = 0
            r2 = r7[r1]
            r3 = 1
            r3 = r0[r3]
            com.apple.android.music.common.views.Loader r3 = (com.apple.android.music.common.views.Loader) r3
            r4 = 5
            r4 = r0[r4]
            com.apple.android.music.common.views.ButtonsBottomBar r4 = (com.apple.android.music.common.views.ButtonsBottomBar) r4
            r4 = 2
            r4 = r0[r4]
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r4 = 3
            r4 = r0[r4]
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r4 = 4
            r4 = r0[r4]
            com.apple.android.music.common.views.CustomEditText r4 = (com.apple.android.music.common.views.CustomEditText) r4
            r5.<init>(r6, r2, r3)
            r2 = -1
            r5.f70460Y = r2
            java.lang.Object r6 = r5.f70402X
            com.apple.android.music.common.views.Loader r6 = (com.apple.android.music.common.views.Loader) r6
            r2 = 0
            r6.setTag(r2)
            r6 = r0[r1]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r2)
            r5.i0(r7)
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
            r2.f70460Y = r0     // Catch: java.lang.Throwable -> L7
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7
            return
        L7:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L7
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70460Y     // Catch: java.lang.Throwable -> Lc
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
            r0 = 1
            r2.f70460Y = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
