package p498yd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p303od.g f85225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p205jd.e f85226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p164hd.G<?> f85227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p303od.l<java.lang.Object> f85228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f85229e;

    public j(p303od.g r1, p205jd.e r2, p164hd.G r3, p303od.l r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f85225a = r1
            r0.f85226b = r2
            r0.f85227c = r3
            r0.f85228d = r4
            r0.f85229e = r5
            return
    }

    public static p498yd.j a(p303od.g r7, p303od.r r8, p164hd.G<?> r9, boolean r10) {
            r0 = 0
            if (r8 != 0) goto L5
            r8 = r0
            goto L7
        L5:
            java.lang.String r8 = r8.f67400a
        L7:
            if (r8 != 0) goto Lb
        L9:
            r3 = r0
            goto L11
        Lb:
            jd.e r0 = new jd.e
            r0.<init>(r8)
            goto L9
        L11:
            yd.j r1 = new yd.j
            r5 = 0
            r2 = r7
            r4 = r9
            r6 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            return r1
    }
}
