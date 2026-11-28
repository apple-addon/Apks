package Ta;

/* JADX INFO: renamed from: Ta.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2376a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Enum f21256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Ta.EnumC2378c f21257b;

    public C2376a(java.lang.Enum r2, Ta.EnumC2378c r3) {
            r1 = this;
            java.lang.String r0 = "status"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f21256a = r2
            r1.f21257b = r3
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1d
        L3:
            boolean r0 = r3 instanceof Ta.C2376a
            if (r0 != 0) goto L8
            goto L1b
        L8:
            Ta.a r3 = (Ta.C2376a) r3
            java.lang.Enum r0 = r3.f21256a
            java.lang.Enum r1 = r2.f21256a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L1b
        L15:
            Ta.c r2 = r2.f21257b
            Ta.c r3 = r3.f21257b
            if (r2 == r3) goto L1d
        L1b:
            r2 = 0
            return r2
        L1d:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r1 = this;
            java.lang.Enum r0 = r1.f21256a
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            int r0 = r0 * 31
            Ta.c r1 = r1.f21257b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationPhase(state="
            r0.<init>(r1)
            java.lang.Enum r1 = r2.f21256a
            r0.append(r1)
            java.lang.String r1 = ", status="
            r0.append(r1)
            Ta.c r2 = r2.f21257b
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
