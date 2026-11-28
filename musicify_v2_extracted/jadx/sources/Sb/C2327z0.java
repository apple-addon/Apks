package Sb;

import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Sb.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2327z0 extends kotlin.jvm.internal.n implements p308oi.a<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f20593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.q f20594b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2327z0(InterfaceC7000t0 interfaceC7000t0, U1.q qVar) {
        super(0);
        this.f20593a = interfaceC7000t0;
        this.f20594b = qVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Unit invoke() {
        InterfaceC7000t0 interfaceC7000t0 = this.f20593a;
        interfaceC7000t0.setValue(Boolean.valueOf(!((Boolean) interfaceC7000t0.getValue()).booleanValue()));
        this.f20594b.f21820d = true;
        return Unit.f62964a;
    }
}
