package Sa;

/* JADX INFO: renamed from: Sa.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2149x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Sa.EnumC2148w f19320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f19321b;

    public C2149x(Sa.EnumC2148w r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f19320a = r1
            r0.f19321b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Sa.C2149x
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Sa.x r5 = (Sa.C2149x) r5
            Sa.w r1 = r5.f19320a
            Sa.w r3 = r4.f19320a
            if (r3 == r1) goto L13
            return r2
        L13:
            java.lang.String r4 = r4.f19321b
            java.lang.String r5 = r5.f19321b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L1e
            return r2
        L1e:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            Sa.w r0 = r1.f19320a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r1.f19321b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InternalDebugSelectionState(selection="
            r0.<init>(r1)
            Sa.w r1 = r2.f19320a
            r0.append(r1)
            java.lang.String r1 = ", selected="
            r0.append(r1)
            java.lang.String r2 = r2.f19321b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
