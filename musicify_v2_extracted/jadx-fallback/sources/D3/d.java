package D3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2547a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends D3.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f2548b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.util.ArrayList f2549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.ArrayList f2550d;

        public a(int r1, long r2) {
                r0 = this;
                r0.<init>(r1)
                r0.f2548b = r2
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.f2549c = r1
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>()
                r0.f2550d = r1
                return
        }

        public final D3.d.a b(int r5) {
                r4 = this;
                java.util.ArrayList r4 = r4.f2550d
                int r0 = r4.size()
                r1 = 0
            L7:
                if (r1 >= r0) goto L17
                java.lang.Object r2 = r4.get(r1)
                D3.d$a r2 = (D3.d.a) r2
                int r3 = r2.f2547a
                if (r3 != r5) goto L14
                return r2
            L14:
                int r1 = r1 + 1
                goto L7
            L17:
                r4 = 0
                return r4
        }

        public final D3.d.b c(int r5) {
                r4 = this;
                java.util.ArrayList r4 = r4.f2549c
                int r0 = r4.size()
                r1 = 0
            L7:
                if (r1 >= r0) goto L17
                java.lang.Object r2 = r4.get(r1)
                D3.d$b r2 = (D3.d.b) r2
                int r3 = r2.f2547a
                if (r3 != r5) goto L14
                return r2
            L14:
                int r1 = r1 + 1
                goto L7
            L17:
                r4 = 0
                return r4
        }

        @Override // D3.d
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                int r1 = r2.f2547a
                java.lang.String r1 = D3.d.a(r1)
                r0.append(r1)
                java.lang.String r1 = " leaves: "
                r0.append(r1)
                java.util.ArrayList r1 = r2.f2549c
                java.lang.Object[] r1 = r1.toArray()
                java.lang.String r1 = java.util.Arrays.toString(r1)
                r0.append(r1)
                java.lang.String r1 = " containers: "
                r0.append(r1)
                java.util.ArrayList r2 = r2.f2550d
                java.lang.Object[] r2 = r2.toArray()
                java.lang.String r2 = java.util.Arrays.toString(r2)
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends D3.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C3.K f2551b;

        public b(int r1, C3.K r2) {
                r0 = this;
                r0.<init>(r1)
                r0.f2551b = r2
                return
        }
    }

    public d(int r1) {
            r0 = this;
            r0.<init>()
            r0.f2547a = r1
            return
    }

    public static java.lang.String a(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            int r1 = r2 >> 24
            r1 = r1 & 255(0xff, float:3.57E-43)
            char r1 = (char) r1
            r0.append(r1)
            int r1 = r2 >> 16
            r1 = r1 & 255(0xff, float:3.57E-43)
            char r1 = (char) r1
            r0.append(r1)
            int r1 = r2 >> 8
            r1 = r1 & 255(0xff, float:3.57E-43)
            char r1 = (char) r1
            r0.append(r1)
            r2 = r2 & 255(0xff, float:3.57E-43)
            char r2 = (char) r2
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public java.lang.String toString() {
            r0 = this;
            int r0 = r0.f2547a
            java.lang.String r0 = a(r0)
            return r0
    }
}
