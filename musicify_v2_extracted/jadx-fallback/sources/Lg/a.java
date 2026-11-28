package Lg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Lg.d.a f11735b;

    /* JADX INFO: renamed from: Lg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0103a implements Lg.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11736a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Lg.d.a f11737b;

        public C0103a(int r1, Lg.d.a r2) {
                r0 = this;
                r0.<init>()
                r0.f11736a = r1
                r0.f11737b = r2
                return
        }

        @Override // java.lang.annotation.Annotation
        public final java.lang.Class<? extends java.lang.annotation.Annotation> annotationType() {
                r0 = this;
                java.lang.Class<Lg.d> r0 = Lg.d.class
                return r0
        }

        @Override // java.lang.annotation.Annotation
        public final boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L3
                goto L1c
            L3:
                boolean r0 = r3 instanceof Lg.d
                if (r0 != 0) goto L8
                goto L1e
            L8:
                Lg.d r3 = (Lg.d) r3
                Lg.a$a r3 = (Lg.a.C0103a) r3
                int r0 = r3.f11736a
                int r1 = r2.f11736a
                if (r1 != r0) goto L1e
                Lg.d$a r2 = r2.f11737b
                Lg.d$a r3 = r3.f11737b
                boolean r2 = r2.equals(r3)
                if (r2 == 0) goto L1e
            L1c:
                r2 = 1
                return r2
            L1e:
                r2 = 0
                return r2
        }

        @Override // java.lang.annotation.Annotation
        public final int hashCode() {
                r2 = this;
                r0 = 14552422(0xde0d66, float:2.0392287E-38)
                int r1 = r2.f11736a
                r0 = r0 ^ r1
                Lg.d$a r2 = r2.f11737b
                int r2 = r2.hashCode()
                r1 = 2041407134(0x79ad669e, float:1.12543585E35)
                r2 = r2 ^ r1
                int r0 = r0 + r2
                return r0
        }

        @Override // java.lang.annotation.Annotation
        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "@com.google.firebase.encoders.proto.Protobuf(tag="
                r0.<init>(r1)
                int r1 = r2.f11736a
                r0.append(r1)
                java.lang.String r1 = "intEncoding="
                r0.append(r1)
                Lg.d$a r2 = r2.f11737b
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public static Lg.a b() {
            Lg.a r0 = new Lg.a
            r0.<init>()
            Lg.d$a r1 = Lg.d.a.DEFAULT
            r0.f11735b = r1
            return r0
    }

    public final Lg.a.C0103a a() {
            r2 = this;
            Lg.a$a r0 = new Lg.a$a
            int r1 = r2.f11734a
            Lg.d$a r2 = r2.f11735b
            r0.<init>(r1, r2)
            return r0
    }
}
