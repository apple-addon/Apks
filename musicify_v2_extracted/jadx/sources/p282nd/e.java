package p282nd;

import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.m;
import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements m, Serializable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p205jd.e f65873h = new p205jd.e(" ");
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f65874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f65875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p205jd.e f65876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f65877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f65878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f65879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f65880g;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f65881a = new a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Serializable {
    }

    public e() {
        this.f65874a = a.f65881a;
        this.f65875b = d.f65869d;
        this.f65877d = true;
        this.f65876c = f65873h;
        this.f65879f = m.f52477u;
        this.f65880g = " : ";
    }

    @Override // com.fasterxml.jackson.core.m
    public final void a(p226kd.b bVar) throws IOException {
        this.f65879f.getClass();
        bVar.G(',');
        this.f65874a.getClass();
        bVar.G(' ');
    }

    @Override // com.fasterxml.jackson.core.m
    public final void b(p226kd.b bVar) throws IOException {
        p205jd.e eVar = this.f65876c;
        if (eVar != null) {
            bVar.S(eVar);
        }
    }

    @Override // com.fasterxml.jackson.core.m
    public final void c(f fVar) throws IOException {
        this.f65875b.a(fVar, this.f65878e);
    }

    @Override // com.fasterxml.jackson.core.m
    public final void d(p226kd.b bVar) throws IOException {
        bVar.G('{');
        this.f65875b.getClass();
        this.f65878e++;
    }

    @Override // com.fasterxml.jackson.core.m
    public final void e(p226kd.b bVar) throws IOException {
        this.f65879f.getClass();
        bVar.G(',');
        this.f65875b.a(bVar, this.f65878e);
    }

    @Override // com.fasterxml.jackson.core.m
    public final void f(p226kd.b bVar, int i10) throws IOException {
        d dVar = this.f65875b;
        dVar.getClass();
        int i11 = this.f65878e - 1;
        this.f65878e = i11;
        if (i10 > 0) {
            dVar.a(bVar, i11);
        } else {
            bVar.G(' ');
        }
        bVar.G('}');
    }

    @Override // com.fasterxml.jackson.core.m
    public final void g(p226kd.b bVar) throws IOException {
        this.f65874a.getClass();
        bVar.G(' ');
    }

    @Override // com.fasterxml.jackson.core.m
    public final void h(p226kd.b bVar, int i10) throws IOException {
        this.f65874a.getClass();
        if (i10 > 0) {
            bVar.G(' ');
        } else {
            bVar.G(' ');
        }
        bVar.G(']');
    }

    @Override // com.fasterxml.jackson.core.m
    public final void i(p226kd.b bVar) throws IOException {
        this.f65874a.getClass();
        bVar.G('[');
    }

    @Override // com.fasterxml.jackson.core.m
    public final void j(p226kd.b bVar) throws IOException {
        if (this.f65877d) {
            bVar.L(this.f65880g);
        } else {
            this.f65879f.getClass();
            bVar.G(':');
        }
    }

    public e(e eVar) {
        p205jd.e eVar2 = eVar.f65876c;
        this.f65874a = a.f65881a;
        this.f65875b = d.f65869d;
        this.f65877d = true;
        this.f65874a = eVar.f65874a;
        this.f65875b = eVar.f65875b;
        this.f65877d = eVar.f65877d;
        this.f65878e = eVar.f65878e;
        this.f65879f = eVar.f65879f;
        this.f65880g = eVar.f65880g;
        this.f65876c = eVar2;
    }
}
