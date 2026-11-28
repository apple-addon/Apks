package Re;

/* JADX INFO: renamed from: Re.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1936k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.EnumMap<Re.C2007y1.a, Re.EnumC1951n> f17913a;

    public C1936k() {
            r2 = this;
            r2.<init>()
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<Re.y1$a> r1 = Re.C2007y1.a.class
            r0.<init>(r1)
            r2.f17913a = r0
            return
    }

    public C1936k(java.util.EnumMap<Re.C2007y1.a, Re.EnumC1951n> r3) {
            r2 = this;
            r2.<init>()
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<Re.y1$a> r1 = Re.C2007y1.a.class
            r0.<init>(r1)
            r2.f17913a = r0
            r0.putAll(r3)
            return
    }

    public final void a(Re.C2007y1.a r3, int r4) {
            r2 = this;
            Re.n r0 = Re.EnumC1951n.zza
            r1 = -30
            if (r4 == r1) goto L1e
            r1 = -20
            if (r4 == r1) goto L1b
            r1 = -10
            if (r4 == r1) goto L18
            if (r4 == 0) goto L1b
            r1 = 30
            if (r4 == r1) goto L15
            goto L20
        L15:
            Re.n r0 = Re.EnumC1951n.zze
            goto L20
        L18:
            Re.n r0 = Re.EnumC1951n.zzd
            goto L20
        L1b:
            Re.n r0 = Re.EnumC1951n.zzf
            goto L20
        L1e:
            Re.n r0 = Re.EnumC1951n.zzg
        L20:
            java.util.EnumMap<Re.y1$a, Re.n> r2 = r2.f17913a
            r2.put(r3, r0)
            return
    }

    public final void b(Re.C2007y1.a r1, Re.EnumC1951n r2) {
            r0 = this;
            java.util.EnumMap<Re.y1$a, Re.n> r0 = r0.f17913a
            r0.put(r1, r2)
            return
    }

    public final java.lang.String toString() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "1"
            r0.<init>(r1)
            Re.y1$a[] r1 = Re.C2007y1.a.values()
            int r2 = r1.length
            r3 = 0
        Ld:
            if (r3 >= r2) goto L27
            r4 = r1[r3]
            java.util.EnumMap<Re.y1$a, Re.n> r5 = r6.f17913a
            java.lang.Object r4 = r5.get(r4)
            Re.n r4 = (Re.EnumC1951n) r4
            if (r4 != 0) goto L1d
            Re.n r4 = Re.EnumC1951n.zza
        L1d:
            char r4 = Re.EnumC1951n.a(r4)
            r0.append(r4)
            int r3 = r3 + 1
            goto Ld
        L27:
            java.lang.String r6 = r0.toString()
            return r6
    }
}
