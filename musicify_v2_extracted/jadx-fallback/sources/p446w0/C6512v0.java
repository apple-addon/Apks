package p446w0;

/* JADX INFO: renamed from: w0.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6512v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f79863a = null;

    /* JADX INFO: renamed from: w0.v0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final p446w0.C6512v0.a f79864a = null;

        static {
                w0.v0$a r0 = new w0.v0$a
                r0.<init>()
                p446w0.C6512v0.a.f79864a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r18, java.lang.Integer r19) {
                r17 = this;
                r5 = r18
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                r0 = r19
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                r1 = r0 & 3
                r2 = 2
                r3 = 1
                if (r1 == r2) goto L14
                r1 = r3
                goto L15
            L14:
                r1 = 0
            L15:
                r0 = r0 & r3
                boolean r0 = r5.s(r0, r1)
                if (r0 == 0) goto L99
                b1.d r0 = p466x0.C6725b0.f82586a
                if (r0 == 0) goto L21
                goto L88
            L21:
                b1.d$a r6 = new b1.d$a
                r14 = 0
                r15 = 0
                java.lang.String r7 = "Filled.Close"
                r8 = 1103101952(0x41c00000, float:24.0)
                r9 = 1103101952(0x41c00000, float:24.0)
                r10 = 1103101952(0x41c00000, float:24.0)
                r11 = 1103101952(0x41c00000, float:24.0)
                r12 = 0
                r16 = 224(0xe0, float:3.14E-43)
                r6.<init>(r7, r8, r9, r10, r11, r12, r14, r15, r16)
                int r0 = p025b1.l.f34960a
                V0.i0 r0 = new V0.i0
                long r1 = V0.C2558y.f23304b
                r0.<init>(r1)
                b1.e r1 = new b1.e
                r1.<init>()
                r2 = 1100480512(0x41980000, float:19.0)
                r3 = 1087184568(0x40cd1eb8, float:6.41)
                r1.f(r2, r3)
                r4 = 1099741266(0x418cb852, float:17.59)
                r7 = 1084227584(0x40a00000, float:5.0)
                r1.d(r4, r7)
                r8 = 1094713344(0x41400000, float:12.0)
                r9 = 1093234852(0x412970a4, float:10.59)
                r1.d(r8, r9)
                r1.d(r3, r7)
                r1.d(r7, r3)
                r1.d(r9, r8)
                r1.d(r7, r4)
                r1.d(r3, r2)
                r3 = 1096191836(0x41568f5c, float:13.41)
                r1.d(r8, r3)
                r1.d(r4, r2)
                r1.d(r2, r4)
                r1.d(r3, r8)
                r1.a()
                java.util.ArrayList<b1.g> r1 = r1.f34852a
                b1.d.a.a(r6, r1, r0)
                b1.d r0 = r6.b()
                p466x0.C6725b0.f82586a = r0
            L88:
                r1 = 2132018835(0x7f140693, float:1.9675988E38)
                java.lang.String r1 = B3.h.l(r5, r1)
                r6 = 0
                r7 = 12
                r2 = 0
                r3 = 0
                p446w0.R1.c(r0, r1, r2, r3, r5, r6, r7)
                goto L9c
            L99:
                r5.I()
            L9c:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            w0.v0$a r0 = p446w0.C6512v0.a.f79864a
            H0.h r1 = new H0.h
            r2 = 984817901(0x3ab320ed, float:0.0013666429)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p446w0.C6512v0.f79863a = r1
            return
    }
}
