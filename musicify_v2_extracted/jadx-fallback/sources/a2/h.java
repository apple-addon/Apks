package a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements a2.e, Z1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z1.f f28733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p048c2.h f28735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f28738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.String f28739g;

    public h(Z1.f r2) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f28736d = r0
            r1.f28737e = r0
            r0 = 0
            r1.f28738f = r0
            r1.f28733a = r2
            return
    }

    @Override // Z1.e
    public final void a(p048c2.e r2) {
            r1 = this;
            boolean r0 = r2 instanceof p048c2.h
            if (r0 == 0) goto L9
            c2.h r2 = (p048c2.h) r2
            r1.f28735c = r2
            return
        L9:
            r2 = 0
            r1.f28735c = r2
            return
    }

    @Override // a2.e, Z1.e
    public final void apply() {
            r3 = this;
            c2.h r0 = r3.f28735c
            int r1 = r3.f28734b
            r0.a0(r1)
            int r0 = r3.f28736d
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2 = -1
            if (r0 == r2) goto L1d
            c2.h r3 = r3.f28735c
            if (r0 <= r2) goto L19
            r3.f36537v0 = r1
            r3.f36538w0 = r0
            r3.f36539x0 = r2
            return
        L19:
            r3.getClass()
            return
        L1d:
            int r0 = r3.f28737e
            if (r0 == r2) goto L30
            c2.h r3 = r3.f28735c
            if (r0 <= r2) goto L2c
            r3.f36537v0 = r1
            r3.f36538w0 = r2
            r3.f36539x0 = r0
            return
        L2c:
            r3.getClass()
            return
        L30:
            c2.h r0 = r3.f28735c
            float r3 = r3.f28738f
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 <= 0) goto L3f
            r0.f36537v0 = r3
            r0.f36538w0 = r2
            r0.f36539x0 = r2
            return
        L3f:
            r0.getClass()
            return
    }

    @Override // Z1.e
    public final p048c2.e b() {
            r1 = this;
            c2.h r0 = r1.f28735c
            if (r0 != 0) goto Lb
            c2.h r0 = new c2.h
            r0.<init>()
            r1.f28735c = r0
        Lb:
            c2.h r1 = r1.f28735c
            return r1
    }

    @Override // Z1.e
    public final a2.e c() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Z1.e
    public final java.lang.Object getKey() {
            r0 = this;
            java.lang.String r0 = r0.f28739g
            return r0
    }
}
