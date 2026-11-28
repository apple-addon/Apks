package p388sj;

import Ei.C1085s;
import Ei.InterfaceC1069b;
import Hi.D;
import java.util.ArrayList;
import kotlin.jvm.internal.l;
import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f75721b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ArrayList arrayList) {
        super(17);
        this.f75721b = arrayList;
    }

    @Override // p082de.AbstractC4927f
    public final void E0(InterfaceC1069b fakeOverride) {
        l.g(fakeOverride, "fakeOverride");
        p151gj.l.r(fakeOverride, null);
        this.f75721b.add(fakeOverride);
    }

    @Override // p082de.AbstractC4927f
    public final void G0(InterfaceC1069b interfaceC1069b, InterfaceC1069b fromCurrent) {
        l.g(fromCurrent, "fromCurrent");
        if (fromCurrent instanceof D) {
            ((D) fromCurrent).S0(C1085s.f3471a, interfaceC1069b);
        }
    }
}
