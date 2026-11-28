package sj;

import de.AbstractC18125f;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1165s;
import p106Ei.InterfaceC1132b;
import p168Hi.AbstractC1980D;
import p659gj.C18793l;

/* JADX INFO: renamed from: sj.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23218i extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f77455b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23218i(ArrayList arrayList) {
        super(17);
        this.f77455b = arrayList;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: E0 */
    public final void mo3359E0(InterfaceC1132b fakeOverride) {
        C19981l.m26525g(fakeOverride, "fakeOverride");
        C18793l.m24967r(fakeOverride, null);
        this.f77455b.add(fakeOverride);
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: G0 */
    public final void mo3360G0(InterfaceC1132b interfaceC1132b, InterfaceC1132b fromCurrent) {
        C19981l.m26525g(fromCurrent, "fromCurrent");
        if (fromCurrent instanceof AbstractC1980D) {
            ((AbstractC1980D) fromCurrent).m3280S0(C1165s.f3480a, interfaceC1132b);
        }
    }
}
