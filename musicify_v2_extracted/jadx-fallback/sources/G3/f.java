package G3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements G3.g, C3.C1004w.a, com.google.android.exoplayer2.util.EventDispatcher.Event, n4.g.a, Dh.h {
    public static int a(int r0, int r1, int r2, int r3) {
            int r0 = r0 - r1
            int r0 = r0 / r2
            int r0 = r0 + r3
            return r0
    }

    public static int b(p254m3.a r0, int r1, int r2) {
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * r2
            return r0
    }

    public static java.lang.StringBuilder c(java.lang.String r1) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            return r0
    }

    @Override // n4.g.a
    public boolean evaluate(int r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(java.lang.Object r1) {
            r0 = this;
            com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener r1 = (com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener) r1
            r1.onDrmSessionAcquired()
            return
    }

    @Override // Dh.h
    public boolean test(java.lang.Object r1) {
            r0 = this;
            java.util.Map r1 = (java.util.Map) r1
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            return r0
    }
}
