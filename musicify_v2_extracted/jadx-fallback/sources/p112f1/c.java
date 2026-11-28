package p112f1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f57476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f57477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f57478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f57479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f57480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f57481f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f57482g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f57483h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f57484i;

    public c(long r1, long r3, long r5, boolean r7, float r8, long r9, long r11, boolean r13) {
            r0 = this;
            r0.<init>()
            r0.f57476a = r1
            r0.f57477b = r3
            r0.f57478c = r5
            r0.f57479d = r7
            r0.f57480e = r8
            r0.f57481f = r9
            r0.f57482g = r11
            r0.f57483h = r13
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IndirectPointerInputChange(id="
            r0.<init>(r1)
            long r1 = r3.f57476a
            java.lang.String r1 = p173i1.w.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", uptimeMillis="
            r0.append(r1)
            long r1 = r3.f57477b
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            long r1 = r3.f57478c
            java.lang.String r1 = U0.c.h(r1)
            r0.append(r1)
            java.lang.String r1 = ", pressed="
            r0.append(r1)
            boolean r1 = r3.f57479d
            r0.append(r1)
            java.lang.String r1 = ", pressure="
            r0.append(r1)
            float r1 = r3.f57480e
            r0.append(r1)
            java.lang.String r1 = ", previousUptimeMillis="
            r0.append(r1)
            long r1 = r3.f57481f
            r0.append(r1)
            java.lang.String r1 = ", previousPosition="
            r0.append(r1)
            long r1 = r3.f57482g
            java.lang.String r1 = U0.c.h(r1)
            r0.append(r1)
            java.lang.String r1 = ", previousPressed="
            r0.append(r1)
            boolean r1 = r3.f57483h
            r0.append(r1)
            java.lang.String r1 = ", isConsumed="
            r0.append(r1)
            boolean r3 = r3.f57484i
            r1 = 41
            java.lang.String r3 = I8.a.a(r0, r3, r1)
            return r3
    }
}
