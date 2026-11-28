package Hb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Hb.t.a f6212a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            Hb.t$a r0 = new Hb.t$a
            r0.<init>()
            Hb.t.f6212a = r0
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            r0 = 1
            if (r1 != r2) goto L4
            return r0
        L4:
            boolean r1 = r2 instanceof Hb.t
            if (r1 != 0) goto La
            r1 = 0
            return r1
        La:
            Hb.t r2 = (Hb.t) r2
            r2.getClass()
            return r0
    }

    public final int hashCode() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            r2 = 0
            java.lang.String r2 = java.util.Arrays.toString(r2)
            java.lang.String r0 = "MachineDataSyncStatus(syncState="
            java.lang.String r1 = ")"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }
}
