package p382sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sb.d.b f75574a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p020ai.t f75575b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static p382sb.c a() {
                ai.t r0 = p382sb.d.f75575b
                java.lang.Object r0 = r0.getValue()
                sb.c r0 = (p382sb.c) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum b extends java.lang.Enum<sb.d.b> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ sb.d.b[] $VALUES = null;
        public static final sb.d.b AndroidAsync = null;
        public static final sb.d.b Ktor = null;
        public static final sb.d.b OkHttp = null;

        static {
                sb.d$b r0 = new sb.d$b
                java.lang.String r1 = "AndroidAsync"
                r2 = 0
                r0.<init>(r1, r2)
                sb.d.b.AndroidAsync = r0
                sb.d$b r1 = new sb.d$b
                java.lang.String r2 = "OkHttp"
                r3 = 1
                r1.<init>(r2, r3)
                sb.d.b.OkHttp = r1
                sb.d$b r2 = new sb.d$b
                java.lang.String r3 = "Ktor"
                r4 = 2
                r2.<init>(r3, r4)
                sb.d.b.Ktor = r2
                sb.d$b[] r0 = new sb.d.b[]{r0, r1, r2}
                sb.d.b.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                sb.d.b.$ENTRIES = r0
                return
        }

        public b() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static sb.d.b valueOf(java.lang.String r1) {
                java.lang.Class<sb.d$b> r0 = sb.d.b.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                sb.d$b r1 = (sb.d.b) r1
                return r1
        }

        public static sb.d.b[] values() {
                sb.d$b[] r0 = sb.d.b.$VALUES
                java.lang.Object r0 = r0.clone()
                sb.d$b[] r0 = (sb.d.b[]) r0
                return r0
        }
    }

    static {
            sb.d$b r0 = sb.d.b.OkHttp
            p382sb.d.f75574a = r0
            R4.b r0 = new R4.b
            r1 = 4
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            p382sb.d.f75575b = r0
            return
    }
}
