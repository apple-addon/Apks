package Mc;

import Kc.m;
import Kc.v;
import p103ed.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends i<Ic.f, v<?>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f12425d;

    @Override // p103ed.i
    public final int b(v<?> vVar) {
        v<?> vVar2 = vVar;
        if (vVar2 == null) {
            return 1;
        }
        return vVar2.getSize();
    }

    @Override // p103ed.i
    public final void c(Ic.f fVar, v<?> vVar) {
        v<?> vVar2 = vVar;
        m mVar = this.f12425d;
        if (mVar == null || vVar2 == null) {
            return;
        }
        mVar.f10854e.a(vVar2, true);
    }
}
