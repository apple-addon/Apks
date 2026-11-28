package p397t7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f76155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f76156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f76157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f76158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.a<kotlin.Unit> f76159e;

    public i() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public i(java.lang.String r2, float r3, boolean r4, p308oi.a r5, p308oi.a r6) {
            r1 = this;
            java.lang.String r0 = "onRevealed"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "onGaveUp"
            kotlin.jvm.internal.l.g(r6, r0)
            r1.<init>()
            r1.f76155a = r2
            r1.f76156b = r3
            r1.f76157c = r4
            r1.f76158d = r5
            r1.f76159e = r6
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L3e
        L3:
            boolean r0 = r3 instanceof p397t7.i
            if (r0 != 0) goto L8
            goto L3c
        L8:
            t7.i r3 = (p397t7.i) r3
            java.lang.String r0 = r3.f76155a
            java.lang.String r1 = r2.f76155a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L3c
        L15:
            float r0 = r2.f76156b
            float r1 = r3.f76156b
            boolean r0 = O1.f.e(r0, r1)
            if (r0 != 0) goto L20
            goto L3c
        L20:
            boolean r0 = r2.f76157c
            boolean r1 = r3.f76157c
            if (r0 == r1) goto L27
            goto L3c
        L27:
            oi.a<kotlin.Unit> r0 = r2.f76158d
            oi.a<kotlin.Unit> r1 = r3.f76158d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L32
            goto L3c
        L32:
            oi.a<kotlin.Unit> r2 = r2.f76159e
            oi.a<kotlin.Unit> r3 = r3.f76159e
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L3e
        L3c:
            r2 = 0
            return r2
        L3e:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f76155a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f76156b
            int r0 = F9.g.b(r2, r0, r1)
            boolean r2 = r3.f76157c
            int r0 = F9.j.b(r0, r1, r2)
            oi.a<kotlin.Unit> r2 = r3.f76158d
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            oi.a<kotlin.Unit> r3 = r3.f76159e
            int r3 = r3.hashCode()
            int r3 = r3 + r2
            return r3
    }

    public final java.lang.String toString() {
            r5 = this;
            float r0 = r5.f76156b
            java.lang.String r0 = O1.f.g(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "RowRevealRequest(rowKey="
            r1.<init>(r2)
            java.lang.String r2 = r5.f76155a
            java.lang.String r3 = ", scrollOffset="
            java.lang.String r4 = ", isPageSettled="
            G4.A.c(r1, r2, r3, r0, r4)
            boolean r0 = r5.f76157c
            r1.append(r0)
            java.lang.String r0 = ", onRevealed="
            r1.append(r0)
            oi.a<kotlin.Unit> r0 = r5.f76158d
            r1.append(r0)
            java.lang.String r0 = ", onGaveUp="
            r1.append(r0)
            oi.a<kotlin.Unit> r5 = r5.f76159e
            r1.append(r5)
            java.lang.String r5 = ")"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            return r5
    }
}
