package Kc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fd.a.c f10930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<? extends k<Data, ResourceType, Transcode>> f10931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10932c;

    public t(Class cls, Class cls2, Class cls3, List list, fd.a.c cVar) {
        this.f10930a = cVar;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f10931b = list;
        this.f10932c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final v a(int i10, int i11, Ic.i iVar, j.b bVar, com.bumptech.glide.load.data.e eVar) throws q {
        fd.a.c cVar = this.f10930a;
        List list = (List) cVar.a();
        try {
            List<? extends k<Data, ResourceType, Transcode>> list2 = this.f10931b;
            int size = list2.size();
            v vVarA = null;
            for (int i12 = 0; i12 < size; i12++) {
                try {
                    vVarA = list2.get(i12).a(i10, i11, iVar, bVar, eVar);
                } catch (q e10) {
                    list.add(e10);
                }
                if (vVarA != null) {
                    break;
                }
            }
            if (vVarA != null) {
                cVar.b(list);
                return vVarA;
            }
            throw new q(this.f10932c, new ArrayList(list));
        } catch (Throwable th2) {
            cVar.b(list);
            throw th2;
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f10931b.toArray()) + '}';
    }
}
