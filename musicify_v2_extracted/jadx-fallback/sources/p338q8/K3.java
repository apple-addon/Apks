package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K3 extends p338q8.J3 {

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f70332H0 = null;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70333I0 = null;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public long f70334G0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 26
            r0.<init>(r1)
            p338q8.K3.f70332H0 = r0
            java.lang.String r1 = "button_group_play_shuffle_buttons"
            java.lang.String r2 = "button_group_play_shuffle_action_buttons"
            java.lang.String r3 = "social_badges"
            java.lang.String[] r1 = new java.lang.String[]{r3, r1, r2}
            r2 = 17
            r3 = 18
            r4 = 15
            int[] r2 = new int[]{r4, r2, r3}
            r3 = 2131558751(0x7f0d015f, float:1.8742827E38)
            r4 = 2131558749(0x7f0d015d, float:1.8742823E38)
            r5 = 2131560271(0x7f0d074f, float:1.874591E38)
            int[] r3 = new int[]{r5, r3, r4}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "product_header_audio_badges"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 16
            int[] r2 = new int[]{r2}
            r3 = 2131559627(0x7f0d04cb, float:1.8744603E38)
            int[] r3 = new int[]{r3}
            r4 = 8
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.K3.f70333I0 = r0
            r1 = 2131362498(0x7f0a02c2, float:1.8344778E38)
            r2 = 19
            r0.put(r1, r2)
            r1 = 2131362496(0x7f0a02c0, float:1.8344774E38)
            r2 = 20
            r0.put(r1, r2)
            r1 = 2131362497(0x7f0a02c1, float:1.8344776E38)
            r2 = 21
            r0.put(r1, r2)
            r1 = 2131364540(0x7f0a0abc, float:1.834892E38)
            r2 = 22
            r0.put(r1, r2)
            r1 = 2131364544(0x7f0a0ac0, float:1.8348928E38)
            r2 = 23
            r0.put(r1, r2)
            r1 = 2131362063(0x7f0a010f, float:1.8343896E38)
            r2 = 24
            r0.put(r1, r2)
            r1 = 2131362062(0x7f0a010e, float:1.8343894E38)
            r2 = 25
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
            long r4 = r3.f70334G0     // Catch: java.lang.Throwable -> L1d
            r1 = 16
            long r4 = r4 | r1
            r3.f70334G0 = r4     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            return r0
        L1d:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            throw r4
        L20:
            q8.n1 r6 = (p338q8.AbstractC6020n1) r6
            if (r5 != 0) goto L64
            monitor-enter(r3)
            long r4 = r3.f70334G0     // Catch: java.lang.Throwable -> L2e
            r1 = 8
            long r4 = r4 | r1
            r3.f70334G0 = r4     // Catch: java.lang.Throwable -> L2e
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
            long r4 = r3.f70334G0     // Catch: java.lang.Throwable -> L3f
            r1 = 4
            long r4 = r4 | r1
            r3.f70334G0 = r4     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3f
            return r0
        L3f:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3f
            throw r4
        L42:
            q8.Rd r6 = (p338q8.Rd) r6
            if (r5 != 0) goto L64
            monitor-enter(r3)
            long r4 = r3.f70334G0     // Catch: java.lang.Throwable -> L50
            r1 = 2
            long r4 = r4 | r1
            r3.f70334G0 = r4     // Catch: java.lang.Throwable -> L50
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
            long r4 = r3.f70334G0     // Catch: java.lang.Throwable -> L61
            r1 = 1
            long r4 = r4 | r1
            r3.f70334G0 = r4     // Catch: java.lang.Throwable -> L61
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
            q8.Rd r0 = r1.f70238o0
            r0.g0(r2)
            q8.Db r0 = r1.f70223Z
            r0.g0(r2)
            q8.t1 r0 = r1.f70236m0
            r0.g0(r2)
            q8.n1 r1 = r1.f70235l0
            r1.g0(r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 252(0xfc, float:3.53E-43)
            if (r1 != r5) goto L20
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70249z0 = r5
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> L1d
            r2 = 32
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 26
            if (r1 != r5) goto L3b
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70241r0 = r6
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> L38
            r2 = 64
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r1 = 305(0x131, float:4.27E-43)
            if (r1 != r5) goto L56
            java.lang.String r6 = (java.lang.String) r6
            r4.f70247x0 = r6
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> L53
            r2 = 128(0x80, double:6.3E-322)
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        L56:
            r1 = 7
            if (r1 != r5) goto L70
            com.apple.android.music.collection.mediaapi.viewmodel.b r6 = (com.apple.android.music.collection.mediaapi.viewmodel.C3348b) r6
            r4.f70219E0 = r6
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> L6d
            r2 = 256(0x100, double:1.265E-321)
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L6d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6d
            throw r5
        L70:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r5) goto L8b
            java.lang.String r6 = (java.lang.String) r6
            r4.f70244u0 = r6
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> L88
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> L88
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L88
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L88:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L88
            throw r5
        L8b:
            r1 = 224(0xe0, float:3.14E-43)
            if (r1 != r5) goto Laa
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70217C0 = r5
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> La7
            r2 = 1024(0x400, double:5.06E-321)
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> La7
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La7
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        La7:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> La7
            throw r5
        Laa:
            r1 = 460(0x1cc, float:6.45E-43)
            if (r1 != r5) goto Lc5
            java.lang.String r6 = (java.lang.String) r6
            r4.f70242s0 = r6
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> Lc2
            r2 = 2048(0x800, double:1.012E-320)
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> Lc2
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc2
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lc2:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc2
            throw r5
        Lc5:
            r1 = 205(0xcd, float:2.87E-43)
            if (r1 != r5) goto Le0
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r4.f70248y0 = r6
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> Ldd
            r2 = 4096(0x1000, double:2.0237E-320)
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> Ldd
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Ldd
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Ldd:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Ldd
            throw r5
        Le0:
            r1 = 94
            if (r1 != r5) goto Lfb
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70220F0 = r6
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> Lf8
            r2 = 8192(0x2000, double:4.0474E-320)
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> Lf8
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf8
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        Lf8:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lf8
            throw r5
        Lfb:
            r1 = 32
            if (r1 != r5) goto L116
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70215A0 = r6
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> L113
            r2 = 16384(0x4000, double:8.095E-320)
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> L113
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L113
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L113:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L113
            throw r5
        L116:
            r1 = 108(0x6c, float:1.51E-43)
            if (r1 != r5) goto L132
            java.lang.String r6 = (java.lang.String) r6
            r4.f70246w0 = r6
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> L12f
            r2 = 32768(0x8000, double:1.61895E-319)
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> L12f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12f
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L12f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L12f
            throw r5
        L132:
            r1 = 424(0x1a8, float:5.94E-43)
            if (r1 != r5) goto L14e
            java.lang.String r6 = (java.lang.String) r6
            r4.f70245v0 = r6
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> L14b
            r2 = 65536(0x10000, double:3.2379E-319)
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> L14b
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14b
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L14b:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14b
            throw r5
        L14e:
            r1 = 323(0x143, float:4.53E-43)
            if (r1 != r5) goto L16a
            java.lang.Integer r6 = (java.lang.Integer) r6
            r4.f70243t0 = r6
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> L167
            r2 = 131072(0x20000, double:6.4758E-319)
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> L167
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L167
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L167:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L167
            throw r5
        L16a:
            r1 = 211(0xd3, float:2.96E-43)
            if (r1 != r5) goto L18a
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70218D0 = r5
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> L187
            r2 = 262144(0x40000, double:1.295163E-318)
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> L187
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L187
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L187:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L187
            throw r5
        L18a:
            r1 = 339(0x153, float:4.75E-43)
            if (r1 != r5) goto L1a6
            java.util.List r6 = (java.util.List) r6
            r4.f70216B0 = r6
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> L1a3
            r2 = 524288(0x80000, double:2.590327E-318)
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> L1a3
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1a3
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1a3:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1a3
            throw r5
        L1a6:
            r1 = 191(0xbf, float:2.68E-43)
            if (r1 != r5) goto L1c5
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            r5 = 4
            r4.m0(r5, r6)
            r4.f70240q0 = r6
            monitor-enter(r4)
            long r5 = r4.f70334G0     // Catch: java.lang.Throwable -> L1c2
            r2 = 16
            long r5 = r5 | r2
            r4.f70334G0 = r5     // Catch: java.lang.Throwable -> L1c2
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1c2
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1c2:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1c2
            throw r5
        L1c5:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r54 = this;
            r1 = r54
            monitor-enter(r54)
            long r3 = r1.f70334G0     // Catch: java.lang.Throwable -> L465
            r5 = 0
            r1.f70334G0 = r5     // Catch: java.lang.Throwable -> L465
            monitor-exit(r54)     // Catch: java.lang.Throwable -> L465
            boolean r7 = r1.f70249z0
            java.lang.Integer r8 = r1.f70241r0
            java.lang.String r9 = r1.f70247x0
            com.apple.android.music.collection.mediaapi.viewmodel.b r10 = r1.f70219E0
            java.lang.String r11 = r1.f70244u0
            boolean r12 = r1.f70217C0
            java.lang.String r13 = r1.f70242s0
            java.lang.Boolean r14 = r1.f70248y0
            java.lang.Integer r15 = r1.f70220F0
            r16 = r5
            java.lang.Integer r5 = r1.f70215A0
            java.lang.String r6 = r1.f70246w0
            java.lang.String r0 = r1.f70245v0
            r18 = 1
            java.lang.Integer r2 = r1.f70243t0
            r25 = r2
            boolean r2 = r1.f70218D0
            r19 = r3
            java.util.List<ai.u<java.lang.String, java.lang.String, java.lang.String>> r3 = r1.f70216B0
            androidx.lifecycle.H<java.lang.String[]> r4 = r1.f70240q0
            r21 = 1048704(0x100080, double:5.181286E-318)
            long r23 = r19 & r21
            int r23 = (r23 > r16 ? 1 : (r23 == r16 ? 0 : -1))
            r24 = r4
            r26 = 8
            if (r23 == 0) goto L78
            boolean r27 = android.text.TextUtils.isEmpty(r9)
            if (r9 != 0) goto L48
            r28 = r18
            goto L4a
        L48:
            r28 = 0
        L4a:
            if (r23 == 0) goto L58
            if (r27 == 0) goto L54
            r29 = 268435456(0x10000000, double:1.32624737E-315)
        L51:
            long r19 = r19 | r29
            goto L58
        L54:
            r29 = 134217728(0x8000000, double:6.63123685E-316)
            goto L51
        L58:
            long r29 = r19 & r21
            int r23 = (r29 > r16 ? 1 : (r29 == r16 ? 0 : -1))
            if (r23 == 0) goto L6e
            if (r28 == 0) goto L68
            r29 = 274877906944(0x4000000000, double:1.35807730622E-312)
        L65:
            long r19 = r19 | r29
            goto L6e
        L68:
            r29 = 137438953472(0x2000000000, double:6.7903865311E-313)
            goto L65
        L6e:
            if (r27 == 0) goto L73
            r23 = r26
            goto L75
        L73:
            r23 = 0
        L75:
            r31 = r23
            goto L7c
        L78:
            r28 = 0
            r31 = 0
        L7c:
            r29 = 1050624(0x100800, double:5.19077E-318)
            long r32 = r19 & r29
            int r23 = (r32 > r16 ? 1 : (r32 == r16 ? 0 : -1))
            if (r23 == 0) goto L9c
            boolean r13 = android.text.TextUtils.isEmpty(r13)
            if (r23 == 0) goto L97
            if (r13 == 0) goto L93
            r32 = 16777216(0x1000000, double:8.289046E-317)
        L90:
            long r19 = r19 | r32
            goto L97
        L93:
            r32 = 8388608(0x800000, double:4.144523E-317)
            goto L90
        L97:
            if (r13 == 0) goto L9c
            r13 = r26
            goto L9d
        L9c:
            r13 = 0
        L9d:
            r32 = 1052672(0x101000, double:5.20089E-318)
            long r34 = r19 & r32
            int r23 = (r34 > r16 ? 1 : (r34 == r16 ? 0 : -1))
            if (r23 == 0) goto Ld3
            boolean r14 = androidx.databinding.ViewDataBinding.f0(r14)
            if (r23 == 0) goto Lbc
            if (r14 == 0) goto Lb6
            r34 = 4398113619968(0x40004000000, double:2.1729568461327E-311)
        Lb3:
            long r19 = r19 | r34
            goto Lbc
        Lb6:
            r34 = 2199056809984(0x20002000000, double:1.0864784230663E-311)
            goto Lb3
        Lbc:
            r23 = r14 ^ 1
            if (r14 == 0) goto Lc3
            r27 = r26
            goto Lc5
        Lc3:
            r27 = 0
        Lc5:
            if (r14 == 0) goto Lc9
            r14 = 0
            goto Lcb
        Lc9:
            r14 = r26
        Lcb:
            r4 = r27
            r27 = r9
            r9 = r4
            r4 = r23
            goto Ld8
        Ld3:
            r27 = r9
            r4 = 0
            r9 = 0
            r14 = 0
        Ld8:
            r34 = 1081344(0x108000, double:5.34255E-318)
            long r36 = r19 & r34
            int r36 = (r36 > r16 ? 1 : (r36 == r16 ? 0 : -1))
            if (r36 == 0) goto L104
            if (r6 != 0) goto Le6
            r37 = r18
            goto Le8
        Le6:
            r37 = 0
        Le8:
            if (r36 == 0) goto Lfa
            if (r37 == 0) goto Lf4
            r38 = 17179869184(0x400000000, double:8.487983164E-314)
        Lf1:
            long r19 = r19 | r38
            goto Lfa
        Lf4:
            r38 = 8589934592(0x200000000, double:4.243991582E-314)
            goto Lf1
        Lfa:
            if (r37 == 0) goto Lfd
            goto Lff
        Lfd:
            r26 = 0
        Lff:
            r36 = r13
            r13 = r26
            goto L107
        L104:
            r36 = r13
            r13 = 0
        L107:
            r37 = 1114112(0x110000, double:5.504445E-318)
            long r39 = r19 & r37
            int r26 = (r39 > r16 ? 1 : (r39 == r16 ? 0 : -1))
            if (r26 == 0) goto L131
            if (r0 != 0) goto L115
            r39 = r18
            goto L117
        L115:
            r39 = 0
        L117:
            if (r26 == 0) goto L125
            if (r39 == 0) goto L121
            r40 = 4194304(0x400000, double:2.0722615E-317)
        L11e:
            long r19 = r19 | r40
            goto L125
        L121:
            r40 = 2097152(0x200000, double:1.036131E-317)
            goto L11e
        L125:
            if (r39 == 0) goto L12a
            r26 = 2
            goto L12c
        L12a:
            r26 = r18
        L12c:
            r39 = r7
            r7 = r26
            goto L134
        L131:
            r39 = r7
            r7 = 0
        L134:
            r40 = 1179664(0x120010, double:5.828315E-318)
            long r42 = r19 & r40
            int r26 = (r42 > r16 ? 1 : (r42 == r16 ? 0 : -1))
            r42 = 1099511627776(0x10000000000, double:5.43230922487E-312)
            r44 = r10
            if (r26 == 0) goto L18e
            if (r24 == 0) goto L14f
            java.lang.Object r24 = r24.getValue()
            java.lang.String[] r24 = (java.lang.String[]) r24
            r10 = r24
            goto L150
        L14f:
            r10 = 0
        L150:
            r45 = r12
            if (r10 == 0) goto L15b
            int r12 = r10.length
            r46 = r10
            r10 = r12
        L158:
            r12 = r18
            goto L15f
        L15b:
            r46 = r10
            r10 = 0
            goto L158
        L15f:
            if (r10 != r12) goto L164
            r47 = r12
            goto L166
        L164:
            r47 = 0
        L166:
            if (r10 <= r12) goto L16a
            r10 = 1
            goto L16b
        L16a:
            r10 = 0
        L16b:
            if (r26 == 0) goto L179
            if (r47 == 0) goto L172
            long r19 = r19 | r42
            goto L179
        L172:
            r48 = 549755813888(0x8000000000, double:2.716154612436E-312)
            long r19 = r19 | r48
        L179:
            long r48 = r19 & r40
            int r12 = (r48 > r16 ? 1 : (r48 == r16 ? 0 : -1))
            if (r12 == 0) goto L186
            if (r10 == 0) goto L18a
            r48 = 1073741824(0x40000000, double:5.304989477E-315)
        L184:
            long r19 = r19 | r48
        L186:
            r12 = r10
            r10 = r46
            goto L194
        L18a:
            r48 = 536870912(0x20000000, double:2.65249474E-315)
            goto L184
        L18e:
            r45 = r12
            r10 = 0
            r12 = 0
            r47 = 0
        L194:
            r48 = 1572864(0x180000, double:7.77098E-318)
            long r50 = r19 & r48
            int r26 = (r50 > r16 ? 1 : (r50 == r16 ? 0 : -1))
            r50 = 2147483648(0x80000000, double:1.0609978955E-314)
            if (r26 == 0) goto L1b8
            if (r3 != 0) goto L1a7
            r46 = 1
            goto L1a9
        L1a7:
            r46 = 0
        L1a9:
            if (r26 == 0) goto L1ba
            if (r46 == 0) goto L1b5
            r52 = 4294967296(0x100000000, double:2.121995791E-314)
            long r19 = r19 | r52
            goto L1ba
        L1b5:
            long r19 = r19 | r50
            goto L1ba
        L1b8:
            r46 = 0
        L1ba:
            long r42 = r19 & r42
            int r26 = (r42 > r16 ? 1 : (r42 == r16 ? 0 : -1))
            if (r26 == 0) goto L1c9
            if (r10 == 0) goto L1c9
            java.lang.Object r26 = androidx.databinding.ViewDataBinding.r(r10)
            java.lang.String r26 = (java.lang.String) r26
            goto L1cb
        L1c9:
            r26 = 0
        L1cb:
            long r42 = r19 & r50
            int r42 = (r42 > r16 ? 1 : (r42 == r16 ? 0 : -1))
            if (r42 == 0) goto L1e9
            if (r3 == 0) goto L1e1
            int r42 = r3.size()
            r43 = r42
            r42 = r10
            r10 = r43
        L1dd:
            r43 = r12
            r12 = 2
            goto L1e5
        L1e1:
            r42 = r10
            r10 = 0
            goto L1dd
        L1e5:
            if (r10 >= r12) goto L1ed
            r10 = 1
            goto L1ee
        L1e9:
            r42 = r10
            r43 = r12
        L1ed:
            r10 = 0
        L1ee:
            long r50 = r19 & r40
            int r12 = (r50 > r16 ? 1 : (r50 == r16 ? 0 : -1))
            if (r12 == 0) goto L1f7
            if (r43 == 0) goto L1f7
            goto L1f9
        L1f7:
            r42 = 0
        L1f9:
            long r50 = r19 & r21
            int r12 = (r50 > r16 ? 1 : (r50 == r16 ? 0 : -1))
            if (r12 == 0) goto L20b
            if (r28 == 0) goto L204
            java.lang.String r12 = ""
            goto L206
        L204:
            r12 = r27
        L206:
            android.text.Spanned r12 = android.text.Html.fromHtml(r12)
            goto L20c
        L20b:
            r12 = 0
        L20c:
            long r27 = r19 & r48
            int r27 = (r27 > r16 ? 1 : (r27 == r16 ? 0 : -1))
            if (r27 == 0) goto L23c
            if (r46 == 0) goto L215
            r10 = 1
        L215:
            if (r27 == 0) goto L227
            if (r10 == 0) goto L221
            r27 = 68719476736(0x1000000000, double:3.39519326554E-313)
        L21e:
            long r19 = r19 | r27
            goto L227
        L221:
            r27 = 34359738368(0x800000000, double:1.69759663277E-313)
            goto L21e
        L227:
            if (r10 == 0) goto L22a
            goto L23c
        L22a:
            com.apple.android.music.common.views.CustomTextView r10 = r1.f70227d0
            android.content.Context r10 = r10.getContext()
            r43 = r11
            r11 = 2131231968(0x7f0804e0, float:1.8080032E38)
            android.graphics.drawable.Drawable r10 = Bj.a.f(r10, r11)
        L239:
            r50 = r19
            goto L240
        L23c:
            r43 = r11
            r10 = 0
            goto L239
        L240:
            long r19 = r50 & r40
            int r11 = (r19 > r16 ? 1 : (r19 == r16 ? 0 : -1))
            if (r11 == 0) goto L24e
            if (r47 == 0) goto L249
            goto L24b
        L249:
            r26 = 0
        L24b:
            r20 = r26
            goto L250
        L24e:
            r20 = 0
        L250:
            r26 = 1056768(0x102000, double:5.22113E-318)
            long r26 = r50 & r26
            int r19 = (r26 > r16 ? 1 : (r26 == r16 ? 0 : -1))
            if (r19 == 0) goto L282
            r19 = r11
            android.view.View r11 = r1.f70221X
            r26 = r12
            com.apple.android.music.common.CustomImageView r12 = r1.f70230g0
            r27 = r13
            java.lang.String r13 = "view"
            kotlin.jvm.internal.l.g(r11, r13)
            if (r15 == 0) goto L288
            if (r12 != 0) goto L26d
            goto L288
        L26d:
            q8.L5 r13 = new q8.L5
            r13.<init>(r11, r12, r15)
            r12.addOnLayoutChangeListener(r13)
            ie.p r12 = new ie.p
            r13 = 2
            r12.<init>(r11, r13)
            r15 = r14
            r13 = 100
            r11.postDelayed(r12, r13)
            goto L289
        L282:
            r19 = r11
            r26 = r12
            r27 = r13
        L288:
            r15 = r14
        L289:
            r11 = 1048640(0x100040, double:5.18097E-318)
            long r11 = r50 & r11
            int r11 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r11 == 0) goto L2aa
            android.view.View r11 = r1.f70222Y
            p338q8.T1.m(r11, r8)
            q8.Db r11 = r1.f70223Z
            r11.o0(r8)
            com.apple.android.music.common.CustomImageView r11 = r1.f70230g0
            int r12 = r8.intValue()
            android.graphics.drawable.ColorDrawable r13 = new android.graphics.drawable.ColorDrawable
            r13.<init>(r12)
            r11.setBackground(r13)
        L2aa:
            r11 = 1310720(0x140000, double:6.475817E-318)
            long r11 = r50 & r11
            int r11 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r11 == 0) goto L2f8
            q8.Db r11 = r1.f70223Z
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r2)
            r11.q0(r12)
            com.apple.android.music.common.views.CustomTextView r11 = r1.f70227d0
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r2)
            p338q8.T1.j(r11, r12)
            com.apple.android.music.common.views.EditorsTextParagraph r11 = r1.f70229f0
            r11.setDarkBg(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r1.f70231h0
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r2)
            r13 = 0
            p338q8.T1.p(r11, r12, r13, r13)
            com.apple.android.music.common.views.CustomTextView r11 = r1.f70231h0
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r2)
            p338q8.T1.j(r11, r12)
            android.view.View r11 = r1.f70233j0
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r2)
            p338q8.T1.i(r11, r12)
            q8.n1 r11 = r1.f70235l0
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r2)
            r11.q0(r12)
            q8.t1 r11 = r1.f70236m0
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r2)
            r11.p0(r12)
        L2f8:
            r11 = 1064960(0x104000, double:5.2616E-318)
            long r11 = r50 & r11
            int r11 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r11 == 0) goto L306
            q8.Db r11 = r1.f70223Z
            r11.p0(r5)
        L306:
            r11 = 1310784(0x140040, double:6.476133E-318)
            long r11 = r50 & r11
            int r5 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r5 == 0) goto L33c
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70224a0
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r2)
            p338q8.T1.k(r5, r11, r8)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70226c0
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r2)
            p338q8.T1.k(r5, r11, r8)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70228e0
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r2)
            p338q8.T1.k(r5, r11, r8)
            com.apple.android.music.common.views.EditorsTextParagraph r5 = r1.f70229f0
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r2)
            p338q8.T1.k(r5, r11, r8)
            com.google.android.material.card.MaterialCardView r5 = r1.f70234k0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            p338q8.T1.l(r5, r8, r2)
        L33c:
            long r11 = r50 & r37
            int r2 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r2 == 0) goto L352
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70227d0
            I2.e.a(r2, r0)
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r2 = 16
            if (r0 < r2) goto L352
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70227d0
            r0.setImportantForAccessibility(r7)
        L352:
            long r7 = r50 & r32
            int r0 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r0 == 0) goto L369
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70227d0
            r0.setEnabled(r4)
            q8.n1 r0 = r1.f70235l0
            android.view.View r0 = r0.f30564d
            r0.setVisibility(r9)
            com.apple.android.music.common.views.CustomCheckBox r0 = r1.f70237n0
            r0.setVisibility(r15)
        L369:
            long r4 = r50 & r48
            int r0 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r0 == 0) goto L396
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70227d0
            if (r10 == 0) goto L380
            int r2 = r10.getIntrinsicWidth()
            int r4 = r10.getIntrinsicHeight()
            r5 = 0
            r10.setBounds(r5, r5, r2, r4)
            goto L381
        L380:
            r5 = 0
        L381:
            android.graphics.drawable.Drawable[] r2 = r0.getCompoundDrawablesRelative()
            r4 = r2[r5]
            r18 = 1
            r5 = r2[r18]
            r7 = 3
            r2 = r2[r7]
            r0.setCompoundDrawablesRelative(r4, r5, r10, r2)
            q8.Rd r0 = r1.f70238o0
            r0.q0(r3)
        L396:
            long r2 = r50 & r34
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L3a8
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70228e0
            I2.e.a(r0, r6)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70228e0
            r2 = r27
            r0.setVisibility(r2)
        L3a8:
            long r2 = r50 & r21
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L3bc
            com.apple.android.music.common.views.EditorsTextParagraph r0 = r1.f70229f0
            r12 = r26
            I2.e.a(r0, r12)
            com.apple.android.music.common.views.EditorsTextParagraph r0 = r1.f70229f0
            r4 = r31
            r0.setVisibility(r4)
        L3bc:
            r2 = 1048576(0x100000, double:5.180654E-318)
            long r2 = r50 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L3e3
            com.apple.android.music.common.CustomImageView r0 = r1.f70230g0
            r5 = 0
            r0.setDefaultBackgroundVisible(r5)
            q8.n1 r0 = r1.f70235l0
            r0.r0(r5)
            q8.n1 r0 = r1.f70235l0
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.p0(r2)
            q8.t1 r0 = r1.f70236m0
            r0.q0(r5)
            q8.t1 r0 = r1.f70236m0
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.r0(r2)
        L3e3:
            if (r19 == 0) goto L400
            androidx.databinding.f r0 = r1.f30570k
            r18 = r0
            q8.w0 r18 = (p338q8.InterfaceC6171w0) r18
            com.apple.android.music.common.CustomImageView r0 = r1.f70230g0
            j7.a r22 = p199j7.a.BOUNDED_BOX
            com.apple.android.music.i0 r23 = com.apple.android.music.EnumC3607i0.SQUARE
            r21 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r19 = r0
            r24 = r42
            p338q8.G0.m(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
        L400:
            r2 = 1049088(0x100200, double:5.183183E-318)
            long r2 = r50 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L411
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70231h0
            r2 = r43
            I2.e.a(r0, r2)
            goto L413
        L411:
            r2 = r43
        L413:
            r3 = 1050112(0x100600, double:5.188243E-318)
            long r3 = r50 & r3
            int r0 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r0 == 0) goto L423
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70231h0
            r3 = r45
            p338q8.T1.c(r0, r3, r2)
        L423:
            r2 = 1048832(0x100100, double:5.18192E-318)
            long r2 = r50 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L433
            q8.n1 r0 = r1.f70235l0
            r2 = r44
            r0.o0(r2)
        L433:
            r2 = 1048608(0x100020, double:5.18081E-318)
            long r2 = r50 & r2
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L443
            com.apple.android.music.common.views.CustomCheckBox r0 = r1.f70237n0
            r2 = r39
            I2.a.a(r0, r2)
        L443:
            long r2 = r50 & r29
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto L450
            android.view.TextureView r0 = r1.f70239p0
            r4 = r36
            r0.setVisibility(r4)
        L450:
            q8.Rd r0 = r1.f70238o0
            r0.m()
            q8.Db r0 = r1.f70223Z
            r0.m()
            q8.t1 r0 = r1.f70236m0
            r0.m()
            q8.n1 r0 = r1.f70235l0
            r0.m()
            return
        L465:
            r0 = move-exception
            monitor-exit(r54)     // Catch: java.lang.Throwable -> L465
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70334G0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L35
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.Rd r0 = r4.f70238o0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Db r0 = r4.f70223Z
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.t1 r0 = r4.f70236m0
            boolean r0 = r0.v()
            if (r0 == 0) goto L2a
            return r1
        L2a:
            q8.n1 r4 = r4.f70235l0
            boolean r4 = r4.v()
            if (r4 == 0) goto L33
            return r1
        L33:
            r4 = 0
            return r4
        L35:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 1048576(0x100000, double:5.180654E-318)
            r2.f70334G0 = r0     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            q8.Rd r0 = r2.f70238o0
            r0.x()
            q8.Db r0 = r2.f70223Z
            r0.x()
            q8.t1 r0 = r2.f70236m0
            r0.x()
            q8.n1 r0 = r2.f70235l0
            r0.x()
            r2.b0()
            return
        L1f:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1f
            throw r0
    }
}
