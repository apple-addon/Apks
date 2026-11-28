package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class B9 extends p338q8.A9 implements U8.b.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final U8.b f69620a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f69621b0;

    public B9(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            r0 = 1
            r1 = 0
            java.lang.Object[] r2 = androidx.databinding.ViewDataBinding.C(r5, r6, r0, r1, r1)
            r3 = 0
            r2 = r2[r3]
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r4.<init>(r5, r6, r2)
            r2 = -1
            r4.f69621b0 = r2
            com.apple.android.music.common.views.CustomTextView r5 = r4.f69556X
            r5.setTag(r1)
            r5 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r5, r4)
            U8.b r5 = new U8.b
            r5.<init>(r4, r0)
            r4.f69620a0 = r5
            r4.x()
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
            long r3 = r2.f69621b0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f69621b0 = r3     // Catch: java.lang.Throwable -> L12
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

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.actionsheet.e r3 = r1.f69558Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f69557Y
            if (r3 == 0) goto Lb
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.A0(r2, r1, r0)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 95
            if (r1 != r6) goto L1c
            com.apple.android.music.common.actionsheet.e r7 = (com.apple.android.music.common.actionsheet.C3413e) r7
            r5.f69558Z = r7
            monitor-enter(r5)
            long r6 = r5.f69621b0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r6 = r6 | r2
            r5.f69621b0 = r6     // Catch: java.lang.Throwable -> L19
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L19:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            throw r6
        L1c:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L3b
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f69557Y = r7
            monitor-enter(r5)
            long r6 = r5.f69621b0     // Catch: java.lang.Throwable -> L38
            r3 = 1
            long r6 = r6 | r3
            r5.f69621b0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r6 = this;
            monitor-enter(r6)
            long r0 = r6.f69621b0     // Catch: java.lang.Throwable -> L17
            r2 = 0
            r6.f69621b0 = r2     // Catch: java.lang.Throwable -> L17
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L17
            r4 = 4
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L16
            com.apple.android.music.common.views.CustomTextView r0 = r6.f69556X
            U8.b r6 = r6.f69620a0
            r0.setOnClickListener(r6)
        L16:
            return
        L17:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L17
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f69621b0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 4
            r2.f69621b0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
