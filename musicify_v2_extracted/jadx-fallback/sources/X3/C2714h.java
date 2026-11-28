package X3;

/* JADX INFO: renamed from: X3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2714h implements X3.J.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X3.C2715i f25605b;

    public C2714h(X3.C2715i r1) {
            r0 = this;
            r0.<init>()
            r0.f25605b = r1
            return
    }

    @Override // X3.J.a
    public final void a() {
            r6 = this;
            X3.i r6 = r6.f25605b
            android.view.Surface r0 = r6.f25611C1
            if (r0 == 0) goto L1b
            X3.I r1 = r6.f25640m1
            android.os.Handler r2 = r1.f25572a
            if (r2 == 0) goto L18
            long r3 = android.os.SystemClock.elapsedRealtime()
            X3.A r5 = new X3.A
            r5.<init>(r1, r0, r3)
            r2.post(r5)
        L18:
            r0 = 1
            r6.f25614F1 = r0
        L1b:
            return
    }

    @Override // X3.J.a
    public final void b() {
            r0 = this;
            X3.i r0 = r0.f25605b
            androidx.media3.exoplayer.j$a r0 = r0.f14553k0
            if (r0 == 0) goto L9
            r0.b()
        L9:
            return
    }

    @Override // X3.J.a
    public final void d() {
            r2 = this;
            X3.i r2 = r2.f25605b
            android.view.Surface r0 = r2.f25611C1
            if (r0 == 0) goto Lb
            r0 = 0
            r1 = 1
            r2.O0(r0, r1)
        Lb:
            return
    }

    @Override // X3.J.a
    public final void onVideoSizeChanged(p509z3.W r1) {
            r0 = this;
            return
    }
}
