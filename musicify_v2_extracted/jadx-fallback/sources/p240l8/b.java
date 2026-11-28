package p240l8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f63436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f63437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Integer f63438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.Map<java.lang.String, java.lang.String> f63439d;

    public b() {
            r3 = this;
            bi.y r0 = p042bi.y.f36259a
            r1 = 0
            r2 = 2132019371(0x7f1408ab, float:1.9677075E38)
            r3.<init>(r1, r2, r1, r0)
            return
    }

    public b(java.lang.String r2, int r3, java.lang.Integer r4, java.util.Map<java.lang.String, java.lang.String> r5) {
            r1 = this;
            java.lang.String r0 = "concernIdsAndLabels"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.f63436a = r2
            r1.f63437b = r3
            r1.f63438c = r4
            r1.f63439d = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p240l8.b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            l8.b r5 = (p240l8.b) r5
            java.lang.String r1 = r5.f63436a
            java.lang.String r3 = r4.f63436a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f63437b
            int r3 = r5.f63437b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            java.lang.Integer r1 = r4.f63438c
            java.lang.Integer r3 = r5.f63438c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            java.util.Map<java.lang.String, java.lang.String> r4 = r4.f63439d
            java.util.Map<java.lang.String, java.lang.String> r5 = r5.f63439d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L34
            return r2
        L34:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            java.lang.String r1 = r4.f63436a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 31
            int r1 = r1 * r2
            int r3 = r4.f63437b
            int r1 = I.W.a(r3, r1, r2)
            java.lang.Integer r3 = r4.f63438c
            if (r3 != 0) goto L19
            goto L1d
        L19:
            int r0 = r3.hashCode()
        L1d:
            int r1 = r1 + r0
            int r1 = r1 * r2
            java.util.Map<java.lang.String, java.lang.String> r4 = r4.f63439d
            int r4 = r4.hashCode()
            int r4 = r4 + r1
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ReportConcernBagResponse(reportConcernURL="
            r0.<init>(r1)
            java.lang.String r1 = r2.f63436a
            r0.append(r1)
            java.lang.String r1 = ", concernActionTitleResId="
            r0.append(r1)
            int r1 = r2.f63437b
            r0.append(r1)
            java.lang.String r1 = ", commentHintResId="
            r0.append(r1)
            java.lang.Integer r1 = r2.f63438c
            r0.append(r1)
            java.lang.String r1 = ", concernIdsAndLabels="
            r0.append(r1)
            java.util.Map<java.lang.String, java.lang.String> r2 = r2.f63439d
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
