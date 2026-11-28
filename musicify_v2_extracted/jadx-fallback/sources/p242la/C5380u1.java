package p242la;

/* JADX INFO: renamed from: la.u1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5380u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.Set<java.lang.String> f64187a = null;

    static {
            java.lang.String r0 = "MORE_TO_HEAR"
            java.lang.String r1 = "RADIO_SHOWS"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.util.Set r0 = p042bi.n.q0(r0)
            p242la.C5380u1.f64187a = r0
            return
    }

    public static final boolean a(Rb.A r1) {
            java.util.Map<java.lang.String, java.util.List<java.lang.String>> r1 = r1.f16964b
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "albums"
            java.lang.Object r1 = r1.get(r0)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L1b
            java.lang.String r0 = "release-year"
            boolean r1 = r1.contains(r0)
            r0 = 1
            if (r1 != r0) goto L1b
            return r0
        L1b:
            r1 = 0
            return r1
    }
}
