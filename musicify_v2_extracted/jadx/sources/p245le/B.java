package p245le;

import java.util.Objects;
import java.util.Set;
import p206je.C5155b;
import p227ke.a;
import p283ne.AbstractC5527b;
import p283ne.InterfaceC5534i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B implements AbstractC5527b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a.f f64337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5396a f64338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC5534i f64339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Set f64340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f64341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C5400e f64342f;

    public B(C5400e c5400e, a.f fVar, C5396a c5396a) {
        Objects.requireNonNull(c5400e);
        this.f64342f = c5400e;
        this.f64339c = null;
        this.f64340d = null;
        this.f64341e = false;
        this.f64337a = fVar;
        this.f64338b = c5396a;
    }

    @Override // p283ne.AbstractC5527b.c
    public final void a(C5155b c5155b) {
        this.f64342f.f64403H.post(new A(this, c5155b));
    }

    public final void b(C5155b c5155b) {
        C5419y c5419y = (C5419y) this.f64342f.f64414k.get(this.f64338b);
        if (c5419y != null) {
            c5419y.l(c5155b);
        }
    }
}
