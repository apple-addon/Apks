package p024b0;

import kotlin.Unit;
import p252m1.A;
import p290o0.o;
import p308oi.l;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f34319b;

    public /* synthetic */ N(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f34318a = i10;
        this.f34319b = interfaceC7000t0;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f34318a) {
            case 0:
                o.a aVar = (o.a) obj;
                this.f34319b.setValue(aVar.f66418c ? aVar.f66417b : aVar.f66416a);
                break;
            default:
                this.f34319b.setValue((A) obj);
                break;
        }
        return Unit.f62964a;
    }
}
