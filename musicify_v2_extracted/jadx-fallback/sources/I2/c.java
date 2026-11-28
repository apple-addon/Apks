package I2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements android.widget.SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M0.k f6958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O6.a f6959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ E5.b f6960c;

    public c(M0.k r1, O6.a r2, E5.b r3) {
            r0 = this;
            r0.<init>()
            r0.f6958a = r1
            r0.f6959b = r2
            r0.f6960c = r3
            return
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(android.widget.SeekBar r1, int r2, boolean r3) {
            r0 = this;
            M0.k r0 = r0.f6958a
            if (r0 == 0) goto L24
            java.lang.Object r0 = r0.f11891a
            q8.qb r0 = (p338q8.C6081qb) r0
            com.apple.android.music.player.e1 r0 = r0.f73211h0
            if (r0 == 0) goto L24
            com.apple.android.music.player.Y0 r0 = r0.f46401V
            r0.f46305b = r2
            r1 = 122(0x7a, float:1.71E-43)
            r0.notifyPropertyChanged(r1)
            r1 = 448(0x1c0, float:6.28E-43)
            r0.notifyPropertyChanged(r1)
            r1 = 123(0x7b, float:1.72E-43)
            r0.notifyPropertyChanged(r1)
            r1 = 449(0x1c1, float:6.29E-43)
            r0.notifyPropertyChanged(r1)
        L24:
            return
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(android.widget.SeekBar r2) {
            r1 = this;
            O6.a r1 = r1.f6959b
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r1.f14777a
            q8.qb r1 = (p338q8.C6081qb) r1
            com.apple.android.music.player.e1 r1 = r1.f73211h0
            if (r1 == 0) goto L1f
            com.apple.android.music.player.fragment.Q r0 = r1.f46404Y
            if (r0 == 0) goto L13
            r0.onStartTrackingTouch(r2)
        L13:
            r2 = 1
            r1.f46403X = r2
            com.apple.android.music.player.Y0 r1 = r1.f46401V
            r1.f46310g = r2
            r2 = 376(0x178, float:5.27E-43)
            r1.notifyPropertyChanged(r2)
        L1f:
            return
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(android.widget.SeekBar r8) {
            r7 = this;
            E5.b r7 = r7.f6960c
            if (r7 == 0) goto L86
            java.lang.Object r7 = r7.f3194a
            q8.qb r7 = (p338q8.C6081qb) r7
            com.apple.android.music.player.e1 r0 = r7.f73211h0
            com.apple.android.music.player.Y0 r1 = r7.f73210g0
            if (r0 == 0) goto L86
            android.view.View r7 = r7.f30564d
            android.content.Context r7 = r7.getContext()
            com.apple.android.music.player.fragment.Q r2 = r0.f46404Y
            if (r2 == 0) goto L1b
            r2.onStopTrackingTouch(r8)
        L1b:
            boolean r2 = r0.f46403X
            if (r2 == 0) goto L6f
            java.lang.String r2 = "accessibility"
            java.lang.Object r2 = r7.getSystemService(r2)
            android.view.accessibility.AccessibilityManager r2 = (android.view.accessibility.AccessibilityManager) r2
            boolean r3 = r2.isEnabled()
            if (r3 == 0) goto L6f
            android.view.accessibility.AccessibilityEvent r3 = android.view.accessibility.AccessibilityEvent.obtain()
            r4 = 16384(0x4000, float:2.2959E-41)
            r3.setEventType(r4)
            java.util.List r4 = r3.getText()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            int r6 = r1.f46305b
            java.lang.String r6 = Bj.a.g(r7, r6)
            r5.append(r6)
            r6 = 2132018322(0x7f140492, float:1.9674947E38)
            java.lang.String r6 = r7.getString(r6)
            r5.append(r6)
            int r1 = r1.f46306c
            java.lang.String r1 = Bj.a.g(r7, r1)
            r5.append(r1)
            r1 = 2132018319(0x7f14048f, float:1.9674941E38)
            java.lang.String r7 = r7.getString(r1)
            r5.append(r7)
            java.lang.String r7 = r5.toString()
            r4.add(r7)
            r2.sendAccessibilityEvent(r3)
        L6f:
            r7 = 0
            r0.f46403X = r7
            com.apple.android.music.player.Y0 r1 = r0.f46401V
            r1.f46310g = r7
            r2 = 376(0x178, float:5.27E-43)
            r1.notifyPropertyChanged(r2)
            int r8 = r8.getProgress()
            long r1 = (long) r8
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r3
            r0.H0(r1, r7)
        L86:
            return
    }
}
