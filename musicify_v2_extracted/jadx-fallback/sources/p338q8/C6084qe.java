package p338q8;

/* JADX INFO: renamed from: q8.qe, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6084qe extends p338q8.AbstractC6067pe {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73314e0 = null;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f73315d0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6084qe.f73314e0 = r0
            r1 = 2131362642(0x7f0a0352, float:1.834507E38)
            r2 = 4
            r0.put(r1, r2)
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
            r1 = 26
            if (r1 != r5) goto L1c
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f73224c0 = r6
            monitor-enter(r4)
            long r5 = r4.f73315d0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f73315d0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 211(0xd3, float:2.96E-43)
            if (r1 != r5) goto L37
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f73223b0 = r6
            monitor-enter(r4)
            long r5 = r4.f73315d0     // Catch: java.lang.Throwable -> L34
            r2 = 2
            long r5 = r5 | r2
            r4.f73315d0 = r5     // Catch: java.lang.Throwable -> L34
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L34:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L34
            throw r5
        L37:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r9 = this;
            monitor-enter(r9)
            long r0 = r9.f73315d0     // Catch: java.lang.Throwable -> L6c
            r2 = 0
            r9.f73315d0 = r2     // Catch: java.lang.Throwable -> L6c
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L6c
            java.lang.Integer r4 = r9.f73224c0
            java.lang.Boolean r5 = r9.f73223b0
            r6 = 7
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L5f
            androidx.constraintlayout.widget.ConstraintLayout r6 = r9.f73219X
            p338q8.T1.f(r6, r5, r4)
            com.apple.android.music.common.views.CustomTextView r6 = r9.f73220Y
            p338q8.T1.k(r6, r5, r4)
            com.apple.android.music.common.views.TintableImageView r6 = r9.f73222a0
            java.lang.String r7 = "view"
            kotlin.jvm.internal.l.g(r6, r7)
            android.content.Context r7 = r6.getContext()
            java.lang.String r8 = "getContext(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            if (r5 != 0) goto L37
            r4 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r4 = r7.getColor(r4)
            goto L58
        L37:
            int[][] r7 = p258m7.d.l
            boolean r7 = r5.booleanValue()
            m7.d r7 = m7.d.b.a(r7)
            java.lang.String r8 = "it"
            kotlin.jvm.internal.l.g(r7, r8)
            int r7 = r7.f65124a
            if (r4 == 0) goto L57
            int r4 = r4.intValue()
            boolean r8 = r5.booleanValue()
            int r4 = com.apple.android.music.utils.F.a(r4, r7, r8)
            goto L58
        L57:
            r4 = r7
        L58:
            android.content.res.ColorStateList r4 = android.content.res.ColorStateList.valueOf(r4)
            r6.setImageTintList(r4)
        L5f:
            r6 = 6
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L6b
            com.apple.android.music.common.views.CustomTextView r9 = r9.f73221Z
            p338q8.T1.j(r9, r5)
        L6b:
            return
        L6c:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L6c
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73315d0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 4
            r2.f73315d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
