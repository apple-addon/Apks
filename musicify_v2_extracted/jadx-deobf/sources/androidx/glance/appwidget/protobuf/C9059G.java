package androidx.glance.appwidget.protobuf;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9059G implements InterfaceC9058F {
    @Override // androidx.glance.appwidget.protobuf.InterfaceC9058F
    /* JADX INFO: renamed from: a */
    public final C9123z.e mo12388a(long j10, Object obj) {
        C9123z.e eVar = (C9123z.e) C9109p0.f31827c.m12711i(j10, obj);
        if (eVar.mo12474j()) {
            return eVar;
        }
        int size = eVar.size();
        C9123z.e eVarMo12394k = eVar.mo12394k(size == 0 ? 10 : size * 2);
        C9109p0.m12695p(j10, obj, eVarMo12394k);
        return eVarMo12394k;
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9058F
    /* JADX INFO: renamed from: b */
    public final void mo12389b(long j10, Object obj, Object obj2) {
        C9109p0.e eVar = C9109p0.f31827c;
        C9123z.e eVarMo12394k = (C9123z.e) eVar.m12711i(j10, obj);
        C9123z.e eVar2 = (C9123z.e) eVar.m12711i(j10, obj2);
        int size = eVarMo12394k.size();
        int size2 = eVar2.size();
        if (size > 0 && size2 > 0) {
            if (!eVarMo12394k.mo12474j()) {
                eVarMo12394k = eVarMo12394k.mo12394k(size2 + size);
            }
            eVarMo12394k.addAll(eVar2);
        }
        if (size > 0) {
            eVar2 = eVarMo12394k;
        }
        C9109p0.m12695p(j10, obj, eVar2);
    }

    @Override // androidx.glance.appwidget.protobuf.InterfaceC9058F
    /* JADX INFO: renamed from: c */
    public final void mo12390c(long j10, Object obj) {
        ((C9123z.e) C9109p0.f31827c.m12711i(j10, obj)).mo12473i();
    }
}
