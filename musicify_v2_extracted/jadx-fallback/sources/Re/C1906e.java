package Re;

/* JADX INFO: renamed from: Re.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1906e implements Re.Q {
    public C1906e() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final java.lang.Object b(p308oi.a r4, p308oi.p r5, p150gi.c r6) {
            boolean r0 = r6 instanceof p331q0.C5751c
            if (r0 == 0) goto L13
            r0 = r6
            q0.c r0 = (p331q0.C5751c) r0
            int r1 = r0.f69105b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f69105b = r1
            goto L18
        L13:
            q0.c r0 = new q0.c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f69104a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f69105b
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)     // Catch: p331q0.C5747a -> L41
            goto L41
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            q0.d r6 = new q0.d     // Catch: p331q0.C5747a -> L41
            r2 = 0
            r6.<init>(r4, r5, r2)     // Catch: p331q0.C5747a -> L41
            r0.f69105b = r3     // Catch: p331q0.C5747a -> L41
            java.lang.Object r4 = Nj.H.e(r6, r0)     // Catch: p331q0.C5747a -> L41
            if (r4 != r1) goto L41
            return r1
        L41:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }

    public static final byte c(char r1) {
            r0 = 126(0x7e, float:1.77E-43)
            if (r1 >= r0) goto L9
            byte[] r0 = hk.C5031m.f59359b
            r1 = r0[r1]
            return r1
        L9:
            r1 = 0
            return r1
    }

    public static final java.lang.String e(byte r1) {
            r0 = 1
            if (r1 != r0) goto L6
            java.lang.String r1 = "quotation mark '\"'"
            return r1
        L6:
            r0 = 2
            if (r1 != r0) goto Lc
            java.lang.String r1 = "string escape sequence '\\'"
            return r1
        Lc:
            r0 = 4
            if (r1 != r0) goto L12
            java.lang.String r1 = "comma ','"
            return r1
        L12:
            r0 = 5
            if (r1 != r0) goto L18
            java.lang.String r1 = "colon ':'"
            return r1
        L18:
            r0 = 6
            if (r1 != r0) goto L1e
            java.lang.String r1 = "start of the object '{'"
            return r1
        L1e:
            r0 = 7
            if (r1 != r0) goto L24
            java.lang.String r1 = "end of the object '}'"
            return r1
        L24:
            r0 = 8
            if (r1 != r0) goto L2b
            java.lang.String r1 = "start of the array '['"
            return r1
        L2b:
            r0 = 9
            if (r1 != r0) goto L32
            java.lang.String r1 = "end of the array ']'"
            return r1
        L32:
            r0 = 10
            if (r1 != r0) goto L39
            java.lang.String r1 = "end of the input"
            return r1
        L39:
            r0 = 127(0x7f, float:1.78E-43)
            if (r1 != r0) goto L40
            java.lang.String r1 = "invalid token"
            return r1
        L40:
            java.lang.String r1 = "valid token"
            return r1
    }

    public static int f(int r6) {
            r0 = 6
            r1 = 1
            int[] r2 = new int[r0]
            r2 = {x0018: FILL_ARRAY_DATA , data: [1, 2, 3, 4, 5, 6} // fill-array
            r3 = 0
        L8:
            if (r3 >= r0) goto L17
            r4 = r2[r3]
            int r5 = r4 + (-1)
            if (r4 == 0) goto L15
            if (r5 != r6) goto L13
            return r4
        L13:
            int r3 = r3 + r1
            goto L8
        L15:
            r6 = 0
            throw r6
        L17:
            return r1
    }

    public static boolean g() {
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r0 != r1) goto Lc
            r0 = 1
            return r0
        Lc:
            r0 = 0
            return r0
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.E()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }

    public p426uj.d0 d(Ei.g0 r1, Si.a r2, p426uj.c0 r3, p426uj.AbstractC6333z r4) {
            r0 = this;
            java.lang.String r0 = "typeAttr"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "typeParameterUpperBoundEraser"
            kotlin.jvm.internal.l.g(r3, r0)
            uj.f0 r0 = new uj.f0
            uj.p0 r1 = p426uj.p0.OUT_VARIANCE
            r0.<init>(r4, r1)
            return r0
    }
}
