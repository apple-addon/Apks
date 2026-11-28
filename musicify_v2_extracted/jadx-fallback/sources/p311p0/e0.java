package p311p0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.CharSequence f67593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f67594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.view.textclassifier.TextClassification f67595c;

    public e0(java.lang.CharSequence r1, long r2, android.view.textclassifier.TextClassification r4) {
            r0 = this;
            r0.<init>()
            r0.f67593a = r1
            r0.f67594b = r2
            r0.f67595c = r4
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof p311p0.e0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            p0.e0 r8 = (p311p0.e0) r8
            java.lang.CharSequence r1 = r8.f67593a
            java.lang.CharSequence r3 = r7.f67593a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.f67594b
            long r5 = r8.f67594b
            boolean r1 = p507z1.W.c(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            android.view.textclassifier.TextClassification r7 = r7.f67595c
            android.view.textclassifier.TextClassification r8 = r8.f67595c
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            java.lang.CharSequence r0 = r4.f67593a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = p507z1.W.f86328c
            long r2 = r4.f67594b
            int r0 = F9.h.b(r0, r1, r2)
            android.view.textclassifier.TextClassification r4 = r4.f67595c
            int r4 = r4.hashCode()
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextClassificationResult(text="
            r0.<init>(r1)
            java.lang.CharSequence r1 = r3.f67593a
            r0.append(r1)
            java.lang.String r1 = ", selection="
            r0.append(r1)
            long r1 = r3.f67594b
            java.lang.String r1 = p507z1.W.i(r1)
            r0.append(r1)
            java.lang.String r1 = ", textClassification="
            r0.append(r1)
            android.view.textclassifier.TextClassification r3 = r3.f67595c
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
