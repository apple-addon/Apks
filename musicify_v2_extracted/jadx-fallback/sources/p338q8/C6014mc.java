package p338q8;

/* JADX INFO: renamed from: q8.mc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6014mc extends p338q8.AbstractC5997lc {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72972f0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f72973e0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6014mc.f72972f0 = r0
            r1 = 2131364244(0x7f0a0994, float:1.834832E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131364243(0x7f0a0993, float:1.8348318E38)
            r2 = 2
            r0.put(r1, r2)
            r1 = 2131362172(0x7f0a017c, float:1.8344117E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131362175(0x7f0a017f, float:1.8344123E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131364248(0x7f0a0998, float:1.8348328E38)
            r2 = 5
            r0.put(r1, r2)
            r1 = 2131362603(0x7f0a032b, float:1.8344991E38)
            r2 = 6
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
            r11 = this;
            monitor-enter(r11)
            long r0 = r11.f72973e0     // Catch: java.lang.Throwable -> L49
            r2 = 0
            r11.f72973e0 = r2     // Catch: java.lang.Throwable -> L49
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L49
            java.lang.Float r4 = r11.f72912d0
            r5 = 3
            long r7 = r0 & r5
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 0
            if (r7 == 0) goto L21
            if (r4 != 0) goto L16
            r8 = 1
        L16:
            if (r7 == 0) goto L21
            if (r8 == 0) goto L1e
            r9 = 8
        L1c:
            long r0 = r0 | r9
            goto L21
        L1e:
            r9 = 4
            goto L1c
        L21:
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L3b
            if (r8 == 0) goto L36
            android.widget.RelativeLayout r1 = r11.f72909a0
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
            android.widget.RelativeLayout r0 = r11.f72909a0
            I2.f.e(r0, r1)
            android.widget.RelativeLayout r11 = r11.f72909a0
            I2.f.d(r11, r1)
        L48:
            return
        L49:
            r0 = move-exception
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L49
            throw r0
    }

    @Override // p338q8.AbstractC5997lc
    public final void o0(java.lang.Float r5) {
            r4 = this;
            r4.f72912d0 = r5
            monitor-enter(r4)
            long r0 = r4.f72973e0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f72973e0 = r0     // Catch: java.lang.Throwable -> L14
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
            long r0 = r4.f72973e0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72973e0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
