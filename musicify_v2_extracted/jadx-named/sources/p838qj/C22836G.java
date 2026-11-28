package p838qj;

import bi.C10055G;
import bi.C10077p;
import dj.C18163b;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1133b0;
import p456Vi.C7268s;
import p515Yi.C7997b;
import p515Yi.C8007l;
import p536Zi.C8344a;
import p552aj.C8553d;

/* JADX INFO: renamed from: qj.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22836G implements InterfaceC22853i {

    /* JADX INFO: renamed from: a */
    public final C8553d f76102a;

    /* JADX INFO: renamed from: b */
    public final C8344a f76103b;

    /* JADX INFO: renamed from: c */
    public final C7268s f76104c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f76105d;

    public C22836G(C8007l c8007l, C8553d c8553d, C8344a metadataVersion, C7268s c7268s) {
        C19981l.m26525g(metadataVersion, "metadataVersion");
        this.f76102a = c8553d;
        this.f76103b = metadataVersion;
        this.f76104c = c7268s;
        List<C7997b> list = c8007l.f27592g;
        C19981l.m26524f(list, "getClass_List(...)");
        List<C7997b> list2 = list;
        int iM14317n = C10055G.m14317n(C10077p.m14397A(list2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM14317n < 16 ? 16 : iM14317n);
        for (Object obj : list2) {
            linkedHashMap.put(C22835F.m29143a(this.f76102a, ((C7997b) obj).f27425e), obj);
        }
        this.f76105d = linkedHashMap;
    }

    @Override // p838qj.InterfaceC22853i
    /* JADX INFO: renamed from: a */
    public final C22852h mo9952a(C18163b classId) {
        C19981l.m26525g(classId, "classId");
        C7997b c7997b = (C7997b) this.f76105d.get(classId);
        if (c7997b == null) {
            return null;
        }
        this.f76104c.invoke(classId);
        return new C22852h(this.f76102a, c7997b, this.f76103b, InterfaceC1133b0.f3439a);
    }
}
