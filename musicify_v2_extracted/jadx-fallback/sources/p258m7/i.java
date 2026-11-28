package p258m7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p258m7.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m7.i.a f65156a = null;

        static {
                m7.i$a r0 = new m7.i$a
                r0.<init>()
                m7.i.a.f65156a = r0
                return
        }

        @Override // p258m7.i
        public final float a(float r1) {
                r0 = this;
                return r1
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof m7.i.a
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = -271698948(0xffffffffefce33fc, float:-1.2763351E29)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "Linear"
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p258m7.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f65157a;

        public b() {
                r1 = this;
                r1.<init>()
                r0 = 1049582633(0x3e8f5c29, float:0.28)
                r1.f65157a = r0
                return
        }

        @Override // p258m7.i
        public final float a(float r3) {
                r2 = this;
                double r0 = (double) r3
                float r2 = r2.f65157a
                double r2 = (double) r2
                double r2 = java.lang.Math.pow(r0, r2)
                float r2 = (float) r2
                return r2
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof m7.i.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                m7.i$b r4 = (m7.i.b) r4
                float r3 = r3.f65157a
                float r4 = r4.f65157a
                int r3 = java.lang.Float.compare(r3, r4)
                if (r3 == 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                float r0 = r0.f65157a
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "PowerEase(exponent="
                r0.<init>(r1)
                float r2 = r2.f65157a
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p258m7.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final m7.i.c f65158a = null;

        static {
                m7.i$c r0 = new m7.i$c
                r0.<init>()
                m7.i.c.f65158a = r0
                return
        }

        @Override // p258m7.i
        public final float a(float r5) {
                r4 = this;
                r4 = 1065353216(0x3f800000, float:1.0)
                float r5 = r4 - r5
                double r0 = (double) r5
                r5 = 2
                double r2 = (double) r5
                double r0 = java.lang.Math.pow(r0, r2)
                float r5 = (float) r0
                float r4 = r4 - r5
                return r4
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                r0 = 1
                if (r1 != r2) goto L4
                return r0
            L4:
                boolean r1 = r2 instanceof m7.i.c
                if (r1 != 0) goto La
                r1 = 0
                return r1
            La:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                r0 = -1719176609(0xffffffff9987725f, float:-1.4004867E-23)
                return r0
        }

        public final java.lang.String toString() {
                r0 = this;
                java.lang.String r0 = "QuadraticEaseOut"
                return r0
        }
    }

    public i() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract float a(float r1);
}
