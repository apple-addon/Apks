package a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends Z1.d {

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public float f28686n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    @java.lang.Deprecated
    public final java.util.HashMap<java.lang.String, java.lang.Float> f28687o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @java.lang.Deprecated
    public final java.util.HashMap<java.lang.String, java.lang.Float> f28688p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    @java.lang.Deprecated
    public final java.util.HashMap<java.lang.String, java.lang.Float> f28689q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public java.util.HashMap<java.lang.String, java.lang.Float> f28690r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public java.util.HashMap<java.lang.String, java.lang.Float> f28691s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public Z1.f.a f28692t0;

    public d(Z1.f r1, Z1.f.d r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 1056964608(0x3f000000, float:0.5)
            r0.f28686n0 = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f28687o0 = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f28688p0 = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f28689q0 = r1
            Z1.f$a r1 = Z1.f.a.SPREAD
            r0.f28692t0 = r1
            return
    }

    public final float t(java.lang.String r2) {
            r1 = this;
            java.util.HashMap<java.lang.String, java.lang.Float> r0 = r1.f28691s0
            if (r0 == 0) goto L17
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L17
            java.util.HashMap<java.lang.String, java.lang.Float> r1 = r1.f28691s0
            java.lang.Object r1 = r1.get(r2)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            return r1
        L17:
            r1 = 0
            return r1
    }

    public final float u(java.lang.String r2) {
            r1 = this;
            java.util.HashMap<java.lang.String, java.lang.Float> r1 = r1.f28689q0
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L13
            java.lang.Object r1 = r1.get(r2)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final float v(java.lang.String r2) {
            r1 = this;
            java.util.HashMap<java.lang.String, java.lang.Float> r0 = r1.f28690r0
            if (r0 == 0) goto L17
            boolean r0 = r0.containsKey(r2)
            if (r0 == 0) goto L17
            java.util.HashMap<java.lang.String, java.lang.Float> r1 = r1.f28690r0
            java.lang.Object r1 = r1.get(r2)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            return r1
        L17:
            r1 = 0
            return r1
    }

    public final float w(java.lang.String r2) {
            r1 = this;
            java.util.HashMap<java.lang.String, java.lang.Float> r1 = r1.f28688p0
            boolean r0 = r1.containsKey(r2)
            if (r0 == 0) goto L13
            java.lang.Object r1 = r1.get(r2)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            return r1
        L13:
            r1 = 0
            return r1
    }
}
