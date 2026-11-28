package J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements J0.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F.K<java.lang.Object, java.lang.Object> f7841d;

    public d() {
            r2 = this;
            r2.<init>()
            r0 = 1
            r2.f7838a = r0
            F.K r0 = new F.K
            r1 = 0
            r0.<init>(r1)
            r2.f7841d = r0
            return
    }

    public final void a() {
            r15 = this;
            F.K<java.lang.Object, java.lang.Object> r15 = r15.f7841d
            java.lang.Object[] r0 = r15.f3549c
            long[] r1 = r15.f3547a
            int r2 = r1.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L6b
            r3 = 0
            r4 = r3
        Ld:
            r5 = r1[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L66
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L27:
            if (r9 >= r7) goto L64
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L60
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r0[r10]
            boolean r11 = r10 instanceof F.H
            if (r11 == 0) goto L57
            java.lang.String r11 = "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.retain.impl.SafeMultiValueMap>"
            kotlin.jvm.internal.l.e(r10, r11)
            F.H r10 = (F.H) r10
            java.lang.Object[] r11 = r10.f3526a
            int r10 = r10.f3527b
            r12 = r3
        L47:
            if (r12 >= r10) goto L60
            r13 = r11[r12]
            boolean r14 = r13 instanceof J0.e
            if (r14 == 0) goto L54
            J0.e r13 = (J0.e) r13
            r13.a()
        L54:
            int r12 = r12 + 1
            goto L47
        L57:
            boolean r11 = r10 instanceof J0.e
            if (r11 == 0) goto L60
            J0.e r10 = (J0.e) r10
            r10.a()
        L60:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L27
        L64:
            if (r7 != r8) goto L6b
        L66:
            if (r4 == r2) goto L6b
            int r4 = r4 + 1
            goto Ld
        L6b:
            r15.g()
            return
    }
}
