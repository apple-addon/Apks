package p338q8;

/* JADX INFO: renamed from: q8.wf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6186wf extends p338q8.AbstractC5935i0 {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public long f73810a0;

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.TextBlockDItem r5 = (com.apple.android.music.model.TextBlockDItem) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f73810a0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73810a0 = r3     // Catch: java.lang.Throwable -> L12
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
            com.apple.android.music.model.TextBlockDItem r6 = (com.apple.android.music.model.TextBlockDItem) r6
            r4.n0(r0, r6)
            r4.f72576Z = r6
            monitor-enter(r4)
            long r5 = r4.f73810a0     // Catch: java.lang.Throwable -> L1d
            r2 = 1
            long r5 = r5 | r2
            r4.f73810a0 = r5     // Catch: java.lang.Throwable -> L1d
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
            r7 = this;
            monitor-enter(r7)
            long r0 = r7.f73810a0     // Catch: java.lang.Throwable -> L71
            r2 = 0
            r7.f73810a0 = r2     // Catch: java.lang.Throwable -> L71
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L71
            java.lang.Object r4 = r7.f72576Z
            com.apple.android.music.model.TextBlockDItem r4 = (com.apple.android.music.model.TextBlockDItem) r4
            r5 = 3
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1e
            if (r4 == 0) goto L1e
            java.lang.String r1 = r4.getTitle()
            java.lang.String r2 = r4.getSubTitle()
            goto L20
        L1e:
            r1 = 0
            r2 = r1
        L20:
            if (r0 == 0) goto L70
            java.lang.Object r0 = r7.f72574X
            com.apple.android.music.common.views.AutosizeTextView r0 = (com.apple.android.music.common.views.AutosizeTextView) r0
            I2.e.a(r0, r1)
            java.lang.Object r0 = r7.f72574X
            com.apple.android.music.common.views.AutosizeTextView r0 = (com.apple.android.music.common.views.AutosizeTextView) r0
            java.text.DateFormat r1 = p338q8.G0.f69971a
            if (r4 == 0) goto L69
            boolean r1 = r4.isAccessibilityItem()
            if (r1 == 0) goto L69
            android.content.res.Resources r1 = r0.getResources()
            r3 = 2131165300(0x7f070074, float:1.7944813E38)
            int r1 = r1.getDimensionPixelSize(r3)
            android.widget.LinearLayout$LayoutParams r3 = new android.widget.LinearLayout$LayoutParams
            r4 = -2
            r3.<init>(r4, r4)
            r4 = 0
            r5 = 15
            r3.setMargins(r4, r5, r4, r4)
            r0.setLayoutParams(r3)
            r3 = 2131231611(0x7f08037b, float:1.8079308E38)
            r0.setBackgroundResource(r3)
            r0.setPadding(r1, r4, r1, r4)
            android.content.res.Resources r1 = r0.getResources()
            r3 = 2131165265(0x7f070051, float:1.7944742E38)
            int r1 = r1.getDimensionPixelSize(r3)
            float r1 = (float) r1
            r0.setMaxTextSize(r1)
        L69:
            java.lang.Object r7 = r7.f72575Y
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            I2.e.a(r7, r2)
        L70:
            return
        L71:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L71
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73810a0     // Catch: java.lang.Throwable -> Lc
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
            r2.f73810a0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
