package p262mb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p262mb.c f65189a = null;

    static {
            mb.c r0 = new mb.c
            r0.<init>()
            p262mb.c.f65189a = r0
            return
    }

    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            r0 = 1
            if (r1 != r2) goto L4
            return r0
        L4:
            boolean r1 = r2 instanceof p262mb.c
            if (r1 != 0) goto La
            r1 = 0
            return r1
        La:
            mb.c r2 = (p262mb.c) r2
            r2.getClass()
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r2 = 0
            int r0 = java.lang.Boolean.hashCode(r2)
            r1 = 31
            int r0 = r0 * r1
            int r0 = F9.j.b(r0, r1, r2)
            int r0 = F9.j.b(r0, r1, r2)
            int r0 = F9.j.b(r0, r1, r2)
            int r0 = F9.j.b(r0, r1, r2)
            int r0 = F9.j.b(r0, r1, r2)
            int r0 = F9.j.b(r0, r1, r2)
            int r0 = F9.j.b(r0, r1, r2)
            int r2 = F9.j.b(r0, r1, r2)
            return r2
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = "NetworkSnapshot(isConnected=false, hasWifi=false, hasCellular=false, hasEthernet=false, hasVpn=false, isValidated=false, isMetered=false, isCaptivePortal=false, isBlocked=false, transport=null)"
            return r0
    }
}
