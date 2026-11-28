package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s1<V extends I.AbstractC1262s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V f6856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.B f6857b;

    public s1() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public s1(I.AbstractC1262s r1, I.B r2) {
            r0 = this;
            r0.<init>()
            r0.f6856a = r1
            r0.f6857b = r2
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof I.s1
            if (r1 != 0) goto L9
            goto L20
        L9:
            I.s1 r4 = (I.s1) r4
            V extends I.s r1 = r4.f6856a
            V extends I.s r2 = r3.f6856a
            boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
            if (r1 != 0) goto L16
            goto L20
        L16:
            I.B r3 = r3.f6857b
            I.B r4 = r4.f6857b
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L22
        L20:
            r3 = 0
            return r3
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            V extends I.s r0 = r1.f6856a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            I.B r1 = r1.f6857b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            r0 = 0
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "VectorizedKeyframeSpecElementInfo(vectorValue="
            r0.<init>(r1)
            V extends I.s r1 = r2.f6856a
            r0.append(r1)
            java.lang.String r1 = ", easing="
            r0.append(r1)
            I.B r2 = r2.f6857b
            r0.append(r2)
            java.lang.String r2 = ", arcMode=ArcMode(value=0))"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
