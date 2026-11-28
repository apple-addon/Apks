package K4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E extends android.media.VolumeProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f10527b;

    public /* synthetic */ E(java.lang.Object r1, int r2, int r3, int r4, java.lang.String r5, int r6) {
            r0 = this;
            r0.f10526a = r6
            r0.f10527b = r1
            r0.<init>(r2, r3, r4, r5)
            return
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int r3) {
            r2 = this;
            int r0 = r2.f10526a
            switch(r0) {
                case 0: goto L1a;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f10527b
            w3.d r2 = (p449w3.d) r2
            N4.d r2 = (N4.d) r2
            N4.a$c r0 = r2.f12757f
            N4.a r0 = r0.f12747c
            N4.c r1 = new N4.c
            r1.<init>(r2, r3)
            N4.a$b r2 = r0.f12717a
            r2.post(r1)
            return
        L1a:
            java.lang.Object r2 = r2.f10527b
            K4.F r2 = (K4.F) r2
            J4.f3 r2 = (J4.C1398f3) r2
            J4.e3 r0 = new J4.e3
            J4.n4 r1 = r2.f8573g
            r0.<init>(r3, r1)
            android.os.Handler r2 = r2.f8572f
            C3.d0.S(r2, r0)
            return
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int r3) {
            r2 = this;
            int r0 = r2.f10526a
            switch(r0) {
                case 0: goto L1a;
                default: goto L5;
            }
        L5:
            java.lang.Object r2 = r2.f10527b
            w3.d r2 = (p449w3.d) r2
            N4.d r2 = (N4.d) r2
            N4.a$c r0 = r2.f12757f
            N4.a r0 = r0.f12747c
            N4.b r1 = new N4.b
            r1.<init>(r2, r3)
            N4.a$b r2 = r0.f12717a
            r2.post(r1)
            return
        L1a:
            java.lang.Object r2 = r2.f10527b
            K4.F r2 = (K4.F) r2
            J4.f3 r2 = (J4.C1398f3) r2
            J4.d3 r0 = new J4.d3
            J4.n4 r1 = r2.f8573g
            r0.<init>(r3, r1)
            android.os.Handler r2 = r2.f8572f
            C3.d0.S(r2, r0)
            return
    }
}
