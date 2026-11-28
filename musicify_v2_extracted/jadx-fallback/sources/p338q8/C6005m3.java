package p338q8;

/* JADX INFO: renamed from: q8.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6005m3 extends p338q8.AbstractC5988l3 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public long f72940e0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 332(0x14c, float:4.65E-43)
            if (r1 != r5) goto L1c
            java.lang.String r6 = (java.lang.String) r6
            r4.f72845a0 = r6
            monitor-enter(r4)
            long r5 = r4.f72940e0     // Catch: java.lang.Throwable -> L19
            r2 = 1
            long r5 = r5 | r2
            r4.f72940e0 = r5     // Catch: java.lang.Throwable -> L19
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L19:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L19
            throw r5
        L1c:
            r1 = 331(0x14b, float:4.64E-43)
            if (r1 != r5) goto L3b
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f72848d0 = r5
            monitor-enter(r4)
            long r5 = r4.f72940e0     // Catch: java.lang.Throwable -> L38
            r2 = 2
            long r5 = r5 | r2
            r4.f72940e0 = r5     // Catch: java.lang.Throwable -> L38
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L38:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L38
            throw r5
        L3b:
            r1 = 102(0x66, float:1.43E-43)
            if (r1 != r5) goto L56
            java.lang.String[] r6 = (java.lang.String[]) r6
            r4.f72846b0 = r6
            monitor-enter(r4)
            long r5 = r4.f72940e0     // Catch: java.lang.Throwable -> L53
            r2 = 4
            long r5 = r5 | r2
            r4.f72940e0 = r5     // Catch: java.lang.Throwable -> L53
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L53:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L53
            throw r5
        L56:
            r1 = 86
            if (r1 != r5) goto L5f
            java.util.List r6 = (java.util.List) r6
            r4.f72847c0 = r6
            return r0
        L5f:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r43 = this;
            r1 = r43
            monitor-enter(r43)
            long r2 = r1.f72940e0     // Catch: java.lang.Throwable -> L180
            r4 = 0
            r1.f72940e0 = r4     // Catch: java.lang.Throwable -> L180
            monitor-exit(r43)     // Catch: java.lang.Throwable -> L180
            java.lang.String r7 = r1.f72845a0
            boolean r6 = r1.f72848d0
            java.lang.String[] r8 = r1.f72846b0
            r17 = 18
            long r9 = r2 & r17
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r19 = 0
            if (r9 == 0) goto L2a
            if (r9 == 0) goto L25
            if (r6 == 0) goto L22
            r9 = 64
        L20:
            long r2 = r2 | r9
            goto L25
        L22:
            r9 = 32
            goto L20
        L25:
            if (r6 == 0) goto L2a
            r6 = 8
            goto L2c
        L2a:
            r6 = r19
        L2c:
            r9 = 20
            long r9 = r9 & r2
            int r20 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r9 = 17
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto Le5
            androidx.viewpager2.widget.ViewPager2 r9 = r1.f72842X
            android.view.animation.PathInterpolator r10 = p338q8.T1.f71163a
            if (r9 == 0) goto Le5
            androidx.recyclerview.widget.RecyclerView$f r10 = r9.getAdapter()
            boolean r10 = r10 instanceof com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c
            if (r10 == 0) goto Le5
            androidx.recyclerview.widget.RecyclerView$f r9 = r9.getAdapter()
            java.lang.String r10 = "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.ArtworkViewPagerAdapter"
            kotlin.jvm.internal.l.e(r9, r10)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$c r9 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c) r9
            androidx.recyclerview.widget.e<T> r10 = r9.f33600d
            java.util.List<T> r10 = r10.f33401f
            java.lang.String r11 = "getCurrentList(...)"
            kotlin.jvm.internal.l.f(r10, r11)
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r12 = r10
            java.util.Collection r12 = (java.util.Collection) r12
            boolean r13 = r12.isEmpty()
            if (r13 != 0) goto Le5
            int r12 = r12.size()
            r13 = r19
        L6e:
            if (r13 >= r12) goto Ld7
            java.lang.Object r14 = r10.get(r13)
            n7.a$a r14 = (p277n7.a.C0776a) r14
            if (r13 <= 0) goto Lb4
            r15 = r6
            n7.a$a r6 = new n7.a$a
            r16 = r8
            int r8 = r14.f65765b
            r21 = r9
            java.util.List<java.lang.String> r9 = r14.f65766c
            r22 = r10
            java.lang.Integer r10 = r14.f65767d
            r23 = r11
            java.lang.Integer r11 = r14.f65768e
            r24 = r12
            android.graphics.drawable.Drawable r12 = r14.f65769f
            r25 = r13
            android.graphics.drawable.Drawable r13 = r14.f65770g
            r14 = 0
            r26 = r16
            r16 = 768(0x300, float:1.076E-42)
            r27 = r15
            r15 = 0
            r28 = r4
            r0 = r21
            r4 = r26
            r5 = r27
            r21 = 1
            r41 = r2
            r2 = r23
            r3 = r24
            r23 = r41
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r2.add(r6)
            goto Lc9
        Lb4:
            r23 = r2
            r28 = r4
            r5 = r6
            r4 = r8
            r0 = r9
            r22 = r10
            r2 = r11
            r3 = r12
            r25 = r13
            r21 = 1
            kotlin.jvm.internal.l.d(r14)
            r2.add(r14)
        Lc9:
            int r13 = r25 + 1
            r9 = r0
            r11 = r2
            r12 = r3
            r8 = r4
            r6 = r5
            r10 = r22
            r2 = r23
            r4 = r28
            goto L6e
        Ld7:
            r23 = r2
            r28 = r4
            r5 = r6
            r4 = r8
            r0 = r9
            r2 = r11
            r21 = 1
            r0.x(r2)
            goto Led
        Le5:
            r23 = r2
            r28 = r4
            r5 = r6
            r4 = r8
            r21 = 1
        Led:
            if (r20 == 0) goto L174
            androidx.viewpager2.widget.ViewPager2 r0 = r1.f72842X
            android.view.animation.PathInterpolator r2 = p338q8.T1.f71163a
            if (r0 == 0) goto L174
            androidx.recyclerview.widget.RecyclerView$f r2 = r0.getAdapter()
            boolean r2 = r2 instanceof com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c
            if (r2 == 0) goto L174
            androidx.recyclerview.widget.RecyclerView$f r0 = r0.getAdapter()
            java.lang.String r2 = "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.ArtworkViewPagerAdapter"
            kotlin.jvm.internal.l.e(r0, r2)
            com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$c r0 = (com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController.c) r0
            r0.f38462g = r4
            androidx.recyclerview.widget.e<T> r2 = r0.f33600d
            java.util.List<T> r2 = r2.f33401f
            java.lang.String r3 = "getCurrentList(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r6 = r2
            java.util.Collection r6 = (java.util.Collection) r6
            boolean r7 = r6.isEmpty()
            if (r7 != 0) goto L174
            int r6 = r6.size()
            r7 = r19
        L127:
            if (r7 >= r6) goto L171
            java.lang.Object r8 = r2.get(r7)
            n7.a$a r8 = (p277n7.a.C0776a) r8
            if (r4 == 0) goto L167
            int r9 = r4.length
            r10 = r21
            if (r9 != r10) goto L167
            n7.a$a r30 = new n7.a$a
            java.lang.String r9 = r8.f65764a
            java.util.List r39 = p042bi.n.m0(r4)
            int r10 = r8.f65765b
            java.util.List<java.lang.String> r11 = r8.f65766c
            java.lang.Integer r12 = r8.f65767d
            java.lang.Integer r13 = r8.f65768e
            android.graphics.drawable.Drawable r14 = r8.f65769f
            android.graphics.drawable.Drawable r8 = r8.f65770g
            r38 = 0
            r40 = 640(0x280, float:8.97E-43)
            r37 = r8
            r31 = r9
            r32 = r10
            r33 = r11
            r34 = r12
            r35 = r13
            r36 = r14
            r30.<init>(r31, r32, r33, r34, r35, r36, r37, r38, r39, r40)
            r8 = r30
            r3.add(r8)
        L164:
            r21 = 1
            goto L16e
        L167:
            kotlin.jvm.internal.l.d(r8)
            r3.add(r8)
            goto L164
        L16e:
            int r7 = r7 + 1
            goto L127
        L171:
            r0.x(r3)
        L174:
            long r2 = r23 & r17
            int r0 = (r2 > r28 ? 1 : (r2 == r28 ? 0 : -1))
            if (r0 == 0) goto L17f
            com.google.android.material.tabs.TabLayout r0 = r1.f72843Y
            r0.setVisibility(r5)
        L17f:
            return
        L180:
            r0 = move-exception
            monitor-exit(r43)     // Catch: java.lang.Throwable -> L180
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72940e0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 16
            r2.f72940e0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
