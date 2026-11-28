package p315p4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends p315p4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f68088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f68089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<p4.d.a> f68090c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public d(java.util.List r1, long r2, long r4) {
            r0 = this;
            r0.<init>()
            r0.f68088a = r2
            r0.f68089b = r4
            java.util.List r1 = java.util.Collections.unmodifiableList(r1)
            r0.f68090c = r1
            return
    }

    @Override // p315p4.b
    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SCTE-35 SpliceInsertCommand { programSplicePts="
            r0.<init>(r1)
            long r1 = r3.f68088a
            r0.append(r1)
            java.lang.String r1 = ", programSplicePlaybackPositionUs= "
            r0.append(r1)
            long r1 = r3.f68089b
            java.lang.String r3 = " }"
            java.lang.String r3 = F9.k.b(r1, r3, r0)
            return r3
    }
}
