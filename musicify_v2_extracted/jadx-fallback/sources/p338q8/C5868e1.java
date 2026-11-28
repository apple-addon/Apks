package p338q8;

/* JADX INFO: renamed from: q8.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5868e1 extends p338q8.AbstractC5851d1 implements U8.b.a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72211b0 = null;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final android.widget.LinearLayout f72212Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final U8.b f72213Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f72214a0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5868e1.f72211b0 = r0
            r1 = 2131362209(0x7f0a01a1, float:1.8344192E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131364567(0x7f0a0ad7, float:1.8348975E38)
            r2 = 2
            r0.put(r1, r2)
            return
    }

    public C5868e1(androidx.databinding.f r7, android.view.View r8) {
            r6 = this;
            android.util.SparseIntArray r0 = p338q8.C5868e1.f72211b0
            r1 = 3
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r7, r8, r1, r2, r0)
            r1 = 1
            r3 = r0[r1]
            com.google.android.material.card.MaterialCardView r3 = (com.google.android.material.card.MaterialCardView) r3
            r3 = 2
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r3 = 0
            r6.<init>(r7, r8, r3)
            r4 = -1
            r6.f72214a0 = r4
            r7 = r0[r3]
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            r6.f72212Y = r7
            r7.setTag(r2)
            r7 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r8.setTag(r7, r6)
            U8.b r7 = new U8.b
            r7.<init>(r6, r1)
            r6.f72213Z = r7
            r6.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // U8.b.a
    public final void a(android.view.View r1, int r2) {
            r0 = this;
            com.apple.android.music.player.e1 r0 = r0.f72106X
            if (r0 == 0) goto L12
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            java.lang.String r1 = "Media Picker is WIP"
            r2 = 0
            android.widget.Toast r0 = android.widget.Toast.makeText(r0, r1, r2)
            r0.show()
        L12:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 95
            r1 = 1
            if (r0 != r3) goto Lb
            com.apple.android.music.player.e1 r4 = (com.apple.android.music.player.e1) r4
            r2.o0(r4)
            return r1
        Lb:
            r2 = 213(0xd5, float:2.98E-43)
            if (r2 != r3) goto L15
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r4.getClass()
            return r1
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r6 = this;
            monitor-enter(r6)
            long r0 = r6.f72214a0     // Catch: java.lang.Throwable -> L17
            r2 = 0
            r6.f72214a0 = r2     // Catch: java.lang.Throwable -> L17
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L17
            r4 = 4
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L16
            android.widget.LinearLayout r0 = r6.f72212Y
            U8.b r6 = r6.f72213Z
            r0.setOnClickListener(r6)
        L16:
            return
        L17:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L17
            throw r0
    }

    @Override // p338q8.AbstractC5851d1
    public final void o0(com.apple.android.music.player.e1 r5) {
            r4 = this;
            r4.f72106X = r5
            monitor-enter(r4)
            long r0 = r4.f72214a0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f72214a0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 95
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
            long r0 = r4.f72214a0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72214a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
