package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E1<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p446w0.N4 f78096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H0.h f78097b;

    public E1(p446w0.N4 r1, H0.h r2) {
            r0 = this;
            r0.<init>()
            r0.f78096a = r1
            r0.f78097b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L21
        L3:
            boolean r0 = r3 instanceof p446w0.E1
            if (r0 != 0) goto L8
            goto L1f
        L8:
            w0.E1 r3 = (p446w0.E1) r3
            w0.N4 r0 = r3.f78096a
            w0.N4 r1 = r2.f78096a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L1f
        L15:
            H0.h r2 = r2.f78097b
            H0.h r3 = r3.f78097b
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L21
        L1f:
            r2 = 0
            return r2
        L21:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r1 = this;
            w0.N4 r0 = r1.f78096a
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            int r0 = r0 * 31
            H0.h r1 = r1.f78097b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FadeInFadeOutAnimationItem(key="
            r0.<init>(r1)
            w0.N4 r1 = r2.f78096a
            r0.append(r1)
            java.lang.String r1 = ", transition="
            r0.append(r1)
            H0.h r2 = r2.f78097b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
