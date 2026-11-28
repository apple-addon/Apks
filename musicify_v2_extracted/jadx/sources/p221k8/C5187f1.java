package p221k8;

import kotlin.Unit;
import p308oi.a;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: k8.f1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5187f1 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f62362b;

    public /* synthetic */ C5187f1(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f62361a = i10;
        this.f62362b = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f62361a) {
            case 0:
                this.f62362b.setValue(Boolean.FALSE);
                return Unit.f62964a;
            default:
                Boolean bool = (Boolean) this.f62362b.getValue();
                bool.booleanValue();
                return bool;
        }
    }
}
