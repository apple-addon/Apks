package R0;

import kotlin.jvm.internal.B;
import kotlin.jvm.internal.n;
import p291o1.C5571k;
import p291o1.K0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends n implements p308oi.l<h, K0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f16293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f16294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B f16295c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(d dVar, h hVar, B b10) {
        super(1);
        this.f16293a = dVar;
        this.f16294b = hVar;
        this.f16295c = b10;
    }

    @Override // p308oi.l
    public final K0 invoke(h hVar) {
        h hVar2 = hVar;
        if (!hVar2.f14366H) {
            return K0.SkipSubtreeAndContinueTraversal;
        }
        if (hVar2.f16299T != null) {
            p234l1.a.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
        }
        p308oi.l<d, k> lVar = hVar2.f16296L;
        k kVarInvoke = lVar != null ? lVar.invoke(this.f16293a) : null;
        hVar2.f16299T = kVarInvoke;
        boolean z10 = kVarInvoke != null;
        if (z10) {
            h hVar3 = this.f16294b;
            hVar3.getClass();
            C5571k.h(hVar3).getDragAndDropManager().a(hVar2);
        }
        B b10 = this.f16295c;
        b10.f62965a = b10.f62965a || z10;
        return K0.ContinueTraversal;
    }
}
