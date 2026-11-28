package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class F {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends S.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final S.AbstractC2045a.C0194a f18568a;

        public a(S.AbstractC2045a.C0194a r1) {
                r0 = this;
                r0.<init>()
                r0.f18568a = r1
                return
        }

        @Override // S.F
        public final int a(int r2, O1.n r3, p252m1.y0 r4, int r5) {
                r1 = this;
                S.a$a r1 = r1.f18568a
                m1.o r1 = r1.f18711a
                int r1 = r4.h(r1)
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r1 == r0) goto L17
                int r5 = r5 - r1
                O1.n r1 = O1.n.Rtl
                if (r3 != r1) goto L16
                int r1 = r4.f65019a
                int r2 = r2 - r1
                int r2 = r2 - r5
                return r2
            L16:
                return r5
            L17:
                r1 = 0
                return r1
        }

        @Override // S.F
        public final java.lang.Integer b(p252m1.y0 r1) {
                r0 = this;
                S.a$a r0 = r0.f18568a
                m1.o r0 = r0.f18711a
                int r0 = r1.h(r0)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends S.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O0.e.a f18569a;

        public b(O0.e.a r1) {
                r0 = this;
                r0.<init>()
                r0.f18569a = r1
                return
        }

        @Override // S.F
        public final int a(int r1, O1.n r2, p252m1.y0 r3, int r4) {
                r0 = this;
                int r3 = r3.f65019a
                O0.e$a r0 = r0.f18569a
                int r0 = r0.a(r3, r1, r2)
                return r0
        }

        public final boolean equals(java.lang.Object r2) {
                r1 = this;
                if (r1 != r2) goto L3
                goto L16
            L3:
                boolean r0 = r2 instanceof S.F.b
                if (r0 != 0) goto L8
                goto L14
            L8:
                S.F$b r2 = (S.F.b) r2
                O0.e$a r1 = r1.f18569a
                O0.e$a r2 = r2.f18569a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 != 0) goto L16
            L14:
                r1 = 0
                return r1
            L16:
                r1 = 1
                return r1
        }

        public final int hashCode() {
                r0 = this;
                O0.e$a r0 = r0.f18569a
                float r0 = r0.f14357a
                int r0 = java.lang.Float.hashCode(r0)
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "HorizontalCrossAxisAlignment(horizontal="
                r0.<init>(r1)
                O0.e$a r2 = r2.f18569a
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends S.F {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O0.c.InterfaceC0144c f18570a;

        public c(O0.c.InterfaceC0144c r1) {
                r0 = this;
                r0.<init>()
                r0.f18570a = r1
                return
        }

        @Override // S.F
        public final int a(int r1, O1.n r2, p252m1.y0 r3, int r4) {
                r0 = this;
                int r2 = r3.f65020b
                O0.c$c r0 = r0.f18570a
                int r0 = r0.a(r2, r1)
                return r0
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof S.F.c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                S.F$c r4 = (S.F.c) r4
                O0.c$c r3 = r3.f18570a
                O0.c$c r4 = r4.f18570a
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final int hashCode() {
                r0 = this;
                O0.c$c r0 = r0.f18570a
                int r0 = r0.hashCode()
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "VerticalCrossAxisAlignment(vertical="
                r0.<init>(r1)
                O0.c$c r2 = r2.f18570a
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    public F() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract int a(int r1, O1.n r2, p252m1.y0 r3, int r4);

    public java.lang.Integer b(p252m1.y0 r1) {
            r0 = this;
            r0 = 0
            return r0
    }
}
