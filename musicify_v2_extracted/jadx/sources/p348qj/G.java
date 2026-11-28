package p348qj;

import Ei.b0;
import Vi.C2621s;
import Yi.b;
import Yi.l;
import Zi.a;
import java.util.LinkedHashMap;
import java.util.List;
import p021aj.d;
import p042bi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G implements InterfaceC6246i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f74388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f74389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2621s f74390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f74391d;

    public G(l lVar, d dVar, a metadataVersion, C2621s c2621s) {
        kotlin.jvm.internal.l.g(metadataVersion, "metadataVersion");
        this.f74388a = dVar;
        this.f74389b = metadataVersion;
        this.f74390c = c2621s;
        List<b> list = lVar.f27216g;
        kotlin.jvm.internal.l.f(list, "getClass_List(...)");
        List<b> list2 = list;
        int iN = p042bi.G.n(p.A(list2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iN < 16 ? 16 : iN);
        for (Object obj : list2) {
            linkedHashMap.put(F.a(this.f74388a, ((b) obj).f27056e), obj);
        }
        this.f74391d = linkedHashMap;
    }

    @Override // p348qj.InterfaceC6246i
    public final C6245h a(p087dj.b classId) {
        kotlin.jvm.internal.l.g(classId, "classId");
        b bVar = (b) this.f74391d.get(classId);
        if (bVar == null) {
            return null;
        }
        this.f74390c.invoke(classId);
        return new C6245h(this.f74388a, bVar, this.f74389b, b0.f3431a);
    }
}
