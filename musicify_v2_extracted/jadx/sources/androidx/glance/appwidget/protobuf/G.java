package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G implements F {
    @Override // androidx.glance.appwidget.protobuf.F
    public final C2902z.e a(long j10, Object obj) {
        C2902z.e eVar = (C2902z.e) p0.f31362c.i(j10, obj);
        if (eVar.j()) {
            return eVar;
        }
        int size = eVar.size();
        C2902z.e eVarK = eVar.k(size == 0 ? 10 : size * 2);
        p0.p(j10, obj, eVarK);
        return eVarK;
    }

    @Override // androidx.glance.appwidget.protobuf.F
    public final void b(long j10, Object obj, Object obj2) {
        p0.e eVar = p0.f31362c;
        C2902z.e eVarK = (C2902z.e) eVar.i(j10, obj);
        C2902z.e eVar2 = (C2902z.e) eVar.i(j10, obj2);
        int size = eVarK.size();
        int size2 = eVar2.size();
        if (size > 0 && size2 > 0) {
            if (!eVarK.j()) {
                eVarK = eVarK.k(size2 + size);
            }
            eVarK.addAll(eVar2);
        }
        if (size > 0) {
            eVar2 = eVarK;
        }
        p0.p(j10, obj, eVar2);
    }

    @Override // androidx.glance.appwidget.protobuf.F
    public final void c(long j10, Object obj) {
        ((C2902z.e) p0.f31362c.i(j10, obj)).i();
    }
}
