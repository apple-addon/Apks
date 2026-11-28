package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f27841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Z2.C2792z0 f27844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f27845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f27846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicInteger f27847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Z2.C2788x0 f27848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicBoolean f27849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f27850j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f27851k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final java.lang.Integer f27852m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final android.content.ComponentName f27853n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Z2.C2780t0 f27854o;

    public o1(android.content.Context r1, int r2, boolean r3, Z2.C2792z0 r4, int r5, boolean r6, java.util.concurrent.atomic.AtomicInteger r7, Z2.C2788x0 r8, java.util.concurrent.atomic.AtomicBoolean r9, long r10, int r12, boolean r13, java.lang.Integer r14, android.content.ComponentName r15, Z2.C2780t0 r16) {
            r0 = this;
            r0.<init>()
            r0.f27841a = r1
            r0.f27842b = r2
            r0.f27843c = r3
            r0.f27844d = r4
            r0.f27845e = r5
            r0.f27846f = r6
            r0.f27847g = r7
            r0.f27848h = r8
            r0.f27849i = r9
            r0.f27850j = r10
            r0.f27851k = r12
            r0.l = r13
            r0.f27852m = r14
            r0.f27853n = r15
            r1 = r16
            r0.f27854o = r1
            return
    }

    public static Z2.o1 a(Z2.o1 r20, int r21, java.util.concurrent.atomic.AtomicInteger r22, Z2.C2788x0 r23, java.util.concurrent.atomic.AtomicBoolean r24, long r25, int r27, java.lang.Integer r28, int r29) {
            r0 = r20
            r1 = r29
            android.content.Context r2 = r0.f27841a
            r3 = r2
            int r2 = r0.f27842b
            r4 = r3
            boolean r3 = r0.f27843c
            r5 = r4
            Z2.z0 r4 = r0.f27844d
            r6 = r1 & 16
            if (r6 == 0) goto L16
            int r6 = r0.f27845e
            goto L18
        L16:
            r6 = r21
        L18:
            r7 = r1 & 32
            r8 = 1
            if (r7 == 0) goto L20
            boolean r7 = r0.f27846f
            goto L21
        L20:
            r7 = r8
        L21:
            r9 = r1 & 64
            if (r9 == 0) goto L28
            java.util.concurrent.atomic.AtomicInteger r9 = r0.f27847g
            goto L2a
        L28:
            r9 = r22
        L2a:
            r10 = r1 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L31
            Z2.x0 r10 = r0.f27848h
            goto L33
        L31:
            r10 = r23
        L33:
            r11 = r1 & 256(0x100, float:3.59E-43)
            if (r11 == 0) goto L3a
            java.util.concurrent.atomic.AtomicBoolean r11 = r0.f27849i
            goto L3c
        L3a:
            r11 = r24
        L3c:
            r12 = r1 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L43
            long r12 = r0.f27850j
            goto L45
        L43:
            r12 = r25
        L45:
            r14 = r1 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L4c
            int r14 = r0.f27851k
            goto L4e
        L4c:
            r14 = r27
        L4e:
            r0.getClass()
            r15 = r1 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L57
            boolean r8 = r0.l
        L57:
            r1 = r1 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L5e
            java.lang.Integer r1 = r0.f27852m
            goto L60
        L5e:
            r1 = r28
        L60:
            android.content.ComponentName r15 = r0.f27853n
            r21 = r1
            Z2.t0 r1 = r0.f27854o
            r0.getClass()
            Z2.o1 r0 = new Z2.o1
            r16 = r1
            r1 = r5
            r5 = r6
            r6 = r7
            r7 = r9
            r9 = r11
            r17 = r14
            r14 = r21
            r18 = r12
            r13 = r8
            r8 = r10
            r10 = r18
            r12 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r16)
            return r0
    }

    public final Z2.o1 b(Z2.C2788x0 r11, int r12) {
            r10 = this;
            r7 = 0
            r8 = 0
            r2 = 0
            r4 = 0
            r5 = 0
            r9 = 65391(0xff6f, float:9.1632E-41)
            r0 = r10
            r3 = r11
            r1 = r12
            Z2.o1 r10 = a(r0, r1, r2, r3, r4, r5, r7, r8, r9)
            return r10
    }

    public final Z2.o1 c(Z2.Z0 r12) {
            r11 = this;
            Z2.x0 r12 = r12.f27716b
            r0 = 0
            Z2.o1 r1 = r11.b(r12, r0)
            java.util.concurrent.atomic.AtomicBoolean r5 = new java.util.concurrent.atomic.AtomicBoolean
            r5.<init>(r0)
            java.util.concurrent.atomic.AtomicInteger r3 = new java.util.concurrent.atomic.AtomicInteger
            r11 = -1
            r3.<init>(r11)
            r8 = 0
            r9 = 0
            r2 = 0
            r4 = 0
            r6 = 0
            r10 = 65215(0xfebf, float:9.1386E-41)
            Z2.o1 r11 = a(r1, r2, r3, r4, r5, r6, r8, r9, r10)
            return r11
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            if (r6 != r7) goto L4
            goto L9b
        L4:
            boolean r0 = r7 instanceof Z2.o1
            r1 = 0
            if (r0 != 0) goto Lb
            goto L9a
        Lb:
            Z2.o1 r7 = (Z2.o1) r7
            android.content.Context r0 = r7.f27841a
            android.content.Context r2 = r6.f27841a
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L19
            goto L9a
        L19:
            int r0 = r6.f27842b
            int r2 = r7.f27842b
            if (r0 == r2) goto L21
            goto L9a
        L21:
            boolean r0 = r6.f27843c
            boolean r2 = r7.f27843c
            if (r0 == r2) goto L29
            goto L9a
        L29:
            Z2.z0 r0 = r6.f27844d
            Z2.z0 r2 = r7.f27844d
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L35
            goto L9a
        L35:
            int r0 = r6.f27845e
            int r2 = r7.f27845e
            if (r0 == r2) goto L3c
            goto L9a
        L3c:
            boolean r0 = r6.f27846f
            boolean r2 = r7.f27846f
            if (r0 == r2) goto L43
            goto L9a
        L43:
            java.util.concurrent.atomic.AtomicInteger r0 = r6.f27847g
            java.util.concurrent.atomic.AtomicInteger r2 = r7.f27847g
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L4e
            goto L9a
        L4e:
            Z2.x0 r0 = r6.f27848h
            Z2.x0 r2 = r7.f27848h
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L59
            goto L9a
        L59:
            java.util.concurrent.atomic.AtomicBoolean r0 = r6.f27849i
            java.util.concurrent.atomic.AtomicBoolean r2 = r7.f27849i
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L64
            goto L9a
        L64:
            long r2 = r6.f27850j
            long r4 = r7.f27850j
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L9d
            int r0 = r6.f27851k
            int r2 = r7.f27851k
            if (r0 == r2) goto L73
            goto L9a
        L73:
            boolean r0 = r6.l
            boolean r2 = r7.l
            if (r0 == r2) goto L7a
            goto L9a
        L7a:
            java.lang.Integer r0 = r6.f27852m
            java.lang.Integer r2 = r7.f27852m
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L85
            goto L9a
        L85:
            android.content.ComponentName r0 = r6.f27853n
            android.content.ComponentName r2 = r7.f27853n
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L90
            goto L9a
        L90:
            Z2.t0 r6 = r6.f27854o
            Z2.t0 r7 = r7.f27854o
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L9b
        L9a:
            return r1
        L9b:
            r6 = 1
            return r6
        L9d:
            return r1
    }

    public final int hashCode() {
            r5 = this;
            android.content.Context r0 = r5.f27841a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r5.f27842b
            int r0 = I.W.a(r2, r0, r1)
            boolean r2 = r5.f27843c
            int r0 = F9.j.b(r0, r1, r2)
            Z2.z0 r2 = r5.f27844d
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            int r0 = r5.f27845e
            int r0 = I.W.a(r0, r2, r1)
            boolean r2 = r5.f27846f
            int r0 = F9.j.b(r0, r1, r2)
            java.util.concurrent.atomic.AtomicInteger r2 = r5.f27847g
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            Z2.x0 r0 = r5.f27848h
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.util.concurrent.atomic.AtomicBoolean r2 = r5.f27849i
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            long r3 = r5.f27850j
            int r0 = F9.h.b(r2, r1, r3)
            int r2 = r5.f27851k
            int r0 = I.W.a(r2, r0, r1)
            r2 = -1
            int r0 = I.W.a(r2, r0, r1)
            boolean r2 = r5.l
            int r0 = F9.j.b(r0, r1, r2)
            r2 = 0
            java.lang.Integer r3 = r5.f27852m
            if (r3 != 0) goto L5f
            r3 = r2
            goto L63
        L5f:
            int r3 = r3.hashCode()
        L63:
            int r0 = r0 + r3
            int r0 = r0 * r1
            android.content.ComponentName r3 = r5.f27853n
            if (r3 != 0) goto L6a
            goto L6e
        L6a:
            int r2 = r3.hashCode()
        L6e:
            int r0 = r0 + r2
            int r0 = r0 * r1
            Z2.t0 r5 = r5.f27854o
            int r5 = r5.hashCode()
            int r5 = r5 + r0
            return r5
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TranslationContext(context="
            r0.<init>(r1)
            android.content.Context r1 = r3.f27841a
            r0.append(r1)
            java.lang.String r1 = ", appWidgetId="
            r0.append(r1)
            int r1 = r3.f27842b
            r0.append(r1)
            java.lang.String r1 = ", isRtl="
            r0.append(r1)
            boolean r1 = r3.f27843c
            r0.append(r1)
            java.lang.String r1 = ", layoutConfiguration="
            r0.append(r1)
            Z2.z0 r1 = r3.f27844d
            r0.append(r1)
            java.lang.String r1 = ", itemPosition="
            r0.append(r1)
            int r1 = r3.f27845e
            r0.append(r1)
            java.lang.String r1 = ", isLazyCollectionDescendant="
            r0.append(r1)
            boolean r1 = r3.f27846f
            r0.append(r1)
            java.lang.String r1 = ", lastViewId="
            r0.append(r1)
            java.util.concurrent.atomic.AtomicInteger r1 = r3.f27847g
            r0.append(r1)
            java.lang.String r1 = ", parentContext="
            r0.append(r1)
            Z2.x0 r1 = r3.f27848h
            r0.append(r1)
            java.lang.String r1 = ", isBackgroundSpecified="
            r0.append(r1)
            java.util.concurrent.atomic.AtomicBoolean r1 = r3.f27849i
            r0.append(r1)
            java.lang.String r1 = ", layoutSize="
            r0.append(r1)
            long r1 = r3.f27850j
            java.lang.String r1 = O1.h.d(r1)
            r0.append(r1)
            java.lang.String r1 = ", layoutCollectionViewId="
            r0.append(r1)
            int r1 = r3.f27851k
            r0.append(r1)
            java.lang.String r1 = ", layoutCollectionItemId=-1, canUseSelectableGroup="
            r0.append(r1)
            boolean r1 = r3.l
            r0.append(r1)
            java.lang.String r1 = ", actionTargetId="
            r0.append(r1)
            java.lang.Integer r1 = r3.f27852m
            r0.append(r1)
            java.lang.String r1 = ", actionBroadcastReceiver="
            r0.append(r1)
            android.content.ComponentName r1 = r3.f27853n
            r0.append(r1)
            java.lang.String r1 = ", glanceComponents="
            r0.append(r1)
            Z2.t0 r3 = r3.f27854o
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
