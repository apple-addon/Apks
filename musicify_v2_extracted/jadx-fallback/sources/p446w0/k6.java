package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f79333a = 0.0f;

    static {
            float r0 = p486y0.C6885e.f84535a
            p446w0.k6.f79333a = r0
            int r0 = p486y0.C6884d.f84534a
            int r0 = p486y0.C6883c.f84533a
            int r0 = p486y0.C6882b.f84532a
            int r0 = p486y0.C6881a.f84531a
            return
    }

    public static p446w0.j6 a(long r21, p506z0.InterfaceC6988n r23) {
            long r0 = V0.C2558y.f23311i
            z0.E1 r2 = p446w0.C6478q0.f79637a
            r3 = r23
            java.lang.Object r2 = r3.y(r2)
            w0.o0 r2 = (p446w0.C6464o0) r2
            w0.j6 r3 = r2.f79516c0
            if (r3 != 0) goto L3c
            w0.j6 r4 = new w0.j6
            y0.m r3 = p486y0.C6886f.f84537a
            long r5 = p446w0.C6478q0.d(r2, r3)
            y0.m r3 = p486y0.C6886f.f84539c
            long r7 = p446w0.C6478q0.d(r2, r3)
            y0.m r3 = p486y0.C6886f.f84538b
            long r9 = p446w0.C6478q0.d(r2, r3)
            y0.m r3 = p486y0.C6886f.f84541e
            long r11 = p446w0.C6478q0.d(r2, r3)
            y0.m r3 = p486y0.C6886f.f84542f
            long r13 = p446w0.C6478q0.d(r2, r3)
            y0.m r3 = p486y0.C6886f.f84540d
            long r15 = p446w0.C6478q0.d(r2, r3)
            r4.<init>(r5, r7, r9, r11, r13, r15)
            r2.f79516c0 = r4
            r3 = r4
        L3c:
            r4 = 16
            int r2 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r2 == 0) goto L45
            r9 = r21
            goto L48
        L45:
            long r6 = r3.f79288a
            r9 = r6
        L48:
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L4e
            r11 = r0
            goto L51
        L4e:
            long r6 = r3.f79289b
            r11 = r6
        L51:
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L57
            r13 = r0
            goto L5a
        L57:
            long r6 = r3.f79290c
            r13 = r6
        L5a:
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L60
            r15 = r0
            goto L63
        L60:
            long r6 = r3.f79291d
            r15 = r6
        L63:
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L6a
            r17 = r0
            goto L6e
        L6a:
            long r6 = r3.f79292e
            r17 = r6
        L6e:
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L75
        L72:
            r19 = r0
            goto L78
        L75:
            long r0 = r3.f79293f
            goto L72
        L78:
            w0.j6 r8 = new w0.j6
            r8.<init>(r9, r11, r13, r15, r17, r19)
            return r8
    }
}
