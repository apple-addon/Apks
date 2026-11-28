package p838qj;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1150k;
import p150H.C1787a;
import p476Wi.C7502p;
import p515Yi.C8013r;
import p552aj.AbstractC8550a;
import p552aj.C8556g;
import p552aj.C8557h;
import p552aj.InterfaceC8552c;

/* JADX INFO: renamed from: qj.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22858n {

    /* JADX INFO: renamed from: a */
    public final C22856l f76176a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8552c f76177b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1150k f76178c;

    /* JADX INFO: renamed from: d */
    public final C8556g f76179d;

    /* JADX INFO: renamed from: e */
    public final C8557h f76180e;

    /* JADX INFO: renamed from: f */
    public final AbstractC8550a f76181f;

    /* JADX INFO: renamed from: g */
    public final C7502p f76182g;

    /* JADX INFO: renamed from: h */
    public final C22843N f76183h;

    /* JADX INFO: renamed from: i */
    public final C22834E f76184i;

    public C22858n(C22856l components, InterfaceC8552c nameResolver, InterfaceC1150k containingDeclaration, C8556g c8556g, C8557h versionRequirementTable, AbstractC8550a metadataVersion, C7502p c7502p, C22843N c22843n, List typeParameters) {
        String strM3020f;
        C19981l.m26525g(components, "components");
        C19981l.m26525g(nameResolver, "nameResolver");
        C19981l.m26525g(containingDeclaration, "containingDeclaration");
        C19981l.m26525g(versionRequirementTable, "versionRequirementTable");
        C19981l.m26525g(metadataVersion, "metadataVersion");
        C19981l.m26525g(typeParameters, "typeParameters");
        this.f76176a = components;
        this.f76177b = nameResolver;
        this.f76178c = containingDeclaration;
        this.f76179d = c8556g;
        this.f76180e = versionRequirementTable;
        this.f76181f = metadataVersion;
        this.f76182g = c7502p;
        this.f76183h = new C22843N(this, c22843n, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (c7502p == null || (strM3020f = C1787a.m3020f(new StringBuilder("Class '"), c7502p.m9954b().m24160a().f58406a.f58409a, '\'')) == null) ? "[container not found]" : strM3020f);
        this.f76184i = new C22834E(this);
    }

    /* JADX INFO: renamed from: a */
    public final C22858n m29165a(InterfaceC1150k interfaceC1150k, List<C8013r> typeParameterProtos, InterfaceC8552c nameResolver, C8556g c8556g, C8557h versionRequirementTable, AbstractC8550a metadataVersion) {
        C19981l.m26525g(typeParameterProtos, "typeParameterProtos");
        C19981l.m26525g(nameResolver, "nameResolver");
        C19981l.m26525g(versionRequirementTable, "versionRequirementTable");
        C19981l.m26525g(metadataVersion, "metadataVersion");
        int i10 = metadataVersion.f29546b;
        if ((i10 != 1 || metadataVersion.f29547c < 4) && i10 <= 1) {
            versionRequirementTable = this.f76180e;
        }
        return new C22858n(this.f76176a, nameResolver, interfaceC1150k, c8556g, versionRequirementTable, metadataVersion, this.f76182g, this.f76183h, typeParameterProtos);
    }
}
