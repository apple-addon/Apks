package Y8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("status")
    private final java.lang.Integer f26805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("title")
    private final java.lang.String f26806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @com.google.gson.annotations.SerializedName("status-message")
    private final java.lang.String f26807c;

    public a() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f26805a = r0
            r1.f26806b = r0
            r1.f26807c = r0
            return
    }

    public final java.lang.Integer a() {
            r0 = this;
            java.lang.Integer r0 = r0.f26805a
            return r0
    }

    public final java.lang.String b() {
            r0 = this;
            java.lang.String r0 = r0.f26807c
            return r0
    }

    public final java.lang.String c() {
            r0 = this;
            java.lang.String r0 = r0.f26806b
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Y8.a
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Y8.a r5 = (Y8.a) r5
            java.lang.Integer r1 = r4.f26805a
            java.lang.Integer r3 = r5.f26805a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f26806b
            java.lang.String r3 = r5.f26806b
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r4 = r4.f26807c
            java.lang.String r5 = r5.f26807c
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.Integer r0 = r3.f26805a
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.f26806b
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.lang.String r3 = r3.f26807c
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r1 = r3.hashCode()
        L23:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.Integer r0 = r4.f26805a
            java.lang.String r1 = r4.f26806b
            java.lang.String r4 = r4.f26807c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "ICloudErrorDetails(status="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = ", title="
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", statusMessage="
            r2.append(r0)
            java.lang.String r0 = ")"
            java.lang.String r4 = J3.B.a(r2, r4, r0)
            return r4
    }
}
