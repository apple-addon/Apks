package p507z1;

/* JADX INFO: renamed from: z1.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7027o implements p507z1.C7015c.a {

    /* JADX INFO: renamed from: z1.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends p507z1.AbstractC7027o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f86384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p507z1.S f86385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p507z1.InterfaceC7028p f86386c;

        public a(java.lang.String r1, p507z1.S r2, p507z1.InterfaceC7028p r3) {
                r0 = this;
                r0.<init>()
                r0.f86384a = r1
                r0.f86385b = r2
                r0.f86386c = r3
                return
        }

        @Override // p507z1.AbstractC7027o
        public final p507z1.InterfaceC7028p a() {
                r0 = this;
                z1.p r0 = r0.f86386c
                return r0
        }

        @Override // p507z1.AbstractC7027o
        public final p507z1.S b() {
                r0 = this;
                z1.S r0 = r0.f86385b
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof p507z1.AbstractC7027o.a
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                z1.o$a r5 = (p507z1.AbstractC7027o.a) r5
                java.lang.String r1 = r5.f86384a
                java.lang.String r3 = r4.f86384a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                z1.S r1 = r5.f86385b
                z1.S r3 = r4.f86385b
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L22
                return r2
            L22:
                z1.p r5 = r5.f86386c
                z1.p r4 = r4.f86386c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f86384a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                r1 = 0
                z1.S r2 = r3.f86385b
                if (r2 == 0) goto L12
                int r2 = r2.hashCode()
                goto L13
            L12:
                r2 = r1
            L13:
                int r0 = r0 + r2
                int r0 = r0 * 31
                z1.p r3 = r3.f86386c
                if (r3 == 0) goto L1e
                int r1 = r3.hashCode()
            L1e:
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "LinkAnnotation.Clickable(tag="
                r0.<init>(r1)
                java.lang.String r2 = r2.f86384a
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: z1.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends p507z1.AbstractC7027o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f86387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p507z1.S f86388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p507z1.InterfaceC7028p f86389c;

        public /* synthetic */ b(java.lang.String r2, p507z1.S r3, int r4) {
                r1 = this;
                r4 = r4 & 2
                r0 = 0
                if (r4 == 0) goto L6
                r3 = r0
            L6:
                r1.<init>(r2, r3, r0)
                return
        }

        public b(java.lang.String r1, p507z1.S r2, p507z1.InterfaceC7028p r3) {
                r0 = this;
                r0.<init>()
                r0.f86387a = r1
                r0.f86388b = r2
                r0.f86389c = r3
                return
        }

        @Override // p507z1.AbstractC7027o
        public final p507z1.InterfaceC7028p a() {
                r0 = this;
                z1.p r0 = r0.f86389c
                return r0
        }

        @Override // p507z1.AbstractC7027o
        public final p507z1.S b() {
                r0 = this;
                z1.S r0 = r0.f86388b
                return r0
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof p507z1.AbstractC7027o.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                z1.o$b r5 = (p507z1.AbstractC7027o.b) r5
                java.lang.String r1 = r5.f86387a
                java.lang.String r3 = r4.f86387a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                z1.S r1 = r5.f86388b
                z1.S r3 = r4.f86388b
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L22
                return r2
            L22:
                z1.p r5 = r5.f86389c
                z1.p r4 = r4.f86389c
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f86387a
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                r1 = 0
                z1.S r2 = r3.f86388b
                if (r2 == 0) goto L12
                int r2 = r2.hashCode()
                goto L13
            L12:
                r2 = r1
            L13:
                int r0 = r0 + r2
                int r0 = r0 * 31
                z1.p r3 = r3.f86389c
                if (r3 == 0) goto L1e
                int r1 = r3.hashCode()
            L1e:
                int r0 = r0 + r1
                return r0
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "LinkAnnotation.Url(url="
                r0.<init>(r1)
                java.lang.String r2 = r2.f86387a
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    public AbstractC7027o() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract p507z1.InterfaceC7028p a();

    public abstract p507z1.S b();
}
