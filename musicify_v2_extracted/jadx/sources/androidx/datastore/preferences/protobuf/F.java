package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F implements E {
    @Override // androidx.datastore.preferences.protobuf.E
    public final C2851y.c a(long j10, Object obj) {
        C2851y.c cVar = (C2851y.c) o0.f30742c.h(j10, obj);
        if (cVar.j()) {
            return cVar;
        }
        int size = cVar.size();
        C2851y.c cVarK = cVar.k(size == 0 ? 10 : size * 2);
        o0.o(j10, obj, cVarK);
        return cVarK;
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public final void b(long j10, Object obj, Object obj2) {
        o0.e eVar = o0.f30742c;
        C2851y.c cVarK = (C2851y.c) eVar.h(j10, obj);
        C2851y.c cVar = (C2851y.c) eVar.h(j10, obj2);
        int size = cVarK.size();
        int size2 = cVar.size();
        if (size > 0 && size2 > 0) {
            if (!cVarK.j()) {
                cVarK = cVarK.k(size2 + size);
            }
            cVarK.addAll(cVar);
        }
        if (size > 0) {
            cVar = cVarK;
        }
        o0.o(j10, obj, cVar);
    }

    @Override // androidx.datastore.preferences.protobuf.E
    public final void c(long j10, Object obj) {
        ((C2851y.c) o0.f30742c.h(j10, obj)).i();
    }
}
