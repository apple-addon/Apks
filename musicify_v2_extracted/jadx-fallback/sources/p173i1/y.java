package p173i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.C1112u<i1.y.a> f59545a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f59546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f59547b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f59548c;

        public a(long r1, long r3, boolean r5) {
                r0 = this;
                r0.<init>()
                r0.f59546a = r1
                r0.f59547b = r3
                r0.f59548c = r5
                return
        }
    }

    public y() {
            r2 = this;
            r2.<init>()
            F.u r0 = new F.u
            r1 = 0
            r0.<init>(r1)
            r2.f59545a = r0
            return
    }

    public final p173i1.C5053j a(p173i1.z r39, androidx.compose.ui.platform.a r40) {
            r38 = this;
            r0 = r39
            F.u r1 = new F.u
            java.util.ArrayList r2 = r0.f59549a
            int r3 = r2.size()
            r1.<init>(r3)
            int r3 = r2.size()
            r5 = 0
        L12:
            if (r5 >= r3) goto L9d
            java.lang.Object r6 = r2.get(r5)
            i1.A r6 = (p173i1.A) r6
            r7 = r38
            F.u<i1.y$a> r8 = r7.f59545a
            long r9 = r6.f59408a
            java.lang.Object r9 = r8.b(r9)
            i1.y$a r9 = (i1.y.a) r9
            if (r9 != 0) goto L35
            long r9 = r6.f59409b
            long r11 = r6.f59411d
            r24 = r9
            r26 = r11
            r28 = 0
            r12 = r40
            goto L47
        L35:
            long r10 = r9.f59547b
            r12 = r40
            long r10 = r12.M(r10)
            long r13 = r9.f59546a
            boolean r9 = r9.f59548c
            r28 = r9
            r26 = r10
            r24 = r13
        L47:
            i1.x r15 = new i1.x
            java.util.ArrayList r9 = r6.f59416i
            long r10 = r6.f59417j
            long r13 = r6.f59418k
            r35 = r5
            long r4 = r6.f59408a
            r36 = r2
            r37 = r3
            long r2 = r6.f59409b
            r18 = r2
            long r2 = r6.f59411d
            r20 = r2
            boolean r2 = r6.f59412e
            float r3 = r6.f59413f
            r22 = r2
            int r2 = r6.f59414g
            r29 = r2
            r23 = r3
            r16 = r4
            r30 = r9
            r31 = r10
            r33 = r13
            r15.<init>(r16, r18, r20, r22, r23, r24, r26, r28, r29, r30, r31, r33)
            r2 = r16
            r1.i(r2, r15)
            long r2 = r6.f59408a
            boolean r4 = r6.f59412e
            if (r4 == 0) goto L92
            i1.y$a r13 = new i1.y$a
            long r14 = r6.f59409b
            long r5 = r6.f59410c
            r18 = r4
            r16 = r5
            r13.<init>(r14, r16, r18)
            r8.i(r2, r13)
            goto L95
        L92:
            r8.j(r2)
        L95:
            int r5 = r35 + 1
            r2 = r36
            r3 = r37
            goto L12
        L9d:
            i1.j r2 = new i1.j
            r2.<init>(r1, r0)
            return r2
    }
}
