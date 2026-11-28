package p628f;

import kotlin.Unit;
import p661h.AbstractC18834c;
import p661h.C18839h;
import p725k2.C19644d;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: f.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18351j<I, O> extends AbstractC18834c<I> {

    /* JADX INFO: renamed from: a */
    public final C18342a<I> f58985a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC25623t0 f58986b;

    public C18351j(C18342a c18342a, InterfaceC25623t0 interfaceC25623t0) {
        this.f58985a = c18342a;
        this.f58986b = interfaceC25623t0;
    }

    @Override // p661h.AbstractC18834c
    /* JADX INFO: renamed from: a */
    public final void mo12333a(Object obj, C19644d.a aVar) {
        Unit unit;
        C18839h c18839h = this.f58985a.f58960a;
        if (c18839h != null) {
            c18839h.mo12333a(obj, aVar);
            unit = Unit.f64582a;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
    }
}
