package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b0.Z1.a f34452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b0.Z1.a f34453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Long f34455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f34456f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b0.Z1.a f34457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public E1.L f34458b;

        public a(b0.Z1.a r1, E1.L r2) {
                r0 = this;
                r0.<init>()
                r0.f34457a = r1
                r0.f34458b = r2
                return
        }
    }

    public Z1() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public Z1(int r1) {
            r0 = this;
            r0.<init>()
            r1 = 100000(0x186a0, float:1.4013E-40)
            r0.f34451a = r1
            return
    }

    public final void a(E1.L r4) {
            r3 = this;
            r0 = 0
            r3.f34456f = r0
            b0.Z1$a r0 = r3.f34452b
            r1 = 0
            if (r0 == 0) goto Lb
            E1.L r0 = r0.f34458b
            goto Lc
        Lb:
            r0 = r1
        Lc:
            boolean r0 = kotlin.jvm.internal.l.c(r4, r0)
            if (r0 == 0) goto L13
            goto L6c
        L13:
            z1.c r0 = r4.f3071a
            java.lang.String r0 = r0.f86347b
            b0.Z1$a r2 = r3.f34452b
            if (r2 == 0) goto L24
            E1.L r2 = r2.f34458b
            if (r2 == 0) goto L24
            z1.c r2 = r2.f3071a
            java.lang.String r2 = r2.f86347b
            goto L25
        L24:
            r2 = r1
        L25:
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 == 0) goto L32
            b0.Z1$a r3 = r3.f34452b
            if (r3 == 0) goto L6c
            r3.f34458b = r4
            return
        L32:
            b0.Z1$a r0 = r3.f34452b
            b0.Z1$a r2 = new b0.Z1$a
            r2.<init>(r0, r4)
            r3.f34452b = r2
            r3.f34453c = r1
            int r0 = r3.f34454d
            z1.c r4 = r4.f3071a
            java.lang.String r4 = r4.f86347b
            int r4 = r4.length()
            int r4 = r4 + r0
            r3.f34454d = r4
            int r0 = r3.f34451a
            if (r4 <= r0) goto L6c
            b0.Z1$a r3 = r3.f34452b
            if (r3 == 0) goto L55
            b0.Z1$a r4 = r3.f34457a
            goto L56
        L55:
            r4 = r1
        L56:
            if (r4 != 0) goto L59
            goto L6c
        L59:
            if (r3 == 0) goto L62
            b0.Z1$a r4 = r3.f34457a
            if (r4 == 0) goto L62
            b0.Z1$a r4 = r4.f34457a
            goto L63
        L62:
            r4 = r1
        L63:
            if (r4 == 0) goto L68
            b0.Z1$a r3 = r3.f34457a
            goto L59
        L68:
            if (r3 == 0) goto L6c
            r3.f34457a = r1
        L6c:
            return
    }
}
