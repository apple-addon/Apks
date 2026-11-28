package p183ib;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f59761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f59762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f59763c;

    public c(java.lang.String r1, java.util.ArrayList r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.f59761a = r1
            r0.f59762b = r3
            r0.f59763c = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L2c
        L3:
            boolean r0 = r3 instanceof p183ib.c
            if (r0 != 0) goto L8
            goto L2a
        L8:
            ib.c r3 = (p183ib.c) r3
            java.lang.String r0 = r3.f59761a
            java.lang.String r1 = r2.f59761a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L2a
        L15:
            java.lang.String r0 = r2.f59762b
            java.lang.String r1 = r3.f59762b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L2a
        L20:
            java.util.ArrayList r2 = r2.f59763c
            java.util.ArrayList r3 = r3.f59763c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L2c
        L2a:
            r2 = 0
            return r2
        L2c:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.String r1 = r3.f59761a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            java.lang.String r2 = r3.f59762b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.util.ArrayList r3 = r3.f59763c
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r0 = r3.hashCode()
        L23:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CreditSection(header="
            r0.<init>(r1)
            java.lang.String r1 = r2.f59761a
            r0.append(r1)
            java.lang.String r1 = ", footer="
            r0.append(r1)
            java.lang.String r1 = r2.f59762b
            r0.append(r1)
            java.lang.String r1 = ", creditItems="
            r0.append(r1)
            java.util.ArrayList r2 = r2.f59763c
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
