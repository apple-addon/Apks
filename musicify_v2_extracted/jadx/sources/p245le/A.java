package p245le;

import java.util.Objects;
import p206je.C5155b;
import p227ke.a;
import p283ne.InterfaceC5534i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5155b f64335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B f64336b;

    public A(B b10, C5155b c5155b) {
        this.f64335a = c5155b;
        Objects.requireNonNull(b10);
        this.f64336b = b10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC5534i interfaceC5534i;
        B b10 = this.f64336b;
        C5419y c5419y = (C5419y) b10.f64342f.f64414k.get(b10.f64338b);
        if (c5419y == null) {
            return;
        }
        C5155b c5155b = this.f64335a;
        if (!c5155b.a0()) {
            c5419y.m(c5155b, null);
            return;
        }
        b10.f64341e = true;
        a.f fVar = b10.f64337a;
        if (fVar.g()) {
            if (!b10.f64341e || (interfaceC5534i = b10.f64339c) == null) {
                return;
            }
            fVar.h(interfaceC5534i, b10.f64340d);
            return;
        }
        try {
            fVar.h(null, fVar.i());
        } catch (SecurityException unused) {
            fVar.a("Failed to get service from broker.");
            c5419y.m(new C5155b(10, null, null), null);
        }
    }
}
