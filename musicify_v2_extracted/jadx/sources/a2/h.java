package a2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements e, Z1.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z1.f f28733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f28734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p048c2.h f28735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28736d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28737e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f28738f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f28739g;

    public h(Z1.f fVar) {
        this.f28733a = fVar;
    }

    @Override // Z1.e
    public final void a(p048c2.e eVar) {
        if (eVar instanceof p048c2.h) {
            this.f28735c = (p048c2.h) eVar;
        } else {
            this.f28735c = null;
        }
    }

    @Override // a2.e, Z1.e
    public final void apply() {
        this.f28735c.a0(this.f28734b);
        int i10 = this.f28736d;
        if (i10 != -1) {
            p048c2.h hVar = this.f28735c;
            if (i10 <= -1) {
                hVar.getClass();
                return;
            }
            hVar.f36537v0 = -1.0f;
            hVar.f36538w0 = i10;
            hVar.f36539x0 = -1;
            return;
        }
        int i11 = this.f28737e;
        if (i11 != -1) {
            p048c2.h hVar2 = this.f28735c;
            if (i11 <= -1) {
                hVar2.getClass();
                return;
            }
            hVar2.f36537v0 = -1.0f;
            hVar2.f36538w0 = -1;
            hVar2.f36539x0 = i11;
            return;
        }
        p048c2.h hVar3 = this.f28735c;
        float f10 = this.f28738f;
        if (f10 <= -1.0f) {
            hVar3.getClass();
            return;
        }
        hVar3.f36537v0 = f10;
        hVar3.f36538w0 = -1;
        hVar3.f36539x0 = -1;
    }

    @Override // Z1.e
    public final p048c2.e b() {
        if (this.f28735c == null) {
            this.f28735c = new p048c2.h();
        }
        return this.f28735c;
    }

    @Override // Z1.e
    public final e c() {
        return null;
    }

    @Override // Z1.e
    public final Object getKey() {
        return this.f28739g;
    }
}
