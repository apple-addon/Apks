package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8896F implements InterfaceC8895E {
    @Override // androidx.datastore.preferences.protobuf.InterfaceC8895E
    /* JADX INFO: renamed from: a */
    public final C8959y.c mo11727a(long j10, Object obj) {
        C8959y.c cVar = (C8959y.c) C8945o0.f31198c.m12033h(j10, obj);
        if (cVar.mo11807j()) {
            return cVar;
        }
        int size = cVar.size();
        C8959y.c cVarMo11733k = cVar.mo11733k(size == 0 ? 10 : size * 2);
        C8945o0.m12018o(j10, obj, cVarMo11733k);
        return cVarMo11733k;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8895E
    /* JADX INFO: renamed from: b */
    public final void mo11728b(long j10, Object obj, Object obj2) {
        C8945o0.e eVar = C8945o0.f31198c;
        C8959y.c cVarMo11733k = (C8959y.c) eVar.m12033h(j10, obj);
        C8959y.c cVar = (C8959y.c) eVar.m12033h(j10, obj2);
        int size = cVarMo11733k.size();
        int size2 = cVar.size();
        if (size > 0 && size2 > 0) {
            if (!cVarMo11733k.mo11807j()) {
                cVarMo11733k = cVarMo11733k.mo11733k(size2 + size);
            }
            cVarMo11733k.addAll(cVar);
        }
        if (size > 0) {
            cVar = cVarMo11733k;
        }
        C8945o0.m12018o(j10, obj, cVar);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC8895E
    /* JADX INFO: renamed from: c */
    public final void mo11729c(long j10, Object obj) {
        ((C8959y.c) C8945o0.f31198c.m12033h(j10, obj)).mo11806i();
    }
}
