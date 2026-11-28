package V;

import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: V.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2527s implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f23159b;

    public /* synthetic */ C2527s(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f23158a = i10;
        this.f23159b = interfaceC7000t0;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f23158a) {
            case 0:
                return new C2522m((p308oi.l) this.f23159b.getValue());
            default:
                this.f23159b.setValue(Boolean.FALSE);
                return Unit.f62964a;
        }
    }
}
