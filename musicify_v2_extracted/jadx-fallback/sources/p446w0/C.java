package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S.T0 f78010a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final S.T0 f78011b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f78012c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f78013d = 0.0f;

    static {
            float r0 = p486y0.C6887g.f84543a
            float r1 = p486y0.C6887g.f84544b
            r2 = 16
            float r2 = (float) r2
            float r3 = p486y0.C6888h.f84545a
            r3 = 8
            float r3 = (float) r3
            S.T0 r4 = new S.T0
            r4.<init>(r0, r3, r1, r3)
            p446w0.C.f78010a = r4
            S.T0 r0 = new S.T0
            r0.<init>(r2, r3, r1, r3)
            r0 = 12
            float r0 = (float) r0
            S.T0 r1 = new S.T0
            r1.<init>(r0, r3, r0, r3)
            p446w0.C.f78011b = r1
            S.T0 r1 = new S.T0
            r1.<init>(r0, r3, r2, r3)
            r0 = 58
            float r0 = (float) r0
            p446w0.C.f78012c = r0
            float r0 = p486y0.C6888h.f84545a
            p446w0.C.f78013d = r0
            return
    }

    public static p446w0.B a(long r9, long r11, long r13, long r15, p506z0.InterfaceC6988n r17, int r18) {
            r0 = r18 & 2
            if (r0 == 0) goto L6
            long r11 = V0.C2558y.f23311i
        L6:
            r3 = r11
            r11 = r18 & 4
            if (r11 == 0) goto Lf
            long r11 = V0.C2558y.f23311i
            r5 = r11
            goto L10
        Lf:
            r5 = r13
        L10:
            r11 = r18 & 8
            if (r11 == 0) goto L18
            long r11 = V0.C2558y.f23311i
            r7 = r11
            goto L19
        L18:
            r7 = r15
        L19:
            z0.E1 r11 = p446w0.C6478q0.f79637a
            r12 = r17
            java.lang.Object r11 = r12.y(r11)
            w0.o0 r11 = (p446w0.C6464o0) r11
            w0.B r0 = c(r11)
            r1 = r9
            w0.B r9 = r0.a(r1, r3, r5, r7)
            return r9
    }

    public static p446w0.F b(float r6, int r7) {
            r7 = r7 & 1
            if (r7 == 0) goto L6
            float r6 = p486y0.r.f84684b
        L6:
            r1 = r6
            float r2 = p486y0.r.f84693k
            float r3 = p486y0.r.f84690h
            float r4 = p486y0.r.f84691i
            float r5 = p486y0.r.f84686d
            w0.F r0 = new w0.F
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }

    public static p446w0.B c(p446w0.C6464o0 r10) {
            w0.B r0 = r10.f79507W
            if (r0 != 0) goto L30
            w0.B r1 = new w0.B
            y0.m r0 = p486y0.r.f84683a
            long r2 = p446w0.C6478q0.d(r10, r0)
            y0.m r0 = p486y0.r.f84692j
            long r4 = p446w0.C6478q0.d(r10, r0)
            y0.m r0 = p486y0.r.f84685c
            long r6 = p446w0.C6478q0.d(r10, r0)
            float r0 = p486y0.r.f84687e
            long r6 = V0.C2558y.b(r6, r0)
            y0.m r0 = p486y0.r.f84688f
            long r8 = p446w0.C6478q0.d(r10, r0)
            float r0 = p486y0.r.f84689g
            long r8 = V0.C2558y.b(r8, r0)
            r1.<init>(r2, r4, r6, r8)
            r10.f79507W = r1
            return r1
        L30:
            return r0
    }

    public static p446w0.B d(p446w0.C6464o0 r10) {
            w0.B r0 = r10.f79510Z
            if (r0 != 0) goto L21
            w0.B r1 = new w0.B
            long r2 = V0.C2558y.f23310h
            y0.m r0 = p486y0.EnumC6893m.Primary
            long r4 = p446w0.C6478q0.d(r10, r0)
            y0.m r0 = p486y0.S.f84347a
            long r6 = p446w0.C6478q0.d(r10, r0)
            float r0 = p486y0.S.f84348b
            long r8 = V0.C2558y.b(r6, r0)
            r6 = r2
            r1.<init>(r2, r4, r6, r8)
            r10.f79510Z = r1
            return r1
        L21:
            return r0
    }
}
