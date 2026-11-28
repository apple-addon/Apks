package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Xc extends p338q8.Wc {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f71575Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r2) goto Lb
            java.lang.String r3 = (java.lang.String) r3
            r1.setTitle(r3)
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
            long r0 = r8.f71575Z     // Catch: java.lang.Throwable -> L55
            r2 = 0
            r8.f71575Z = r2     // Catch: java.lang.Throwable -> L55
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L55
            java.lang.String r4 = r8.f71453Y
            r5 = 3
            long r5 = r5 & r0
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            r6 = 2
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L4d
            com.apple.android.music.common.views.CustomTextView r0 = r8.f71452X
            android.view.View r1 = r8.f30564d
            android.content.Context r1 = r1.getContext()
            android.view.animation.PathInterpolator r2 = p338q8.T1.f71163a
            java.lang.String r2 = "view"
            kotlin.jvm.internal.l.g(r0, r2)
            java.lang.String r2 = "context"
            kotlin.jvm.internal.l.g(r1, r2)
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            if (r2 == 0) goto L45
            com.apple.android.music.utils.i r3 = com.apple.android.music.utils.C4153i.f51285a
            O1.e r1 = Nj.C1727u0.b(r1)
            float r3 = p446w0.k6.f79333a
            float r1 = r1.f14394a
            float r1 = r1 * r3
            int r1 = p347qi.a.b(r1)
            r2.height = r1
            r0.setLayoutParams(r2)
            goto L4d
        L45:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r8.<init>(r0)
            throw r8
        L4d:
            if (r5 == 0) goto L54
            com.apple.android.music.common.views.CustomTextView r8 = r8.f71452X
            I2.e.a(r8, r4)
        L54:
            return
        L55:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L55
            throw r0
    }

    @Override // p338q8.Wc
    public final void setTitle(java.lang.String r5) {
            r4 = this;
            r4.f71453Y = r5
            monitor-enter(r4)
            long r0 = r4.f71575Z     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f71575Z = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 441(0x1b9, float:6.18E-43)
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
            long r0 = r4.f71575Z     // Catch: java.lang.Throwable -> Lc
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
            r2.f71575Z = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
