package Fg;

import java.io.File;
import p501yg.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements p385sg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f4427a;

    public e(d dVar) {
        this.f4427a = dVar;
    }

    @Override // p385sg.e
    public final File a() {
        return this.f4427a.f4417e;
    }

    @Override // p385sg.e
    public final F.a b() {
        d.b bVar = this.f4427a.f4413a;
        if (bVar != null) {
            return bVar.f4426b;
        }
        return null;
    }

    @Override // p385sg.e
    public final File c() {
        return this.f4427a.f4413a.f4425a;
    }

    @Override // p385sg.e
    public final File d() {
        return this.f4427a.f4414b;
    }

    @Override // p385sg.e
    public final File e() {
        return this.f4427a.f4416d;
    }

    @Override // p385sg.e
    public final File f() {
        return this.f4427a.f4418f;
    }

    @Override // p385sg.e
    public final File g() {
        return this.f4427a.f4415c;
    }
}
