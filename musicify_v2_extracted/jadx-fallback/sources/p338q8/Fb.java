package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Fb extends p338q8.Db {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public long f69941f0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 26
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2.o0(r4)
            return r1
        Lb:
            r0 = 211(0xd3, float:2.96E-43)
            if (r0 != r3) goto L15
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.q0(r4)
            return r1
        L15:
            r0 = 32
            if (r0 != r3) goto L1f
            java.lang.Integer r4 = (java.lang.Integer) r4
            r2.p0(r4)
            return r1
        L1f:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r26 = this;
            r1 = r26
            monitor-enter(r26)
            long r2 = r1.f69941f0     // Catch: java.lang.Throwable -> L19e
            r4 = 0
            r1.f69941f0 = r4     // Catch: java.lang.Throwable -> L19e
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L19e
            java.lang.Integer r6 = r1.f69783d0
            java.lang.Boolean r7 = r1.f69782c0
            java.lang.Integer r8 = r1.f69784e0
            r9 = 12
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 524288(0x80000, double:2.590327E-318)
            r14 = 8
            r15 = 0
            if (r11 == 0) goto La0
            r16 = 1
            com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.DolbyAtmos
            boolean r0 = com.apple.android.music.util.AudioDeviceCapabilities.a(r8, r0)
            r17 = r4
            com.apple.android.music.model.AudioCapability r4 = com.apple.android.music.model.AudioCapability.HiResLossless
            boolean r4 = com.apple.android.music.util.AudioDeviceCapabilities.a(r8, r4)
            android.view.View r5 = r1.f30564d
            android.content.Context r5 = r5.getContext()
            boolean r5 = com.apple.android.music.collection.mediaapi.controller.b.c.h(r5, r8)
            if (r11 == 0) goto L46
            if (r0 == 0) goto L42
            r19 = 655360(0xa0000, double:3.23791E-318)
        L3f:
            long r2 = r2 | r19
            goto L46
        L42:
            r19 = 327680(0x50000, double:1.618954E-318)
            goto L3f
        L46:
            long r19 = r2 & r9
            int r11 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r11 == 0) goto L56
            if (r4 == 0) goto L53
            r19 = 8192(0x2000, double:4.0474E-320)
        L50:
            long r2 = r2 | r19
            goto L56
        L53:
            r19 = 4096(0x1000, double:2.0237E-320)
            goto L50
        L56:
            long r19 = r2 & r12
            int r11 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r11 == 0) goto L67
            if (r4 == 0) goto L64
            r19 = 32768(0x8000, double:1.61895E-319)
        L61:
            long r2 = r2 | r19
            goto L67
        L64:
            r19 = 16384(0x4000, double:8.095E-320)
            goto L61
        L67:
            long r19 = r2 & r9
            int r11 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r11 == 0) goto L77
            if (r5 == 0) goto L74
            r19 = 128(0x80, double:6.3E-322)
        L71:
            long r2 = r2 | r19
            goto L77
        L74:
            r19 = 64
            goto L71
        L77:
            if (r0 == 0) goto L7b
            r11 = r15
            goto L7c
        L7b:
            r11 = r14
        L7c:
            r19 = r4 ^ 1
            if (r4 == 0) goto L83
            r20 = r15
            goto L85
        L83:
            r20 = r14
        L85:
            if (r5 == 0) goto L89
            r5 = r15
            goto L8a
        L89:
            r5 = r14
        L8a:
            long r21 = r2 & r9
            int r21 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            if (r21 == 0) goto L96
            if (r4 != 0) goto L9d
            r21 = 512(0x200, double:2.53E-321)
        L94:
            long r2 = r2 | r21
        L96:
            r24 = r9
            r9 = r20
            r20 = r24
            goto Lad
        L9d:
            r21 = 256(0x100, double:1.265E-321)
            goto L94
        La0:
            r17 = r4
            r16 = 1
            r20 = r9
            r0 = r15
            r4 = r0
            r5 = r4
            r9 = r5
            r11 = r9
            r19 = r11
        Lad:
            r22 = 16896(0x4200, double:8.3477E-320)
            long r22 = r2 & r22
            int r10 = (r22 > r17 ? 1 : (r22 == r17 ? 0 : -1))
            if (r10 == 0) goto Lbc
            com.apple.android.music.model.AudioCapability r10 = com.apple.android.music.model.AudioCapability.Lossless
            boolean r8 = com.apple.android.music.util.AudioDeviceCapabilities.a(r8, r10)
            goto Lbd
        Lbc:
            r8 = r15
        Lbd:
            long r22 = r2 & r20
            int r10 = (r22 > r17 ? 1 : (r22 == r17 ? 0 : -1))
            if (r10 == 0) goto Le0
            if (r19 == 0) goto Lc8
            r19 = r8
            goto Lca
        Lc8:
            r19 = r15
        Lca:
            if (r10 == 0) goto Ld6
            if (r19 == 0) goto Ld3
            r22 = 32
        Ld0:
            long r2 = r2 | r22
            goto Ld6
        Ld3:
            r22 = 16
            goto Ld0
        Ld6:
            if (r19 == 0) goto Lda
            r10 = r15
            goto Ldb
        Lda:
            r10 = r14
        Ldb:
            r22 = r12
            r12 = r19
            goto Le4
        Le0:
            r22 = r12
            r10 = r15
            r12 = r10
        Le4:
            long r22 = r2 & r22
            int r13 = (r22 > r17 ? 1 : (r22 == r17 ? 0 : -1))
            if (r13 == 0) goto Lf0
            if (r4 == 0) goto Led
            goto Lf2
        Led:
            r16 = r8
            goto Lf2
        Lf0:
            r16 = r15
        Lf2:
            long r22 = r2 & r20
            int r8 = (r22 > r17 ? 1 : (r22 == r17 ? 0 : -1))
            if (r8 == 0) goto L10d
            if (r0 == 0) goto Lfb
            goto Lfd
        Lfb:
            r16 = r15
        Lfd:
            if (r8 == 0) goto L109
            if (r16 == 0) goto L106
            r22 = 2048(0x800, double:1.012E-320)
        L103:
            long r2 = r2 | r22
            goto L109
        L106:
            r22 = 1024(0x400, double:5.06E-321)
            goto L103
        L109:
            if (r16 == 0) goto L10c
            r14 = r15
        L10c:
            r15 = r14
        L10d:
            long r13 = r2 & r20
            int r8 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r8 == 0) goto L13b
            android.widget.LinearLayout r8 = r1.f69777X
            r8.setVisibility(r5)
            android.widget.ImageView r5 = r1.f69778Y
            r5.setVisibility(r11)
            android.widget.ImageView r5 = r1.f69778Y
            r5.setEnabled(r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69779Z
            r0.setVisibility(r9)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69779Z
            r0.setEnabled(r4)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69780a0
            r0.setVisibility(r10)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69780a0
            r0.setEnabled(r12)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69781b0
            r0.setVisibility(r15)
        L13b:
            r4 = 11
            long r2 = r2 & r4
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L19d
            android.widget.ImageView r0 = r1.f69778Y
            android.view.animation.PathInterpolator r2 = p338q8.T1.f71163a
            java.lang.String r2 = "view"
            kotlin.jvm.internal.l.g(r0, r2)
            android.content.Context r2 = r0.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            if (r7 != 0) goto L15e
            r3 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r2 = r2.getColor(r3)
            goto L17d
        L15e:
            int[][] r2 = p258m7.d.l
            boolean r2 = r7.booleanValue()
            m7.d r2 = m7.d.b.a(r2)
            java.lang.String r3 = "it"
            kotlin.jvm.internal.l.g(r2, r3)
            int r2 = r2.f65125b
            if (r6 == 0) goto L17d
            int r3 = r6.intValue()
            boolean r4 = r7.booleanValue()
            int r2 = com.apple.android.music.utils.F.a(r3, r2, r4)
        L17d:
            android.content.res.ColorStateList r2 = android.content.res.ColorStateList.valueOf(r2)
            r0.setImageTintList(r2)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69779Z
            p338q8.T1.k(r0, r7, r6)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69779Z
            p338q8.T1.h(r0, r7, r6)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69780a0
            p338q8.T1.k(r0, r7, r6)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69780a0
            p338q8.T1.h(r0, r7, r6)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69781b0
            p338q8.T1.k(r0, r7, r6)
        L19d:
            return
        L19e:
            r0 = move-exception
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L19e
            throw r0
    }

    @Override // p338q8.Db
    public final void o0(java.lang.Integer r5) {
            r4 = this;
            r4.f69783d0 = r5
            monitor-enter(r4)
            long r0 = r4.f69941f0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f69941f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 26
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Db
    public final void p0(java.lang.Integer r5) {
            r4 = this;
            r4.f69784e0 = r5
            monitor-enter(r4)
            long r0 = r4.f69941f0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f69941f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 32
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Db
    public final void q0(java.lang.Boolean r5) {
            r4 = this;
            r4.f69782c0 = r5
            monitor-enter(r4)
            long r0 = r4.f69941f0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f69941f0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 211(0xd3, float:2.96E-43)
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
            long r0 = r4.f69941f0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 8
            r2.f69941f0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
