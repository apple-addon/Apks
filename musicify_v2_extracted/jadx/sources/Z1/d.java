package Z1;

import java.util.ArrayList;
import java.util.Collections;
import p048c2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class d extends a implements a2.e {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final f f27592k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final f.d f27593l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final ArrayList<Object> f27594m0;

    public d(f fVar, f.d dVar) {
        super(fVar);
        this.f27594m0 = new ArrayList<>();
        this.f27592k0 = fVar;
        this.f27593l0 = dVar;
    }

    @Override // Z1.a, Z1.e
    public final p048c2.e b() {
        return s();
    }

    public final void q(Object... objArr) {
        Collections.addAll(this.f27594m0, objArr);
    }

    public final void r() {
        super.apply();
    }

    public j s() {
        return null;
    }

    @Override // Z1.a, Z1.e
    public void apply() {
    }
}
