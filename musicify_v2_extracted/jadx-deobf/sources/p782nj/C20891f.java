package p782nj;

import de.AbstractC18125f;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1150k;
import p659gj.C18793l;

/* JADX INFO: renamed from: nj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20891f extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList<InterfaceC1150k> f67783b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC20892g f67784c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20891f(ArrayList<InterfaceC1150k> arrayList, AbstractC20892g abstractC20892g) {
        super(17);
        this.f67783b = arrayList;
        this.f67784c = abstractC20892g;
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: E0 */
    public final void mo3359E0(InterfaceC1132b fakeOverride) {
        C19981l.m26525g(fakeOverride, "fakeOverride");
        C18793l.m24967r(fakeOverride, null);
        this.f67783b.add(fakeOverride);
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: G0 */
    public final void mo3360G0(InterfaceC1132b interfaceC1132b, InterfaceC1132b fromCurrent) {
        C19981l.m26525g(fromCurrent, "fromCurrent");
        throw new IllegalStateException(("Conflict in scope of " + this.f67784c.f67786b + ": " + interfaceC1132b + " vs " + fromCurrent).toString());
    }
}
