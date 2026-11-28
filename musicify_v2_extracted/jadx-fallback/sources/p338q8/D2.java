package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D2 extends p338q8.C2 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69754c0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f69755b0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.D2.f69754c0 = r0
            r1 = 2131363982(0x7f0a088e, float:1.8347788E38)
            r2 = 2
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
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 181(0xb5, float:2.54E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Float r4 = (java.lang.Float) r4
            r2.o0(r4)
            return r1
        Lb:
            r2 = 310(0x136, float:4.34E-43)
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
            r11 = this;
            monitor-enter(r11)
            long r0 = r11.f69755b0     // Catch: java.lang.Throwable -> L49
            r2 = 0
            r11.f69755b0 = r2     // Catch: java.lang.Throwable -> L49
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L49
            java.lang.Float r4 = r11.f69698a0
            r5 = 5
            long r7 = r0 & r5
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 0
            if (r7 == 0) goto L21
            if (r4 != 0) goto L16
            r8 = 1
        L16:
            if (r7 == 0) goto L21
            if (r8 == 0) goto L1e
            r9 = 16
        L1c:
            long r0 = r0 | r9
            goto L21
        L1e:
            r9 = 8
            goto L1c
        L21:
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L3b
            if (r8 == 0) goto L36
            com.google.android.material.tabs.TabLayout r1 = r11.f69697Z
            android.content.res.Resources r1 = r1.getResources()
            r2 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r1 = r1.getDimension(r2)
            goto L3c
        L36:
            float r1 = r4.floatValue()
            goto L3c
        L3b:
            r1 = 0
        L3c:
            if (r0 == 0) goto L48
            com.google.android.material.tabs.TabLayout r0 = r11.f69697Z
            I2.f.e(r0, r1)
            com.google.android.material.tabs.TabLayout r11 = r11.f69697Z
            I2.f.d(r11, r1)
        L48:
            return
        L49:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L49
            throw r0
    }

    @Override // p338q8.C2
    public final void o0(java.lang.Float r5) {
            r4 = this;
            r4.f69698a0 = r5
            monitor-enter(r4)
            long r0 = r4.f69755b0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f69755b0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 181(0xb5, float:2.54E-43)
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
            long r0 = r4.f69755b0     // Catch: java.lang.Throwable -> Lc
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
            r2.f69755b0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
