package Id;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends Id.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f7599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qd.a f7600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Qd.a f7601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f7602d;

    public c(android.content.Context r1, Qd.a r2, Qd.a r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto L2c
            r0.f7599a = r1
            if (r2 == 0) goto L24
            r0.f7600b = r2
            if (r3 == 0) goto L1c
            r0.f7601c = r3
            if (r4 == 0) goto L14
            r0.f7602d = r4
            return
        L14:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null backendName"
            r0.<init>(r1)
            throw r0
        L1c:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null monotonicClock"
            r0.<init>(r1)
            throw r0
        L24:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null wallClock"
            r0.<init>(r1)
            throw r0
        L2c:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null applicationContext"
            r0.<init>(r1)
            throw r0
    }

    @Override // Id.h
    public final android.content.Context a() {
            r0 = this;
            android.content.Context r0 = r0.f7599a
            return r0
    }

    @Override // Id.h
    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f7602d
            return r0
    }

    @Override // Id.h
    public final Qd.a c() {
            r0 = this;
            Qd.a r0 = r0.f7601c
            return r0
    }

    @Override // Id.h
    public final Qd.a d() {
            r0 = this;
            Qd.a r0 = r0.f7600b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L39
        L3:
            boolean r0 = r3 instanceof Id.h
            if (r0 == 0) goto L3b
            Id.h r3 = (Id.h) r3
            android.content.Context r0 = r3.a()
            android.content.Context r1 = r2.f7599a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L3b
            Qd.a r0 = r2.f7600b
            Qd.a r1 = r3.d()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3b
            Qd.a r0 = r2.f7601c
            Qd.a r1 = r3.c()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L3b
            java.lang.String r2 = r2.f7602d
            java.lang.String r3 = r3.b()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L3b
        L39:
            r2 = 1
            return r2
        L3b:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            android.content.Context r0 = r3.f7599a
            int r0 = r0.hashCode()
            r1 = 1000003(0xf4243, float:1.401303E-39)
            r0 = r0 ^ r1
            int r0 = r0 * r1
            Qd.a r2 = r3.f7600b
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            Qd.a r2 = r3.f7601c
            int r2 = r2.hashCode()
            r0 = r0 ^ r2
            int r0 = r0 * r1
            java.lang.String r3 = r3.f7602d
            int r3 = r3.hashCode()
            r3 = r3 ^ r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CreationContext{applicationContext="
            r0.<init>(r1)
            android.content.Context r1 = r2.f7599a
            r0.append(r1)
            java.lang.String r1 = ", wallClock="
            r0.append(r1)
            Qd.a r1 = r2.f7600b
            r0.append(r1)
            java.lang.String r1 = ", monotonicClock="
            r0.append(r1)
            Qd.a r1 = r2.f7601c
            r0.append(r1)
            java.lang.String r1 = ", backendName="
            r0.append(r1)
            java.lang.String r2 = r2.f7602d
            java.lang.String r1 = "}"
            java.lang.String r2 = J3.B.a(r0, r2, r1)
            return r2
    }
}
