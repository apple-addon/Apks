package p291o1;

/* JADX INFO: renamed from: o1.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5579o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p381sa.d f66788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p381sa.d f66789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p381sa.d f66790c;

    /* JADX INFO: renamed from: o1.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f66791a = null;

        static {
                o1.y[] r0 = p291o1.EnumC5589y.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                o1.y r1 = p291o1.EnumC5589y.LookaheadMeasurement     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                o1.y r1 = p291o1.EnumC5589y.LookaheadPlacement     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                o1.y r1 = p291o1.EnumC5589y.Measurement     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                o1.y r1 = p291o1.EnumC5589y.Placement     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                p291o1.C5579o.a.f66791a = r0
                return
        }
    }

    public C5579o() {
            r2 = this;
            r2.<init>()
            sa.d r0 = new sa.d
            r1 = 3
            r0.<init>(r1)
            r2.f66788a = r0
            sa.d r0 = new sa.d
            r0.<init>(r1)
            r2.f66789b = r0
            sa.d r0 = new sa.d
            r0.<init>(r1)
            r2.f66790c = r0
            return
    }

    public final void a(p291o1.E r4, p291o1.EnumC5589y r5) {
            r3 = this;
            int[] r0 = p291o1.C5579o.a.f66791a
            int r5 = r5.ordinal()
            r5 = r0[r5]
            r0 = 1
            sa.d r1 = r3.f66788a
            sa.d r2 = r3.f66790c
            if (r5 == r0) goto L3f
            r0 = 2
            sa.d r3 = r3.f66789b
            if (r5 == r0) goto L38
            r0 = 3
            if (r5 == r0) goto L2c
            r0 = 4
            if (r5 != r0) goto L26
            o1.E r5 = r4.f66495j
            if (r5 == 0) goto L22
            r2.a(r4)
            return
        L22:
            r3.a(r4)
            return
        L26:
            ai.n r3 = new ai.n
            r3.<init>()
            throw r3
        L2c:
            o1.E r3 = r4.f66495j
            if (r3 == 0) goto L34
            r2.a(r4)
            return
        L34:
            r1.a(r4)
            return
        L38:
            r3.a(r4)
            r2.a(r4)
            return
        L3f:
            r1.a(r4)
            r2.a(r4)
            return
    }

    public final boolean b(p291o1.E r5) {
            r4 = this;
            o1.E r0 = r5.f66495j
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            sa.d r3 = r4.f66788a
            java.lang.Object r3 = r3.f75504b
            o1.H0 r3 = (p291o1.H0) r3
            boolean r3 = r3.contains(r5)
            if (r3 != 0) goto L24
            sa.d r4 = r4.f66789b
            java.lang.Object r4 = r4.f75504b
            o1.H0 r4 = (p291o1.H0) r4
            boolean r4 = r4.contains(r5)
            if (r4 == 0) goto L22
            goto L24
        L22:
            r4 = r1
            goto L25
        L24:
            r4 = r2
        L25:
            if (r0 != 0) goto L2a
            if (r4 == 0) goto L2a
            return r2
        L2a:
            return r1
    }

    public final boolean c() {
            r2 = this;
            sa.d r0 = r2.f66788a
            java.lang.Object r0 = r0.f75504b
            o1.H0 r0 = (p291o1.H0) r0
            boolean r0 = r0.isEmpty()
            r1 = 1
            if (r0 == 0) goto L27
            sa.d r0 = r2.f66790c
            java.lang.Object r0 = r0.f75504b
            o1.H0 r0 = (p291o1.H0) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L27
            sa.d r2 = r2.f66789b
            java.lang.Object r2 = r2.f75504b
            o1.H0 r2 = (p291o1.H0) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L27
            r2 = r1
            goto L28
        L27:
            r2 = 0
        L28:
            r2 = r2 ^ r1
            return r2
    }
}
