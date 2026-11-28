package p283ne;

/* JADX INFO: renamed from: ne.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5529d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.accounts.Account f65967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Set f65968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.Set f65969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.Map f65970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f65971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f65972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Se.a f65973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.Integer f65974h;

    /* JADX INFO: renamed from: ne.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.accounts.Account f65975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public F.C1094b f65976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f65977c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.lang.String f65978d;
    }

    public C5529d(android.accounts.Account r2, java.util.Set r3, java.lang.String r4, java.lang.String r5) {
            r1 = this;
            Se.a r0 = Se.a.f20623a
            r1.<init>()
            r1.f65967a = r2
            if (r3 != 0) goto Lc
            java.util.Set r2 = java.util.Collections.EMPTY_SET
            goto L10
        Lc:
            java.util.Set r2 = java.util.Collections.unmodifiableSet(r3)
        L10:
            r1.f65968b = r2
            java.util.Map r3 = java.util.Collections.EMPTY_MAP
            r1.f65970d = r3
            r1.f65971e = r4
            r1.f65972f = r5
            r1.f65973g = r0
            java.util.HashSet r4 = new java.util.HashSet
            r4.<init>(r2)
            java.util.Collection r2 = r3.values()
            java.util.Iterator r2 = r2.iterator()
        L29:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L3d
            java.lang.Object r3 = r2.next()
            ne.t r3 = (p283ne.C5544t) r3
            r3.getClass()
            r3 = 0
            r4.addAll(r3)
            goto L29
        L3d:
            java.util.Set r2 = java.util.Collections.unmodifiableSet(r4)
            r1.f65969c = r2
            return
    }
}
