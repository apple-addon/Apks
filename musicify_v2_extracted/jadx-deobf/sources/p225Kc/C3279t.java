package p225Kc;

import com.bumptech.glide.load.data.InterfaceC16286e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p183Ic.C2364i;
import p642fd.C18455a;

/* JADX INFO: renamed from: Kc.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3279t<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a */
    public final C18455a.c f11055a;

    /* JADX INFO: renamed from: b */
    public final List<? extends C3270k<Data, ResourceType, Transcode>> f11056b;

    /* JADX INFO: renamed from: c */
    public final String f11057c;

    public C3279t(Class cls, Class cls2, Class cls3, List list, C18455a.c cVar) {
        this.f11055a = cVar;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f11056b = list;
        this.f11057c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC3281v m5170a(int i10, int i11, C2364i c2364i, RunnableC3269j.b bVar, InterfaceC16286e interfaceC16286e) throws C3276q {
        C18455a.c cVar = this.f11055a;
        List list = (List) cVar.m24594a();
        try {
            List<? extends C3270k<Data, ResourceType, Transcode>> list2 = this.f11056b;
            int size = list2.size();
            InterfaceC3281v interfaceC3281vM5140a = null;
            for (int i12 = 0; i12 < size; i12++) {
                try {
                    interfaceC3281vM5140a = list2.get(i12).m5140a(i10, i11, c2364i, bVar, interfaceC16286e);
                } catch (C3276q e10) {
                    list.add(e10);
                }
                if (interfaceC3281vM5140a != null) {
                    break;
                }
            }
            if (interfaceC3281vM5140a != null) {
                cVar.m24595b(list);
                return interfaceC3281vM5140a;
            }
            throw new C3276q(this.f11057c, new ArrayList(list));
        } catch (Throwable th2) {
            cVar.m24595b(list);
            throw th2;
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f11056b.toArray()) + '}';
    }
}
