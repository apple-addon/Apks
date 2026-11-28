package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ze extends p338q8.AbstractC6035o {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f71773b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.SwipingGridViewExpanded f71774c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f71775d0;

    public Ze(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f71775d0 = r3
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r6.setTag(r1)
            r6 = r0[r2]
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.f71773b0 = r6
            r6.setTag(r1)
            r6 = 2
            r6 = r0[r6]
            com.apple.android.music.common.SwipingGridViewExpanded r6 = (com.apple.android.music.common.SwipingGridViewExpanded) r6
            r5.f71774c0 = r6
            r6.setTag(r1)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L26
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f71775d0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71775d0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f71775d0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f71775d0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 85
            if (r1 != r6) goto L1c
            java.util.List r7 = (java.util.List) r7
            r5.f73092X = r7
            monitor-enter(r5)
            long r6 = r5.f71775d0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r6 = r6 | r2
            r5.f71775d0 = r6     // Catch: java.lang.Throwable -> L19
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L19:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            throw r6
        L1c:
            r1 = 95
            if (r1 != r6) goto L37
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f73094Z = r7
            monitor-enter(r5)
            long r6 = r5.f71775d0     // Catch: java.lang.Throwable -> L34
            r2 = 4
            long r6 = r6 | r2
            r5.f71775d0 = r6     // Catch: java.lang.Throwable -> L34
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L34
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L34:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L34
            throw r6
        L37:
            r1 = 45
            if (r1 != r6) goto L52
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            r5.f73093Y = r7
            monitor-enter(r5)
            long r6 = r5.f71775d0     // Catch: java.lang.Throwable -> L4f
            r2 = 8
            long r6 = r6 | r2
            r5.f71775d0 = r6     // Catch: java.lang.Throwable -> L4f
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L4f
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L4f:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L4f
            throw r6
        L52:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L71
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f73095a0 = r7
            monitor-enter(r5)
            long r6 = r5.f71775d0     // Catch: java.lang.Throwable -> L6e
            r3 = 1
            long r6 = r6 | r3
            r5.f71775d0 = r6     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L6e
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L6e:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L6e
            throw r6
        L71:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f71775d0     // Catch: java.lang.Throwable -> Lc0
            r4 = 0
            r1.f71775d0 = r4     // Catch: java.lang.Throwable -> Lc0
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Lc0
            java.lang.Object r0 = r1.f73092X
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r6 = r1.f73094Z
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            java.lang.Object r7 = r1.f73093Y
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            java.io.Serializable r8 = r1.f73095a0
            com.apple.android.music.model.CollectionItemView r8 = (com.apple.android.music.model.CollectionItemView) r8
            r9 = 49
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 512(0x200, double:2.53E-321)
            r14 = 33
            r16 = 0
            r17 = 0
            if (r11 == 0) goto L69
            long r18 = r2 & r14
            int r11 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r18 = 1
            if (r11 == 0) goto L4b
            if (r8 == 0) goto L37
            r19 = r18
            goto L39
        L37:
            r19 = r17
        L39:
            if (r11 == 0) goto L45
            if (r19 == 0) goto L42
            r20 = 128(0x80, double:6.3E-322)
        L3f:
            long r2 = r2 | r20
            goto L45
        L42:
            r20 = 64
            goto L3f
        L45:
            if (r19 == 0) goto L48
            goto L4b
        L48:
            r11 = 8
            goto L4d
        L4b:
            r11 = r17
        L4d:
            if (r8 == 0) goto L54
            java.lang.String r19 = r8.getTitle()
            goto L56
        L54:
            r19 = r16
        L56:
            if (r19 != 0) goto L5a
            r17 = r18
        L5a:
            long r18 = r2 & r9
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r18 == 0) goto L6b
            if (r17 == 0) goto L64
            long r2 = r2 | r12
            goto L6b
        L64:
            r18 = 256(0x100, double:1.265E-321)
            long r2 = r2 | r18
            goto L6b
        L69:
            r11 = r17
        L6b:
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L77
            if (r8 == 0) goto L77
            java.lang.String r12 = r8.getReason()
            goto L79
        L77:
            r12 = r16
        L79:
            long r9 = r9 & r2
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto L82
            if (r17 == 0) goto L82
            r16 = r12
        L82:
            r10 = r16
            if (r9 == 0) goto L8b
            com.apple.android.music.common.views.CustomTextView r9 = r1.f71773b0
            I2.e.a(r9, r10)
        L8b:
            long r9 = r2 & r14
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 == 0) goto L9b
            com.apple.android.music.common.views.CustomTextView r9 = r1.f71773b0
            r9.setVisibility(r11)
            com.apple.android.music.common.SwipingGridViewExpanded r9 = r1.f71774c0
            r9.setGroupItem(r8)
        L9b:
            r8 = 40
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 == 0) goto La7
            com.apple.android.music.common.SwipingGridViewExpanded r8 = r1.f71774c0
            r8.setBindingComponent(r7)
        La7:
            r7 = 36
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 == 0) goto Lb3
            com.apple.android.music.common.SwipingGridViewExpanded r7 = r1.f71774c0
            r7.setController(r6)
        Lb3:
            r6 = 34
            long r2 = r2 & r6
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto Lbf
            com.apple.android.music.common.SwipingGridViewExpanded r1 = r1.f71774c0
            r1.setGroupItemList(r0)
        Lbf:
            return
        Lc0:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Lc0
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71775d0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71775d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
