package p379S1;

import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: S1.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5699b extends AbstractC19983n implements InterfaceC21233l<C25549S, InterfaceC25546Q> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC5686J f19282a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5699b(DialogC5686J dialogC5686J) {
        super(1);
        this.f19282a = dialogC5686J;
    }

    @Override // p803oi.InterfaceC21233l
    public final InterfaceC25546Q invoke(C25549S c25549s) {
        DialogC5686J dialogC5686J = this.f19282a;
        dialogC5686J.show();
        return new C5698a(dialogC5686J);
    }
}
