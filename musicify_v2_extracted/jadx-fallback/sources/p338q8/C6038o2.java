package p338q8;

/* JADX INFO: renamed from: q8.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6038o2 extends p338q8.E1 implements U8.b.a {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final android.widget.LinearLayout f73101c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final android.widget.ImageView f73102d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.b f73103e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f73104f0;

    public C6038o2(androidx.databinding.f r7, android.view.View r8) {
            r6 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r7, r8, r0, r1, r1)
            r2 = 2
            r2 = r0[r2]
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r3 = 1
            r4 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r6.<init>(r7, r8, r2, r4)
            r4 = -1
            r6.f73104f0 = r4
            android.view.View r7 = r6.f69831X
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r7.setTag(r1)
            android.view.View r7 = r6.f69834a0
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r7.setTag(r1)
            r7 = 0
            r7 = r0[r7]
            android.widget.LinearLayout r7 = (android.widget.LinearLayout) r7
            r6.f73101c0 = r7
            r7.setTag(r1)
            r7 = 3
            r7 = r0[r7]
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r6.f73102d0 = r7
            r7.setTag(r1)
            r7 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r8.setTag(r7, r6)
            U8.b r7 = new U8.b
            r7.<init>(r6, r3)
            r6.f73103e0 = r7
            r6.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L37
        L3:
            com.apple.android.music.model.ConnectPost r5 = (com.apple.android.music.model.ConnectPost) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f73104f0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f73104f0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 269(0x10d, float:3.77E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f73104f0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f73104f0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 87
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f73104f0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f73104f0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            java.lang.Object r3 = r1.f69832Y
            com.apple.android.music.common.R0 r3 = (com.apple.android.music.common.R0) r3
            int r0 = r1.f69833Z
            java.lang.Object r1 = r1.f69835b0
            com.apple.android.music.model.ConnectPost r1 = (com.apple.android.music.model.ConnectPost) r1
            if (r3 == 0) goto Lf
            r3.z(r0, r2, r1)
        Lf:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f69833Z = r6
            monitor-enter(r5)
            long r6 = r5.f73104f0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f73104f0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L3f
            com.apple.android.music.model.ConnectPost r7 = (com.apple.android.music.model.ConnectPost) r7
            r5.n0(r1, r7)
            r5.f69835b0 = r7
            monitor-enter(r5)
            long r6 = r5.f73104f0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f73104f0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 95
            if (r2 != r6) goto L5a
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f69832Y = r7
            monitor-enter(r5)
            long r6 = r5.f73104f0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f73104f0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r32 = this;
            r1 = r32
            monitor-enter(r32)
            long r2 = r1.f73104f0     // Catch: java.lang.Throwable -> L182
            r4 = 0
            r1.f73104f0 = r4     // Catch: java.lang.Throwable -> L182
            monitor-exit(r32)     // Catch: java.lang.Throwable -> L182
            int r0 = r1.f69833Z
            java.lang.Object r6 = r1.f69835b0
            com.apple.android.music.model.ConnectPost r6 = (com.apple.android.music.model.ConnectPost) r6
            r7 = 34
            long r9 = r2 & r7
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r10 = 0
            r11 = 8
            r12 = 65536(0x10000, double:3.2379E-319)
            r14 = 131072(0x20000, double:6.4758E-319)
            r16 = 1
            if (r9 == 0) goto L37
            if (r0 != 0) goto L28
            r17 = r16
            goto L2a
        L28:
            r17 = r10
        L2a:
            if (r9 == 0) goto L31
            if (r17 == 0) goto L30
            long r2 = r2 | r14
            goto L31
        L30:
            long r2 = r2 | r12
        L31:
            if (r17 == 0) goto L35
            r9 = r11
            goto L3a
        L35:
            r9 = r10
            goto L3a
        L37:
            r9 = r10
            r17 = r9
        L3a:
            r18 = 51
            long r20 = r2 & r18
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            r21 = 1024(0x400, double:5.06E-321)
            if (r20 == 0) goto L5f
            int r23 = p338q8.C6105s2.f73415b
            com.apple.android.music.storeapi.model.BagConfig r23 = H.C1151a.b()
            if (r23 == 0) goto L51
            boolean r23 = r23.getHasConnectRestrictions()
            goto L53
        L51:
            r23 = r10
        L53:
            if (r20 == 0) goto L61
            if (r23 == 0) goto L5c
            r24 = 2048(0x800, double:1.012E-320)
            long r2 = r2 | r24
            goto L61
        L5c:
            long r2 = r2 | r21
            goto L61
        L5f:
            r23 = r10
        L61:
            r24 = 59
            long r26 = r2 & r24
            int r20 = (r26 > r4 ? 1 : (r26 == r4 ? 0 : -1))
            r26 = 512(0x200, double:2.53E-321)
            if (r20 == 0) goto L87
            if (r6 == 0) goto L72
            int r28 = r6.getLikeCount()
            goto L74
        L72:
            r28 = r10
        L74:
            if (r28 != 0) goto L79
            r29 = r16
            goto L7b
        L79:
            r29 = r10
        L7b:
            if (r20 == 0) goto L8b
            if (r29 == 0) goto L82
            long r2 = r2 | r26
            goto L8b
        L82:
            r30 = 256(0x100, double:1.265E-321)
            long r2 = r2 | r30
            goto L8b
        L87:
            r28 = r10
            r29 = r28
        L8b:
            long r20 = r2 & r21
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r20 == 0) goto La3
            if (r0 != 0) goto L96
            r17 = r16
            goto L98
        L96:
            r17 = r10
        L98:
            long r20 = r2 & r7
            int r0 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r0 == 0) goto La3
            if (r17 == 0) goto La2
            long r2 = r2 | r14
            goto La3
        La2:
            long r2 = r2 | r12
        La3:
            long r12 = r2 & r26
            int r0 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r0 == 0) goto Lb8
            if (r6 == 0) goto Lb0
            int r0 = r6.getCommentCount()
            goto Lb1
        Lb0:
            r0 = r10
        Lb1:
            if (r0 != 0) goto Lb6
            r12 = r16
            goto Lba
        Lb6:
            r12 = r10
            goto Lba
        Lb8:
            r0 = r10
            r12 = r0
        Lba:
            long r13 = r2 & r24
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 64
            if (r13 == 0) goto Ld4
            if (r29 == 0) goto Lc7
            r20 = r12
            goto Lc9
        Lc7:
            r20 = r10
        Lc9:
            if (r13 == 0) goto Ld6
            if (r20 == 0) goto Ld2
            r21 = 128(0x80, double:6.3E-322)
            long r2 = r2 | r21
            goto Ld6
        Ld2:
            long r2 = r2 | r14
            goto Ld6
        Ld4:
            r20 = r10
        Ld6:
            long r21 = r2 & r18
            int r13 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            r21 = 4096(0x1000, double:2.0237E-320)
            if (r13 == 0) goto Lee
            if (r23 == 0) goto Le2
            r17 = r16
        Le2:
            if (r13 == 0) goto Lf0
            if (r17 == 0) goto Leb
            r26 = 8192(0x2000, double:4.0474E-320)
            long r2 = r2 | r26
            goto Lf0
        Leb:
            long r2 = r2 | r21
            goto Lf0
        Lee:
            r17 = r10
        Lf0:
            long r13 = r2 & r14
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 0
            if (r13 == 0) goto L108
            int r13 = p338q8.C6105s2.f73415b
            if (r28 != 0) goto Lfc
            goto L105
        Lfc:
            com.apple.android.music.AppleMusicApplication r13 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r13 = com.apple.android.music.AppleMusicApplication.a.a()
            r13.getResources()
        L105:
            java.lang.String r13 = ""
            goto L109
        L108:
            r13 = r14
        L109:
            long r21 = r2 & r21
            int r15 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r15 == 0) goto L11b
            if (r6 == 0) goto L115
            int r0 = r6.getCommentCount()
        L115:
            if (r0 != 0) goto L11a
            r12 = r16
            goto L11b
        L11a:
            r12 = r10
        L11b:
            long r21 = r2 & r24
            int r0 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r0 == 0) goto L135
            if (r20 == 0) goto L134
            android.view.View r0 = r1.f69834a0
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            android.content.res.Resources r0 = r0.getResources()
            r6 = 2132020191(0x7f140bdf, float:1.9678738E38)
            java.lang.String r0 = r0.getString(r6)
            r14 = r0
            goto L135
        L134:
            r14 = r13
        L135:
            long r20 = r2 & r18
            int r0 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r0 == 0) goto L14f
            if (r17 == 0) goto L13e
            goto L140
        L13e:
            r16 = r12
        L140:
            if (r0 == 0) goto L14c
            if (r16 == 0) goto L149
            r12 = 32768(0x8000, double:1.61895E-319)
        L147:
            long r2 = r2 | r12
            goto L14c
        L149:
            r12 = 16384(0x4000, double:8.095E-320)
            goto L147
        L14c:
            if (r16 == 0) goto L14f
            r10 = r11
        L14f:
            long r11 = r2 & r18
            int r0 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r0 == 0) goto L15c
            android.view.View r0 = r1.f69831X
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r0.setVisibility(r10)
        L15c:
            long r10 = r2 & r24
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 == 0) goto L169
            android.view.View r0 = r1.f69834a0
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            I2.e.a(r0, r14)
        L169:
            r10 = 32
            long r10 = r10 & r2
            int r0 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r0 == 0) goto L177
            android.widget.LinearLayout r0 = r1.f73101c0
            U8.b r6 = r1.f73103e0
            r0.setOnClickListener(r6)
        L177:
            long r2 = r2 & r7
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L181
            android.widget.ImageView r0 = r1.f73102d0
            r0.setVisibility(r9)
        L181:
            return
        L182:
            r0 = move-exception
            monitor-exit(r32)     // Catch: java.lang.Throwable -> L182
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73104f0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 32
            r2.f73104f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
