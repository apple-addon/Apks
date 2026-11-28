package p338q8;

/* JADX INFO: renamed from: q8.h7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5925h7 extends p338q8.AbstractC5908g7 implements U8.b.a {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final android.widget.ImageView f72535b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final U8.b f72536c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72537d0;

    public C5925h7(androidx.databinding.f r5, android.view.View r6) {
            r4 = this;
            r0 = 3
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r5, r6, r0, r1, r1)
            r2 = 0
            r2 = r0[r2]
            android.widget.LinearLayout r2 = (android.widget.LinearLayout) r2
            r3 = 2
            r3 = r0[r3]
            com.apple.android.music.common.views.AutosizeTextView r3 = (com.apple.android.music.common.views.AutosizeTextView) r3
            r4.<init>(r5, r6, r2, r3)
            r2 = -1
            r4.f72537d0 = r2
            android.widget.LinearLayout r5 = r4.f72423X
            r5.setTag(r1)
            com.apple.android.music.common.views.AutosizeTextView r5 = r4.f72424Y
            r5.setTag(r1)
            r5 = 1
            r0 = r0[r5]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r4.f72535b0 = r0
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r0, r4)
            U8.b r6 = new U8.b
            r6.<init>(r4, r5)
            r4.f72536c0 = r6
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.BaseCollectionItemView r5 = (com.apple.android.music.model.BaseCollectionItemView) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f72537d0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f72537d0 = r3     // Catch: java.lang.Throwable -> L12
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
            com.apple.android.music.common.R0 r3 = r1.f72425Z
            com.apple.android.music.model.BaseCollectionItemView r1 = r1.f72426a0
            if (r3 == 0) goto La
            r0 = 0
            r3.z(r0, r2, r1)
        La:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 0
            r1 = 1
            r2 = 92
            if (r2 != r6) goto L20
            com.apple.android.music.model.BaseCollectionItemView r7 = (com.apple.android.music.model.BaseCollectionItemView) r7
            r5.n0(r0, r7)
            r5.f72426a0 = r7
            monitor-enter(r5)
            long r6 = r5.f72537d0     // Catch: java.lang.Throwable -> L1d
            r3 = 1
            long r6 = r6 | r3
            r5.f72537d0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r2 = 95
            if (r2 != r6) goto L3b
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f72425Z = r7
            monitor-enter(r5)
            long r6 = r5.f72537d0     // Catch: java.lang.Throwable -> L38
            r3 = 2
            long r6 = r6 | r3
            r5.f72537d0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f72537d0     // Catch: java.lang.Throwable -> La3
            r4 = 0
            r1.f72537d0 = r4     // Catch: java.lang.Throwable -> La3
            monitor-exit(r17)     // Catch: java.lang.Throwable -> La3
            com.apple.android.music.model.BaseCollectionItemView r0 = r1.f72426a0
            r6 = 5
            long r8 = r2 & r6
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 0
            r10 = 0
            if (r8 == 0) goto L6d
            if (r0 == 0) goto L25
            java.lang.String r11 = r0.getSubTitle()
            java.lang.String r12 = r0.getTitle()
            java.lang.String r0 = r0.getReason()
            goto L28
        L25:
            r0 = r10
            r11 = r0
            r12 = r11
        L28:
            r13 = 1
            if (r12 != 0) goto L2d
            r14 = r13
            goto L2e
        L2d:
            r14 = r9
        L2e:
            com.apple.android.music.model.notifications.TemplateParameters$DisplayStyle r15 = com.apple.android.music.model.notifications.TemplateParameters.DisplayStyle.WARNING
            java.lang.String r15 = r15.getDisplayStyle()
            if (r0 != r15) goto L37
            goto L38
        L37:
            r13 = r9
        L38:
            if (r8 == 0) goto L43
            if (r14 == 0) goto L40
            r15 = 64
        L3e:
            long r2 = r2 | r15
            goto L43
        L40:
            r15 = 32
            goto L3e
        L43:
            long r15 = r2 & r6
            int r0 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r0 == 0) goto L52
            if (r13 == 0) goto L4f
            r15 = 272(0x110, double:1.344E-321)
        L4d:
            long r2 = r2 | r15
            goto L52
        L4f:
            r15 = 136(0x88, double:6.7E-322)
            goto L4d
        L52:
            android.widget.LinearLayout r0 = r1.f72423X
            android.content.Context r0 = r0.getContext()
            if (r13 == 0) goto L62
            r8 = 2131231652(0x7f0803a4, float:1.8079391E38)
        L5d:
            android.graphics.drawable.Drawable r0 = Bj.a.f(r0, r8)
            goto L66
        L62:
            r8 = 2131232842(0x7f08084a, float:1.8081805E38)
            goto L5d
        L66:
            if (r13 == 0) goto L6a
            r9 = 8
        L6a:
            r8 = r9
            r9 = r14
            goto L71
        L6d:
            r8 = r9
            r0 = r10
            r11 = r0
            r12 = r11
        L71:
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 == 0) goto L7e
            if (r9 == 0) goto L7a
            java.lang.String r12 = ""
        L7a:
            android.text.Spanned r10 = android.text.Html.fromHtml(r12)
        L7e:
            if (r6 == 0) goto L94
            android.widget.LinearLayout r6 = r1.f72423X
            r6.setBackground(r0)
            com.apple.android.music.common.views.AutosizeTextView r0 = r1.f72424Y
            r0.setCompactTextAlternative(r11)
            com.apple.android.music.common.views.AutosizeTextView r0 = r1.f72424Y
            I2.e.a(r0, r10)
            android.widget.ImageView r0 = r1.f72535b0
            r0.setVisibility(r8)
        L94:
            r6 = 4
            long r2 = r2 & r6
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto La2
            android.widget.LinearLayout r0 = r1.f72423X
            U8.b r1 = r1.f72536c0
            r0.setOnClickListener(r1)
        La2:
            return
        La3:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> La3
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72537d0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72537d0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
