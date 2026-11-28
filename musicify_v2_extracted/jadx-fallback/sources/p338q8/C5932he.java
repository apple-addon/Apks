package p338q8;

/* JADX INFO: renamed from: q8.he, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5932he extends p338q8.AbstractC5915ge {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72561g0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f72562f0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5932he.f72561g0 = r0
            r1 = 2131363376(0x7f0a0630, float:1.834656E38)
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
            r0 = 186(0xba, float:2.6E-43)
            r1 = 1
            if (r0 != r5) goto Lb
            java.lang.Float r6 = (java.lang.Float) r6
            r6.getClass()
            return r1
        Lb:
            r0 = 224(0xe0, float:3.14E-43)
            if (r0 != r5) goto L2a
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72475e0 = r5
            monitor-enter(r4)
            long r5 = r4.f72562f0     // Catch: java.lang.Throwable -> L27
            r2 = 2
            long r5 = r5 | r2
            r4.f72562f0 = r5     // Catch: java.lang.Throwable -> L27
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L27
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L27:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L27
            throw r5
        L2a:
            r0 = 190(0xbe, float:2.66E-43)
            if (r0 != r5) goto L45
            java.lang.String r6 = (java.lang.String) r6
            r4.f72473c0 = r6
            monitor-enter(r4)
            long r5 = r4.f72562f0     // Catch: java.lang.Throwable -> L42
            r2 = 4
            long r5 = r5 | r2
            r4.f72562f0 = r5     // Catch: java.lang.Throwable -> L42
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L42
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L42:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L42
            throw r5
        L45:
            r0 = 223(0xdf, float:3.12E-43)
            if (r0 != r5) goto L64
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72474d0 = r5
            monitor-enter(r4)
            long r5 = r4.f72562f0     // Catch: java.lang.Throwable -> L61
            r2 = 8
            long r5 = r5 | r2
            r4.f72562f0 = r5     // Catch: java.lang.Throwable -> L61
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L61
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L61:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L61
            throw r5
        L64:
            r0 = 26
            if (r0 != r5) goto L6b
            java.lang.String r6 = (java.lang.String) r6
            return r1
        L6b:
            r0 = 441(0x1b9, float:6.18E-43)
            if (r0 != r5) goto L86
            java.lang.String r6 = (java.lang.String) r6
            r4.f72471a0 = r6
            monitor-enter(r4)
            long r5 = r4.f72562f0     // Catch: java.lang.Throwable -> L83
            r2 = 32
            long r5 = r5 | r2
            r4.f72562f0 = r5     // Catch: java.lang.Throwable -> L83
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L83
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L83:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L83
            throw r5
        L86:
            r0 = 424(0x1a8, float:5.94E-43)
            if (r0 != r5) goto La1
            java.lang.String r6 = (java.lang.String) r6
            r4.f72472b0 = r6
            monitor-enter(r4)
            long r5 = r4.f72562f0     // Catch: java.lang.Throwable -> L9e
            r2 = 64
            long r5 = r5 | r2
            r4.f72562f0 = r5     // Catch: java.lang.Throwable -> L9e
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L9e
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L9e:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L9e
            throw r5
        La1:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f72562f0     // Catch: java.lang.Throwable -> L63
            r4 = 0
            r1.f72562f0 = r4     // Catch: java.lang.Throwable -> L63
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L63
            boolean r0 = r1.f72475e0
            java.lang.String r8 = r1.f72473c0
            boolean r6 = r1.f72474d0
            java.lang.String r7 = r1.f72471a0
            java.lang.String r9 = r1.f72472b0
            r10 = 170(0xaa, double:8.4E-322)
            long r10 = r10 & r2
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 132(0x84, double:6.5E-322)
            long r11 = r11 & r2
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 192(0xc0, double:9.5E-322)
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L2a
            com.apple.android.music.common.views.CustomTextView r12 = r1.f72468X
            I2.e.a(r12, r9)
        L2a:
            r12 = 160(0xa0, double:7.9E-322)
            long r12 = r12 & r2
            int r9 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r9 == 0) goto L36
            com.apple.android.music.common.views.CustomTextView r9 = r1.f72469Y
            I2.e.a(r9, r7)
        L36:
            if (r10 == 0) goto L3d
            com.apple.android.music.common.views.CustomTextView r9 = r1.f72469Y
            p338q8.T1.a(r9, r6, r0, r7)
        L3d:
            r6 = 128(0x80, double:6.3E-322)
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L4c
            com.apple.android.music.common.CustomImageView r0 = r1.f72470Z
            r2 = 1071877689(0x3fe38e39, float:1.7777778)
            r0.setAspectRatio(r2)
        L4c:
            if (r11 == 0) goto L62
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f72470Z
            j7.a r12 = p199j7.a.SPECIFIC_RECTANGLE
            r13 = 0
            r14 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r15 = 0
            r16 = 0
            p338q8.G0.n(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L62:
            return
        L63:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L63
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72562f0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 128(0x80, double:6.3E-322)
            r2.f72562f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
