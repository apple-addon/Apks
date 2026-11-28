package Vb;

import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Vb.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2565b0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f23862b;

    public /* synthetic */ C2565b0(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f23861a = i10;
        this.f23862b = interfaceC7000t0;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f23861a) {
            case 0:
                kotlin.jvm.internal.l.g((Y5.b.AbstractC0289b.C0290b) obj, "it");
                this.f23862b.setValue(Boolean.TRUE);
                break;
            case 1:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                this.f23862b.setValue(it);
                break;
            default:
                U0.d bounds = (U0.d) obj;
                kotlin.jvm.internal.l.g(bounds, "bounds");
                this.f23862b.setValue(bounds);
                break;
        }
        return Unit.f62964a;
    }
}
