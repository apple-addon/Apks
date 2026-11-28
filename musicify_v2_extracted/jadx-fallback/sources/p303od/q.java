package p303od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements java.io.Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p303od.q f67388h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p303od.q f67389j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p303od.q f67390k = null;
    private static final long serialVersionUID = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Boolean f67391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f67392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Integer f67393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f67394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient od.q.a f67395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p164hd.F f67396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p164hd.F f67397g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            od.q r0 = new od.q
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r6 = 0
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            p303od.q.f67388h = r0
            od.q r1 = new od.q
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r8 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            p303od.q.f67389j = r1
            od.q r2 = new od.q
            r9 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            p303od.q.f67390k = r2
            return
    }

    public q(java.lang.Boolean r1, java.lang.String r2, java.lang.Integer r3, java.lang.String r4, od.q.a r5, p164hd.F r6, p164hd.F r7) {
            r0 = this;
            r0.<init>()
            r0.f67391a = r1
            r0.f67392b = r2
            r0.f67393c = r3
            if (r4 == 0) goto L11
            boolean r1 = r4.isEmpty()
            if (r1 == 0) goto L12
        L11:
            r4 = 0
        L12:
            r0.f67394d = r4
            r0.f67395e = r5
            r0.f67396f = r6
            r0.f67397g = r7
            return
    }

    public java.lang.Object readResolve() {
            r1 = this;
            java.lang.String r0 = r1.f67392b
            if (r0 != 0) goto L2a
            java.lang.Integer r0 = r1.f67393c
            if (r0 != 0) goto L2a
            java.lang.String r0 = r1.f67394d
            if (r0 != 0) goto L2a
            od.q$a r0 = r1.f67395e
            if (r0 != 0) goto L2a
            hd.F r0 = r1.f67396f
            if (r0 != 0) goto L2a
            hd.F r0 = r1.f67397g
            if (r0 != 0) goto L2a
            java.lang.Boolean r1 = r1.f67391a
            if (r1 != 0) goto L1f
            od.q r1 = p303od.q.f67390k
            return r1
        L1f:
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L28
            od.q r1 = p303od.q.f67388h
            return r1
        L28:
            od.q r1 = p303od.q.f67389j
        L2a:
            return r1
    }
}
