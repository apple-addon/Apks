package p004a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f28666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f28667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28668c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f28669d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f28670e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f28671f;

    public j(float r1, float r2, long r3, long r5, float r7, int r8) {
            r0 = this;
            r0.<init>()
            r0.f28666a = r1
            r0.f28667b = r2
            r0.f28668c = r3
            r0.f28669d = r8
            r0.f28670e = r5
            r1 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            float r1 = p425ui.j.g(r7, r1, r2)
            r0.f28671f = r1
            return
    }

    public j(float r10, long r11, float r13, long r14, float r16) {
            r9 = this;
            r0 = 16
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r0 == 0) goto L8
        L6:
            r5 = r11
            goto Lb
        L8:
            long r11 = V0.C2558y.f23304b
            goto L6
        Lb:
            r8 = 3
            r0 = r9
            r1 = r10
            r2 = r13
            r3 = r14
            r7 = r16
            r0.<init>(r1, r2, r3, r5, r7, r8)
            return
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            if (r6 != r7) goto L3
            goto L42
        L3:
            boolean r0 = r7 instanceof p004a1.j
            r1 = 0
            if (r0 != 0) goto L9
            goto L44
        L9:
            a1.j r7 = (p004a1.j) r7
            float r0 = r7.f28666a
            float r2 = r6.f28666a
            boolean r0 = O1.f.e(r2, r0)
            if (r0 != 0) goto L16
            goto L44
        L16:
            float r0 = r6.f28667b
            float r2 = r7.f28667b
            boolean r0 = O1.f.e(r0, r2)
            if (r0 != 0) goto L21
            goto L44
        L21:
            long r2 = r6.f28668c
            long r4 = r7.f28668c
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L44
            float r0 = r6.f28671f
            float r2 = r7.f28671f
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L44
            int r0 = r6.f28669d
            int r2 = r7.f28669d
            if (r0 != r2) goto L44
            long r2 = r6.f28670e
            long r6 = r7.f28670e
            boolean r6 = V0.C2558y.c(r2, r6)
            if (r6 != 0) goto L42
            goto L44
        L42:
            r6 = 1
            return r6
        L44:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            float r0 = r4.f28666a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r4.f28667b
            int r0 = F9.g.b(r2, r0, r1)
            long r2 = r4.f28668c
            int r0 = F9.h.b(r0, r1, r2)
            float r2 = r4.f28671f
            int r0 = F9.g.b(r2, r0, r1)
            int r2 = r4.f28669d
            int r0 = I.W.a(r2, r0, r1)
            int r2 = V0.C2558y.f23312j
            long r2 = r4.f28670e
            int r4 = F9.h.b(r0, r1, r2)
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Shadow(radius="
            r0.<init>(r1)
            float r1 = r3.f28666a
            java.lang.String r2 = ", spread="
            J3.C1358q.e(r1, r2, r0)
            float r1 = r3.f28667b
            java.lang.String r2 = ", offset="
            J3.C1358q.e(r1, r2, r0)
            long r1 = r3.f28668c
            java.lang.String r1 = O1.g.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", alpha="
            r0.append(r1)
            float r1 = r3.f28671f
            r0.append(r1)
            java.lang.String r1 = ", blendMode="
            r0.append(r1)
            int r1 = r3.f28669d
            java.lang.String r1 = V0.C2551q.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", color="
            r0.append(r1)
            long r1 = r3.f28670e
            java.lang.String r3 = V0.C2558y.i(r1)
            r0.append(r3)
            java.lang.String r3 = ", brush=null)"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
