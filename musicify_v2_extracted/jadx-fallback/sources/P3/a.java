package P3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P3.a.C0160a f15284a = null;

    /* JADX INFO: renamed from: P3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0160a implements P3.a {
        public final p082de.AbstractC4927f a(p509z3.r r3) {
                r2 = this;
                r2 = 19
                java.lang.String r3 = r3.f86915o
                if (r3 == 0) goto L68
                r0 = -1
                int r1 = r3.hashCode()
                switch(r1) {
                    case -1354451219: goto L3b;
                    case -1348231605: goto L30;
                    case -1248341703: goto L25;
                    case 1154383568: goto L1a;
                    case 1652648887: goto Lf;
                    default: goto Le;
                }
            Le:
                goto L45
            Lf:
                java.lang.String r1 = "application/x-scte35"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L18
                goto L45
            L18:
                r0 = 4
                goto L45
            L1a:
                java.lang.String r1 = "application/x-emsg"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L23
                goto L45
            L23:
                r0 = 3
                goto L45
            L25:
                java.lang.String r1 = "application/id3"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L2e
                goto L45
            L2e:
                r0 = 2
                goto L45
            L30:
                java.lang.String r1 = "application/x-icy"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L39
                goto L45
            L39:
                r0 = 1
                goto L45
            L3b:
                java.lang.String r1 = "application/vnd.dvb.ait"
                boolean r1 = r3.equals(r1)
                if (r1 != 0) goto L44
                goto L45
            L44:
                r0 = 0
            L45:
                switch(r0) {
                    case 0: goto L62;
                    case 1: goto L5c;
                    case 2: goto L55;
                    case 3: goto L4f;
                    case 4: goto L49;
                    default: goto L48;
                }
            L48:
                goto L68
            L49:
                p4.c r2 = new p4.c
                r2.<init>()
                return r2
            L4f:
                k4.b r3 = new k4.b
                r3.<init>(r2)
                return r3
            L55:
                n4.g r2 = new n4.g
                r3 = 0
                r2.<init>(r3)
                return r2
            L5c:
                m4.a r2 = new m4.a
                r2.<init>()
                return r2
            L62:
                j4.b r3 = new j4.b
                r3.<init>(r2)
                return r3
            L68:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Attempted to create decoder for unsupported MIME type: "
                java.lang.String r3 = A.b.e(r0, r3)
                r2.<init>(r3)
                throw r2
        }

        public final boolean b(p509z3.r r1) {
                r0 = this;
                java.lang.String r0 = r1.f86915o
                java.lang.String r1 = "application/id3"
                boolean r1 = r1.equals(r0)
                if (r1 != 0) goto L2d
                java.lang.String r1 = "application/x-emsg"
                boolean r1 = r1.equals(r0)
                if (r1 != 0) goto L2d
                java.lang.String r1 = "application/x-scte35"
                boolean r1 = r1.equals(r0)
                if (r1 != 0) goto L2d
                java.lang.String r1 = "application/x-icy"
                boolean r1 = r1.equals(r0)
                if (r1 != 0) goto L2d
                java.lang.String r1 = "application/vnd.dvb.ait"
                boolean r0 = r1.equals(r0)
                if (r0 == 0) goto L2b
                goto L2d
            L2b:
                r0 = 0
                return r0
            L2d:
                r0 = 1
                return r0
        }
    }

    static {
            P3.a$a r0 = new P3.a$a
            r0.<init>()
            P3.a.f15284a = r0
            return
    }
}
