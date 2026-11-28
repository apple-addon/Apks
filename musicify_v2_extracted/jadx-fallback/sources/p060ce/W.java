package p060ce;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends p038be.C3116e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p060ce.C3205e f37217a;

    public /* synthetic */ W(p060ce.C3205e r1) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f37217a = r1
            r0.<init>()
            return
    }

    @Override // p038be.C3116e.c
    public final void onActiveInputStateChanged(int r2) {
            r1 = this;
            java.util.HashSet r0 = new java.util.HashSet
            ce.e r1 = r1.f37217a
            java.util.HashSet r1 = r1.f37259d
            r0.<init>(r1)
            java.util.Iterator r1 = r0.iterator()
        Ld:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r1.next()
            be.e$c r0 = (p038be.C3116e.c) r0
            r0.onActiveInputStateChanged(r2)
            goto Ld
        L1d:
            return
    }

    @Override // p038be.C3116e.c
    public final void onApplicationDisconnected(int r4) {
            r3 = this;
            ce.e r3 = r3.f37217a
            r3.p(r4)
            ce.D r0 = r3.f37270a
            if (r0 != 0) goto La
            goto L21
        La:
            r0.i3(r4)     // Catch: android.os.RemoteException -> Le
            goto L21
        Le:
            java.lang.Class<ce.D> r0 = p060ce.D.class
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = "notifySessionEnded"
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r0}
            java.lang.String r1 = "Unable to call %s on %s."
            ge.b r2 = p060ce.AbstractC3209i.f37269b
            r2.b(r1, r0)
        L21:
            java.util.HashSet r0 = new java.util.HashSet
            java.util.HashSet r3 = r3.f37259d
            r0.<init>(r3)
            java.util.Iterator r3 = r0.iterator()
        L2c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.next()
            be.e$c r0 = (p038be.C3116e.c) r0
            r0.onApplicationDisconnected(r4)
            goto L2c
        L3c:
            return
    }

    @Override // p038be.C3116e.c
    public final void onApplicationMetadataChanged(p038be.C3115d r2) {
            r1 = this;
            java.util.HashSet r0 = new java.util.HashSet
            ce.e r1 = r1.f37217a
            java.util.HashSet r1 = r1.f37259d
            r0.<init>(r1)
            java.util.Iterator r1 = r0.iterator()
        Ld:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r1.next()
            be.e$c r0 = (p038be.C3116e.c) r0
            r0.onApplicationMetadataChanged(r2)
            goto Ld
        L1d:
            return
    }

    @Override // p038be.C3116e.c
    public final void onApplicationStatusChanged() {
            r1 = this;
            java.util.HashSet r0 = new java.util.HashSet
            ce.e r1 = r1.f37217a
            java.util.HashSet r1 = r1.f37259d
            r0.<init>(r1)
            java.util.Iterator r1 = r0.iterator()
        Ld:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r1.next()
            be.e$c r0 = (p038be.C3116e.c) r0
            r0.onApplicationStatusChanged()
            goto Ld
        L1d:
            return
    }

    @Override // p038be.C3116e.c
    public final void onStandbyStateChanged(int r2) {
            r1 = this;
            java.util.HashSet r0 = new java.util.HashSet
            ce.e r1 = r1.f37217a
            java.util.HashSet r1 = r1.f37259d
            r0.<init>(r1)
            java.util.Iterator r1 = r0.iterator()
        Ld:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r1.next()
            be.e$c r0 = (p038be.C3116e.c) r0
            r0.onStandbyStateChanged(r2)
            goto Ld
        L1d:
            return
    }

    @Override // p038be.C3116e.c
    public final void onVolumeChanged() {
            r1 = this;
            java.util.HashSet r0 = new java.util.HashSet
            ce.e r1 = r1.f37217a
            java.util.HashSet r1 = r1.f37259d
            r0.<init>(r1)
            java.util.Iterator r1 = r0.iterator()
        Ld:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r1.next()
            be.e$c r0 = (p038be.C3116e.c) r0
            r0.onVolumeChanged()
            goto Ld
        L1d:
            return
    }
}
