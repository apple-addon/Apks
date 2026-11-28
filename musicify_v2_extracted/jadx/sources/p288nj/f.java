package p288nj;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1078k;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList<InterfaceC1078k> f66122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f66123c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ArrayList<InterfaceC1078k> arrayList, g gVar) {
        super(17);
        this.f66122b = arrayList;
        this.f66123c = gVar;
    }

    @Override // p082de.AbstractC4927f
    public final void E0(InterfaceC1069b fakeOverride) {
        l.g(fakeOverride, "fakeOverride");
        p151gj.l.r(fakeOverride, null);
        this.f66122b.add(fakeOverride);
    }

    @Override // p082de.AbstractC4927f
    public final void G0(InterfaceC1069b interfaceC1069b, InterfaceC1069b fromCurrent) {
        l.g(fromCurrent, "fromCurrent");
        throw new IllegalStateException(("Conflict in scope of " + this.f66123c.f66125b + ": " + interfaceC1069b + " vs " + fromCurrent).toString());
    }
}
