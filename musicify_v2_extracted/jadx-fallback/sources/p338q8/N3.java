package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N3 extends p338q8.M3 {

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f70620K0 = null;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70621L0 = null;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public long f70622J0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 25
            r0.<init>(r1)
            p338q8.N3.f70620K0 = r0
            java.lang.String r1 = "button_group_play_shuffle_buttons"
            java.lang.String r2 = "button_group_play_shuffle_action_buttons"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r2 = 16
            r3 = 17
            int[] r2 = new int[]{r2, r3}
            r3 = 2131558751(0x7f0d015f, float:1.8742827E38)
            r4 = 2131558749(0x7f0d015d, float:1.8742823E38)
            int[] r3 = new int[]{r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "product_header_audio_badges"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 15
            int[] r2 = new int[]{r2}
            r3 = 2131559627(0x7f0d04cb, float:1.8744603E38)
            int[] r3 = new int[]{r3}
            r4 = 8
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.N3.f70621L0 = r0
            r1 = 2131363908(0x7f0a0844, float:1.8347638E38)
            r2 = 18
            r0.put(r1, r2)
            r1 = 2131363909(0x7f0a0845, float:1.834764E38)
            r2 = 19
            r0.put(r1, r2)
            r1 = 2131362749(0x7f0a03bd, float:1.8345287E38)
            r2 = 20
            r0.put(r1, r2)
            r1 = 2131362746(0x7f0a03ba, float:1.8345281E38)
            r2 = 21
            r0.put(r1, r2)
            r1 = 2131363523(0x7f0a06c3, float:1.8346857E38)
            r2 = 22
            r0.put(r1, r2)
            r1 = 2131364540(0x7f0a0abc, float:1.834892E38)
            r2 = 23
            r0.put(r1, r2)
            r1 = 2131364544(0x7f0a0ac0, float:1.8348928E38)
            r2 = 24
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L53
            if (r4 == r0) goto L42
            r1 = 2
            if (r4 == r1) goto L31
            r1 = 3
            if (r4 == r1) goto L20
            r1 = 4
            if (r4 == r1) goto Lf
            goto L64
        Lf:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L64
            monitor-enter(r3)
            long r4 = r3.f70622J0     // Catch: java.lang.Throwable -> L1d
            r1 = 16
            long r4 = r4 | r1
            r3.f70622J0 = r4     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            return r0
        L1d:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            throw r4
        L20:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L64
            monitor-enter(r3)
            long r4 = r3.f70622J0     // Catch: java.lang.Throwable -> L2e
            r1 = 8
            long r4 = r4 | r1
            r3.f70622J0 = r4     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2e
            return r0
        L2e:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2e
            throw r4
        L31:
            q8.t1 r6 = (p338q8.AbstractC6121t1) r6
            if (r5 != 0) goto L64
            monitor-enter(r3)
            long r4 = r3.f70622J0     // Catch: java.lang.Throwable -> L3f
            r1 = 4
            long r4 = r4 | r1
            r3.f70622J0 = r4     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3f
            return r0
        L3f:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3f
            throw r4
        L42:
            q8.n1 r6 = (p338q8.AbstractC6020n1) r6
            if (r5 != 0) goto L64
            monitor-enter(r3)
            long r4 = r3.f70622J0     // Catch: java.lang.Throwable -> L50
            r1 = 2
            long r4 = r4 | r1
            r3.f70622J0 = r4     // Catch: java.lang.Throwable -> L50
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L50
            return r0
        L50:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L50
            throw r4
        L53:
            q8.Db r6 = (p338q8.Db) r6
            if (r5 != 0) goto L64
            monitor-enter(r3)
            long r4 = r3.f70622J0     // Catch: java.lang.Throwable -> L61
            r1 = 1
            long r4 = r4 | r1
            r3.f70622J0 = r4     // Catch: java.lang.Throwable -> L61
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L61
            return r0
        L61:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L61
            throw r4
        L64:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(androidx.lifecycle.C r2) {
            r1 = this;
            super.g0(r2)
            q8.Db r0 = r1.f70482X
            r0.g0(r2)
            q8.t1 r0 = r1.f70499o0
            r0.g0(r2)
            q8.n1 r1 = r1.f70498n0
            r1.g0(r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 442(0x1ba, float:6.2E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70475C0 = r5
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L1d
            r2 = 32
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 252(0xfc, float:3.53E-43)
            if (r1 != r5) goto L3f
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70473A0 = r5
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L3c
            r2 = 64
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L3c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L3c
            throw r5
        L3f:
            r1 = 26
            if (r1 != r5) goto L5a
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70477E0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L57
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L57
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L57:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L57
            throw r5
        L5a:
            r1 = 140(0x8c, float:1.96E-43)
            if (r1 != r5) goto L75
            java.lang.Float r6 = (java.lang.Float) r6
            r4.f70476D0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L72
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L72
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L72:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L72
            throw r5
        L75:
            r1 = 305(0x131, float:4.27E-43)
            if (r1 != r5) goto L90
            java.lang.String r6 = (java.lang.String) r6
            r4.f70508x0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L8d
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L8d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8d
            throw r5
        L90:
            r1 = 7
            if (r1 != r5) goto Laa
            com.apple.android.music.collection.mediaapi.viewmodel.b r6 = (com.apple.android.music.collection.mediaapi.viewmodel.C3348b) r6
            r4.f70481I0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> La7
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> La7
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La7
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La7:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La7
            throw r5
        Laa:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto Lc5
            java.lang.String r6 = (java.lang.String) r6
            r4.f70505u0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> Lc2
            r2 = 2048(0x800, double:1.012E-320)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> Lc2
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc2
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc2:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc2
            throw r5
        Lc5:
            r1 = 224(0xe0, float:3.14E-43)
            if (r1 != r5) goto Le4
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70479G0 = r5
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> Le1
            r2 = 4096(0x1000, double:2.0237E-320)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> Le1
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le1
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Le1:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Le1
            throw r5
        Le4:
            r1 = 460(0x1cc, float:6.45E-43)
            if (r1 != r5) goto Lff
            java.lang.String r6 = (java.lang.String) r6
            r4.f70503s0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> Lfc
            r2 = 8192(0x2000, double:4.0474E-320)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> Lfc
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lfc
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lfc:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lfc
            throw r5
        Lff:
            r1 = 205(0xcd, float:2.87E-43)
            if (r1 != r5) goto L11a
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f70510z0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L117
            r2 = 16384(0x4000, double:8.095E-320)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L117
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L117
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L117:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L117
            throw r5
        L11a:
            r1 = 139(0x8b, float:1.95E-43)
            if (r1 != r5) goto L136
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70478F0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L133
            r2 = 32768(0x8000, double:1.61895E-319)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L133
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L133
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L133:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L133
            throw r5
        L136:
            r1 = 32
            if (r1 != r5) goto L152
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70509y0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L14f
            r2 = 65536(0x10000, double:3.2379E-319)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L14f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L14f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14f
            throw r5
        L152:
            r1 = 108(0x6c, float:1.51E-43)
            if (r1 != r5) goto L16e
            java.lang.String r6 = (java.lang.String) r6
            r4.f70507w0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L16b
            r2 = 131072(0x20000, double:6.4758E-319)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L16b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L16b
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L16b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L16b
            throw r5
        L16e:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L18a
            java.lang.String r6 = (java.lang.String) r6
            r4.f70506v0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L187
            r2 = 262144(0x40000, double:1.295163E-318)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L187
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L187
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L187:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L187
            throw r5
        L18a:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r5) goto L1a6
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70480H0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L1a3
            r2 = 524288(0x80000, double:2.590327E-318)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L1a3
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1a3
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1a3:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1a3
            throw r5
        L1a6:
            r1 = 418(0x1a2, float:5.86E-43)
            if (r1 != r5) goto L1c5
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            r5 = 3
            r4.m0(r5, r6)
            r4.f70502r0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L1c2
            r2 = 8
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L1c2
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1c2
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1c2:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1c2
            throw r5
        L1c5:
            r1 = 131(0x83, float:1.84E-43)
            if (r1 != r5) goto L1e1
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70504t0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L1de
            r2 = 1048576(0x100000, double:5.180654E-318)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L1de
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1de
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1de:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1de
            throw r5
        L1e1:
            r1 = 211(0xd3, float:2.96E-43)
            if (r1 != r5) goto L201
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70474B0 = r5
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L1fe
            r2 = 2097152(0x200000, double:1.036131E-317)
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L1fe
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1fe
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1fe:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1fe
            throw r5
        L201:
            r1 = 191(0xbf, float:2.68E-43)
            if (r1 != r5) goto L220
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            r5 = 4
            r4.m0(r5, r6)
            r4.f70501q0 = r6
            monitor-enter(r4)
            long r5 = r4.f70622J0     // Catch: java.lang.Throwable -> L21d
            r2 = 16
            long r5 = r5 | r2
            r4.f70622J0 = r5     // Catch: java.lang.Throwable -> L21d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L21d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L21d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L21d
            throw r5
        L220:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r66 = this;
            r1 = r66
            monitor-enter(r66)
            long r2 = r1.f70622J0     // Catch: java.lang.Throwable -> L4bc
            r4 = 0
            r1.f70622J0 = r4     // Catch: java.lang.Throwable -> L4bc
            monitor-exit(r66)     // Catch: java.lang.Throwable -> L4bc
            boolean r6 = r1.f70475C0
            boolean r7 = r1.f70473A0
            java.lang.Integer r8 = r1.f70477E0
            java.lang.Float r9 = r1.f70476D0
            java.lang.String r10 = r1.f70508x0
            com.apple.android.music.collection.mediaapi.viewmodel.b r11 = r1.f70481I0
            java.lang.String r12 = r1.f70505u0
            boolean r13 = r1.f70479G0
            java.lang.String r14 = r1.f70503s0
            java.lang.Boolean r15 = r1.f70510z0
            r16 = r4
            java.lang.Integer r4 = r1.f70478F0
            java.lang.Integer r5 = r1.f70509y0
            r18 = 1
            java.lang.String r0 = r1.f70507w0
            r19 = r2
            java.lang.String r2 = r1.f70506v0
            java.lang.Integer r3 = r1.f70480H0
            r29 = r3
            androidx.lifecycle.H<java.lang.Integer> r3 = r1.f70502r0
            r21 = r3
            java.lang.Integer r3 = r1.f70504t0
            r22 = r3
            boolean r3 = r1.f70474B0
            r23 = r4
            androidx.lifecycle.H<java.lang.String[]> r4 = r1.f70501q0
            r24 = 4194336(0x400020, double:2.0722773E-317)
            long r26 = r19 & r24
            int r26 = (r26 > r16 ? 1 : (r26 == r16 ? 0 : -1))
            r27 = r4
            if (r26 == 0) goto L5f
            if (r26 == 0) goto L5b
            if (r6 == 0) goto L55
            r30 = 1099511627776(0x10000000000, double:5.43230922487E-312)
        L52:
            long r19 = r19 | r30
            goto L5b
        L55:
            r30 = 549755813888(0x8000000000, double:2.716154612436E-312)
            goto L52
        L5b:
            if (r6 == 0) goto L5f
            r6 = 4
            goto L60
        L5f:
            r6 = 0
        L60:
            r30 = 6291584(0x600080, double:3.1084555E-317)
            long r32 = r19 & r30
            int r26 = (r32 > r16 ? 1 : (r32 == r16 ? 0 : -1))
            r32 = 6291456(0x600000, double:3.1083923E-317)
            if (r26 == 0) goto L9e
            long r34 = r19 & r32
            int r26 = (r34 > r16 ? 1 : (r34 == r16 ? 0 : -1))
            if (r26 == 0) goto L82
            if (r3 == 0) goto L7c
            r34 = 4294967296(0x100000000, double:2.121995791E-314)
        L79:
            long r19 = r19 | r34
            goto L82
        L7c:
            r34 = 2147483648(0x80000000, double:1.0609978955E-314)
            goto L79
        L82:
            long r34 = r19 & r32
            int r26 = (r34 > r16 ? 1 : (r34 == r16 ? 0 : -1))
            if (r26 == 0) goto L9e
            if (r3 == 0) goto L96
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70490f0
            r28 = r10
            r10 = 2131100769(0x7f060461, float:1.7813929E38)
        L91:
            int r4 = androidx.databinding.ViewDataBinding.p(r4, r10)
            goto La1
        L96:
            r28 = r10
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70490f0
            r10 = 2131099718(0x7f060046, float:1.7811797E38)
            goto L91
        L9e:
            r28 = r10
            r4 = 0
        La1:
            r34 = 4194816(0x400200, double:2.0725145E-317)
            long r36 = r19 & r34
            int r10 = (r36 > r16 ? 1 : (r36 == r16 ? 0 : -1))
            r36 = 8
            if (r10 == 0) goto Lcc
            if (r28 != 0) goto Lb1
            r37 = r18
            goto Lb3
        Lb1:
            r37 = 0
        Lb3:
            if (r10 == 0) goto Lc5
            if (r37 == 0) goto Lbf
            r38 = 4466765987840(0x41000000000, double:2.206875622604E-311)
        Lbc:
            long r19 = r19 | r38
            goto Lc5
        Lbf:
            r38 = 2233382993920(0x20800000000, double:1.103437811302E-311)
            goto Lbc
        Lc5:
            if (r37 == 0) goto Lca
            r10 = r36
            goto Lcf
        Lca:
            r10 = 0
            goto Lcf
        Lcc:
            r10 = 0
            r37 = 0
        Lcf:
            r38 = 4194304(0x400000, double:2.0722615E-317)
            long r40 = r19 & r38
            int r40 = (r40 > r16 ? 1 : (r40 == r16 ? 0 : -1))
            if (r40 == 0) goto Lfe
            if (r40 == 0) goto Lfe
            java.text.DateFormat r40 = p338q8.G0.f69971a
            ai.t r40 = p202ja.C5107c.f60728X
            java.lang.Object r40 = r40.getValue()
            Qj.x0 r40 = (Qj.x0) r40
            java.lang.Object r40 = r40.getValue()
            java.lang.Boolean r40 = (java.lang.Boolean) r40
            boolean r40 = r40.booleanValue()
            if (r40 == 0) goto Lf8
            r40 = 274877906944(0x4000000000, double:1.35807730622E-312)
        Lf5:
            long r19 = r19 | r40
            goto Lfe
        Lf8:
            r40 = 137438953472(0x2000000000, double:6.7903865311E-313)
            goto Lf5
        Lfe:
            r40 = 4202496(0x402000, double:2.076309E-317)
            long r42 = r19 & r40
            int r42 = (r42 > r16 ? 1 : (r42 == r16 ? 0 : -1))
            if (r42 == 0) goto L11e
            boolean r14 = android.text.TextUtils.isEmpty(r14)
            if (r42 == 0) goto L119
            if (r14 == 0) goto L115
            r42 = 268435456(0x10000000, double:1.32624737E-315)
        L112:
            long r19 = r19 | r42
            goto L119
        L115:
            r42 = 134217728(0x8000000, double:6.63123685E-316)
            goto L112
        L119:
            if (r14 == 0) goto L11e
            r14 = r36
            goto L11f
        L11e:
            r14 = 0
        L11f:
            r42 = 4210688(0x404000, double:2.0803563E-317)
            long r44 = r19 & r42
            int r44 = (r44 > r16 ? 1 : (r44 == r16 ? 0 : -1))
            if (r44 == 0) goto L15a
            boolean r15 = androidx.databinding.ViewDataBinding.f0(r15)
            if (r44 == 0) goto L13e
            if (r15 == 0) goto L138
            r44 = 70369817919488(0x400040000000, double:3.4767309538123E-310)
        L135:
            long r19 = r19 | r44
            goto L13e
        L138:
            r44 = 35184908959744(0x200020000000, double:1.73836547690614E-310)
            goto L135
        L13e:
            r44 = r15 ^ 1
            if (r15 == 0) goto L145
            r45 = r36
            goto L147
        L145:
            r45 = 0
        L147:
            if (r15 == 0) goto L14b
            r15 = 0
            goto L14d
        L14b:
            r15 = r36
        L14d:
            r65 = r44
            r44 = r4
            r4 = r65
            r65 = r45
            r45 = r7
            r7 = r65
            goto L161
        L15a:
            r44 = r4
            r45 = r7
            r4 = 0
            r7 = 0
            r15 = 0
        L161:
            r46 = 4227200(0x408080, double:2.0885143E-317)
            long r48 = r19 & r46
            int r48 = (r48 > r16 ? 1 : (r48 == r16 ? 0 : -1))
            if (r48 == 0) goto L17f
            if (r23 == 0) goto L16f
            r49 = r18
            goto L171
        L16f:
            r49 = 0
        L171:
            if (r48 == 0) goto L181
            if (r49 == 0) goto L17b
            r50 = 16777216(0x1000000, double:8.289046E-317)
        L178:
            long r19 = r19 | r50
            goto L181
        L17b:
            r50 = 8388608(0x800000, double:4.144523E-317)
            goto L178
        L17f:
            r49 = 0
        L181:
            r50 = 4325376(0x420000, double:2.1370197E-317)
            long r52 = r19 & r50
            int r48 = (r52 > r16 ? 1 : (r52 == r16 ? 0 : -1))
            if (r48 == 0) goto L1b1
            if (r0 != 0) goto L18f
            r52 = r18
            goto L191
        L18f:
            r52 = 0
        L191:
            if (r48 == 0) goto L1a3
            if (r52 == 0) goto L19d
            r53 = 17179869184(0x400000000, double:8.487983164E-314)
        L19a:
            long r19 = r19 | r53
            goto L1a3
        L19d:
            r53 = 8589934592(0x200000000, double:4.243991582E-314)
            goto L19a
        L1a3:
            if (r52 == 0) goto L1a8
            r48 = r36
            goto L1aa
        L1a8:
            r48 = 0
        L1aa:
            r65 = r48
            r48 = r11
            r11 = r65
            goto L1b4
        L1b1:
            r48 = r11
            r11 = 0
        L1b4:
            r52 = 4456448(0x440000, double:2.201778E-317)
            long r54 = r19 & r52
            int r54 = (r54 > r16 ? 1 : (r54 == r16 ? 0 : -1))
            if (r54 == 0) goto L1e0
            if (r2 != 0) goto L1c2
            r55 = r18
            goto L1c4
        L1c2:
            r55 = 0
        L1c4:
            if (r54 == 0) goto L1d2
            if (r55 == 0) goto L1ce
            r56 = 67108864(0x4000000, double:3.3156184E-316)
        L1cb:
            long r19 = r19 | r56
            goto L1d2
        L1ce:
            r56 = 33554432(0x2000000, double:1.6578092E-316)
            goto L1cb
        L1d2:
            if (r55 == 0) goto L1d7
            r54 = 2
            goto L1d9
        L1d7:
            r54 = r18
        L1d9:
            r65 = r54
            r54 = r14
            r14 = r65
            goto L1e3
        L1e0:
            r54 = r14
            r14 = 0
        L1e3:
            r55 = 5767184(0x580010, double:2.8493675E-317)
            long r57 = r19 & r55
            int r57 = (r57 > r16 ? 1 : (r57 == r16 ? 0 : -1))
            r58 = 17592186044416(0x100000000000, double:8.691694759794E-311)
            r60 = r9
            if (r57 == 0) goto L226
            int r22 = androidx.databinding.ViewDataBinding.e0(r22)
            if (r27 == 0) goto L202
            java.lang.Object r27 = r27.getValue()
            java.lang.String[] r27 = (java.lang.String[]) r27
            r9 = r27
            goto L203
        L202:
            r9 = 0
        L203:
            r61 = r13
            if (r9 == 0) goto L20d
            int r13 = r9.length
        L208:
            r62 = r9
            r9 = r18
            goto L20f
        L20d:
            r13 = 0
            goto L208
        L20f:
            if (r13 != r9) goto L213
            r9 = 1
            goto L214
        L213:
            r9 = 0
        L214:
            if (r57 == 0) goto L21a
            if (r9 == 0) goto L21e
            long r19 = r19 | r58
        L21a:
            r13 = r9
            r9 = r62
            goto L22c
        L21e:
            r63 = 8796093022208(0x80000000000, double:4.345847379897E-311)
            long r19 = r19 | r63
            goto L21a
        L226:
            r61 = r13
            r9 = 0
            r13 = 0
            r22 = 0
        L22c:
            r62 = 4194312(0x400008, double:2.0722655E-317)
            long r62 = r19 & r62
            int r57 = (r62 > r16 ? 1 : (r62 == r16 ? 0 : -1))
            if (r57 == 0) goto L24b
            if (r21 == 0) goto L23e
            java.lang.Object r21 = r21.getValue()
            java.lang.Integer r21 = (java.lang.Integer) r21
            goto L240
        L23e:
            r21 = 0
        L240:
            int r21 = androidx.databinding.ViewDataBinding.e0(r21)
            r65 = r21
            r21 = r9
            r9 = r65
            goto L24e
        L24b:
            r21 = r9
            r9 = 0
        L24e:
            long r58 = r19 & r58
            int r58 = (r58 > r16 ? 1 : (r58 == r16 ? 0 : -1))
            if (r58 == 0) goto L25d
            if (r21 == 0) goto L25d
            java.lang.Object r21 = androidx.databinding.ViewDataBinding.r(r21)
            java.lang.String r21 = (java.lang.String) r21
            goto L25f
        L25d:
            r21 = 0
        L25f:
            long r34 = r19 & r34
            int r34 = (r34 > r16 ? 1 : (r34 == r16 ? 0 : -1))
            if (r34 == 0) goto L274
            if (r37 == 0) goto L269
            java.lang.String r28 = ""
        L269:
            android.text.Spanned r28 = android.text.Html.fromHtml(r28)
            r65 = r28
            r28 = r13
            r13 = r65
            goto L277
        L274:
            r28 = r13
            r13 = 0
        L277:
            long r46 = r19 & r46
            int r35 = (r46 > r16 ? 1 : (r46 == r16 ? 0 : -1))
            if (r35 == 0) goto L283
            if (r49 == 0) goto L280
            goto L285
        L280:
            r23 = r8
            goto L285
        L283:
            r23 = 0
        L285:
            long r46 = r19 & r55
            int r37 = (r46 > r16 ? 1 : (r46 == r16 ? 0 : -1))
            if (r37 == 0) goto L28e
            if (r28 == 0) goto L28e
            goto L290
        L28e:
            r21 = 0
        L290:
            long r32 = r19 & r32
            int r28 = (r32 > r16 ? 1 : (r32 == r16 ? 0 : -1))
            if (r28 == 0) goto L2e2
            r32 = r9
            q8.Db r9 = r1.f70482X
            r33 = r12
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r3)
            r9.q0(r12)
            com.apple.android.music.common.views.CustomTextView r9 = r1.f70486b0
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r3)
            p338q8.T1.j(r9, r12)
            com.apple.android.music.common.views.EditorsTextParagraph r9 = r1.f70488d0
            r9.setDarkBg(r3)
            com.apple.android.music.common.views.CustomTextView r9 = r1.f70490f0
            java.lang.Integer r12 = java.lang.Integer.valueOf(r44)
            r28 = r3
            r3 = 0
            p338q8.T1.p(r9, r3, r3, r12)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70490f0
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r28)
            p338q8.T1.j(r3, r9)
            android.view.View r3 = r1.f70492h0
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r28)
            p338q8.T1.i(r3, r9)
            q8.n1 r3 = r1.f70498n0
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r28)
            r3.q0(r9)
            q8.t1 r3 = r1.f70499o0
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r28)
            r3.p0(r9)
            goto L2e8
        L2e2:
            r28 = r3
            r32 = r9
            r33 = r12
        L2e8:
            r46 = 4194432(0x400080, double:2.072325E-317)
            long r46 = r19 & r46
            int r3 = (r46 > r16 ? 1 : (r46 == r16 ? 0 : -1))
            if (r3 == 0) goto L2f6
            q8.Db r3 = r1.f70482X
            r3.o0(r8)
        L2f6:
            r46 = 4259840(0x410000, double:2.1046406E-317)
            long r46 = r19 & r46
            int r3 = (r46 > r16 ? 1 : (r46 == r16 ? 0 : -1))
            if (r3 == 0) goto L304
            q8.Db r3 = r1.f70482X
            r3.p0(r5)
        L304:
            long r30 = r19 & r30
            int r3 = (r30 > r16 ? 1 : (r30 == r16 ? 0 : -1))
            if (r3 == 0) goto L32e
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70483Y
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r28)
            p338q8.T1.k(r3, r5, r8)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70485a0
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r28)
            p338q8.T1.k(r3, r5, r8)
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70487c0
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r28)
            p338q8.T1.k(r3, r5, r8)
            com.apple.android.music.common.views.EditorsTextParagraph r3 = r1.f70488d0
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r28)
            p338q8.T1.k(r3, r5, r8)
        L32e:
            long r8 = r19 & r52
            int r3 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r3 == 0) goto L344
            int r3 = androidx.databinding.ViewDataBinding.f30553L
            r5 = 16
            if (r3 < r5) goto L33f
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70486b0
            r3.setImportantForAccessibility(r14)
        L33f:
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70486b0
            I2.e.a(r3, r2)
        L344:
            long r2 = r19 & r24
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L354
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70486b0
            r2.setVisibility(r6)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70490f0
            r2.setVisibility(r6)
        L354:
            long r2 = r19 & r42
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L36b
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70486b0
            r2.setEnabled(r4)
            q8.n1 r2 = r1.f70498n0
            android.view.View r2 = r2.f30564d
            r2.setVisibility(r7)
            com.apple.android.music.common.views.CustomCheckBox r2 = r1.f70500p0
            r2.setVisibility(r15)
        L36b:
            long r2 = r19 & r50
            int r2 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r2 == 0) goto L37b
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70487c0
            I2.e.a(r2, r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70487c0
            r0.setVisibility(r11)
        L37b:
            if (r34 == 0) goto L387
            com.apple.android.music.common.views.EditorsTextParagraph r0 = r1.f70488d0
            I2.e.a(r0, r13)
            com.apple.android.music.common.views.EditorsTextParagraph r0 = r1.f70488d0
            r0.setVisibility(r10)
        L387:
            if (r35 == 0) goto L3de
            com.apple.android.music.common.CustomImageView r0 = r1.f70489e0
            int r2 = r23.intValue()
            android.graphics.drawable.ColorDrawable r3 = new android.graphics.drawable.ColorDrawable
            r3.<init>(r2)
            r0.setBackground(r3)
            android.view.View r0 = r1.f70493i0
            int r2 = r23.intValue()
            android.graphics.drawable.ColorDrawable r3 = new android.graphics.drawable.ColorDrawable
            r3.<init>(r2)
            r0.setBackground(r3)
            android.view.View r0 = r1.f70494j0
            r2 = 17170445(0x106000d, float:2.461195E-38)
            int r2 = androidx.databinding.ViewDataBinding.p(r0, r2)
            android.view.animation.PathInterpolator r3 = p338q8.T1.f71163a
            int r3 = r23.intValue()
            int[] r2 = p338q8.T1.d(r2, r3)
            r3 = 20
            float[] r4 = new float[r3]
            r5 = 0
        L3bd:
            if (r5 >= r3) goto L3ca
            float r6 = (float) r5
            float r7 = (float) r3
            r8 = 1065353216(0x3f800000, float:1.0)
            float r7 = r7 - r8
            float r6 = r6 / r7
            r4[r5] = r6
            r9 = 1
            int r5 = r5 + r9
            goto L3bd
        L3ca:
            r9 = 1
            android.graphics.drawable.GradientDrawable r3 = new android.graphics.drawable.GradientDrawable
            r3.<init>()
            android.graphics.drawable.GradientDrawable$Orientation r5 = android.graphics.drawable.GradientDrawable.Orientation.TOP_BOTTOM
            r3.setOrientation(r5)
            r3.setColors(r2, r4)
            r3.setDither(r9)
            r0.setBackground(r3)
        L3de:
            long r2 = r19 & r38
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L422
            com.apple.android.music.common.CustomImageView r0 = r1.f70489e0
            r2 = 0
            r0.setDefaultBackgroundVisible(r2)
            android.view.View r0 = r1.f70492h0
            java.text.DateFormat r3 = p338q8.G0.f69971a
            ai.t r3 = p202ja.C5107c.f60728X
            java.lang.Object r3 = r3.getValue()
            Qj.x0 r3 = (Qj.x0) r3
            java.lang.Object r3 = r3.getValue()
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto L405
            r4 = r36
            goto L406
        L405:
            r4 = r2
        L406:
            r0.setVisibility(r4)
            q8.n1 r0 = r1.f70498n0
            r9 = 1
            r0.r0(r9)
            q8.n1 r0 = r1.f70498n0
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.p0(r2)
            q8.t1 r0 = r1.f70499o0
            r0.q0(r9)
            q8.t1 r0 = r1.f70499o0
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.r0(r2)
        L422:
            if (r37 == 0) goto L441
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            com.apple.android.music.common.CustomImageView r2 = r1.f70489e0
            j7.a r27 = p199j7.a.SOURCE_SIZE
            com.apple.android.music.i0 r28 = com.apple.android.music.EnumC3607i0.SQUARE
            r25 = 0
            r26 = 0
            r24 = 0
            r31 = 0
            r23 = r21
            r30 = r22
            r21 = r0
            r22 = r2
            p338q8.G0.n(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
        L441:
            r2 = 4196352(0x400800, double:2.0732734E-317)
            long r2 = r19 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L452
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70490f0
            r2 = r33
            I2.e.a(r0, r2)
            goto L454
        L452:
            r2 = r33
        L454:
            r3 = 4200448(0x401800, double:2.075297E-317)
            long r3 = r19 & r3
            int r0 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r0 == 0) goto L464
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70490f0
            r3 = r61
            p338q8.T1.c(r0, r3, r2)
        L464:
            r2 = 4194560(0x400100, double:2.072388E-317)
            long r2 = r19 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L474
            android.view.View r0 = r1.f70494j0
            r2 = r60
            p338q8.T1.n(r0, r2)
        L474:
            if (r57 == 0) goto L47f
            android.widget.Space r0 = r1.f70495k0
            r2 = r32
            float r2 = (float) r2
            r3 = 0
            p338q8.G0.A(r0, r2, r3)
        L47f:
            long r2 = r19 & r40
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L48c
            android.view.TextureView r0 = r1.f70497m0
            r14 = r54
            r0.setVisibility(r14)
        L48c:
            r2 = 4195328(0x400400, double:2.0727674E-317)
            long r2 = r19 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L49c
            q8.n1 r0 = r1.f70498n0
            r2 = r48
            r0.o0(r2)
        L49c:
            r2 = 4194368(0x400040, double:2.072293E-317)
            long r2 = r19 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L4ac
            com.apple.android.music.common.views.CustomCheckBox r0 = r1.f70500p0
            r2 = r45
            I2.a.a(r0, r2)
        L4ac:
            q8.Db r0 = r1.f70482X
            r0.m()
            q8.t1 r0 = r1.f70499o0
            r0.m()
            q8.n1 r0 = r1.f70498n0
            r0.m()
            return
        L4bc:
            r0 = move-exception
            monitor-exit(r66)     // Catch: java.lang.Throwable -> L4bc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70622J0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L2c
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.Db r0 = r4.f70482X
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.t1 r0 = r4.f70499o0
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.n1 r4 = r4.f70498n0
            boolean r4 = r4.v()
            if (r4 == 0) goto L2a
            return r1
        L2a:
            r4 = 0
            return r4
        L2c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 4194304(0x400000, double:2.0722615E-317)
            r2.f70622J0 = r0     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            q8.Db r0 = r2.f70482X
            r0.x()
            q8.t1 r0 = r2.f70499o0
            r0.x()
            q8.n1 r0 = r2.f70498n0
            r0.x()
            r2.b0()
            return
        L1a:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1a
            throw r0
    }
}
