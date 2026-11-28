package p387si;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final si.c.a f75702a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p387si.a f75703b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p387si.c implements java.io.Serializable {

        /* JADX INFO: renamed from: si.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0826a implements java.io.Serializable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final si.c.a.C0826a f75704a = null;
            private static final long serialVersionUID = 0;

            static {
                    si.c$a$a r0 = new si.c$a$a
                    r0.<init>()
                    si.c.a.C0826a.f75704a = r0
                    return
            }

            private final java.lang.Object readResolve() {
                    r0 = this;
                    si.c$a r0 = p387si.c.f75702a
                    return r0
            }
        }

        private final java.lang.Object writeReplace() {
                r0 = this;
                si.c$a$a r0 = si.c.a.C0826a.f75704a
                return r0
        }

        @Override // p387si.c
        public final int a(int r1) {
                r0 = this;
                si.a r0 = p387si.c.f75703b
                int r0 = r0.a(r1)
                return r0
        }

        @Override // p387si.c
        public final int b() {
                r0 = this;
                si.a r0 = p387si.c.f75703b
                int r0 = r0.b()
                return r0
        }

        @Override // p387si.c
        public final int c(int r1, int r2) {
                r0 = this;
                si.a r0 = p387si.c.f75703b
                int r0 = r0.c(r1, r2)
                return r0
        }
    }

    static {
            si.c$a r0 = new si.c$a
            r0.<init>()
            p387si.c.f75702a = r0
            ki.a r0 = p189ii.b.f59901a
            r0.getClass()
            java.lang.Integer r0 = p231ki.a.C0745a.f62948a
            if (r0 == 0) goto L1f
            int r0 = r0.intValue()
            r1 = 34
            if (r0 < r1) goto L19
            goto L1f
        L19:
            si.b r0 = new si.b
            r0.<init>()
            goto L24
        L1f:
            ti.a r0 = new ti.a
            r0.<init>()
        L24:
            p387si.c.f75703b = r0
            return
    }

    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract int a(int r1);

    public abstract int b();

    public int c(int r4, int r5) {
            r3 = this;
            if (r5 <= r4) goto L34
            int r0 = r5 - r4
            if (r0 > 0) goto L14
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != r1) goto Lb
            goto L14
        Lb:
            int r0 = r3.b()
            if (r4 > r0) goto Lb
            if (r0 >= r5) goto Lb
            return r0
        L14:
            int r5 = -r0
            r5 = r5 & r0
            if (r5 != r0) goto L23
            int r5 = java.lang.Integer.numberOfLeadingZeros(r0)
            int r5 = 31 - r5
            int r3 = r3.a(r5)
            goto L32
        L23:
            int r5 = r3.b()
            int r5 = r5 >>> 1
            int r1 = r5 % r0
            int r5 = r5 - r1
            int r2 = r0 + (-1)
            int r2 = r2 + r5
            if (r2 < 0) goto L23
            r3 = r1
        L32:
            int r4 = r4 + r3
            return r4
        L34:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r0 = "Random range is empty: ["
            r5.<init>(r0)
            r5.append(r3)
            java.lang.String r3 = ", "
            r5.append(r3)
            r5.append(r4)
            java.lang.String r3 = ")."
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }
}
