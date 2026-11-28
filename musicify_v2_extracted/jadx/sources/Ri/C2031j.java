package Ri;

import U5.C2449x;
import V0.C2558y;
import kotlin.Unit;
import p503yi.AbstractC6943p;
import p503yi.p0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ri.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2031j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f18397b;

    public /* synthetic */ C2031j(Object obj, int i10) {
        this.f18396a = i10;
        this.f18397b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() throws Exception {
        switch (this.f18396a) {
            case 0:
                C2035n c2035n = (C2035n) this.f18397b;
                if (p232kj.d.f(c2035n) != null) {
                    c2035n.f18414g.f15907a.w.getClass();
                }
                return null;
            case 1:
                ((C2449x) this.f18397b).invoke("mli_start");
                return Unit.f62964a;
            case 2:
                return new C2558y(((C2558y) ((InterfaceC7000t0) this.f18397b).getValue()).f23313a);
            default:
                return p0.d(((AbstractC6943p) this.f18397b).r());
        }
    }
}
