package p056ca;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p056ca.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final N4.m.g f36641a;

        public a(N4.m.g r1) {
                r0 = this;
                r0.<init>()
                r0.f36641a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof ca.b.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                ca.b$a r4 = (ca.b.a) r4
                N4.m$g r3 = r3.f36641a
                N4.m$g r4 = r4.f36641a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                N4.m$g r0 = r0.f36641a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Connected(route="
                r0.<init>(r1)
                N4.m$g r2 = r2.f36641a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: renamed from: ca.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0447b extends p056ca.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final N4.m.g f36642a;

        public C0447b(N4.m.g r1) {
                r0 = this;
                r0.<init>()
                r0.f36642a = r1
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof p056ca.b.C0447b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                ca.b$b r4 = (p056ca.b.C0447b) r4
                N4.m$g r3 = r3.f36642a
                N4.m$g r4 = r4.f36642a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                N4.m$g r0 = r0.f36642a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Connecting(route="
                r0.<init>(r1)
                N4.m$g r2 = r2.f36642a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p056ca.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ca.b.c f36643a = null;

        static {
                ca.b$c r0 = new ca.b$c
                r0.<init>()
                ca.b.c.f36643a = r0
                return
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof ca.b.c
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = 89338722(0x5533362, float:9.93061E-36)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Disconnected"
                return r0
        }
    }

    public b() {
            r0 = this;
            r0.<init>()
            return
    }
}
