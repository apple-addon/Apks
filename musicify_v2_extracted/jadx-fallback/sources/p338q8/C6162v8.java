package p338q8;

/* JADX INFO: renamed from: q8.v8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6162v8 extends p338q8.AbstractC6145u8 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73700c0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f73701b0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6162v8.f73700c0 = r0
            r1 = 2131362172(0x7f0a017c, float:1.8344117E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131362175(0x7f0a017f, float:1.8344123E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131364242(0x7f0a0992, float:1.8348316E38)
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
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 181(0xb5, float:2.54E-43)
            if (r0 != r2) goto Lb
            java.lang.Float r3 = (java.lang.Float) r3
            r1.o0(r3)
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f73701b0     // Catch: java.lang.Throwable -> L60
            r2 = 0
            r13.f73701b0 = r2     // Catch: java.lang.Throwable -> L60
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L60
            java.lang.Float r4 = r13.f73631a0
            r5 = 3
            long r7 = r0 & r5
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 2131165498(0x7f07013a, float:1.7945215E38)
            r9 = 0
            r10 = 0
            if (r7 == 0) goto L35
            if (r4 != 0) goto L1a
            r9 = 1
        L1a:
            if (r7 == 0) goto L25
            if (r9 == 0) goto L22
            r11 = 40
        L20:
            long r0 = r0 | r11
            goto L25
        L22:
            r11 = 20
            goto L20
        L25:
            if (r9 == 0) goto L32
            android.widget.RelativeLayout r7 = r13.f73630Z
            android.content.res.Resources r7 = r7.getResources()
            float r7 = r7.getDimension(r8)
            goto L36
        L32:
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L36
        L35:
            r7 = r10
        L36:
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L4e
            if (r9 == 0) goto L49
            android.widget.RelativeLayout r1 = r13.f73630Z
            android.content.res.Resources r1 = r1.getResources()
            float r1 = r1.getDimension(r8)
        L47:
            r10 = r1
            goto L4e
        L49:
            float r1 = r4.floatValue()
            goto L47
        L4e:
            if (r0 == 0) goto L5f
            android.widget.RelativeLayout r0 = r13.f73630Z
            p338q8.I8.z(r0, r10)
            android.widget.RelativeLayout r0 = r13.f73630Z
            p338q8.I8.y(r0, r10)
            android.widget.RelativeLayout r13 = r13.f73630Z
            p338q8.G0.q(r13, r7)
        L5f:
            return
        L60:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L60
            throw r0
    }

    @Override // p338q8.AbstractC6145u8
    public final void o0(java.lang.Float r5) {
            r4 = this;
            r4.f73631a0 = r5
            monitor-enter(r4)
            long r0 = r4.f73701b0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f73701b0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f73701b0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73701b0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
