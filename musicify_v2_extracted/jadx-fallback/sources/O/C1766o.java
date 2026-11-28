package O;

/* JADX INFO: renamed from: O.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1766o implements O.InterfaceC1739b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.Object f14141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object f14142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f14143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O.C1768p<java.lang.Object> f14144d;

    public C1766o(O.C1768p<java.lang.Object> r1) {
            r0 = this;
            r0.<init>()
            r0.f14144d = r1
            r1 = 2143289344(0x7fc00000, float:NaN)
            r0.f14143c = r1
            return
    }

    @Override // O.InterfaceC1739b
    public final void a(float r7, float r8) {
            r6 = this;
            O.p<java.lang.Object> r0 = r6.f14144d
            z0.z0 r1 = r0.f14169j
            float r1 = r1.a()
            z0.z0 r2 = r0.f14169j
            r2.o(r7)
            z0.z0 r3 = r0.f14170k
            r3.o(r8)
            boolean r8 = java.lang.Float.isNaN(r1)
            if (r8 == 0) goto L1a
            goto Lec
        L1a:
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            r8 = 0
            r1 = 1
            if (r7 < 0) goto L22
            r7 = r1
            goto L23
        L22:
            r7 = r8
        L23:
            O.Y r3 = r0.c()
            z0.C0 r4 = r0.f14166g
            java.lang.Object r5 = r4.getValue()
            float r3 = r3.c(r5)
            float r5 = r2.a()
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 != 0) goto L67
            float r8 = r2.a()
            if (r7 == 0) goto L42
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L44
        L42:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
        L44:
            float r8 = r8 + r1
            O.Y r1 = r0.c()
            java.lang.Object r8 = r1.a(r8, r7)
            if (r8 != 0) goto L53
            java.lang.Object r8 = r4.getValue()
        L53:
            if (r7 == 0) goto L5e
            java.lang.Object r1 = r4.getValue()
            r6.f14141a = r1
            r6.f14142b = r8
            goto L8f
        L5e:
            r6.f14141a = r8
            java.lang.Object r8 = r4.getValue()
            r6.f14142b = r8
            goto L8f
        L67:
            O.Y r3 = r0.c()
            float r5 = r2.a()
            java.lang.Object r8 = r3.a(r5, r8)
            if (r8 != 0) goto L79
            java.lang.Object r8 = r4.getValue()
        L79:
            O.Y r3 = r0.c()
            float r5 = r2.a()
            java.lang.Object r1 = r3.a(r5, r1)
            if (r1 != 0) goto L8b
            java.lang.Object r1 = r4.getValue()
        L8b:
            r6.f14141a = r8
            r6.f14142b = r1
        L8f:
            O.Y r8 = r0.c()
            java.lang.Object r1 = r6.f14141a
            kotlin.jvm.internal.l.d(r1)
            float r8 = r8.c(r1)
            O.Y r1 = r0.c()
            java.lang.Object r3 = r6.f14142b
            kotlin.jvm.internal.l.d(r3)
            float r1 = r1.c(r3)
            float r8 = r8 - r1
            float r8 = java.lang.Math.abs(r8)
            r6.f14143c = r8
            float r8 = r2.a()
            O.Y r1 = r0.c()
            java.lang.Object r2 = r4.getValue()
            float r1 = r1.c(r2)
            float r8 = r8 - r1
            float r8 = java.lang.Math.abs(r8)
            float r1 = r6.f14143c
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r8 < 0) goto Lec
            if (r7 == 0) goto Ld3
            java.lang.Object r6 = r6.f14142b
            goto Ld5
        Ld3:
            java.lang.Object r6 = r6.f14141a
        Ld5:
            if (r6 != 0) goto Ldb
            java.lang.Object r6 = r4.getValue()
        Ldb:
            oi.l<? super T, java.lang.Boolean> r7 = r0.f14160a
            java.lang.Object r7 = r7.invoke(r6)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto Lec
            r4.setValue(r6)
        Lec:
            return
    }
}
