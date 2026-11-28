package Ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T> extends Ed.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Integer f3360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f3361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ed.e f3362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ed.b f3363d;

    public a(java.lang.Integer r1, java.lang.Object r2, Ed.e r3, Ed.b r4) {
            r0 = this;
            r0.<init>()
            r0.f3360a = r1
            if (r2 == 0) goto L18
            r0.f3361b = r2
            if (r3 == 0) goto L10
            r0.f3362c = r3
            r0.f3363d = r4
            return
        L10:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null priority"
            r0.<init>(r1)
            throw r0
        L18:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null payload"
            r0.<init>(r1)
            throw r0
    }

    @Override // Ed.d
    public final java.lang.Integer a() {
            r0 = this;
            java.lang.Integer r0 = r0.f3360a
            return r0
    }

    @Override // Ed.d
    public final T b() {
            r0 = this;
            T r0 = r0.f3361b
            return r0
    }

    @Override // Ed.d
    public final Ed.e c() {
            r0 = this;
            Ed.e r0 = r0.f3362c
            return r0
    }

    @Override // Ed.d
    public final Ed.f d() {
            r0 = this;
            Ed.b r0 = r0.f3363d
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L4b
        L3:
            boolean r0 = r3 instanceof Ed.d
            if (r0 == 0) goto L4d
            Ed.d r3 = (Ed.d) r3
            java.lang.Integer r0 = r2.f3360a
            if (r0 != 0) goto L14
            java.lang.Integer r0 = r3.a()
            if (r0 != 0) goto L4d
            goto L1e
        L14:
            java.lang.Integer r1 = r3.a()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L4d
        L1e:
            java.lang.Object r0 = r3.b()
            T r1 = r2.f3361b
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L4d
            Ed.e r0 = r2.f3362c
            Ed.e r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L4d
            Ed.b r2 = r2.f3363d
            if (r2 != 0) goto L41
            Ed.f r2 = r3.d()
            if (r2 != 0) goto L4d
            goto L4b
        L41:
            Ed.f r3 = r3.d()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L4d
        L4b:
            r2 = 1
            return r2
        L4d:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            java.lang.Integer r1 = r4.f3360a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 1000003(0xf4243, float:1.401303E-39)
            r1 = r1 ^ r2
            int r1 = r1 * r2
            T r3 = r4.f3361b
            int r3 = r3.hashCode()
            r1 = r1 ^ r3
            int r1 = r1 * r2
            Ed.e r3 = r4.f3362c
            int r3 = r3.hashCode()
            r1 = r1 ^ r3
            int r1 = r1 * r2
            Ed.b r4 = r4.f3363d
            if (r4 != 0) goto L25
            goto L29
        L25:
            int r0 = r4.hashCode()
        L29:
            r4 = r1 ^ r0
            int r4 = r4 * r2
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Event{code="
            r0.<init>(r1)
            java.lang.Integer r1 = r2.f3360a
            r0.append(r1)
            java.lang.String r1 = ", payload="
            r0.append(r1)
            T r1 = r2.f3361b
            r0.append(r1)
            java.lang.String r1 = ", priority="
            r0.append(r1)
            Ed.e r1 = r2.f3362c
            r0.append(r1)
            java.lang.String r1 = ", productData="
            r0.append(r1)
            Ed.b r2 = r2.f3363d
            r0.append(r2)
            java.lang.String r2 = ", eventContext=null}"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
