package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Sf extends p338q8.Rf {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71139h0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.widget.FrameLayout f71140f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71141g0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Sf.f71139h0 = r0
            r1 = 2131362582(0x7f0a0316, float:1.8344949E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131362532(0x7f0a02e4, float:1.8344847E38)
            r2 = 2
            r0.put(r1, r2)
            return
    }

    public Sf(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            android.util.SparseIntArray r0 = p338q8.Sf.f71139h0
            r1 = 3
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r2, r0)
            androidx.databinding.p r1 = new androidx.databinding.p
            r3 = 2
            r3 = r0[r3]
            android.view.ViewStub r3 = (android.view.ViewStub) r3
            r1.<init>(r3)
            androidx.databinding.p r3 = new androidx.databinding.p
            r4 = 1
            r4 = r0[r4]
            android.view.ViewStub r4 = (android.view.ViewStub) r4
            r3.<init>(r4)
            r5.<init>(r6, r7, r1, r3)
            r3 = -1
            r5.f71141g0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            androidx.databinding.p r6 = r5.f71039X
            r6.f30598e = r5
            androidx.databinding.p r6 = r5.f71040Y
            r6.f30598e = r5
            r6 = 0
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r5.f71140f0 = r6
            r6.setTag(r2)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.BaseContentItem r5 = (com.apple.android.music.model.BaseContentItem) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f71141g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71141g0 = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            r2 = 1
            return r2
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f71043b0 = r6
            monitor-enter(r5)
            long r6 = r5.f71141g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71141g0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 13
            if (r1 != r6) goto L3f
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f71044c0 = r6
            monitor-enter(r5)
            long r6 = r5.f71141g0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f71141g0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L49
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.getClass()
            return r0
        L49:
            r1 = 343(0x157, float:4.8E-43)
            if (r1 != r6) goto L68
            java.lang.Float r7 = (java.lang.Float) r7
            float r6 = r7.floatValue()
            r5.f71045d0 = r6
            monitor-enter(r5)
            long r6 = r5.f71141g0     // Catch: java.lang.Throwable -> L65
            r2 = 16
            long r6 = r6 | r2
            r5.f71141g0 = r6     // Catch: java.lang.Throwable -> L65
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L65
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L65:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L65
            throw r6
        L68:
            r1 = 233(0xe9, float:3.27E-43)
            if (r1 != r6) goto L72
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.getClass()
            return r0
        L72:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L91
            com.apple.android.music.model.BaseContentItem r7 = (com.apple.android.music.model.BaseContentItem) r7
            r5.n0(r1, r7)
            r5.f71041Z = r7
            monitor-enter(r5)
            long r6 = r5.f71141g0     // Catch: java.lang.Throwable -> L8e
            r3 = 1
            long r6 = r6 | r3
            r5.f71141g0 = r6     // Catch: java.lang.Throwable -> L8e
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L8e
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L8e:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L8e
            throw r6
        L91:
            r2 = 202(0xca, float:2.83E-43)
            if (r2 != r6) goto L9b
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r7.getClass()
            return r0
        L9b:
            r2 = 262(0x106, float:3.67E-43)
            if (r2 != r6) goto Lba
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f71046e0 = r6
            monitor-enter(r5)
            long r6 = r5.f71141g0     // Catch: java.lang.Throwable -> Lb7
            r3 = 128(0x80, double:6.3E-322)
            long r6 = r6 | r3
            r5.f71141g0 = r6     // Catch: java.lang.Throwable -> Lb7
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb7
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        Lb7:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb7
            throw r6
        Lba:
            r2 = 95
            if (r2 != r6) goto Ld5
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71042a0 = r7
            monitor-enter(r5)
            long r6 = r5.f71141g0     // Catch: java.lang.Throwable -> Ld2
            r3 = 256(0x100, double:1.265E-321)
            long r6 = r6 | r3
            r5.f71141g0 = r6     // Catch: java.lang.Throwable -> Ld2
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Ld2
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        Ld2:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Ld2
            throw r6
        Ld5:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r24 = this;
            r1 = r24
            monitor-enter(r24)
            long r2 = r1.f71141g0     // Catch: java.lang.Throwable -> L1af
            r4 = 0
            r1.f71141g0 = r4     // Catch: java.lang.Throwable -> L1af
            monitor-exit(r24)     // Catch: java.lang.Throwable -> L1af
            boolean r0 = r1.f71043b0
            boolean r6 = r1.f71044c0
            float r7 = r1.f71045d0
            com.apple.android.music.model.BaseContentItem r8 = r1.f71041Z
            boolean r9 = r1.f71046e0
            com.apple.android.music.common.R0 r10 = r1.f71042a0
            r11 = 535(0x217, double:2.643E-321)
            long r13 = r2 & r11
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 8
            r15 = 0
            if (r13 == 0) goto L59
            boolean r16 = com.apple.android.music.common.TrackActionButton.j(r8, r0, r6, r7)
            boolean r17 = com.apple.android.music.common.TrackActionButton.k(r8, r0, r6, r7)
            if (r13 == 0) goto L36
            if (r16 == 0) goto L33
            r18 = 32768(0x8000, double:1.61895E-319)
        L30:
            long r2 = r2 | r18
            goto L36
        L33:
            r18 = 16384(0x4000, double:8.095E-320)
            goto L30
        L36:
            long r18 = r2 & r11
            int r13 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r13 == 0) goto L46
            if (r17 == 0) goto L43
            r18 = 8192(0x2000, double:4.0474E-320)
        L40:
            long r2 = r2 | r18
            goto L46
        L43:
            r18 = 4096(0x1000, double:2.0237E-320)
            goto L40
        L46:
            if (r16 == 0) goto L4a
            r13 = r15
            goto L4b
        L4a:
            r13 = r14
        L4b:
            if (r17 == 0) goto L50
            r16 = r15
            goto L52
        L50:
            r16 = r14
        L52:
            r22 = r4
            r4 = r16
            r16 = r22
            goto L5d
        L59:
            r16 = r4
            r4 = r15
            r13 = r4
        L5d:
            r18 = 640(0x280, double:3.16E-321)
            long r20 = r2 & r18
            int r5 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r5 == 0) goto L73
            if (r5 == 0) goto L71
            if (r9 == 0) goto L6e
            r20 = 2048(0x800, double:1.012E-320)
        L6b:
            long r2 = r2 | r20
            goto L71
        L6e:
            r20 = 1024(0x400, double:5.06E-321)
            goto L6b
        L71:
            if (r9 == 0) goto L74
        L73:
            r14 = r15
        L74:
            r20 = 768(0x300, double:3.794E-321)
            long r20 = r2 & r20
            int r5 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            long r11 = r11 & r2
            int r9 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r9 == 0) goto L9d
            androidx.databinding.p r9 = r1.f71039X
            boolean r9 = r9.a()
            if (r9 != 0) goto L8e
            androidx.databinding.p r9 = r1.f71039X
            android.view.ViewStub r9 = r9.f30594a
            r9.setVisibility(r4)
        L8e:
            androidx.databinding.p r4 = r1.f71040Y
            boolean r4 = r4.a()
            if (r4 != 0) goto L9d
            androidx.databinding.p r4 = r1.f71040Y
            android.view.ViewStub r4 = r4.f30594a
            r4.setVisibility(r13)
        L9d:
            r11 = 513(0x201, double:2.535E-321)
            long r11 = r11 & r2
            int r4 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r4 == 0) goto Lc4
            androidx.databinding.p r4 = r1.f71039X
            boolean r4 = r4.a()
            r9 = 344(0x158, float:4.82E-43)
            if (r4 == 0) goto Lb5
            androidx.databinding.p r4 = r1.f71039X
            androidx.databinding.ViewDataBinding r4 = r4.f30595b
            r4.j0(r9, r8)
        Lb5:
            androidx.databinding.p r4 = r1.f71040Y
            boolean r4 = r4.a()
            if (r4 == 0) goto Lc4
            androidx.databinding.p r4 = r1.f71040Y
            androidx.databinding.ViewDataBinding r4 = r4.f30595b
            r4.j0(r9, r8)
        Lc4:
            if (r5 == 0) goto Le6
            androidx.databinding.p r4 = r1.f71039X
            boolean r4 = r4.a()
            r5 = 95
            if (r4 == 0) goto Ld7
            androidx.databinding.p r4 = r1.f71039X
            androidx.databinding.ViewDataBinding r4 = r4.f30595b
            r4.j0(r5, r10)
        Ld7:
            androidx.databinding.p r4 = r1.f71040Y
            boolean r4 = r4.a()
            if (r4 == 0) goto Le6
            androidx.databinding.p r4 = r1.f71040Y
            androidx.databinding.ViewDataBinding r4 = r4.f30595b
            r4.j0(r5, r10)
        Le6:
            r4 = 514(0x202, double:2.54E-321)
            long r4 = r4 & r2
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 == 0) goto L115
            androidx.databinding.p r4 = r1.f71039X
            boolean r4 = r4.a()
            r5 = 219(0xdb, float:3.07E-43)
            if (r4 == 0) goto L102
            androidx.databinding.p r4 = r1.f71039X
            androidx.databinding.ViewDataBinding r4 = r4.f30595b
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            r4.j0(r5, r9)
        L102:
            androidx.databinding.p r4 = r1.f71040Y
            boolean r4 = r4.a()
            if (r4 == 0) goto L115
            androidx.databinding.p r4 = r1.f71040Y
            androidx.databinding.ViewDataBinding r4 = r4.f30595b
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r4.j0(r5, r0)
        L115:
            r4 = 516(0x204, double:2.55E-321)
            long r4 = r4 & r2
            int r0 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r0 == 0) goto L144
            androidx.databinding.p r0 = r1.f71039X
            boolean r0 = r0.a()
            r4 = 13
            if (r0 == 0) goto L131
            androidx.databinding.p r0 = r1.f71039X
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r6)
            r0.j0(r4, r5)
        L131:
            androidx.databinding.p r0 = r1.f71040Y
            boolean r0 = r0.a()
            if (r0 == 0) goto L144
            androidx.databinding.p r0 = r1.f71040Y
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r6)
            r0.j0(r4, r5)
        L144:
            r4 = 528(0x210, double:2.61E-321)
            long r4 = r4 & r2
            int r0 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r0 == 0) goto L173
            androidx.databinding.p r0 = r1.f71039X
            boolean r0 = r0.a()
            r4 = 343(0x157, float:4.8E-43)
            if (r0 == 0) goto L160
            androidx.databinding.p r0 = r1.f71039X
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Float r5 = java.lang.Float.valueOf(r7)
            r0.j0(r4, r5)
        L160:
            androidx.databinding.p r0 = r1.f71040Y
            boolean r0 = r0.a()
            if (r0 == 0) goto L173
            androidx.databinding.p r0 = r1.f71040Y
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            java.lang.Float r5 = java.lang.Float.valueOf(r7)
            r0.j0(r4, r5)
        L173:
            r4 = 512(0x200, double:2.53E-321)
            long r4 = r4 & r2
            int r0 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r0 == 0) goto L17f
            android.widget.FrameLayout r0 = r1.f71140f0
            r0.setClickable(r15)
        L17f:
            long r4 = r2 & r18
            int r0 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r0 == 0) goto L18a
            android.widget.FrameLayout r0 = r1.f71140f0
            r0.setVisibility(r14)
        L18a:
            r4 = 517(0x205, double:2.554E-321)
            long r2 = r2 & r4
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L19c
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            android.widget.FrameLayout r2 = r1.f71140f0
            r0.h(r2, r8)
        L19c:
            androidx.databinding.p r0 = r1.f71039X
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            if (r0 == 0) goto L1a5
            r0.m()
        L1a5:
            androidx.databinding.p r0 = r1.f71040Y
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            if (r0 == 0) goto L1ae
            r0.m()
        L1ae:
            return
        L1af:
            r0 = move-exception
            monitor-exit(r24)     // Catch: java.lang.Throwable -> L1af
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71141g0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 512(0x200, double:2.53E-321)
            r2.f71141g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
