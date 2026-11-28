package Ta;

/* JADX INFO: renamed from: Ta.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2381f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f21288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ta.AbstractC2377b f21289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ta.AbstractC2377b f21290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ta.AbstractC2377b f21291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final I.C1231c<java.lang.Float, I.C1255o> f21292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final I.InterfaceC1249l<java.lang.Float> f21293f;

    public /* synthetic */ C2381f(java.lang.String r9, Ta.AbstractC2377b r10, Ta.AbstractC2377b r11, Ta.AbstractC2377b.d r12, I.C1231c r13, I.Z r14, int r15) {
            r8 = this;
            r0 = r15 & 2
            if (r0 == 0) goto Lb
            Ta.b$b r10 = new Ta.b$b
            r0 = 1065353216(0x3f800000, float:1.0)
            r10.<init>(r0)
        Lb:
            r3 = r10
            r10 = r15 & 4
            r0 = 0
            if (r10 == 0) goto L16
            Ta.b$b r11 = new Ta.b$b
            r11.<init>(r0)
        L16:
            r4 = r11
            r10 = r15 & 8
            if (r10 == 0) goto L20
            Ta.b$b r12 = new Ta.b$b
            r12.<init>(r0)
        L20:
            r5 = r12
            r10 = r15 & 16
            r11 = 0
            if (r10 == 0) goto L28
            r6 = r11
            goto L29
        L28:
            r6 = r13
        L29:
            r10 = r15 & 32
            if (r10 == 0) goto L31
            r7 = r11
        L2e:
            r1 = r8
            r2 = r9
            goto L33
        L31:
            r7 = r14
            goto L2e
        L33:
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public C2381f(java.lang.String r2, Ta.AbstractC2377b r3, Ta.AbstractC2377b r4, Ta.AbstractC2377b r5, I.C1231c<java.lang.Float, I.C1255o> r6, I.InterfaceC1249l<java.lang.Float> r7) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "scale"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "translation"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "opacity"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f21288a = r2
            r1.f21289b = r3
            r1.f21290c = r4
            r1.f21291d = r5
            r1.f21292e = r6
            r1.f21293f = r7
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Ta.C2381f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Ta.f r5 = (Ta.C2381f) r5
            java.lang.String r1 = r5.f21288a
            java.lang.String r3 = r4.f21288a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            Ta.b r1 = r4.f21289b
            Ta.b r3 = r5.f21289b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            Ta.b r1 = r4.f21290c
            Ta.b r3 = r5.f21290c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            Ta.b r1 = r4.f21291d
            Ta.b r3 = r5.f21291d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            I.c<java.lang.Float, I.o> r1 = r4.f21292e
            I.c<java.lang.Float, I.o> r3 = r5.f21292e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            I.l<java.lang.Float> r4 = r4.f21293f
            I.l<java.lang.Float> r5 = r5.f21293f
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L4e
            return r2
        L4e:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f21288a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            Ta.b r1 = r3.f21289b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            Ta.b r0 = r3.f21290c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            Ta.b r1 = r3.f21291d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            r0 = 0
            I.c<java.lang.Float, I.o> r2 = r3.f21292e
            if (r2 != 0) goto L2a
            r2 = r0
            goto L2e
        L2a:
            int r2 = r2.hashCode()
        L2e:
            int r1 = r1 + r2
            int r1 = r1 * 31
            I.l<java.lang.Float> r3 = r3.f21293f
            if (r3 != 0) goto L36
            goto L3a
        L36:
            int r0 = r3.hashCode()
        L3a:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BubbleProperties(name="
            r0.<init>(r1)
            java.lang.String r1 = r2.f21288a
            r0.append(r1)
            java.lang.String r1 = ", scale="
            r0.append(r1)
            Ta.b r1 = r2.f21289b
            r0.append(r1)
            java.lang.String r1 = ", translation="
            r0.append(r1)
            Ta.b r1 = r2.f21290c
            r0.append(r1)
            java.lang.String r1 = ", opacity="
            r0.append(r1)
            Ta.b r1 = r2.f21291d
            r0.append(r1)
            java.lang.String r1 = ", timeline="
            r0.append(r1)
            I.c<java.lang.Float, I.o> r1 = r2.f21292e
            r0.append(r1)
            java.lang.String r1 = ", timelineSpec="
            r0.append(r1)
            I.l<java.lang.Float> r2 = r2.f21293f
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
