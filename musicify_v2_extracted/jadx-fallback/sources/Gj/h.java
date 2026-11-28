package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f5553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p425ui.f f5554b;

    public h(java.lang.String r1, p425ui.f r2) {
            r0 = this;
            r0.<init>()
            r0.f5553a = r1
            r0.f5554b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Gj.h
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Gj.h r5 = (Gj.h) r5
            java.lang.String r1 = r5.f5553a
            java.lang.String r3 = r4.f5553a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            ui.f r4 = r4.f5554b
            ui.f r5 = r5.f5554b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.f5553a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            ui.f r1 = r1.f5554b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MatchGroup(value="
            r0.<init>(r1)
            java.lang.String r1 = r2.f5553a
            r0.append(r1)
            java.lang.String r1 = ", range="
            r0.append(r1)
            ui.f r2 = r2.f5554b
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
