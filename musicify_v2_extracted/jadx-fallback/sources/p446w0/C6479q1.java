package p446w0;

/* JADX INFO: renamed from: w0.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6479q1 implements E1.Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p466x0.T f79640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f79641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f79642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f79643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p446w0.C6479q1.a f79644e;

    /* JADX INFO: renamed from: w0.q1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements E1.B {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p446w0.C6479q1 f79645a;

        public a(p446w0.C6479q1 r1) {
                r0 = this;
                r0.<init>()
                r0.f79645a = r1
                return
        }

        @Override // E1.B
        public final int a(int r2) {
                r1 = this;
                w0.q1 r1 = r1.f79645a
                int r0 = r1.f79641b
                int r0 = r0 + (-1)
                if (r2 > r0) goto L9
                return r2
            L9:
                int r0 = r1.f79642c
                int r0 = r0 + (-1)
                if (r2 > r0) goto L12
                int r2 = r2 + (-1)
                return r2
            L12:
                int r1 = r1.f79643d
                int r0 = r1 + 1
                if (r2 > r0) goto L1b
                int r2 = r2 + (-2)
                return r2
            L1b:
                return r1
        }

        @Override // E1.B
        public final int b(int r2) {
                r1 = this;
                w0.q1 r1 = r1.f79645a
                int r0 = r1.f79641b
                if (r2 >= r0) goto L7
                return r2
            L7:
                int r0 = r1.f79642c
                if (r2 >= r0) goto Le
                int r2 = r2 + 1
                return r2
            Le:
                int r1 = r1.f79643d
                if (r2 > r1) goto L15
                int r2 = r2 + 2
                return r2
            L15:
                int r1 = r1 + 2
                return r1
        }
    }

    public C6479q1(p466x0.T r6) {
            r5 = this;
            r5.<init>()
            r5.f79640a = r6
            java.lang.String r0 = r6.f82560a
            char r1 = r6.f82561b
            r2 = 0
            r3 = 6
            int r4 = Gj.A.N(r0, r1, r2, r3)
            r5.f79641b = r4
            int r0 = Gj.A.R(r0, r1, r2, r3)
            r5.f79642c = r0
            java.lang.String r6 = r6.f82562c
            int r6 = r6.length()
            r5.f79643d = r6
            w0.q1$a r6 = new w0.q1$a
            r6.<init>(r5)
            r5.f79644e = r6
            return
    }

    @Override // E1.Z
    public final E1.Y a(p507z1.C7015c r7) {
            r6 = this;
            java.lang.String r0 = r7.f86347b
            int r0 = r0.length()
            r1 = 0
            java.lang.String r7 = r7.f86347b
            int r2 = r6.f79643d
            if (r0 <= r2) goto L2a
            ui.f r0 = p425ui.j.n(r1, r2)
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.l.g(r7, r2)
            java.lang.String r2 = "range"
            kotlin.jvm.internal.l.g(r0, r2)
            int r2 = r0.f76977b
            int r2 = r2 + 1
            int r0 = r0.f76976a
            java.lang.String r7 = r7.substring(r0, r2)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.l.f(r7, r0)
        L2a:
            java.lang.String r0 = ""
            r2 = r1
        L2d:
            int r3 = r7.length()
            if (r1 >= r3) goto L65
            char r3 = r7.charAt(r1)
            int r4 = r2 + 1
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r0)
            r5.append(r3)
            java.lang.String r0 = r5.toString()
            int r3 = r6.f79641b
            if (r4 == r3) goto L52
            int r2 = r2 + 2
            int r3 = r6.f79642c
            if (r2 != r3) goto L61
        L52:
            java.lang.StringBuilder r0 = G3.f.c(r0)
            x0.T r2 = r6.f79640a
            char r2 = r2.f82561b
            r0.append(r2)
            java.lang.String r0 = r0.toString()
        L61:
            int r1 = r1 + 1
            r2 = r4
            goto L2d
        L65:
            E1.Y r7 = new E1.Y
            z1.c r1 = new z1.c
            r1.<init>(r0)
            w0.q1$a r6 = r6.f79644e
            r7.<init>(r1, r6)
            return r7
    }
}
