package p173i1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f59531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f59532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f59533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f59534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f59535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f59536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f59537g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f59538h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f59539i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f59540j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.ArrayList f59541k;
    public final long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f59542m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f59543n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p173i1.x f59544o;

    public x() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public x(long r19, long r21, long r23, boolean r25, float r26, long r27, long r29, boolean r31, int r32, java.util.ArrayList r33, long r34, long r36) {
            r18 = this;
            r14 = 0
            r0 = r18
            r1 = r19
            r3 = r21
            r5 = r23
            r7 = r25
            r8 = r26
            r9 = r27
            r11 = r29
            r13 = r31
            r15 = r32
            r16 = r34
            r0.<init>(r1, r3, r5, r7, r8, r9, r11, r13, r14, r15, r16)
            r1 = r33
            r0.f59541k = r1
            r1 = r36
            r0.l = r1
            return
    }

    public x(long r1, long r3, long r5, boolean r7, float r8, long r9, long r11, boolean r13, boolean r14, int r15, long r16) {
            r0 = this;
            r0.<init>()
            r0.f59531a = r1
            r0.f59532b = r3
            r0.f59533c = r5
            r0.f59534d = r7
            r0.f59535e = r8
            r0.f59536f = r9
            r0.f59537g = r11
            r0.f59538h = r13
            r1 = r15
            r0.f59539i = r1
            r1 = r16
            r0.f59540j = r1
            r1 = 0
            r0.l = r1
            r0.f59542m = r14
            r0.f59543n = r14
            return
    }

    public final void a() {
            r1 = this;
            i1.x r0 = r1.f59544o
            if (r0 != 0) goto La
            r0 = 1
            r1.f59542m = r0
            r1.f59543n = r0
            return
        La:
            if (r0 == 0) goto Lf
            r0.a()
        Lf:
            return
    }

    public final boolean b() {
            r1 = this;
            i1.x r0 = r1.f59544o
            if (r0 == 0) goto L9
            boolean r1 = r0.b()
            return r1
        L9:
            boolean r0 = r1.f59542m
            if (r0 != 0) goto L14
            boolean r1 = r1.f59543n
            if (r1 == 0) goto L12
            goto L14
        L12:
            r1 = 0
            return r1
        L14:
            r1 = 1
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PointerInputChange(id="
            r0.<init>(r1)
            long r1 = r3.f59531a
            java.lang.String r1 = p173i1.w.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", uptimeMillis="
            r0.append(r1)
            long r1 = r3.f59532b
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            long r1 = r3.f59533c
            java.lang.String r1 = U0.c.h(r1)
            r0.append(r1)
            java.lang.String r1 = ", pressed="
            r0.append(r1)
            boolean r1 = r3.f59534d
            r0.append(r1)
            java.lang.String r1 = ", pressure="
            r0.append(r1)
            float r1 = r3.f59535e
            r0.append(r1)
            java.lang.String r1 = ", previousUptimeMillis="
            r0.append(r1)
            long r1 = r3.f59536f
            r0.append(r1)
            java.lang.String r1 = ", previousPosition="
            r0.append(r1)
            long r1 = r3.f59537g
            java.lang.String r1 = U0.c.h(r1)
            r0.append(r1)
            java.lang.String r1 = ", previousPressed="
            r0.append(r1)
            boolean r1 = r3.f59538h
            r0.append(r1)
            java.lang.String r1 = ", isConsumed="
            r0.append(r1)
            boolean r1 = r3.b()
            r0.append(r1)
            java.lang.String r1 = ", type="
            r0.append(r1)
            int r1 = r3.f59539i
            java.lang.String r1 = p173i1.I.a(r1)
            r0.append(r1)
            java.lang.String r1 = ", historical="
            r0.append(r1)
            java.util.ArrayList r1 = r3.f59541k
            if (r1 != 0) goto L83
            bi.x r1 = p042bi.x.f36258a
        L83:
            r0.append(r1)
            java.lang.String r1 = ",scrollDelta="
            r0.append(r1)
            long r1 = r3.f59540j
            java.lang.String r3 = U0.c.h(r1)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
