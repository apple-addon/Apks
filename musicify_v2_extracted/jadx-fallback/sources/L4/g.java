package L4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static java.util.List<B3.a> a(java.util.List<B3.a> r3) {
            java.util.stream.Stream r0 = r3.stream()
            java.util.stream.Stream r0 = r0.distinct()
            L4.d r1 = new L4.d
            r1.<init>()
            java.util.stream.Collector r1 = java.util.stream.Collectors.groupingBy(r1)
            java.lang.Object r0 = r0.collect(r1)
            java.util.Map r0 = (java.util.Map) r0
            java.util.Collection r0 = r0.values()
            java.util.stream.Stream r0 = r0.stream()
            L4.e r1 = new L4.e
            r1.<init>()
            java.util.stream.Stream r0 = r0.map(r1)
            java.util.stream.Collector r1 = java.util.stream.Collectors.toList()
            java.lang.Object r0 = r0.collect(r1)
            java.util.List r0 = (java.util.List) r0
            int r1 = r3.size()
            int r2 = r0.size()
            if (r1 == r2) goto L5d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Combined "
            r1.<init>(r2)
            int r3 = r3.size()
            r1.append(r3)
            java.lang.String r3 = " cues into "
            r1.append(r3)
            int r3 = r0.size()
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            C3.C1005x.b(r3)
        L5d:
            return r0
    }
}
