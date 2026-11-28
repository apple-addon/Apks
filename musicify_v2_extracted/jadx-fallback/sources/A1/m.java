package A1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f143c;

    public m(int r1, p429v1.d r2) {
            r0 = this;
            r0.<init>()
            r0.f141a = r1
            r0.f143c = r2
            return
    }

    public m(A1.D r1) {
            r0 = this;
            r0.<init>()
            r0.f143c = r1
            r1 = -1
            r0.f141a = r1
            return
    }

    public float a(boolean r6, boolean r7, boolean r8, int r9) {
            r5 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r5.f143c
            A1.D r2 = (A1.D) r2
            if (r6 == 0) goto L1d
            android.text.Layout r3 = r2.f124f
            int r3 = p378s7.x.d(r3, r9, r6)
            android.text.Layout r4 = r2.f124f
            int r4 = r4.getLineStart(r3)
            int r3 = r2.f(r3)
            if (r9 == r4) goto L1f
            if (r9 != r3) goto L1d
            goto L1f
        L1d:
            r3 = r1
            goto L20
        L1f:
            r3 = r0
        L20:
            int r4 = r9 * 4
            if (r8 == 0) goto L28
            if (r3 == 0) goto L2d
            r0 = r1
            goto L2d
        L28:
            if (r3 == 0) goto L2c
            r0 = 2
            goto L2d
        L2c:
            r0 = 3
        L2d:
            int r4 = r4 + r0
            int r0 = r5.f141a
            if (r0 != r4) goto L35
            float r5 = r5.f142b
            return r5
        L35:
            if (r8 == 0) goto L3c
            float r6 = r2.h(r9, r6)
            goto L40
        L3c:
            float r6 = r2.i(r9, r6)
        L40:
            if (r7 == 0) goto L46
            r5.f141a = r4
            r5.f142b = r6
        L46:
            return r6
    }

    public java.lang.Object b(float r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof p429v1.g
            if (r0 == 0) goto L13
            r0 = r6
            v1.g r0 = (p429v1.g) r0
            int r1 = r0.f77177c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f77177c = r1
            goto L18
        L13:
            v1.g r0 = new v1.g
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f77175a
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f77177c
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p020ai.r.b(r6)
            goto L44
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r6)
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r5)
            r0.f77177c = r3
            java.lang.Object r5 = r4.f143c
            v1.d r5 = (p429v1.d) r5
            java.lang.Object r6 = r5.invoke(r6, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            java.lang.Number r6 = (java.lang.Number) r6
            float r5 = r6.floatValue()
            float r6 = r4.f142b
            float r6 = r6 + r5
            r4.f142b = r6
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
