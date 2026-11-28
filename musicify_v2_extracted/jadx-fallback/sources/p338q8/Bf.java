package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Bf extends p338q8.AbstractC5816b0 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69677b0 = null;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final android.widget.LinearLayout f69678Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f69679a0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Bf.f69677b0 = r0
            r1 = 2131364595(0x7f0a0af3, float:1.8349032E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131363657(0x7f0a0749, float:1.834713E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131362277(0x7f0a01e5, float:1.834433E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131364179(0x7f0a0953, float:1.8348188E38)
            r2 = 6
            r0.put(r1, r2)
            r1 = 2131362004(0x7f0a00d4, float:1.8343776E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362161(0x7f0a0171, float:1.8344095E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131363397(0x7f0a0645, float:1.8346602E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363398(0x7f0a0646, float:1.8346604E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    public Bf(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            android.util.SparseIntArray r0 = p338q8.Bf.f69677b0
            r1 = 11
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r2, r0)
            r1 = 0
            r1 = r0[r1]
            com.google.android.material.appbar.AppBarLayout r1 = (com.google.android.material.appbar.AppBarLayout) r1
            r3 = 7
            r3 = r0[r3]
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            r3 = 8
            r3 = r0[r3]
            androidx.recyclerview.widget.RecyclerView r3 = (androidx.recyclerview.widget.RecyclerView) r3
            r3 = 5
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r3 = 9
            r3 = r0[r3]
            com.apple.android.music.common.views.AutosizeTextView r3 = (com.apple.android.music.common.views.AutosizeTextView) r3
            r3 = 10
            r3 = r0[r3]
            androidx.appcompat.widget.SwitchCompat r3 = (androidx.appcompat.widget.SwitchCompat) r3
            r3 = 1
            r3 = r0[r3]
            com.apple.android.music.common.views.AutosizeTextView r3 = (com.apple.android.music.common.views.AutosizeTextView) r3
            r4 = 4
            r4 = r0[r4]
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r4 = 6
            r4 = r0[r4]
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r4 = 3
            r4 = r0[r4]
            androidx.appcompat.widget.Toolbar r4 = (androidx.appcompat.widget.Toolbar) r4
            r5.<init>(r6, r7, r1, r3)
            r3 = -1
            r5.f69679a0 = r3
            java.lang.Object r6 = r5.f71882X
            com.google.android.material.appbar.AppBarLayout r6 = (com.google.android.material.appbar.AppBarLayout) r6
            r6.setTag(r2)
            java.lang.Object r6 = r5.f71883Y
            com.apple.android.music.common.views.AutosizeTextView r6 = (com.apple.android.music.common.views.AutosizeTextView) r6
            r6.setTag(r2)
            r6 = 2
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f69678Z = r6
            r6.setTag(r2)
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
    public final boolean j0(int r1, java.lang.Object r2) {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r6 = this;
            monitor-enter(r6)
            long r0 = r6.f69679a0     // Catch: java.lang.Throwable -> L4b
            r2 = 0
            r6.f69679a0 = r2     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L4b
            r4 = 1
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r6.f71883Y
            com.apple.android.music.common.views.AutosizeTextView r0 = (com.apple.android.music.common.views.AutosizeTextView) r0
            android.content.res.Resources r1 = r0.getResources()
            r2 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r1 = r1.getDimension(r2)
            p338q8.G0.z(r0, r1)
            java.lang.Object r0 = r6.f71883Y
            com.apple.android.music.common.views.AutosizeTextView r0 = (com.apple.android.music.common.views.AutosizeTextView) r0
            android.content.res.Resources r1 = r0.getResources()
            float r1 = r1.getDimension(r2)
            p338q8.G0.y(r0, r1)
            android.widget.LinearLayout r0 = r6.f69678Z
            android.content.res.Resources r1 = r0.getResources()
            float r1 = r1.getDimension(r2)
            p338q8.G0.z(r0, r1)
            android.widget.LinearLayout r6 = r6.f69678Z
            android.content.res.Resources r0 = r6.getResources()
            float r0 = r0.getDimension(r2)
            p338q8.G0.y(r6, r0)
        L4a:
            return
        L4b:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L4b
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69679a0     // Catch: java.lang.Throwable -> Lc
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
            r2.f69679a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
