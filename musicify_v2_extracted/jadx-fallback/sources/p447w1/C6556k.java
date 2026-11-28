package p447w1;

/* JADX INFO: renamed from: w1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6556k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p447w1.C6556k f80141d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f80142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p425ui.a f80143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f80144c;

    /* JADX INFO: renamed from: w1.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            w1.k r0 = new w1.k
            ui.a r1 = new ui.a
            r2 = 0
            r1.<init>(r2, r2)
            r3 = 0
            r0.<init>(r2, r1, r3)
            p447w1.C6556k.f80141d = r0
            return
    }

    public C6556k(float r1, p425ui.a r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f80142a = r1
            r0.f80143b = r2
            r0.f80144c = r3
            boolean r0 = java.lang.Float.isNaN(r1)
            if (r0 != 0) goto L10
            return
        L10:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "current must not be NaN"
            r0.<init>(r1)
            throw r0
    }

    public final p425ui.b<java.lang.Float> a() {
            r0 = this;
            ui.a r0 = r0.f80143b
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L24
        L3:
            boolean r0 = r3 instanceof p447w1.C6556k
            if (r0 != 0) goto L8
            goto L26
        L8:
            w1.k r3 = (p447w1.C6556k) r3
            float r0 = r3.f80142a
            float r1 = r2.f80142a
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L26
            ui.a r0 = r2.f80143b
            ui.a r1 = r3.f80143b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L1d
            goto L26
        L1d:
            int r2 = r2.f80144c
            int r3 = r3.f80144c
            if (r2 == r3) goto L24
            goto L26
        L24:
            r2 = 1
            return r2
        L26:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r2 = this;
            float r0 = r2.f80142a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            ui.a r1 = r2.f80143b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r2 = r2.f80144c
            int r1 = r1 + r2
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ProgressBarRangeInfo(current="
            r0.<init>(r1)
            float r1 = r2.f80142a
            r0.append(r1)
            java.lang.String r1 = ", range="
            r0.append(r1)
            ui.a r1 = r2.f80143b
            r0.append(r1)
            java.lang.String r1 = ", steps="
            r0.append(r1)
            int r2 = r2.f80144c
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
