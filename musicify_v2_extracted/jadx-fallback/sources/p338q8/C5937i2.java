package p338q8;

/* JADX INFO: renamed from: q8.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5937i2 extends p338q8.AbstractC5816b0 {

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public long f72580Z;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.ConnectPost r5 = (com.apple.android.music.model.ConnectPost) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f72580Z     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f72580Z = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 0
            r1 = 92
            if (r1 != r5) goto L20
            com.apple.android.music.model.ConnectPost r6 = (com.apple.android.music.model.ConnectPost) r6
            r4.n0(r0, r6)
            r4.f71883Y = r6
            monitor-enter(r4)
            long r5 = r4.f72580Z     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f72580Z = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            r4 = 1
            return r4
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r20 = this;
            r1 = r20
            monitor-enter(r20)
            long r2 = r1.f72580Z     // Catch: java.lang.Throwable -> Lf5
            r4 = 0
            r1.f72580Z = r4     // Catch: java.lang.Throwable -> Lf5
            monitor-exit(r20)     // Catch: java.lang.Throwable -> Lf5
            java.lang.Object r0 = r1.f71883Y
            com.apple.android.music.model.ConnectPost r0 = (com.apple.android.music.model.ConnectPost) r0
            r6 = 3
            long r8 = r2 & r6
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 0
            r10 = 0
            if (r8 == 0) goto Ldc
            if (r0 == 0) goto L21
            java.lang.String r11 = r0.message
            java.lang.String r0 = r0.getDescription()
            goto L23
        L21:
            r0 = r10
            r11 = r0
        L23:
            int r12 = p338q8.C6105s2.f73415b
            java.util.regex.Pattern r12 = p259m8.c.f65163a
            java.util.regex.Matcher r12 = r12.matcher(r11)
            android.text.SpannableStringBuilder r13 = new android.text.SpannableStringBuilder
            r13.<init>()
            r14 = r9
        L31:
            boolean r15 = r12.find()
            r16 = r4
            r4 = 1
            if (r15 == 0) goto Lb9
            java.lang.String r5 = r12.group(r4)
            if (r5 == 0) goto L74
            boolean r15 = r5.isEmpty()
            if (r15 != 0) goto L74
            java.lang.String r15 = ":"
            r18 = r6
            r6 = 3
            java.lang.String[] r5 = r5.split(r15, r6)
            int r7 = r5.length
            if (r7 != r6) goto L76
            r6 = r5[r9]
            r6 = r5[r4]
            r6 = 2
            r5 = r5[r6]
            if (r5 == 0) goto L76
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto L76
            java.lang.String r6 = "\""
            boolean r7 = r5.startsWith(r6)
            if (r7 == 0) goto L77
            boolean r6 = r5.endsWith(r6)
            if (r6 == 0) goto L77
            java.lang.String r5 = J3.F.c(r4, r4, r5)
            goto L77
        L74:
            r18 = r6
        L76:
            r5 = r10
        L77:
            int r4 = r12.start()
            java.lang.CharSequence r4 = r11.subSequence(r14, r4)
            r13.append(r4)
            int r4 = r13.length()
            if (r5 == 0) goto Laf
            boolean r6 = r5.isEmpty()
            if (r6 != 0) goto Laf
            r13.append(r5)
            m8.a r6 = new m8.a
            r6.<init>()
            int r7 = r5.length()
            int r7 = r7 + r4
            r14 = 17
            r13.setSpan(r6, r4, r7, r14)
            m8.b r6 = new m8.b
            r7 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r6.<init>(r7)
            int r5 = r5.length()
            int r5 = r5 + r4
            r13.setSpan(r6, r4, r5, r14)
        Laf:
            int r14 = r12.end()
            r4 = r16
            r6 = r18
            goto L31
        Lb9:
            r18 = r6
            int r5 = r11.length()
            java.lang.CharSequence r5 = r11.subSequence(r14, r5)
            r13.append(r5)
            if (r0 == 0) goto Lc9
            goto Lca
        Lc9:
            r4 = r9
        Lca:
            if (r8 == 0) goto Ld5
            if (r4 == 0) goto Ld2
            r5 = 8
        Ld0:
            long r2 = r2 | r5
            goto Ld5
        Ld2:
            r5 = 4
            goto Ld0
        Ld5:
            if (r4 == 0) goto Ld8
            goto Lda
        Ld8:
            r9 = 8
        Lda:
            r10 = r13
            goto Le0
        Ldc:
            r16 = r4
            r18 = r6
        Le0:
            long r2 = r2 & r18
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto Lf4
            java.lang.Object r0 = r1.f71882X
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            I2.e.a(r0, r10)
            java.lang.Object r0 = r1.f71882X
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r0.setVisibility(r9)
        Lf4:
            return
        Lf5:
            r0 = move-exception
            monitor-exit(r20)     // Catch: java.lang.Throwable -> Lf5
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72580Z     // Catch: java.lang.Throwable -> Lc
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
            r0 = 2
            r2.f72580Z = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
