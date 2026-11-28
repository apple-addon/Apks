package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W4 extends p338q8.V4 implements U8.a.InterfaceC0232a {

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71419D0 = null;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final U8.a f71420A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public final U8.a f71421B0;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public long f71422C0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final U8.a f71423y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final U8.a f71424z0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.W4.f71419D0 = r0
            r1 = 2131362551(0x7f0a02f7, float:1.8344886E38)
            r2 = 12
            r0.put(r1, r2)
            r1 = 2131363954(0x7f0a0872, float:1.8347731E38)
            r2 = 13
            r0.put(r1, r2)
            r1 = 2131362066(0x7f0a0112, float:1.8343902E38)
            r2 = 14
            r0.put(r1, r2)
            r1 = 2131362064(0x7f0a0110, float:1.8343898E38)
            r2 = 15
            r0.put(r1, r2)
            r1 = 2131362573(0x7f0a030d, float:1.834493E38)
            r2 = 16
            r0.put(r1, r2)
            r1 = 2131362575(0x7f0a030f, float:1.8344934E38)
            r2 = 17
            r0.put(r1, r2)
            return
    }

    public W4(androidx.databinding.f r23, android.view.View r24) {
            r22 = this;
            r2 = r24
            android.util.SparseIntArray r0 = p338q8.W4.f71419D0
            r1 = 18
            r3 = 0
            r4 = r23
            java.lang.Object[] r18 = androidx.databinding.ViewDataBinding.C(r4, r2, r1, r3, r0)
            r0 = 15
            r0 = r18[r0]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r0 = 14
            r0 = r18[r0]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r0 = 4
            r1 = r18[r0]
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            r5 = 3
            r6 = r18[r5]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r7 = 12
            r7 = r18[r7]
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            r8 = 16
            r8 = r18[r8]
            android.view.View r8 = (android.view.View) r8
            r9 = 5
            r9 = r18[r9]
            android.view.View r9 = (android.view.View) r9
            r10 = 17
            r10 = r18[r10]
            android.view.View r10 = (android.view.View) r10
            r11 = 11
            r11 = r18[r11]
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r12 = 10
            r12 = r18[r12]
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r13 = 13
            r13 = r18[r13]
            com.apple.android.music.common.views.CustomTextView r13 = (com.apple.android.music.common.views.CustomTextView) r13
            r14 = 8
            r14 = r18[r14]
            com.apple.android.music.common.views.CustomTextView r14 = (com.apple.android.music.common.views.CustomTextView) r14
            r15 = 7
            r15 = r18[r15]
            com.apple.android.music.common.views.CustomTextView r15 = (com.apple.android.music.common.views.CustomTextView) r15
            r16 = 9
            r16 = r18[r16]
            com.apple.android.music.common.views.CustomSwitch r16 = (com.apple.android.music.common.views.CustomSwitch) r16
            r0 = 1
            r19 = r18[r0]
            com.apple.android.music.common.views.CustomSwitch r19 = (com.apple.android.music.common.views.CustomSwitch) r19
            r0 = 2
            r20 = r18[r0]
            com.apple.android.music.common.views.CustomSwitch r20 = (com.apple.android.music.common.views.CustomSwitch) r20
            r21 = 6
            r21 = r18[r21]
            com.apple.android.music.common.views.CustomSwitch r21 = (com.apple.android.music.common.views.CustomSwitch) r21
            r0 = r22
            r3 = r1
            r1 = r4
            r4 = r6
            r5 = r7
            r6 = r8
            r7 = r9
            r8 = r10
            r9 = r11
            r10 = r12
            r11 = r13
            r12 = r14
            r13 = r15
            r14 = r16
            r15 = r19
            r16 = r20
            r17 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r3 = -1
            r0.f71422C0 = r3
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71305X
            r3 = 0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71306Y
            r1.setTag(r3)
            android.view.View r1 = r0.f71309b0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71311d0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71312e0
            r1.setTag(r3)
            r1 = 0
            r1 = r18[r1]
            android.widget.LinearLayout r1 = (android.widget.LinearLayout) r1
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71314g0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f71315h0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomSwitch r1 = r0.f71316i0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomSwitch r1 = r0.f71317j0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomSwitch r1 = r0.f71318k0
            r1.setTag(r3)
            com.apple.android.music.common.views.CustomSwitch r1 = r0.f71319l0
            r1.setTag(r3)
            r1 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r1, r0)
            U8.a r1 = new U8.a
            r2 = 4
            r1.<init>(r0, r2)
            r0.f71423y0 = r1
            U8.a r1 = new U8.a
            r2 = 1
            r1.<init>(r0, r2)
            r0.f71424z0 = r1
            U8.a r1 = new U8.a
            r2 = 2
            r1.<init>(r0, r2)
            r0.f71420A0 = r1
            U8.a r1 = new U8.a
            r2 = 3
            r1.<init>(r0, r2)
            r0.f71421B0 = r1
            r0.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f71422C0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71422C0 = r3     // Catch: java.lang.Throwable -> L12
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

    @Override // U8.a.InterfaceC0232a
    public final void i(int r2, android.widget.CompoundButton r3, boolean r4) {
            r1 = this;
            r4 = 1
            if (r2 == r4) goto L43
            r4 = 2
            if (r2 == r4) goto L31
            r4 = 3
            if (r2 == r4) goto L1f
            r4 = 4
            if (r2 == r4) goto Ld
            goto L54
        Ld:
            com.apple.android.music.common.R0 r2 = r1.f71328u0
            int r4 = r1.f71330w0
            com.apple.android.music.model.CollectionItemView r1 = r1.f71329v0
            if (r2 == 0) goto L54
            if (r3 == 0) goto L54
            boolean r0 = r3.isChecked()
            r2.e(r3, r0, r1, r4)
            return
        L1f:
            com.apple.android.music.common.R0 r2 = r1.f71328u0
            int r4 = r1.f71330w0
            com.apple.android.music.model.CollectionItemView r1 = r1.f71329v0
            if (r2 == 0) goto L54
            if (r3 == 0) goto L54
            boolean r0 = r3.isChecked()
            r2.e(r3, r0, r1, r4)
            return
        L31:
            com.apple.android.music.common.R0 r2 = r1.f71328u0
            int r4 = r1.f71330w0
            com.apple.android.music.model.CollectionItemView r1 = r1.f71329v0
            if (r2 == 0) goto L54
            if (r3 == 0) goto L54
            boolean r0 = r3.isChecked()
            r2.e(r3, r0, r1, r4)
            return
        L43:
            com.apple.android.music.common.R0 r2 = r1.f71328u0
            int r4 = r1.f71330w0
            com.apple.android.music.model.CollectionItemView r1 = r1.f71329v0
            if (r2 == 0) goto L54
            if (r3 == 0) goto L54
            boolean r0 = r3.isChecked()
            r2.e(r3, r0, r1, r4)
        L54:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 106(0x6a, float:1.49E-43)
            r1 = 1
            if (r0 != r6) goto Lf
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.s0(r6)
            return r1
        Lf:
            r0 = 0
            r2 = 92
            if (r2 != r6) goto L2e
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r0, r7)
            r5.f71329v0 = r7
            monitor-enter(r5)
            long r6 = r5.f71422C0     // Catch: java.lang.Throwable -> L2b
            r3 = 1
            long r6 = r6 | r3
            r5.f71422C0 = r6     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2b
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L2b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L2b
            throw r6
        L2e:
            r2 = 256(0x100, float:3.59E-43)
            if (r2 != r6) goto L3c
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.w0(r6)
            return r1
        L3c:
            r2 = 88
            if (r2 != r6) goto L46
            com.apple.android.music.model.PushNotificationSetting r7 = (com.apple.android.music.model.PushNotificationSetting) r7
            r5.p0(r7)
            return r1
        L46:
            r2 = 150(0x96, float:2.1E-43)
            if (r2 != r6) goto L50
            com.apple.android.music.model.PushNotificationSetting r7 = (com.apple.android.music.model.PushNotificationSetting) r7
            r5.u0(r7)
            return r1
        L50:
            r2 = 24
            if (r2 != r6) goto L5a
            com.apple.android.music.model.PushNotificationSetting r7 = (com.apple.android.music.model.PushNotificationSetting) r7
            r5.o0(r7)
            return r1
        L5a:
            r2 = 336(0x150, float:4.71E-43)
            if (r2 != r6) goto L79
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71330w0 = r6
            monitor-enter(r5)
            long r6 = r5.f71422C0     // Catch: java.lang.Throwable -> L76
            r3 = 64
            long r6 = r6 | r3
            r5.f71422C0 = r6     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L76:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r6
        L79:
            r2 = 107(0x6b, float:1.5E-43)
            if (r2 != r6) goto L87
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.t0(r6)
            return r1
        L87:
            r2 = 95
            if (r2 != r6) goto L91
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.q0(r7)
            return r1
        L91:
            r2 = 105(0x69, float:1.47E-43)
            if (r2 != r6) goto L9f
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.r0(r6)
            return r1
        L9f:
            r2 = 232(0xe8, float:3.25E-43)
            if (r2 != r6) goto Lad
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.v0(r6)
            return r1
        Lad:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r46 = this;
            r1 = r46
            monitor-enter(r46)
            long r2 = r1.f71422C0     // Catch: java.lang.Throwable -> L25c
            r4 = 0
            r1.f71422C0 = r4     // Catch: java.lang.Throwable -> L25c
            monitor-exit(r46)     // Catch: java.lang.Throwable -> L25c
            boolean r0 = r1.f71322o0
            boolean r6 = r1.f71324q0
            com.apple.android.music.model.PushNotificationSetting r7 = r1.f71327t0
            com.apple.android.music.model.PushNotificationSetting r8 = r1.f71325r0
            com.apple.android.music.model.PushNotificationSetting r9 = r1.f71326s0
            boolean r10 = r1.f71320m0
            boolean r11 = r1.f71321n0
            boolean r12 = r1.f71323p0
            r13 = 2048(0x800, double:1.012E-320)
            long r15 = r2 & r13
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L4a
            if (r15 == 0) goto L33
            boolean r15 = p338q8.G0.i()
            if (r15 == 0) goto L2f
            r15 = 134217728(0x8000000, double:6.63123685E-316)
        L2d:
            long r2 = r2 | r15
            goto L33
        L2f:
            r15 = 67108864(0x4000000, double:3.3156184E-316)
            goto L2d
        L33:
            long r15 = r2 & r13
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L4a
            java.text.DateFormat r15 = p338q8.G0.f69971a
            boolean r15 = p200j8.w.c()
            if (r15 == 0) goto L46
            r15 = 2097152(0x200000, double:1.036131E-317)
        L44:
            long r2 = r2 | r15
            goto L4a
        L46:
            r15 = 1048576(0x100000, double:5.180654E-318)
            goto L44
        L4a:
            r15 = 2052(0x804, double:1.014E-320)
            long r17 = r2 & r15
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r18 = 4198400(0x401000, double:2.074285E-317)
            r20 = 8396800(0x802000, double:4.1485704E-317)
            r22 = 0
            if (r17 == 0) goto L92
            if (r17 == 0) goto L60
            if (r6 == 0) goto L63
            long r2 = r2 | r20
        L60:
            r23 = r4
            goto L66
        L63:
            long r2 = r2 | r18
            goto L60
        L66:
            r4 = 2131100731(0x7f06043b, float:1.7813852E38)
            if (r6 == 0) goto L77
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71314g0
            r25 = r13
            r13 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r5 = androidx.databinding.ViewDataBinding.p(r5, r13)
            goto L7f
        L77:
            r25 = r13
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71314g0
            int r5 = androidx.databinding.ViewDataBinding.p(r5, r4)
        L7f:
            if (r6 == 0) goto L8b
            com.apple.android.music.common.views.CustomTextView r4 = r1.f71315h0
            r13 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r4 = androidx.databinding.ViewDataBinding.p(r4, r13)
            goto L99
        L8b:
            com.apple.android.music.common.views.CustomTextView r13 = r1.f71315h0
            int r4 = androidx.databinding.ViewDataBinding.p(r13, r4)
            goto L99
        L92:
            r23 = r4
            r25 = r13
            r4 = r22
            r5 = r4
        L99:
            r13 = 2058(0x80a, double:1.017E-320)
            long r27 = r2 & r13
            int r17 = (r27 > r23 ? 1 : (r27 == r23 ? 0 : -1))
            r27 = 33554432(0x2000000, double:1.6578092E-316)
            r29 = 1
            if (r17 == 0) goto Lba
            if (r7 == 0) goto Lab
            r30 = r29
            goto Lad
        Lab:
            r30 = r22
        Lad:
            if (r17 == 0) goto Lbc
            if (r30 == 0) goto Lb4
            long r2 = r2 | r27
            goto Lbc
        Lb4:
            r31 = 16777216(0x1000000, double:8.289046E-317)
            long r2 = r2 | r31
            goto Lbc
        Lba:
            r30 = r22
        Lbc:
            r31 = 2192(0x890, double:1.083E-320)
            long r33 = r2 & r31
            int r17 = (r33 > r23 ? 1 : (r33 == r23 ? 0 : -1))
            r33 = 131072(0x20000, double:6.4758E-319)
            if (r17 == 0) goto Ldb
            if (r8 == 0) goto Lcc
            r35 = r29
            goto Lce
        Lcc:
            r35 = r22
        Lce:
            if (r17 == 0) goto Ldd
            if (r35 == 0) goto Ld5
            long r2 = r2 | r33
            goto Ldd
        Ld5:
            r36 = 65536(0x10000, double:3.2379E-319)
            long r2 = r2 | r36
            goto Ldd
        Ldb:
            r35 = r22
        Ldd:
            r36 = 2592(0xa20, double:1.2806E-320)
            long r38 = r2 & r36
            int r17 = (r38 > r23 ? 1 : (r38 == r23 ? 0 : -1))
            r38 = 32768(0x8000, double:1.61895E-319)
            if (r17 == 0) goto Lf9
            if (r9 == 0) goto Leb
            goto Led
        Leb:
            r29 = r22
        Led:
            if (r17 == 0) goto Lfb
            if (r29 == 0) goto Lf4
            long r2 = r2 | r38
            goto Lfb
        Lf4:
            r40 = 16384(0x4000, double:8.095E-320)
            long r2 = r2 | r40
            goto Lfb
        Lf9:
            r29 = r22
        Lfb:
            r40 = 3076(0xc04, double:1.5197E-320)
            long r42 = r2 & r40
            int r17 = (r42 > r23 ? 1 : (r42 == r23 ? 0 : -1))
            r42 = 524288(0x80000, double:2.590327E-318)
            if (r17 == 0) goto L112
            if (r17 == 0) goto L112
            if (r12 == 0) goto L10d
            long r2 = r2 | r42
            goto L112
        L10d:
            r44 = 262144(0x40000, double:1.295163E-318)
            long r2 = r2 | r44
        L112:
            long r42 = r2 & r42
            int r17 = (r42 > r23 ? 1 : (r42 == r23 ? 0 : -1))
            if (r17 == 0) goto L125
            long r42 = r2 & r15
            int r17 = (r42 > r23 ? 1 : (r42 == r23 ? 0 : -1))
            if (r17 == 0) goto L125
            if (r6 == 0) goto L123
            long r2 = r2 | r20
            goto L125
        L123:
            long r2 = r2 | r18
        L125:
            long r17 = r2 & r38
            int r17 = (r17 > r23 ? 1 : (r17 == r23 ? 0 : -1))
            r18 = 0
            if (r17 == 0) goto L134
            if (r9 == 0) goto L134
            java.lang.Boolean r9 = r9.getIsEnabled()
            goto L136
        L134:
            r9 = r18
        L136:
            long r19 = r2 & r33
            int r17 = (r19 > r23 ? 1 : (r19 == r23 ? 0 : -1))
            if (r17 == 0) goto L143
            if (r8 == 0) goto L143
            java.lang.Boolean r8 = r8.getIsEnabled()
            goto L145
        L143:
            r8 = r18
        L145:
            long r19 = r2 & r27
            int r17 = (r19 > r23 ? 1 : (r19 == r23 ? 0 : -1))
            if (r17 == 0) goto L151
            if (r7 == 0) goto L151
            java.lang.Boolean r18 = r7.getIsEnabled()
        L151:
            long r19 = r2 & r36
            int r7 = (r19 > r23 ? 1 : (r19 == r23 ? 0 : -1))
            if (r7 == 0) goto L15e
            if (r29 == 0) goto L160
            boolean r11 = r9.booleanValue()
            goto L160
        L15e:
            r11 = r22
        L160:
            long r19 = r2 & r31
            int r9 = (r19 > r23 ? 1 : (r19 == r23 ? 0 : -1))
            if (r9 == 0) goto L16d
            if (r35 == 0) goto L16f
            boolean r10 = r8.booleanValue()
            goto L16f
        L16d:
            r10 = r22
        L16f:
            long r19 = r2 & r40
            int r8 = (r19 > r23 ? 1 : (r19 == r23 ? 0 : -1))
            if (r8 == 0) goto L178
            if (r12 == 0) goto L178
            goto L17a
        L178:
            r6 = r22
        L17a:
            long r13 = r13 & r2
            int r13 = (r13 > r23 ? 1 : (r13 == r23 ? 0 : -1))
            if (r13 == 0) goto L186
            if (r30 == 0) goto L188
            boolean r0 = r18.booleanValue()
            goto L188
        L186:
            r0 = r22
        L188:
            long r17 = r2 & r25
            int r14 = (r17 > r23 ? 1 : (r17 == r23 ? 0 : -1))
            if (r14 == 0) goto L221
            com.apple.android.music.common.views.CustomTextView r14 = r1.f71305X
            java.text.DateFormat r17 = p338q8.G0.f69971a
            boolean r17 = p200j8.w.c()
            r18 = 8
            r19 = r15
            if (r17 == 0) goto L19f
            r15 = r22
            goto L1a1
        L19f:
            r15 = r18
        L1a1:
            r14.setVisibility(r15)
            com.apple.android.music.common.views.CustomTextView r14 = r1.f71306Y
            boolean r15 = p200j8.w.c()
            if (r15 == 0) goto L1af
            r15 = r22
            goto L1b1
        L1af:
            r15 = r18
        L1b1:
            r14.setVisibility(r15)
            android.view.View r14 = r1.f71309b0
            boolean r15 = p200j8.w.c()
            if (r15 == 0) goto L1bf
            r15 = r22
            goto L1c1
        L1bf:
            r15 = r18
        L1c1:
            r14.setVisibility(r15)
            com.apple.android.music.common.views.CustomTextView r14 = r1.f71311d0
            boolean r15 = p338q8.G0.i()
            if (r15 == 0) goto L1cf
            r15 = r22
            goto L1d1
        L1cf:
            r15 = r18
        L1d1:
            r14.setVisibility(r15)
            com.apple.android.music.common.views.CustomTextView r14 = r1.f71312e0
            boolean r15 = p338q8.G0.i()
            if (r15 == 0) goto L1df
            r15 = r22
            goto L1e1
        L1df:
            r15 = r18
        L1e1:
            r14.setVisibility(r15)
            com.apple.android.music.common.views.CustomSwitch r14 = r1.f71316i0
            boolean r15 = p338q8.G0.i()
            if (r15 == 0) goto L1ef
            r15 = r22
            goto L1f1
        L1ef:
            r15 = r18
        L1f1:
            r14.setVisibility(r15)
            com.apple.android.music.common.views.CustomSwitch r14 = r1.f71316i0
            U8.a r15 = r1.f71423y0
            r14.setOnCheckedChangeListener(r15)
            com.apple.android.music.common.views.CustomSwitch r14 = r1.f71317j0
            U8.a r15 = r1.f71424z0
            r14.setOnCheckedChangeListener(r15)
            com.apple.android.music.common.views.CustomSwitch r14 = r1.f71318k0
            boolean r15 = p200j8.w.c()
            if (r15 == 0) goto L20d
            r15 = r22
            goto L20f
        L20d:
            r15 = r18
        L20f:
            r14.setVisibility(r15)
            com.apple.android.music.common.views.CustomSwitch r14 = r1.f71318k0
            U8.a r15 = r1.f71420A0
            r14.setOnCheckedChangeListener(r15)
            com.apple.android.music.common.views.CustomSwitch r14 = r1.f71319l0
            U8.a r15 = r1.f71421B0
            r14.setOnCheckedChangeListener(r15)
            goto L223
        L221:
            r19 = r15
        L223:
            long r14 = r2 & r19
            int r14 = (r14 > r23 ? 1 : (r14 == r23 ? 0 : -1))
            if (r14 == 0) goto L233
            com.apple.android.music.common.views.CustomTextView r14 = r1.f71314g0
            r14.setTextColor(r5)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71315h0
            r5.setTextColor(r4)
        L233:
            if (r7 == 0) goto L23a
            com.apple.android.music.common.views.CustomSwitch r4 = r1.f71317j0
            I2.a.a(r4, r11)
        L23a:
            r4 = 3072(0xc00, double:1.518E-320)
            long r2 = r2 & r4
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 == 0) goto L246
            com.apple.android.music.common.views.CustomSwitch r2 = r1.f71317j0
            r2.setEnabled(r12)
        L246:
            if (r13 == 0) goto L24d
            com.apple.android.music.common.views.CustomSwitch r2 = r1.f71318k0
            I2.a.a(r2, r0)
        L24d:
            if (r9 == 0) goto L254
            com.apple.android.music.common.views.CustomSwitch r0 = r1.f71319l0
            I2.a.a(r0, r10)
        L254:
            if (r8 == 0) goto L25b
            com.apple.android.music.common.views.CustomSwitch r0 = r1.f71319l0
            r0.setEnabled(r6)
        L25b:
            return
        L25c:
            r0 = move-exception
            monitor-exit(r46)     // Catch: java.lang.Throwable -> L25c
            throw r0
    }

    @Override // p338q8.V4
    public final void o0(com.apple.android.music.model.PushNotificationSetting r5) {
            r4 = this;
            r4.f71326s0 = r5
            monitor-enter(r4)
            long r0 = r4.f71422C0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f71422C0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 24
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.V4
    public final void p0(com.apple.android.music.model.PushNotificationSetting r5) {
            r4 = this;
            r4.f71327t0 = r5
            monitor-enter(r4)
            long r0 = r4.f71422C0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71422C0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 88
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.V4
    public final void q0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f71328u0 = r5
            monitor-enter(r4)
            long r0 = r4.f71422C0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f71422C0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.V4
    public final void r0(boolean r5) {
            r4 = this;
            r4.f71321n0 = r5
            monitor-enter(r4)
            long r0 = r4.f71422C0     // Catch: java.lang.Throwable -> L14
            r2 = 512(0x200, double:2.53E-321)
            long r0 = r0 | r2
            r4.f71422C0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 105(0x69, float:1.47E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.V4
    public final void s0(boolean r5) {
            r4 = this;
            r4.f71322o0 = r5
            monitor-enter(r4)
            long r0 = r4.f71422C0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f71422C0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 106(0x6a, float:1.49E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.V4
    public final void t0(boolean r5) {
            r4 = this;
            r4.f71320m0 = r5
            monitor-enter(r4)
            long r0 = r4.f71422C0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f71422C0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 107(0x6b, float:1.5E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.V4
    public final void u0(com.apple.android.music.model.PushNotificationSetting r5) {
            r4 = this;
            r4.f71325r0 = r5
            monitor-enter(r4)
            long r0 = r4.f71422C0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f71422C0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 150(0x96, float:2.1E-43)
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
            long r0 = r4.f71422C0     // Catch: java.lang.Throwable -> Lc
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

    @Override // p338q8.V4
    public final void v0(boolean r5) {
            r4 = this;
            r4.f71323p0 = r5
            monitor-enter(r4)
            long r0 = r4.f71422C0     // Catch: java.lang.Throwable -> L14
            r2 = 1024(0x400, double:5.06E-321)
            long r0 = r0 | r2
            r4.f71422C0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 232(0xe8, float:3.25E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.V4
    public final void w0(boolean r5) {
            r4 = this;
            r4.f71324q0 = r5
            monitor-enter(r4)
            long r0 = r4.f71422C0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f71422C0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 256(0x100, float:3.59E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 2048(0x800, double:1.012E-320)
            r2.f71422C0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
