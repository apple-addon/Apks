package X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public E f25524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC2705g f25525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f25526d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f25523a = s.a.f25535a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25527e = 1;

    @Override // X2.k
    public final s a() {
        return this.f25523a;
    }

    @Override // X2.k
    public final k b() {
        n nVar = new n();
        nVar.f25523a = this.f25523a;
        nVar.f25524b = this.f25524b;
        nVar.f25525c = this.f25525c;
        nVar.f25526d = this.f25526d;
        nVar.f25527e = this.f25527e;
        return nVar;
    }

    @Override // X2.k
    public final void c(s sVar) {
        this.f25523a = sVar;
    }

    public final String toString() {
        return "EmittableImage(modifier=" + this.f25523a + ", provider=" + this.f25524b + ", colorFilterParams=" + this.f25525c + ", alpha=" + this.f25526d + ", contentScale=" + ((Object) p135g3.m.a(this.f25527e)) + ')';
    }
}
