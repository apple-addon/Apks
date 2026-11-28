package p507z1;

/* JADX INFO: renamed from: z1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p287ni.b
public final class C7025m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f86381a;

    public /* synthetic */ C7025m(int r1) {
            r0 = this;
            r0.<init>()
            r0.f86381a = r1
            return
    }

    public static java.lang.String a(int r2) {
            if (r2 != 0) goto L5
            java.lang.String r2 = "EmojiSupportMatch.Default"
            return r2
        L5:
            r0 = 1
            if (r2 != r0) goto Lb
            java.lang.String r2 = "EmojiSupportMatch.None"
            return r2
        Lb:
            r0 = 2
            if (r2 != r0) goto L11
            java.lang.String r2 = "EmojiSupportMatch.All"
            return r2
        L11:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Invalid(value="
            r0.<init>(r1)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p507z1.C7025m
            if (r0 != 0) goto L5
            goto Ld
        L5:
            z1.m r2 = (p507z1.C7025m) r2
            int r2 = r2.f86381a
            int r1 = r1.f86381a
            if (r1 == r2) goto Lf
        Ld:
            r1 = 0
            return r1
        Lf:
            r1 = 1
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f86381a
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            int r0 = r0.f86381a
            java.lang.String r0 = a(r0)
            return r0
    }
}
