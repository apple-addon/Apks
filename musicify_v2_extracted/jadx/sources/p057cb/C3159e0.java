package p057cb;

import kotlin.Unit;
import p308oi.a;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: cb.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3159e0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f36973b;

    public /* synthetic */ C3159e0(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f36972a = i10;
        this.f36973b = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f36972a) {
            case 0:
                this.f36973b.setValue(Boolean.TRUE);
                return Unit.f62964a;
            default:
                String str = (String) this.f36973b.getValue();
                return Boolean.valueOf(!(str == null || str.length() == 0));
        }
    }
}
